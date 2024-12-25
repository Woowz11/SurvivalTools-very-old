package woowz.lib.survivaltools.data.sync.actions;

import com.mojang.logging.LogUtils;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.network.CustomPayloadEvent;
import woowz.lib.survivaltools.ST;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataStorage;
import woowz.lib.survivaltools.data.PlayerData;

import java.lang.reflect.Field;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

public class MCtSSetPlayerValue extends MAction {
    public UUID Player;
    public boolean Permanent;
    public String ValueName;
    public String Value;

    public MCtSSetPlayerValue(UUID player, boolean permanent, String valuename, String value){
        super();
        Player = player;
        Permanent = permanent;
        ValueName = valuename;
        Value = value;
    }

    public MCtSSetPlayerValue(FriendlyByteBuf buffer){
        this(buffer.readUUID(),buffer.readBoolean(),buffer.readUtf(),buffer.readUtf());
    }

    public void encode(FriendlyByteBuf buffer){
        buffer.writeUUID(Player);
        buffer.writeBoolean(Permanent);
        buffer.writeUtf(ValueName);
        buffer.writeUtf(Value);
    }

    public void handle(CustomPayloadEvent.Context context){
        context.enqueueWork(()->{
            ServerPlayer player = context.getSender().getServer().getPlayerList().getPlayer(Player);
            AtomicBoolean hasfield = new AtomicBoolean(false);
            PlayerData.Run(player,database -> {
                PlayerDataStorage data = database.info;
                for(Field f : data.getClass().getFields()){
                    if(f.getName().equals(ValueName)){
                        hasfield.set(true);
                        if(f.getType().getName()=="float"){
                            try {
                                f.set(data,Float.parseFloat(Value));
                            } catch (IllegalAccessException e) {
                                throw new RuntimeException(e);
                            }
                        }else if(f.getType().getName()=="boolean"){
                            try {
                                f.set(data, ST.IsTrue(Value));
                            } catch (IllegalAccessException e) {
                                throw new RuntimeException(e);
                            }
                        }else if(f.getType().getName().contains("woowz.lib.survivaltools.enums.")){
                            try {
                                f.set(data,Enum.valueOf((Class<Enum>)f.getType(),Value));
                            } catch (IllegalAccessException e) {
                                throw new RuntimeException(e);
                            }
                        }
                    }
                }
            });
            if(!hasfield.get()){
                LogUtils.getLogger().error("SetPlayerValue "+(Permanent?"permanent":"")+" field ["+ValueName+"]=["+Value+"] not found!");
            }
        });
        context.setPacketHandled(true);
    }
}
