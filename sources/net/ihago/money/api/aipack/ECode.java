package net.ihago.money.api.aipack;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode AI_UID_NOT_FOUND = null;
    public static final ECode DEDUCT_MONEY_FAIL = null;
    public static final ECode GET_ACCOUNT_INFO_FAIL = null;
    public static final ECode HAS_NO_CHAT_TIMES = null;
    public static final ECode HAS_NO_RIGHT = null;
    public static final ECode IN_AGENCY_LIST = null;
    public static final ECode IN_APP_BLACK_LIST = null;
    public static final ECode IN_RISK_BLACK_LIST = null;
    public static final ECode MONEY_NOT_ENOUGH = null;
    public static final ECode OK = null;
    public static final ECode PACK_NOT_FOUND = null;
    public static final ECode PARAM_ERR = null;
    public static final ECode REACH_DEVICE_MAX_USERS = null;
    public static final ECode SEQ_REPEATED = null;
    public static final ECode SERVER_ERROR = null;
    public static final ECode TOO_FREQUENTLY = null;
    public static final ECode UNAUTHORIZED = null;
    public static final ECode UNRECOGNIZED = null;
    public static final ECode USER_IN_BLACK_LIST = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("SERVER_ERROR", 1, 1000);
        SERVER_ERROR = r1;
        ECode r3 = new ECode("PARAM_ERR", 2, 1001);
        PARAM_ERR = r3;
        ECode r5 = new ECode("UNAUTHORIZED", 3, 1002);
        UNAUTHORIZED = r5;
        ECode r7 = new ECode("TOO_FREQUENTLY", 4, 1003);
        TOO_FREQUENTLY = r7;
        ECode r9 = new ECode("USER_IN_BLACK_LIST", 5, 1004);
        USER_IN_BLACK_LIST = r9;
        ECode r11 = new ECode("SEQ_REPEATED", 6, 1005);
        SEQ_REPEATED = r11;
        ECode r13 = new ECode("HAS_NO_RIGHT", 7, 1006);
        HAS_NO_RIGHT = r13;
        ECode r12 = new ECode("IN_APP_BLACK_LIST", 8, 1007);
        IN_APP_BLACK_LIST = r12;
        ECode r10 = new ECode("IN_RISK_BLACK_LIST", 9, 1008);
        IN_RISK_BLACK_LIST = r10;
        ECode r8 = new ECode("IN_AGENCY_LIST", 10, 1009);
        IN_AGENCY_LIST = r8;
        ECode r6 = new ECode("MONEY_NOT_ENOUGH", 11, 1010);
        MONEY_NOT_ENOUGH = r6;
        ECode r4 = new ECode("PACK_NOT_FOUND", 12, 1011);
        PACK_NOT_FOUND = r4;
        ECode r2 = new ECode("DEDUCT_MONEY_FAIL", 13, 1012);
        DEDUCT_MONEY_FAIL = r2;
        ECode r14 = new ECode("GET_ACCOUNT_INFO_FAIL", 14, 1013);
        GET_ACCOUNT_INFO_FAIL = r14;
        ECode r15 = new ECode("HAS_NO_CHAT_TIMES", 15, 1014);
        HAS_NO_CHAT_TIMES = r15;
        ECode r16 = new ECode("AI_UID_NOT_FOUND", 16, 1015);
        AI_UID_NOT_FOUND = r16;
        ECode r17 = new ECode("REACH_DEVICE_MAX_USERS", 17, 1016);
        REACH_DEVICE_MAX_USERS = r17;
        ECode r18 = new ECode("UNRECOGNIZED", 18, -1);
        UNRECOGNIZED = r18;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L41;
        switch(r0) {
            case 1000: goto L39;
            case 1001: goto L37;
            case 1002: goto L35;
            case 1003: goto L33;
            case 1004: goto L31;
            case 1005: goto L29;
            case 1006: goto L27;
            case 1007: goto L25;
            case 1008: goto L23;
            case 1009: goto L21;
            case 1010: goto L19;
            case 1011: goto L17;
            case 1012: goto L15;
            case 1013: goto L13;
            case 1014: goto L11;
            case 1015: goto L9;
            case 1016: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return REACH_DEVICE_MAX_USERS;
    L9:
        return AI_UID_NOT_FOUND;
    L11:
        return HAS_NO_CHAT_TIMES;
    L13:
        return GET_ACCOUNT_INFO_FAIL;
    L15:
        return DEDUCT_MONEY_FAIL;
    L17:
        return PACK_NOT_FOUND;
    L19:
        return MONEY_NOT_ENOUGH;
    L21:
        return IN_AGENCY_LIST;
    L23:
        return IN_RISK_BLACK_LIST;
    L25:
        return IN_APP_BLACK_LIST;
    L27:
        return HAS_NO_RIGHT;
    L29:
        return SEQ_REPEATED;
    L31:
        return USER_IN_BLACK_LIST;
    L33:
        return TOO_FREQUENTLY;
    L35:
        return UNAUTHORIZED;
    L37:
        return PARAM_ERR;
    L39:
        return SERVER_ERROR;
    L41:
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
