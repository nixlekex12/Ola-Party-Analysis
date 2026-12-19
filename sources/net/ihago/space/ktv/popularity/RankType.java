package net.ihago.space.ktv.popularity;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RankType extends Enum<RankType> implements WireEnum {
    private static final /* synthetic */ RankType[] $VALUES = null;
    public static final ProtoAdapter<RankType> ADAPTER = null;
    public static final RankType NONE = null;
    public static final RankType ROOM_DAILY = null;
    public static final RankType TOTAL_DAILY = null;
    public static final RankType TOTAL_HISTORY = null;
    public static final RankType TOTAL_WEEK = null;
    public static final RankType UNRECOGNIZED = null;
    private final int value;

    static {
        RankType r0 = new RankType("NONE", 0, 0);
        NONE = r0;
        RankType r1 = new RankType("TOTAL_DAILY", 1, 1);
        TOTAL_DAILY = r1;
        RankType r3 = new RankType("ROOM_DAILY", 2, 2);
        ROOM_DAILY = r3;
        RankType r5 = new RankType("TOTAL_WEEK", 3, 3);
        TOTAL_WEEK = r5;
        RankType r7 = new RankType("TOTAL_HISTORY", 4, 4);
        TOTAL_HISTORY = r7;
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
        return TOTAL_HISTORY;
    L16:
        return TOTAL_WEEK;
    L18:
        return ROOM_DAILY;
    L20:
        return TOTAL_DAILY;
    L22:
        return NONE;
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
