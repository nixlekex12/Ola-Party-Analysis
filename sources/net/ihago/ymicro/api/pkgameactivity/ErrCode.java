package net.ihago.ymicro.api.pkgameactivity;

import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ErrCode ACTIVITY_CLOSED = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode ALREADY_GET_REWARD = null;
    public static final ErrCode DROP_OUT_OF_GLOBAL_LIMIT = null;
    public static final ErrCode DROP_OUT_OF_PERSONAL_LIMIT = null;
    public static final ErrCode GAME_RESULT_NOT_FOUND = null;
    public static final ErrCode NOT_ENOUGH_COMMODITY = null;
    public static final ErrCode NOT_ENOUGH_GAME_CURRENCY = null;
    public static final ErrCode NO_AVAILABLE_REWARD = null;
    public static final ErrCode OK = null;
    public static final ErrCode UNKNOWN = null;
    public static final ErrCode UNRECOGNIZED = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("OK", 0, 0);
        OK = r0;
        ErrCode r1 = new ErrCode("NOT_ENOUGH_GAME_CURRENCY", 1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        NOT_ENOUGH_GAME_CURRENCY = r1;
        ErrCode r3 = new ErrCode("NOT_ENOUGH_COMMODITY", 2, 10001);
        NOT_ENOUGH_COMMODITY = r3;
        ErrCode r5 = new ErrCode("ALREADY_GET_REWARD", 3, 10020);
        ALREADY_GET_REWARD = r5;
        ErrCode r7 = new ErrCode("NO_AVAILABLE_REWARD", 4, 10021);
        NO_AVAILABLE_REWARD = r7;
        ErrCode r9 = new ErrCode("DROP_OUT_OF_GLOBAL_LIMIT", 5, 10022);
        DROP_OUT_OF_GLOBAL_LIMIT = r9;
        ErrCode r11 = new ErrCode("DROP_OUT_OF_PERSONAL_LIMIT", 6, 10023);
        DROP_OUT_OF_PERSONAL_LIMIT = r11;
        ErrCode r13 = new ErrCode("GAME_RESULT_NOT_FOUND", 7, 10024);
        GAME_RESULT_NOT_FOUND = r13;
        ErrCode r12 = new ErrCode("ACTIVITY_CLOSED", 8, 10999);
        ACTIVITY_CLOSED = r12;
        ErrCode r10 = new ErrCode(GrsBaseInfo.CountryCodeSource.UNKNOWN, 9, 11000);
        UNKNOWN = r10;
        ErrCode r8 = new ErrCode("UNRECOGNIZED", 10, -1);
        UNRECOGNIZED = r8;
        $VALUES = new ErrCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r1) {
        if (r1 == 0) goto L33;
        if (r1 == 10000) goto L31;
        if (r1 == 10001) goto L29;
        if (r1 == 10999) goto L27;
        if (r1 == 11000) goto L25;
        switch(r1) {
            case 10020: goto L23;
            case 10021: goto L21;
            case 10022: goto L19;
            case 10023: goto L17;
            case 10024: goto L15;
            default: goto L13;
        };
    L13:
        return UNRECOGNIZED;
    L15:
        return GAME_RESULT_NOT_FOUND;
    L17:
        return DROP_OUT_OF_PERSONAL_LIMIT;
    L19:
        return DROP_OUT_OF_GLOBAL_LIMIT;
    L21:
        return NO_AVAILABLE_REWARD;
    L23:
        return ALREADY_GET_REWARD;
    L25:
        return UNKNOWN;
    L27:
        return ACTIVITY_CLOSED;
    L29:
        return NOT_ENOUGH_COMMODITY;
    L31:
        return NOT_ENOUGH_GAME_CURRENCY;
    L33:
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
