package woowz.lib.survivaltools.data.sync;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.event.network.CustomPayloadEvent;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataPermanentStorage;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataStorage;
import woowz.lib.survivaltools.data.PlayerData;
import woowz.lib.survivaltools.data.PlayerDataPermanent;

public class MServerToClient {
    private final PlayerDataStorage pds;
    private final PlayerDataPermanentStorage pdps;
    public MServerToClient(PlayerDataStorage p1, PlayerDataPermanentStorage p2){
        this.pds = p1;
        this.pdps = p2;
    }

    public MServerToClient(FriendlyByteBuf buffer){
        this(PlayerDataStorage.Decode(buffer),PlayerDataPermanentStorage.Decode(buffer));
    }

    public void encode(FriendlyByteBuf buffer){
        PlayerDataStorage.Encode(buffer,pds);
        PlayerDataPermanentStorage.Encode(buffer,pdps);
    }

    public void handle(CustomPayloadEvent.Context context){
        context.enqueueWork(()->{
            PlayerDataPermanent.clientinfo = pdps;
            PlayerData.clientinfo = pds;
        });
        context.setPacketHandled(true);
    }
}
