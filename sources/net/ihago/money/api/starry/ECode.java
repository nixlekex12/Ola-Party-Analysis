package net.ihago.money.api.starry;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode CODE_ACCESS_TOKEN_INVALID = null;
    public static final ECode CODE_ACTIVITY_NOT_OPEN = null;
    public static final ECode CODE_ACT_IS_OVER = null;
    public static final ECode CODE_FREQ_ERROR = null;
    public static final ECode CODE_MYSQL_ERROR = null;
    public static final ECode CODE_OK = null;
    public static final ECode CODE_PARAM_ERROR = null;
    public static final ECode CODE_RECORD_NOT_EXIST = null;
    public static final ECode CODE_REDIS_ERROR = null;
    public static final ECode CODE_S2S_CALL_ERROR = null;
    public static final ECode CODE_SERVER_ERROR = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("CODE_OK", 0, 0);
        CODE_OK = r0;
        ECode r1 = new ECode("CODE_SERVER_ERROR", 1, 1000);
        CODE_SERVER_ERROR = r1;
        ECode r3 = new ECode("CODE_FREQ_ERROR", 2, 1001);
        CODE_FREQ_ERROR = r3;
        ECode r5 = new ECode("CODE_RECORD_NOT_EXIST", 3, 1002);
        CODE_RECORD_NOT_EXIST = r5;
        ECode r7 = new ECode("CODE_S2S_CALL_ERROR", 4, 1003);
        CODE_S2S_CALL_ERROR = r7;
        ECode r9 = new ECode("CODE_PARAM_ERROR", 5, 1004);
        CODE_PARAM_ERROR = r9;
        ECode r11 = new ECode("CODE_ACT_IS_OVER", 6, 1005);
        CODE_ACT_IS_OVER = r11;
        ECode r13 = new ECode("CODE_ACCESS_TOKEN_INVALID", 7, 1006);
        CODE_ACCESS_TOKEN_INVALID = r13;
        ECode r12 = new ECode("CODE_REDIS_ERROR", 8, 1007);
        CODE_REDIS_ERROR = r12;
        ECode r10 = new ECode("CODE_MYSQL_ERROR", 9, 1008);
        CODE_MYSQL_ERROR = r10;
        ECode r8 = new ECode("CODE_ACTIVITY_NOT_OPEN", 10, AdError.MEDIATION_ERROR_CODE);
        CODE_ACTIVITY_NOT_OPEN = r8;
        ECode r6 = new ECode("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r6;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L29;
        if (r1 == 3001) goto L27;
        switch(r1) {
            case 1000: goto L25;
            case 1001: goto L23;
            case 1002: goto L21;
            case 1003: goto L19;
            case 1004: goto L17;
            case 1005: goto L15;
            case 1006: goto L13;
            case 1007: goto L11;
            case 1008: goto L9;
            default: goto L7;
        };
    L7:
        return UNRECOGNIZED;
    L9:
        return CODE_MYSQL_ERROR;
    L11:
        return CODE_REDIS_ERROR;
    L13:
        return CODE_ACCESS_TOKEN_INVALID;
    L15:
        return CODE_ACT_IS_OVER;
    L17:
        return CODE_PARAM_ERROR;
    L19:
        return CODE_S2S_CALL_ERROR;
    L21:
        return CODE_RECORD_NOT_EXIST;
    L23:
        return CODE_FREQ_ERROR;
    L25:
        return CODE_SERVER_ERROR;
    L27:
        return CODE_ACTIVITY_NOT_OPEN;
    L29:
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
