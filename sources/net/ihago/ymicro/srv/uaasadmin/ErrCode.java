package net.ihago.ymicro.srv.uaasadmin;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode UNRECOGNIZED = null;
    public static final ErrCode kAuditFail = null;
    public static final ErrCode kDefault = null;
    public static final ErrCode kIllegalReceiptNo = null;
    public static final ErrCode kMobileAlreadyBind = null;
    public static final ErrCode kNoClaimPermission = null;
    public static final ErrCode kNoPermission = null;
    public static final ErrCode kOrderAlreadyExist = null;
    public static final ErrCode kOssGetUploadParamsFail = null;
    public static final ErrCode kSystemBusy = null;
    public static final ErrCode kSystemError = null;
    public static final ErrCode kVerifyFail = null;
    public static final ErrCode kVerifyVidFail = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("kDefault", 0, 0);
        kDefault = r0;
        ErrCode r1 = new ErrCode("kSystemBusy", 1, 4000);
        kSystemBusy = r1;
        ErrCode r3 = new ErrCode("kSystemError", 2, 4001);
        kSystemError = r3;
        ErrCode r5 = new ErrCode("kVerifyVidFail", 3, 4002);
        kVerifyVidFail = r5;
        ErrCode r7 = new ErrCode("kOrderAlreadyExist", 4, 4003);
        kOrderAlreadyExist = r7;
        ErrCode r9 = new ErrCode("kMobileAlreadyBind", 5, 4004);
        kMobileAlreadyBind = r9;
        ErrCode r11 = new ErrCode("kOssGetUploadParamsFail", 6, 4005);
        kOssGetUploadParamsFail = r11;
        ErrCode r13 = new ErrCode("kVerifyFail", 7, 4006);
        kVerifyFail = r13;
        ErrCode r12 = new ErrCode("kIllegalReceiptNo", 8, 4007);
        kIllegalReceiptNo = r12;
        ErrCode r10 = new ErrCode("kNoClaimPermission", 9, 4101);
        kNoClaimPermission = r10;
        ErrCode r8 = new ErrCode("kNoPermission", 10, 4102);
        kNoPermission = r8;
        ErrCode r6 = new ErrCode("kAuditFail", 11, 4103);
        kAuditFail = r6;
        ErrCode r4 = new ErrCode("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r4;
        $VALUES = new ErrCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r0) {
        if (r0 == 0) goto L30;
        switch(r0) {
            case 4000: goto L28;
            case 4001: goto L26;
            case 4002: goto L24;
            case 4003: goto L22;
            case 4004: goto L20;
            case 4005: goto L18;
            case 4006: goto L16;
            case 4007: goto L14;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 4101: goto L12;
            case 4102: goto L10;
            case 4103: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return kAuditFail;
    L10:
        return kNoPermission;
    L12:
        return kNoClaimPermission;
    L14:
        return kIllegalReceiptNo;
    L16:
        return kVerifyFail;
    L18:
        return kOssGetUploadParamsFail;
    L20:
        return kMobileAlreadyBind;
    L22:
        return kOrderAlreadyExist;
    L24:
        return kVerifyVidFail;
    L26:
        return kSystemError;
    L28:
        return kSystemBusy;
    L30:
        return kDefault;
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
