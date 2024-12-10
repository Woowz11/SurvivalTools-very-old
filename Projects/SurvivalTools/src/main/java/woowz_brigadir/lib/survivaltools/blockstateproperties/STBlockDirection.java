package woowz_brigadir.lib.survivaltools.blockstateproperties;

import net.minecraft.util.StringRepresentable;

public enum STBlockDirection implements StringRepresentable {
    TOP("top"),
    BOTTOM("bottom"),
    RIGHT("right"),
    LEFT("left"),
    FRONT("front"),
    BACK("back");

    private final String name;

    private STBlockDirection(final String str) {
        this.name = str;
    }

    public String toString() {
        return this.name;
    }

    public String getSerializedName() {
        return this.name;
    }
}
