package woowz.lib.survivaltools.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.server.level.ServerPlayer;
import woowz.lib.survivaltools.customcomponents.STText;
import woowz.lib.survivaltools.data.GlobalData;
import woowz.lib.survivaltools.enums.ProjectTypes;

import java.util.function.Consumer;

public class STComRegisterServer {
    public static Consumer<CommandDispatcher<CommandSourceStack>> register = dispatcher -> {
        dispatcher.register(
                Commands.literal("registerserver")
                        .requires(source -> source.hasPermission(Commands.LEVEL_OWNERS))
                        .then(Commands.argument("projecttype", StringArgumentType.word())
                                .suggests((context, builder) -> {
                                    for (ProjectTypes type : ProjectTypes.values()){
                                        builder.suggest(type.name());
                                    }
                                    return  builder.buildFuture();
                                })
                                .then(Commands.argument("buildmode", BoolArgumentType.bool())
                                        .executes(context -> {
                                            ProjectTypes type = ProjectTypes.valueOf(context.getArgument("projecttype",String.class));
                                            boolean buildmode = context.getArgument("buildmode",Boolean.class);
                                            return STComRegisterServer.execute(context,type,buildmode);
                                        })
                                )
                        )
        );
    };

    private static void RunCommand(CommandSourceStack s, String command){
        LocalPlayer player = Minecraft.getInstance().player;
        player.connection.sendCommand(command);
    }

    private static void changeGamerule(CommandSourceStack s, String gamerule, String value){
        RunCommand(s,"gamerule "+gamerule+" "+value);
    }

    private static int execute(CommandContext<CommandSourceStack> context,ProjectTypes project,boolean buildmode) throws CommandSyntaxException {
        CommandSourceStack s = context.getSource();

        if (!(s.getEntity() instanceof ServerPlayer player)) {
            throw new SimpleCommandExceptionType(STText.From("commands.st.dimension.notplayer")).create();
        }

        GlobalData.Run(s,data -> {
            data.info.ProjectType = project;
            data.info.BuildMode = buildmode;
        });

        String OnlyPlayers = "@a";
        String WithoutPlayers = "@e[type=!minecraft:player]";
        String Everyone = "@e";

        changeGamerule(s,"announceAdvancements","false");
        changeGamerule(s,"commandModificationBlockLimit",buildmode?"1000000":"32768");
        changeGamerule(s,"disableElytraMovementCheck","true");
        changeGamerule(s,"disableRaids","true");
        changeGamerule(s,"doFireTick","false");
        changeGamerule(s,"doInsomnia","false");
        changeGamerule(s,"doMobSpawning","false");
        changeGamerule(s,"doPatrolSpawning","false");
        changeGamerule(s,"doTraderSpawning","false");
        changeGamerule(s,"doVinesSpread","false");
        changeGamerule(s,"doWeatherCycle","false");
        changeGamerule(s,"doWardenSpawning","false");
        changeGamerule(s,"enderPearlsVanishOnDeath","false");
        changeGamerule(s,"keepInventory",buildmode?"true":"false");
        changeGamerule(s,"maxEntityCramming","0");
        changeGamerule(s,"mobGriefing","false");
        changeGamerule(s,"naturalRegeneration","false");
        changeGamerule(s,"playersNetherPortalCreativeDelay","100000");
        changeGamerule(s,"playersNetherPortalDefaultDelay","100000");
        changeGamerule(s,"projectilesCanBreakBlocks","false");
        changeGamerule(s,"randomTickSpeed",buildmode?"0":"512");
        changeGamerule(s,"reducedDebugInfo",buildmode?"false":"true");
        changeGamerule(s,"showDeathMessages",buildmode?"true":"false");
        changeGamerule(s,"snowAccumulationHeight","0");
        changeGamerule(s,"spawnChunkRadius","0");
        changeGamerule(s,"spawnRadius","0");
        changeGamerule(s,"waterSourceConversion","false");

        RunCommand(s,"difficulty hard");

        RunCommand(s,"xp set "+OnlyPlayers+" 0");
        RunCommand(s,"kill "+WithoutPlayers);
        RunCommand(s,"kill "+WithoutPlayers); /* Это для выпавших предметов */

        if(!buildmode){
            RunCommand(s,"clear "+OnlyPlayers);
            RunCommand(s,"effect clear "+Everyone);
        }

        s.sendSuccess(() -> {
            return STText.MakeGreen(STText.From("commands.st.registerserver","{project}",project.name(),"{buildmode}",buildmode?"true":"false"));
        }, true);
        return 1;
    }
}
