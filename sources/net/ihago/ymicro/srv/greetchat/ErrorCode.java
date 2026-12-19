package net.ihago.ymicro.srv.greetchat;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrorCode extends Enum<ErrorCode> implements WireEnum {
    private static final /* synthetic */ ErrorCode[] $VALUES = null;
    public static final ProtoAdapter<ErrorCode> ADAPTER = null;
    public static final ErrorCode ErrorCodeNonNewRegisterUser = null;
    public static final ErrorCode ErrorCodeNone = null;
    public static final ErrorCode ErrorCodeReachDailyLimit = null;
    public static final ErrorCode ErrorCodeUserInBlackList = null;
    public static final ErrorCode UNRECOGNIZED = null;
    private final int value;

    static {
        ErrorCode r0 = new ErrorCode("ErrorCodeNone", 0, 0);
        ErrorCodeNone = r0;
        ErrorCode r1 = new ErrorCode("ErrorCodeNonNewRegisterUser", 1, 10001);
        ErrorCodeNonNewRegisterUser = r1;
        ErrorCode r3 = new ErrorCode("ErrorCodeUserInBlackList", 2, 10002);
        ErrorCodeUserInBlackList = r3;
        ErrorCode r5 = new ErrorCode("ErrorCodeReachDailyLimit", 3, 10003);
        ErrorCodeReachDailyLimit = r5;
        ErrorCode r7 = new ErrorCode("UNRECOGNIZED", 4, -1);
        UNRECOGNIZED = r7;
        $VALUES = new ErrorCode[]{r0, r1, r3, r5, r7};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrorCode.class);
    }

    private ErrorCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrorCode fromValue(int r0) {
        if (r0 == 0) goto L13;
        switch(r0) {
            case 10001: goto L11;
            case 10002: goto L9;
            case 10003: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return ErrorCodeReachDailyLimit;
    L9:
        return ErrorCodeUserInBlackList;
    L11:
        return ErrorCodeNonNewRegisterUser;
    L13:
        return ErrorCodeNone;
    }

    public static ErrorCode valueOf(String r1) {
        return (ErrorCode) Enum.valueOf(ErrorCode.class, r1);
    }

    public static ErrorCode[] values() {
        return (ErrorCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
