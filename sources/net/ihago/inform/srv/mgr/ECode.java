package net.ihago.inform.srv.mgr;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ALLOW_LIMIT = null;
    public static final ECode E_CODE_BUSY = null;
    public static final ECode E_CODE_NotEnoughScore = null;
    public static final ECode E_CODE_NotNeedUnseal = null;
    public static final ECode E_CODE_UNKNOWN_TYPE = null;
    public static final ECode E_CODE_UnsealLimit = null;
    public static final ECode E_OK = null;
    public static final ECode KReturnAging = null;
    public static final ECode KReturnDevBanned = null;
    public static final ECode KReturnDupCallback = null;
    public static final ECode KReturnFreeze = null;
    public static final ECode KReturnReplicate = null;
    public static final ECode KReturnSensitive = null;
    public static final ECode KReturnSerialErr = null;
    public static final ECode KReturnUnfoundAppeal = null;
    public static final ECode NOT_ALLOW_APPEAL = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("E_OK", 0, 0);
        E_OK = r0;
        ECode r1 = new ECode("E_CODE_BUSY", 1, 1000);
        E_CODE_BUSY = r1;
        ECode r3 = new ECode("E_CODE_UNKNOWN_TYPE", 2, 1001);
        E_CODE_UNKNOWN_TYPE = r3;
        ECode r5 = new ECode("E_CODE_NotEnoughScore", 3, 1002);
        E_CODE_NotEnoughScore = r5;
        ECode r7 = new ECode("E_CODE_UnsealLimit", 4, 1003);
        E_CODE_UnsealLimit = r7;
        ECode r9 = new ECode("E_CODE_NotNeedUnseal", 5, 1004);
        E_CODE_NotNeedUnseal = r9;
        ECode r11 = new ECode("KReturnFreeze", 6, 400);
        KReturnFreeze = r11;
        ECode r13 = new ECode("KReturnAging", 7, 401);
        KReturnAging = r13;
        ECode r12 = new ECode("KReturnReplicate", 8, 402);
        KReturnReplicate = r12;
        ECode r10 = new ECode("KReturnSerialErr", 9, 403);
        KReturnSerialErr = r10;
        ECode r8 = new ECode("KReturnDevBanned", 10, 404);
        KReturnDevBanned = r8;
        ECode r6 = new ECode("KReturnDupCallback", 11, 405);
        KReturnDupCallback = r6;
        ECode r4 = new ECode("KReturnUnfoundAppeal", 12, 406);
        KReturnUnfoundAppeal = r4;
        ECode r2 = new ECode("KReturnSensitive", 13, 407);
        KReturnSensitive = r2;
        ECode r14 = new ECode("NOT_ALLOW_APPEAL", 14, 410);
        NOT_ALLOW_APPEAL = r14;
        ECode r15 = new ECode("ALLOW_LIMIT", 15, 411);
        ALLOW_LIMIT = r15;
        ECode r16 = new ECode("UNRECOGNIZED", 16, -1);
        UNRECOGNIZED = r16;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L42;
        if (r1 == 410) goto L40;
        if (r1 == 411) goto L38;
        switch(r1) {
            case 400: goto L36;
            case 401: goto L34;
            case 402: goto L32;
            case 403: goto L30;
            case 404: goto L28;
            case 405: goto L26;
            case 406: goto L24;
            case 407: goto L22;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 1000: goto L20;
            case 1001: goto L18;
            case 1002: goto L16;
            case 1003: goto L14;
            case 1004: goto L12;
            default: goto L10;
        };
    L10:
        return UNRECOGNIZED;
    L12:
        return E_CODE_NotNeedUnseal;
    L14:
        return E_CODE_UnsealLimit;
    L16:
        return E_CODE_NotEnoughScore;
    L18:
        return E_CODE_UNKNOWN_TYPE;
    L20:
        return E_CODE_BUSY;
    L22:
        return KReturnSensitive;
    L24:
        return KReturnUnfoundAppeal;
    L26:
        return KReturnDupCallback;
    L28:
        return KReturnDevBanned;
    L30:
        return KReturnSerialErr;
    L32:
        return KReturnReplicate;
    L34:
        return KReturnAging;
    L36:
        return KReturnFreeze;
    L38:
        return ALLOW_LIMIT;
    L40:
        return NOT_ALLOW_APPEAL;
    L42:
        return E_OK;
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
