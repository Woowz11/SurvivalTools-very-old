package woowz.lib.survivaltools.commands;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.arguments.FloatArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.logging.LogUtils;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.server.level.ServerPlayer;
import woowz.lib.survivaltools.customcomponents.BodyPart;
import woowz.lib.survivaltools.customcomponents.STText;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataStorage;
import woowz.lib.survivaltools.data.sync.actions.MCtSSetPlayerValue;
import woowz.lib.survivaltools.data.sync.ModSync;

import java.lang.reflect.Field;
import java.util.*;
import java.util.function.Consumer;

public class STComSetPlayerData {
    private static RequiredArgumentBuilder<CommandSourceStack, String> ChangeFC(RequiredArgumentBuilder<CommandSourceStack, String> finalcommand, String name, Class<?> type){
        LogUtils.getLogger().info(name+" -> "+type.getName());
        if(type.getName().equals("float")){
            if(name.contains("emperature")){
                return finalcommand.then(Commands.literal(name)
                        .then(Commands.argument("value", FloatArgumentType.floatArg(-273.15f))
                                .executes(context -> {
                                    Collection<ServerPlayer> plrs = EntityArgument.getPlayers(context,"target");
                                    String action = context.getArgument("action",String.class);
                                    Float value = context.getArgument("value",Float.class);
                                    return STComSetPlayerData.execute(context,plrs,action,name,value,type);
                                })
                        ));
            }else{
                if(name=="Height"){
                    return finalcommand.then(Commands.literal(name)
                            .then(Commands.argument("value", FloatArgumentType.floatArg(0.1f,10f))
                                    .executes(context -> {
                                        Collection<ServerPlayer> plrs = EntityArgument.getPlayers(context,"target");
                                        String action = context.getArgument("action",String.class);
                                        Float value = context.getArgument("value",Float.class);
                                        return STComSetPlayerData.execute(context,plrs,action,name,value,type);
                                    })
                            ));
                }else{
                    return finalcommand.then(Commands.literal(name)
                            .then(Commands.argument("value", FloatArgumentType.floatArg(0,1000))
                                    .executes(context -> {
                                        Collection<ServerPlayer> plrs = EntityArgument.getPlayers(context,"target");
                                        String action = context.getArgument("action",String.class);
                                        Float value = context.getArgument("value",Float.class);
                                        return STComSetPlayerData.execute(context,plrs,action,name,value,type);
                                    })
                            ));
                }
            }
        }else if(type.getName().equals("boolean")){
            return finalcommand.then(Commands.literal(name)
                    .then(Commands.argument("value", BoolArgumentType.bool())
                            .executes(context -> {
                                Collection<ServerPlayer> plrs = EntityArgument.getPlayers(context,"target");
                                String action = context.getArgument("action",String.class);
                                Boolean value = context.getArgument("value",Boolean.class);
                                return STComSetPlayerData.execute(context,plrs,action,name,value,type);
                            })
                    ));
        }else if(type.getName().contains("woowz.lib.survivaltools.enums.")){
            return finalcommand.then(Commands.literal(name)
                    .then(Commands.argument("value", StringArgumentType.word()).suggests((context,build)->{
                                        Enum<?>[] enu = (Enum<?>[])type.getEnumConstants();
                                        for(Enum<?> e : enu){
                                            build.suggest(e.name());
                                        }
                                        return build.buildFuture();
                                    })
                            .executes(context -> {
                                Collection<ServerPlayer> plrs = EntityArgument.getPlayers(context,"target");
                                String action = context.getArgument("action",String.class);
                                String value = context.getArgument("value",String.class);
                                return STComSetPlayerData.execute(context,plrs,action,name,value,type);
                            })
                    ));
        }
        return  finalcommand;
    }

    public static Consumer<CommandDispatcher<CommandSourceStack>> register = dispatcher -> {
        RequiredArgumentBuilder<CommandSourceStack, String> finalcommand = Commands.argument("action", StringArgumentType.word()).suggests(
                (context,builder) -> {
                    builder.suggest("set");
                    builder.suggest("get");
                    builder.suggest("default");
                    return builder.buildFuture();
                }
        );

        Field[] Fields = PlayerDataStorage.class.getDeclaredFields();
        for(Field f : Fields){
            String name = f.getName();
            if(f.getType().equals(BodyPart.class)){
                for(Field f2 : BodyPart.class.getDeclaredFields()){
                    finalcommand = ChangeFC(finalcommand,name+"/"+f2.getName(),f2.getType());
                }
            }else{
                finalcommand = ChangeFC(finalcommand,name,f.getType());
            }
        }

        LiteralArgumentBuilder<CommandSourceStack> command = Commands.literal("setdata_player")
                .requires(source -> source.hasPermission(Commands.LEVEL_ADMINS))
                .then(Commands.argument("target", EntityArgument.players())
                        .then(finalcommand)
                );
        dispatcher.register(command);
    };

    private static int execute(CommandContext<CommandSourceStack> context, Collection<ServerPlayer> plrs, String action, String valuename, Object value, Class<?> valuetype) throws CommandSyntaxException {
        CommandSourceStack s = context.getSource();
        for(ServerPlayer plr : plrs){
            //if(action=="set") { //Не работает условие, сделать тесты
                ModSync.ClientToServer(new MCtSSetPlayerValue(plr.getUUID(), false, valuename, value.toString()));
            //}
        }
        s.sendSuccess(() -> {
            return STText.MakeGreen(STText.From("commands.st.setplayerdata","{name}",valuename,"{value}",value.toString()));
        }, true);
        return 1;
    }
}
