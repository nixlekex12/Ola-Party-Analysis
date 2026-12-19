package net.ihago.channel.srv.callact;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum AwardGradeType extends Enum<AwardGradeType> implements WireEnum {
    private static final /* synthetic */ AwardGradeType[] $VALUES = null;
    public static final ProtoAdapter<AwardGradeType> ADAPTER = null;
    public static final AwardGradeType AGT_FIFTH = null;
    public static final AwardGradeType AGT_FIRST = null;
    public static final AwardGradeType AGT_FOURTH = null;
    public static final AwardGradeType AGT_NONE = null;
    public static final AwardGradeType AGT_SECOND = null;
    public static final AwardGradeType AGT_THIRD = null;
    public static final AwardGradeType UNRECOGNIZED = null;
    private final int value;

    static {
        AwardGradeType r0 = new AwardGradeType("AGT_NONE", 0, 0);
        AGT_NONE = r0;
        AwardGradeType r1 = new AwardGradeType("AGT_FIRST", 1, 1);
        AGT_FIRST = r1;
        AwardGradeType r3 = new AwardGradeType("AGT_SECOND", 2, 2);
        AGT_SECOND = r3;
        AwardGradeType r5 = new AwardGradeType("AGT_THIRD", 3, 3);
        AGT_THIRD = r5;
        AwardGradeType r7 = new AwardGradeType("AGT_FOURTH", 4, 4);
        AGT_FOURTH = r7;
        AwardGradeType r9 = new AwardGradeType("AGT_FIFTH", 5, 5);
        AGT_FIFTH = r9;
        AwardGradeType r11 = new AwardGradeType("UNRECOGNIZED", 6, -1);
        UNRECOGNIZED = r11;
        $VALUES = new AwardGradeType[]{r0, r1, r3, r5, r7, r9, r11};
        ADAPTER = ProtoAdapter.newEnumAdapter(AwardGradeType.class);
    }

    private AwardGradeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static AwardGradeType fromValue(int r1) {
        if (r1 == 0) goto L26;
        if (r1 == 1) goto L24;
        if (r1 == 2) goto L22;
        if (r1 == 3) goto L20;
        if (r1 == 4) goto L18;
        if (r1 == 5) goto L16;
        return UNRECOGNIZED;
    L16:
        return AGT_FIFTH;
    L18:
        return AGT_FOURTH;
    L20:
        return AGT_THIRD;
    L22:
        return AGT_SECOND;
    L24:
        return AGT_FIRST;
    L26:
        return AGT_NONE;
    }

    public static AwardGradeType valueOf(String r1) {
        return (AwardGradeType) Enum.valueOf(AwardGradeType.class, r1);
    }

    public static AwardGradeType[] values() {
        return (AwardGradeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
