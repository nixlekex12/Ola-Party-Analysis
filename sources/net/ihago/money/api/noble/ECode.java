package net.ihago.money.api.noble;

import com.inmobi.unification.sdk.InitializationStatus;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode BCError = null;
    public static final ECode BssBuyRecordNotExist = null;
    public static final ECode BssError = null;
    public static final ECode BssNetwordBad = null;
    public static final ECode BssNobleServiceNotOpen = null;
    public static final ECode BssRenewTimesOverLimit = null;
    public static final ECode BssUserInBlackList = null;
    public static final ECode BssUserNotExist = null;
    public static final ECode BssUserNotInSmokingList = null;
    public static final ECode MySqlExecError = null;
    public static final ECode ParamError = null;
    public static final ECode ParamRoomIDInvalid = null;
    public static final ECode ParamUidInvalid = null;
    public static final ECode RedisError = null;
    public static final ECode Success = null;
    public static final ECode TokenInvalid = null;
    public static final ECode TokenNotExist = null;
    public static final ECode TokenUidNotExist = null;
    public static final ECode UNRECOGNIZED = null;
    public static final ECode UserServiceError = null;
    private final int value;

    static {
        ECode r0 = new ECode(InitializationStatus.SUCCESS, 0, 0);
        Success = r0;
        ECode r1 = new ECode("TokenUidNotExist", 1, 10001);
        TokenUidNotExist = r1;
        ECode r3 = new ECode("ParamUidInvalid", 2, 10002);
        ParamUidInvalid = r3;
        ECode r5 = new ECode("ParamError", 3, 10003);
        ParamError = r5;
        ECode r7 = new ECode("ParamRoomIDInvalid", 4, 10004);
        ParamRoomIDInvalid = r7;
        ECode r9 = new ECode("TokenNotExist", 5, 10005);
        TokenNotExist = r9;
        ECode r11 = new ECode("TokenInvalid", 6, 10006);
        TokenInvalid = r11;
        ECode r13 = new ECode("MySqlExecError", 7, 20001);
        MySqlExecError = r13;
        ECode r12 = new ECode("RedisError", 8, 20002);
        RedisError = r12;
        ECode r10 = new ECode("BssError", 9, 30000);
        BssError = r10;
        ECode r8 = new ECode("BssNetwordBad", 10, 30001);
        BssNetwordBad = r8;
        ECode r6 = new ECode("BssNobleServiceNotOpen", 11, 30100);
        BssNobleServiceNotOpen = r6;
        ECode r4 = new ECode("BssUserNotInSmokingList", 12, 30101);
        BssUserNotInSmokingList = r4;
        ECode r2 = new ECode("BssUserInBlackList", 13, 30102);
        BssUserInBlackList = r2;
        ECode r14 = new ECode("BssUserNotExist", 14, 30103);
        BssUserNotExist = r14;
        ECode r15 = new ECode("BssBuyRecordNotExist", 15, 302000);
        BssBuyRecordNotExist = r15;
        ECode r16 = new ECode("BssRenewTimesOverLimit", 16, 30201);
        BssRenewTimesOverLimit = r16;
        ECode r17 = new ECode("BCError", 17, 40000);
        BCError = r17;
        ECode r18 = new ECode("UserServiceError", 18, 50000);
        UserServiceError = r18;
        ECode r19 = new ECode("UNRECOGNIZED", 19, -1);
        UNRECOGNIZED = r19;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L60;
        if (r1 == 30201) goto L58;
        if (r1 == 40000) goto L56;
        if (r1 == 50000) goto L54;
        if (r1 == 302000) goto L52;
        if (r1 == 20001) goto L50;
        if (r1 == 20002) goto L48;
        if (r1 == 30000) goto L46;
        if (r1 == 30001) goto L44;
        switch(r1) {
            case 10001: goto L42;
            case 10002: goto L40;
            case 10003: goto L38;
            case 10004: goto L36;
            case 10005: goto L34;
            case 10006: goto L32;
            default: goto L20;
        };
    L20:
        switch(r1) {
            case 30100: goto L30;
            case 30101: goto L28;
            case 30102: goto L26;
            case 30103: goto L24;
            default: goto L22;
        };
    L22:
        return UNRECOGNIZED;
    L24:
        return BssUserNotExist;
    L26:
        return BssUserInBlackList;
    L28:
        return BssUserNotInSmokingList;
    L30:
        return BssNobleServiceNotOpen;
    L32:
        return TokenInvalid;
    L34:
        return TokenNotExist;
    L36:
        return ParamRoomIDInvalid;
    L38:
        return ParamError;
    L40:
        return ParamUidInvalid;
    L42:
        return TokenUidNotExist;
    L44:
        return BssNetwordBad;
    L46:
        return BssError;
    L48:
        return RedisError;
    L50:
        return MySqlExecError;
    L52:
        return BssBuyRecordNotExist;
    L54:
        return UserServiceError;
    L56:
        return BCError;
    L58:
        return BssRenewTimesOverLimit;
    L60:
        return Success;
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
