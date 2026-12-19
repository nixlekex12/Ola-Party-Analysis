package net.ihago.money.api.appconfigcenter;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ShakeContinueType extends Enum<ShakeContinueType> implements WireEnum {
    private static final /* synthetic */ ShakeContinueType[] $VALUES = null;
    public static final ProtoAdapter<ShakeContinueType> ADAPTER = null;
    public static final ShakeContinueType ShakeContinueAlways = null;
    public static final ShakeContinueType ShakeContinueNone = null;
    public static final ShakeContinueType ShakeContinueSeconds = null;
    public static final ShakeContinueType UNRECOGNIZED = null;
    private final int value;

    static {
        ShakeContinueType r0 = new ShakeContinueType("ShakeContinueNone", 0, 0);
        ShakeContinueNone = r0;
        ShakeContinueType r1 = new ShakeContinueType("ShakeContinueAlways", 1, 1);
        ShakeContinueAlways = r1;
        ShakeContinueType r3 = new ShakeContinueType("ShakeContinueSeconds", 2, 2);
        ShakeContinueSeconds = r3;
        ShakeContinueType r5 = new ShakeContinueType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new ShakeContinueType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(ShakeContinueType.class);
    }

    private ShakeContinueType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ShakeContinueType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return ShakeContinueSeconds;
    L12:
        return ShakeContinueAlways;
    L14:
        return ShakeContinueNone;
    }

    public static ShakeContinueType valueOf(String r1) {
        return (ShakeContinueType) Enum.valueOf(ShakeContinueType.class, r1);
    }

    public static ShakeContinueType[] values() {
        return (ShakeContinueType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
