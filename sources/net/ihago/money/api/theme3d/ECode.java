package net.ihago.money.api.theme3d;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ECode ACT_THEME_NOT_SUPPORT_FURNITURE_ERROR = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode FRONZN_CRYSTL_ERROR = null;
    public static final ECode FURNITURE_FINISH_ALL_ERROR = null;
    public static final ECode FURNITURE_FINISH_ERROR = null;
    public static final ECode FURNITURE_FUR_ID_SHOULD_CHOOSE_ERROR = null;
    public static final ECode FURNITURE_FUR_LV_NOT_FINISH_ERROR = null;
    public static final ECode FURNITURE_NOT_UPGRADING_ERROR = null;
    public static final ECode FURNITURE_UPGRADING_REPEATED_ERROR = null;
    public static final ECode HAS_NO_RIGHT = null;
    public static final ECode IN_BLACK_LIST = null;
    public static final ECode MYSQL_ERROR = null;
    public static final ECode NOT_IN_ROOM_ERROR = null;
    public static final ECode NO_ENOUGH_CRYSTL_ERROR = null;
    public static final ECode NO_ENOUGH_TICKET_ERROR = null;
    public static final ECode OK = null;
    public static final ECode OVER_CRYSTL_DAILY_LIMIT_ERROR = null;
    public static final ECode PARAM_ERR = null;
    public static final ECode REDIS_ERROR = null;
    public static final ECode SEQ_REPEATED = null;
    public static final ECode SERVER_ERROR = null;
    public static final ECode THEME_IS_FREE_ERROR = null;
    public static final ECode THEME_MANAGE_TYPE_LOCKED_ERROR = null;
    public static final ECode THEME_MANAGE_TYPE_SHOULD_NOT_BUY_ERROR = null;
    public static final ECode THEME_NOT_EXIST_ERROR = null;
    public static final ECode THEME_NOT_EXPIRED_ERROR = null;
    public static final ECode THEME_NOT_IN_TIME_RANGE_ERROR = null;
    public static final ECode TOO_FREQUENTLY = null;
    public static final ECode UNAUTHORIZED = null;
    public static final ECode UNRECOGNIZED = null;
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
        ECode r9 = new ECode("SEQ_REPEATED", 5, 1005);
        SEQ_REPEATED = r9;
        ECode r11 = new ECode("IN_BLACK_LIST", 6, 1006);
        IN_BLACK_LIST = r11;
        ECode r13 = new ECode("HAS_NO_RIGHT", 7, 1007);
        HAS_NO_RIGHT = r13;
        ECode r12 = new ECode("MYSQL_ERROR", 8, AdError.INTERNAL_ERROR_CODE);
        MYSQL_ERROR = r12;
        ECode r10 = new ECode("REDIS_ERROR", 9, AdError.CACHE_ERROR_CODE);
        REDIS_ERROR = r10;
        ECode r8 = new ECode("FRONZN_CRYSTL_ERROR", 10, AdError.MEDIATION_ERROR_CODE);
        FRONZN_CRYSTL_ERROR = r8;
        ECode r6 = new ECode("NO_ENOUGH_CRYSTL_ERROR", 11, 3002);
        NO_ENOUGH_CRYSTL_ERROR = r6;
        ECode r4 = new ECode("NO_ENOUGH_TICKET_ERROR", 12, 3003);
        NO_ENOUGH_TICKET_ERROR = r4;
        ECode r2 = new ECode("OVER_CRYSTL_DAILY_LIMIT_ERROR", 13, 3004);
        OVER_CRYSTL_DAILY_LIMIT_ERROR = r2;
        ECode r14 = new ECode("THEME_NOT_EXIST_ERROR", 14, 3005);
        THEME_NOT_EXIST_ERROR = r14;
        ECode r15 = new ECode("THEME_IS_FREE_ERROR", 15, 3006);
        THEME_IS_FREE_ERROR = r15;
        ECode r16 = new ECode("THEME_NOT_IN_TIME_RANGE_ERROR", 16, 3007);
        THEME_NOT_IN_TIME_RANGE_ERROR = r16;
        ECode r17 = new ECode("THEME_NOT_EXPIRED_ERROR", 17, 3008);
        THEME_NOT_EXPIRED_ERROR = r17;
        ECode r18 = new ECode("FURNITURE_NOT_UPGRADING_ERROR", 18, 3009);
        FURNITURE_NOT_UPGRADING_ERROR = r18;
        ECode r19 = new ECode("FURNITURE_UPGRADING_REPEATED_ERROR", 19, 3010);
        FURNITURE_UPGRADING_REPEATED_ERROR = r19;
        ECode r20 = new ECode("FURNITURE_FINISH_ALL_ERROR", 20, 3011);
        FURNITURE_FINISH_ALL_ERROR = r20;
        ECode r21 = new ECode("NOT_IN_ROOM_ERROR", 21, 3012);
        NOT_IN_ROOM_ERROR = r21;
        ECode r22 = new ECode("FURNITURE_FINISH_ERROR", 22, 3013);
        FURNITURE_FINISH_ERROR = r22;
        ECode r23 = new ECode("FURNITURE_FUR_ID_SHOULD_CHOOSE_ERROR", 23, 3014);
        FURNITURE_FUR_ID_SHOULD_CHOOSE_ERROR = r23;
        ECode r24 = new ECode("THEME_MANAGE_TYPE_SHOULD_NOT_BUY_ERROR", 24, 3015);
        THEME_MANAGE_TYPE_SHOULD_NOT_BUY_ERROR = r24;
        ECode r25 = new ECode("FURNITURE_FUR_LV_NOT_FINISH_ERROR", 25, 3016);
        FURNITURE_FUR_LV_NOT_FINISH_ERROR = r25;
        ECode r26 = new ECode("ACT_THEME_NOT_SUPPORT_FURNITURE_ERROR", 26, 3017);
        ACT_THEME_NOT_SUPPORT_FURNITURE_ERROR = r26;
        ECode r27 = new ECode("THEME_MANAGE_TYPE_LOCKED_ERROR", 27, 3018);
        THEME_MANAGE_TYPE_LOCKED_ERROR = r27;
        ECode r28 = new ECode("UNRECOGNIZED", 28, -1);
        UNRECOGNIZED = r28;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L68;
        if (r1 == 1000) goto L66;
        if (r1 == 2001) goto L64;
        if (r1 == 2002) goto L62;
        switch(r1) {
            case 1002: goto L60;
            case 1003: goto L58;
            case 1004: goto L56;
            case 1005: goto L54;
            case 1006: goto L52;
            case 1007: goto L50;
            default: goto L10;
        };
    L10:
        switch(r1) {
            case 3001: goto L48;
            case 3002: goto L46;
            case 3003: goto L44;
            case 3004: goto L42;
            case 3005: goto L40;
            case 3006: goto L38;
            case 3007: goto L36;
            case 3008: goto L34;
            case 3009: goto L32;
            case 3010: goto L30;
            case 3011: goto L28;
            case 3012: goto L26;
            case 3013: goto L24;
            case 3014: goto L22;
            case 3015: goto L20;
            case 3016: goto L18;
            case 3017: goto L16;
            case 3018: goto L14;
            default: goto L12;
        };
    L12:
        return UNRECOGNIZED;
    L14:
        return THEME_MANAGE_TYPE_LOCKED_ERROR;
    L16:
        return ACT_THEME_NOT_SUPPORT_FURNITURE_ERROR;
    L18:
        return FURNITURE_FUR_LV_NOT_FINISH_ERROR;
    L20:
        return THEME_MANAGE_TYPE_SHOULD_NOT_BUY_ERROR;
    L22:
        return FURNITURE_FUR_ID_SHOULD_CHOOSE_ERROR;
    L24:
        return FURNITURE_FINISH_ERROR;
    L26:
        return NOT_IN_ROOM_ERROR;
    L28:
        return FURNITURE_FINISH_ALL_ERROR;
    L30:
        return FURNITURE_UPGRADING_REPEATED_ERROR;
    L32:
        return FURNITURE_NOT_UPGRADING_ERROR;
    L34:
        return THEME_NOT_EXPIRED_ERROR;
    L36:
        return THEME_NOT_IN_TIME_RANGE_ERROR;
    L38:
        return THEME_IS_FREE_ERROR;
    L40:
        return THEME_NOT_EXIST_ERROR;
    L42:
        return OVER_CRYSTL_DAILY_LIMIT_ERROR;
    L44:
        return NO_ENOUGH_TICKET_ERROR;
    L46:
        return NO_ENOUGH_CRYSTL_ERROR;
    L48:
        return FRONZN_CRYSTL_ERROR;
    L50:
        return HAS_NO_RIGHT;
    L52:
        return IN_BLACK_LIST;
    L54:
        return SEQ_REPEATED;
    L56:
        return TOO_FREQUENTLY;
    L58:
        return UNAUTHORIZED;
    L60:
        return PARAM_ERR;
    L62:
        return REDIS_ERROR;
    L64:
        return MYSQL_ERROR;
    L66:
        return SERVER_ERROR;
    L68:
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
