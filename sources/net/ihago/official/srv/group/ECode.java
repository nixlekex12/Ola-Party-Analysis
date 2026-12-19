package net.ihago.official.srv.group;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ADD_THEME_ERR = null;
    public static final ECode EDIT_THEME_ERR = null;
    public static final ECode GET_GROUP_ERR = null;
    public static final ECode HAS_JOIN = null;
    public static final ECode JOIN_ERR = null;
    public static final ECode JOIN_NUM_LIMIT = null;
    public static final ECode NOT_EXIST_THEME = null;
    public static final ECode NOT_IN_GROUP_ERR = null;
    public static final ECode OK = null;
    public static final ECode PARAM_ERR = null;
    public static final ECode SAVE_DATA_ERR = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("GET_GROUP_ERR", 1, 1001);
        GET_GROUP_ERR = r1;
        ECode r3 = new ECode("NOT_EXIST_THEME", 2, 1002);
        NOT_EXIST_THEME = r3;
        ECode r5 = new ECode("JOIN_ERR", 3, 1003);
        JOIN_ERR = r5;
        ECode r7 = new ECode("NOT_IN_GROUP_ERR", 4, 1004);
        NOT_IN_GROUP_ERR = r7;
        ECode r9 = new ECode("HAS_JOIN", 5, 1005);
        HAS_JOIN = r9;
        ECode r11 = new ECode("JOIN_NUM_LIMIT", 6, 1006);
        JOIN_NUM_LIMIT = r11;
        ECode r13 = new ECode("PARAM_ERR", 7, 1100);
        PARAM_ERR = r13;
        ECode r12 = new ECode("ADD_THEME_ERR", 8, 1101);
        ADD_THEME_ERR = r12;
        ECode r10 = new ECode("EDIT_THEME_ERR", 9, 1102);
        EDIT_THEME_ERR = r10;
        ECode r8 = new ECode("SAVE_DATA_ERR", 10, 1200);
        SAVE_DATA_ERR = r8;
        ECode r6 = new ECode("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r6;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L30;
        if (r1 == 1200) goto L28;
        switch(r1) {
            case 1001: goto L26;
            case 1002: goto L24;
            case 1003: goto L22;
            case 1004: goto L20;
            case 1005: goto L18;
            case 1006: goto L16;
            default: goto L6;
        };
    L6:
        switch(r1) {
            case 1100: goto L14;
            case 1101: goto L12;
            case 1102: goto L10;
            default: goto L8;
        };
    L8:
        return UNRECOGNIZED;
    L10:
        return EDIT_THEME_ERR;
    L12:
        return ADD_THEME_ERR;
    L14:
        return PARAM_ERR;
    L16:
        return JOIN_NUM_LIMIT;
    L18:
        return HAS_JOIN;
    L20:
        return NOT_IN_GROUP_ERR;
    L22:
        return JOIN_ERR;
    L24:
        return NOT_EXIST_THEME;
    L26:
        return GET_GROUP_ERR;
    L28:
        return SAVE_DATA_ERR;
    L30:
        return OK;
    }

    public static ECode valueOf(String r1) {
        return (ECode) Enum.valueOf(ECode.class, r1);
    }

    public static ECode[] values() {
        return (ECode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
