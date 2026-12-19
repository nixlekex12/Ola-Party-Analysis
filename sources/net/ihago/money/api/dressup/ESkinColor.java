package net.ihago.money.api.dressup;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ESkinColor extends Enum<ESkinColor> implements WireEnum {
    private static final /* synthetic */ ESkinColor[] $VALUES = null;
    public static final ProtoAdapter<ESkinColor> ADAPTER = null;
    public static final ESkinColor COLOR_BROWN = null;
    public static final ESkinColor COLOR_NONE = null;
    public static final ESkinColor COLOR_WHITE = null;
    public static final ESkinColor UNRECOGNIZED = null;
    private final int value;

    static {
        ESkinColor r0 = new ESkinColor("COLOR_NONE", 0, 0);
        COLOR_NONE = r0;
        ESkinColor r1 = new ESkinColor("COLOR_WHITE", 1, 1);
        COLOR_WHITE = r1;
        ESkinColor r3 = new ESkinColor("COLOR_BROWN", 2, 2);
        COLOR_BROWN = r3;
        ESkinColor r5 = new ESkinColor("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ESkinColor[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ESkinColor.class);
    }

    private ESkinColor(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ESkinColor fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return COLOR_BROWN;
    L12:
        return COLOR_WHITE;
    L14:
        return COLOR_NONE;
    }

    public static ESkinColor valueOf(String r1) {
        return (ESkinColor) Enum.valueOf(ESkinColor.class, r1);
    }

    public static ESkinColor[] values() {
        return (ESkinColor[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
