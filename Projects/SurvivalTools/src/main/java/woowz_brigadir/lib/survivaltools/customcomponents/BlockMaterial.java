package woowz_brigadir.lib.survivaltools.customcomponents;

import woowz_brigadir.lib.survivaltools.enums.*;

public class BlockMaterial {
    public final BlockType Type;
    public final BlockInsideType InsideType;
    public final BlockHardness Hardness;
    public final BlockFlammability Flammability;
    public final BlockEC           EConductivity;
    public final BlockMagic Magic;

    public BlockMaterial(BlockType type, BlockInsideType inside, BlockHardness hardness, BlockFlammability flam, BlockEC elcond, BlockMagic magic){
        Type          = (type!=null?type:BlockType.UNKNOWN);
        InsideType    = (inside!=null?inside:BlockInsideType.FULL);
        Hardness      = (hardness!=null?hardness:BlockHardness.GenerateAutomatical);
        Flammability  = (flam!=null?flam:BlockFlammability.GenerateAutomatical);
        EConductivity = (elcond!=null?elcond:BlockEC.GenerateAutomatical);
        Magic         = (magic!=null?magic:BlockMagic.Normal);
    }
    public BlockMaterial(BlockType type, BlockInsideType inside, BlockHardness hardness, BlockFlammability flam, BlockEC elcond){
        this(type,inside,hardness,flam,elcond,null);
    }
    public BlockMaterial(BlockType type, BlockInsideType inside, BlockHardness hardness, BlockFlammability flam){
        this(type,inside,hardness,flam,null,null);
    }
    public BlockMaterial(BlockType type, BlockInsideType inside, BlockHardness hardness){
        this(type,inside,hardness,null,null,null);
    }
    public BlockMaterial(BlockType type, BlockInsideType inside){
        this(type,inside,null,null,null,null);
    }
    public BlockMaterial(BlockType type){
        this(type,null,null,null,null,null);
    }
    public BlockMaterial(){
        this(null,null,null,null,null,null);
    }
}
