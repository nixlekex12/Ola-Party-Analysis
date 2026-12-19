package net.ihago.recommend.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERecommendReason extends Enum<ERecommendReason> implements WireEnum {
    private static final /* synthetic */ ERecommendReason[] $VALUES = null;
    public static final ProtoAdapter<ERecommendReason> ADAPTER = null;
    public static final ERecommendReason DEFAULT = null;
    public static final ERecommendReason FOLLOW = null;
    public static final ERecommendReason UNRECOGNIZED = null;
    private final int value;

    static {
        ERecommendReason r0 = new ERecommendReason("DEFAULT", 0, 0);
        DEFAULT = r0;
        ERecommendReason r1 = new ERecommendReason("FOLLOW", 1, 1);
        FOLLOW = r1;
        ERecommendReason r3 = new ERecommendReason("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ERecommendReason[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERecommendReason.class);
    }

    private ERecommendReason(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERecommendReason fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return FOLLOW;
    L10:
        return DEFAULT;
    }

    public static ERecommendReason valueOf(String r1) {
        return (ERecommendReason) Enum.valueOf(ERecommendReason.class, r1);
    }

    public static ERecommendReason[] values() {
        return (ERecommendReason[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
