package net.ihago.money.api.partylive;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EntranceBgType extends Enum<EntranceBgType> implements WireEnum {
    private static final /* synthetic */ EntranceBgType[] $VALUES = null;
    public static final ProtoAdapter<EntranceBgType> ADAPTER = null;
    public static final EntranceBgType UNRECOGNIZED = null;
    public static final EntranceBgType kUriBgTypeFirst = null;
    public static final EntranceBgType kUriBgTypeFourth = null;
    public static final EntranceBgType kUriBgTypeNone = null;
    public static final EntranceBgType kUriBgTypeSecond = null;
    public static final EntranceBgType kUriBgTypeThird = null;
    private final int value;

    static {
        EntranceBgType r0 = new EntranceBgType("kUriBgTypeNone", 0, 0);
        kUriBgTypeNone = r0;
        EntranceBgType r1 = new EntranceBgType("kUriBgTypeFirst", 1, 1);
        kUriBgTypeFirst = r1;
        EntranceBgType r3 = new EntranceBgType("kUriBgTypeSecond", 2, 2);
        kUriBgTypeSecond = r3;
        EntranceBgType r5 = new EntranceBgType("kUriBgTypeThird", 3, 3);
        kUriBgTypeThird = r5;
        EntranceBgType r7 = new EntranceBgType("kUriBgTypeFourth", 4, 4);
        kUriBgTypeFourth = r7;
        EntranceBgType r9 = new EntranceBgType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new EntranceBgType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(EntranceBgType.class);
    }

    private EntranceBgType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EntranceBgType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kUriBgTypeFourth;
    L16:
        return kUriBgTypeThird;
    L18:
        return kUriBgTypeSecond;
    L20:
        return kUriBgTypeFirst;
    L22:
        return kUriBgTypeNone;
    }

    public static EntranceBgType valueOf(String r1) {
        return (EntranceBgType) Enum.valueOf(EntranceBgType.class, r1);
    }

    public static EntranceBgType[] values() {
        return (EntranceBgType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
