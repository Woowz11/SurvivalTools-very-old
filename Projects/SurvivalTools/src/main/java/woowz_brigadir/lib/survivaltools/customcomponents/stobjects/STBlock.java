package woowz_brigadir.lib.survivaltools.customcomponents.stobjects;

import woowz_brigadir.lib.survivaltools.customcomponents.*;

public class STBlock extends STItem {
    public final BlockInfo BInfo;
    public final BlockGenerator Generator;
    public final boolean IsGenerator;

    private static final String BaseTexturePosition = "block/debug/new";

    public STBlock(ID_R_E name, TextureInfo texture, BlockInfo info, ItemInfo iinfo, BlockGenerator generator){
        super(generator==null?name:name.Add(false,"[Генератор] ","[Generator] "),texture==null?new TextureInfo(BaseTexturePosition):texture,iinfo);
        BInfo = (info==null?new BlockInfo(null):info);
        Generator = generator;
        IsGenerator = generator!=null;
    }
    public STBlock(ID_R_E name, TextureInfo texture, BlockInfo info, ItemInfo iinfo){
        this(name,texture,info,iinfo,null);
    }
    public STBlock(ID_R_E name, TextureInfo texture, BlockInfo info){
        this(name,texture,info,null,null);
    }
    public STBlock(ID_R_E name, BlockInfo info){
        this(name,null,info,null,null);
    }
    public STBlock(ID_R_E name, TextureInfo texture){
        this(name,texture,null,null,null);
    }
    public STBlock(ID_R_E name){
        this(name,null,null,null,null);
    }

    public STBlock(ID_R_E name, TextureInfo texture, ItemInfo iinfo, BlockGenerator generator){
        this(name,texture,null,iinfo,generator);
    }
    public STBlock(ID_R_E name, TextureInfo texture, BlockGenerator generator){
        this(name,texture,null,null,generator);
    }
}
