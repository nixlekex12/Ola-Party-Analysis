package net.ihago.money.api.charm;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RankType extends Enum<RankType> implements WireEnum {
    private static final /* synthetic */ RankType[] $VALUES = null;
    public static final ProtoAdapter<RankType> ADAPTER = null;
    public static final RankType UNRECOGNIZED = null;
    public static final RankType kLiveCharm = null;
    public static final RankType kLiveStar = null;
    public static final RankType kPartyCharm = null;
    public static final RankType kPartyContribution = null;
    public static final RankType kRankTypeNone = null;
    private final int value;

    static {
        RankType r0 = new RankType("kRankTypeNone", 0, 0);
        kRankTypeNone = r0;
        RankType r1 = new RankType("kPartyCharm", 1, 1);
        kPartyCharm = r1;
        RankType r3 = new RankType("kPartyContribution", 2, 2);
        kPartyContribution = r3;
        RankType r5 = new RankType("kLiveCharm", 3, 3);
        kLiveCharm = r5;
        RankType r7 = new RankType("kLiveStar", 4, 4);
        kLiveStar = r7;
        RankType r9 = new RankType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new RankType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(RankType.class);
    }

    private RankType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RankType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return kLiveStar;
    L16:
        return kLiveCharm;
    L18:
        return kPartyContribution;
    L20:
        return kPartyCharm;
    L22:
        return kRankTypeNone;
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
