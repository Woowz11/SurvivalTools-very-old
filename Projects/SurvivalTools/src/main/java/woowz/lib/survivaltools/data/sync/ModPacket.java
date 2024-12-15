package woowz.lib.survivaltools.data.sync;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.event.network.CustomPayloadEvent;

public class ModPacket {
    private final int Test;
    public ModPacket(int test){
        this.Test = test;
    }

    public ModPacket(FriendlyByteBuf buffer){
        this(buffer.readInt());
    }

    public void encode(FriendlyByteBuf buffer){
        buffer.writeInt(Test);
    }

    public void handle(CustomPayloadEvent.Context context){
        /*ServerPlayer player = context.getSender();
        if(player == null){ return; }
        player.server.sendSystemMessage(Component.literal("MODPACKET = "+Test));*/
        context.enqueueWork(()->{
            ServerPlayer player = context.getSender();
            player.server.sendSystemMessage(Component.literal("SERVER = "+Test));
        });
        context.setPacketHandled(true);
    }
}
