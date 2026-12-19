package net.ihago.room.srv.celebration;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode ErrCodeBuyBalanceNotEnough = null;
    public static final ErrCode ErrCodeImageViolation = null;
    public static final ErrCode ErrCodeIssueFailed = null;
    public static final ErrCode ErrCodeNoPrivilege = null;
    public static final ErrCode ErrCodeNotExist = null;
    public static final ErrCode ErrCodeNowAuditing = null;
    public static final ErrCode ErrCodeSensitiveWord = null;
    public static final ErrCode ErrCodeSuc = null;
    public static final ErrCode UNRECOGNIZED = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("ErrCodeSuc", 0, 0);
        ErrCodeSuc = r0;
        ErrCode r1 = new ErrCode("ErrCodeSensitiveWord", 1, 10001);
        ErrCodeSensitiveWord = r1;
        ErrCode r3 = new ErrCode("ErrCodeImageViolation", 2, 10002);
        ErrCodeImageViolation = r3;
        ErrCode r5 = new ErrCode("ErrCodeNowAuditing", 3, 10003);
        ErrCodeNowAuditing = r5;
        ErrCode r7 = new ErrCode("ErrCodeBuyBalanceNotEnough", 4, 100011);
        ErrCodeBuyBalanceNotEnough = r7;
        ErrCode r9 = new ErrCode("ErrCodeIssueFailed", 5, 100015);
        ErrCodeIssueFailed = r9;
        ErrCode r11 = new ErrCode("ErrCodeNoPrivilege", 6, 100021);
        ErrCodeNoPrivilege = r11;
        ErrCode r13 = new ErrCode("ErrCodeNotExist", 7, 100022);
        ErrCodeNotExist = r13;
        ErrCode r12 = new ErrCode("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r12;
        $VALUES = new ErrCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r0) {
        switch(r0) {
            case 0: goto L20;
            case 10001: goto L18;
            case 10002: goto L16;
            case 10003: goto L14;
            case 100011: goto L12;
            case 100015: goto L10;
            case 100021: goto L8;
            case 100022: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return ErrCodeNotExist;
    L8:
        return ErrCodeNoPrivilege;
    L10:
        return ErrCodeIssueFailed;
    L12:
        return ErrCodeBuyBalanceNotEnough;
    L14:
        return ErrCodeNowAuditing;
    L16:
        return ErrCodeImageViolation;
    L18:
        return ErrCodeSensitiveWord;
    L20:
        return ErrCodeSuc;
    }

    public static ErrCode valueOf(String r1) {
        return (ErrCode) Enum.valueOf(ErrCode.class, r1);
    }

    public static ErrCode[] values() {
        return (ErrCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
