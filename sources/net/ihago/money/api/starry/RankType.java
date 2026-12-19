package net.ihago.money.api.starry;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RankType extends Enum<RankType> implements WireEnum {
    private static final /* synthetic */ RankType[] $VALUES = null;
    public static final ProtoAdapter<RankType> ADAPTER = null;
    public static final RankType RANK_NONE = null;
    public static final RankType RANK_STARRY_TOTAL = null;
    public static final RankType RANK_STARRY_VALUE = null;
    public static final RankType RANK_STARRY_VALUE_RECOVER = null;
    public static final RankType UNRECOGNIZED = null;
    private final int value;

    static {
        RankType r0 = new RankType("RANK_NONE", 0, 0);
        RANK_NONE = r0;
        RankType r1 = new RankType("RANK_STARRY_VALUE", 1, 1);
        RANK_STARRY_VALUE = r1;
        RankType r3 = new RankType("RANK_STARRY_TOTAL", 2, 2);
        RANK_STARRY_TOTAL = r3;
        RankType r5 = new RankType("RANK_STARRY_VALUE_RECOVER", 3, 3);
        RANK_STARRY_VALUE_RECOVER = r5;
        RankType r7 = new RankType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new RankType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(RankType.class);
    }

    private RankType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RankType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return RANK_STARRY_VALUE_RECOVER;
    L14:
        return RANK_STARRY_TOTAL;
    L16:
        return RANK_STARRY_VALUE;
    L18:
        return RANK_NONE;
    }

    public static RankType valueOf(String r1) {
        return (RankType) Enum.valueOf(RankType.class, r1);
    }

    public static RankType[] values() {
        return (RankType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
