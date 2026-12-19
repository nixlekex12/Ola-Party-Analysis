package net.ihago.channel.srv.callact;

import com.facebook.ads.AdError;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ECode ACT_NOT_FOUND = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ALREADY_HAVE_ACT = null;
    public static final ECode AWARD_DAY_DIAMOND_LIMITED = null;
    public static final ECode AWARD_DAY_LIMITED = null;
    public static final ECode AWARD_DIAMOND_LIMITED = null;
    public static final ECode AWARD_EXPIRE = null;
    public static final ECode AWARD_REPEATED = null;
    public static final ECode AWARD_SENT = null;
    public static final ECode BALANCE_EXHAUSTED = null;
    public static final ECode DAY_LIMITED = null;
    public static final ECode DESC_LENGTH_LIMIT = null;
    public static final ECode ERROR_ACT_STATUS = null;
    public static final ECode INTERVAL_LIMITED = null;
    public static final ECode NAME_LENGTH_LIMIT = null;
    public static final ECode NOT_AWARD = null;
    public static final ECode NOT_PERMITTED = null;
    public static final ECode OK = null;
    public static final ECode PARAMS_INVALID = null;
    public static final ECode REPEAT_FEEDBACK = null;
    public static final ECode SENSITIVE = null;
    public static final ECode SERVER_ERROR = null;
    public static final ECode START_TOO_LATE = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("SERVER_ERROR", 1, 1000);
        SERVER_ERROR = r1;
        ECode r3 = new ECode("PARAMS_INVALID", 2, AdError.SERVER_ERROR_CODE);
        PARAMS_INVALID = r3;
        ECode r5 = new ECode("NOT_PERMITTED", 3, AdError.INTERNAL_ERROR_CODE);
        NOT_PERMITTED = r5;
        ECode r7 = new ECode("SENSITIVE", 4, AdError.CACHE_ERROR_CODE);
        SENSITIVE = r7;
        ECode r9 = new ECode("DAY_LIMITED", 5, AdError.INTERNAL_ERROR_2003);
        DAY_LIMITED = r9;
        ECode r11 = new ECode("INTERVAL_LIMITED", 6, AdError.INTERNAL_ERROR_2004);
        INTERVAL_LIMITED = r11;
        ECode r13 = new ECode("ACT_NOT_FOUND", 7, 2005);
        ACT_NOT_FOUND = r13;
        ECode r12 = new ECode("ERROR_ACT_STATUS", 8, AdError.INTERNAL_ERROR_2006);
        ERROR_ACT_STATUS = r12;
        ECode r10 = new ECode("ALREADY_HAVE_ACT", 9, 2007);
        ALREADY_HAVE_ACT = r10;
        ECode r8 = new ECode("START_TOO_LATE", 10, AdError.REMOTE_ADS_SERVICE_ERROR);
        START_TOO_LATE = r8;
        ECode r6 = new ECode("NAME_LENGTH_LIMIT", 11, AdError.INTERSTITIAL_AD_TIMEOUT);
        NAME_LENGTH_LIMIT = r6;
        ECode r4 = new ECode("DESC_LENGTH_LIMIT", 12, 2010);
        DESC_LENGTH_LIMIT = r4;
        ECode r2 = new ECode("REPEAT_FEEDBACK", 13, 2011);
        REPEAT_FEEDBACK = r2;
        ECode r14 = new ECode("BALANCE_EXHAUSTED", 14, 2012);
        BALANCE_EXHAUSTED = r14;
        ECode r15 = new ECode("NOT_AWARD", 15, 2013);
        NOT_AWARD = r15;
        ECode r16 = new ECode("AWARD_SENT", 16, 2014);
        AWARD_SENT = r16;
        ECode r17 = new ECode("AWARD_REPEATED", 17, 2015);
        AWARD_REPEATED = r17;
        ECode r18 = new ECode("AWARD_EXPIRE", 18, 2016);
        AWARD_EXPIRE = r18;
        ECode r19 = new ECode("AWARD_DAY_DIAMOND_LIMITED", 19, 2017);
        AWARD_DAY_DIAMOND_LIMITED = r19;
        ECode r20 = new ECode("AWARD_DAY_LIMITED", 20, 2018);
        AWARD_DAY_LIMITED = r20;
        ECode r21 = new ECode("AWARD_DIAMOND_LIMITED", 21, 2019);
        AWARD_DIAMOND_LIMITED = r21;
        ECode r22 = new ECode("UNRECOGNIZED", 22, -1);
        UNRECOGNIZED = r22;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L51;
        if (r1 == 1000) goto L49;
        switch(r1) {
            case 2000: goto L47;
            case 2001: goto L45;
            case 2002: goto L43;
            case 2003: goto L41;
            case 2004: goto L39;
            case 2005: goto L37;
            case 2006: goto L35;
            case 2007: goto L33;
            case 2008: goto L31;
            case 2009: goto L29;
            case 2010: goto L27;
            case 2011: goto L25;
            case 2012: goto L23;
            case 2013: goto L21;
            case 2014: goto L19;
            case 2015: goto L17;
            case 2016: goto L15;
            case 2017: goto L13;
            case 2018: goto L11;
            case 2019: goto L9;
            default: goto L7;
        };
    L7:
        return UNRECOGNIZED;
    L9:
        return AWARD_DIAMOND_LIMITED;
    L11:
        return AWARD_DAY_LIMITED;
    L13:
        return AWARD_DAY_DIAMOND_LIMITED;
    L15:
        return AWARD_EXPIRE;
    L17:
        return AWARD_REPEATED;
    L19:
        return AWARD_SENT;
    L21:
        return NOT_AWARD;
    L23:
        return BALANCE_EXHAUSTED;
    L25:
        return REPEAT_FEEDBACK;
    L27:
        return DESC_LENGTH_LIMIT;
    L29:
        return NAME_LENGTH_LIMIT;
    L31:
        return START_TOO_LATE;
    L33:
        return ALREADY_HAVE_ACT;
    L35:
        return ERROR_ACT_STATUS;
    L37:
        return ACT_NOT_FOUND;
    L39:
        return INTERVAL_LIMITED;
    L41:
        return DAY_LIMITED;
    L43:
        return SENSITIVE;
    L45:
        return NOT_PERMITTED;
    L47:
        return PARAMS_INVALID;
    L49:
        return SERVER_ERROR;
    L51:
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
