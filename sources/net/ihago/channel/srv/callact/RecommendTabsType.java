package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RecommendTabsType extends Enum<RecommendTabsType> implements WireEnum {
    private static final /* synthetic */ RecommendTabsType[] $VALUES = null;
    public static final ProtoAdapter<RecommendTabsType> ADAPTER = null;
    public static final RecommendTabsType RTT_ACTIVITY_FORECAST = null;
    public static final RecommendTabsType RTT_NONE = null;
    public static final RecommendTabsType UNRECOGNIZED = null;
    private final int value;

    static {
        RecommendTabsType r0 = new RecommendTabsType("RTT_NONE", 0, 0);
        RTT_NONE = r0;
        RecommendTabsType r1 = new RecommendTabsType("RTT_ACTIVITY_FORECAST", 1, 1);
        RTT_ACTIVITY_FORECAST = r1;
        RecommendTabsType r3 = new RecommendTabsType("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new RecommendTabsType[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(RecommendTabsType.class);
    }

    private RecommendTabsType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RecommendTabsType fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return RTT_ACTIVITY_FORECAST;
    L10:
        return RTT_NONE;
    }

    public static RecommendTabsType valueOf(String r1) {
        return (RecommendTabsType) Enum.valueOf(RecommendTabsType.class, r1);
    }

    public static RecommendTabsType[] values() {
        return (RecommendTabsType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
