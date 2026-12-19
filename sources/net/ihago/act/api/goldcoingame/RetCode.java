package net.ihago.act.api.goldcoingame;

import com.facebook.ads.AdError;
import com.huawei.hms.support.api.entity.auth.AuthCode;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum RetCode extends Enum<RetCode> implements WireEnum {
    private static final /* synthetic */ RetCode[] $VALUES = null;
    public static final ProtoAdapter<RetCode> ADAPTER = null;
    public static final RetCode KAlreadyGot = null;
    public static final RetCode KCoinsIllegal = null;
    public static final RetCode UNRECOGNIZED = null;
    public static final RetCode kBossRepeatInsert = null;
    public static final RetCode kGameIDNotConfig = null;
    public static final RetCode kLottoCodeActivityNotDraw = null;
    public static final RetCode kLottoCodeAwardInfoAlreadyExists = null;
    public static final RetCode kLottoCodeAwardUserInfoNotExists = null;
    public static final RetCode kLottoCodeOverMaxTimes = null;
    public static final RetCode kLottoCodePayTmAlreadyBindByOthers = null;
    public static final RetCode kLottoCodePhoneAlreadyBindByOthers = null;
    public static final RetCode kMallExchangeCodeAddIconFrameError = null;
    public static final RetCode kMallExchangeCodeChargeIdNotExist = null;
    public static final RetCode kMallExchangeCodeNoBindPhone = null;
    public static final RetCode kMallExchangeCodeNotEnoughBalance = null;
    public static final RetCode kMallExchangeCodeNotEnoughItem = null;
    public static final RetCode kMallExchangeCodeNotItemId = null;
    public static final RetCode kMallExchangeCodeReachPersonLimit = null;
    public static final RetCode kMallExchangeRedeemCodeNotExists = null;
    public static final RetCode kMallTypeNotSupport = null;
    public static final RetCode kMallVerifyCodeExpire = null;
    public static final RetCode kMallVerifyCodeNotHeaderLang = null;
    public static final RetCode kMallVerifyCodePhoneNumberBond = null;
    public static final RetCode kMallVerifyCodePhoneNumberError = null;
    public static final RetCode kMallVerifyCodeSignError = null;
    public static final RetCode kMallVerifyCodeUaasError = null;
    public static final RetCode kMallVerifyCodeUserBondPhone = null;
    public static final RetCode kMySqlExecError = null;
    public static final RetCode kNotEnoughCoins = null;
    public static final RetCode kNotGuestRegister = null;
    public static final RetCode kParamError = null;
    public static final RetCode kRedisError = null;
    public static final RetCode kRetCodeOk = null;
    public static final RetCode kRetCodeSystem = null;
    public static final RetCode kRetNotAllow = null;
    public static final RetCode kSignError = null;
    public static final RetCode kTokenUidNotExist = null;
    public static final RetCode kTreasureCodeIsGuest = null;
    public static final RetCode kTreasureCodeIsOldUser = null;
    public static final RetCode kTreasureCodeNotEnoughBalance = null;
    public static final RetCode kTreasureCodeNotEnoughDayNum = null;
    public static final RetCode kTreasureCodeNotTreasureId = null;
    public static final RetCode kTreasureCodeReachPersonLimit = null;
    public static final RetCode kUserCoinLock = null;
    public static final RetCode kUserEmptyLang = null;
    public static final RetCode kUserEmptyRegion = null;
    private final int value;

    static {
        RetCode r0 = new RetCode("kRetCodeOk", 0, 0);
        kRetCodeOk = r0;
        RetCode r1 = new RetCode("kRetNotAllow", 1, 1);
        kRetNotAllow = r1;
        RetCode r3 = new RetCode("kRetCodeSystem", 2, 999);
        kRetCodeSystem = r3;
        RetCode r5 = new RetCode("kTokenUidNotExist", 3, 1001);
        kTokenUidNotExist = r5;
        RetCode r7 = new RetCode("kParamError", 4, 1002);
        kParamError = r7;
        RetCode r9 = new RetCode("kUserCoinLock", 5, 1003);
        kUserCoinLock = r9;
        RetCode r11 = new RetCode("kNotEnoughCoins", 6, 1004);
        kNotEnoughCoins = r11;
        RetCode r13 = new RetCode("kSignError", 7, 1005);
        kSignError = r13;
        RetCode r12 = new RetCode("kGameIDNotConfig", 8, 1006);
        kGameIDNotConfig = r12;
        RetCode r10 = new RetCode("KCoinsIllegal", 9, 1007);
        KCoinsIllegal = r10;
        RetCode r8 = new RetCode("kUserEmptyRegion", 10, 1008);
        kUserEmptyRegion = r8;
        RetCode r6 = new RetCode("kUserEmptyLang", 11, 1009);
        kUserEmptyLang = r6;
        RetCode r4 = new RetCode("kMySqlExecError", 12, AdError.INTERNAL_ERROR_CODE);
        kMySqlExecError = r4;
        RetCode r2 = new RetCode("kRedisError", 13, AdError.CACHE_ERROR_CODE);
        kRedisError = r2;
        RetCode r14 = new RetCode("kNotGuestRegister", 14, 3100);
        kNotGuestRegister = r14;
        RetCode r15 = new RetCode("KAlreadyGot", 15, 3101);
        KAlreadyGot = r15;
        RetCode r16 = new RetCode("kMallExchangeCodeNotItemId", 16, 5001);
        kMallExchangeCodeNotItemId = r16;
        RetCode r17 = new RetCode("kMallExchangeCodeNotEnoughItem", 17, 5002);
        kMallExchangeCodeNotEnoughItem = r17;
        RetCode r18 = new RetCode("kMallExchangeCodeNotEnoughBalance", 18, 5003);
        kMallExchangeCodeNotEnoughBalance = r18;
        RetCode r19 = new RetCode("kMallExchangeCodeReachPersonLimit", 19, 5004);
        kMallExchangeCodeReachPersonLimit = r19;
        RetCode r20 = new RetCode("kMallExchangeCodeNoBindPhone", 20, 5005);
        kMallExchangeCodeNoBindPhone = r20;
        RetCode r21 = new RetCode("kMallExchangeCodeAddIconFrameError", 21, 5006);
        kMallExchangeCodeAddIconFrameError = r21;
        RetCode r22 = new RetCode("kMallExchangeCodeChargeIdNotExist", 22, 5007);
        kMallExchangeCodeChargeIdNotExist = r22;
        RetCode r23 = new RetCode("kMallVerifyCodeUaasError", 23, 5008);
        kMallVerifyCodeUaasError = r23;
        RetCode r24 = new RetCode("kMallVerifyCodePhoneNumberError", 24, 5009);
        kMallVerifyCodePhoneNumberError = r24;
        RetCode r25 = new RetCode("kMallVerifyCodeUserBondPhone", 25, 5010);
        kMallVerifyCodeUserBondPhone = r25;
        RetCode r26 = new RetCode("kMallVerifyCodePhoneNumberBond", 26, 5011);
        kMallVerifyCodePhoneNumberBond = r26;
        RetCode r27 = new RetCode("kMallVerifyCodeExpire", 27, 5012);
        kMallVerifyCodeExpire = r27;
        RetCode r28 = new RetCode("kMallVerifyCodeSignError", 28, 5013);
        kMallVerifyCodeSignError = r28;
        RetCode r29 = new RetCode("kMallVerifyCodeNotHeaderLang", 29, 5014);
        kMallVerifyCodeNotHeaderLang = r29;
        RetCode r30 = new RetCode("kMallTypeNotSupport", 30, 5015);
        kMallTypeNotSupport = r30;
        RetCode r31 = new RetCode("kMallExchangeRedeemCodeNotExists", 31, 5016);
        kMallExchangeRedeemCodeNotExists = r31;
        RetCode r32 = new RetCode("kTreasureCodeNotTreasureId", 32, 6001);
        kTreasureCodeNotTreasureId = r32;
        RetCode r33 = new RetCode("kTreasureCodeNotEnoughBalance", 33, 6002);
        kTreasureCodeNotEnoughBalance = r33;
        RetCode r34 = new RetCode("kTreasureCodeReachPersonLimit", 34, 6003);
        kTreasureCodeReachPersonLimit = r34;
        RetCode r35 = new RetCode("kTreasureCodeIsGuest", 35, AuthCode.StatusCode.PERMISSION_NOT_EXIST);
        kTreasureCodeIsGuest = r35;
        RetCode r36 = new RetCode("kTreasureCodeIsOldUser", 36, AuthCode.StatusCode.PERMISSION_NOT_AUTHORIZED);
        kTreasureCodeIsOldUser = r36;
        RetCode r37 = new RetCode("kTreasureCodeNotEnoughDayNum", 37, AuthCode.StatusCode.PERMISSION_EXPIRED);
        kTreasureCodeNotEnoughDayNum = r37;
        RetCode r38 = new RetCode("kLottoCodeActivityNotDraw", 38, 6101);
        kLottoCodeActivityNotDraw = r38;
        RetCode r39 = new RetCode("kLottoCodeAwardUserInfoNotExists", 39, 6102);
        kLottoCodeAwardUserInfoNotExists = r39;
        RetCode r40 = new RetCode("kLottoCodeOverMaxTimes", 40, 6103);
        kLottoCodeOverMaxTimes = r40;
        RetCode r41 = new RetCode("kLottoCodeAwardInfoAlreadyExists", 41, 6104);
        kLottoCodeAwardInfoAlreadyExists = r41;
        RetCode r42 = new RetCode("kLottoCodePhoneAlreadyBindByOthers", 42, 6105);
        kLottoCodePhoneAlreadyBindByOthers = r42;
        RetCode r43 = new RetCode("kLottoCodePayTmAlreadyBindByOthers", 43, 6106);
        kLottoCodePayTmAlreadyBindByOthers = r43;
        RetCode r44 = new RetCode("kBossRepeatInsert", 44, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR_CODE);
        kBossRepeatInsert = r44;
        RetCode r45 = new RetCode("UNRECOGNIZED", 45, -1);
        UNRECOGNIZED = r45;
        $VALUES = new RetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45};
        ADAPTER = ProtoAdapter.newEnumAdapter(RetCode.class);
    }

    private RetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RetCode fromValue(int r1) {
        if (r1 == 0) goto L112;
        if (r1 == 1) goto L110;
        if (r1 == 999) goto L108;
        if (r1 == 7001) goto L106;
        if (r1 == 2001) goto L104;
        if (r1 == 2002) goto L102;
        if (r1 == 3100) goto L100;
        if (r1 == 3101) goto L98;
        switch(r1) {
            case 1001: goto L96;
            case 1002: goto L94;
            case 1003: goto L92;
            case 1004: goto L90;
            case 1005: goto L88;
            case 1006: goto L86;
            case 1007: goto L84;
            case 1008: goto L82;
            case 1009: goto L80;
            default: goto L18;
        };
    L18:
        switch(r1) {
            case 5001: goto L78;
            case 5002: goto L76;
            case 5003: goto L74;
            case 5004: goto L72;
            case 5005: goto L70;
            case 5006: goto L68;
            case 5007: goto L66;
            case 5008: goto L64;
            case 5009: goto L62;
            case 5010: goto L60;
            case 5011: goto L58;
            case 5012: goto L56;
            case 5013: goto L54;
            case 5014: goto L52;
            case 5015: goto L50;
            case 5016: goto L48;
            default: goto L19;
        };
    L19:
        switch(r1) {
            case 6001: goto L46;
            case 6002: goto L44;
            case 6003: goto L42;
            case 6004: goto L40;
            case 6005: goto L38;
            case 6006: goto L36;
            default: goto L20;
        };
    L20:
        switch(r1) {
            case 6101: goto L34;
            case 6102: goto L32;
            case 6103: goto L30;
            case 6104: goto L28;
            case 6105: goto L26;
            case 6106: goto L24;
            default: goto L22;
        };
    L22:
        return UNRECOGNIZED;
    L24:
        return kLottoCodePayTmAlreadyBindByOthers;
    L26:
        return kLottoCodePhoneAlreadyBindByOthers;
    L28:
        return kLottoCodeAwardInfoAlreadyExists;
    L30:
        return kLottoCodeOverMaxTimes;
    L32:
        return kLottoCodeAwardUserInfoNotExists;
    L34:
        return kLottoCodeActivityNotDraw;
    L36:
        return kTreasureCodeNotEnoughDayNum;
    L38:
        return kTreasureCodeIsOldUser;
    L40:
        return kTreasureCodeIsGuest;
    L42:
        return kTreasureCodeReachPersonLimit;
    L44:
        return kTreasureCodeNotEnoughBalance;
    L46:
        return kTreasureCodeNotTreasureId;
    L48:
        return kMallExchangeRedeemCodeNotExists;
    L50:
        return kMallTypeNotSupport;
    L52:
        return kMallVerifyCodeNotHeaderLang;
    L54:
        return kMallVerifyCodeSignError;
    L56:
        return kMallVerifyCodeExpire;
    L58:
        return kMallVerifyCodePhoneNumberBond;
    L60:
        return kMallVerifyCodeUserBondPhone;
    L62:
        return kMallVerifyCodePhoneNumberError;
    L64:
        return kMallVerifyCodeUaasError;
    L66:
        return kMallExchangeCodeChargeIdNotExist;
    L68:
        return kMallExchangeCodeAddIconFrameError;
    L70:
        return kMallExchangeCodeNoBindPhone;
    L72:
        return kMallExchangeCodeReachPersonLimit;
    L74:
        return kMallExchangeCodeNotEnoughBalance;
    L76:
        return kMallExchangeCodeNotEnoughItem;
    L78:
        return kMallExchangeCodeNotItemId;
    L80:
        return kUserEmptyLang;
    L82:
        return kUserEmptyRegion;
    L84:
        return KCoinsIllegal;
    L86:
        return kGameIDNotConfig;
    L88:
        return kSignError;
    L90:
        return kNotEnoughCoins;
    L92:
        return kUserCoinLock;
    L94:
        return kParamError;
    L96:
        return kTokenUidNotExist;
    L98:
        return KAlreadyGot;
    L100:
        return kNotGuestRegister;
    L102:
        return kRedisError;
    L104:
        return kMySqlExecError;
    L106:
        return kBossRepeatInsert;
    L108:
        return kRetCodeSystem;
    L110:
        return kRetNotAllow;
    L112:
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
