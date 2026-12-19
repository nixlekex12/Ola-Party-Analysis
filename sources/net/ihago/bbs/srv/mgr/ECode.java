package net.ihago.bbs.srv.mgr;

import com.google.android.gms.common.ConnectionResult;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode E_CODE_ADD_VIPLIST_PARTIAL_SUCCESS = null;
    public static final ECode E_CODE_ADD_WHITELIST_PARTIAL_SUCCESS = null;
    public static final ECode E_CODE_ALMOST_SENSITIVE = null;
    public static final ECode E_CODE_ALREADY_LIKED = null;
    public static final ECode E_CODE_BLACK_LIST = null;
    public static final ECode E_CODE_CHANNEL_SHARE_FREQUENCY_LIMIT = null;
    public static final ECode E_CODE_IMAGE_CONTENT_LIMIT = null;
    public static final ECode E_CODE_IMPORT_FAILED = null;
    public static final ECode E_CODE_IMPORT_POST_PARTIAL_SUCCESS = null;
    public static final ECode E_CODE_MUST_ADD_HOT_TOPIC_FIRST = null;
    public static final ECode E_CODE_MUST_EDIT_SCHEME_FAILED = null;
    public static final ECode E_CODE_NOT_LIKED_BEFORE = null;
    public static final ECode E_CODE_NO_AUTHORITY = null;
    public static final ECode E_CODE_NO_PARAMETER_INVALID = null;
    public static final ECode E_CODE_NO_PERMISSION = null;
    public static final ECode E_CODE_PARENT_NOT_EXIST = null;
    public static final ECode E_CODE_POST_NOT_EXIST = null;
    public static final ECode E_CODE_POST_NUMBER_LIMIT = null;
    public static final ECode E_CODE_PROHIBIT_OFFLINE = null;
    public static final ECode E_CODE_SENSITIVE = null;
    public static final ECode E_CODE_SYNC_TO_CHANNEL_NO_PERMISSION = null;
    public static final ECode E_CODE_SYNC_TO_CHANNEL_TAG_INVALID = null;
    public static final ECode E_CODE_TAG_IS_EXISTS = null;
    public static final ECode E_CODE_TAG_NOT_EXIST = null;
    public static final ECode E_CODE_TEXT_CONTENT_LIMIT = null;
    public static final ECode E_CODE_UGC_TAG_EXISTS = null;
    public static final ECode E_CODE_UGC_TAG_NOT_EXISTS = null;
    public static final ECode E_CODE_UNABLE_COMMENT = null;
    public static final ECode E_CODE_UNABLE_SHARE = null;
    public static final ECode E_CODE_VIDEO_CONTENT_LIMIT = null;
    public static final ECode E_CODE_VOICE_CONTENT_LIMIT = null;
    public static final ECode OK = null;
    public static final ECode UNRECOGNIZED = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("E_CODE_ALREADY_LIKED", 1, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        E_CODE_ALREADY_LIKED = r1;
        ECode r3 = new ECode("E_CODE_NOT_LIKED_BEFORE", 2, 1501);
        E_CODE_NOT_LIKED_BEFORE = r3;
        ECode r5 = new ECode("E_CODE_PARENT_NOT_EXIST", 3, 1503);
        E_CODE_PARENT_NOT_EXIST = r5;
        ECode r7 = new ECode("E_CODE_POST_NOT_EXIST", 4, 1504);
        E_CODE_POST_NOT_EXIST = r7;
        ECode r9 = new ECode("E_CODE_TAG_NOT_EXIST", 5, 1505);
        E_CODE_TAG_NOT_EXIST = r9;
        ECode r11 = new ECode("E_CODE_TEXT_CONTENT_LIMIT", 6, 1506);
        E_CODE_TEXT_CONTENT_LIMIT = r11;
        ECode r13 = new ECode("E_CODE_IMAGE_CONTENT_LIMIT", 7, 1507);
        E_CODE_IMAGE_CONTENT_LIMIT = r13;
        ECode r12 = new ECode("E_CODE_VIDEO_CONTENT_LIMIT", 8, 1508);
        E_CODE_VIDEO_CONTENT_LIMIT = r12;
        ECode r10 = new ECode("E_CODE_VOICE_CONTENT_LIMIT", 9, 1509);
        E_CODE_VOICE_CONTENT_LIMIT = r10;
        ECode r8 = new ECode("E_CODE_SENSITIVE", 10, 1511);
        E_CODE_SENSITIVE = r8;
        ECode r6 = new ECode("E_CODE_ALMOST_SENSITIVE", 11, 1512);
        E_CODE_ALMOST_SENSITIVE = r6;
        ECode r4 = new ECode("E_CODE_SYNC_TO_CHANNEL_NO_PERMISSION", 12, 1520);
        E_CODE_SYNC_TO_CHANNEL_NO_PERMISSION = r4;
        ECode r2 = new ECode("E_CODE_SYNC_TO_CHANNEL_TAG_INVALID", 13, 1521);
        E_CODE_SYNC_TO_CHANNEL_TAG_INVALID = r2;
        ECode r14 = new ECode("E_CODE_TAG_IS_EXISTS", 14, 1522);
        E_CODE_TAG_IS_EXISTS = r14;
        ECode r15 = new ECode("E_CODE_PROHIBIT_OFFLINE", 15, 1523);
        E_CODE_PROHIBIT_OFFLINE = r15;
        ECode r16 = new ECode("E_CODE_BLACK_LIST", 16, 1524);
        E_CODE_BLACK_LIST = r16;
        ECode r17 = new ECode("E_CODE_NO_PERMISSION", 17, 1600);
        E_CODE_NO_PERMISSION = r17;
        ECode r18 = new ECode("E_CODE_POST_NUMBER_LIMIT", 18, 1601);
        E_CODE_POST_NUMBER_LIMIT = r18;
        ECode r19 = new ECode("E_CODE_IMPORT_POST_PARTIAL_SUCCESS", 19, 1602);
        E_CODE_IMPORT_POST_PARTIAL_SUCCESS = r19;
        ECode r20 = new ECode("E_CODE_ADD_WHITELIST_PARTIAL_SUCCESS", 20, 1603);
        E_CODE_ADD_WHITELIST_PARTIAL_SUCCESS = r20;
        ECode r21 = new ECode("E_CODE_IMPORT_FAILED", 21, 1604);
        E_CODE_IMPORT_FAILED = r21;
        ECode r22 = new ECode("E_CODE_MUST_ADD_HOT_TOPIC_FIRST", 22, 1605);
        E_CODE_MUST_ADD_HOT_TOPIC_FIRST = r22;
        ECode r23 = new ECode("E_CODE_MUST_EDIT_SCHEME_FAILED", 23, 1606);
        E_CODE_MUST_EDIT_SCHEME_FAILED = r23;
        ECode r24 = new ECode("E_CODE_ADD_VIPLIST_PARTIAL_SUCCESS", 24, 1607);
        E_CODE_ADD_VIPLIST_PARTIAL_SUCCESS = r24;
        ECode r25 = new ECode("E_CODE_UGC_TAG_EXISTS", 25, 1701);
        E_CODE_UGC_TAG_EXISTS = r25;
        ECode r26 = new ECode("E_CODE_UGC_TAG_NOT_EXISTS", 26, 1702);
        E_CODE_UGC_TAG_NOT_EXISTS = r26;
        ECode r27 = new ECode("E_CODE_NO_AUTHORITY", 27, 1703);
        E_CODE_NO_AUTHORITY = r27;
        ECode r28 = new ECode("E_CODE_NO_PARAMETER_INVALID", 28, 1704);
        E_CODE_NO_PARAMETER_INVALID = r28;
        ECode r29 = new ECode("E_CODE_UNABLE_SHARE", 29, 1750);
        E_CODE_UNABLE_SHARE = r29;
        ECode r30 = new ECode("E_CODE_UNABLE_COMMENT", 30, 1760);
        E_CODE_UNABLE_COMMENT = r30;
        ECode r31 = new ECode("E_CODE_CHANNEL_SHARE_FREQUENCY_LIMIT", 31, 1765);
        E_CODE_CHANNEL_SHARE_FREQUENCY_LIMIT = r31;
        ECode r32 = new ECode("UNRECOGNIZED", 32, -1);
        UNRECOGNIZED = r32;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L86;
        if (r1 == 1750) goto L84;
        if (r1 == 1760) goto L82;
        if (r1 == 1765) goto L80;
        if (r1 == 1500) goto L78;
        if (r1 == 1501) goto L76;
        if (r1 == 1511) goto L74;
        if (r1 == 1512) goto L72;
        switch(r1) {
            case 1503: goto L70;
            case 1504: goto L68;
            case 1505: goto L66;
            case 1506: goto L64;
            case 1507: goto L62;
            case 1508: goto L60;
            case 1509: goto L58;
            default: goto L18;
        };
    L18:
        switch(r1) {
            case 1520: goto L56;
            case 1521: goto L54;
            case 1522: goto L52;
            case 1523: goto L50;
            case 1524: goto L48;
            default: goto L19;
        };
    L19:
        switch(r1) {
            case 1600: goto L46;
            case 1601: goto L44;
            case 1602: goto L42;
            case 1603: goto L40;
            case 1604: goto L38;
            case 1605: goto L36;
            case 1606: goto L34;
            case 1607: goto L32;
            default: goto L20;
        };
    L20:
        switch(r1) {
            case 1701: goto L30;
            case 1702: goto L28;
            case 1703: goto L26;
            case 1704: goto L24;
            default: goto L22;
        };
    L22:
        return UNRECOGNIZED;
    L24:
        return E_CODE_NO_PARAMETER_INVALID;
    L26:
        return E_CODE_NO_AUTHORITY;
    L28:
        return E_CODE_UGC_TAG_NOT_EXISTS;
    L30:
        return E_CODE_UGC_TAG_EXISTS;
    L32:
        return E_CODE_ADD_VIPLIST_PARTIAL_SUCCESS;
    L34:
        return E_CODE_MUST_EDIT_SCHEME_FAILED;
    L36:
        return E_CODE_MUST_ADD_HOT_TOPIC_FIRST;
    L38:
        return E_CODE_IMPORT_FAILED;
    L40:
        return E_CODE_ADD_WHITELIST_PARTIAL_SUCCESS;
    L42:
        return E_CODE_IMPORT_POST_PARTIAL_SUCCESS;
    L44:
        return E_CODE_POST_NUMBER_LIMIT;
    L46:
        return E_CODE_NO_PERMISSION;
    L48:
        return E_CODE_BLACK_LIST;
    L50:
        return E_CODE_PROHIBIT_OFFLINE;
    L52:
        return E_CODE_TAG_IS_EXISTS;
    L54:
        return E_CODE_SYNC_TO_CHANNEL_TAG_INVALID;
    L56:
        return E_CODE_SYNC_TO_CHANNEL_NO_PERMISSION;
    L58:
        return E_CODE_VOICE_CONTENT_LIMIT;
    L60:
        return E_CODE_VIDEO_CONTENT_LIMIT;
    L62:
        return E_CODE_IMAGE_CONTENT_LIMIT;
    L64:
        return E_CODE_TEXT_CONTENT_LIMIT;
    L66:
        return E_CODE_TAG_NOT_EXIST;
    L68:
        return E_CODE_POST_NOT_EXIST;
    L70:
        return E_CODE_PARENT_NOT_EXIST;
    L72:
        return E_CODE_ALMOST_SENSITIVE;
    L74:
        return E_CODE_SENSITIVE;
    L76:
        return E_CODE_NOT_LIKED_BEFORE;
    L78:
        return E_CODE_ALREADY_LIKED;
    L80:
        return E_CODE_CHANNEL_SHARE_FREQUENCY_LIMIT;
    L82:
        return E_CODE_UNABLE_COMMENT;
    L84:
        return E_CODE_UNABLE_SHARE;
    L86:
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
