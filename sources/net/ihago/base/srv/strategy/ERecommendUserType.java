package net.ihago.base.srv.strategy;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ERecommendUserType extends Enum<ERecommendUserType> implements WireEnum {
    private static final /* synthetic */ ERecommendUserType[] $VALUES = null;
    public static final ProtoAdapter<ERecommendUserType> ADAPTER = null;
    public static final ERecommendUserType ERUT_NONE = null;
    public static final ERecommendUserType ERUT_ONLINE_NOGAME_NOPARTY = null;
    public static final ERecommendUserType ERUT_ON_SEAT = null;
    public static final ERecommendUserType ERUT_SAME_CHANNEL = null;
    public static final ERecommendUserType ERUT_SENT_GIFT = null;
    public static final ERecommendUserType UNRECOGNIZED = null;
    private final int value;

    static {
        ERecommendUserType r0 = new ERecommendUserType("ERUT_NONE", 0, 0);
        ERUT_NONE = r0;
        ERecommendUserType r1 = new ERecommendUserType("ERUT_SENT_GIFT", 1, 1);
        ERUT_SENT_GIFT = r1;
        ERecommendUserType r3 = new ERecommendUserType("ERUT_ON_SEAT", 2, 2);
        ERUT_ON_SEAT = r3;
        ERecommendUserType r5 = new ERecommendUserType("ERUT_SAME_CHANNEL", 3, 3);
        ERUT_SAME_CHANNEL = r5;
        ERecommendUserType r7 = new ERecommendUserType("ERUT_ONLINE_NOGAME_NOPARTY", 4, 4);
        ERUT_ONLINE_NOGAME_NOPARTY = r7;
        ERecommendUserType r9 = new ERecommendUserType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new ERecommendUserType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERecommendUserType.class);
    }

    private ERecommendUserType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERecommendUserType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return ERUT_ONLINE_NOGAME_NOPARTY;
    L16:
        return ERUT_SAME_CHANNEL;
    L18:
        return ERUT_ON_SEAT;
    L20:
        return ERUT_SENT_GIFT;
    L22:
        return ERUT_NONE;
    }

    public static ERecommendUserType valueOf(String r1) {
        return (ERecommendUserType) Enum.valueOf(ERecommendUserType.class, r1);
    }

    public static ERecommendUserType[] values() {
        return (ERecommendUserType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
