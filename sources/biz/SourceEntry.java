package biz;

import com.applovin.mediation.MaxErrorCodes;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public final enum SourceEntry extends Enum<SourceEntry> implements WireEnum {
    private static final /* synthetic */ SourceEntry[] $VALUES = null;
    public static final ProtoAdapter<SourceEntry> ADAPTER = null;
    public static final SourceEntry SE_ACTIVITY = null;
    public static final SourceEntry SE_ACTIVITY_CENTER_GAMBLING = null;
    public static final SourceEntry SE_ADDRESS_BOOK_DISCOVERY = null;
    public static final SourceEntry SE_ADD_NEW_FRIEND = null;
    public static final SourceEntry SE_AGGREGATION_KTV = null;
    public static final SourceEntry SE_AGGREGATION_NEARBY = null;
    public static final SourceEntry SE_AGGREGATION_OPER = null;
    public static final SourceEntry SE_AI_ENTER_ROOM = null;
    public static final SourceEntry SE_ALIYUN_SHOW_EMPTY_KTV = null;
    public static final SourceEntry SE_ALIYUN_SHOW_MATH = null;
    public static final SourceEntry SE_AMONGUS_ENTRY = null;
    public static final SourceEntry SE_APP_LAYER = null;
    public static final SourceEntry SE_AUDIO_ROOM_PK_TOP = null;
    public static final SourceEntry SE_BACK_USER = null;
    public static final SourceEntry SE_BBS_DEEPLINK_QUICKJOIN = null;
    public static final SourceEntry SE_BBS_DISCOVERY_PEOPLE = null;
    public static final SourceEntry SE_BBS_FOLLOW_TAB_TOP = null;
    public static final SourceEntry SE_BBS_IMG_ENTER = null;
    public static final SourceEntry SE_BBS_POST_AVATAR = null;
    public static final SourceEntry SE_BBS_POST_INFO = null;
    public static final SourceEntry SE_BBS_RECOM_POST = null;
    public static final SourceEntry SE_BBS_VIDEO_ENTER = null;
    public static final SourceEntry SE_BUY_DEEPLINK_QUICKJOIN = null;
    public static final SourceEntry SE_CHANGE_ROOM = null;
    public static final SourceEntry SE_CHANNEL_BBS_POST = null;
    public static final SourceEntry SE_CHANNEL_MORE_PAGE = null;
    public static final SourceEntry SE_CHANNEL_NOTICE = null;
    public static final SourceEntry SE_CHANNEL_PARTY = null;
    public static final SourceEntry SE_CHANNEL_SETTING = null;
    public static final SourceEntry SE_CHANNEL_SLIDE = null;
    public static final SourceEntry SE_CHANNEL_STRATEGY_PUSH = null;
    public static final SourceEntry SE_CHAT_LIST = null;
    public static final SourceEntry SE_CHAT_TAB_QUICKJOIN = null;
    public static final SourceEntry SE_CHAT_WITH_ME = null;
    public static final SourceEntry SE_CHCANNEL_ACT_DETAIL = null;
    public static final SourceEntry SE_CHCANNEL_LIST_PAGE = null;
    public static final SourceEntry SE_CREATE_CHANNEL = null;
    public static final SourceEntry SE_DATE_LIST = null;
    public static final SourceEntry SE_DATE_MODULE = null;
    public static final SourceEntry SE_DEEPLINK_RANDOM_EXCELLENT = null;
    public static final SourceEntry SE_DEEPLINK_RECOM = null;
    public static final SourceEntry SE_DERA_DRESS_UP = null;
    public static final SourceEntry SE_DISCOVER_TAB_KTV = null;
    public static final SourceEntry SE_DISCOVER_TAB_PARTY = null;
    public static final SourceEntry SE_ENTER_FROM_NEARBY = null;
    public static final SourceEntry SE_EXIT_RECOMMEND_GOOD_ROOMS = null;
    public static final SourceEntry SE_FAMILY_CALL_MSG = null;
    public static final SourceEntry SE_FAMILY_DETAIL = null;
    public static final SourceEntry SE_FAMILY_LIVING_ROOM_LIST = null;
    public static final SourceEntry SE_FLOAT_RECOM = null;
    public static final SourceEntry SE_FOLLOW = null;
    public static final SourceEntry SE_FRIEND_BROADCAST = null;
    public static final SourceEntry SE_FRIEND_RECOMMEND = null;
    public static final SourceEntry SE_FRIEND_SQUARE = null;
    public static final SourceEntry SE_FULL_SEAT_RAND_MATCH = null;
    public static final SourceEntry SE_FULL_SERVER_PUSH = null;
    public static final SourceEntry SE_GAME_END_RECOM = null;
    public static final SourceEntry SE_GAME_EXIT_POPUP_NEW_USER = null;
    public static final SourceEntry SE_GAME_EXIT_POPUP_OLD_USER = null;
    public static final SourceEntry SE_GAME_GROUP = null;
    public static final SourceEntry SE_GAME_GUIDE = null;
    public static final SourceEntry SE_GAME_LIST = null;
    public static final SourceEntry SE_GAME_MY_CHANNEL = null;
    public static final SourceEntry SE_GAME_OVER_GUIDE = null;
    public static final SourceEntry SE_GAME_POP_PRESS = null;
    public static final SourceEntry SE_GAME_RAND = null;
    public static final SourceEntry SE_GAME_RECOMMEND_LIST = null;
    public static final SourceEntry SE_GAME_ROOM_AUTO_CREATE = null;
    public static final SourceEntry SE_GAME_UP_AGGREGATED_CARD = null;
    public static final SourceEntry SE_GAME_UP_DL_POPUP = null;
    public static final SourceEntry SE_GAME_UP_HOME_BOTTOM_GUIDE = null;
    public static final SourceEntry SE_GAME_UP_LIST = null;
    public static final SourceEntry SE_GAME_UP_PARTY_LIST_CARD = null;
    public static final SourceEntry SE_GAME_UP_RECOM_TOP = null;
    public static final SourceEntry SE_GAME_UP_REMIND = null;
    public static final SourceEntry SE_GAME_UP_TEAM = null;
    public static final SourceEntry SE_GANG_UP = null;
    public static final SourceEntry SE_GENERAL_MATCH = null;
    public static final SourceEntry SE_H5 = null;
    public static final SourceEntry SE_H5_POPUP = null;
    public static final SourceEntry SE_HISTORY = null;
    public static final SourceEntry SE_HOMEPAGE_FAMILY_LIST = null;
    public static final SourceEntry SE_HOMEPAGE_ROOM_TYPE_LIST = null;
    public static final SourceEntry SE_HOME_CHAT = null;
    public static final SourceEntry SE_HOME_FRIEND_ROOM = null;
    public static final SourceEntry SE_HOME_GAME = null;
    public static final SourceEntry SE_HOME_LIVE = null;
    public static final SourceEntry SE_HOME_ROOM = null;
    public static final SourceEntry SE_ICON = null;
    public static final SourceEntry SE_IM = null;
    public static final SourceEntry SE_IM_CHAT = null;
    public static final SourceEntry SE_IM_DISCOVERY_PAGE = null;
    public static final SourceEntry SE_IM_LIST = null;
    public static final SourceEntry SE_IM_PAGE_CHANNEL_DESC_POPUP = null;
    public static final SourceEntry SE_IM_PAGE_RECOMMEND = null;
    public static final SourceEntry SE_IM_PLUS = null;
    public static final SourceEntry SE_IM_RECOMMEND_HOT = null;
    public static final SourceEntry SE_IM_RECOM_CHANNEL = null;
    public static final SourceEntry SE_IM_SHARE_CLICK = null;
    public static final SourceEntry SE_KTV_LIST = null;
    public static final SourceEntry SE_LOW_ACT_DAY_TWO_TOAST = null;
    public static final SourceEntry SE_LOW_ACT_GUIDE_ROOM = null;
    public static final SourceEntry SE_LOW_ACT_PUSH_GIFT_GUIDE = null;
    public static final SourceEntry SE_LOW_ACT_PUSH_GUIDE = null;
    public static final SourceEntry SE_LUDO_GAME = null;
    public static final SourceEntry SE_MAIN_LISTEN_TOGETHER = null;
    public static final SourceEntry SE_MATCH_ONE_KEY_MIC = null;
    public static final SourceEntry SE_ME_RECOMMEND_LIST = null;
    public static final SourceEntry SE_MULTIVIDEO_MATCH = null;
    public static final SourceEntry SE_MULTIVIDEO_PREVIEW_PAGE = null;
    public static final SourceEntry SE_MULTI_VIDEO_GENERAL_ROOM_CHANGE = null;
    public static final SourceEntry SE_MULTI_VIDEO_LIST = null;
    public static final SourceEntry SE_MULTI_VIDEO_MAIN_PAGE = null;
    public static final SourceEntry SE_MULTI_VIDEO_TAB_MODULE = null;
    public static final SourceEntry SE_MULTI_VIDEO_TAB_QUICK_JOIN = null;
    public static final SourceEntry SE_MY_CHANNEL_POST = null;
    public static final SourceEntry SE_MY_JOIN_CHANNEL = null;
    public static final SourceEntry SE_MY_JOIN_CHANNEL_NEW = null;
    public static final SourceEntry SE_NEWBIE_QUICK_JOIN_MODULE = null;
    public static final SourceEntry SE_NEW_USER_GUIDE = null;
    public static final SourceEntry SE_NEW_USER_MATCH = null;
    public static final SourceEntry SE_NEW_USER_PUSH_ROOM = null;
    public static final SourceEntry SE_NT_BANNER = null;
    public static final SourceEntry SE_NT_HOME_PAGE = null;
    public static final SourceEntry SE_NT_OTHER = null;
    public static final SourceEntry SE_NT_SEARCH = null;
    public static final SourceEntry SE_NT_USER_CARD = null;
    public static final SourceEntry SE_OFFICIAL_RECOMMEND = null;
    public static final SourceEntry SE_OTHER_TAB = null;
    public static final SourceEntry SE_PARTYMASTER = null;
    public static final SourceEntry SE_PARTY_BACK_TO_CHANNEL = null;
    public static final SourceEntry SE_PARTY_GAME = null;
    public static final SourceEntry SE_PARTY_GAME_PAGE_LIST = null;
    public static final SourceEntry SE_PARTY_GAME_QUICK_JOIN = null;
    public static final SourceEntry SE_PARTY_LUDO_JUMP_JOIN = null;
    public static final SourceEntry SE_PARTY_SECOND_PAGE = null;
    public static final SourceEntry SE_PARTY_SHOWING = null;
    public static final SourceEntry SE_PK_ENTRY = null;
    public static final SourceEntry SE_PLATFORM_FIND_GAME = null;
    public static final SourceEntry SE_PLAY_WITH_FRIENDS = null;
    public static final SourceEntry SE_PROFILE_MY_CHANNEL = null;
    public static final SourceEntry SE_PROFILE_OTHER_CHANNEL = null;
    public static final SourceEntry SE_PUSH = null;
    public static final SourceEntry SE_PUSH_PLATFORM = null;
    public static final SourceEntry SE_QUICK_JOIN = null;
    public static final SourceEntry SE_QUICK_JOIN_QUIT_BUTTON = null;
    public static final SourceEntry SE_RADIO_LIVE_END_RECOMMEND = null;
    public static final SourceEntry SE_RADIO_STATION = null;
    public static final SourceEntry SE_RADIO_TAB = null;
    public static final SourceEntry SE_RANDOM_POPUP = null;
    public static final SourceEntry SE_RECENT_PLAY_TO_RADIO = null;
    public static final SourceEntry SE_RESUME_FROM_TEXT_GROUP = null;
    public static final SourceEntry SE_RETURN_FROM_GAME = null;
    public static final SourceEntry SE_ROOM_LIST = null;
    public static final SourceEntry SE_SAME_CITY_MODULE = null;
    public static final SourceEntry SE_SCREEN_SHARE = null;
    public static final SourceEntry SE_SEARCH_PAGE = null;
    public static final SourceEntry SE_SEARCH_RECOMMEND = null;
    public static final SourceEntry SE_SEARCH_RESULT_CHANNEL = null;
    public static final SourceEntry SE_SEARCH_RESULT_USER = null;
    public static final SourceEntry SE_SECRET_CALL_FIRST_MATCH = null;
    public static final SourceEntry SE_SECRET_CALL_NO_MATCH = null;
    public static final SourceEntry SE_SECRET_CALL_SECOND_MATCH = null;
    public static final SourceEntry SE_SHARE = null;
    public static final SourceEntry SE_SHARE_BBS = null;
    public static final SourceEntry SE_SHARE_ENTRY = null;
    public static final SourceEntry SE_SIDE_LIST_RECOM = null;
    public static final SourceEntry SE_SINGLE_SONG_PAGE = null;
    public static final SourceEntry SE_SING_MODULE = null;
    public static final SourceEntry SE_SPECIFIC_TYPE_CHANNEL_DDL = null;
    public static final SourceEntry SE_STEP_UINFO = null;
    public static final SourceEntry SE_SUB_CHANNEL_BUTTON = null;
    public static final SourceEntry SE_SUB_CHANNEL_PAGE = null;
    public static final SourceEntry SE_SUB_GROUP = null;
    public static final SourceEntry SE_TAB_GAME = null;
    public static final SourceEntry SE_TAB_MY_CHANNEL = null;
    public static final SourceEntry SE_TAB_RECOMMEND = null;
    public static final SourceEntry SE_TAB_TOPIC_SQUARE = null;
    public static final SourceEntry SE_TAG_DETAIL = null;
    public static final SourceEntry SE_TEAM_UP_DDL = null;
    public static final SourceEntry SE_TODAY = null;
    public static final SourceEntry SE_UINFO = null;
    public static final SourceEntry SE_VOICE_ROOM_FAMILY_CHANNEL_GIFT_MSG = null;
    public static final SourceEntry SE_VOICE_ROOM_FAMILY_CHANNEL_TICKET_MSG = null;
    public static final SourceEntry SOURCE_ENTRY_NONE = null;
    public static final SourceEntry UNRECOGNIZED = null;
    private final int value;

    static {
        SourceEntry r0 = new SourceEntry("SOURCE_ENTRY_NONE", 0, 0);
        SOURCE_ENTRY_NONE = r0;
        SourceEntry r1 = new SourceEntry("SE_HOME_ROOM", 1, 1);
        SE_HOME_ROOM = r1;
        SourceEntry r3 = new SourceEntry("SE_HOME_GAME", 2, 2);
        SE_HOME_GAME = r3;
        SourceEntry r5 = new SourceEntry("SE_ROOM_LIST", 3, 3);
        SE_ROOM_LIST = r5;
        SourceEntry r7 = new SourceEntry("SE_GAME_LIST", 4, 4);
        SE_GAME_LIST = r7;
        SourceEntry r9 = new SourceEntry("SE_GAME_RAND", 5, 5);
        SE_GAME_RAND = r9;
        SourceEntry r11 = new SourceEntry("SE_IM", 6, 6);
        SE_IM = r11;
        SourceEntry r13 = new SourceEntry("SE_SHARE", 7, 7);
        SE_SHARE = r13;
        SourceEntry r15 = new SourceEntry("SE_UINFO", 8, 8);
        SE_UINFO = r15;
        SourceEntry r14 = new SourceEntry("SE_HISTORY", 9, 9);
        SE_HISTORY = r14;
        SourceEntry r12 = new SourceEntry("SE_ICON", 10, 10);
        SE_ICON = r12;
        SourceEntry r10 = new SourceEntry("SE_FOLLOW", 11, 11);
        SE_FOLLOW = r10;
        SourceEntry r8 = new SourceEntry("SE_QUICK_JOIN", 12, 12);
        SE_QUICK_JOIN = r8;
        SourceEntry r6 = new SourceEntry("SE_STEP_UINFO", 13, 13);
        SE_STEP_UINFO = r6;
        SourceEntry r4 = new SourceEntry("SE_PUSH", 14, 14);
        SE_PUSH = r4;
        SourceEntry r2 = new SourceEntry("SE_AGGREGATION_NEARBY", 15, 15);
        SE_AGGREGATION_NEARBY = r2;
        SourceEntry r16 = new SourceEntry("SE_AGGREGATION_KTV", 16, 16);
        SE_AGGREGATION_KTV = r16;
        SourceEntry r17 = new SourceEntry("SE_AGGREGATION_OPER", 17, 17);
        SE_AGGREGATION_OPER = r17;
        SourceEntry r18 = new SourceEntry("SE_FULL_SERVER_PUSH", 18, 18);
        SE_FULL_SERVER_PUSH = r18;
        SourceEntry r19 = new SourceEntry("SE_SUB_GROUP", 19, 19);
        SE_SUB_GROUP = r19;
        SourceEntry r20 = new SourceEntry("SE_RADIO_STATION", 20, 20);
        SE_RADIO_STATION = r20;
        SourceEntry r21 = new SourceEntry("SE_GANG_UP", 21, 21);
        SE_GANG_UP = r21;
        SourceEntry r22 = new SourceEntry("SE_CHANNEL_NOTICE", 22, 22);
        SE_CHANNEL_NOTICE = r22;
        SourceEntry r23 = new SourceEntry("SE_CREATE_CHANNEL", 23, 23);
        SE_CREATE_CHANNEL = r23;
        SourceEntry r24 = new SourceEntry("SE_CHANNEL_SLIDE", 24, 24);
        SE_CHANNEL_SLIDE = r24;
        SourceEntry r25 = new SourceEntry("SE_SUB_CHANNEL_BUTTON", 25, 25);
        SE_SUB_CHANNEL_BUTTON = r25;
        SourceEntry r26 = new SourceEntry("SE_QUICK_JOIN_QUIT_BUTTON", 26, 26);
        SE_QUICK_JOIN_QUIT_BUTTON = r26;
        SourceEntry r27 = new SourceEntry("SE_MY_JOIN_CHANNEL", 27, 27);
        SE_MY_JOIN_CHANNEL = r27;
        SourceEntry r28 = new SourceEntry("SE_SUB_CHANNEL_PAGE", 28, 28);
        SE_SUB_CHANNEL_PAGE = r28;
        SourceEntry r29 = new SourceEntry("SE_RETURN_FROM_GAME", 29, 29);
        SE_RETURN_FROM_GAME = r29;
        SourceEntry r30 = new SourceEntry("SE_SEARCH_RESULT_CHANNEL", 30, 30);
        SE_SEARCH_RESULT_CHANNEL = r30;
        SourceEntry r31 = new SourceEntry("SE_SEARCH_RESULT_USER", 31, 31);
        SE_SEARCH_RESULT_USER = r31;
        SourceEntry r32 = new SourceEntry("SE_TAB_MY_CHANNEL", 32, 32);
        SE_TAB_MY_CHANNEL = r32;
        SourceEntry r33 = new SourceEntry("SE_TAB_RECOMMEND", 33, 33);
        SE_TAB_RECOMMEND = r33;
        SourceEntry r34 = new SourceEntry("SE_TAB_GAME", 34, 34);
        SE_TAB_GAME = r34;
        SourceEntry r35 = new SourceEntry("SE_TAB_TOPIC_SQUARE", 35, 35);
        SE_TAB_TOPIC_SQUARE = r35;
        SourceEntry r36 = new SourceEntry("SE_FRIEND_RECOMMEND", 36, 36);
        SE_FRIEND_RECOMMEND = r36;
        SourceEntry r37 = new SourceEntry("SE_MY_CHANNEL_POST", 37, 37);
        SE_MY_CHANNEL_POST = r37;
        SourceEntry r38 = new SourceEntry("SE_RADIO_TAB", 38, 38);
        SE_RADIO_TAB = r38;
        SourceEntry r39 = new SourceEntry("SE_GAME_GUIDE", 39, 39);
        SE_GAME_GUIDE = r39;
        SourceEntry r40 = new SourceEntry("SE_APP_LAYER", 40, 40);
        SE_APP_LAYER = r40;
        SourceEntry r41 = new SourceEntry("SE_BBS_POST_AVATAR", 41, 41);
        SE_BBS_POST_AVATAR = r41;
        SourceEntry r42 = new SourceEntry("SE_OTHER_TAB", 42, 42);
        SE_OTHER_TAB = r42;
        SourceEntry r43 = new SourceEntry("SE_SEARCH_RECOMMEND", 43, 43);
        SE_SEARCH_RECOMMEND = r43;
        SourceEntry r44 = new SourceEntry("SE_NEW_USER_GUIDE", 44, 44);
        SE_NEW_USER_GUIDE = r44;
        SourceEntry r45 = new SourceEntry("SE_CHANNEL_PARTY", 45, 45);
        SE_CHANNEL_PARTY = r45;
        SourceEntry r46 = new SourceEntry("SE_NEW_USER_MATCH", 46, 46);
        SE_NEW_USER_MATCH = r46;
        SourceEntry r47 = new SourceEntry("SE_PARTY_BACK_TO_CHANNEL", 47, 47);
        SE_PARTY_BACK_TO_CHANNEL = r47;
        SourceEntry r48 = new SourceEntry("SE_OFFICIAL_RECOMMEND", 48, 48);
        SE_OFFICIAL_RECOMMEND = r48;
        SourceEntry r49 = new SourceEntry("SE_RANDOM_POPUP", 49, 49);
        SE_RANDOM_POPUP = r49;
        SourceEntry r50 = new SourceEntry("SE_IM_RECOM_CHANNEL", 50, 50);
        SE_IM_RECOM_CHANNEL = r50;
        SourceEntry r51 = new SourceEntry("SE_CHANNEL_STRATEGY_PUSH", 51, 51);
        SE_CHANNEL_STRATEGY_PUSH = r51;
        SourceEntry r52 = new SourceEntry("SE_PARTYMASTER", 52, 52);
        SE_PARTYMASTER = r52;
        SourceEntry r53 = new SourceEntry("SE_BACK_USER", 53, 53);
        SE_BACK_USER = r53;
        SourceEntry r54 = new SourceEntry("SE_PROFILE_MY_CHANNEL", 54, 54);
        SE_PROFILE_MY_CHANNEL = r54;
        SourceEntry r55 = new SourceEntry("SE_PROFILE_OTHER_CHANNEL", 55, 55);
        SE_PROFILE_OTHER_CHANNEL = r55;
        SourceEntry r56 = new SourceEntry("SE_SCREEN_SHARE", 56, 56);
        SE_SCREEN_SHARE = r56;
        SourceEntry r57 = new SourceEntry("SE_CHANNEL_SETTING", 57, 57);
        SE_CHANNEL_SETTING = r57;
        SourceEntry r58 = new SourceEntry("SE_CHANNEL_MORE_PAGE", 58, 58);
        SE_CHANNEL_MORE_PAGE = r58;
        SourceEntry r59 = new SourceEntry("SE_SEARCH_PAGE", 59, 59);
        SE_SEARCH_PAGE = r59;
        SourceEntry r60 = new SourceEntry("SE_SAME_CITY_MODULE", 60, 60);
        SE_SAME_CITY_MODULE = r60;
        SourceEntry r61 = new SourceEntry("SE_SIDE_LIST_RECOM", 61, 61);
        SE_SIDE_LIST_RECOM = r61;
        SourceEntry r62 = new SourceEntry("SE_GAME_GROUP", 62, 62);
        SE_GAME_GROUP = r62;
        SourceEntry r63 = new SourceEntry("SE_H5", 63, 63);
        SE_H5 = r63;
        SourceEntry r64 = new SourceEntry("SE_PARTY_SECOND_PAGE", 64, 64);
        SE_PARTY_SECOND_PAGE = r64;
        SourceEntry r65 = new SourceEntry("SE_SINGLE_SONG_PAGE", 65, 65);
        SE_SINGLE_SONG_PAGE = r65;
        SourceEntry r66 = new SourceEntry("SE_GENERAL_MATCH", 66, 66);
        SE_GENERAL_MATCH = r66;
        SourceEntry r67 = new SourceEntry("SE_MULTI_VIDEO_MAIN_PAGE", 67, 67);
        SE_MULTI_VIDEO_MAIN_PAGE = r67;
        SourceEntry r68 = new SourceEntry("SE_MULTI_VIDEO_LIST", 68, 68);
        SE_MULTI_VIDEO_LIST = r68;
        SourceEntry r69 = new SourceEntry("SE_MY_JOIN_CHANNEL_NEW", 69, 69);
        SE_MY_JOIN_CHANNEL_NEW = r69;
        SourceEntry r70 = new SourceEntry("SE_BUY_DEEPLINK_QUICKJOIN", 70, 70);
        SE_BUY_DEEPLINK_QUICKJOIN = r70;
        SourceEntry r71 = new SourceEntry("SE_BBS_DEEPLINK_QUICKJOIN", 71, 71);
        SE_BBS_DEEPLINK_QUICKJOIN = r71;
        SourceEntry r72 = new SourceEntry("SE_IM_DISCOVERY_PAGE", 72, 72);
        SE_IM_DISCOVERY_PAGE = r72;
        SourceEntry r73 = new SourceEntry("SE_BBS_FOLLOW_TAB_TOP", 73, 73);
        SE_BBS_FOLLOW_TAB_TOP = r73;
        SourceEntry r74 = new SourceEntry("SE_BBS_POST_INFO", 74, 74);
        SE_BBS_POST_INFO = r74;
        SourceEntry r75 = new SourceEntry("SE_RADIO_LIVE_END_RECOMMEND", 75, 75);
        SE_RADIO_LIVE_END_RECOMMEND = r75;
        SourceEntry r76 = new SourceEntry("SE_FAMILY_LIVING_ROOM_LIST", 76, 101);
        SE_FAMILY_LIVING_ROOM_LIST = r76;
        SourceEntry r77 = new SourceEntry("SE_VOICE_ROOM_FAMILY_CHANNEL_TICKET_MSG", 77, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        SE_VOICE_ROOM_FAMILY_CHANNEL_TICKET_MSG = r77;
        SourceEntry r78 = new SourceEntry("SE_VOICE_ROOM_FAMILY_CHANNEL_GIFT_MSG", 78, 103);
        SE_VOICE_ROOM_FAMILY_CHANNEL_GIFT_MSG = r78;
        SourceEntry r79 = new SourceEntry("SE_RESUME_FROM_TEXT_GROUP", 79, LocationRequest.PRIORITY_LOW_POWER);
        SE_RESUME_FROM_TEXT_GROUP = r79;
        SourceEntry r80 = new SourceEntry("SE_ENTER_FROM_NEARBY", 80, LocationRequest.PRIORITY_NO_POWER);
        SE_ENTER_FROM_NEARBY = r80;
        SourceEntry r81 = new SourceEntry("SE_CHAT_TAB_QUICKJOIN", 81, 106);
        SE_CHAT_TAB_QUICKJOIN = r81;
        SourceEntry r82 = new SourceEntry("SE_MULTIVIDEO_PREVIEW_PAGE", 82, 107);
        SE_MULTIVIDEO_PREVIEW_PAGE = r82;
        SourceEntry r83 = new SourceEntry("SE_IM_PLUS", 83, 108);
        SE_IM_PLUS = r83;
        SourceEntry r84 = new SourceEntry("SE_ADDRESS_BOOK_DISCOVERY", 84, 109);
        SE_ADDRESS_BOOK_DISCOVERY = r84;
        SourceEntry r85 = new SourceEntry("SE_IM_RECOMMEND_HOT", 85, 110);
        SE_IM_RECOMMEND_HOT = r85;
        SourceEntry r86 = new SourceEntry("SE_PLATFORM_FIND_GAME", 86, 111);
        SE_PLATFORM_FIND_GAME = r86;
        SourceEntry r87 = new SourceEntry("SE_MULTI_VIDEO_TAB_MODULE", 87, 112);
        SE_MULTI_VIDEO_TAB_MODULE = r87;
        SourceEntry r88 = new SourceEntry("SE_MULTI_VIDEO_TAB_QUICK_JOIN", 88, 113);
        SE_MULTI_VIDEO_TAB_QUICK_JOIN = r88;
        SourceEntry r89 = new SourceEntry("SE_MULTI_VIDEO_GENERAL_ROOM_CHANGE", 89, 114);
        SE_MULTI_VIDEO_GENERAL_ROOM_CHANGE = r89;
        SourceEntry r90 = new SourceEntry("SE_LUDO_GAME", 90, 115);
        SE_LUDO_GAME = r90;
        SourceEntry r91 = new SourceEntry("SE_TAG_DETAIL", 91, 116);
        SE_TAG_DETAIL = r91;
        SourceEntry r92 = new SourceEntry("SE_GAME_MY_CHANNEL", 92, 117);
        SE_GAME_MY_CHANNEL = r92;
        SourceEntry r93 = new SourceEntry("SE_GAME_RECOMMEND_LIST", 93, 118);
        SE_GAME_RECOMMEND_LIST = r93;
        SourceEntry r94 = new SourceEntry("SE_BBS_DISCOVERY_PEOPLE", 94, 119);
        SE_BBS_DISCOVERY_PEOPLE = r94;
        SourceEntry r95 = new SourceEntry("SE_NEW_USER_PUSH_ROOM", 95, 120);
        SE_NEW_USER_PUSH_ROOM = r95;
        SourceEntry r96 = new SourceEntry("SE_LOW_ACT_GUIDE_ROOM", 96, 121);
        SE_LOW_ACT_GUIDE_ROOM = r96;
        SourceEntry r97 = new SourceEntry("SE_LOW_ACT_PUSH_GUIDE", 97, 122);
        SE_LOW_ACT_PUSH_GUIDE = r97;
        SourceEntry r98 = new SourceEntry("SE_LOW_ACT_PUSH_GIFT_GUIDE", 98, 123);
        SE_LOW_ACT_PUSH_GIFT_GUIDE = r98;
        SourceEntry r99 = new SourceEntry("SE_NEWBIE_QUICK_JOIN_MODULE", 99, 124);
        SE_NEWBIE_QUICK_JOIN_MODULE = r99;
        SourceEntry r100 = new SourceEntry("SE_SECRET_CALL_FIRST_MATCH", 100, 125);
        SE_SECRET_CALL_FIRST_MATCH = r100;
        SourceEntry r101 = new SourceEntry("SE_SECRET_CALL_SECOND_MATCH", 101, 126);
        SE_SECRET_CALL_SECOND_MATCH = r101;
        SourceEntry r102 = new SourceEntry("SE_LOW_ACT_DAY_TWO_TOAST", LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 127);
        SE_LOW_ACT_DAY_TWO_TOAST = r102;
        SourceEntry r103 = new SourceEntry("SE_AI_ENTER_ROOM", 103, TJ.FLAG_FORCESSE3);
        SE_AI_ENTER_ROOM = r103;
        SourceEntry r104 = new SourceEntry("SE_SECRET_CALL_NO_MATCH", LocationRequest.PRIORITY_LOW_POWER, 129);
        SE_SECRET_CALL_NO_MATCH = r104;
        SourceEntry r105 = new SourceEntry("SE_FAMILY_CALL_MSG", LocationRequest.PRIORITY_NO_POWER, 130);
        SE_FAMILY_CALL_MSG = r105;
        SourceEntry r106 = new SourceEntry("SE_CHAT_LIST", 106, 131);
        SE_CHAT_LIST = r106;
        SourceEntry r107 = new SourceEntry("SE_DATE_LIST", 107, 132);
        SE_DATE_LIST = r107;
        SourceEntry r108 = new SourceEntry("SE_KTV_LIST", 108, 133);
        SE_KTV_LIST = r108;
        SourceEntry r109 = new SourceEntry("SE_FRIEND_SQUARE", 109, 134);
        SE_FRIEND_SQUARE = r109;
        SourceEntry r110 = new SourceEntry("SE_CHAT_WITH_ME", 110, 135);
        SE_CHAT_WITH_ME = r110;
        SourceEntry r111 = new SourceEntry("SE_MULTIVIDEO_MATCH", 111, 136);
        SE_MULTIVIDEO_MATCH = r111;
        SourceEntry r112 = new SourceEntry("SE_DATE_MODULE", 112, 137);
        SE_DATE_MODULE = r112;
        SourceEntry r113 = new SourceEntry("SE_SING_MODULE", 113, 138);
        SE_SING_MODULE = r113;
        SourceEntry r114 = new SourceEntry("SE_ADD_NEW_FRIEND", 114, 139);
        SE_ADD_NEW_FRIEND = r114;
        SourceEntry r115 = new SourceEntry("SE_MAIN_LISTEN_TOGETHER", 115, 140);
        SE_MAIN_LISTEN_TOGETHER = r115;
        SourceEntry r116 = new SourceEntry("SE_GAME_OVER_GUIDE", 116, 141);
        SE_GAME_OVER_GUIDE = r116;
        SourceEntry r117 = new SourceEntry("SE_AUDIO_ROOM_PK_TOP", 117, 142);
        SE_AUDIO_ROOM_PK_TOP = r117;
        SourceEntry r118 = new SourceEntry("SE_PUSH_PLATFORM", 118, 143);
        SE_PUSH_PLATFORM = r118;
        SourceEntry r119 = new SourceEntry("SE_EXIT_RECOMMEND_GOOD_ROOMS", 119, 144);
        SE_EXIT_RECOMMEND_GOOD_ROOMS = r119;
        SourceEntry r120 = new SourceEntry("SE_IM_LIST", 120, 145);
        SE_IM_LIST = r120;
        SourceEntry r121 = new SourceEntry("SE_H5_POPUP", 121, 146);
        SE_H5_POPUP = r121;
        SourceEntry r122 = new SourceEntry("SE_FAMILY_DETAIL", 122, 147);
        SE_FAMILY_DETAIL = r122;
        SourceEntry r123 = new SourceEntry("SE_HOMEPAGE_FAMILY_LIST", 123, 148);
        SE_HOMEPAGE_FAMILY_LIST = r123;
        SourceEntry r124 = new SourceEntry("SE_FRIEND_BROADCAST", 124, 149);
        SE_FRIEND_BROADCAST = r124;
        SourceEntry r125 = new SourceEntry("SE_GAME_EXIT_POPUP_NEW_USER", 125, 150);
        SE_GAME_EXIT_POPUP_NEW_USER = r125;
        SourceEntry r126 = new SourceEntry("SE_GAME_EXIT_POPUP_OLD_USER", 126, 151);
        SE_GAME_EXIT_POPUP_OLD_USER = r126;
        SourceEntry r127 = new SourceEntry("SE_SHARE_ENTRY", 127, 152);
        SE_SHARE_ENTRY = r127;
        SourceEntry r128 = new SourceEntry("SE_ACTIVITY", TJ.FLAG_FORCESSE3, 153);
        SE_ACTIVITY = r128;
        SourceEntry r129 = new SourceEntry("SE_IM_SHARE_CLICK", 129, 154);
        SE_IM_SHARE_CLICK = r129;
        SourceEntry r130 = new SourceEntry("SE_FLOAT_RECOM", 130, 155);
        SE_FLOAT_RECOM = r130;
        SourceEntry r131 = new SourceEntry("SE_PK_ENTRY", 131, 156);
        SE_PK_ENTRY = r131;
        SourceEntry r132 = new SourceEntry("SE_AMONGUS_ENTRY", 132, 157);
        SE_AMONGUS_ENTRY = r132;
        SourceEntry r133 = new SourceEntry("SE_RECENT_PLAY_TO_RADIO", 133, 158);
        SE_RECENT_PLAY_TO_RADIO = r133;
        SourceEntry r134 = new SourceEntry("SE_HOME_FRIEND_ROOM", 134, 159);
        SE_HOME_FRIEND_ROOM = r134;
        SourceEntry r135 = new SourceEntry("SE_PARTY_GAME", 135, 160);
        SE_PARTY_GAME = r135;
        SourceEntry r136 = new SourceEntry("SE_PARTY_GAME_PAGE_LIST", 136, 161);
        SE_PARTY_GAME_PAGE_LIST = r136;
        SourceEntry r137 = new SourceEntry("SE_HOMEPAGE_ROOM_TYPE_LIST", 137, 162);
        SE_HOMEPAGE_ROOM_TYPE_LIST = r137;
        SourceEntry r138 = new SourceEntry("SE_CHANGE_ROOM", 138, 163);
        SE_CHANGE_ROOM = r138;
        SourceEntry r139 = new SourceEntry("SE_HOME_LIVE", 139, 164);
        SE_HOME_LIVE = r139;
        SourceEntry r140 = new SourceEntry("SE_HOME_CHAT", 140, 165);
        SE_HOME_CHAT = r140;
        SourceEntry r141 = new SourceEntry("SE_TODAY", 141, 166);
        SE_TODAY = r141;
        SourceEntry r142 = new SourceEntry("SE_CHANNEL_BBS_POST", 142, 167);
        SE_CHANNEL_BBS_POST = r142;
        SourceEntry r143 = new SourceEntry("SE_BBS_IMG_ENTER", 143, 168);
        SE_BBS_IMG_ENTER = r143;
        SourceEntry r144 = new SourceEntry("SE_BBS_VIDEO_ENTER", 144, 169);
        SE_BBS_VIDEO_ENTER = r144;
        SourceEntry r145 = new SourceEntry("SE_NT_HOME_PAGE", 145, 170);
        SE_NT_HOME_PAGE = r145;
        SourceEntry r146 = new SourceEntry("SE_NT_USER_CARD", 146, 171);
        SE_NT_USER_CARD = r146;
        SourceEntry r147 = new SourceEntry("SE_NT_SEARCH", 147, 172);
        SE_NT_SEARCH = r147;
        SourceEntry r148 = new SourceEntry("SE_TEAM_UP_DDL", 148, 173);
        SE_TEAM_UP_DDL = r148;
        SourceEntry r149 = new SourceEntry("SE_SPECIFIC_TYPE_CHANNEL_DDL", 149, 174);
        SE_SPECIFIC_TYPE_CHANNEL_DDL = r149;
        SourceEntry r150 = new SourceEntry("SE_NT_BANNER", 150, 175);
        SE_NT_BANNER = r150;
        SourceEntry r151 = new SourceEntry("SE_NT_OTHER", 151, 176);
        SE_NT_OTHER = r151;
        SourceEntry r152 = new SourceEntry("SE_PLAY_WITH_FRIENDS", 152, 177);
        SE_PLAY_WITH_FRIENDS = r152;
        SourceEntry r153 = new SourceEntry("SE_IM_CHAT", 153, 178);
        SE_IM_CHAT = r153;
        SourceEntry r154 = new SourceEntry("SE_PARTY_GAME_QUICK_JOIN", 154, 179);
        SE_PARTY_GAME_QUICK_JOIN = r154;
        SourceEntry r155 = new SourceEntry("SE_PARTY_LUDO_JUMP_JOIN", 155, 180);
        SE_PARTY_LUDO_JUMP_JOIN = r155;
        SourceEntry r156 = new SourceEntry("SE_GAME_UP_LIST", 156, 181);
        SE_GAME_UP_LIST = r156;
        SourceEntry r157 = new SourceEntry("SE_GAME_UP_RECOM_TOP", 157, 182);
        SE_GAME_UP_RECOM_TOP = r157;
        SourceEntry r158 = new SourceEntry("SE_GAME_UP_DL_POPUP", 158, 183);
        SE_GAME_UP_DL_POPUP = r158;
        SourceEntry r159 = new SourceEntry("SE_CHCANNEL_ACT_DETAIL", 159, 184);
        SE_CHCANNEL_ACT_DETAIL = r159;
        SourceEntry r160 = new SourceEntry("SE_CHCANNEL_LIST_PAGE", 160, 185);
        SE_CHCANNEL_LIST_PAGE = r160;
        SourceEntry r161 = new SourceEntry("SE_BBS_RECOM_POST", 161, 186);
        SE_BBS_RECOM_POST = r161;
        SourceEntry r162 = new SourceEntry("SE_DEEPLINK_RECOM", 162, 187);
        SE_DEEPLINK_RECOM = r162;
        SourceEntry r163 = new SourceEntry("SE_SHARE_BBS", 163, 188);
        SE_SHARE_BBS = r163;
        SourceEntry r164 = new SourceEntry("SE_GAME_END_RECOM", 164, 189);
        SE_GAME_END_RECOM = r164;
        SourceEntry r165 = new SourceEntry("SE_GAME_POP_PRESS", 165, 190);
        SE_GAME_POP_PRESS = r165;
        SourceEntry r166 = new SourceEntry("SE_GAME_ROOM_AUTO_CREATE", 166, 191);
        SE_GAME_ROOM_AUTO_CREATE = r166;
        SourceEntry r167 = new SourceEntry("SE_GAME_UP_TEAM", 167, 192);
        SE_GAME_UP_TEAM = r167;
        SourceEntry r168 = new SourceEntry("SE_GAME_UP_AGGREGATED_CARD", 168, 193);
        SE_GAME_UP_AGGREGATED_CARD = r168;
        SourceEntry r169 = new SourceEntry("SE_GAME_UP_PARTY_LIST_CARD", 169, 194);
        SE_GAME_UP_PARTY_LIST_CARD = r169;
        SourceEntry r170 = new SourceEntry("SE_GAME_UP_REMIND", 170, 195);
        SE_GAME_UP_REMIND = r170;
        SourceEntry r171 = new SourceEntry("SE_MATCH_ONE_KEY_MIC", 171, 196);
        SE_MATCH_ONE_KEY_MIC = r171;
        SourceEntry r172 = new SourceEntry("SE_PARTY_SHOWING", 172, 197);
        SE_PARTY_SHOWING = r172;
        SourceEntry r173 = new SourceEntry("SE_IM_PAGE_CHANNEL_DESC_POPUP", 173, 198);
        SE_IM_PAGE_CHANNEL_DESC_POPUP = r173;
        SourceEntry r174 = new SourceEntry("SE_GAME_UP_HOME_BOTTOM_GUIDE", 174, 199);
        SE_GAME_UP_HOME_BOTTOM_GUIDE = r174;
        SourceEntry r175 = new SourceEntry("SE_ME_RECOMMEND_LIST", 175, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
        SE_ME_RECOMMEND_LIST = r175;
        SourceEntry r176 = new SourceEntry("SE_DISCOVER_TAB_KTV", 176, 201);
        SE_DISCOVER_TAB_KTV = r176;
        SourceEntry r177 = new SourceEntry("SE_DISCOVER_TAB_PARTY", 177, 202);
        SE_DISCOVER_TAB_PARTY = r177;
        SourceEntry r178 = new SourceEntry("SE_DERA_DRESS_UP", 178, 203);
        SE_DERA_DRESS_UP = r178;
        SourceEntry r179 = new SourceEntry("SE_DEEPLINK_RANDOM_EXCELLENT", 179, MaxErrorCodes.NO_FILL);
        SE_DEEPLINK_RANDOM_EXCELLENT = r179;
        SourceEntry r180 = new SourceEntry("SE_FULL_SEAT_RAND_MATCH", 180, 205);
        SE_FULL_SEAT_RAND_MATCH = r180;
        SourceEntry r181 = new SourceEntry("SE_IM_PAGE_RECOMMEND", 181, 206);
        SE_IM_PAGE_RECOMMEND = r181;
        SourceEntry r182 = new SourceEntry("SE_ALIYUN_SHOW_MATH", 182, 207);
        SE_ALIYUN_SHOW_MATH = r182;
        SourceEntry r183 = new SourceEntry("SE_ALIYUN_SHOW_EMPTY_KTV", 183, 208);
        SE_ALIYUN_SHOW_EMPTY_KTV = r183;
        SourceEntry r184 = new SourceEntry("SE_ACTIVITY_CENTER_GAMBLING", 184, 209);
        SE_ACTIVITY_CENTER_GAMBLING = r184;
        SourceEntry r185 = new SourceEntry("UNRECOGNIZED", 185, -1);
        UNRECOGNIZED = r185;
        $VALUES = new SourceEntry[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144, r145, r146, r147, r148, r149, r150, r151, r152, r153, r154, r155, r156, r157, r158, r159, r160, r161, r162, r163, r164, r165, r166, r167, r168, r169, r170, r171, r172, r173, r174, r175, r176, r177, r178, r179, r180, r181, r182, r183, r184, r185};
        ADAPTER = ProtoAdapter.newEnumAdapter(SourceEntry.class);
    }

    private SourceEntry(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static SourceEntry fromValue(int r0) {
        switch(r0) {
            case 0: goto L375;
            case 1: goto L373;
            case 2: goto L371;
            case 3: goto L369;
            case 4: goto L367;
            case 5: goto L365;
            case 6: goto L363;
            case 7: goto L361;
            case 8: goto L359;
            case 9: goto L357;
            case 10: goto L355;
            case 11: goto L353;
            case 12: goto L351;
            case 13: goto L349;
            case 14: goto L347;
            case 15: goto L345;
            case 16: goto L343;
            case 17: goto L341;
            case 18: goto L339;
            case 19: goto L337;
            case 20: goto L335;
            case 21: goto L333;
            case 22: goto L331;
            case 23: goto L329;
            case 24: goto L327;
            case 25: goto L325;
            case 26: goto L323;
            case 27: goto L321;
            case 28: goto L319;
            case 29: goto L317;
            case 30: goto L315;
            case 31: goto L313;
            case 32: goto L311;
            case 33: goto L309;
            case 34: goto L307;
            case 35: goto L305;
            case 36: goto L303;
            case 37: goto L301;
            case 38: goto L299;
            case 39: goto L297;
            case 40: goto L295;
            case 41: goto L293;
            case 42: goto L291;
            case 43: goto L289;
            case 44: goto L287;
            case 45: goto L285;
            case 46: goto L283;
            case 47: goto L281;
            case 48: goto L279;
            case 49: goto L277;
            case 50: goto L275;
            case 51: goto L273;
            case 52: goto L271;
            case 53: goto L269;
            case 54: goto L267;
            case 55: goto L265;
            case 56: goto L263;
            case 57: goto L261;
            case 58: goto L259;
            case 59: goto L257;
            case 60: goto L255;
            case 61: goto L253;
            case 62: goto L251;
            case 63: goto L249;
            case 64: goto L247;
            case 65: goto L245;
            case 66: goto L243;
            case 67: goto L241;
            case 68: goto L239;
            case 69: goto L237;
            case 70: goto L235;
            case 71: goto L233;
            case 72: goto L231;
            case 73: goto L229;
            case 74: goto L227;
            case 75: goto L225;
            default: goto L3;
        };
    L3:
        switch(r0) {
            case 101: goto L223;
            case 102: goto L221;
            case 103: goto L219;
            case 104: goto L217;
            case 105: goto L215;
            case 106: goto L213;
            case 107: goto L211;
            case 108: goto L209;
            case 109: goto L207;
            case 110: goto L205;
            case 111: goto L203;
            case 112: goto L201;
            case 113: goto L199;
            case 114: goto L197;
            case 115: goto L195;
            case 116: goto L193;
            case 117: goto L191;
            case 118: goto L189;
            case 119: goto L187;
            case 120: goto L185;
            case 121: goto L183;
            case 122: goto L181;
            case 123: goto L179;
            case 124: goto L177;
            case 125: goto L175;
            case 126: goto L173;
            case 127: goto L171;
            case 128: goto L169;
            case 129: goto L167;
            case 130: goto L165;
            case 131: goto L163;
            case 132: goto L161;
            case 133: goto L159;
            case 134: goto L157;
            case 135: goto L155;
            case 136: goto L153;
            case 137: goto L151;
            case 138: goto L149;
            case 139: goto L147;
            case 140: goto L145;
            case 141: goto L143;
            case 142: goto L141;
            case 143: goto L139;
            case 144: goto L137;
            case 145: goto L135;
            case 146: goto L133;
            case 147: goto L131;
            case 148: goto L129;
            case 149: goto L127;
            case 150: goto L125;
            case 151: goto L123;
            case 152: goto L121;
            case 153: goto L119;
            case 154: goto L117;
            case 155: goto L115;
            case 156: goto L113;
            case 157: goto L111;
            case 158: goto L109;
            case 159: goto L107;
            case 160: goto L105;
            case 161: goto L103;
            case 162: goto L101;
            case 163: goto L99;
            case 164: goto L97;
            case 165: goto L95;
            case 166: goto L93;
            case 167: goto L91;
            case 168: goto L89;
            case 169: goto L87;
            case 170: goto L85;
            case 171: goto L83;
            case 172: goto L81;
            case 173: goto L79;
            case 174: goto L77;
            case 175: goto L75;
            case 176: goto L73;
            case 177: goto L71;
            case 178: goto L69;
            case 179: goto L67;
            case 180: goto L65;
            case 181: goto L63;
            case 182: goto L61;
            case 183: goto L59;
            case 184: goto L57;
            case 185: goto L55;
            case 186: goto L53;
            case 187: goto L51;
            case 188: goto L49;
            case 189: goto L47;
            case 190: goto L45;
            case 191: goto L43;
            case 192: goto L41;
            case 193: goto L39;
            case 194: goto L37;
            case 195: goto L35;
            case 196: goto L33;
            case 197: goto L31;
            case 198: goto L29;
            case 199: goto L27;
            case 200: goto L25;
            case 201: goto L23;
            case 202: goto L21;
            case 203: goto L19;
            case 204: goto L17;
            case 205: goto L15;
            case 206: goto L13;
            case 207: goto L11;
            case 208: goto L9;
            case 209: goto L7;
            default: goto L5;
        };
    L5:
        return UNRECOGNIZED;
    L7:
        return SE_ACTIVITY_CENTER_GAMBLING;
    L9:
        return SE_ALIYUN_SHOW_EMPTY_KTV;
    L11:
        return SE_ALIYUN_SHOW_MATH;
    L13:
        return SE_IM_PAGE_RECOMMEND;
    L15:
        return SE_FULL_SEAT_RAND_MATCH;
    L17:
        return SE_DEEPLINK_RANDOM_EXCELLENT;
    L19:
        return SE_DERA_DRESS_UP;
    L21:
        return SE_DISCOVER_TAB_PARTY;
    L23:
        return SE_DISCOVER_TAB_KTV;
    L25:
        return SE_ME_RECOMMEND_LIST;
    L27:
        return SE_GAME_UP_HOME_BOTTOM_GUIDE;
    L29:
        return SE_IM_PAGE_CHANNEL_DESC_POPUP;
    L31:
        return SE_PARTY_SHOWING;
    L33:
        return SE_MATCH_ONE_KEY_MIC;
    L35:
        return SE_GAME_UP_REMIND;
    L37:
        return SE_GAME_UP_PARTY_LIST_CARD;
    L39:
        return SE_GAME_UP_AGGREGATED_CARD;
    L41:
        return SE_GAME_UP_TEAM;
    L43:
        return SE_GAME_ROOM_AUTO_CREATE;
    L45:
        return SE_GAME_POP_PRESS;
    L47:
        return SE_GAME_END_RECOM;
    L49:
        return SE_SHARE_BBS;
    L51:
        return SE_DEEPLINK_RECOM;
    L53:
        return SE_BBS_RECOM_POST;
    L55:
        return SE_CHCANNEL_LIST_PAGE;
    L57:
        return SE_CHCANNEL_ACT_DETAIL;
    L59:
        return SE_GAME_UP_DL_POPUP;
    L61:
        return SE_GAME_UP_RECOM_TOP;
    L63:
        return SE_GAME_UP_LIST;
    L65:
        return SE_PARTY_LUDO_JUMP_JOIN;
    L67:
        return SE_PARTY_GAME_QUICK_JOIN;
    L69:
        return SE_IM_CHAT;
    L71:
        return SE_PLAY_WITH_FRIENDS;
    L73:
        return SE_NT_OTHER;
    L75:
        return SE_NT_BANNER;
    L77:
        return SE_SPECIFIC_TYPE_CHANNEL_DDL;
    L79:
        return SE_TEAM_UP_DDL;
    L81:
        return SE_NT_SEARCH;
    L83:
        return SE_NT_USER_CARD;
    L85:
        return SE_NT_HOME_PAGE;
    L87:
        return SE_BBS_VIDEO_ENTER;
    L89:
        return SE_BBS_IMG_ENTER;
    L91:
        return SE_CHANNEL_BBS_POST;
    L93:
        return SE_TODAY;
    L95:
        return SE_HOME_CHAT;
    L97:
        return SE_HOME_LIVE;
    L99:
        return SE_CHANGE_ROOM;
    L101:
        return SE_HOMEPAGE_ROOM_TYPE_LIST;
    L103:
        return SE_PARTY_GAME_PAGE_LIST;
    L105:
        return SE_PARTY_GAME;
    L107:
        return SE_HOME_FRIEND_ROOM;
    L109:
        return SE_RECENT_PLAY_TO_RADIO;
    L111:
        return SE_AMONGUS_ENTRY;
    L113:
        return SE_PK_ENTRY;
    L115:
        return SE_FLOAT_RECOM;
    L117:
        return SE_IM_SHARE_CLICK;
    L119:
        return SE_ACTIVITY;
    L121:
        return SE_SHARE_ENTRY;
    L123:
        return SE_GAME_EXIT_POPUP_OLD_USER;
    L125:
        return SE_GAME_EXIT_POPUP_NEW_USER;
    L127:
        return SE_FRIEND_BROADCAST;
    L129:
        return SE_HOMEPAGE_FAMILY_LIST;
    L131:
        return SE_FAMILY_DETAIL;
    L133:
        return SE_H5_POPUP;
    L135:
        return SE_IM_LIST;
    L137:
        return SE_EXIT_RECOMMEND_GOOD_ROOMS;
    L139:
        return SE_PUSH_PLATFORM;
    L141:
        return SE_AUDIO_ROOM_PK_TOP;
    L143:
        return SE_GAME_OVER_GUIDE;
    L145:
        return SE_MAIN_LISTEN_TOGETHER;
    L147:
        return SE_ADD_NEW_FRIEND;
    L149:
        return SE_SING_MODULE;
    L151:
        return SE_DATE_MODULE;
    L153:
        return SE_MULTIVIDEO_MATCH;
    L155:
        return SE_CHAT_WITH_ME;
    L157:
        return SE_FRIEND_SQUARE;
    L159:
        return SE_KTV_LIST;
    L161:
        return SE_DATE_LIST;
    L163:
        return SE_CHAT_LIST;
    L165:
        return SE_FAMILY_CALL_MSG;
    L167:
        return SE_SECRET_CALL_NO_MATCH;
    L169:
        return SE_AI_ENTER_ROOM;
    L171:
        return SE_LOW_ACT_DAY_TWO_TOAST;
    L173:
        return SE_SECRET_CALL_SECOND_MATCH;
    L175:
        return SE_SECRET_CALL_FIRST_MATCH;
    L177:
        return SE_NEWBIE_QUICK_JOIN_MODULE;
    L179:
        return SE_LOW_ACT_PUSH_GIFT_GUIDE;
    L181:
        return SE_LOW_ACT_PUSH_GUIDE;
    L183:
        return SE_LOW_ACT_GUIDE_ROOM;
    L185:
        return SE_NEW_USER_PUSH_ROOM;
    L187:
        return SE_BBS_DISCOVERY_PEOPLE;
    L189:
        return SE_GAME_RECOMMEND_LIST;
    L191:
        return SE_GAME_MY_CHANNEL;
    L193:
        return SE_TAG_DETAIL;
    L195:
        return SE_LUDO_GAME;
    L197:
        return SE_MULTI_VIDEO_GENERAL_ROOM_CHANGE;
    L199:
        return SE_MULTI_VIDEO_TAB_QUICK_JOIN;
    L201:
        return SE_MULTI_VIDEO_TAB_MODULE;
    L203:
        return SE_PLATFORM_FIND_GAME;
    L205:
        return SE_IM_RECOMMEND_HOT;
    L207:
        return SE_ADDRESS_BOOK_DISCOVERY;
    L209:
        return SE_IM_PLUS;
    L211:
        return SE_MULTIVIDEO_PREVIEW_PAGE;
    L213:
        return SE_CHAT_TAB_QUICKJOIN;
    L215:
        return SE_ENTER_FROM_NEARBY;
    L217:
        return SE_RESUME_FROM_TEXT_GROUP;
    L219:
        return SE_VOICE_ROOM_FAMILY_CHANNEL_GIFT_MSG;
    L221:
        return SE_VOICE_ROOM_FAMILY_CHANNEL_TICKET_MSG;
    L223:
        return SE_FAMILY_LIVING_ROOM_LIST;
    L225:
        return SE_RADIO_LIVE_END_RECOMMEND;
    L227:
        return SE_BBS_POST_INFO;
    L229:
        return SE_BBS_FOLLOW_TAB_TOP;
    L231:
        return SE_IM_DISCOVERY_PAGE;
    L233:
        return SE_BBS_DEEPLINK_QUICKJOIN;
    L235:
        return SE_BUY_DEEPLINK_QUICKJOIN;
    L237:
        return SE_MY_JOIN_CHANNEL_NEW;
    L239:
        return SE_MULTI_VIDEO_LIST;
    L241:
        return SE_MULTI_VIDEO_MAIN_PAGE;
    L243:
        return SE_GENERAL_MATCH;
    L245:
        return SE_SINGLE_SONG_PAGE;
    L247:
        return SE_PARTY_SECOND_PAGE;
    L249:
        return SE_H5;
    L251:
        return SE_GAME_GROUP;
    L253:
        return SE_SIDE_LIST_RECOM;
    L255:
        return SE_SAME_CITY_MODULE;
    L257:
        return SE_SEARCH_PAGE;
    L259:
        return SE_CHANNEL_MORE_PAGE;
    L261:
        return SE_CHANNEL_SETTING;
    L263:
        return SE_SCREEN_SHARE;
    L265:
        return SE_PROFILE_OTHER_CHANNEL;
    L267:
        return SE_PROFILE_MY_CHANNEL;
    L269:
        return SE_BACK_USER;
    L271:
        return SE_PARTYMASTER;
    L273:
        return SE_CHANNEL_STRATEGY_PUSH;
    L275:
        return SE_IM_RECOM_CHANNEL;
    L277:
        return SE_RANDOM_POPUP;
    L279:
        return SE_OFFICIAL_RECOMMEND;
    L281:
        return SE_PARTY_BACK_TO_CHANNEL;
    L283:
        return SE_NEW_USER_MATCH;
    L285:
        return SE_CHANNEL_PARTY;
    L287:
        return SE_NEW_USER_GUIDE;
    L289:
        return SE_SEARCH_RECOMMEND;
    L291:
        return SE_OTHER_TAB;
    L293:
        return SE_BBS_POST_AVATAR;
    L295:
        return SE_APP_LAYER;
    L297:
        return SE_GAME_GUIDE;
    L299:
        return SE_RADIO_TAB;
    L301:
        return SE_MY_CHANNEL_POST;
    L303:
        return SE_FRIEND_RECOMMEND;
    L305:
        return SE_TAB_TOPIC_SQUARE;
    L307:
        return SE_TAB_GAME;
    L309:
        return SE_TAB_RECOMMEND;
    L311:
        return SE_TAB_MY_CHANNEL;
    L313:
        return SE_SEARCH_RESULT_USER;
    L315:
        return SE_SEARCH_RESULT_CHANNEL;
    L317:
        return SE_RETURN_FROM_GAME;
    L319:
        return SE_SUB_CHANNEL_PAGE;
    L321:
        return SE_MY_JOIN_CHANNEL;
    L323:
        return SE_QUICK_JOIN_QUIT_BUTTON;
    L325:
        return SE_SUB_CHANNEL_BUTTON;
    L327:
        return SE_CHANNEL_SLIDE;
    L329:
        return SE_CREATE_CHANNEL;
    L331:
        return SE_CHANNEL_NOTICE;
    L333:
        return SE_GANG_UP;
    L335:
        return SE_RADIO_STATION;
    L337:
        return SE_SUB_GROUP;
    L339:
        return SE_FULL_SERVER_PUSH;
    L341:
        return SE_AGGREGATION_OPER;
    L343:
        return SE_AGGREGATION_KTV;
    L345:
        return SE_AGGREGATION_NEARBY;
    L347:
        return SE_PUSH;
    L349:
        return SE_STEP_UINFO;
    L351:
        return SE_QUICK_JOIN;
    L353:
        return SE_FOLLOW;
    L355:
        return SE_ICON;
    L357:
        return SE_HISTORY;
    L359:
        return SE_UINFO;
    L361:
        return SE_SHARE;
    L363:
        return SE_IM;
    L365:
        return SE_GAME_RAND;
    L367:
        return SE_GAME_LIST;
    L369:
        return SE_ROOM_LIST;
    L371:
        return SE_HOME_GAME;
    L373:
        return SE_HOME_ROOM;
    L375:
        return SOURCE_ENTRY_NONE;
    }

    public static SourceEntry valueOf(String r1) {
        return (SourceEntry) Enum.valueOf(SourceEntry.class, r1);
    }

    public static SourceEntry[] values() {
        return (SourceEntry[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
