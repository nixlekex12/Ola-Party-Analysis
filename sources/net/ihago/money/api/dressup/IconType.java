package net.ihago.money.api.dressup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum IconType extends Enum<IconType> implements WireEnum {
    private static final /* synthetic */ IconType[] $VALUES = null;
    public static final ProtoAdapter<IconType> ADAPTER = null;
    public static final IconType ICON_TYPE_IMAGE = null;
    public static final IconType ICON_TYPE_MP4 = null;
    public static final IconType ICON_TYPE_NONE = null;
    public static final IconType ICON_TYPE_SVGA = null;
    public static final IconType UNRECOGNIZED = null;
    private final int value;

    static {
        IconType r0 = new IconType("ICON_TYPE_NONE", 0, 0);
        ICON_TYPE_NONE = r0;
        IconType r1 = new IconType("ICON_TYPE_IMAGE", 1, 1);
        ICON_TYPE_IMAGE = r1;
        IconType r3 = new IconType("ICON_TYPE_SVGA", 2, 2);
        ICON_TYPE_SVGA = r3;
        IconType r5 = new IconType("ICON_TYPE_MP4", 3, 3);
        ICON_TYPE_MP4 = r5;
        IconType r7 = new IconType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new IconType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(IconType.class);
    }

    private IconType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static IconType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return ICON_TYPE_MP4;
    L14:
        return ICON_TYPE_SVGA;
    L16:
        return ICON_TYPE_IMAGE;
    L18:
        return ICON_TYPE_NONE;
    }

    public static IconType valueOf(String r1) {
        return (IconType) Enum.valueOf(IconType.class, r1);
    }

    public static IconType[] values() {
        return (IconType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
