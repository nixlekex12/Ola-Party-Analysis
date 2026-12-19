package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum MallType extends Enum<MallType> implements WireEnum {
    private static final /* synthetic */ MallType[] $VALUES = null;
    public static final ProtoAdapter<MallType> ADAPTER = null;
    public static final MallType UNRECOGNIZED = null;
    public static final MallType kLudoExtra = null;
    public static final MallType kLudoStreak = null;
    public static final MallType kMallExchange = null;
    public static final MallType kMallTreasure = null;
    private final int value;

    static {
        MallType r0 = new MallType("kMallExchange", 0, 0);
        kMallExchange = r0;
        MallType r1 = new MallType("kMallTreasure", 1, 1);
        kMallTreasure = r1;
        MallType r3 = new MallType("kLudoStreak", 2, 2);
        kLudoStreak = r3;
        MallType r5 = new MallType("kLudoExtra", 3, 3);
        kLudoExtra = r5;
        MallType r7 = new MallType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new MallType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(MallType.class);
    }

    private MallType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MallType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return kLudoExtra;
    L14:
        return kLudoStreak;
    L16:
        return kMallTreasure;
    L18:
        return kMallExchange;
    }

    public static MallType valueOf(String r1) {
        return (MallType) Enum.valueOf(MallType.class, r1);
    }

    public static MallType[] values() {
        return (MallType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
