package net.ihago.money.api.nobleprize;

import com.huawei.hms.android.HwBuildEx;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode CODE_FREQ_ERROR = null;
    public static final ECode CODE_OK = null;
    public static final ECode CODE_PARAM_ERROR = null;
    public static final ECode CODE_S2S_CALL_ERROR = null;
    public static final ECode CODE_SEQ_ERROR = null;
    public static final ECode CODE_SERVER_ERROR = null;
    public static final ECode CODE_SHOUT_DAILY_LIMIT = null;
    public static final ECode CODE_SHOUT_FREQ_LIMIT = null;
    public static final ECode CODE_SHOUT_MSG_INVALID = null;
    public static final ECode CODE_SHOUT_NOT_SHOW_CHANNEL = null;
    public static final ECode CODE_SHOUT_NO_AUTH = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("CODE_OK", 0, 0);
        CODE_OK = r0;
        ECode r1 = new ECode("CODE_SERVER_ERROR", 1, 1000);
        CODE_SERVER_ERROR = r1;
        ECode r3 = new ECode("CODE_FREQ_ERROR", 2, 1001);
        CODE_FREQ_ERROR = r3;
        ECode r5 = new ECode("CODE_S2S_CALL_ERROR", 3, 1002);
        CODE_S2S_CALL_ERROR = r5;
        ECode r7 = new ECode("CODE_PARAM_ERROR", 4, 1003);
        CODE_PARAM_ERROR = r7;
        ECode r9 = new ECode("CODE_SEQ_ERROR", 5, 1004);
        CODE_SEQ_ERROR = r9;
        ECode r11 = new ECode("CODE_SHOUT_NO_AUTH", 6, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        CODE_SHOUT_NO_AUTH = r11;
        ECode r13 = new ECode("CODE_SHOUT_DAILY_LIMIT", 7, 10001);
        CODE_SHOUT_DAILY_LIMIT = r13;
        ECode r12 = new ECode("CODE_SHOUT_MSG_INVALID", 8, 10002);
        CODE_SHOUT_MSG_INVALID = r12;
        ECode r10 = new ECode("CODE_SHOUT_FREQ_LIMIT", 9, 10003);
        CODE_SHOUT_FREQ_LIMIT = r10;
        ECode r8 = new ECode("CODE_SHOUT_NOT_SHOW_CHANNEL", 10, 10004);
        CODE_SHOUT_NOT_SHOW_CHANNEL = r8;
        ECode r6 = new ECode("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r6;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r0) {
        if (r0 == 0) goto L28;
        switch(r0) {
            case 1000: goto L26;
            case 1001: goto L24;
            case 1002: goto L22;
            case 1003: goto L20;
            case 1004: goto L18;
            default: goto L4;
        };
    L4:
        switch(r0) {
            case 10000: goto L16;
            case 10001: goto L14;
            case 10002: goto L12;
            case 10003: goto L10;
            case 10004: goto L8;
            default: goto L6;
        };
    L6:
        return UNRECOGNIZED;
    L8:
        return CODE_SHOUT_NOT_SHOW_CHANNEL;
    L10:
        return CODE_SHOUT_FREQ_LIMIT;
    L12:
        return CODE_SHOUT_MSG_INVALID;
    L14:
        return CODE_SHOUT_DAILY_LIMIT;
    L16:
        return CODE_SHOUT_NO_AUTH;
    L18:
        return CODE_SEQ_ERROR;
    L20:
        return CODE_PARAM_ERROR;
    L22:
        return CODE_S2S_CALL_ERROR;
    L24:
        return CODE_FREQ_ERROR;
    L26:
        return CODE_SERVER_ERROR;
    L28:
        return CODE_OK;
    }

    public static ECode valueOf(String r1) {
        return (ECode) Enum.valueOf(ECode.class, r1);
    }

    public static ECode[] values() {
        return (ECode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
