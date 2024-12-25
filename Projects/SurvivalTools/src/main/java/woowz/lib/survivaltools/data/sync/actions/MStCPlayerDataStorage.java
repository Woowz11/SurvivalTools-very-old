package woowz.lib.survivaltools.data.sync.actions;

import net.minecraft.client.Minecraft;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.event.network.CustomPayloadEvent;
import woowz.lib.survivaltools.customcomponents.datastorage.GlobalDataStorage;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataPermanentStorage;
import woowz.lib.survivaltools.customcomponents.datastorage.PlayerDataStorage;
import woowz.lib.survivaltools.data.GlobalData;
import woowz.lib.survivaltools.data.PlayerData;
import woowz.lib.survivaltools.data.PlayerDataPermanent;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class MStCPlayerDataStorage extends MAction {
    private Map<String,PlayerDataStorage> pds;
    private Map<String,PlayerDataPermanentStorage> pdps;
    private final GlobalDataStorage gd;
    public MStCPlayerDataStorage(Map<String,PlayerDataStorage> p1, Map<String,PlayerDataPermanentStorage> p2, GlobalDataStorage p3){
        super();
        this.pds = p1;
        this.pdps = p2;
        this.gd = p3;
    }

    public MStCPlayerDataStorage(FriendlyByteBuf buffer){
        this(buffer.readMap(FriendlyByteBuf::readUtf,PlayerDataStorage::Decode),buffer.readMap(FriendlyByteBuf::readUtf,PlayerDataPermanentStorage::Decode),GlobalDataStorage.Decode(buffer));
    }

    public void encode(FriendlyByteBuf buffer){
        buffer.writeMap(pds,FriendlyByteBuf::writeUtf,PlayerDataStorage::Encode);
        buffer.writeMap(pdps,FriendlyByteBuf::writeUtf,PlayerDataPermanentStorage::Encode);
        GlobalDataStorage.Encode(buffer,gd);
    }

    public void handle(CustomPayloadEvent.Context context){
        context.enqueueWork(()->{
            String plrname = Minecraft.getInstance().player.getDisplayName().getString();
            PlayerData.clientinfos = pds;
            PlayerDataPermanent.clientinfos = pdps;
            PlayerDataPermanent.clientinfo = pdps.get(plrname);
            PlayerData.clientinfo = pds.get(plrname);
            GlobalData.clientinfo = gd;
        });
        context.setPacketHandled(true);
    }
}
