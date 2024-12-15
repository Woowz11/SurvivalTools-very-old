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
        INSTANCE.messageBuilder(MClientToServer.class, NetworkDirection.PLAY_TO_SERVER)
                .encoder(MClientToServer::encode)
                .decoder(MClientToServer::new)
                .consumerMainThread(MClientToServer::handle)
                .add();

        /* SERVER -> CLIENT */
        INSTANCE.messageBuilder(MServerToClient.class, NetworkDirection.PLAY_TO_CLIENT)
                .encoder(MServerToClient::encode)
                .decoder(MServerToClient::new)
                .consumerMainThread(MServerToClient::handle)
                .add();
    }

    public static <MSG> void ClientToServer(MSG msg){
        INSTANCE.send(msg, PacketDistributor.SERVER.noArg());
    }
    public static <MSG> void ServerToClient(ServerPlayer player,MSG msg){
        INSTANCE.send(msg,PacketDistributor.PLAYER.with(player));
    }
}
