package woowz.lib.survivaltools.data.sync;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.network.CustomPayloadEvent;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataPermanentStorage;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataStorage;
import woowz.lib.survivaltools.data.PlayerDataPermanent;

public class MClientToServer {
    public MClientToServer(){
    }

    public MClientToServer(FriendlyByteBuf buffer){
        this();
    }

    public void encode(FriendlyByteBuf buffer){

    }

    public void handle(CustomPayloadEvent.Context context){
        context.enqueueWork(()->{
            /*PlayerDataPermanent.clientinfo
            ServerPlayer player = context.getSender();
            player.server.sendSystemMessage(Component.literal("SERVER = "+Test));*/
        });
        context.setPacketHandled(true);
    }
}
