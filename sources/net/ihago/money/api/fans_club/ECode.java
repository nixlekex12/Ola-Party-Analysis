package net.ihago.money.api.fans_club;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode FANS_CLUB_COUNT_EXCEED = null;
    public static final ECode FANS_CLUB_IS_NOT_EXIST = null;
    public static final ECode FANS_CLUB_NAME_CONTAINS_SENSITIVE_KEYWORDS = null;
    public static final ECode FANS_CLUB_NAME_CONTAIN_EMOJI = null;
    public static final ECode FANS_CLUB_NAME_ILLEGAL = null;
    public static final ECode FANS_CLUB_NAME_LENGTH_INVALID = null;
    public static final ECode FANS_CLUB_NAME_REPEATED = null;
    public static final ECode FANS_CLUB_NOT_IN_LIVE = null;
    public static final ECode FANS_USER_IS_NOT_FANS = null;
    public static final ECode FORBIDDEN = null;
    public static final ECode FREQUENTLY = null;
    public static final ECode OK = null;
    public static final ECode PARAM_ERR = null;
    public static final ECode SRV_ERR = null;
    public static final ECode UNAUTHORIZED = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("SRV_ERR", 1, 1000);
        SRV_ERR = r1;
        ECode r3 = new ECode("PARAM_ERR", 2, 1001);
        PARAM_ERR = r3;
        ECode r5 = new ECode("UNAUTHORIZED", 3, 1002);
        UNAUTHORIZED = r5;
        ECode r7 = new ECode("FORBIDDEN", 4, 1003);
        FORBIDDEN = r7;
        ECode r9 = new ECode("FREQUENTLY", 5, 1004);
        FREQUENTLY = r9;
        ECode r11 = new ECode("FANS_CLUB_NAME_REPEATED", 6, AdError.SERVER_ERROR_CODE);
        FANS_CLUB_NAME_REPEATED = r11;
        ECode r13 = new ECode("FANS_CLUB_NAME_ILLEGAL", 7, AdError.INTERNAL_ERROR_CODE);
        FANS_CLUB_NAME_ILLEGAL = r13;
        ECode r12 = new ECode("FANS_CLUB_NAME_LENGTH_INVALID", 8, AdError.CACHE_ERROR_CODE);
        FANS_CLUB_NAME_LENGTH_INVALID = r12;
        ECode r10 = new ECode("FANS_CLUB_NAME_CONTAIN_EMOJI", 9, AdError.INTERNAL_ERROR_2003);
        FANS_CLUB_NAME_CONTAIN_EMOJI = r10;
        ECode r8 = new ECode("FANS_CLUB_IS_NOT_EXIST", 10, AdError.INTERNAL_ERROR_2004);
        FANS_CLUB_IS_NOT_EXIST = r8;
        ECode r6 = new ECode("FANS_CLUB_COUNT_EXCEED", 11, 2005);
        FANS_CLUB_COUNT_EXCEED = r6;
        ECode r4 = new ECode("FANS_CLUB_NAME_CONTAINS_SENSITIVE_KEYWORDS", 12, AdError.INTERNAL_ERROR_2006);
        FANS_CLUB_NAME_CONTAINS_SENSITIVE_KEYWORDS = r4;
        ECode r2 = new ECode("FANS_CLUB_NOT_IN_LIVE", 13, 2007);
        FANS_CLUB_NOT_IN_LIVE = r2;
        ECode r14 = new ECode("FANS_USER_IS_NOT_FANS", 14, 3000);
        FANS_USER_IS_NOT_FANS = r14;
        ECode r15 = new ECode("UNRECOGNIZED", 15, -1);
        UNRECOGNIZED = r15;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L38;
        if (r1 == 3000) goto L36;
        switch(r1) {
            case 1000: goto L34;
            case 1001: goto L32;
            case 1002: goto L30;
            case 1003: goto L28;
            case 1004: goto L26;
            default: goto L6;
        };
    L6:
        switch(r1) {
            case 2000: goto L24;
            case 2001: goto L22;
            case 2002: goto L20;
            case 2003: goto L18;
            case 2004: goto L16;
            case 2005: goto L14;
            case 2006: goto L12;
            case 2007: goto L10;
            default: goto L8;
        };
    L8:
        return UNRECOGNIZED;
    L10:
        return FANS_CLUB_NOT_IN_LIVE;
    L12:
        return FANS_CLUB_NAME_CONTAINS_SENSITIVE_KEYWORDS;
    L14:
        return FANS_CLUB_COUNT_EXCEED;
    L16:
        return FANS_CLUB_IS_NOT_EXIST;
    L18:
        return FANS_CLUB_NAME_CONTAIN_EMOJI;
    L20:
        return FANS_CLUB_NAME_LENGTH_INVALID;
    L22:
        return FANS_CLUB_NAME_ILLEGAL;
    L24:
        return FANS_CLUB_NAME_REPEATED;
    L26:
        return FREQUENTLY;
    L28:
        return FORBIDDEN;
    L30:
        return UNAUTHORIZED;
    L32:
        return PARAM_ERR;
    L34:
        return SRV_ERR;
    L36:
        return FANS_USER_IS_NOT_FANS;
    L38:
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
