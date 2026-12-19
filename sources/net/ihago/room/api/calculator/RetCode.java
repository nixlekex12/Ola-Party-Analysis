package net.ihago.room.api.calculator;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RetCode extends Enum<RetCode> implements WireEnum {
    private static final /* synthetic */ RetCode[] $VALUES = null;
    public static final ProtoAdapter<RetCode> ADAPTER = null;
    public static final RetCode UNRECOGNIZED = null;
    public static final RetCode kCalculatorCodeAccessTokenError = null;
    public static final RetCode kCalculatorCodeBCError = null;
    public static final RetCode kCalculatorCodeCloseing = null;
    public static final RetCode kCalculatorCodeDateFormatInvalid = null;
    public static final RetCode kCalculatorCodeGetConfigError = null;
    public static final RetCode kCalculatorCodeGetRoomCharmInfoError = null;
    public static final RetCode kCalculatorCodeHasNoGameRight = null;
    public static final RetCode kCalculatorCodeInGame = null;
    public static final RetCode kCalculatorCodeNobody = null;
    public static final RetCode kCalculatorCodeNotPrivilege = null;
    public static final RetCode kCalculatorCodeNotSelectGame = null;
    public static final RetCode kCalculatorCodeOpening = null;
    public static final RetCode kCalculatorCodeOverMaxTimeRange = null;
    public static final RetCode kCalculatorCodeRoomCntOverLimit = null;
    public static final RetCode kCalculatorCodeRoomError = null;
    public static final RetCode kCalculatorCodeRoomNotFound = null;
    public static final RetCode kCalculatorCodeSNameInvalidError = null;
    public static final RetCode kCalculatorCodeServerErr = null;
    public static final RetCode kCalculatorCodeUinfoError = null;
    public static final RetCode kCalculatorCodeUserNotFound = null;
    public static final RetCode kMySqlExecError = null;
    public static final RetCode kParamError = null;
    public static final RetCode kParamNotRoomIDError = null;
    public static final RetCode kRedisError = null;
    public static final RetCode kRetCodeOk = null;
    public static final RetCode kTokenUidNotExist = null;
    private final int value;

    static {
        RetCode r0 = new RetCode("kRetCodeOk", 0, 0);
        kRetCodeOk = r0;
        RetCode r1 = new RetCode("kTokenUidNotExist", 1, 10001);
        kTokenUidNotExist = r1;
        RetCode r3 = new RetCode("kParamError", 2, 10002);
        kParamError = r3;
        RetCode r5 = new RetCode("kParamNotRoomIDError", 3, 10003);
        kParamNotRoomIDError = r5;
        RetCode r7 = new RetCode("kMySqlExecError", 4, 20001);
        kMySqlExecError = r7;
        RetCode r9 = new RetCode("kRedisError", 5, 20002);
        kRedisError = r9;
        RetCode r11 = new RetCode("kCalculatorCodeServerErr", 6, 30000);
        kCalculatorCodeServerErr = r11;
        RetCode r13 = new RetCode("kCalculatorCodeNotPrivilege", 7, 30001);
        kCalculatorCodeNotPrivilege = r13;
        RetCode r12 = new RetCode("kCalculatorCodeInGame", 8, 30002);
        kCalculatorCodeInGame = r12;
        RetCode r10 = new RetCode("kCalculatorCodeNobody", 9, 30003);
        kCalculatorCodeNobody = r10;
        RetCode r8 = new RetCode("kCalculatorCodeOpening", 10, 30004);
        kCalculatorCodeOpening = r8;
        RetCode r6 = new RetCode("kCalculatorCodeCloseing", 11, 30005);
        kCalculatorCodeCloseing = r6;
        RetCode r4 = new RetCode("kCalculatorCodeRoomError", 12, 30006);
        kCalculatorCodeRoomError = r4;
        RetCode r2 = new RetCode("kCalculatorCodeUinfoError", 13, 30007);
        kCalculatorCodeUinfoError = r2;
        RetCode r14 = new RetCode("kCalculatorCodeBCError", 14, 30008);
        kCalculatorCodeBCError = r14;
        RetCode r15 = new RetCode("kCalculatorCodeGetConfigError", 15, 30009);
        kCalculatorCodeGetConfigError = r15;
        RetCode r16 = new RetCode("kCalculatorCodeGetRoomCharmInfoError", 16, 30010);
        kCalculatorCodeGetRoomCharmInfoError = r16;
        RetCode r17 = new RetCode("kCalculatorCodeAccessTokenError", 17, 30011);
        kCalculatorCodeAccessTokenError = r17;
        RetCode r18 = new RetCode("kCalculatorCodeSNameInvalidError", 18, 30012);
        kCalculatorCodeSNameInvalidError = r18;
        RetCode r19 = new RetCode("kCalculatorCodeUserNotFound", 19, 30013);
        kCalculatorCodeUserNotFound = r19;
        RetCode r20 = new RetCode("kCalculatorCodeDateFormatInvalid", 20, 30014);
        kCalculatorCodeDateFormatInvalid = r20;
        RetCode r21 = new RetCode("kCalculatorCodeOverMaxTimeRange", 21, 30015);
        kCalculatorCodeOverMaxTimeRange = r21;
        RetCode r22 = new RetCode("kCalculatorCodeRoomNotFound", 22, 30016);
        kCalculatorCodeRoomNotFound = r22;
        RetCode r23 = new RetCode("kCalculatorCodeNotSelectGame", 23, 30017);
        kCalculatorCodeNotSelectGame = r23;
        RetCode r24 = new RetCode("kCalculatorCodeHasNoGameRight", 24, 30018);
        kCalculatorCodeHasNoGameRight = r24;
        RetCode r25 = new RetCode("kCalculatorCodeRoomCntOverLimit", 25, 30019);
        kCalculatorCodeRoomCntOverLimit = r25;
        RetCode r26 = new RetCode("UNRECOGNIZED", 26, -1);
        UNRECOGNIZED = r26;
        $VALUES = new RetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26};
        ADAPTER = ProtoAdapter.newEnumAdapter(RetCode.class);
    }

    private RetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RetCode fromValue(int r1) {
        if (r1 == 0) goto L62;
        if (r1 == 20001) goto L60;
        if (r1 == 20002) goto L58;
        switch(r1) {
            case 10001: goto L56;
            case 10002: goto L54;
            case 10003: goto L52;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 30000: goto L50;
            case 30001: goto L48;
            case 30002: goto L46;
            case 30003: goto L44;
            case 30004: goto L42;
            case 30005: goto L40;
            case 30006: goto L38;
            case 30007: goto L36;
            case 30008: goto L34;
            case 30009: goto L32;
            case 30010: goto L30;
            case 30011: goto L28;
            case 30012: goto L26;
            case 30013: goto L24;
            case 30014: goto L22;
            case 30015: goto L20;
            case 30016: goto L18;
            case 30017: goto L16;
            case 30018: goto L14;
            case 30019: goto L12;
            default: goto L10;
        };
    L10:
        return UNRECOGNIZED;
    L12:
        return kCalculatorCodeRoomCntOverLimit;
    L14:
        return kCalculatorCodeHasNoGameRight;
    L16:
        return kCalculatorCodeNotSelectGame;
    L18:
        return kCalculatorCodeRoomNotFound;
    L20:
        return kCalculatorCodeOverMaxTimeRange;
    L22:
        return kCalculatorCodeDateFormatInvalid;
    L24:
        return kCalculatorCodeUserNotFound;
    L26:
        return kCalculatorCodeSNameInvalidError;
    L28:
        return kCalculatorCodeAccessTokenError;
    L30:
        return kCalculatorCodeGetRoomCharmInfoError;
    L32:
        return kCalculatorCodeGetConfigError;
    L34:
        return kCalculatorCodeBCError;
    L36:
        return kCalculatorCodeUinfoError;
    L38:
        return kCalculatorCodeRoomError;
    L40:
        return kCalculatorCodeCloseing;
    L42:
        return kCalculatorCodeOpening;
    L44:
        return kCalculatorCodeNobody;
    L46:
        return kCalculatorCodeInGame;
    L48:
        return kCalculatorCodeNotPrivilege;
    L50:
        return kCalculatorCodeServerErr;
    L52:
        return kParamNotRoomIDError;
    L54:
        return kParamError;
    L56:
        return kTokenUidNotExist;
    L58:
        return kRedisError;
    L60:
        return kMySqlExecError;
    L62:
        return kRetCodeOk;
    }

    public static RetCode valueOf(String r1) {
        return (RetCode) Enum.valueOf(RetCode.class, r1);
    }

    public static RetCode[] values() {
        return (RetCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
