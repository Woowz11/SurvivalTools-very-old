package woowz.lib.survivaltools.data;

import com.mojang.logging.LogUtils;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraftforge.common.util.NonNullConsumer;
import woowz.lib.survivaltools.customcomponents.datastorage.GlobalDataStorage;
import woowz.lib.survivaltools.data.providers.GlobalDataProvider;

public class GlobalData {
    public GlobalDataStorage info = new GlobalDataStorage();
    public static GlobalDataStorage clientinfo = new GlobalDataStorage();

    /*======================================================================*/

    private static void RunInOverworld(Level level, NonNullConsumer<GlobalData> func){
        if(level.dimension().location().toString().equals("minecraft:overworld")){
            level.getCapability(GlobalDataProvider.GLOBAL_DATA).ifPresent(func);
        }else{
            LogUtils.getLogger().error("Can't work with GLOBALDATA because level is ["+level.dimension().location().toString()+"]!");
        }
    }

    /* Вызывать каждый раз когда нужно получить или редактировать информацию */
    public static void Run(MinecraftServer server, NonNullConsumer<GlobalData> func){
        RunInOverworld((Level)server.overworld(),func);
    }
    public static void Run(Level level, NonNullConsumer<GlobalData> func){
        if(level.getServer()==null){
            RunInOverworld(level,func);
        }else{
            Run(level.getServer(),func);
        }
    }
    public static void Run(Player player, NonNullConsumer<GlobalData> func){
        if(player.getServer()==null){
            Run(player.level(), func);
        }else {
            Run(player.getServer(), func);
        }
    }
    public static void Run(CommandSourceStack css, NonNullConsumer<GlobalData> func){
        Run(css.getServer(),func);
    }

    public void copyFrom(GlobalData old){
        info.copyFrom(info,old.info);
    }

    public void saveNBTData(CompoundTag tag){
        info.saveNBTData(info,tag);
    }

    public void loadNBTData(CompoundTag tag){
        info.loadNBTData(info,tag);
    }
}
