package net.ihago.show.api.pk;

import com.facebook.ads.AdError;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum RetCode extends Enum<RetCode> implements WireEnum {
    private static final /* synthetic */ RetCode[] $VALUES = null;
    public static final ProtoAdapter<RetCode> ADAPTER = null;
    public static final RetCode ERR_INVITE_FREQ_LIMIT = null;
    public static final RetCode ERR_INVITE_INVALID = null;
    public static final RetCode ERR_IN_OFFICIAL_COMPETITION = null;
    public static final RetCode ERR_MATCH_CANCEL_FAILED = null;
    public static final RetCode ERR_MATCH_JOIN_POOL_FAILED = null;
    public static final RetCode ERR_MATCH_MATCH_TIMEOUT = null;
    public static final RetCode ERR_MYSQL_EXEC = null;
    public static final RetCode ERR_NO_ARROW_WHEN_JOIN_MIC = null;
    public static final RetCode ERR_Ok = null;
    public static final RetCode ERR_PARAM = null;
    public static final RetCode ERR_REDIS = null;
    public static final RetCode ERR_SENSITIVE_WORD = null;
    public static final RetCode ERR_TOKEN_PARAM = null;
    public static final RetCode ERR_UPDATE_MEDIA_STATUS_FAILED = null;
    public static final RetCode ERR_USER_INFO = null;
    public static final RetCode ERR_USER_MATCHING = null;
    public static final RetCode ERR_USER_NOT_IN_PK_CHANNEL = null;
    public static final RetCode ERR_USER_NOT_WILLING_TO_PK = null;
    public static final RetCode ERR_USER_PK_INVITED = null;
    public static final RetCode ERR_USER_PK_INVITING = null;
    public static final RetCode ERR_USER_PK_PKING = null;
    public static final RetCode UNRECOGNIZED = null;
    private final int value;

    static {
        RetCode r0 = new RetCode("ERR_Ok", 0, 0);
        ERR_Ok = r0;
        RetCode r1 = new RetCode("ERR_TOKEN_PARAM", 1, 1001);
        ERR_TOKEN_PARAM = r1;
        RetCode r3 = new RetCode("ERR_PARAM", 2, 1002);
        ERR_PARAM = r3;
        RetCode r5 = new RetCode("ERR_MYSQL_EXEC", 3, AdError.INTERNAL_ERROR_CODE);
        ERR_MYSQL_EXEC = r5;
        RetCode r7 = new RetCode("ERR_REDIS", 4, AdError.CACHE_ERROR_CODE);
        ERR_REDIS = r7;
        RetCode r9 = new RetCode("ERR_USER_INFO", 5, AdError.MEDIATION_ERROR_CODE);
        ERR_USER_INFO = r9;
        RetCode r11 = new RetCode("ERR_USER_PK_INVITING", 6, 4001);
        ERR_USER_PK_INVITING = r11;
        RetCode r13 = new RetCode("ERR_USER_PK_INVITED", 7, 4002);
        ERR_USER_PK_INVITED = r13;
        RetCode r12 = new RetCode("ERR_USER_PK_PKING", 8, 4003);
        ERR_USER_PK_PKING = r12;
        RetCode r10 = new RetCode("ERR_USER_NOT_IN_PK_CHANNEL", 9, 4004);
        ERR_USER_NOT_IN_PK_CHANNEL = r10;
        RetCode r8 = new RetCode("ERR_INVITE_FREQ_LIMIT", 10, 4005);
        ERR_INVITE_FREQ_LIMIT = r8;
        RetCode r6 = new RetCode("ERR_USER_NOT_WILLING_TO_PK", 11, 4006);
        ERR_USER_NOT_WILLING_TO_PK = r6;
        RetCode r4 = new RetCode("ERR_INVITE_INVALID", 12, 4007);
        ERR_INVITE_INVALID = r4;
        RetCode r2 = new RetCode("ERR_SENSITIVE_WORD", 13, 4008);
        ERR_SENSITIVE_WORD = r2;
        RetCode r14 = new RetCode("ERR_NO_ARROW_WHEN_JOIN_MIC", 14, 4009);
        ERR_NO_ARROW_WHEN_JOIN_MIC = r14;
        RetCode r15 = new RetCode("ERR_MATCH_JOIN_POOL_FAILED", 15, 5001);
        ERR_MATCH_JOIN_POOL_FAILED = r15;
        RetCode r16 = new RetCode("ERR_MATCH_MATCH_TIMEOUT", 16, 5002);
        ERR_MATCH_MATCH_TIMEOUT = r16;
        RetCode r17 = new RetCode("ERR_MATCH_CANCEL_FAILED", 17, 5003);
        ERR_MATCH_CANCEL_FAILED = r17;
        RetCode r18 = new RetCode("ERR_USER_MATCHING", 18, 5004);
        ERR_USER_MATCHING = r18;
        RetCode r19 = new RetCode("ERR_IN_OFFICIAL_COMPETITION", 19, 6001);
        ERR_IN_OFFICIAL_COMPETITION = r19;
        RetCode r20 = new RetCode("ERR_UPDATE_MEDIA_STATUS_FAILED", 20, JosStatusCodes.RTN_CODE_NO_SUPPORT_JOS);
        ERR_UPDATE_MEDIA_STATUS_FAILED = r20;
        RetCode r21 = new RetCode("UNRECOGNIZED", 21, -1);
        UNRECOGNIZED = r21;
        $VALUES = new RetCode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21};
        ADAPTER = ProtoAdapter.newEnumAdapter(RetCode.class);
    }

    private RetCode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static RetCode fromValue(int r1) {
        if (r1 == 0) goto L62;
        if (r1 == 3001) goto L60;
        if (r1 == 6001) goto L58;
        if (r1 == 8001) goto L56;
        if (r1 == 1001) goto L54;
        if (r1 == 1002) goto L52;
        if (r1 == 2001) goto L50;
        if (r1 == 2002) goto L48;
        switch(r1) {
            case 4001: goto L46;
            case 4002: goto L44;
            case 4003: goto L42;
            case 4004: goto L40;
            case 4005: goto L38;
            case 4006: goto L36;
            case 4007: goto L34;
            case 4008: goto L32;
            case 4009: goto L30;
            default: goto L18;
        };
    L18:
        switch(r1) {
            case 5001: goto L28;
            case 5002: goto L26;
            case 5003: goto L24;
            case 5004: goto L22;
            default: goto L20;
        };
    L20:
        return UNRECOGNIZED;
    L22:
        return ERR_USER_MATCHING;
    L24:
        return ERR_MATCH_CANCEL_FAILED;
    L26:
        return ERR_MATCH_MATCH_TIMEOUT;
    L28:
        return ERR_MATCH_JOIN_POOL_FAILED;
    L30:
        return ERR_NO_ARROW_WHEN_JOIN_MIC;
    L32:
        return ERR_SENSITIVE_WORD;
    L34:
        return ERR_INVITE_INVALID;
    L36:
        return ERR_USER_NOT_WILLING_TO_PK;
    L38:
        return ERR_INVITE_FREQ_LIMIT;
    L40:
        return ERR_USER_NOT_IN_PK_CHANNEL;
    L42:
        return ERR_USER_PK_PKING;
    L44:
        return ERR_USER_PK_INVITED;
    L46:
        return ERR_USER_PK_INVITING;
    L48:
        return ERR_REDIS;
    L50:
        return ERR_MYSQL_EXEC;
    L52:
        return ERR_PARAM;
    L54:
        return ERR_TOKEN_PARAM;
    L56:
        return ERR_UPDATE_MEDIA_STATUS_FAILED;
    L58:
        return ERR_IN_OFFICIAL_COMPETITION;
    L60:
        return ERR_USER_INFO;
    L62:
        return ERR_Ok;
    }

    public static RetCode valueOf(String r1) {
        return (RetCode) Enum.valueOf(RetCode.class, r1);
    }

    public static RetCode[] values() {
        return (RetCode[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
