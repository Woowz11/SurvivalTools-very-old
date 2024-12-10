package woowz_brigadir.lib.survivaltools.blockstateproperties;

import net.minecraft.util.StringRepresentable;

public enum STBlockDirectionRotation implements StringRepresentable {
    TOP_F("top_f"),
    TOP_B("top_b"),
    TOP_R("top_r"),
    TOP_L("top_l"),
    BOTTOM_F("bottom_f"),
    BOTTOM_B("bottom_b"),
    BOTTOM_R("bottom_r"),
    BOTTOM_L("bottom_l"),
    RIGHT("right"),
    LEFT("left"),
    FRONT("front"),
    BACK("back");

    private final String name;

    private STBlockDirectionRotation(final String str) {
        this.name = str;
    }

    public String toString() {
        return this.name;
    }

    public String getSerializedName() {
        return this.name;
    }
}
