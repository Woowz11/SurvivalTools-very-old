package woowz_brigadir.lib.survivaltools;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;
import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.stobjects.STBlock;
import woowz_brigadir.lib.survivaltools.customcomponents.stobjects.STItem;
import woowz_brigadir.lib.survivaltools.register.MBLOCKS;
import woowz_brigadir.lib.survivaltools.register.MITEMS;

import java.util.*;

public class Resources {
    /*

    при изменениях этого файла...
    УДАЛИТЬ generated/resources/assets/*
    СНАЧАЛА ЗАПУСТИТЬ : runData
    ПОТОМ             : runClient

    */

    public static final List<STBlock> BLOCKS = new ArrayList<>(Arrays.asList(
            new STBlock(new ID_R_E("test_block","блок тупицы","studpi blick")),
            new STBlock(new ID_R_E("test_block1","блок негра","nerig blick")),
            new STBlock(new ID_R_E("test_block2","блок дубня","dubmi blick")),
            new STBlock(new ID_R_E("test_block3","блок обамы","obma blick")),
            new STBlock(new ID_R_E("test_block4","блок дебила","dibil blick"))
    ));
    public static final List<STItem> ITEMS = new ArrayList<>(Arrays.asList(
            new STItem(new ID_R_E("test","предмет говна","shit item"))
    ));

    /*======================================================================*/

    public static Map<String, RegistryObject<Block>> REGISTERED_BLOCKS = new HashMap<>();
    public static Map<String, RegistryObject<Item>> REGISTERED_ITEMS = new HashMap<>();

    public static void REGISTERALL_DEFERRED(IEventBus bus){
        ITEMS.forEach(info -> {
            MITEMS.REGISTERITEM(info);
        });

        BLOCKS.forEach(info -> {
            MBLOCKS.REGISTERBLOCK(info);
        });

        /* Регистрация предметов */
        MITEMS.REGISTER(bus);
        /* Регистрация блоков */
        MBLOCKS.REGISTER(bus);
    }
}
