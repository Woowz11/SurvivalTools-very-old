package woowz_brigadir.lib.survivaltools.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import woowz_brigadir.lib.survivaltools.customcomponents.STText;
import woowz_brigadir.lib.survivaltools.enums.ProjectTypes;

import java.util.function.Consumer;

public class STComRegisterServer {
    public static Consumer<CommandDispatcher<CommandSourceStack>> register = dispatcher -> {
        dispatcher.register(
                Commands.literal("registerserver")
                        .requires(source -> source.hasPermission(4))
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

    private static void changeGamerule(String gamerule, String value){
        Minecraft.getInstance().player.connection.sendCommand("gamerule "+gamerule+" "+value);
    }

    private static int execute(CommandContext<CommandSourceStack> context,ProjectTypes project,boolean buildmode) throws CommandSyntaxException {
        CommandSourceStack s = context.getSource();

        changeGamerule("announceAdvancements","false");
        changeGamerule("commandModificationBlockLimit",buildmode?"1000000":"32768");
        changeGamerule("disableElytraMovementCheck","true");
        changeGamerule("disableRaids","true");
        changeGamerule("doFireTick","false");
        changeGamerule("doInsomnia","false");
        changeGamerule("doMobSpawning","false");
        changeGamerule("doPatrolSpawning","false");
        changeGamerule("doTraderSpawning","false");
        changeGamerule("doVinesSpread","false");
        changeGamerule("doWeatherCycle","false");
        changeGamerule("doWardenSpawning","false");
        changeGamerule("enderPearlsVanishOnDeath","false");
        changeGamerule("keepInventory",buildmode?"true":"false");
        changeGamerule("maxEntityCramming","0");
        changeGamerule("mobGriefing","false");
        changeGamerule("naturalRegeneration","false");
        changeGamerule("playersNetherPortalCreativeDelay","100000");
        changeGamerule("playersNetherPortalDefaultDelay","100000");
        changeGamerule("projectilesCanBreakBlocks","false");
        changeGamerule("randomTickSpeed",buildmode?"0":"512");
        changeGamerule("reducedDebugInfo",buildmode?"false":"true");
        changeGamerule("showDeathMessages",buildmode?"true":"false");
        changeGamerule("snowAccumulationHeight","0");
        changeGamerule("spawnChunkRadius","0");
        changeGamerule("spawnRadius","0");
        changeGamerule("waterSourceConversion","false");

        s.sendSuccess(() -> {
            return STText.Edit(STText.From("commands.st.registerserver","{project}",project.name(),"{buildmode}",buildmode?"true":"false"),
                    (comp)->{return "§a"+comp;});
        }, true);
        return 1;
    }
}
