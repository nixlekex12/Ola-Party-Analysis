package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ShakeSvgaType extends Enum<ShakeSvgaType> implements WireEnum {
    private static final /* synthetic */ ShakeSvgaType[] $VALUES = null;
    public static final ProtoAdapter<ShakeSvgaType> ADAPTER = null;
    public static final ShakeSvgaType ShakeSvga1 = null;
    public static final ShakeSvgaType ShakeSvga2 = null;
    public static final ShakeSvgaType ShakeSvga3 = null;
    public static final ShakeSvgaType ShakeSvga4 = null;
    public static final ShakeSvgaType ShakeSvga5 = null;
    public static final ShakeSvgaType ShakeSvgaNone = null;
    public static final ShakeSvgaType UNRECOGNIZED = null;
    private final int value;

    static {
        ShakeSvgaType r0 = new ShakeSvgaType("ShakeSvgaNone", 0, 0);
        ShakeSvgaNone = r0;
        ShakeSvgaType r1 = new ShakeSvgaType("ShakeSvga1", 1, 1);
        ShakeSvga1 = r1;
        ShakeSvgaType r3 = new ShakeSvgaType("ShakeSvga2", 2, 2);
        ShakeSvga2 = r3;
        ShakeSvgaType r5 = new ShakeSvgaType("ShakeSvga3", 3, 3);
        ShakeSvga3 = r5;
        ShakeSvgaType r7 = new ShakeSvgaType("ShakeSvga4", 4, 4);
        ShakeSvga4 = r7;
        ShakeSvgaType r9 = new ShakeSvgaType("ShakeSvga5", 5, 5);
        ShakeSvga5 = r9;
        ShakeSvgaType r11 = new ShakeSvgaType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ShakeSvgaType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ShakeSvgaType.class);
    }

    private ShakeSvgaType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ShakeSvgaType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return ShakeSvga5;
    L18:
        return ShakeSvga4;
    L20:
        return ShakeSvga3;
    L22:
        return ShakeSvga2;
    L24:
        return ShakeSvga1;
    L26:
        return ShakeSvgaNone;
    }

    public static ShakeSvgaType valueOf(String r1) {
        return (ShakeSvgaType) Enum.valueOf(ShakeSvgaType.class, r1);
    }

    public static ShakeSvgaType[] values() {
        return (ShakeSvgaType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
