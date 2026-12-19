package net.ihago.money.api.gamecoin;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RetCode extends Enum<RetCode> implements WireEnum {
    private static final /* synthetic */ RetCode[] $VALUES = null;
    public static final ProtoAdapter<RetCode> ADAPTER = null;
    public static final RetCode UNRECOGNIZED = null;
    public static final RetCode kGamecoinError = null;
    public static final RetCode kMySqlExecError = null;
    public static final RetCode kParamError = null;
    public static final RetCode kRedisError = null;
    public static final RetCode kRetCodeOk = null;
    public static final RetCode kSignError = null;
    public static final RetCode kTokenUidNotExist = null;
    public static final RetCode kUserInfoError = null;
    public static final RetCode kWeekTaskIDGotError = null;
    public static final RetCode kWeekTaskIDNoEnoughError = null;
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
        RetCode r9 = new RetCode("kGamecoinError", 5, 3000);
        kGamecoinError = r9;
        RetCode r11 = new RetCode("kUserInfoError", 6, AdError.MEDIATION_ERROR_CODE);
        kUserInfoError = r11;
        RetCode r13 = new RetCode("kSignError", 7, 3002);
        kSignError = r13;
        RetCode r12 = new RetCode("kWeekTaskIDGotError", 8, 3003);
        kWeekTaskIDGotError = r12;
        RetCode r10 = new RetCode("kWeekTaskIDNoEnoughError", 9, 3004);
        kWeekTaskIDNoEnoughError = r10;
        RetCode r8 = new RetCode("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r8;
        $VALUES = new RetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(RetCode.class);
    }

    private RetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RetCode fromValue(int r1) {
        if (r1 == 0) goto L33;
        if (r1 == 1001) goto L31;
        if (r1 == 1002) goto L29;
        if (r1 == 2001) goto L27;
        if (r1 == 2002) goto L25;
        switch(r1) {
            case 3000: goto L23;
            case 3001: goto L21;
            case 3002: goto L19;
            case 3003: goto L17;
            case 3004: goto L15;
            default: goto L13;
        };
    L13:
        return UNRECOGNIZED;
    L15:
        return kWeekTaskIDNoEnoughError;
    L17:
        return kWeekTaskIDGotError;
    L19:
        return kSignError;
    L21:
        return kUserInfoError;
    L23:
        return kGamecoinError;
    L25:
        return kRedisError;
    L27:
        return kMySqlExecError;
    L29:
        return kParamError;
    L31:
        return kTokenUidNotExist;
    L33:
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
