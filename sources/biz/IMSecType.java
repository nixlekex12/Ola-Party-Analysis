package biz;

import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.yy.pushsvc.BuildConfig;

/* JADX INFO: loaded from: classes.dex */
public final enum IMSecType extends Enum<IMSecType> implements WireEnum {
    private static final /* synthetic */ IMSecType[] $VALUES = null;
    public static final ProtoAdapter<IMSecType> ADAPTER = null;
    public static final IMSecType IM_SEC_TYPE_NONE = null;
    public static final IMSecType IST_ACCEPT_ROLE = null;
    public static final IMSecType IST_ACTIVITY = null;
    public static final IMSecType IST_ANCHOR_SIT_DOWN = null;
    public static final IMSecType IST_AUDIO = null;
    public static final IMSecType IST_AVATAR_TEXT = null;
    public static final IMSecType IST_BANNED = null;
    public static final IMSecType IST_CANCEL_GAME_INVITE = null;
    public static final IMSecType IST_CHANNEL_AMONGUS_INVITE_MSG = null;
    public static final IMSecType IST_CHANNEL_ASSIST_GAME_FOLLOW = null;
    public static final IMSecType IST_CHANNEL_CALLACT = null;
    public static final IMSecType IST_CHANNEL_CATEGORY_SETTING_GUIDE_MSG = null;
    public static final IMSecType IST_CHANNEL_IM_REPLY = null;
    public static final IMSecType IST_CHANNEL_INVITE_FRIENDS_MSG = null;
    public static final IMSecType IST_CHANNEL_LIGHT_EFFECT = null;
    public static final IMSecType IST_CHANNEL_MANAGER_ROBOT_TAT_MSG = null;
    public static final IMSecType IST_CHANNEL_MANAGER_ROBOT_WELCOME_MSG = null;
    public static final IMSecType IST_CHANNEL_NEW_BBS_POST = null;
    public static final IMSecType IST_CHANNEL_NEW_MEMBER_EMOJI_LIST = null;
    public static final IMSecType IST_CHANNEL_ROBOTO_INTRODUCE_MSG = null;
    public static final IMSecType IST_CHANNEL_ROBOT_MSG = null;
    public static final IMSecType IST_CHANNEL_ROBOT_SYS_MSG = null;
    public static final IMSecType IST_CHANNEL_SHOW_PERMIT = null;
    public static final IMSecType IST_CHANNEL_TEAMUP_ENTER_ROOM_INVITE_MSG = null;
    public static final IMSecType IST_CHANNEL_TEAMUP_GAME_CARD = null;
    public static final IMSecType IST_CHANNEL_TEAMUP_START_GAME_MSG = null;
    public static final IMSecType IST_CHANNEL_TEAM_UP_GAME_FOLLOW = null;
    public static final IMSecType IST_CHANNEL_YOUTU_SHARE = null;
    public static final IMSecType IST_CLG_CREATE = null;
    public static final IMSecType IST_CLG_ESTPICKMEHATMSG = null;
    public static final IMSecType IST_CLG_GAMERANK = null;
    public static final IMSecType IST_CLG_GAMERESULT = null;
    public static final IMSecType IST_CLG_LABELTIP = null;
    public static final IMSecType IST_CLG_STATECHANGE = null;
    public static final IMSecType IST_CLOSE_VOICE_GAME = null;
    public static final IMSecType IST_CREATE = null;
    public static final IMSecType IST_CREATE_LUCKY_BAG = null;
    public static final IMSecType IST_DISBAND = null;
    public static final IMSecType IST_ENTER_CHANNEL = null;
    public static final IMSecType IST_FAMILY_CALL_MSG = null;
    public static final IMSecType IST_FAMILY_COMMON_CLICK_MSG = null;
    public static final IMSecType IST_FAMILY_MEMBER_SHOW = null;
    public static final IMSecType IST_FAMILY_UPGRADE_INFO = null;
    public static final IMSecType IST_FM_GROWUP_MSG = null;
    public static final IMSecType IST_GAME_CHANNEL_BULLETIN_MSG = null;
    public static final IMSecType IST_GAME_CHANNEL_IMAGE_MSG = null;
    public static final IMSecType IST_GAME_INVITE = null;
    public static final IMSecType IST_GAME_RANK = null;
    public static final IMSecType IST_IMAGE = null;
    public static final IMSecType IST_INVITE_TEAM = null;
    public static final IMSecType IST_JOIN_APPLY = null;
    public static final IMSecType IST_JOIN_APPROVE = null;
    public static final IMSecType IST_KICKOFF = null;
    public static final IMSecType IST_KTV_POST = null;
    public static final IMSecType IST_LACK_USER_INFO = null;
    public static final IMSecType IST_LINK_TAG = null;
    public static final IMSecType IST_LOCATION = null;
    public static final IMSecType IST_LUDO_INVITE = null;
    public static final IMSecType IST_MEMBER_INVITE_GUEST = null;
    public static final IMSecType IST_MEMBER_INVITE_GUEST_APPROVE_RESULT = null;
    public static final IMSecType IST_MUSIC = null;
    public static final IMSecType IST_NEW_MEMBER_WELCOME = null;
    public static final IMSecType IST_NOT_COMPACT_PLUGIN = null;
    public static final IMSecType IST_OPEN_VOICE_CHAT = null;
    public static final IMSecType IST_OPEN_VOICE_GAME = null;
    public static final IMSecType IST_OUTSIDE_GAME_INVITE = null;
    public static final IMSecType IST_PARTY_CALLACT = null;
    public static final IMSecType IST_RAND_EMOJI = null;
    public static final IMSecType IST_RECV_DIAMOND = null;
    public static final IMSecType IST_RED_PACK = null;
    public static final IMSecType IST_REPLY_GUIDE = null;
    public static final IMSecType IST_REVOKE_MSG = null;
    public static final IMSecType IST_RISK_TIPS = null;
    public static final IMSecType IST_SEND_DIAMOND = null;
    public static final IMSecType IST_SET_ALL_MEMBER_DISTURB = null;
    public static final IMSecType IST_SET_BULLETIN = null;
    public static final IMSecType IST_SET_ENTERMODE = null;
    public static final IMSecType IST_SET_GUEST_SPEAK_LIMIT = null;
    public static final IMSecType IST_SET_HIDDEN_CHANNEL_NICK = null;
    public static final IMSecType IST_SET_JOINMODE = null;
    public static final IMSecType IST_SET_NAME = null;
    public static final IMSecType IST_SET_PIC_SEND_MOD = null;
    public static final IMSecType IST_SET_PRIVATE = null;
    public static final IMSecType IST_SET_REMARK = null;
    public static final IMSecType IST_SET_ROLE = null;
    public static final IMSecType IST_SET_SHOW_CHANNEL_TITLE = null;
    public static final IMSecType IST_SET_SPEAKMODE = null;
    public static final IMSecType IST_SET_TAGS = null;
    public static final IMSecType IST_SET_TAGTYPES = null;
    public static final IMSecType IST_SET_VOICEMODE = null;
    public static final IMSecType IST_SET_VOICE_ENTER_MODE = null;
    public static final IMSecType IST_SHARE_TO_CHANNEL = null;
    public static final IMSecType IST_SHARE_TO_SUB_CHANNEL = null;
    public static final IMSecType IST_SHARE_TO_TOP_CHANNEL = null;
    public static final IMSecType IST_SUB_FIRST_ONLINE = null;
    public static final IMSecType IST_SUB_SECOND_ONLINE = null;
    public static final IMSecType IST_TAT = null;
    public static final IMSecType IST_TEAM_GAME_FINISH = null;
    public static final IMSecType IST_TEAM_INVALID = null;
    public static final IMSecType IST_TEAM_UP_CODE = null;
    public static final IMSecType IST_TEXT = null;
    public static final IMSecType IST_UINFO = null;
    public static final IMSecType IST_USER_ROLE_CHANGE = null;
    public static final IMSecType IST_VIDEO = null;
    public static final IMSecType IST_WITHDRAW = null;
    public static final IMSecType UNRECOGNIZED = null;
    private final int value;

    static {
        IMSecType r0 = new IMSecType("IM_SEC_TYPE_NONE", 0, 0);
        IM_SEC_TYPE_NONE = r0;
        IMSecType r1 = new IMSecType("IST_TEXT", 1, 1);
        IST_TEXT = r1;
        IMSecType r3 = new IMSecType("IST_IMAGE", 2, 2);
        IST_IMAGE = r3;
        IMSecType r5 = new IMSecType("IST_AUDIO", 3, 3);
        IST_AUDIO = r5;
        IMSecType r7 = new IMSecType("IST_VIDEO", 4, 4);
        IST_VIDEO = r7;
        IMSecType r9 = new IMSecType("IST_MUSIC", 5, 5);
        IST_MUSIC = r9;
        IMSecType r11 = new IMSecType("IST_ACTIVITY", 6, 6);
        IST_ACTIVITY = r11;
        IMSecType r13 = new IMSecType("IST_CREATE", 7, 1000);
        IST_CREATE = r13;
        IMSecType r12 = new IMSecType("IST_DISBAND", 8, 1001);
        IST_DISBAND = r12;
        IMSecType r10 = new IMSecType("IST_SET_PRIVATE", 9, 1002);
        IST_SET_PRIVATE = r10;
        IMSecType r8 = new IMSecType("IST_SET_NAME", 10, 1003);
        IST_SET_NAME = r8;
        IMSecType r6 = new IMSecType("IST_SET_BULLETIN", 11, 1004);
        IST_SET_BULLETIN = r6;
        IMSecType r4 = new IMSecType("IST_SET_SPEAKMODE", 12, 1005);
        IST_SET_SPEAKMODE = r4;
        IMSecType r2 = new IMSecType("IST_SET_ENTERMODE", 13, 1006);
        IST_SET_ENTERMODE = r2;
        IMSecType r14 = new IMSecType("IST_SET_JOINMODE", 14, 1007);
        IST_SET_JOINMODE = r14;
        IMSecType r15 = new IMSecType("IST_SET_VOICEMODE", 15, 1008);
        IST_SET_VOICEMODE = r15;
        IMSecType r16 = new IMSecType("IST_SET_TAGTYPES", 16, 1009);
        IST_SET_TAGTYPES = r16;
        IMSecType r17 = new IMSecType("IST_SET_VOICE_ENTER_MODE", 17, 1010);
        IST_SET_VOICE_ENTER_MODE = r17;
        IMSecType r18 = new IMSecType("IST_SET_GUEST_SPEAK_LIMIT", 18, 1011);
        IST_SET_GUEST_SPEAK_LIMIT = r18;
        IMSecType r19 = new IMSecType("IST_SET_TAGS", 19, 1012);
        IST_SET_TAGS = r19;
        IMSecType r20 = new IMSecType("IST_SET_HIDDEN_CHANNEL_NICK", 20, 1013);
        IST_SET_HIDDEN_CHANNEL_NICK = r20;
        IMSecType r21 = new IMSecType("IST_SET_SHOW_CHANNEL_TITLE", 21, 1014);
        IST_SET_SHOW_CHANNEL_TITLE = r21;
        IMSecType r22 = new IMSecType("IST_SET_PIC_SEND_MOD", 22, 1015);
        IST_SET_PIC_SEND_MOD = r22;
        IMSecType r23 = new IMSecType("IST_JOIN_APPLY", 23, 1100);
        IST_JOIN_APPLY = r23;
        IMSecType r24 = new IMSecType("IST_JOIN_APPROVE", 24, 1101);
        IST_JOIN_APPROVE = r24;
        IMSecType r25 = new IMSecType("IST_SET_ROLE", 25, 1102);
        IST_SET_ROLE = r25;
        IMSecType r26 = new IMSecType("IST_ACCEPT_ROLE", 26, 1103);
        IST_ACCEPT_ROLE = r26;
        IMSecType r27 = new IMSecType("IST_BANNED", 27, 1104);
        IST_BANNED = r27;
        IMSecType r28 = new IMSecType("IST_KICKOFF", 28, 1105);
        IST_KICKOFF = r28;
        IMSecType r29 = new IMSecType("IST_SET_REMARK", 29, 1106);
        IST_SET_REMARK = r29;
        IMSecType r30 = new IMSecType("IST_USER_ROLE_CHANGE", 30, 1107);
        IST_USER_ROLE_CHANGE = r30;
        IMSecType r31 = new IMSecType("IST_GAME_INVITE", 31, AdError.SERVER_ERROR_CODE);
        IST_GAME_INVITE = r31;
        IMSecType r32 = new IMSecType("IST_CANCEL_GAME_INVITE", 32, AdError.INTERNAL_ERROR_CODE);
        IST_CANCEL_GAME_INVITE = r32;
        IMSecType r33 = new IMSecType("IST_UINFO", 33, AdError.CACHE_ERROR_CODE);
        IST_UINFO = r33;
        IMSecType r34 = new IMSecType("IST_WITHDRAW", 34, AdError.INTERNAL_ERROR_2003);
        IST_WITHDRAW = r34;
        IMSecType r35 = new IMSecType("IST_RED_PACK", 35, AdError.INTERNAL_ERROR_2004);
        IST_RED_PACK = r35;
        IMSecType r36 = new IMSecType("IST_TAT", 36, 2005);
        IST_TAT = r36;
        IMSecType r37 = new IMSecType("IST_OPEN_VOICE_CHAT", 37, AdError.INTERNAL_ERROR_2006);
        IST_OPEN_VOICE_CHAT = r37;
        IMSecType r38 = new IMSecType("IST_OPEN_VOICE_GAME", 38, 2007);
        IST_OPEN_VOICE_GAME = r38;
        IMSecType r39 = new IMSecType("IST_CLOSE_VOICE_GAME", 39, AdError.REMOTE_ADS_SERVICE_ERROR);
        IST_CLOSE_VOICE_GAME = r39;
        IMSecType r40 = new IMSecType("IST_OUTSIDE_GAME_INVITE", 40, AdError.INTERSTITIAL_AD_TIMEOUT);
        IST_OUTSIDE_GAME_INVITE = r40;
        IMSecType r41 = new IMSecType("IST_NOT_COMPACT_PLUGIN", 41, 2010);
        IST_NOT_COMPACT_PLUGIN = r41;
        IMSecType r42 = new IMSecType("IST_LOCATION", 42, 2011);
        IST_LOCATION = r42;
        IMSecType r43 = new IMSecType("IST_SHARE_TO_CHANNEL", 43, AdError.BROKEN_MEDIA_ERROR_CODE);
        IST_SHARE_TO_CHANNEL = r43;
        IMSecType r44 = new IMSecType("IST_SHARE_TO_TOP_CHANNEL", 44, 2101);
        IST_SHARE_TO_TOP_CHANNEL = r44;
        IMSecType r45 = new IMSecType("IST_SHARE_TO_SUB_CHANNEL", 45, 2102);
        IST_SHARE_TO_SUB_CHANNEL = r45;
        IMSecType r46 = new IMSecType("IST_RAND_EMOJI", 46, 3000);
        IST_RAND_EMOJI = r46;
        IMSecType r47 = new IMSecType("IST_CLG_CREATE", 47, 3100);
        IST_CLG_CREATE = r47;
        IMSecType r48 = new IMSecType("IST_CLG_GAMERESULT", 48, 3101);
        IST_CLG_GAMERESULT = r48;
        IMSecType r49 = new IMSecType("IST_CLG_GAMERANK", 49, 3102);
        IST_CLG_GAMERANK = r49;
        IMSecType r50 = new IMSecType("IST_INVITE_TEAM", 50, 3103);
        IST_INVITE_TEAM = r50;
        IMSecType r51 = new IMSecType("IST_CLG_STATECHANGE", 51, 3104);
        IST_CLG_STATECHANGE = r51;
        IMSecType r52 = new IMSecType("IST_TEAM_INVALID", 52, 3105);
        IST_TEAM_INVALID = r52;
        IMSecType r53 = new IMSecType("IST_CLG_LABELTIP", 53, 3106);
        IST_CLG_LABELTIP = r53;
        IMSecType r54 = new IMSecType("IST_CLG_ESTPICKMEHATMSG", 54, 3107);
        IST_CLG_ESTPICKMEHATMSG = r54;
        IMSecType r55 = new IMSecType("IST_TEAM_GAME_FINISH", 55, 3108);
        IST_TEAM_GAME_FINISH = r55;
        IMSecType r56 = new IMSecType("IST_CHANNEL_NEW_BBS_POST", 56, 3200);
        IST_CHANNEL_NEW_BBS_POST = r56;
        IMSecType r57 = new IMSecType("IST_AVATAR_TEXT", 57, 3300);
        IST_AVATAR_TEXT = r57;
        IMSecType r58 = new IMSecType("IST_NEW_MEMBER_WELCOME", 58, 3310);
        IST_NEW_MEMBER_WELCOME = r58;
        IMSecType r59 = new IMSecType("IST_CHANNEL_NEW_MEMBER_EMOJI_LIST", 59, 3311);
        IST_CHANNEL_NEW_MEMBER_EMOJI_LIST = r59;
        IMSecType r60 = new IMSecType("IST_ANCHOR_SIT_DOWN", 60, 3400);
        IST_ANCHOR_SIT_DOWN = r60;
        IMSecType r61 = new IMSecType("IST_SUB_FIRST_ONLINE", 61, 3401);
        IST_SUB_FIRST_ONLINE = r61;
        IMSecType r62 = new IMSecType("IST_SUB_SECOND_ONLINE", 62, 3402);
        IST_SUB_SECOND_ONLINE = r62;
        IMSecType r63 = new IMSecType("IST_CHANNEL_MANAGER_ROBOT_WELCOME_MSG", 63, 3500);
        IST_CHANNEL_MANAGER_ROBOT_WELCOME_MSG = r63;
        IMSecType r64 = new IMSecType("IST_CHANNEL_MANAGER_ROBOT_TAT_MSG", 64, 3501);
        IST_CHANNEL_MANAGER_ROBOT_TAT_MSG = r64;
        IMSecType r65 = new IMSecType("IST_CHANNEL_ROBOT_SYS_MSG", 65, 3502);
        IST_CHANNEL_ROBOT_SYS_MSG = r65;
        IMSecType r66 = new IMSecType("IST_CHANNEL_ROBOT_MSG", 66, 3503);
        IST_CHANNEL_ROBOT_MSG = r66;
        IMSecType r67 = new IMSecType("IST_ENTER_CHANNEL", 67, BuildConfig.VERSION_CODE);
        IST_ENTER_CHANNEL = r67;
        IMSecType r68 = new IMSecType("IST_SEND_DIAMOND", 68, 3601);
        IST_SEND_DIAMOND = r68;
        IMSecType r69 = new IMSecType("IST_RECV_DIAMOND", 69, 3602);
        IST_RECV_DIAMOND = r69;
        IMSecType r70 = new IMSecType("IST_FAMILY_MEMBER_SHOW", 70, 3603);
        IST_FAMILY_MEMBER_SHOW = r70;
        IMSecType r71 = new IMSecType("IST_KTV_POST", 71, 3604);
        IST_KTV_POST = r71;
        IMSecType r72 = new IMSecType("IST_RISK_TIPS", 72, 3605);
        IST_RISK_TIPS = r72;
        IMSecType r73 = new IMSecType("IST_LINK_TAG", 73, 3606);
        IST_LINK_TAG = r73;
        IMSecType r74 = new IMSecType("IST_SET_ALL_MEMBER_DISTURB", 74, 3607);
        IST_SET_ALL_MEMBER_DISTURB = r74;
        IMSecType r75 = new IMSecType("IST_CHANNEL_SHOW_PERMIT", 75, 3608);
        IST_CHANNEL_SHOW_PERMIT = r75;
        IMSecType r76 = new IMSecType("IST_REVOKE_MSG", 76, 3609);
        IST_REVOKE_MSG = r76;
        IMSecType r77 = new IMSecType("IST_CHANNEL_LIGHT_EFFECT", 77, 3620);
        IST_CHANNEL_LIGHT_EFFECT = r77;
        IMSecType r78 = new IMSecType("IST_MEMBER_INVITE_GUEST", 78, 3700);
        IST_MEMBER_INVITE_GUEST = r78;
        IMSecType r79 = new IMSecType("IST_MEMBER_INVITE_GUEST_APPROVE_RESULT", 79, 3701);
        IST_MEMBER_INVITE_GUEST_APPROVE_RESULT = r79;
        IMSecType r80 = new IMSecType("IST_LUDO_INVITE", 80, 3702);
        IST_LUDO_INVITE = r80;
        IMSecType r81 = new IMSecType("IST_CHANNEL_YOUTU_SHARE", 81, 3750);
        IST_CHANNEL_YOUTU_SHARE = r81;
        IMSecType r82 = new IMSecType("IST_GAME_CHANNEL_IMAGE_MSG", 82, 3751);
        IST_GAME_CHANNEL_IMAGE_MSG = r82;
        IMSecType r83 = new IMSecType("IST_GAME_CHANNEL_BULLETIN_MSG", 83, 3752);
        IST_GAME_CHANNEL_BULLETIN_MSG = r83;
        IMSecType r84 = new IMSecType("IST_FAMILY_UPGRADE_INFO", 84, 3753);
        IST_FAMILY_UPGRADE_INFO = r84;
        IMSecType r85 = new IMSecType("IST_CREATE_LUCKY_BAG", 85, 3754);
        IST_CREATE_LUCKY_BAG = r85;
        IMSecType r86 = new IMSecType("IST_FAMILY_CALL_MSG", 86, 3755);
        IST_FAMILY_CALL_MSG = r86;
        IMSecType r87 = new IMSecType("IST_FAMILY_COMMON_CLICK_MSG", 87, 3756);
        IST_FAMILY_COMMON_CLICK_MSG = r87;
        IMSecType r88 = new IMSecType("IST_CHANNEL_AMONGUS_INVITE_MSG", 88, 3757);
        IST_CHANNEL_AMONGUS_INVITE_MSG = r88;
        IMSecType r89 = new IMSecType("IST_CHANNEL_TEAMUP_ENTER_ROOM_INVITE_MSG", 89, 3758);
        IST_CHANNEL_TEAMUP_ENTER_ROOM_INVITE_MSG = r89;
        IMSecType r90 = new IMSecType("IST_CHANNEL_TEAMUP_START_GAME_MSG", 90, 3759);
        IST_CHANNEL_TEAMUP_START_GAME_MSG = r90;
        IMSecType r91 = new IMSecType("IST_CHANNEL_TEAMUP_GAME_CARD", 91, 3760);
        IST_CHANNEL_TEAMUP_GAME_CARD = r91;
        IMSecType r92 = new IMSecType("IST_CHANNEL_ASSIST_GAME_FOLLOW", 92, 3761);
        IST_CHANNEL_ASSIST_GAME_FOLLOW = r92;
        IMSecType r93 = new IMSecType("IST_CHANNEL_TEAM_UP_GAME_FOLLOW", 93, 3762);
        IST_CHANNEL_TEAM_UP_GAME_FOLLOW = r93;
        IMSecType r94 = new IMSecType("IST_CHANNEL_CALLACT", 94, 3763);
        IST_CHANNEL_CALLACT = r94;
        IMSecType r95 = new IMSecType("IST_CHANNEL_CATEGORY_SETTING_GUIDE_MSG", 95, 3764);
        IST_CHANNEL_CATEGORY_SETTING_GUIDE_MSG = r95;
        IMSecType r96 = new IMSecType("IST_CHANNEL_INVITE_FRIENDS_MSG", 96, 3765);
        IST_CHANNEL_INVITE_FRIENDS_MSG = r96;
        IMSecType r97 = new IMSecType("IST_CHANNEL_ROBOTO_INTRODUCE_MSG", 97, 3766);
        IST_CHANNEL_ROBOTO_INTRODUCE_MSG = r97;
        IMSecType r98 = new IMSecType("IST_TEAM_UP_CODE", 98, 3767);
        IST_TEAM_UP_CODE = r98;
        IMSecType r99 = new IMSecType("IST_GAME_RANK", 99, 3768);
        IST_GAME_RANK = r99;
        IMSecType r100 = new IMSecType("IST_LACK_USER_INFO", 100, 3769);
        IST_LACK_USER_INFO = r100;
        IMSecType r101 = new IMSecType("IST_CHANNEL_IM_REPLY", 101, 3770);
        IST_CHANNEL_IM_REPLY = r101;
        IMSecType r102 = new IMSecType("IST_REPLY_GUIDE", LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 3771);
        IST_REPLY_GUIDE = r102;
        IMSecType r103 = new IMSecType("IST_FM_GROWUP_MSG", 103, 2773);
        IST_FM_GROWUP_MSG = r103;
        IMSecType r104 = new IMSecType("IST_PARTY_CALLACT", LocationRequest.PRIORITY_LOW_POWER, 3775);
        IST_PARTY_CALLACT = r104;
        IMSecType r105 = new IMSecType("UNRECOGNIZED", LocationRequest.PRIORITY_NO_POWER, -1);
        UNRECOGNIZED = r105;
        $VALUES = new IMSecType[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105};
        ADAPTER = ProtoAdapter.newEnumAdapter(IMSecType.class);
    }

    private IMSecType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static IMSecType fromValue(int r1) {
        if (r1 == 3310) goto L226;
        if (r1 == 3311) goto L224;
        switch(r1) {
            case 0: goto L222;
            case 1: goto L220;
            case 2: goto L218;
            case 3: goto L216;
            case 4: goto L214;
            case 5: goto L212;
            case 6: goto L210;
            default: goto L7;
        };
    L7:
        switch(r1) {
            case 1000: goto L208;
            case 1001: goto L206;
            case 1002: goto L204;
            case 1003: goto L202;
            case 1004: goto L200;
            case 1005: goto L198;
            case 1006: goto L196;
            case 1007: goto L194;
            case 1008: goto L192;
            case 1009: goto L190;
            case 1010: goto L188;
            case 1011: goto L186;
            case 1012: goto L184;
            case 1013: goto L182;
            case 1014: goto L180;
            case 1015: goto L178;
            case 2773: goto L176;
            case 3000: goto L174;
            case 3200: goto L172;
            case 3300: goto L170;
            case 3620: goto L168;
            case 3700: goto L166;
            case 3701: goto L164;
            case 3702: goto L162;
            case 3750: goto L160;
            case 3751: goto L158;
            case 3752: goto L156;
            case 3753: goto L154;
            case 3754: goto L152;
            case 3755: goto L150;
            case 3756: goto L148;
            case 3757: goto L146;
            case 3758: goto L144;
            case 3759: goto L142;
            case 3760: goto L140;
            case 3761: goto L138;
            case 3762: goto L136;
            case 3763: goto L134;
            case 3764: goto L132;
            case 3765: goto L130;
            case 3766: goto L128;
            case 3767: goto L126;
            case 3768: goto L124;
            case 3769: goto L122;
            case 3770: goto L120;
            case 3771: goto L118;
            case 3775: goto L116;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 1100: goto L114;
            case 1101: goto L112;
            case 1102: goto L110;
            case 1103: goto L108;
            case 1104: goto L106;
            case 1105: goto L104;
            case 1106: goto L102;
            case 1107: goto L100;
            default: goto L9;
        };
    L9:
        switch(r1) {
            case 2000: goto L98;
            case 2001: goto L96;
            case 2002: goto L94;
            case 2003: goto L92;
            case 2004: goto L90;
            case 2005: goto L88;
            case 2006: goto L86;
            case 2007: goto L84;
            case 2008: goto L82;
            case 2009: goto L80;
            case 2010: goto L78;
            case 2011: goto L76;
            default: goto L10;
        };
    L10:
        switch(r1) {
            case 2100: goto L74;
            case 2101: goto L72;
            case 2102: goto L70;
            default: goto L11;
        };
    L11:
        switch(r1) {
            case 3100: goto L68;
            case 3101: goto L66;
            case 3102: goto L64;
            case 3103: goto L62;
            case 3104: goto L60;
            case 3105: goto L58;
            case 3106: goto L56;
            case 3107: goto L54;
            case 3108: goto L52;
            default: goto L12;
        };
    L12:
        switch(r1) {
            case 3400: goto L50;
            case 3401: goto L48;
            case 3402: goto L46;
            default: goto L13;
        };
    L13:
        switch(r1) {
            case 3500: goto L44;
            case 3501: goto L42;
            case 3502: goto L40;
            case 3503: goto L38;
            default: goto L14;
        };
    L14:
        switch(r1) {
            case 3600: goto L36;
            case 3601: goto L34;
            case 3602: goto L32;
            case 3603: goto L30;
            case 3604: goto L28;
            case 3605: goto L26;
            case 3606: goto L24;
            case 3607: goto L22;
            case 3608: goto L20;
            case 3609: goto L18;
            default: goto L16;
        };
    L16:
        return UNRECOGNIZED;
    L18:
        return IST_REVOKE_MSG;
    L20:
        return IST_CHANNEL_SHOW_PERMIT;
    L22:
        return IST_SET_ALL_MEMBER_DISTURB;
    L24:
        return IST_LINK_TAG;
    L26:
        return IST_RISK_TIPS;
    L28:
        return IST_KTV_POST;
    L30:
        return IST_FAMILY_MEMBER_SHOW;
    L32:
        return IST_RECV_DIAMOND;
    L34:
        return IST_SEND_DIAMOND;
    L36:
        return IST_ENTER_CHANNEL;
    L38:
        return IST_CHANNEL_ROBOT_MSG;
    L40:
        return IST_CHANNEL_ROBOT_SYS_MSG;
    L42:
        return IST_CHANNEL_MANAGER_ROBOT_TAT_MSG;
    L44:
        return IST_CHANNEL_MANAGER_ROBOT_WELCOME_MSG;
    L46:
        return IST_SUB_SECOND_ONLINE;
    L48:
        return IST_SUB_FIRST_ONLINE;
    L50:
        return IST_ANCHOR_SIT_DOWN;
    L52:
        return IST_TEAM_GAME_FINISH;
    L54:
        return IST_CLG_ESTPICKMEHATMSG;
    L56:
        return IST_CLG_LABELTIP;
    L58:
        return IST_TEAM_INVALID;
    L60:
        return IST_CLG_STATECHANGE;
    L62:
        return IST_INVITE_TEAM;
    L64:
        return IST_CLG_GAMERANK;
    L66:
        return IST_CLG_GAMERESULT;
    L68:
        return IST_CLG_CREATE;
    L70:
        return IST_SHARE_TO_SUB_CHANNEL;
    L72:
        return IST_SHARE_TO_TOP_CHANNEL;
    L74:
        return IST_SHARE_TO_CHANNEL;
    L76:
        return IST_LOCATION;
    L78:
        return IST_NOT_COMPACT_PLUGIN;
    L80:
        return IST_OUTSIDE_GAME_INVITE;
    L82:
        return IST_CLOSE_VOICE_GAME;
    L84:
        return IST_OPEN_VOICE_GAME;
    L86:
        return IST_OPEN_VOICE_CHAT;
    L88:
        return IST_TAT;
    L90:
        return IST_RED_PACK;
    L92:
        return IST_WITHDRAW;
    L94:
        return IST_UINFO;
    L96:
        return IST_CANCEL_GAME_INVITE;
    L98:
        return IST_GAME_INVITE;
    L100:
        return IST_USER_ROLE_CHANGE;
    L102:
        return IST_SET_REMARK;
    L104:
        return IST_KICKOFF;
    L106:
        return IST_BANNED;
    L108:
        return IST_ACCEPT_ROLE;
    L110:
        return IST_SET_ROLE;
    L112:
        return IST_JOIN_APPROVE;
    L114:
        return IST_JOIN_APPLY;
    L116:
        return IST_PARTY_CALLACT;
    L118:
        return IST_REPLY_GUIDE;
    L120:
        return IST_CHANNEL_IM_REPLY;
    L122:
        return IST_LACK_USER_INFO;
    L124:
        return IST_GAME_RANK;
    L126:
        return IST_TEAM_UP_CODE;
    L128:
        return IST_CHANNEL_ROBOTO_INTRODUCE_MSG;
    L130:
        return IST_CHANNEL_INVITE_FRIENDS_MSG;
    L132:
        return IST_CHANNEL_CATEGORY_SETTING_GUIDE_MSG;
    L134:
        return IST_CHANNEL_CALLACT;
    L136:
        return IST_CHANNEL_TEAM_UP_GAME_FOLLOW;
    L138:
        return IST_CHANNEL_ASSIST_GAME_FOLLOW;
    L140:
        return IST_CHANNEL_TEAMUP_GAME_CARD;
    L142:
        return IST_CHANNEL_TEAMUP_START_GAME_MSG;
    L144:
        return IST_CHANNEL_TEAMUP_ENTER_ROOM_INVITE_MSG;
    L146:
        return IST_CHANNEL_AMONGUS_INVITE_MSG;
    L148:
        return IST_FAMILY_COMMON_CLICK_MSG;
    L150:
        return IST_FAMILY_CALL_MSG;
    L152:
        return IST_CREATE_LUCKY_BAG;
    L154:
        return IST_FAMILY_UPGRADE_INFO;
    L156:
        return IST_GAME_CHANNEL_BULLETIN_MSG;
    L158:
        return IST_GAME_CHANNEL_IMAGE_MSG;
    L160:
        return IST_CHANNEL_YOUTU_SHARE;
    L162:
        return IST_LUDO_INVITE;
    L164:
        return IST_MEMBER_INVITE_GUEST_APPROVE_RESULT;
    L166:
        return IST_MEMBER_INVITE_GUEST;
    L168:
        return IST_CHANNEL_LIGHT_EFFECT;
    L170:
        return IST_AVATAR_TEXT;
    L172:
        return IST_CHANNEL_NEW_BBS_POST;
    L174:
        return IST_RAND_EMOJI;
    L176:
        return IST_FM_GROWUP_MSG;
    L178:
        return IST_SET_PIC_SEND_MOD;
    L180:
        return IST_SET_SHOW_CHANNEL_TITLE;
    L182:
        return IST_SET_HIDDEN_CHANNEL_NICK;
    L184:
        return IST_SET_TAGS;
    L186:
        return IST_SET_GUEST_SPEAK_LIMIT;
    L188:
        return IST_SET_VOICE_ENTER_MODE;
    L190:
        return IST_SET_TAGTYPES;
    L192:
        return IST_SET_VOICEMODE;
    L194:
        return IST_SET_JOINMODE;
    L196:
        return IST_SET_ENTERMODE;
    L198:
        return IST_SET_SPEAKMODE;
    L200:
        return IST_SET_BULLETIN;
    L202:
        return IST_SET_NAME;
    L204:
        return IST_SET_PRIVATE;
    L206:
        return IST_DISBAND;
    L208:
        return IST_CREATE;
    L210:
        return IST_ACTIVITY;
    L212:
        return IST_MUSIC;
    L214:
        return IST_VIDEO;
    L216:
        return IST_AUDIO;
    L218:
        return IST_IMAGE;
    L220:
        return IST_TEXT;
    L222:
        return IM_SEC_TYPE_NONE;
    L224:
        return IST_CHANNEL_NEW_MEMBER_EMOJI_LIST;
    L226:
        return IST_NEW_MEMBER_WELCOME;
    }

    public static IMSecType valueOf(String r1) {
        return (IMSecType) Enum.valueOf(IMSecType.class, r1);
    }

    public static IMSecType[] values() {
        return (IMSecType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
