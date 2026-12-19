package net.ihago.money.api.touchbubble;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode CODE_BUBBLE_NOT_EXIST = null;
    public static final ECode CODE_FREE_GIFT_DAILY_LIMIT = null;
    public static final ECode CODE_FREE_GIFT_NOT_MEET = null;
    public static final ECode CODE_FREQ_ERROR = null;
    public static final ECode CODE_INNER_ERROR = null;
    public static final ECode CODE_MYSQL_ERROR = null;
    public static final ECode CODE_OK = null;
    public static final ECode CODE_PARAM_ERROR = null;
    public static final ECode CODE_REDIS_ERROR = null;
    public static final ECode CODE_SERVER_ERROR = null;
    public static final ECode CODE_SERVER_NOT_OPEN = null;
    public static final ECode CODE_USER_NOT_EXIST = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("CODE_OK", 0, 0);
        CODE_OK = r0;
        ECode r1 = new ECode("CODE_SERVER_ERROR", 1, 1000);
        CODE_SERVER_ERROR = r1;
        ECode r3 = new ECode("CODE_FREQ_ERROR", 2, 1001);
        CODE_FREQ_ERROR = r3;
        ECode r5 = new ECode("CODE_INNER_ERROR", 3, 1003);
        CODE_INNER_ERROR = r5;
        ECode r7 = new ECode("CODE_PARAM_ERROR", 4, 1004);
        CODE_PARAM_ERROR = r7;
        ECode r9 = new ECode("CODE_USER_NOT_EXIST", 5, 1005);
        CODE_USER_NOT_EXIST = r9;
        ECode r11 = new ECode("CODE_SERVER_NOT_OPEN", 6, AdError.SERVER_ERROR_CODE);
        CODE_SERVER_NOT_OPEN = r11;
        ECode r13 = new ECode("CODE_FREE_GIFT_NOT_MEET", 7, AdError.INTERNAL_ERROR_CODE);
        CODE_FREE_GIFT_NOT_MEET = r13;
        ECode r12 = new ECode("CODE_FREE_GIFT_DAILY_LIMIT", 8, AdError.INTERNAL_ERROR_2003);
        CODE_FREE_GIFT_DAILY_LIMIT = r12;
        ECode r10 = new ECode("CODE_BUBBLE_NOT_EXIST", 9, AdError.INTERNAL_ERROR_2004);
        CODE_BUBBLE_NOT_EXIST = r10;
        ECode r8 = new ECode("CODE_REDIS_ERROR", 10, 2005);
        CODE_REDIS_ERROR = r8;
        ECode r6 = new ECode("CODE_MYSQL_ERROR", 11, AdError.INTERNAL_ERROR_2006);
        CODE_MYSQL_ERROR = r6;
        ECode r4 = new ECode("UNRECOGNIZED", 12, -1);
        UNRECOGNIZED = r4;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L38;
        if (r1 == 1000) goto L36;
        if (r1 == 1001) goto L34;
        if (r1 == 2000) goto L32;
        if (r1 == 2001) goto L30;
        switch(r1) {
            case 1003: goto L28;
            case 1004: goto L26;
            case 1005: goto L24;
            default: goto L12;
        };
    L12:
        switch(r1) {
            case 2003: goto L22;
            case 2004: goto L20;
            case 2005: goto L18;
            case 2006: goto L16;
            default: goto L14;
        };
    L14:
        return UNRECOGNIZED;
    L16:
        return CODE_MYSQL_ERROR;
    L18:
        return CODE_REDIS_ERROR;
    L20:
        return CODE_BUBBLE_NOT_EXIST;
    L22:
        return CODE_FREE_GIFT_DAILY_LIMIT;
    L24:
        return CODE_USER_NOT_EXIST;
    L26:
        return CODE_PARAM_ERROR;
    L28:
        return CODE_INNER_ERROR;
    L30:
        return CODE_FREE_GIFT_NOT_MEET;
    L32:
        return CODE_SERVER_NOT_OPEN;
    L34:
        return CODE_FREQ_ERROR;
    L36:
        return CODE_SERVER_ERROR;
    L38:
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
