package net.ihago.money.api.partylive;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RankType extends Enum<RankType> implements WireEnum {
    private static final /* synthetic */ RankType[] $VALUES = null;
    public static final ProtoAdapter<RankType> ADAPTER = null;
    public static final RankType LiveContriWeekRank = null;
    public static final RankType LiveHotHourRank = null;
    public static final RankType LiveStarWeekRank = null;
    public static final RankType PartyCharmWeekRank = null;
    public static final RankType PartyContriWeekRank = null;
    public static final RankType PartyHotHourRank = null;
    public static final RankType RankTypeDay = null;
    public static final RankType RankTypeMonth = null;
    public static final RankType RankTypeNone = null;
    public static final RankType RankTypeWeek = null;
    public static final RankType UNRECOGNIZED = null;
    private final int value;

    static {
        RankType r0 = new RankType("RankTypeNone", 0, 0);
        RankTypeNone = r0;
        RankType r1 = new RankType("RankTypeDay", 1, 1);
        RankTypeDay = r1;
        RankType r3 = new RankType("RankTypeWeek", 2, 2);
        RankTypeWeek = r3;
        RankType r5 = new RankType("RankTypeMonth", 3, 3);
        RankTypeMonth = r5;
        RankType r7 = new RankType("PartyContriWeekRank", 4, 11);
        PartyContriWeekRank = r7;
        RankType r9 = new RankType("PartyCharmWeekRank", 5, 12);
        PartyCharmWeekRank = r9;
        RankType r12 = new RankType("LiveContriWeekRank", 6, 13);
        LiveContriWeekRank = r12;
        RankType r13 = new RankType("LiveStarWeekRank", 7, 14);
        LiveStarWeekRank = r13;
        RankType r10 = new RankType("PartyHotHourRank", 8, 15);
        PartyHotHourRank = r10;
        RankType r8 = new RankType("LiveHotHourRank", 9, 16);
        LiveHotHourRank = r8;
        RankType r6 = new RankType("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r6;
        $VALUES = new RankType[]{r0, r1, r3, r5, r7, r9, r12, r13, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(RankType.class);
    }

    private RankType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RankType fromValue(int r1) {
        if (r1 == 0) goto L31;
        if (r1 == 1) goto L29;
        if (r1 == 2) goto L27;
        if (r1 == 3) goto L25;
        switch(r1) {
            case 11: goto L23;
            case 12: goto L21;
            case 13: goto L19;
            case 14: goto L17;
            case 15: goto L15;
            case 16: goto L13;
            default: goto L11;
        };
    L11:
        return UNRECOGNIZED;
    L13:
        return LiveHotHourRank;
    L15:
        return PartyHotHourRank;
    L17:
        return LiveStarWeekRank;
    L19:
        return LiveContriWeekRank;
    L21:
        return PartyCharmWeekRank;
    L23:
        return PartyContriWeekRank;
    L25:
        return RankTypeMonth;
    L27:
        return RankTypeWeek;
    L29:
        return RankTypeDay;
    L31:
        return RankTypeNone;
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
