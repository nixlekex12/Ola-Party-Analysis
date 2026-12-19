package net.ihago.money.api.changeface;

import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.common.internal.RequestManager;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERetCode extends Enum<ERetCode> implements WireEnum {
    private static final /* synthetic */ ERetCode[] $VALUES = null;
    public static final ProtoAdapter<ERetCode> ADAPTER = null;
    public static final ERetCode RET_INVALID_CF = null;
    public static final ERetCode RET_INVALID_PARAM_ERR = null;
    public static final ERetCode RET_INVALID_PLUGIN = null;
    public static final ERetCode RET_INVALID_USER_ERR = null;
    public static final ERetCode RET_OK = null;
    public static final ERetCode RET_SERVER_ERR = null;
    public static final ERetCode RET_STILL_VALID = null;
    public static final ERetCode UNRECOGNIZED = null;
    private final int value;

    static {
        ERetCode r0 = new ERetCode("RET_OK", 0, 0);
        RET_OK = r0;
        ERetCode r1 = new ERetCode("RET_SERVER_ERR", 1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        RET_SERVER_ERR = r1;
        ERetCode r3 = new ERetCode("RET_INVALID_USER_ERR", 2, 10001);
        RET_INVALID_USER_ERR = r3;
        ERetCode r5 = new ERetCode("RET_INVALID_PARAM_ERR", 3, 10002);
        RET_INVALID_PARAM_ERR = r5;
        ERetCode r7 = new ERetCode("RET_INVALID_CF", 4, 10010);
        RET_INVALID_CF = r7;
        ERetCode r9 = new ERetCode("RET_STILL_VALID", 5, RequestManager.NOTIFY_CONNECT_SUCCESS);
        RET_STILL_VALID = r9;
        ERetCode r11 = new ERetCode("RET_INVALID_PLUGIN", 6, RequestManager.NOTIFY_CONNECT_FAILED);
        RET_INVALID_PLUGIN = r11;
        ERetCode r13 = new ERetCode("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ERetCode[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERetCode.class);
    }

    private ERetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERetCode fromValue(int r0) {
        if (r0 == 0) goto L20;
        switch(r0) {
            case 10000: goto L18;
            case 10001: goto L16;
            case 10002: goto L14;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 10010: goto L12;
            case 10011: goto L10;
            case 10012: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return RET_INVALID_PLUGIN;
    L10:
        return RET_STILL_VALID;
    L12:
        return RET_INVALID_CF;
    L14:
        return RET_INVALID_PARAM_ERR;
    L16:
        return RET_INVALID_USER_ERR;
    L18:
        return RET_SERVER_ERR;
    L20:
        return RET_OK;
    }

    public static ERetCode valueOf(String r1) {
        return (ERetCode) Enum.valueOf(ERetCode.class, r1);
    }

    public static ERetCode[] values() {
        return (ERetCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
