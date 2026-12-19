package net.ihago.money.api.privnotify;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode HAS_NO_RIGHT = null;
    public static final ECode IN_AGENCY_LIST = null;
    public static final ECode IN_APP_BLACK_LIST = null;
    public static final ECode IN_RISK_BLACK_LIST = null;
    public static final ECode OK = null;
    public static final ECode PARAM_ERR = null;
    public static final ECode ROOM_IN_BLACK_LIST = null;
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
        ECode r3 = new ECode("PARAM_ERR", 2, 1002);
        PARAM_ERR = r3;
        ECode r5 = new ECode("UNAUTHORIZED", 3, 1003);
        UNAUTHORIZED = r5;
        ECode r7 = new ECode("TOO_FREQUENTLY", 4, 1004);
        TOO_FREQUENTLY = r7;
        ECode r9 = new ECode("USER_IN_BLACK_LIST", 5, 1005);
        USER_IN_BLACK_LIST = r9;
        ECode r11 = new ECode("ROOM_IN_BLACK_LIST", 6, 1006);
        ROOM_IN_BLACK_LIST = r11;
        ECode r13 = new ECode("HAS_NO_RIGHT", 7, 1007);
        HAS_NO_RIGHT = r13;
        ECode r12 = new ECode("IN_APP_BLACK_LIST", 8, 1008);
        IN_APP_BLACK_LIST = r12;
        ECode r10 = new ECode("IN_RISK_BLACK_LIST", 9, 1009);
        IN_RISK_BLACK_LIST = r10;
        ECode r8 = new ECode("IN_AGENCY_LIST", 10, 1010);
        IN_AGENCY_LIST = r8;
        ECode r6 = new ECode("SEQ_REPEATED", 11, 1011);
        SEQ_REPEATED = r6;
        ECode r4 = new ECode("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r4;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L31;
        if (r1 == 1000) goto L29;
        switch(r1) {
            case 1002: goto L27;
            case 1003: goto L25;
            case 1004: goto L23;
            case 1005: goto L21;
            case 1006: goto L19;
            case 1007: goto L17;
            case 1008: goto L15;
            case 1009: goto L13;
            case 1010: goto L11;
            case 1011: goto L9;
            default: goto L7;
        };
    L7:
        return UNRECOGNIZED;
    L9:
        return SEQ_REPEATED;
    L11:
        return IN_AGENCY_LIST;
    L13:
        return IN_RISK_BLACK_LIST;
    L15:
        return IN_APP_BLACK_LIST;
    L17:
        return HAS_NO_RIGHT;
    L19:
        return ROOM_IN_BLACK_LIST;
    L21:
        return USER_IN_BLACK_LIST;
    L23:
        return TOO_FREQUENTLY;
    L25:
        return UNAUTHORIZED;
    L27:
        return PARAM_ERR;
    L29:
        return SERVER_ERROR;
    L31:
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
