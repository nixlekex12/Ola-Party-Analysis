package net.ihago.money.api.mpl;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum SourceType extends Enum<SourceType> implements WireEnum {
    private static final /* synthetic */ SourceType[] $VALUES = null;
    public static final ProtoAdapter<SourceType> ADAPTER = null;
    public static final SourceType SourceTypeCashOut = null;
    public static final SourceType SourceTypeEntranceFee = null;
    public static final SourceType SourceTypeFirstPlayAward = null;
    public static final SourceType SourceTypeRankAward = null;
    public static final SourceType SourceTypeReward = null;
    public static final SourceType SourceTypeTurntable = null;
    public static final SourceType UNRECOGNIZED = null;
    private final int value;

    static {
        SourceType r0 = new SourceType("SourceTypeEntranceFee", 0, 0);
        SourceTypeEntranceFee = r0;
        SourceType r1 = new SourceType("SourceTypeReward", 1, 1);
        SourceTypeReward = r1;
        SourceType r3 = new SourceType("SourceTypeCashOut", 2, 2);
        SourceTypeCashOut = r3;
        SourceType r5 = new SourceType("SourceTypeTurntable", 3, 3);
        SourceTypeTurntable = r5;
        SourceType r7 = new SourceType("SourceTypeFirstPlayAward", 4, 4);
        SourceTypeFirstPlayAward = r7;
        SourceType r9 = new SourceType("SourceTypeRankAward", 5, 5);
        SourceTypeRankAward = r9;
        SourceType r11 = new SourceType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new SourceType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(SourceType.class);
    }

    private SourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SourceType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return SourceTypeRankAward;
    L18:
        return SourceTypeFirstPlayAward;
    L20:
        return SourceTypeTurntable;
    L22:
        return SourceTypeCashOut;
    L24:
        return SourceTypeReward;
    L26:
        return SourceTypeEntranceFee;
    }

    public static SourceType valueOf(String r1) {
        return (SourceType) Enum.valueOf(SourceType.class, r1);
    }

    public static SourceType[] values() {
        return (SourceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
