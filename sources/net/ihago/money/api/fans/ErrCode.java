package net.ihago.money.api.fans;

import com.huawei.hms.android.HwBuildEx;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ErrCode extends Enum<ErrCode> implements WireEnum {
    private static final /* synthetic */ ErrCode[] $VALUES = null;
    public static final ProtoAdapter<ErrCode> ADAPTER = null;
    public static final ErrCode ERRCODE_ALREADY_CREATED = null;
    public static final ErrCode ERRCODE_ARG_ILLEGAL = null;
    public static final ErrCode ERRCODE_NAME_SENSETIVE = null;
    public static final ErrCode ERRCODE_NOT_EXIST_FANS_GROUP = null;
    public static final ErrCode ERRCODE_NOT_LOCAL = null;
    public static final ErrCode ERRCODE_SUCCESS = null;
    public static final ErrCode ERRCODE_SVR_ERR = null;
    public static final ErrCode UNRECOGNIZED = null;
    private final int value;

    static {
        ErrCode r0 = new ErrCode("ERRCODE_SUCCESS", 0, 0);
        ERRCODE_SUCCESS = r0;
        ErrCode r1 = new ErrCode("ERRCODE_ARG_ILLEGAL", 1, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        ERRCODE_ARG_ILLEGAL = r1;
        ErrCode r3 = new ErrCode("ERRCODE_SVR_ERR", 2, 10001);
        ERRCODE_SVR_ERR = r3;
        ErrCode r5 = new ErrCode("ERRCODE_NOT_LOCAL", 3, 10002);
        ERRCODE_NOT_LOCAL = r5;
        ErrCode r7 = new ErrCode("ERRCODE_ALREADY_CREATED", 4, 10003);
        ERRCODE_ALREADY_CREATED = r7;
        ErrCode r9 = new ErrCode("ERRCODE_NOT_EXIST_FANS_GROUP", 5, 10004);
        ERRCODE_NOT_EXIST_FANS_GROUP = r9;
        ErrCode r11 = new ErrCode("ERRCODE_NAME_SENSETIVE", 6, 10005);
        ERRCODE_NAME_SENSETIVE = r11;
        ErrCode r13 = new ErrCode("UNRECOGNIZED", 7, -1);
        UNRECOGNIZED = r13;
        $VALUES = new ErrCode[]{r0, r1, r3, r5, r7, r9, r11, r13};
        ADAPTER = ProtoAdapter.newEnumAdapter(ErrCode.class);
    }

    private ErrCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ErrCode fromValue(int r0) {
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
        return ERRCODE_NAME_SENSETIVE;
    L9:
        return ERRCODE_NOT_EXIST_FANS_GROUP;
    L11:
        return ERRCODE_ALREADY_CREATED;
    L13:
        return ERRCODE_NOT_LOCAL;
    L15:
        return ERRCODE_SVR_ERR;
    L17:
        return ERRCODE_ARG_ILLEGAL;
    L19:
        return ERRCODE_SUCCESS;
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
