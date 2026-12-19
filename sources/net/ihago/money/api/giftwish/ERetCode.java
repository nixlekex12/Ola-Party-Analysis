package net.ihago.money.api.giftwish;

import com.huawei.hms.android.HwBuildEx;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERetCode extends Enum<ERetCode> implements WireEnum {
    private static final /* synthetic */ ERetCode[] $VALUES = null;
    public static final ProtoAdapter<ERetCode> ADAPTER = null;
    public static final ERetCode RET_INVALID_PARAM_ERR = null;
    public static final ERetCode RET_INVALID_USER_ERR = null;
    public static final ERetCode RET_OK = null;
    public static final ERetCode RET_SERVER_ERR = null;
    public static final ERetCode RET_SET_WISH_ERR = null;
    public static final ERetCode RET_TEXT_RISK_ERR = null;
    public static final ERetCode RET_UPDATE_GIFTWISH_ERR = null;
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
        ERetCode r7 = new ERetCode("RET_TEXT_RISK_ERR", 4, 10003);
        RET_TEXT_RISK_ERR = r7;
        ERetCode r9 = new ERetCode("RET_UPDATE_GIFTWISH_ERR", 5, 10004);
        RET_UPDATE_GIFTWISH_ERR = r9;
        ERetCode r11 = new ERetCode("RET_SET_WISH_ERR", 6, 10005);
        RET_SET_WISH_ERR = r11;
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
        if (r0 == 0) goto L19;
        switch(r0) {
            case 10000: goto L17;
            case 10001: goto L15;
            case 10002: goto L13;
            case 10003: goto L11;
            case 10004: goto L9;
            case 10005: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return RET_SET_WISH_ERR;
    L9:
        return RET_UPDATE_GIFTWISH_ERR;
    L11:
        return RET_TEXT_RISK_ERR;
    L13:
        return RET_INVALID_PARAM_ERR;
    L15:
        return RET_INVALID_USER_ERR;
    L17:
        return RET_SERVER_ERR;
    L19:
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
