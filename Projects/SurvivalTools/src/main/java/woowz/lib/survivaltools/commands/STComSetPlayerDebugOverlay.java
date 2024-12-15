package woowz.lib.survivaltools.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import woowz.lib.survivaltools.customcomponents.STText;
import woowz.lib.survivaltools.data.PlayerDataPermanent;
import woowz.lib.survivaltools.enums.PlayerDataEnum;

import java.util.function.Consumer;

public class STComSetPlayerDebugOverlay {
    public static Consumer<CommandDispatcher<CommandSourceStack>> register = dispatcher -> {
        dispatcher.register(
                Commands.literal("setdebugoverlay")
                        .requires(source -> source.hasPermission(3))
                        .then(Commands.argument("id", IntegerArgumentType.integer(-1,0))
                                        .executes(context -> {
                                            int id = context.getArgument("id",Integer.class);
                                            return STComSetPlayerDebugOverlay.execute(context,id,false);
                                        })
                                )
                        .then(Commands.literal("")
                                .executes(context -> {
                                    return STComSetPlayerDebugOverlay.execute(context,-1,true);
                                }))
        );
    };

    private static int execute(CommandContext<CommandSourceStack> context, int id, boolean get) throws CommandSyntaxException {
        CommandSourceStack s = context.getSource();

        PlayerDataPermanent.Run(s,data->{
            if(get){
                s.sendSuccess(() -> {
                    return STText.MakeGreen(STText.From("commands.st.setdebugoverlay.get","{id}",""+data.info.DebugOverlayID));
                }, true);
            }else {
                data.info.DebugOverlayID = id;
                s.sendSuccess(() -> {
                    return STText.MakeGreen(STText.From("commands.st.setdebugoverlay","{id}",""+id));
                }, true);
            }
        });
        return 1;
    }
}
