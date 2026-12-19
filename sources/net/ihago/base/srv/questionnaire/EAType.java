package net.ihago.base.srv.questionnaire;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EAType extends Enum<EAType> implements WireEnum {
    private static final /* synthetic */ EAType[] $VALUES = null;
    public static final ProtoAdapter<EAType> ADAPTER = null;
    public static final EAType EAT_CHECKBOX = null;
    public static final EAType EAT_INPUT_INT = null;
    public static final EAType EAT_INPUT_STR = null;
    public static final EAType EAT_NONE = null;
    public static final EAType EAT_SELECT = null;
    public static final EAType EAT_SELECT_MULTI = null;
    public static final EAType EAT_TEXTAREA = null;
    public static final EAType EAT_TIME_HM = null;
    public static final EAType EAT_TIME_HMS = null;
    public static final EAType EAT_TIME_RANGE_HM = null;
    public static final EAType EAT_TIME_RANGE_YMD = null;
    public static final EAType EAT_TIME_RANGE_YMDHM = null;
    public static final EAType EAT_TIME_YMD = null;
    public static final EAType UNRECOGNIZED = null;
    private final int value;

    static {
        EAType r0 = new EAType("EAT_NONE", 0, 0);
        EAT_NONE = r0;
        EAType r1 = new EAType("EAT_INPUT_STR", 1, 1);
        EAT_INPUT_STR = r1;
        EAType r3 = new EAType("EAT_INPUT_INT", 2, 2);
        EAT_INPUT_INT = r3;
        EAType r5 = new EAType("EAT_SELECT", 3, 3);
        EAT_SELECT = r5;
        EAType r7 = new EAType("EAT_SELECT_MULTI", 4, 4);
        EAT_SELECT_MULTI = r7;
        EAType r9 = new EAType("EAT_TIME_YMD", 5, 5);
        EAT_TIME_YMD = r9;
        EAType r11 = new EAType("EAT_TIME_HMS", 6, 6);
        EAT_TIME_HMS = r11;
        EAType r13 = new EAType("EAT_TIME_HM", 7, 7);
        EAT_TIME_HM = r13;
        EAType r15 = new EAType("EAT_TIME_RANGE_YMD", 8, 8);
        EAT_TIME_RANGE_YMD = r15;
        EAType r14 = new EAType("EAT_TIME_RANGE_YMDHM", 9, 9);
        EAT_TIME_RANGE_YMDHM = r14;
        EAType r12 = new EAType("EAT_CHECKBOX", 10, 10);
        EAT_CHECKBOX = r12;
        EAType r10 = new EAType("EAT_TEXTAREA", 11, 11);
        EAT_TEXTAREA = r10;
        EAType r8 = new EAType("EAT_TIME_RANGE_HM", 12, 12);
        EAT_TIME_RANGE_HM = r8;
        EAType r6 = new EAType("UNRECOGNIZED", 13, -1);
        UNRECOGNIZED = r6;
        $VALUES = new EAType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(EAType.class);
    }

    private EAType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EAType fromValue(int r0) {
        switch(r0) {
            case 0: goto L30;
            case 1: goto L28;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L18;
            case 7: goto L16;
            case 8: goto L14;
            case 9: goto L12;
            case 10: goto L10;
            case 11: goto L8;
            case 12: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return EAT_TIME_RANGE_HM;
    L8:
        return EAT_TEXTAREA;
    L10:
        return EAT_CHECKBOX;
    L12:
        return EAT_TIME_RANGE_YMDHM;
    L14:
        return EAT_TIME_RANGE_YMD;
    L16:
        return EAT_TIME_HM;
    L18:
        return EAT_TIME_HMS;
    L20:
        return EAT_TIME_YMD;
    L22:
        return EAT_SELECT_MULTI;
    L24:
        return EAT_SELECT;
    L26:
        return EAT_INPUT_INT;
    L28:
        return EAT_INPUT_STR;
    L30:
        return EAT_NONE;
    }

    public static EAType valueOf(String r1) {
        return (EAType) Enum.valueOf(EAType.class, r1);
    }

    public static EAType[] values() {
        return (EAType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
