package net.ihago.money.api.mask;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum MaskRetCode extends Enum<MaskRetCode> implements WireEnum {
    private static final /* synthetic */ MaskRetCode[] $VALUES = null;
    public static final ProtoAdapter<MaskRetCode> ADAPTER = null;
    public static final MaskRetCode UNRECOGNIZED = null;
    public static final MaskRetCode kMaskCodeBCError = null;
    public static final MaskRetCode kMaskCodeExpireError = null;
    public static final MaskRetCode kMaskCodeNotOpen = null;
    public static final MaskRetCode kMaskCodeOvoReqError = null;
    public static final MaskRetCode kMaskCodeOvoRetError = null;
    public static final MaskRetCode kMaskCodeParamError = null;
    public static final MaskRetCode kMaskCodeTokenError = null;
    public static final MaskRetCode kMaskCodeTypeError = null;
    public static final MaskRetCode kMySqlExecError = null;
    public static final MaskRetCode kParamError = null;
    public static final MaskRetCode kParamUidInvalid = null;
    public static final MaskRetCode kRedisError = null;
    public static final MaskRetCode kRetCodeOk = null;
    public static final MaskRetCode kTokenUidNotExist = null;
    private final int value;

    static {
        MaskRetCode r0 = new MaskRetCode("kRetCodeOk", 0, 0);
        kRetCodeOk = r0;
        MaskRetCode r1 = new MaskRetCode("kTokenUidNotExist", 1, 10001);
        kTokenUidNotExist = r1;
        MaskRetCode r3 = new MaskRetCode("kParamUidInvalid", 2, 10002);
        kParamUidInvalid = r3;
        MaskRetCode r5 = new MaskRetCode("kParamError", 3, 10004);
        kParamError = r5;
        MaskRetCode r7 = new MaskRetCode("kMySqlExecError", 4, 20001);
        kMySqlExecError = r7;
        MaskRetCode r9 = new MaskRetCode("kRedisError", 5, 20002);
        kRedisError = r9;
        MaskRetCode r11 = new MaskRetCode("kMaskCodeTypeError", 6, 30000);
        kMaskCodeTypeError = r11;
        MaskRetCode r13 = new MaskRetCode("kMaskCodeTokenError", 7, 30001);
        kMaskCodeTokenError = r13;
        MaskRetCode r12 = new MaskRetCode("kMaskCodeExpireError", 8, 30002);
        kMaskCodeExpireError = r12;
        MaskRetCode r10 = new MaskRetCode("kMaskCodeParamError", 9, 30003);
        kMaskCodeParamError = r10;
        MaskRetCode r8 = new MaskRetCode("kMaskCodeNotOpen", 10, 30004);
        kMaskCodeNotOpen = r8;
        MaskRetCode r6 = new MaskRetCode("kMaskCodeBCError", 11, 40000);
        kMaskCodeBCError = r6;
        MaskRetCode r4 = new MaskRetCode("kMaskCodeOvoReqError", 12, 50000);
        kMaskCodeOvoReqError = r4;
        MaskRetCode r2 = new MaskRetCode("kMaskCodeOvoRetError", 13, 50001);
        kMaskCodeOvoRetError = r2;
        MaskRetCode r14 = new MaskRetCode("UNRECOGNIZED", 14, -1);
        UNRECOGNIZED = r14;
        $VALUES = new MaskRetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14};
        ADAPTER = ProtoAdapter.newEnumAdapter(MaskRetCode.class);
    }

    private MaskRetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MaskRetCode fromValue(int r1) {
        if (r1 == 0) goto L46;
        if (r1 == 10004) goto L44;
        if (r1 == 40000) goto L42;
        if (r1 == 10001) goto L40;
        if (r1 == 10002) goto L38;
        if (r1 == 20001) goto L36;
        if (r1 == 20002) goto L34;
        switch(r1) {
            case 30000: goto L32;
            case 30001: goto L30;
            case 30002: goto L28;
            case 30003: goto L26;
            case 30004: goto L24;
            default: goto L16;
        };
    L16:
        switch(r1) {
            case 50000: goto L22;
            case 50001: goto L20;
            default: goto L18;
        };
    L18:
        return UNRECOGNIZED;
    L20:
        return kMaskCodeOvoRetError;
    L22:
        return kMaskCodeOvoReqError;
    L24:
        return kMaskCodeNotOpen;
    L26:
        return kMaskCodeParamError;
    L28:
        return kMaskCodeExpireError;
    L30:
        return kMaskCodeTokenError;
    L32:
        return kMaskCodeTypeError;
    L34:
        return kRedisError;
    L36:
        return kMySqlExecError;
    L38:
        return kParamUidInvalid;
    L40:
        return kTokenUidNotExist;
    L42:
        return kMaskCodeBCError;
    L44:
        return kParamError;
    L46:
        return kRetCodeOk;
    }

    public static MaskRetCode valueOf(String r1) {
        return (MaskRetCode) Enum.valueOf(MaskRetCode.class, r1);
    }

    public static MaskRetCode[] values() {
        return (MaskRetCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
