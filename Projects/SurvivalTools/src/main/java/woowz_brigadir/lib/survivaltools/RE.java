package woowz_brigadir.lib.survivaltools;

import woowz_brigadir.lib.survivaltools.customcomponents.BlockMaterial;
import woowz_brigadir.lib.survivaltools.enums.*;

public class RE {
    /* Материалы */
    public static final BlockMaterial MAT_DEBUG    = new BlockMaterial(BlockType.UNKNOWN , BlockInsideType.FULL, BlockHardness.Unbreakable, BlockFlammability.DoesntBurn, BlockEC.None);
    public static final BlockMaterial MAT_CONCRETE = new BlockMaterial(BlockType.CONCRETE, BlockInsideType.FULL, BlockHardness.likeSTONE  , BlockFlammability.DoesntBurn, BlockEC.None);
}
