package woowz.lib.survivaltools.customcomponents;

import woowz.lib.survivaltools.enums.BlockGeneratorType;

import java.util.List;

public class BlockGenerator {
    public final BlockGeneratorType Type;
    public final List<BGRandomB> Blocks;
    public BlockGenerator(BlockGeneratorType type, List<BGRandomB> blocks){
        Type = (type==null?BlockGeneratorType.Random:type);
        Blocks = blocks;
    }
    public BlockGenerator(List<BGRandomB> blocks){
        this(null,blocks);
    }
}
