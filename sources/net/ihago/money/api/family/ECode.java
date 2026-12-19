package net.ihago.money.api.family;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode CODE_ACT_IS_OVER = null;
    public static final ECode CODE_CMA_DIAMOND_LIMIT_EXCEED = null;
    public static final ECode CODE_EXCHANGE_ITEM_NONE = null;
    public static final ECode CODE_EXCHANGE_LIMITED = null;
    public static final ECode CODE_FREQ_ERROR = null;
    public static final ECode CODE_INNER_ERROR = null;
    public static final ECode CODE_LUCKY_BAG_AMOUNT_PEOPLE = null;
    public static final ECode CODE_LUCKY_BAG_CLEARING = null;
    public static final ECode CODE_LUCKY_BAG_EXHAUST = null;
    public static final ECode CODE_LUCKY_BAG_INADEQUATE = null;
    public static final ECode CODE_LUCKY_BAG_INVALID = null;
    public static final ECode CODE_LUCKY_BAG_MEMBER_LV_UNQUALIFIED = null;
    public static final ECode CODE_LUCKY_BAG_REPETITION = null;
    public static final ECode CODE_LUCKY_BAG_RESTRICT = null;
    public static final ECode CODE_LUCKY_BAG_RISK_LIMIT = null;
    public static final ECode CODE_LUCKY_BAG_UNQUALIFIED = null;
    public static final ECode CODE_NOEXIST_FAMILY = null;
    public static final ECode CODE_NOJOIN_FAMILY = null;
    public static final ECode CODE_NOT_ENOUGH_PIECE = null;
    public static final ECode CODE_OK = null;
    public static final ECode CODE_PARAM_ERROR = null;
    public static final ECode CODE_PAYHONOR_NOENOUGH = null;
    public static final ECode CODE_PAYHONOR_REQUIRE_LEVEL = null;
    public static final ECode CODE_PAYHONOR_REQUIRE_ROLE = null;
    public static final ECode CODE_SERVER_ERROR = null;
    public static final ECode CODE_SET_MEMBER_LABEL_LIMIT = null;
    public static final ECode CODE_UNAUTHORIZED = null;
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
        ECode r9 = new ECode("CODE_UNAUTHORIZED", 5, 1005);
        CODE_UNAUTHORIZED = r9;
        ECode r11 = new ECode("CODE_ACT_IS_OVER", 6, 20000);
        CODE_ACT_IS_OVER = r11;
        ECode r13 = new ECode("CODE_NOT_ENOUGH_PIECE", 7, 21000);
        CODE_NOT_ENOUGH_PIECE = r13;
        ECode r12 = new ECode("CODE_EXCHANGE_ITEM_NONE", 8, 21001);
        CODE_EXCHANGE_ITEM_NONE = r12;
        ECode r10 = new ECode("CODE_EXCHANGE_LIMITED", 9, 21002);
        CODE_EXCHANGE_LIMITED = r10;
        ECode r8 = new ECode("CODE_LUCKY_BAG_UNQUALIFIED", 10, 30000);
        CODE_LUCKY_BAG_UNQUALIFIED = r8;
        ECode r6 = new ECode("CODE_LUCKY_BAG_EXHAUST", 11, 30001);
        CODE_LUCKY_BAG_EXHAUST = r6;
        ECode r4 = new ECode("CODE_LUCKY_BAG_REPETITION", 12, 30002);
        CODE_LUCKY_BAG_REPETITION = r4;
        ECode r2 = new ECode("CODE_LUCKY_BAG_INVALID", 13, 30003);
        CODE_LUCKY_BAG_INVALID = r2;
        ECode r14 = new ECode("CODE_LUCKY_BAG_MEMBER_LV_UNQUALIFIED", 14, 30004);
        CODE_LUCKY_BAG_MEMBER_LV_UNQUALIFIED = r14;
        ECode r15 = new ECode("CODE_LUCKY_BAG_INADEQUATE", 15, 31000);
        CODE_LUCKY_BAG_INADEQUATE = r15;
        ECode r16 = new ECode("CODE_LUCKY_BAG_CLEARING", 16, 31001);
        CODE_LUCKY_BAG_CLEARING = r16;
        ECode r17 = new ECode("CODE_LUCKY_BAG_RESTRICT", 17, 31002);
        CODE_LUCKY_BAG_RESTRICT = r17;
        ECode r18 = new ECode("CODE_LUCKY_BAG_AMOUNT_PEOPLE", 18, 31003);
        CODE_LUCKY_BAG_AMOUNT_PEOPLE = r18;
        ECode r19 = new ECode("CODE_LUCKY_BAG_RISK_LIMIT", 19, 31004);
        CODE_LUCKY_BAG_RISK_LIMIT = r19;
        ECode r20 = new ECode("CODE_CMA_DIAMOND_LIMIT_EXCEED", 20, 32000);
        CODE_CMA_DIAMOND_LIMIT_EXCEED = r20;
        ECode r21 = new ECode("CODE_PAYHONOR_REQUIRE_LEVEL", 21, 40000);
        CODE_PAYHONOR_REQUIRE_LEVEL = r21;
        ECode r22 = new ECode("CODE_PAYHONOR_REQUIRE_ROLE", 22, 40001);
        CODE_PAYHONOR_REQUIRE_ROLE = r22;
        ECode r23 = new ECode("CODE_PAYHONOR_NOENOUGH", 23, 40002);
        CODE_PAYHONOR_NOENOUGH = r23;
        ECode r24 = new ECode("CODE_SET_MEMBER_LABEL_LIMIT", 24, 40005);
        CODE_SET_MEMBER_LABEL_LIMIT = r24;
        ECode r25 = new ECode("CODE_NOEXIST_FAMILY", 25, 40010);
        CODE_NOEXIST_FAMILY = r25;
        ECode r26 = new ECode("CODE_NOJOIN_FAMILY", 26, 40011);
        CODE_NOJOIN_FAMILY = r26;
        ECode r27 = new ECode("UNRECOGNIZED", 27, -1);
        UNRECOGNIZED = r27;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L74;
        if (r1 == 20000) goto L72;
        if (r1 == 32000) goto L70;
        if (r1 == 40005) goto L68;
        if (r1 == 1000) goto L66;
        if (r1 == 1001) goto L64;
        switch(r1) {
            case 1003: goto L62;
            case 1004: goto L60;
            case 1005: goto L58;
            default: goto L14;
        };
    L14:
        switch(r1) {
            case 21000: goto L56;
            case 21001: goto L54;
            case 21002: goto L52;
            default: goto L15;
        };
    L15:
        switch(r1) {
            case 30000: goto L50;
            case 30001: goto L48;
            case 30002: goto L46;
            case 30003: goto L44;
            case 30004: goto L42;
            default: goto L16;
        };
    L16:
        switch(r1) {
            case 31000: goto L40;
            case 31001: goto L38;
            case 31002: goto L36;
            case 31003: goto L34;
            case 31004: goto L32;
            default: goto L17;
        };
    L17:
        switch(r1) {
            case 40000: goto L30;
            case 40001: goto L28;
            case 40002: goto L26;
            default: goto L18;
        };
    L18:
        switch(r1) {
            case 40010: goto L24;
            case 40011: goto L22;
            default: goto L20;
        };
    L20:
        return UNRECOGNIZED;
    L22:
        return CODE_NOJOIN_FAMILY;
    L24:
        return CODE_NOEXIST_FAMILY;
    L26:
        return CODE_PAYHONOR_NOENOUGH;
    L28:
        return CODE_PAYHONOR_REQUIRE_ROLE;
    L30:
        return CODE_PAYHONOR_REQUIRE_LEVEL;
    L32:
        return CODE_LUCKY_BAG_RISK_LIMIT;
    L34:
        return CODE_LUCKY_BAG_AMOUNT_PEOPLE;
    L36:
        return CODE_LUCKY_BAG_RESTRICT;
    L38:
        return CODE_LUCKY_BAG_CLEARING;
    L40:
        return CODE_LUCKY_BAG_INADEQUATE;
    L42:
        return CODE_LUCKY_BAG_MEMBER_LV_UNQUALIFIED;
    L44:
        return CODE_LUCKY_BAG_INVALID;
    L46:
        return CODE_LUCKY_BAG_REPETITION;
    L48:
        return CODE_LUCKY_BAG_EXHAUST;
    L50:
        return CODE_LUCKY_BAG_UNQUALIFIED;
    L52:
        return CODE_EXCHANGE_LIMITED;
    L54:
        return CODE_EXCHANGE_ITEM_NONE;
    L56:
        return CODE_NOT_ENOUGH_PIECE;
    L58:
        return CODE_UNAUTHORIZED;
    L60:
        return CODE_PARAM_ERROR;
    L62:
        return CODE_INNER_ERROR;
    L64:
        return CODE_FREQ_ERROR;
    L66:
        return CODE_SERVER_ERROR;
    L68:
        return CODE_SET_MEMBER_LABEL_LIMIT;
    L70:
        return CODE_CMA_DIAMOND_LIMIT_EXCEED;
    L72:
        return CODE_ACT_IS_OVER;
    L74:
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
