package woowz.lib.survivaltools.customcomponents.datastorage;

import net.minecraft.network.FriendlyByteBuf;
import woowz.lib.survivaltools.enums.ProjectTypes;

public class GlobalDataStorage extends DataStorage {
    public GlobalDataStorage() {}

    /* Тип проекта */
    public ProjectTypes ProjectType = ProjectTypes.Empty;
    /* Включён режим строительства? */
    public boolean BuildMode = true;

    /*======================================================================*/

    /* Записать */
    public static void Encode(FriendlyByteBuf buffer, GlobalDataStorage target){
        buffer.writeBoolean(target.BuildMode);
    }

    /* Прочесть */
    public static GlobalDataStorage Decode(FriendlyByteBuf buffer){
        GlobalDataStorage result = new GlobalDataStorage();
        result.BuildMode = buffer.readBoolean();
        return result;
    }
}
