package woowz.lib.survivaltools.data.sync;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.ChannelBuilder;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.SimpleChannel;
import woowz.lib.survivaltools.Base;

public class ModSync {
    private static SimpleChannel INSTANCE;

    public static void register(){
        INSTANCE = ChannelBuilder.named(
                ResourceLocation.fromNamespaceAndPath(Base.ModID,"main"))
                .serverAcceptedVersions((status,version)-> true)
                .clientAcceptedVersions((status,version)-> true)
                .networkProtocolVersion(1)
                .simpleChannel();

        /* CLIENT -> SERVER */
        INSTANCE.messageBuilder(ModPacket.class, NetworkDirection.PLAY_TO_SERVER)
                .encoder(ModPacket::encode)
                .decoder(ModPacket::new)
                .consumerMainThread(ModPacket::handle)
                .add();

        /* SERVER -> CLIENT */
        INSTANCE.messageBuilder(ModPacket2.class, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(ModPacket2::encode)
                .decoder(ModPacket2::new)
                .consumerMainThread(ModPacket2::handle)
                .add();
    }

    public static <MSG> void sendToServer(MSG msg){
        INSTANCE.send(msg, PacketDistributor.SERVER.noArg());
    }
    /*public static <MSG> void sendToPlayer(MSG msg){
        INSTANCE.send(msg,PacketDistributor.ALL.noArg());
    }*/
    public static <MSG> void sendToPlayer(ServerPlayer player,MSG msg){
        INSTANCE.send(msg,PacketDistributor.PLAYER.with(player));
    }
}
