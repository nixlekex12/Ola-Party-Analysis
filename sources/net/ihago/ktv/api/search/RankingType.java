package net.ihago.ktv.api.search;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RankingType extends Enum<RankingType> implements WireEnum {
    private static final /* synthetic */ RankingType[] $VALUES = null;
    public static final ProtoAdapter<RankingType> ADAPTER = null;
    public static final RankingType UNRECOGNIZED = null;
    public static final RankingType kRankingAll = null;
    public static final RankingType kRankingMonth = null;
    public static final RankingType kRankingWeek = null;
    private final int value;

    static {
        RankingType r0 = new RankingType("kRankingAll", 0, 0);
        kRankingAll = r0;
        RankingType r1 = new RankingType("kRankingWeek", 1, 1);
        kRankingWeek = r1;
        RankingType r3 = new RankingType("kRankingMonth", 2, 2);
        kRankingMonth = r3;
        RankingType r5 = new RankingType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RankingType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RankingType.class);
    }

    private RankingType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RankingType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return kRankingMonth;
    L12:
        return kRankingWeek;
    L14:
        return kRankingAll;
    }

    public static RankingType valueOf(String r1) {
        return (RankingType) Enum.valueOf(RankingType.class, r1);
    }

    public static RankingType[] values() {
        return (RankingType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
