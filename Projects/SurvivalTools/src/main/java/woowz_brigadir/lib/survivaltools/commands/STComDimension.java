package woowz_brigadir.lib.survivaltools.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import net.minecraft.client.Minecraft;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.DimensionArgument;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.Level;
import woowz_brigadir.lib.survivaltools.customcomponents.STText;

import java.util.function.Consumer;

public class STComDimension {
    public static Consumer<CommandDispatcher<CommandSourceStack>> register = dispatcher -> {
        dispatcher.register(
                Commands.literal("dimension")
                        .requires(source -> source.hasPermission(3))
                        .then(Commands.argument("dimension", DimensionArgument.dimension())
                                .executes(STComDimension::execute)
                        )
        );
    };

    private static int execute(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        CommandSourceStack s = context.getSource();
        if (!(s.getEntity() instanceof ServerPlayer player) && Minecraft.getInstance().player != null) {
            throw new SimpleCommandExceptionType(STText.From("commands.st.dimension.notplayer")).create();
        }

        ResourceKey<Level> targetDimension = DimensionArgument.getDimension(context, "dimension").dimension();

        String currentLevel = Minecraft.getInstance().player.level().dimension().location().toString();
        if(targetDimension.location().toString().equals(currentLevel)){
            throw new SimpleCommandExceptionType(STText.From("commands.st.dimension.already","{dimension}",targetDimension.location().toString())).create();
        }

        Minecraft.getInstance().player.connection.sendCommand("execute in "+targetDimension.location().toString()+" run tp @s ~ ~ ~");

        s.sendSuccess(() -> {
            return STText.Edit(STText.From("commands.st.dimension","{dimension}",targetDimension.location().toString()),
                    (comp)->{return "§a"+comp;});
        }, true);
        return 1;
    }
}
