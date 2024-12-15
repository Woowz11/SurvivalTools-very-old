package woowz.lib.survivaltools.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.DimensionArgument;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import woowz.lib.survivaltools.customcomponents.STText;
import woowz.lib.survivaltools.enums.PlayerDataEnum;

import java.util.function.Consumer;

public class STComSetPlayerData {
    public static Consumer<CommandDispatcher<CommandSourceStack>> register = dispatcher -> {
        dispatcher.register(
                Commands.literal("setdata_player")
                        .requires(source -> source.hasPermission(3))
                        .then(Commands.argument("target", EntityArgument.players()))
                        .then(Commands.argument("whatdata", StringArgumentType.word())
                                .suggests((context, builder) -> {
                                    for (PlayerDataEnum type : PlayerDataEnum.values()){
                                        builder.suggest(type.name());
                                    }
                                    return  builder.buildFuture();
                                })
                                .then(Commands.argument("value", StringArgumentType.greedyString())
                                        .executes(context -> {
                                            EntityArgument target = context.getArgument("target",EntityArgument.class);
                                            PlayerDataEnum type = PlayerDataEnum.valueOf(context.getArgument("whatdata",String.class));
                                            String value = context.getArgument("value",String.class);
                                            return STComSetPlayerData.execute(context,target,type,value);
                                        })
                                )
                        )
        );
    };

    private static int execute(CommandContext<CommandSourceStack> context, EntityArgument target, PlayerDataEnum type, String value) throws CommandSyntaxException {
        CommandSourceStack s = context.getSource();

        return 1;
    }
}
