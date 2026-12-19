package net.ihago.act.api.goldcoingame;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum GoldCoinGradeType extends Enum<GoldCoinGradeType> implements WireEnum {
    private static final /* synthetic */ GoldCoinGradeType[] $VALUES = null;
    public static final ProtoAdapter<GoldCoinGradeType> ADAPTER = null;
    public static final GoldCoinGradeType GOLD_COIN_GRADE_HIGHER = null;
    public static final GoldCoinGradeType GOLD_COIN_GRADE_LOWER = null;
    public static final GoldCoinGradeType GOLD_COIN_GRADE_NONE = null;
    public static final GoldCoinGradeType UNRECOGNIZED = null;
    private final int value;

    static {
        GoldCoinGradeType r0 = new GoldCoinGradeType("GOLD_COIN_GRADE_NONE", 0, 0);
        GOLD_COIN_GRADE_NONE = r0;
        GoldCoinGradeType r1 = new GoldCoinGradeType("GOLD_COIN_GRADE_LOWER", 1, 1);
        GOLD_COIN_GRADE_LOWER = r1;
        GoldCoinGradeType r3 = new GoldCoinGradeType("GOLD_COIN_GRADE_HIGHER", 2, 2);
        GOLD_COIN_GRADE_HIGHER = r3;
        GoldCoinGradeType r5 = new GoldCoinGradeType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new GoldCoinGradeType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(GoldCoinGradeType.class);
    }

    private GoldCoinGradeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static GoldCoinGradeType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return GOLD_COIN_GRADE_HIGHER;
    L12:
        return GOLD_COIN_GRADE_LOWER;
    L14:
        return GOLD_COIN_GRADE_NONE;
    }

    public static GoldCoinGradeType valueOf(String r1) {
        return (GoldCoinGradeType) Enum.valueOf(GoldCoinGradeType.class, r1);
    }

    public static GoldCoinGradeType[] values() {
        return (GoldCoinGradeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
