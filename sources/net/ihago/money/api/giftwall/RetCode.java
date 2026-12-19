package net.ihago.money.api.giftwall;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RetCode extends Enum<RetCode> implements WireEnum {
    private static final /* synthetic */ RetCode[] $VALUES = null;
    public static final ProtoAdapter<RetCode> ADAPTER = null;
    public static final RetCode UNRECOGNIZED = null;
    public static final RetCode kMySqlExecError = null;
    public static final RetCode kParamError = null;
    public static final RetCode kParamSeqIdError = null;
    public static final RetCode kParamSnameError = null;
    public static final RetCode kRedisError = null;
    public static final RetCode kRetCodeOk = null;
    public static final RetCode kTokenUidNotExist = null;
    private final int value;

    static {
        RetCode r0 = new RetCode("kRetCodeOk", 0, 0);
        kRetCodeOk = r0;
        RetCode r1 = new RetCode("kTokenUidNotExist", 1, 1001);
        kTokenUidNotExist = r1;
        RetCode r3 = new RetCode("kParamError", 2, 1002);
        kParamError = r3;
        RetCode r5 = new RetCode("kParamSnameError", 3, 1003);
        kParamSnameError = r5;
        RetCode r7 = new RetCode("kParamSeqIdError", 4, 1004);
        kParamSeqIdError = r7;
        RetCode r9 = new RetCode("kMySqlExecError", 5, AdError.INTERNAL_ERROR_CODE);
        kMySqlExecError = r9;
        RetCode r11 = new RetCode("kRedisError", 6, AdError.CACHE_ERROR_CODE);
        kRedisError = r11;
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
        if (r1 == 0) goto L23;
        if (r1 == 2001) goto L21;
        if (r1 == 2002) goto L19;
        switch(r1) {
            case 1001: goto L17;
            case 1002: goto L15;
            case 1003: goto L13;
            case 1004: goto L11;
            default: goto L9;
        };
    L9:
        return UNRECOGNIZED;
    L11:
        return kParamSeqIdError;
    L13:
        return kParamSnameError;
    L15:
        return kParamError;
    L17:
        return kTokenUidNotExist;
    L19:
        return kRedisError;
    L21:
        return kMySqlExecError;
    L23:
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
