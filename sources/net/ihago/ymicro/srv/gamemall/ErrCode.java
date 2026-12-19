package net.ihago.ymicro.srv.gamemall;

import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode INVALID_CURRENCY_TYPE = null;
    public static final ErrCode NOT_ENOUGH_CRYSTAL = null;
    public static final ErrCode NOT_ENOUGH_GAME_CURRENCY = null;
    public static final ErrCode OK = null;
    public static final ErrCode PARAMETER_ERROR = null;
    public static final ErrCode RECEIVE_SAMPLE_FAILED = null;
    public static final ErrCode RESOURCE_NOT_ENOUGH = null;
    public static final ErrCode UNKNOWN = null;
    public static final ErrCode UNRECOGNIZED = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("OK", 0, 0);
        OK = r0;
        ErrCode r1 = new ErrCode("NOT_ENOUGH_GAME_CURRENCY", 1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        NOT_ENOUGH_GAME_CURRENCY = r1;
        ErrCode r3 = new ErrCode("NOT_ENOUGH_CRYSTAL", 2, 10001);
        NOT_ENOUGH_CRYSTAL = r3;
        ErrCode r5 = new ErrCode("RECEIVE_SAMPLE_FAILED", 3, 10002);
        RECEIVE_SAMPLE_FAILED = r5;
        ErrCode r7 = new ErrCode("PARAMETER_ERROR", 4, 10003);
        PARAMETER_ERROR = r7;
        ErrCode r9 = new ErrCode("INVALID_CURRENCY_TYPE", 5, 10004);
        INVALID_CURRENCY_TYPE = r9;
        ErrCode r11 = new ErrCode("RESOURCE_NOT_ENOUGH", 6, 10005);
        RESOURCE_NOT_ENOUGH = r11;
        ErrCode r13 = new ErrCode(GrsBaseInfo.CountryCodeSource.UNKNOWN, 7, 11000);
        UNKNOWN = r13;
        ErrCode r12 = new ErrCode("UNRECOGNIZED", 8, -1);
        UNRECOGNIZED = r12;
        $VALUES = new ErrCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r1) {
        if (r1 == 0) goto L23;
        if (r1 == 11000) goto L21;
        switch(r1) {
            case 10000: goto L19;
            case 10001: goto L17;
            case 10002: goto L15;
            case 10003: goto L13;
            case 10004: goto L11;
            case 10005: goto L9;
            default: goto L7;
        };
    L7:
        return UNRECOGNIZED;
    L9:
        return RESOURCE_NOT_ENOUGH;
    L11:
        return INVALID_CURRENCY_TYPE;
    L13:
        return PARAMETER_ERROR;
    L15:
        return RECEIVE_SAMPLE_FAILED;
    L17:
        return NOT_ENOUGH_CRYSTAL;
    L19:
        return NOT_ENOUGH_GAME_CURRENCY;
    L21:
        return UNKNOWN;
    L23:
        return OK;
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
