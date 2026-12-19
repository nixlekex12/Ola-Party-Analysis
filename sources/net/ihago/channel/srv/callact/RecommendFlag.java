package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RecommendFlag extends Enum<RecommendFlag> implements WireEnum {
    private static final /* synthetic */ RecommendFlag[] $VALUES = null;
    public static final ProtoAdapter<RecommendFlag> ADAPTER = null;
    public static final RecommendFlag RF_NONE = null;
    public static final RecommendFlag RF_ONLY_ONGOING = null;
    public static final RecommendFlag RF_ONLY_WAIT_START = null;
    public static final RecommendFlag UNRECOGNIZED = null;
    private final int value;

    static {
        RecommendFlag r0 = new RecommendFlag("RF_NONE", 0, 0);
        RF_NONE = r0;
        RecommendFlag r1 = new RecommendFlag("RF_ONLY_ONGOING", 1, 1);
        RF_ONLY_ONGOING = r1;
        RecommendFlag r3 = new RecommendFlag("RF_ONLY_WAIT_START", 2, 2);
        RF_ONLY_WAIT_START = r3;
        RecommendFlag r5 = new RecommendFlag("UNRECOGNIZED", 3, -1);
        UNRECOGNIZED = r5;
        $VALUES = new RecommendFlag[]{r0, r1, r3, r5};
        ADAPTER = ProtoAdapter.newEnumAdapter(RecommendFlag.class);
    }

    private RecommendFlag(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RecommendFlag fromValue(int r1) {
        if (r1 == 0) goto L14;
        if (r1 == 1) goto L12;
        if (r1 == 2) goto L10;
        return UNRECOGNIZED;
    L10:
        return RF_ONLY_WAIT_START;
    L12:
        return RF_ONLY_ONGOING;
    L14:
        return RF_NONE;
    }

    public static RecommendFlag valueOf(String r1) {
        return (RecommendFlag) Enum.valueOf(RecommendFlag.class, r1);
    }

    public static RecommendFlag[] values() {
        return (RecommendFlag[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
