package net.ihago.money.api.anchortask;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RetCode extends Enum<RetCode> implements WireEnum {
    private static final /* synthetic */ RetCode[] $VALUES = null;
    public static final ProtoAdapter<RetCode> ADAPTER = null;
    public static final RetCode UNRECOGNIZED = null;
    public static final RetCode kAnchortaskError = null;
    public static final RetCode kCanLuckyBayError = null;
    public static final RetCode kCanPlayError = null;
    public static final RetCode kChaimError = null;
    public static final RetCode kGameError = null;
    public static final RetCode kGuildError = null;
    public static final RetCode kHammerNotEnoughError = null;
    public static final RetCode kLuckyBayNotEnoughError = null;
    public static final RetCode kMySqlExecError = null;
    public static final RetCode kParamError = null;
    public static final RetCode kRedisError = null;
    public static final RetCode kReportError = null;
    public static final RetCode kRetCodeOk = null;
    public static final RetCode kTokenUidNotExist = null;
    public static final RetCode kUserInfoError = null;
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
        RetCode r9 = new RetCode("kAnchortaskError", 5, 3000);
        kAnchortaskError = r9;
        RetCode r11 = new RetCode("kUserInfoError", 6, AdError.MEDIATION_ERROR_CODE);
        kUserInfoError = r11;
        RetCode r13 = new RetCode("kChaimError", 7, 3002);
        kChaimError = r13;
        RetCode r12 = new RetCode("kGameError", 8, 3003);
        kGameError = r12;
        RetCode r10 = new RetCode("kReportError", 9, 3004);
        kReportError = r10;
        RetCode r8 = new RetCode("kCanPlayError", 10, 3005);
        kCanPlayError = r8;
        RetCode r6 = new RetCode("kHammerNotEnoughError", 11, 4001);
        kHammerNotEnoughError = r6;
        RetCode r4 = new RetCode("kLuckyBayNotEnoughError", 12, 4002);
        kLuckyBayNotEnoughError = r4;
        RetCode r2 = new RetCode("kCanLuckyBayError", 13, 4003);
        kCanLuckyBayError = r2;
        RetCode r14 = new RetCode("kGuildError", 14, 5001);
        kGuildError = r14;
        RetCode r15 = new RetCode("UNRECOGNIZED", 15, -1);
        UNRECOGNIZED = r15;
        $VALUES = new RetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(RetCode.class);
    }

    private RetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RetCode fromValue(int r1) {
        if (r1 == 0) goto L46;
        if (r1 == 5001) goto L44;
        if (r1 == 1001) goto L42;
        if (r1 == 1002) goto L40;
        if (r1 == 2001) goto L38;
        if (r1 == 2002) goto L36;
        switch(r1) {
            case 3000: goto L34;
            case 3001: goto L32;
            case 3002: goto L30;
            case 3003: goto L28;
            case 3004: goto L26;
            case 3005: goto L24;
            default: goto L14;
        };
    L14:
        switch(r1) {
            case 4001: goto L22;
            case 4002: goto L20;
            case 4003: goto L18;
            default: goto L16;
        };
    L16:
        return UNRECOGNIZED;
    L18:
        return kCanLuckyBayError;
    L20:
        return kLuckyBayNotEnoughError;
    L22:
        return kHammerNotEnoughError;
    L24:
        return kCanPlayError;
    L26:
        return kReportError;
    L28:
        return kGameError;
    L30:
        return kChaimError;
    L32:
        return kUserInfoError;
    L34:
        return kAnchortaskError;
    L36:
        return kRedisError;
    L38:
        return kMySqlExecError;
    L40:
        return kParamError;
    L42:
        return kTokenUidNotExist;
    L44:
        return kGuildError;
    L46:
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
