package woowz.lib.survivaltools;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;
import woowz.lib.survivaltools.commands.STComDimension;
import woowz.lib.survivaltools.commands.STComRegisterServer;
import woowz.lib.survivaltools.commands.STComSetPlayerData;
import woowz.lib.survivaltools.commands.STComSetPlayerDebugOverlay;
import woowz.lib.survivaltools.customcomponents.*;
import woowz.lib.survivaltools.customcomponents.stobjects.STBlock;
import woowz.lib.survivaltools.customcomponents.stobjects.STItem;
import woowz.lib.survivaltools.register.MBLOCKS;
import woowz.lib.survivaltools.register.MITEMS;

import java.util.*;
import java.util.function.Consumer;

public class Resources {
    /*

    при изменениях этого файла...
    УДАЛИТЬ generated/resources/assets/*
    СНАЧАЛА ЗАПУСТИТЬ : runData
    ПОТОМ             : runClient

    */

    /* Блоки */
    public static final List<STBlock> BLOCKS = new ArrayList<>(Arrays.asList(

            /* Отладочные блоки */
            new STBlock(new ID_R_E("debug_notfound","Не найденный блок!","Block not Found!"),
                    new TextureInfo("block/debug/notfound"),
                    null,
                    new ItemInfo(new ItemTooltip("Этот блок заменяет блоки ID которых не были найдены на карте!","This block replaces blocks whose ID were not found on the map!"))),

            new STBlock(new ID_R_E("debug_admin","Админский блок","Admin Block"),
                    new TextureInfo("block/debug/admin"),
                    null,
                    new ItemInfo(new ItemTooltip("Обозначает админскую зону (возможно задумка в будущем изменится)","Indicates the admin area (the idea may change in the future)"))),

            new STBlock(new ID_R_E("debug_wip","В разработке","Work in Progress"),
                    new TextureInfo("block/debug/wip"),
                    new BlockInfo(null, new BlockExtraBlocks(true)),
                    new ItemInfo(new ItemTooltip("Этот блок обозначает что место в разработке, или он собой заменяет ещё не созданные блоки и объекты","This block indicates that the place is under development, or it replaces blocks and objects that have not yet been created"))),

            new STBlock(new ID_R_E("debug_unfinishedzone","Незавершённая зона","Unfinished Zone"),
                    new TextureInfo("block/debug/unfinishedzone"),
                    null,
                    new ItemInfo(new ItemTooltip("Обозначает недостроенную зону","Indicates an unfinished area"))),


            new STBlock(new ID_R_E("debug_test_block","Тестовый блок","Test Block"),
                    new BlockInfo(null, new BlockExtraBlocks(true))),

            /* Генераторы */
            new STBlock(new ID_R_E("generator_backrooms_wall","Backrooms стена","Backrooms Wall"),
                    new TextureInfo("block/generator/backrooms_wall"),
                    new ItemInfo(new ItemTooltip("Генерирует стену Level 0","Generates a wall Level 0")),
                    new BlockGenerator(new ArrayList<>(Arrays.asList(
                            new BGRandomB("debug_test")
                    )))),

            new STBlock(new ID_R_E("generator_backrooms_ceiling","Backrooms потолок","Backrooms Ceiling"),
                    new TextureInfo("block/generator/backrooms_ceiling"),
                    new ItemInfo(new ItemTooltip("Генерирует ковёр Level 0","Generates a ceiling Level 0")),
                    new BlockGenerator(new ArrayList<>(Arrays.asList(
                            new BGRandomB("debug_test"),
                            new BGRandomB("debug_wip")
                    )))),

            new STBlock(new ID_R_E("generator_backrooms_carpet","Backrooms ковёр","Backrooms Carpet"),
                    new TextureInfo("block/generator/backrooms_carpet"),
                    new ItemInfo(new ItemTooltip("Генерирует ковёр Level 0","Generates a carpet Level 0")),
                    new BlockGenerator(new ArrayList<>(Arrays.asList(
                            new BGRandomB("debug_test",90),
                            new BGRandomB("debug_wip",5)
                    )))),


            /* Строительные блоки */
            new STBlock(new ID_R_E("concrete_block","Бетон","Concrete"),
                    new TextureInfo("block/concrete/0"),
                    new BlockInfo(RE.MAT_CONCRETE, new BlockExtraBlocks(true)))

    ));

    /* Предметы */
    public static final List<STItem> ITEMS = new ArrayList<>(Arrays.asList(

            new STItem(new ID_R_E("debug_test","Тестовый предмет","Test Item"))

    ));

    /* Биомы */
    public static final List<String> BIOMES = new ArrayList<>(Arrays.asList(
            "backrooms"
    ));

    /* Измерения */
    public static final List<String> DIMENSIONS = new ArrayList<>(Arrays.asList(
            "backrooms"
    ));

    /* Команды */
    public static final List<Consumer<CommandDispatcher<CommandSourceStack>>> COMMANDS = new ArrayList<>(Arrays.asList(
            STComDimension.register, STComRegisterServer.register, STComSetPlayerData.register, STComSetPlayerDebugOverlay.register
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
