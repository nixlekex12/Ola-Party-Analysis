package net.ihago.channel.srv.teamBattle;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RankType extends Enum<RankType> implements WireEnum {
    private static final /* synthetic */ RankType[] $VALUES = null;
    public static final ProtoAdapter<RankType> ADAPTER = null;
    public static final RankType Rank1v1 = null;
    public static final RankType RankMulti = null;
    public static final RankType Rankchallenge = null;
    public static final RankType UNRECOGNIZED = null;
    private final int value;

    static {
        RankType r0 = new RankType("Rankchallenge", 0, 0);
        Rankchallenge = r0;
        RankType r1 = new RankType("Rank1v1", 1, 1);
        Rank1v1 = r1;
        RankType r3 = new RankType("RankMulti", 2, 2);
        RankMulti = r3;
        RankType r5 = new RankType("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RankType[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RankType.class);
    }

    private RankType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RankType fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return RankMulti;
    L12:
        return Rank1v1;
    L14:
        return Rankchallenge;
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
