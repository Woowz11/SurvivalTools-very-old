package woowz.lib.survivaltools.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import woowz.lib.survivaltools.customcomponents.STText;
import woowz.lib.survivaltools.data.PlayerDataPermanent;
import woowz.lib.survivaltools.gui.DebugModOverlay;

import java.util.function.Consumer;

public class STComSetPlayerDebugOverlay {
    public static Consumer<CommandDispatcher<CommandSourceStack>> register = dispatcher -> {
        dispatcher.register(
                Commands.literal("setdebugoverlay")
                        .requires(source -> source.hasPermission(Commands.LEVEL_GAMEMASTERS))
                        .then(Commands.argument("id", IntegerArgumentType.integer(-1, DebugModOverlay.TotalIDs))
                                        .executes(context -> {
                                            int id = context.getArgument("id",Integer.class);
                                            return STComSetPlayerDebugOverlay.execute(context,id);
                                        })
                                )
        );
    };

    private static int execute(CommandContext<CommandSourceStack> context, int id) throws CommandSyntaxException {
        CommandSourceStack s = context.getSource();

        PlayerDataPermanent.Run(s,data->{
            data.info.DebugOverlayID = id;
            s.sendSuccess(() -> {
                return STText.MakeGreen(STText.From("commands.st.setdebugoverlay","{id}",""+id));
            }, true);
        });
        return 1;
    }
}
