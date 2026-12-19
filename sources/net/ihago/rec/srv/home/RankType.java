package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RankType extends Enum<RankType> implements WireEnum {
    private static final /* synthetic */ RankType[] $VALUES = null;
    public static final ProtoAdapter<RankType> ADAPTER = null;
    public static final RankType RankType_Common = null;
    public static final RankType RankType_Latest = null;
    public static final RankType RankType_None = null;
    public static final RankType RankType_Trending = null;
    public static final RankType UNRECOGNIZED = null;
    private final int value;

    static {
        RankType r0 = new RankType("RankType_None", 0, 0);
        RankType_None = r0;
        RankType r1 = new RankType("RankType_Trending", 1, 1);
        RankType_Trending = r1;
        RankType r3 = new RankType("RankType_Latest", 2, 2);
        RankType_Latest = r3;
        RankType r5 = new RankType("RankType_Common", 3, 3);
        RankType_Common = r5;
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
        return RankType_Common;
    L14:
        return RankType_Latest;
    L16:
        return RankType_Trending;
    L18:
        return RankType_None;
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
