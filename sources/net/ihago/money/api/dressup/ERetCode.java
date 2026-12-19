package net.ihago.money.api.dressup;

import com.huawei.hms.android.HwBuildEx;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ERetCode extends Enum<ERetCode> implements WireEnum {
    private static final /* synthetic */ ERetCode[] $VALUES = null;
    public static final ProtoAdapter<ERetCode> ADAPTER = null;
    public static final ERetCode RET_COUPON_NOT_MEET_ERR = null;
    public static final ERetCode RET_COUPON_NOT_OWN_ERR = null;
    public static final ERetCode RET_COUPON_WRONG_DISCOUNT = null;
    public static final ERetCode RET_DIAMOND_FREEZE_ERR = null;
    public static final ERetCode RET_DIFF_VERSION_ERR = null;
    public static final ERetCode RET_DUPLICATE_PURCHASE_ERR = null;
    public static final ERetCode RET_FREQUENT_OPERATION_ERR = null;
    public static final ERetCode RET_INVALID_PARAM_ERR = null;
    public static final ERetCode RET_INVALID_PURCHASE_TIME_ERR = null;
    public static final ERetCode RET_INVALID_STOCK_ERR = null;
    public static final ERetCode RET_INVALID_USER_ERR = null;
    public static final ERetCode RET_NOT_ENOUGH_DIAMOND_ERR = null;
    public static final ERetCode RET_NOT_OWN_ERR = null;
    public static final ERetCode RET_NOT_OWN_PALETTE = null;
    public static final ERetCode RET_OK = null;
    public static final ERetCode RET_ONLY_FOR_WHITE_ERR = null;
    public static final ERetCode RET_OWNED_ERR = null;
    public static final ERetCode RET_SERVER_ERR = null;
    public static final ERetCode RE_RENEW_ERR = null;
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
        ERetCode r7 = new ERetCode("RET_NOT_OWN_ERR", 4, 10010);
        RET_NOT_OWN_ERR = r7;
        ERetCode r9 = new ERetCode("RET_DIFF_VERSION_ERR", 5, 10020);
        RET_DIFF_VERSION_ERR = r9;
        ERetCode r11 = new ERetCode("RET_DUPLICATE_PURCHASE_ERR", 6, 10021);
        RET_DUPLICATE_PURCHASE_ERR = r11;
        ERetCode r13 = new ERetCode("RET_INVALID_PURCHASE_TIME_ERR", 7, 10022);
        RET_INVALID_PURCHASE_TIME_ERR = r13;
        ERetCode r12 = new ERetCode("RET_INVALID_STOCK_ERR", 8, 10023);
        RET_INVALID_STOCK_ERR = r12;
        ERetCode r10 = new ERetCode("RET_ONLY_FOR_WHITE_ERR", 9, 10024);
        RET_ONLY_FOR_WHITE_ERR = r10;
        ERetCode r8 = new ERetCode("RET_NOT_ENOUGH_DIAMOND_ERR", 10, 3037);
        RET_NOT_ENOUGH_DIAMOND_ERR = r8;
        ERetCode r6 = new ERetCode("RET_DIAMOND_FREEZE_ERR", 11, 3039);
        RET_DIAMOND_FREEZE_ERR = r6;
        ERetCode r4 = new ERetCode("RET_NOT_OWN_PALETTE", 12, 10030);
        RET_NOT_OWN_PALETTE = r4;
        ERetCode r2 = new ERetCode("RET_FREQUENT_OPERATION_ERR", 13, 10040);
        RET_FREQUENT_OPERATION_ERR = r2;
        ERetCode r14 = new ERetCode("RET_OWNED_ERR", 14, 10050);
        RET_OWNED_ERR = r14;
        ERetCode r15 = new ERetCode("RET_COUPON_NOT_OWN_ERR", 15, 10060);
        RET_COUPON_NOT_OWN_ERR = r15;
        ERetCode r16 = new ERetCode("RET_COUPON_WRONG_DISCOUNT", 16, 10061);
        RET_COUPON_WRONG_DISCOUNT = r16;
        ERetCode r17 = new ERetCode("RET_COUPON_NOT_MEET_ERR", 17, 10062);
        RET_COUPON_NOT_MEET_ERR = r17;
        ERetCode r18 = new ERetCode("RE_RENEW_ERR", 18, 10070);
        RE_RENEW_ERR = r18;
        ERetCode r19 = new ERetCode("UNRECOGNIZED", 19, -1);
        UNRECOGNIZED = r19;
        $VALUES = new ERetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19};
        ADAPTER = ProtoAdapter.newEnumAdapter(ERetCode.class);
    }

    private ERetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ERetCode fromValue(int r1) {
        if (r1 == 0) goto L59;
        if (r1 == 3037) goto L57;
        if (r1 == 3039) goto L55;
        if (r1 == 10010) goto L53;
        if (r1 == 10030) goto L51;
        if (r1 == 10040) goto L49;
        if (r1 == 10050) goto L47;
        if (r1 == 10070) goto L45;
        switch(r1) {
            case 10000: goto L43;
            case 10001: goto L41;
            case 10002: goto L39;
            default: goto L18;
        };
    L18:
        switch(r1) {
            case 10020: goto L37;
            case 10021: goto L35;
            case 10022: goto L33;
            case 10023: goto L31;
            case 10024: goto L29;
            default: goto L19;
        };
    L19:
        switch(r1) {
            case 10060: goto L27;
            case 10061: goto L25;
            case 10062: goto L23;
            default: goto L21;
        };
    L21:
        return UNRECOGNIZED;
    L23:
        return RET_COUPON_NOT_MEET_ERR;
    L25:
        return RET_COUPON_WRONG_DISCOUNT;
    L27:
        return RET_COUPON_NOT_OWN_ERR;
    L29:
        return RET_ONLY_FOR_WHITE_ERR;
    L31:
        return RET_INVALID_STOCK_ERR;
    L33:
        return RET_INVALID_PURCHASE_TIME_ERR;
    L35:
        return RET_DUPLICATE_PURCHASE_ERR;
    L37:
        return RET_DIFF_VERSION_ERR;
    L39:
        return RET_INVALID_PARAM_ERR;
    L41:
        return RET_INVALID_USER_ERR;
    L43:
        return RET_SERVER_ERR;
    L45:
        return RE_RENEW_ERR;
    L47:
        return RET_OWNED_ERR;
    L49:
        return RET_FREQUENT_OPERATION_ERR;
    L51:
        return RET_NOT_OWN_PALETTE;
    L53:
        return RET_NOT_OWN_ERR;
    L55:
        return RET_DIAMOND_FREEZE_ERR;
    L57:
        return RET_NOT_ENOUGH_DIAMOND_ERR;
    L59:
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
