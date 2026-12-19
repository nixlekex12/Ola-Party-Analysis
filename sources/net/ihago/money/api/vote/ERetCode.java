package net.ihago.money.api.vote;

import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.common.internal.RequestManager;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERetCode extends Enum<ERetCode> implements WireEnum {
    private static final /* synthetic */ ERetCode[] $VALUES = null;
    public static final ProtoAdapter<ERetCode> ADAPTER = null;
    public static final ERetCode RET_ALREADY_VOTE_ERR = null;
    public static final ERetCode RET_INVALID_PARAM_ERR = null;
    public static final ERetCode RET_INVALID_USER_ERR = null;
    public static final ERetCode RET_INVALID_VOTE_ERR = null;
    public static final ERetCode RET_NOT_ENOUGH_DIAMOND_ERR = null;
    public static final ERetCode RET_NO_PERMISSION_ERR = null;
    public static final ERetCode RET_OK = null;
    public static final ERetCode RET_REPEAT_VOTE_ERR = null;
    public static final ERetCode RET_SENSITIVE_ERR = null;
    public static final ERetCode RET_SEQ_EXISTS_ERR = null;
    public static final ERetCode RET_SERVER_ERR = null;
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
        ERetCode r7 = new ERetCode("RET_NOT_ENOUGH_DIAMOND_ERR", 4, 3037);
        RET_NOT_ENOUGH_DIAMOND_ERR = r7;
        ERetCode r9 = new ERetCode("RET_SEQ_EXISTS_ERR", 5, 10007);
        RET_SEQ_EXISTS_ERR = r9;
        ERetCode r11 = new ERetCode("RET_SENSITIVE_ERR", 6, 10010);
        RET_SENSITIVE_ERR = r11;
        ERetCode r13 = new ERetCode("RET_ALREADY_VOTE_ERR", 7, RequestManager.NOTIFY_CONNECT_SUCCESS);
        RET_ALREADY_VOTE_ERR = r13;
        ERetCode r12 = new ERetCode("RET_INVALID_VOTE_ERR", 8, RequestManager.NOTIFY_CONNECT_FAILED);
        RET_INVALID_VOTE_ERR = r12;
        ERetCode r10 = new ERetCode("RET_REPEAT_VOTE_ERR", 9, RequestManager.NOTIFY_CONNECT_SUSPENDED);
        RET_REPEAT_VOTE_ERR = r10;
        ERetCode r8 = new ERetCode("RET_NO_PERMISSION_ERR", 10, 10014);
        RET_NO_PERMISSION_ERR = r8;
        ERetCode r6 = new ERetCode("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r6;
        $VALUES = new ERetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERetCode.class);
    }

    private ERetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERetCode fromValue(int r1) {
        if (r1 == 0) goto L32;
        if (r1 == 3037) goto L30;
        if (r1 == 10007) goto L28;
        switch(r1) {
            case 10000: goto L26;
            case 10001: goto L24;
            case 10002: goto L22;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 10010: goto L20;
            case 10011: goto L18;
            case 10012: goto L16;
            case 10013: goto L14;
            case 10014: goto L12;
            default: goto L10;
        };
    L10:
        return UNRECOGNIZED;
    L12:
        return RET_NO_PERMISSION_ERR;
    L14:
        return RET_REPEAT_VOTE_ERR;
    L16:
        return RET_INVALID_VOTE_ERR;
    L18:
        return RET_ALREADY_VOTE_ERR;
    L20:
        return RET_SENSITIVE_ERR;
    L22:
        return RET_INVALID_PARAM_ERR;
    L24:
        return RET_INVALID_USER_ERR;
    L26:
        return RET_SERVER_ERR;
    L28:
        return RET_SEQ_EXISTS_ERR;
    L30:
        return RET_NOT_ENOUGH_DIAMOND_ERR;
    L32:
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
