package net.ihago.channel.srv.mgr;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ECode extends Enum<ECode> implements WireEnum {
    private static final /* synthetic */ ECode[] $VALUES = null;
    public static final ProtoAdapter<ECode> ADAPTER = null;
    public static final ECode ALREADY_CHANGED = null;
    public static final ECode ALREADY_HAS_A_PARTY_ROOM = null;
    public static final ECode ALREADY_HAS_FAMILY = null;
    public static final ECode ALREADY_ON_SEAT = null;
    public static final ECode BACKGROUND_EXIST = null;
    public static final ECode BACKGROUND_SEQ_REPEATED = null;
    public static final ECode BLACK_LIST_NOT_ALLOW = null;
    public static final ECode CAN_NOT_DELETE_MY_SHOW_ROOM = null;
    public static final ECode CAN_NOT_ENTER_HIDE_CHANNEL = null;
    public static final ECode CAN_NOT_USE_OLD_VERSION = null;
    public static final ECode CHANNEL_All_DISBAND = null;
    public static final ECode CHANNEL_BANNED = null;
    public static final ECode CHANNEL_CREATE_SENSITIVE_LIMIT = null;
    public static final ECode CHANNEL_DELTOP_FORBIDDEN = null;
    public static final ECode CHANNEL_DISBAND_RETRY_OTHER = null;
    public static final ECode CHANNEL_HIDE = null;
    public static final ECode CHANNEL_MODIFY_CHANNEL_TYPE_LIMIT = null;
    public static final ECode CHANNEL_MODIFY_CREATE_UID_LIMIT = null;
    public static final ECode CHANNEL_MODIFY_MONEY_NOT_ALLOWED = null;
    public static final ECode CHANNEL_MOD_NAME_LIMIT = null;
    public static final ECode CHANNEL_NAME_LIMIT = null;
    public static final ECode CHANNEL_NOT_EXISTS = null;
    public static final ECode CHANNEL_NUM_LIMIT = null;
    public static final ECode CHANNEL_RENAME_LIMIT = null;
    public static final ECode CHANNEL_SHOW_HAS_NOT_PERMIT = null;
    public static final ECode CHANNEL_SHOW_NUM_LIMIT = null;
    public static final ECode CLIENT_HARDWARE_BAD_PERFORMANCE = null;
    public static final ECode CREATE_CHANNEL_CREATE_TIME_LIMIT = null;
    public static final ECode CREATE_CHANNEL_NUM_LIMIT = null;
    public static final ECode CREATE_FAMILY_APPLY = null;
    public static final ECode CREATE_FAMILY_TOGETHER_CREATED = null;
    public static final ECode CREATE_FAMILY_TOGETHER_EXPIRE = null;
    public static final ECode CREATE_FAMILY_TOGETHER_INVITE_CANCEL = null;
    public static final ECode CREATE_FAMILY_TOGETHER_INVITE_COUNT_LIMIT = null;
    public static final ECode CREATE_FAMILY_TOGETHER_INVITE_FROZE = null;
    public static final ECode CREATE_FAMILY_TOGETHER_INVITE_REPEAT_JOIN = null;
    public static final ECode DERA_IS_NOT_PRIVILEGE = null;
    public static final ECode DIYPUSHLIMIT_RATE = null;
    public static final ECode DIYPUSHLMIT_BYDAY = null;
    public static final ECode DIYPUSH_SEQ_REPEATED = null;
    public static final ECode ENTER_LIMIT_POPUP_WINDOW = null;
    public static final ECode EXPIRE_GID_IS_NOT_CURRENT_GID = null;
    public static final ECode FAMILY_CALL_INTERVAL_LIMIT = null;
    public static final ECode FAMILY_CALL_TOATL_LIMIT = null;
    public static final ECode FAMILY_CREATE_FROZE = null;
    public static final ECode FAMILY_CREATE_NOT_PERMIT = null;
    public static final ECode FAMILY_DISBAND_ACCEPTED = null;
    public static final ECode FAMILY_JOIN_APPLY_NOT_CONDITION = null;
    public static final ECode FAMILY_SET_ROLE_NOT_CONDITION = null;
    public static final ECode FORBID_AGE = null;
    public static final ECode FREE_SIT_DOWN_LIMIT = null;
    public static final ECode GAMBLING_NO_PERMIT = null;
    public static final ECode GAME_START = null;
    public static final ECode GLOBAL_PLUGIN_NOT_ARROW = null;
    public static final ECode INVITE_EXPIRE = null;
    public static final ECode INVITE_MAX_LIMIT = null;
    public static final ECode JOINAPPLY_NOT_SAME_COUNTRY = null;
    public static final ECode JOIN_BAN_FOREVER = null;
    public static final ECode JOIN_FAMILY_FROZE = null;
    public static final ECode JOIN_MIC_BALANCE_BELOW = null;
    public static final ECode JOIN_MIC_ING = null;
    public static final ECode JOIN_MIC_PRICE_DIFFERENT = null;
    public static final ECode JOIN_NUM_LIMIT = null;
    public static final ECode KICK_OFF_FROZE = null;
    public static final ECode LIVE_FULL = null;
    public static final ECode LOCKED = null;
    public static final ECode MAX_CHANNEL_COUNT_LIMIT = null;
    public static final ECode NOT_ALLOW_CAUSE_BLACK_LIST = null;
    public static final ECode NOT_EXIST_INVITE_JOIN_MIC = null;
    public static final ECode NOT_IN_CHANNEL = null;
    public static final ECode NOT_MATCH_CHANNEL = null;
    public static final ECode NOT_MY_SHOW_ROOM = null;
    public static final ECode NOT_ON_SEAT = null;
    public static final ECode NOT_OPEN_JOIN_MIC = null;
    public static final ECode NOT_READY = null;
    public static final ECode NOT_SUPPORT_LOAD_PLUGIN = null;
    public static final ECode NOT_SUPPORT_TOP_CHANNEL = null;
    public static final ECode NOT_VIP_SITDOWN = null;
    public static final ECode NO_3D_PARTY_PERMIT = null;
    public static final ECode NO_ARROW = null;
    public static final ECode NO_ARROW_JOIN_MIC_WHEN_PK = null;
    public static final ECode NO_IN_JOIN_MIC_QUEUE = null;
    public static final ECode NO_JOIN_MIC_USER = null;
    public static final ECode NO_PERMIT = null;
    public static final ECode NO_RADIO_VIDEO = null;
    public static final ECode OK = null;
    public static final ECode ONLINE_LIMIT = null;
    public static final ECode ONLY_ARROW_MEMBER_ENTER = null;
    public static final ECode ONLY_FIRST_SEAT = null;
    public static final ECode ON_OTHER_SEAT = null;
    public static final ECode OTHER_PEOPLE_ON_SEAT = null;
    public static final ECode OTHER_REJECTED = null;
    public static final ECode OWNER_NO_IN_ROOM = null;
    public static final ECode PASSWORD_ERROR = null;
    public static final ECode PASSWORD_TRY_LIMIT = null;
    public static final ECode PAY_LEVEL_HIGH = null;
    public static final ECode PAY_ROOM_RUNNING_NOT_CHANGE_PLUGIN = null;
    public static final ECode PAY_ROOM_RUNNING_NOT_DISBAND = null;
    public static final ECode PAY_ROOM_RUNNING_NOT_KICK_OFF = null;
    public static final ECode PICKME_NOT_QUEUE_SEAT = null;
    public static final ECode PRIVATE = null;
    public static final ECode QUICK_MATCH_FAIL = null;
    public static final ECode RATELIMIT = null;
    public static final ECode RELATE_CHANNEL_NUM_LIMIT = null;
    public static final ECode ROLE_NUM_LIMIT = null;
    public static final ECode ROOMPK_IN_OFFICIAL_COMPETITION = null;
    public static final ECode SCENE_EXPIRE = null;
    public static final ECode SCENE_NO_PERMIT = null;
    public static final ECode SEAT_FULL = null;
    public static final ECode SEAT_LOCKED = null;
    public static final ECode SENDMSG_BANNED = null;
    public static final ECode SENDMSG_FORBID = null;
    public static final ECode SENDMSG_GUEST_LIMIT = null;
    public static final ECode SEND_IMG_FORBID_BY_CREATE_TIME = null;
    public static final ECode SEND_IMG_FORBID_BY_JOIN_TIME = null;
    public static final ECode SEND_VIDEO_FORBID_BY_JOIN_TIME = null;
    public static final ECode SENSITIVE = null;
    public static final ECode SENSITIVE_WORD_MODIFY_LIMIT = null;
    public static final ECode SIT_DOWN_BUSY = null;
    public static final ECode STILL_IN_CHANNEL = null;
    public static final ECode STILL_OTHERS = null;
    public static final ECode THEME_EXPIRE = null;
    public static final ECode TRACELESS_SENSITIVE = null;
    public static final ECode UNRECOGNIZED = null;
    public static final ECode VIOLATED_RULE_BANNED = null;
    public static final ECode WRONG_ANCHOR = null;
    public static final ECode WRONG_STATE = null;
    public static final ECode YOUTUSHARE_URL_INVAIL = null;
    private final int value;

    static {
        ECode r0 = new ECode("OK", 0, 0);
        OK = r0;
        ECode r1 = new ECode("RATELIMIT", 1, 1000);
        RATELIMIT = r1;
        ECode r3 = new ECode("CHANNEL_BANNED", 2, 1001);
        CHANNEL_BANNED = r3;
        ECode r5 = new ECode("CHANNEL_NOT_EXISTS", 3, 1002);
        CHANNEL_NOT_EXISTS = r5;
        ECode r7 = new ECode("NO_PERMIT", 4, 1003);
        NO_PERMIT = r7;
        ECode r9 = new ECode("NO_ARROW", 5, 1004);
        NO_ARROW = r9;
        ECode r11 = new ECode("LOCKED", 6, 1100);
        LOCKED = r11;
        ECode r13 = new ECode("PRIVATE", 7, 1101);
        PRIVATE = r13;
        ECode r12 = new ECode("PASSWORD_ERROR", 8, 1102);
        PASSWORD_ERROR = r12;
        ECode r10 = new ECode("KICK_OFF_FROZE", 9, 1103);
        KICK_OFF_FROZE = r10;
        ECode r8 = new ECode("ONLINE_LIMIT", 10, 1104);
        ONLINE_LIMIT = r8;
        ECode r6 = new ECode("PASSWORD_TRY_LIMIT", 11, 1105);
        PASSWORD_TRY_LIMIT = r6;
        ECode r4 = new ECode("NOT_READY", 12, 1106);
        NOT_READY = r4;
        ECode r2 = new ECode("WRONG_STATE", 13, 1107);
        WRONG_STATE = r2;
        ECode r14 = new ECode("GAME_START", 14, 1108);
        GAME_START = r14;
        ECode r15 = new ECode("NOT_MATCH_CHANNEL", 15, 1109);
        NOT_MATCH_CHANNEL = r15;
        ECode r16 = new ECode("CHANNEL_All_DISBAND", 16, 1110);
        CHANNEL_All_DISBAND = r16;
        ECode r17 = new ECode("CHANNEL_DISBAND_RETRY_OTHER", 17, 1111);
        CHANNEL_DISBAND_RETRY_OTHER = r17;
        ECode r18 = new ECode("OWNER_NO_IN_ROOM", 18, 1112);
        OWNER_NO_IN_ROOM = r18;
        ECode r19 = new ECode("CLIENT_HARDWARE_BAD_PERFORMANCE", 19, 1113);
        CLIENT_HARDWARE_BAD_PERFORMANCE = r19;
        ECode r20 = new ECode("ENTER_LIMIT_POPUP_WINDOW", 20, 1114);
        ENTER_LIMIT_POPUP_WINDOW = r20;
        ECode r21 = new ECode("SENSITIVE", 21, 1200);
        SENSITIVE = r21;
        ECode r22 = new ECode("CHANNEL_NUM_LIMIT", 22, 1201);
        CHANNEL_NUM_LIMIT = r22;
        ECode r23 = new ECode("CHANNEL_RENAME_LIMIT", 23, 1202);
        CHANNEL_RENAME_LIMIT = r23;
        ECode r24 = new ECode("CHANNEL_DELTOP_FORBIDDEN", 24, 1203);
        CHANNEL_DELTOP_FORBIDDEN = r24;
        ECode r25 = new ECode("CHANNEL_CREATE_SENSITIVE_LIMIT", 25, 1204);
        CHANNEL_CREATE_SENSITIVE_LIMIT = r25;
        ECode r26 = new ECode("CHANNEL_MODIFY_MONEY_NOT_ALLOWED", 26, 1205);
        CHANNEL_MODIFY_MONEY_NOT_ALLOWED = r26;
        ECode r27 = new ECode("CHANNEL_NAME_LIMIT", 27, 1206);
        CHANNEL_NAME_LIMIT = r27;
        ECode r28 = new ECode("STILL_OTHERS", 28, 1012);
        STILL_OTHERS = r28;
        ECode r29 = new ECode("CHANNEL_MOD_NAME_LIMIT", 29, 1207);
        CHANNEL_MOD_NAME_LIMIT = r29;
        ECode r30 = new ECode("CHANNEL_MODIFY_CREATE_UID_LIMIT", 30, 1208);
        CHANNEL_MODIFY_CREATE_UID_LIMIT = r30;
        ECode r31 = new ECode("CHANNEL_MODIFY_CHANNEL_TYPE_LIMIT", 31, 1209);
        CHANNEL_MODIFY_CHANNEL_TYPE_LIMIT = r31;
        ECode r32 = new ECode("ROLE_NUM_LIMIT", 32, 1300);
        ROLE_NUM_LIMIT = r32;
        ECode r33 = new ECode("JOIN_NUM_LIMIT", 33, 1301);
        JOIN_NUM_LIMIT = r33;
        ECode r34 = new ECode("JOIN_BAN_FOREVER", 34, 1302);
        JOIN_BAN_FOREVER = r34;
        ECode r35 = new ECode("STILL_IN_CHANNEL", 35, 1303);
        STILL_IN_CHANNEL = r35;
        ECode r36 = new ECode("ALREADY_CHANGED", 36, 1304);
        ALREADY_CHANGED = r36;
        ECode r37 = new ECode("NOT_IN_CHANNEL", 37, 1305);
        NOT_IN_CHANNEL = r37;
        ECode r38 = new ECode("OTHER_REJECTED", 38, 1306);
        OTHER_REJECTED = r38;
        ECode r39 = new ECode("SENSITIVE_WORD_MODIFY_LIMIT", 39, 1307);
        SENSITIVE_WORD_MODIFY_LIMIT = r39;
        ECode r40 = new ECode("SEND_IMG_FORBID_BY_CREATE_TIME", 40, 1308);
        SEND_IMG_FORBID_BY_CREATE_TIME = r40;
        ECode r41 = new ECode("SEND_IMG_FORBID_BY_JOIN_TIME", 41, 1309);
        SEND_IMG_FORBID_BY_JOIN_TIME = r41;
        ECode r42 = new ECode("SEND_VIDEO_FORBID_BY_JOIN_TIME", 42, 1310);
        SEND_VIDEO_FORBID_BY_JOIN_TIME = r42;
        ECode r43 = new ECode("SENDMSG_FORBID", 43, 1400);
        SENDMSG_FORBID = r43;
        ECode r44 = new ECode("SENDMSG_BANNED", 44, 1401);
        SENDMSG_BANNED = r44;
        ECode r45 = new ECode("SENDMSG_GUEST_LIMIT", 45, 1402);
        SENDMSG_GUEST_LIMIT = r45;
        ECode r46 = new ECode("SEAT_LOCKED", 46, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        SEAT_LOCKED = r46;
        ECode r47 = new ECode("SIT_DOWN_BUSY", 47, 1501);
        SIT_DOWN_BUSY = r47;
        ECode r48 = new ECode("SEAT_FULL", 48, 1502);
        SEAT_FULL = r48;
        ECode r49 = new ECode("ALREADY_ON_SEAT", 49, 1503);
        ALREADY_ON_SEAT = r49;
        ECode r50 = new ECode("NOT_ON_SEAT", 50, 1504);
        NOT_ON_SEAT = r50;
        ECode r51 = new ECode("OTHER_PEOPLE_ON_SEAT", 51, 1505);
        OTHER_PEOPLE_ON_SEAT = r51;
        ECode r52 = new ECode("ON_OTHER_SEAT", 52, 1506);
        ON_OTHER_SEAT = r52;
        ECode r53 = new ECode("ONLY_FIRST_SEAT", 53, 1507);
        ONLY_FIRST_SEAT = r53;
        ECode r54 = new ECode("PICKME_NOT_QUEUE_SEAT", 54, 1508);
        PICKME_NOT_QUEUE_SEAT = r54;
        ECode r55 = new ECode("QUICK_MATCH_FAIL", 55, 1510);
        QUICK_MATCH_FAIL = r55;
        ECode r56 = new ECode("THEME_EXPIRE", 56, 1511);
        THEME_EXPIRE = r56;
        ECode r57 = new ECode("INVITE_EXPIRE", 57, 1701);
        INVITE_EXPIRE = r57;
        ECode r58 = new ECode("INVITE_MAX_LIMIT", 58, 1702);
        INVITE_MAX_LIMIT = r58;
        ECode r59 = new ECode("NOT_SUPPORT_LOAD_PLUGIN", 59, 1800);
        NOT_SUPPORT_LOAD_PLUGIN = r59;
        ECode r60 = new ECode("NOT_SUPPORT_TOP_CHANNEL", 60, 1801);
        NOT_SUPPORT_TOP_CHANNEL = r60;
        ECode r61 = new ECode("GLOBAL_PLUGIN_NOT_ARROW", 61, 1802);
        GLOBAL_PLUGIN_NOT_ARROW = r61;
        ECode r62 = new ECode("ALREADY_HAS_FAMILY", 62, 1810);
        ALREADY_HAS_FAMILY = r62;
        ECode r63 = new ECode("FAMILY_JOIN_APPLY_NOT_CONDITION", 63, 1813);
        FAMILY_JOIN_APPLY_NOT_CONDITION = r63;
        ECode r64 = new ECode("FAMILY_CREATE_NOT_PERMIT", 64, 1814);
        FAMILY_CREATE_NOT_PERMIT = r64;
        ECode r65 = new ECode("JOIN_FAMILY_FROZE", 65, 1815);
        JOIN_FAMILY_FROZE = r65;
        ECode r66 = new ECode("FAMILY_SET_ROLE_NOT_CONDITION", 66, 1816);
        FAMILY_SET_ROLE_NOT_CONDITION = r66;
        ECode r67 = new ECode("PAY_LEVEL_HIGH", 67, 1820);
        PAY_LEVEL_HIGH = r67;
        ECode r68 = new ECode("BACKGROUND_EXIST", 68, 1830);
        BACKGROUND_EXIST = r68;
        ECode r69 = new ECode("RELATE_CHANNEL_NUM_LIMIT", 69, 1840);
        RELATE_CHANNEL_NUM_LIMIT = r69;
        ECode r70 = new ECode("CREATE_CHANNEL_NUM_LIMIT", 70, 1841);
        CREATE_CHANNEL_NUM_LIMIT = r70;
        ECode r71 = new ECode("CREATE_CHANNEL_CREATE_TIME_LIMIT", 71, 1842);
        CREATE_CHANNEL_CREATE_TIME_LIMIT = r71;
        ECode r72 = new ECode("CHANNEL_SHOW_NUM_LIMIT", 72, 1843);
        CHANNEL_SHOW_NUM_LIMIT = r72;
        ECode r73 = new ECode("ONLY_ARROW_MEMBER_ENTER", 73, 1844);
        ONLY_ARROW_MEMBER_ENTER = r73;
        ECode r74 = new ECode("CHANNEL_HIDE", 74, 1845);
        CHANNEL_HIDE = r74;
        ECode r75 = new ECode("ALREADY_HAS_A_PARTY_ROOM", 75, 1846);
        ALREADY_HAS_A_PARTY_ROOM = r75;
        ECode r76 = new ECode("NOT_MY_SHOW_ROOM", 76, 1847);
        NOT_MY_SHOW_ROOM = r76;
        ECode r77 = new ECode("CHANNEL_SHOW_HAS_NOT_PERMIT", 77, 1848);
        CHANNEL_SHOW_HAS_NOT_PERMIT = r77;
        ECode r78 = new ECode("MAX_CHANNEL_COUNT_LIMIT", 78, 1849);
        MAX_CHANNEL_COUNT_LIMIT = r78;
        ECode r79 = new ECode("CAN_NOT_DELETE_MY_SHOW_ROOM", 79, 1850);
        CAN_NOT_DELETE_MY_SHOW_ROOM = r79;
        ECode r80 = new ECode("CAN_NOT_USE_OLD_VERSION", 80, 1851);
        CAN_NOT_USE_OLD_VERSION = r80;
        ECode r81 = new ECode("CAN_NOT_ENTER_HIDE_CHANNEL", 81, 1852);
        CAN_NOT_ENTER_HIDE_CHANNEL = r81;
        ECode r82 = new ECode("BLACK_LIST_NOT_ALLOW", 82, 1900);
        BLACK_LIST_NOT_ALLOW = r82;
        ECode r83 = new ECode("JOINAPPLY_NOT_SAME_COUNTRY", 83, 1901);
        JOINAPPLY_NOT_SAME_COUNTRY = r83;
        ECode r84 = new ECode("YOUTUSHARE_URL_INVAIL", 84, 1910);
        YOUTUSHARE_URL_INVAIL = r84;
        ECode r85 = new ECode("DIYPUSHLMIT_BYDAY", 85, 1920);
        DIYPUSHLMIT_BYDAY = r85;
        ECode r86 = new ECode("NOT_OPEN_JOIN_MIC", 86, 1930);
        NOT_OPEN_JOIN_MIC = r86;
        ECode r87 = new ECode("NOT_EXIST_INVITE_JOIN_MIC", 87, 1931);
        NOT_EXIST_INVITE_JOIN_MIC = r87;
        ECode r88 = new ECode("NO_RADIO_VIDEO", 88, 1932);
        NO_RADIO_VIDEO = r88;
        ECode r89 = new ECode("WRONG_ANCHOR", 89, 1933);
        WRONG_ANCHOR = r89;
        ECode r90 = new ECode("NO_IN_JOIN_MIC_QUEUE", 90, 1934);
        NO_IN_JOIN_MIC_QUEUE = r90;
        ECode r91 = new ECode("NO_JOIN_MIC_USER", 91, 1935);
        NO_JOIN_MIC_USER = r91;
        ECode r92 = new ECode("JOIN_MIC_ING", 92, 1936);
        JOIN_MIC_ING = r92;
        ECode r93 = new ECode("DIYPUSHLIMIT_RATE", 93, 1937);
        DIYPUSHLIMIT_RATE = r93;
        ECode r94 = new ECode("NO_ARROW_JOIN_MIC_WHEN_PK", 94, 1938);
        NO_ARROW_JOIN_MIC_WHEN_PK = r94;
        ECode r95 = new ECode("FAMILY_CALL_TOATL_LIMIT", 95, 1939);
        FAMILY_CALL_TOATL_LIMIT = r95;
        ECode r96 = new ECode("FAMILY_CALL_INTERVAL_LIMIT", 96, 1940);
        FAMILY_CALL_INTERVAL_LIMIT = r96;
        ECode r97 = new ECode("NOT_ALLOW_CAUSE_BLACK_LIST", 97, 1941);
        NOT_ALLOW_CAUSE_BLACK_LIST = r97;
        ECode r98 = new ECode("FORBID_AGE", 98, 1942);
        FORBID_AGE = r98;
        ECode r99 = new ECode("PAY_ROOM_RUNNING_NOT_CHANGE_PLUGIN", 99, 1943);
        PAY_ROOM_RUNNING_NOT_CHANGE_PLUGIN = r99;
        ECode r100 = new ECode("PAY_ROOM_RUNNING_NOT_KICK_OFF", 100, 1944);
        PAY_ROOM_RUNNING_NOT_KICK_OFF = r100;
        ECode r101 = new ECode("PAY_ROOM_RUNNING_NOT_DISBAND", 101, 1945);
        PAY_ROOM_RUNNING_NOT_DISBAND = r101;
        ECode r102 = new ECode("ROOMPK_IN_OFFICIAL_COMPETITION", LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 1950);
        ROOMPK_IN_OFFICIAL_COMPETITION = r102;
        ECode r103 = new ECode("DIYPUSH_SEQ_REPEATED", 103, 1951);
        DIYPUSH_SEQ_REPEATED = r103;
        ECode r104 = new ECode("BACKGROUND_SEQ_REPEATED", LocationRequest.PRIORITY_LOW_POWER, 1952);
        BACKGROUND_SEQ_REPEATED = r104;
        ECode r105 = new ECode("NO_3D_PARTY_PERMIT", LocationRequest.PRIORITY_NO_POWER, 1953);
        NO_3D_PARTY_PERMIT = r105;
        ECode r106 = new ECode("EXPIRE_GID_IS_NOT_CURRENT_GID", 106, 1954);
        EXPIRE_GID_IS_NOT_CURRENT_GID = r106;
        ECode r107 = new ECode("SCENE_NO_PERMIT", 107, 1955);
        SCENE_NO_PERMIT = r107;
        ECode r108 = new ECode("SCENE_EXPIRE", 108, 1956);
        SCENE_EXPIRE = r108;
        ECode r109 = new ECode("DERA_IS_NOT_PRIVILEGE", 109, 1957);
        DERA_IS_NOT_PRIVILEGE = r109;
        ECode r110 = new ECode("VIOLATED_RULE_BANNED", 110, 1958);
        VIOLATED_RULE_BANNED = r110;
        ECode r111 = new ECode("GAMBLING_NO_PERMIT", 111, 1959);
        GAMBLING_NO_PERMIT = r111;
        ECode r112 = new ECode("CREATE_FAMILY_APPLY", 112, 1960);
        CREATE_FAMILY_APPLY = r112;
        ECode r113 = new ECode("CREATE_FAMILY_TOGETHER_EXPIRE", 113, 1961);
        CREATE_FAMILY_TOGETHER_EXPIRE = r113;
        ECode r114 = new ECode("CREATE_FAMILY_TOGETHER_INVITE_FROZE", 114, 1962);
        CREATE_FAMILY_TOGETHER_INVITE_FROZE = r114;
        ECode r115 = new ECode("CREATE_FAMILY_TOGETHER_INVITE_CANCEL", 115, 1963);
        CREATE_FAMILY_TOGETHER_INVITE_CANCEL = r115;
        ECode r116 = new ECode("CREATE_FAMILY_TOGETHER_INVITE_REPEAT_JOIN", 116, 1964);
        CREATE_FAMILY_TOGETHER_INVITE_REPEAT_JOIN = r116;
        ECode r117 = new ECode("CREATE_FAMILY_TOGETHER_INVITE_COUNT_LIMIT", 117, 1965);
        CREATE_FAMILY_TOGETHER_INVITE_COUNT_LIMIT = r117;
        ECode r118 = new ECode("CREATE_FAMILY_TOGETHER_CREATED", 118, 1966);
        CREATE_FAMILY_TOGETHER_CREATED = r118;
        ECode r119 = new ECode("NOT_VIP_SITDOWN", 119, 1967);
        NOT_VIP_SITDOWN = r119;
        ECode r120 = new ECode("TRACELESS_SENSITIVE", 120, 1968);
        TRACELESS_SENSITIVE = r120;
        ECode r121 = new ECode("JOIN_MIC_BALANCE_BELOW", 121, 1969);
        JOIN_MIC_BALANCE_BELOW = r121;
        ECode r122 = new ECode("JOIN_MIC_PRICE_DIFFERENT", 122, 1970);
        JOIN_MIC_PRICE_DIFFERENT = r122;
        ECode r123 = new ECode("LIVE_FULL", 123, 1971);
        LIVE_FULL = r123;
        ECode r124 = new ECode("FREE_SIT_DOWN_LIMIT", 124, 1972);
        FREE_SIT_DOWN_LIMIT = r124;
        ECode r125 = new ECode("FAMILY_DISBAND_ACCEPTED", 125, 1973);
        FAMILY_DISBAND_ACCEPTED = r125;
        ECode r126 = new ECode("FAMILY_CREATE_FROZE", 126, 1974);
        FAMILY_CREATE_FROZE = r126;
        ECode r127 = new ECode("UNRECOGNIZED", 127, -1);
        UNRECOGNIZED = r127;
        $VALUES = new ECode[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127};
        ADAPTER = ProtoAdapter.newEnumAdapter(ECode.class);
    }

    private ECode(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ECode fromValue(int r1) {
        if (r1 == 0) goto L274;
        if (r1 == 1510) goto L272;
        if (r1 == 1511) goto L270;
        if (r1 == 1701) goto L268;
        if (r1 == 1702) goto L266;
        switch(r1) {
            case 0: goto L274;
            case 1012: goto L264;
            case 1100: goto L262;
            case 1101: goto L260;
            case 1102: goto L258;
            case 1103: goto L256;
            case 1104: goto L254;
            case 1105: goto L252;
            case 1106: goto L250;
            case 1107: goto L248;
            case 1108: goto L246;
            case 1109: goto L244;
            case 1110: goto L242;
            case 1111: goto L240;
            case 1112: goto L238;
            case 1113: goto L236;
            case 1114: goto L234;
            case 1810: goto L232;
            case 1820: goto L230;
            case 1830: goto L228;
            case 1840: goto L226;
            case 1841: goto L224;
            case 1842: goto L222;
            case 1843: goto L220;
            case 1844: goto L218;
            case 1845: goto L216;
            case 1846: goto L214;
            case 1847: goto L212;
            case 1848: goto L210;
            case 1849: goto L208;
            case 1850: goto L206;
            case 1851: goto L204;
            case 1852: goto L202;
            case 1900: goto L200;
            case 1901: goto L198;
            case 1910: goto L196;
            case 1920: goto L194;
            case 1930: goto L192;
            case 1931: goto L190;
            case 1932: goto L188;
            case 1933: goto L186;
            case 1934: goto L184;
            case 1935: goto L182;
            case 1936: goto L180;
            case 1937: goto L178;
            case 1938: goto L176;
            case 1939: goto L174;
            case 1940: goto L172;
            case 1941: goto L170;
            case 1942: goto L168;
            case 1943: goto L166;
            case 1944: goto L164;
            case 1945: goto L162;
            case 1950: goto L160;
            case 1951: goto L158;
            case 1952: goto L156;
            case 1953: goto L154;
            case 1954: goto L152;
            case 1955: goto L150;
            case 1956: goto L148;
            case 1957: goto L146;
            case 1958: goto L144;
            case 1959: goto L142;
            case 1960: goto L140;
            case 1961: goto L138;
            case 1962: goto L136;
            case 1963: goto L134;
            case 1964: goto L132;
            case 1965: goto L130;
            case 1966: goto L128;
            case 1967: goto L126;
            case 1968: goto L124;
            case 1969: goto L122;
            case 1970: goto L120;
            case 1971: goto L118;
            case 1972: goto L116;
            case 1973: goto L114;
            case 1974: goto L112;
            default: goto L12;
        };
    L12:
        switch(r1) {
            case 1000: goto L110;
            case 1001: goto L108;
            case 1002: goto L106;
            case 1003: goto L104;
            case 1004: goto L102;
            default: goto L13;
        };
    L13:
        switch(r1) {
            case 1200: goto L100;
            case 1201: goto L98;
            case 1202: goto L96;
            case 1203: goto L94;
            case 1204: goto L92;
            case 1205: goto L90;
            case 1206: goto L88;
            case 1207: goto L86;
            case 1208: goto L84;
            case 1209: goto L82;
            default: goto L14;
        };
    L14:
        switch(r1) {
            case 1300: goto L80;
            case 1301: goto L78;
            case 1302: goto L76;
            case 1303: goto L74;
            case 1304: goto L72;
            case 1305: goto L70;
            case 1306: goto L68;
            case 1307: goto L66;
            case 1308: goto L64;
            case 1309: goto L62;
            case 1310: goto L60;
            default: goto L15;
        };
    L15:
        switch(r1) {
            case 1400: goto L58;
            case 1401: goto L56;
            case 1402: goto L54;
            default: goto L16;
        };
    L16:
        switch(r1) {
            case 1500: goto L52;
            case 1501: goto L50;
            case 1502: goto L48;
            case 1503: goto L46;
            case 1504: goto L44;
            case 1505: goto L42;
            case 1506: goto L40;
            case 1507: goto L38;
            case 1508: goto L36;
            default: goto L17;
        };
    L17:
        switch(r1) {
            case 1800: goto L34;
            case 1801: goto L32;
            case 1802: goto L30;
            default: goto L18;
        };
    L18:
        switch(r1) {
            case 1813: goto L28;
            case 1814: goto L26;
            case 1815: goto L24;
            case 1816: goto L22;
            default: goto L20;
        };
    L20:
        return UNRECOGNIZED;
    L22:
        return FAMILY_SET_ROLE_NOT_CONDITION;
    L24:
        return JOIN_FAMILY_FROZE;
    L26:
        return FAMILY_CREATE_NOT_PERMIT;
    L28:
        return FAMILY_JOIN_APPLY_NOT_CONDITION;
    L30:
        return GLOBAL_PLUGIN_NOT_ARROW;
    L32:
        return NOT_SUPPORT_TOP_CHANNEL;
    L34:
        return NOT_SUPPORT_LOAD_PLUGIN;
    L36:
        return PICKME_NOT_QUEUE_SEAT;
    L38:
        return ONLY_FIRST_SEAT;
    L40:
        return ON_OTHER_SEAT;
    L42:
        return OTHER_PEOPLE_ON_SEAT;
    L44:
        return NOT_ON_SEAT;
    L46:
        return ALREADY_ON_SEAT;
    L48:
        return SEAT_FULL;
    L50:
        return SIT_DOWN_BUSY;
    L52:
        return SEAT_LOCKED;
    L54:
        return SENDMSG_GUEST_LIMIT;
    L56:
        return SENDMSG_BANNED;
    L58:
        return SENDMSG_FORBID;
    L60:
        return SEND_VIDEO_FORBID_BY_JOIN_TIME;
    L62:
        return SEND_IMG_FORBID_BY_JOIN_TIME;
    L64:
        return SEND_IMG_FORBID_BY_CREATE_TIME;
    L66:
        return SENSITIVE_WORD_MODIFY_LIMIT;
    L68:
        return OTHER_REJECTED;
    L70:
        return NOT_IN_CHANNEL;
    L72:
        return ALREADY_CHANGED;
    L74:
        return STILL_IN_CHANNEL;
    L76:
        return JOIN_BAN_FOREVER;
    L78:
        return JOIN_NUM_LIMIT;
    L80:
        return ROLE_NUM_LIMIT;
    L82:
        return CHANNEL_MODIFY_CHANNEL_TYPE_LIMIT;
    L84:
        return CHANNEL_MODIFY_CREATE_UID_LIMIT;
    L86:
        return CHANNEL_MOD_NAME_LIMIT;
    L88:
        return CHANNEL_NAME_LIMIT;
    L90:
        return CHANNEL_MODIFY_MONEY_NOT_ALLOWED;
    L92:
        return CHANNEL_CREATE_SENSITIVE_LIMIT;
    L94:
        return CHANNEL_DELTOP_FORBIDDEN;
    L96:
        return CHANNEL_RENAME_LIMIT;
    L98:
        return CHANNEL_NUM_LIMIT;
    L100:
        return SENSITIVE;
    L102:
        return NO_ARROW;
    L104:
        return NO_PERMIT;
    L106:
        return CHANNEL_NOT_EXISTS;
    L108:
        return CHANNEL_BANNED;
    L110:
        return RATELIMIT;
    L112:
        return FAMILY_CREATE_FROZE;
    L114:
        return FAMILY_DISBAND_ACCEPTED;
    L116:
        return FREE_SIT_DOWN_LIMIT;
    L118:
        return LIVE_FULL;
    L120:
        return JOIN_MIC_PRICE_DIFFERENT;
    L122:
        return JOIN_MIC_BALANCE_BELOW;
    L124:
        return TRACELESS_SENSITIVE;
    L126:
        return NOT_VIP_SITDOWN;
    L128:
        return CREATE_FAMILY_TOGETHER_CREATED;
    L130:
        return CREATE_FAMILY_TOGETHER_INVITE_COUNT_LIMIT;
    L132:
        return CREATE_FAMILY_TOGETHER_INVITE_REPEAT_JOIN;
    L134:
        return CREATE_FAMILY_TOGETHER_INVITE_CANCEL;
    L136:
        return CREATE_FAMILY_TOGETHER_INVITE_FROZE;
    L138:
        return CREATE_FAMILY_TOGETHER_EXPIRE;
    L140:
        return CREATE_FAMILY_APPLY;
    L142:
        return GAMBLING_NO_PERMIT;
    L144:
        return VIOLATED_RULE_BANNED;
    L146:
        return DERA_IS_NOT_PRIVILEGE;
    L148:
        return SCENE_EXPIRE;
    L150:
        return SCENE_NO_PERMIT;
    L152:
        return EXPIRE_GID_IS_NOT_CURRENT_GID;
    L154:
        return NO_3D_PARTY_PERMIT;
    L156:
        return BACKGROUND_SEQ_REPEATED;
    L158:
        return DIYPUSH_SEQ_REPEATED;
    L160:
        return ROOMPK_IN_OFFICIAL_COMPETITION;
    L162:
        return PAY_ROOM_RUNNING_NOT_DISBAND;
    L164:
        return PAY_ROOM_RUNNING_NOT_KICK_OFF;
    L166:
        return PAY_ROOM_RUNNING_NOT_CHANGE_PLUGIN;
    L168:
        return FORBID_AGE;
    L170:
        return NOT_ALLOW_CAUSE_BLACK_LIST;
    L172:
        return FAMILY_CALL_INTERVAL_LIMIT;
    L174:
        return FAMILY_CALL_TOATL_LIMIT;
    L176:
        return NO_ARROW_JOIN_MIC_WHEN_PK;
    L178:
        return DIYPUSHLIMIT_RATE;
    L180:
        return JOIN_MIC_ING;
    L182:
        return NO_JOIN_MIC_USER;
    L184:
        return NO_IN_JOIN_MIC_QUEUE;
    L186:
        return WRONG_ANCHOR;
    L188:
        return NO_RADIO_VIDEO;
    L190:
        return NOT_EXIST_INVITE_JOIN_MIC;
    L192:
        return NOT_OPEN_JOIN_MIC;
    L194:
        return DIYPUSHLMIT_BYDAY;
    L196:
        return YOUTUSHARE_URL_INVAIL;
    L198:
        return JOINAPPLY_NOT_SAME_COUNTRY;
    L200:
        return BLACK_LIST_NOT_ALLOW;
    L202:
        return CAN_NOT_ENTER_HIDE_CHANNEL;
    L204:
        return CAN_NOT_USE_OLD_VERSION;
    L206:
        return CAN_NOT_DELETE_MY_SHOW_ROOM;
    L208:
        return MAX_CHANNEL_COUNT_LIMIT;
    L210:
        return CHANNEL_SHOW_HAS_NOT_PERMIT;
    L212:
        return NOT_MY_SHOW_ROOM;
    L214:
        return ALREADY_HAS_A_PARTY_ROOM;
    L216:
        return CHANNEL_HIDE;
    L218:
        return ONLY_ARROW_MEMBER_ENTER;
    L220:
        return CHANNEL_SHOW_NUM_LIMIT;
    L222:
        return CREATE_CHANNEL_CREATE_TIME_LIMIT;
    L224:
        return CREATE_CHANNEL_NUM_LIMIT;
    L226:
        return RELATE_CHANNEL_NUM_LIMIT;
    L228:
        return BACKGROUND_EXIST;
    L230:
        return PAY_LEVEL_HIGH;
    L232:
        return ALREADY_HAS_FAMILY;
    L234:
        return ENTER_LIMIT_POPUP_WINDOW;
    L236:
        return CLIENT_HARDWARE_BAD_PERFORMANCE;
    L238:
        return OWNER_NO_IN_ROOM;
    L240:
        return CHANNEL_DISBAND_RETRY_OTHER;
    L242:
        return CHANNEL_All_DISBAND;
    L244:
        return NOT_MATCH_CHANNEL;
    L246:
        return GAME_START;
    L248:
        return WRONG_STATE;
    L250:
        return NOT_READY;
    L252:
        return PASSWORD_TRY_LIMIT;
    L254:
        return ONLINE_LIMIT;
    L256:
        return KICK_OFF_FROZE;
    L258:
        return PASSWORD_ERROR;
    L260:
        return PRIVATE;
    L262:
        return LOCKED;
    L264:
        return STILL_OTHERS;
    L266:
        return INVITE_MAX_LIMIT;
    L268:
        return INVITE_EXPIRE;
    L270:
        return THEME_EXPIRE;
    L272:
        return QUICK_MATCH_FAIL;
    L274:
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
