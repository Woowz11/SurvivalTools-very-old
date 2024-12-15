package woowz.lib.survivaltools.data.sync;

import com.mojang.logging.LogUtils;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.network.CustomPayloadEvent;
import net.minecraftforge.fml.DistExecutor;

public class ModPacket2 {
    private final int Test;
    public ModPacket2(int test){
        this.Test = test;
    }

    public ModPacket2(FriendlyByteBuf buffer){
        this(buffer.readInt());
    }

    public void encode(FriendlyByteBuf buffer){
        buffer.writeInt(Test);
    }

    public void handle(CustomPayloadEvent.Context context){
        //LogUtils.getLogger().info("(START) CLIENT MODPACKET SENDED! "+Test);

        context.enqueueWork(()->{
            LogUtils.getLogger().info("CLIENT = "+Test);
            /*DistExecutor.unsafeCallWhenOn(Dist.CLIENT,() -> () -> {
                Player player = context.getSender();
                player.sendSystemMessage(Component.literal("CLIENT = "+Test));

                return null;
            });*/
            //Player player = context.getSender();
            //player.sendSystemMessage(Component.literal("CLIENT = "+Test));
            //LogUtils.getLogger().info("CLIENT MODPACKET SENDED!");

        });
        context.setPacketHandled(true);
    }
}
