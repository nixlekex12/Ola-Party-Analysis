package net.ihago.money.api.mpl;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RetCode extends Enum<RetCode> implements WireEnum {
    private static final /* synthetic */ RetCode[] $VALUES = null;
    public static final ProtoAdapter<RetCode> ADAPTER = null;
    public static final RetCode UNRECOGNIZED = null;
    public static final RetCode kCashOutNoBindPhone = null;
    public static final RetCode kCashOutNumberError = null;
    public static final RetCode kMplError = null;
    public static final RetCode kMySqlExecError = null;
    public static final RetCode kParamError = null;
    public static final RetCode kRedisError = null;
    public static final RetCode kRetCodeOk = null;
    public static final RetCode kRupeeNoEnoughError = null;
    public static final RetCode kSignError = null;
    public static final RetCode kTokenUidNotExist = null;
    public static final RetCode kUserInfoError = null;
    public static final RetCode kVerifyCodeExpire = null;
    public static final RetCode kVerifyCodeNotHeaderLang = null;
    public static final RetCode kVerifyCodePhoneNumberBond = null;
    public static final RetCode kVerifyCodePhoneNumberError = null;
    public static final RetCode kVerifyCodeSignError = null;
    public static final RetCode kVerifyCodeUaasError = null;
    public static final RetCode kVerifyCodeUserBondPhone = null;
    public static final RetCode kVitalityNoEnoughError = null;
    private final int value;

    static {
        RetCode r0 = new RetCode("kRetCodeOk", 0, 0);
        kRetCodeOk = r0;
        RetCode r1 = new RetCode("kTokenUidNotExist", 1, 1001);
        kTokenUidNotExist = r1;
        RetCode r3 = new RetCode("kParamError", 2, 1002);
        kParamError = r3;
        RetCode r5 = new RetCode("kMySqlExecError", 3, AdError.INTERNAL_ERROR_CODE);
        kMySqlExecError = r5;
        RetCode r7 = new RetCode("kRedisError", 4, AdError.CACHE_ERROR_CODE);
        kRedisError = r7;
        RetCode r9 = new RetCode("kMplError", 5, 3000);
        kMplError = r9;
        RetCode r11 = new RetCode("kUserInfoError", 6, AdError.MEDIATION_ERROR_CODE);
        kUserInfoError = r11;
        RetCode r13 = new RetCode("kSignError", 7, 3002);
        kSignError = r13;
        RetCode r12 = new RetCode("kVitalityNoEnoughError", 8, 3004);
        kVitalityNoEnoughError = r12;
        RetCode r10 = new RetCode("kRupeeNoEnoughError", 9, 3005);
        kRupeeNoEnoughError = r10;
        RetCode r8 = new RetCode("kVerifyCodeUaasError", 10, 5001);
        kVerifyCodeUaasError = r8;
        RetCode r6 = new RetCode("kVerifyCodePhoneNumberError", 11, 5002);
        kVerifyCodePhoneNumberError = r6;
        RetCode r4 = new RetCode("kVerifyCodeUserBondPhone", 12, 5003);
        kVerifyCodeUserBondPhone = r4;
        RetCode r2 = new RetCode("kVerifyCodePhoneNumberBond", 13, 5004);
        kVerifyCodePhoneNumberBond = r2;
        RetCode r14 = new RetCode("kVerifyCodeExpire", 14, 5005);
        kVerifyCodeExpire = r14;
        RetCode r15 = new RetCode("kVerifyCodeSignError", 15, 5006);
        kVerifyCodeSignError = r15;
        RetCode r16 = new RetCode("kVerifyCodeNotHeaderLang", 16, 5007);
        kVerifyCodeNotHeaderLang = r16;
        RetCode r17 = new RetCode("kCashOutNoBindPhone", 17, 5008);
        kCashOutNoBindPhone = r17;
        RetCode r18 = new RetCode("kCashOutNumberError", 18, 5009);
        kCashOutNumberError = r18;
        RetCode r19 = new RetCode("UNRECOGNIZED", 19, -1);
        UNRECOGNIZED = r19;
        $VALUES = new RetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19};
        ADAPTER = ProtoAdapter.newEnumAdapter(RetCode.class);
    }

    private RetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RetCode fromValue(int r1) {
        if (r1 == 0) goto L56;
        if (r1 == 1001) goto L54;
        if (r1 == 1002) goto L52;
        if (r1 == 2001) goto L50;
        if (r1 == 2002) goto L48;
        if (r1 == 3004) goto L46;
        if (r1 == 3005) goto L44;
        switch(r1) {
            case 3000: goto L42;
            case 3001: goto L40;
            case 3002: goto L38;
            default: goto L16;
        };
    L16:
        switch(r1) {
            case 5001: goto L36;
            case 5002: goto L34;
            case 5003: goto L32;
            case 5004: goto L30;
            case 5005: goto L28;
            case 5006: goto L26;
            case 5007: goto L24;
            case 5008: goto L22;
            case 5009: goto L20;
            default: goto L18;
        };
    L18:
        return UNRECOGNIZED;
    L20:
        return kCashOutNumberError;
    L22:
        return kCashOutNoBindPhone;
    L24:
        return kVerifyCodeNotHeaderLang;
    L26:
        return kVerifyCodeSignError;
    L28:
        return kVerifyCodeExpire;
    L30:
        return kVerifyCodePhoneNumberBond;
    L32:
        return kVerifyCodeUserBondPhone;
    L34:
        return kVerifyCodePhoneNumberError;
    L36:
        return kVerifyCodeUaasError;
    L38:
        return kSignError;
    L40:
        return kUserInfoError;
    L42:
        return kMplError;
    L44:
        return kRupeeNoEnoughError;
    L46:
        return kVitalityNoEnoughError;
    L48:
        return kRedisError;
    L50:
        return kMySqlExecError;
    L52:
        return kParamError;
    L54:
        return kTokenUidNotExist;
    L56:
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
