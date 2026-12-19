package net.ihago.money.api.anchorlevel;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum EGuidanceType extends Enum<EGuidanceType> implements WireEnum {
    private static final /* synthetic */ EGuidanceType[] $VALUES = null;
    public static final ProtoAdapter<EGuidanceType> ADAPTER = null;
    public static final EGuidanceType GUIDANCE_NORMAL_DIFF = null;
    public static final EGuidanceType GUIDANCE_NORMAL_RANK = null;
    public static final EGuidanceType GUIDANCE_NOTHING = null;
    public static final EGuidanceType GUIDANCE_SPRINT = null;
    public static final EGuidanceType UNRECOGNIZED = null;
    private final int value;

    static {
        EGuidanceType r0 = new EGuidanceType("GUIDANCE_NOTHING", 0, 0);
        GUIDANCE_NOTHING = r0;
        EGuidanceType r1 = new EGuidanceType("GUIDANCE_NORMAL_RANK", 1, 1);
        GUIDANCE_NORMAL_RANK = r1;
        EGuidanceType r3 = new EGuidanceType("GUIDANCE_NORMAL_DIFF", 2, 2);
        GUIDANCE_NORMAL_DIFF = r3;
        EGuidanceType r5 = new EGuidanceType("GUIDANCE_SPRINT", 3, 3);
        GUIDANCE_SPRINT = r5;
        EGuidanceType r7 = new EGuidanceType("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new EGuidanceType[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(EGuidanceType.class);
    }

    private EGuidanceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EGuidanceType fromValue(int r1) {
        if (r1 == 0) goto L18;
        if (r1 == 1) goto L16;
        if (r1 == 2) goto L14;
        if (r1 == 3) goto L12;
        return UNRECOGNIZED;
    L12:
        return GUIDANCE_SPRINT;
    L14:
        return GUIDANCE_NORMAL_DIFF;
    L16:
        return GUIDANCE_NORMAL_RANK;
    L18:
        return GUIDANCE_NOTHING;
    }

    public static EGuidanceType valueOf(String r1) {
        return (EGuidanceType) Enum.valueOf(EGuidanceType.class, r1);
    }

    public static EGuidanceType[] values() {
        return (EGuidanceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
