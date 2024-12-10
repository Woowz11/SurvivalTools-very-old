package woowz_brigadir.lib.survivaltools;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;
import woowz_brigadir.lib.survivaltools.customcomponents.BlockExtraBlocks;
import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;
import woowz_brigadir.lib.survivaltools.customcomponents.ID_R_E;
import woowz_brigadir.lib.survivaltools.customcomponents.TextureInfo;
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
            /* Отладочные блоки */
            new STBlock(new ID_R_E("debug_notfound","Не найденный блок!","Block not found!"),
                    new TextureInfo("block/debug/notfound")),
            new STBlock(new ID_R_E("debug_test_block","Тестовый блок","Test block"),
                    new BlockInfo(null, new BlockExtraBlocks(true))),

            /* Строительные блоки */
            new STBlock(new ID_R_E("concrete_block","Бетон","Concrete"),
                    new TextureInfo("block/concrete/0"),
                    new BlockInfo(RE.MAT_CONCRETE, new BlockExtraBlocks(true)))
    ));
    public static final List<STItem> ITEMS = new ArrayList<>(Arrays.asList(
            new STItem(new ID_R_E("debug_test","Тестовый предмет","Test item"))
    ));

    /*======================================================================*/

    /* Иного вида список */
    public static Map<String, STBlock> BLOCKS_INFO = new HashMap<>();
    public static Map<String, STItem> ITEMS_INFO = new HashMap<>();

    /* Зарегестрированные объекты */
    public static Map<String, RegistryObject<Block>> REGISTERED_BLOCKS = new HashMap<>();
    public static Map<String, RegistryObject<Item>>  REGISTERED_ITEMS  = new HashMap<>();

    /* Категории */
    public static List<String> CATEGORY_NatBlocks      = new ArrayList<>();
    public static List<String> CATEGORY_NatBlocksPlus  = new ArrayList<>();
    public static List<String> CATEGORY_BildBlocks     = new ArrayList<>();
    public static List<String> CATEGORY_BildBlocksPlus = new ArrayList<>();
    public static List<String> CATEGORY_InterBlocks    = new ArrayList<>();
    public static List<String> CATEGORY_Resources      = new ArrayList<>();
    public static List<String> CATEGORY_FoodDrinkMed   = new ArrayList<>();
    public static List<String> CATEGORY_ToolsWeapons   = new ArrayList<>();
    public static List<String> CATEGORY_Clothes        = new ArrayList<>();
    public static List<String> CATEGORY_Debug          = new ArrayList<>();

    public static void REGISTERALL_DEFERRED(IEventBus bus){
        ITEMS.forEach(info -> {
            ITEMS_INFO.put(info.getID(),info);
            MITEMS.REGISTERITEM(info);
        });

        BLOCKS.forEach(info -> {
            BLOCKS_INFO.put(info.getID(),info);
            MBLOCKS.REGISTERBLOCK(info);
        });

        /* Регистрация предметов */
        MITEMS.REGISTER(bus);
        /* Регистрация блоков */
        MBLOCKS.REGISTER(bus);

        Categories.CREATE_CATEGORIES();
    }
}
