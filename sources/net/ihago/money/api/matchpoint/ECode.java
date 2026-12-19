package net.ihago.money.api.matchpoint;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ECode ACT_IS_OVER = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode FREQUENCY_ERROR = null;
    public static final ECode GRAB_MISS = null;
    public static final ECode INVALID_USER = null;
    public static final ECode OK = null;
    public static final ECode PARAM_ERR = null;
    public static final ECode RECORD_NOT_EXIST = null;
    public static final ECode S2S_CALL_ERROR = null;
    public static final ECode SERVER_ERROR = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("SERVER_ERROR", 1, 1000);
        SERVER_ERROR = r1;
        ECode r3 = new ECode("PARAM_ERR", 2, 1001);
        PARAM_ERR = r3;
        ECode r5 = new ECode("RECORD_NOT_EXIST", 3, 1002);
        RECORD_NOT_EXIST = r5;
        ECode r7 = new ECode("S2S_CALL_ERROR", 4, 1003);
        S2S_CALL_ERROR = r7;
        ECode r9 = new ECode("FREQUENCY_ERROR", 5, 1004);
        FREQUENCY_ERROR = r9;
        ECode r11 = new ECode("ACT_IS_OVER", 6, 1005);
        ACT_IS_OVER = r11;
        ECode r13 = new ECode("INVALID_USER", 7, AdError.SERVER_ERROR_CODE);
        INVALID_USER = r13;
        ECode r12 = new ECode("GRAB_MISS", 8, AdError.INTERNAL_ERROR_CODE);
        GRAB_MISS = r12;
        ECode r10 = new ECode("UNRECOGNIZED", 9, -1);
        UNRECOGNIZED = r10;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L27;
        if (r1 == 2000) goto L25;
        if (r1 == 2001) goto L23;
        switch(r1) {
            case 1000: goto L21;
            case 1001: goto L19;
            case 1002: goto L17;
            case 1003: goto L15;
            case 1004: goto L13;
            case 1005: goto L11;
            default: goto L9;
        };
    L9:
        return UNRECOGNIZED;
    L11:
        return ACT_IS_OVER;
    L13:
        return FREQUENCY_ERROR;
    L15:
        return S2S_CALL_ERROR;
    L17:
        return RECORD_NOT_EXIST;
    L19:
        return PARAM_ERR;
    L21:
        return SERVER_ERROR;
    L23:
        return GRAB_MISS;
    L25:
        return INVALID_USER;
    L27:
        return OK;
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
