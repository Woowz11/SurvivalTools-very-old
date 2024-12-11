package woowz_brigadir.lib.survivaltools;

import woowz_brigadir.lib.survivaltools.customcomponents.BlockInfo;
import woowz_brigadir.lib.survivaltools.customcomponents.stobjects.STBlock;

public class Categories {
    private static void ADD(int category, String ID){
        switch (category){
            case 1: Resources.CATEGORY_NatBlocks.add(ID);
                break;
            case 2: Resources.CATEGORY_NatBlocksPlus.add(ID);
                break;
            case 3: Resources.CATEGORY_BildBlocks.add(ID);
                break;
            case 4: Resources.CATEGORY_BildBlocksPlus.add(ID);
                break;
            case 5: Resources.CATEGORY_InterBlocks.add(ID);
                break;
            case 6: Resources.CATEGORY_Resources.add(ID);
                break;
            case 7: Resources.CATEGORY_FoodDrinkMed.add(ID);
                break;
            case 8: Resources.CATEGORY_ToolsWeapons.add(ID);
                break;
            case 9: Resources.CATEGORY_Clothes.add(ID);
                break;
            case 10: Resources.CATEGORY_Debug.add(ID);
                break;
            case 11: Resources.CATEGORY_Debug.add(ID);
                break;
        }

        if(Resources.BLOCKS_INFO.get(ID)!=null){
            STBlock info = Resources.BLOCKS_INFO.get(ID);
            if(info.BInfo!=null){
                BlockInfo i = info.BInfo;
                if(i.ExtraBlocks.CreateStairs){
                    ADD(category,ID+"_stairs");
                }
                if(i.ExtraBlocks.CreateSlab){
                    ADD(category,ID+"_slab");
                }
            }
        }
    }

    public static void CREATE_CATEGORIES(){
        /* Натуральные блоки */

        /* Натуральные блоки + */

        /* Строительные блоки */
        ADD(3,"concrete_block");

        /* Строительные блоки + */

        /* Интерактивные блоки */

        /* Ресурсы */

        /* Потребляемое */

        /* Инструменты и оружие */

        /* Одежда */

        /* Генераторы */
        ADD(11,"generator_backrooms_carpet");
        ADD(11,"generator_backrooms_wall");
        ADD(11,"generator_backrooms_ceiling");

        /* Отладка */
        ADD(10,"debug_admin");
        ADD(10,"debug_notfound");
        ADD(10,"debug_unfinishedzone");
        ADD(10,"debug_wip");
        ADD(10,"debug_test_block");
        ADD(10,"debug_test");
    }
}
