package net.ihago.room.api.relationchainrrec;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERecommendType extends Enum<ERecommendType> implements WireEnum {
    private static final /* synthetic */ ERecommendType[] $VALUES = null;
    public static final ProtoAdapter<ERecommendType> ADAPTER = null;
    public static final ERecommendType ERT_ADD_BY_OPERATOR = null;
    public static final ERecommendType ERT_HAS_JOINED = null;
    public static final ERecommendType ERT_HOT = null;
    public static final ERecommendType ERT_NONE = null;
    public static final ERecommendType ERT_RELATION = null;
    public static final ERecommendType ERT_SAME_THEME = null;
    public static final ERecommendType UNRECOGNIZED = null;
    private final int value;

    static {
        ERecommendType r0 = new ERecommendType("ERT_NONE", 0, 0);
        ERT_NONE = r0;
        ERecommendType r1 = new ERecommendType("ERT_RELATION", 1, 1);
        ERT_RELATION = r1;
        ERecommendType r3 = new ERecommendType("ERT_HOT", 2, 2);
        ERT_HOT = r3;
        ERecommendType r5 = new ERecommendType("ERT_ADD_BY_OPERATOR", 3, 3);
        ERT_ADD_BY_OPERATOR = r5;
        ERecommendType r7 = new ERecommendType("ERT_HAS_JOINED", 4, 4);
        ERT_HAS_JOINED = r7;
        ERecommendType r9 = new ERecommendType("ERT_SAME_THEME", 5, 5);
        ERT_SAME_THEME = r9;
        ERecommendType r11 = new ERecommendType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new ERecommendType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERecommendType.class);
    }

    private ERecommendType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERecommendType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return ERT_SAME_THEME;
    L18:
        return ERT_HAS_JOINED;
    L20:
        return ERT_ADD_BY_OPERATOR;
    L22:
        return ERT_HOT;
    L24:
        return ERT_RELATION;
    L26:
        return ERT_NONE;
    }

    public static ERecommendType valueOf(String r1) {
        return (ERecommendType) Enum.valueOf(ERecommendType.class, r1);
    }

    public static ERecommendType[] values() {
        return (ERecommendType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
