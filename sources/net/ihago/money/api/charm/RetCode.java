package net.ihago.money.api.charm;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RetCode extends Enum<RetCode> implements WireEnum {
    private static final /* synthetic */ RetCode[] $VALUES = null;
    public static final ProtoAdapter<RetCode> ADAPTER = null;
    public static final RetCode UNRECOGNIZED = null;
    public static final RetCode kCharmError = null;
    public static final RetCode kMySqlExecError = null;
    public static final RetCode kParamError = null;
    public static final RetCode kRedisError = null;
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
        RetCode r9 = new RetCode("kCharmError", 5, 3000);
        kCharmError = r9;
        RetCode r11 = new RetCode("kUserInfoError", 6, AdError.MEDIATION_ERROR_CODE);
        kUserInfoError = r11;
        RetCode r13 = new RetCode("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new RetCode[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(RetCode.class);
    }

    private RetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RetCode fromValue(int r1) {
        if (r1 == 0) goto L30;
        if (r1 == 1001) goto L28;
        if (r1 == 1002) goto L26;
        if (r1 == 2001) goto L24;
        if (r1 == 2002) goto L22;
        if (r1 == 3000) goto L20;
        if (r1 == 3001) goto L18;
        return UNRECOGNIZED;
    L18:
        return kUserInfoError;
    L20:
        return kCharmError;
    L22:
        return kRedisError;
    L24:
        return kMySqlExecError;
    L26:
        return kParamError;
    L28:
        return kTokenUidNotExist;
    L30:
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
