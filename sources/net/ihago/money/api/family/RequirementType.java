package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RequirementType extends Enum<RequirementType> implements WireEnum {
    private static final /* synthetic */ RequirementType[] $VALUES = null;
    public static final ProtoAdapter<RequirementType> ADAPTER = null;
    public static final RequirementType DT_MEMBER = null;
    public static final RequirementType DT_NONE = null;
    public static final RequirementType DT_SCORE = null;
    public static final RequirementType DT_SCORE_MEMBER = null;
    public static final RequirementType DT_SCORE_RATIO = null;
    public static final RequirementType UNRECOGNIZED = null;
    private final int value;

    static {
        RequirementType r0 = new RequirementType("DT_NONE", 0, 0);
        DT_NONE = r0;
        RequirementType r1 = new RequirementType("DT_SCORE", 1, 1);
        DT_SCORE = r1;
        RequirementType r3 = new RequirementType("DT_MEMBER", 2, 2);
        DT_MEMBER = r3;
        RequirementType r5 = new RequirementType("DT_SCORE_MEMBER", 3, 3);
        DT_SCORE_MEMBER = r5;
        RequirementType r7 = new RequirementType("DT_SCORE_RATIO", 4, 4);
        DT_SCORE_RATIO = r7;
        RequirementType r9 = new RequirementType("UNRECOGNIZED", 5, -1);
        UNRECOGNIZED = r9;
        $VALUES = new RequirementType[]{r0, r1, r3, r5, r7, r9};
        ADAPTER = ProtoAdapter.newEnumAdapter(RequirementType.class);
    }

    private RequirementType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RequirementType fromValue(int r1) {
        if (r1 == 0) goto L22;
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L18;
        if (r1 == 3) goto L16;
        if (r1 == 4) goto L14;
        return UNRECOGNIZED;
    L14:
        return DT_SCORE_RATIO;
    L16:
        return DT_SCORE_MEMBER;
    L18:
        return DT_MEMBER;
    L20:
        return DT_SCORE;
    L22:
        return DT_NONE;
    }

    public static RequirementType valueOf(String r1) {
        return (RequirementType) Enum.valueOf(RequirementType.class, r1);
    }

    public static RequirementType[] values() {
        return (RequirementType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
