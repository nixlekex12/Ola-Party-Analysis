package net.ihago.rec.srv.home;

import com.huawei.hms.android.HwBuildEx;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum TabTypeEnum extends Enum<TabTypeEnum> implements WireEnum {
    private static final /* synthetic */ TabTypeEnum[] $VALUES = null;
    public static final ProtoAdapter<TabTypeEnum> ADAPTER = null;
    public static final TabTypeEnum TabBBSInvitation = null;
    public static final TabTypeEnum TabBanner = null;
    public static final TabTypeEnum TabChannelClientEntrance = null;
    public static final TabTypeEnum TabChannelSpecialEnt = null;
    public static final TabTypeEnum TabClassification = null;
    public static final TabTypeEnum TabClassify = null;
    public static final TabTypeEnum TabClientEnt = null;
    public static final TabTypeEnum TabDeepLinkBanner = null;
    public static final TabTypeEnum TabFindPlayedUsers = null;
    public static final TabTypeEnum TabFriendInRoom = null;
    public static final TabTypeEnum TabFriendsPlaying = null;
    public static final TabTypeEnum TabGameAndH5Ent = null;
    public static final TabTypeEnum TabGameEvaluateRec = null;
    public static final TabTypeEnum TabGameRankMini = null;
    public static final TabTypeEnum TabGameVideo = null;
    public static final TabTypeEnum TabGoldcoin = null;
    public static final TabTypeEnum TabGrayTabGames = null;
    public static final TabTypeEnum TabHot = null;
    public static final TabTypeEnum TabHot_3_19 = null;
    public static final TabTypeEnum TabListenTogetherEnt = null;
    public static final TabTypeEnum TabMLBBOper = null;
    public static final TabTypeEnum TabMoreGame = null;
    public static final TabTypeEnum TabMyFavourite = null;
    public static final TabTypeEnum TabNearby = null;
    public static final TabTypeEnum TabNearbyPlaying = null;
    public static final TabTypeEnum TabNeverPlayed = null;
    public static final TabTypeEnum TabNewGame = null;
    public static final TabTypeEnum TabNewGameRec = null;
    public static final TabTypeEnum TabNewPlayWithFriend = null;
    public static final TabTypeEnum TabNewbieAdvance = null;
    public static final TabTypeEnum TabNewbieMustPlay = null;
    public static final TabTypeEnum TabNewbieMustPlay_3_19 = null;
    public static final TabTypeEnum TabNone = null;
    public static final TabTypeEnum TabNotPlayRecently = null;
    public static final TabTypeEnum TabPlayTime = null;
    public static final TabTypeEnum TabRankGame = null;
    public static final TabTypeEnum TabRaw = null;
    public static final TabTypeEnum TabRec = null;
    public static final TabTypeEnum TabRecommand_3_37 = null;
    public static final TabTypeEnum TabRedGemStoneEnt = null;
    public static final TabTypeEnum TabResembleGame = null;
    public static final TabTypeEnum TabReservation = null;
    public static final TabTypeEnum TabRoomGameSlider = null;
    public static final TabTypeEnum TabRoomGames = null;
    public static final TabTypeEnum TabRoomList = null;
    public static final TabTypeEnum TabRoomTab = null;
    public static final TabTypeEnum TabStandalone = null;
    public static final TabTypeEnum TabTagBannerGame = null;
    public static final TabTypeEnum TabTagDownloadedButNotPlay = null;
    public static final TabTypeEnum TabTagGameAutoFill = null;
    public static final TabTypeEnum TabTagGameRec = null;
    public static final TabTypeEnum TabTags = null;
    public static final TabTypeEnum TabTalkTopicTag = null;
    public static final TabTypeEnum TabTest1 = null;
    public static final TabTypeEnum TabTest10 = null;
    public static final TabTypeEnum TabTest2 = null;
    public static final TabTypeEnum TabTest3 = null;
    public static final TabTypeEnum TabTest4 = null;
    public static final TabTypeEnum TabTest5 = null;
    public static final TabTypeEnum TabTest6 = null;
    public static final TabTypeEnum TabTest7 = null;
    public static final TabTypeEnum TabTest8 = null;
    public static final TabTypeEnum TabTest9 = null;
    public static final TabTypeEnum TabTopPullDown = null;
    public static final TabTypeEnum TabTypeAdvertising = null;
    public static final TabTypeEnum TabTypeAutoRefreshGame = null;
    public static final TabTypeEnum TabTypeDiscoverPeopleForBBS = null;
    public static final TabTypeEnum TabTypeGameNewContent = null;
    public static final TabTypeEnum TabTypeGamePageRec = null;
    public static final TabTypeEnum TabTypeGameTagChannels = null;
    public static final TabTypeEnum TabTypeMyGame = null;
    public static final TabTypeEnum TabTypeQuickJoin = null;
    public static final TabTypeEnum TabTypeSocialMatch = null;
    public static final TabTypeEnum TabTypeTodayBottomMoreFunJump = null;
    public static final TabTypeEnum TabTypeTodayChannelClassify = null;
    public static final TabTypeEnum TabTypeTodayRec = null;
    public static final TabTypeEnum TabTypeTodayRecFamily = null;
    public static final TabTypeEnum TabYouMayKnow = null;
    public static final TabTypeEnum UNRECOGNIZED = null;
    private final int value;

    static {
        TabTypeEnum r0 = new TabTypeEnum("TabNone", 0, 0);
        TabNone = r0;
        TabTypeEnum r1 = new TabTypeEnum("TabRaw", 1, 1);
        TabRaw = r1;
        TabTypeEnum r3 = new TabTypeEnum("TabClientEnt", 2, 11);
        TabClientEnt = r3;
        TabTypeEnum r5 = new TabTypeEnum("TabNewbieMustPlay", 3, 13);
        TabNewbieMustPlay = r5;
        TabTypeEnum r6 = new TabTypeEnum("TabNewbieAdvance", 4, 14);
        TabNewbieAdvance = r6;
        TabTypeEnum r8 = new TabTypeEnum("TabPlayTime", 5, 15);
        TabPlayTime = r8;
        TabTypeEnum r10 = new TabTypeEnum("TabFriendsPlaying", 6, 16);
        TabFriendsPlaying = r10;
        TabTypeEnum r12 = new TabTypeEnum("TabNearbyPlaying", 7, 17);
        TabNearbyPlaying = r12;
        TabTypeEnum r4 = new TabTypeEnum("TabMoreGame", 8, 18);
        TabMoreGame = r4;
        TabTypeEnum r2 = new TabTypeEnum("TabGoldcoin", 9, 19);
        TabGoldcoin = r2;
        TabTypeEnum r14 = new TabTypeEnum("TabNewGame", 10, 20);
        TabNewGame = r14;
        TabTypeEnum r13 = new TabTypeEnum("TabReservation", 11, 21);
        TabReservation = r13;
        TabTypeEnum r15 = new TabTypeEnum("TabHot", 12, 22);
        TabHot = r15;
        TabTypeEnum r7 = new TabTypeEnum("TabMyFavourite", 13, 23);
        TabMyFavourite = r7;
        TabTypeEnum r11 = new TabTypeEnum("TabNeverPlayed", 14, 24);
        TabNeverPlayed = r11;
        TabTypeEnum r9 = new TabTypeEnum("TabYouMayKnow", 15, 25);
        TabYouMayKnow = r9;
        TabTypeEnum r16 = new TabTypeEnum("TabNearby", 16, 26);
        TabNearby = r16;
        TabTypeEnum r17 = new TabTypeEnum("TabRoomGames", 17, 27);
        TabRoomGames = r17;
        TabTypeEnum r18 = new TabTypeEnum("TabRoomList", 18, 28);
        TabRoomList = r18;
        TabTypeEnum r19 = new TabTypeEnum("TabClassification", 19, 29);
        TabClassification = r19;
        TabTypeEnum r110 = new TabTypeEnum("TabBanner", 20, 30);
        TabBanner = r110;
        TabTypeEnum r20 = new TabTypeEnum("TabRoomTab", 21, 31);
        TabRoomTab = r20;
        TabTypeEnum r111 = new TabTypeEnum("TabStandalone", 22, 32);
        TabStandalone = r111;
        TabTypeEnum r21 = new TabTypeEnum("TabRoomGameSlider", 23, 33);
        TabRoomGameSlider = r21;
        TabTypeEnum r22 = new TabTypeEnum("TabTags", 24, 34);
        TabTags = r22;
        TabTypeEnum r23 = new TabTypeEnum("TabGrayTabGames", 25, 35);
        TabGrayTabGames = r23;
        TabTypeEnum r24 = new TabTypeEnum("TabTagBannerGame", 26, 36);
        TabTagBannerGame = r24;
        TabTypeEnum r25 = new TabTypeEnum("TabTalkTopicTag", 27, 37);
        TabTalkTopicTag = r25;
        TabTypeEnum r26 = new TabTypeEnum("TabBBSInvitation", 28, 38);
        TabBBSInvitation = r26;
        TabTypeEnum r27 = new TabTypeEnum("TabDeepLinkBanner", 29, 39);
        TabDeepLinkBanner = r27;
        TabTypeEnum r28 = new TabTypeEnum("TabClassify", 30, 40);
        TabClassify = r28;
        TabTypeEnum r29 = new TabTypeEnum("TabTagGameAutoFill", 31, 41);
        TabTagGameAutoFill = r29;
        TabTypeEnum r30 = new TabTypeEnum("TabResembleGame", 32, 44);
        TabResembleGame = r30;
        TabTypeEnum r31 = new TabTypeEnum("TabTagGameRec", 33, 45);
        TabTagGameRec = r31;
        TabTypeEnum r32 = new TabTypeEnum("TabTagDownloadedButNotPlay", 34, 46);
        TabTagDownloadedButNotPlay = r32;
        TabTypeEnum r33 = new TabTypeEnum("TabNotPlayRecently", 35, 47);
        TabNotPlayRecently = r33;
        TabTypeEnum r34 = new TabTypeEnum("TabNewGameRec", 36, 48);
        TabNewGameRec = r34;
        TabTypeEnum r35 = new TabTypeEnum("TabRankGame", 37, 50);
        TabRankGame = r35;
        TabTypeEnum r36 = new TabTypeEnum("TabHot_3_19", 38, 51);
        TabHot_3_19 = r36;
        TabTypeEnum r37 = new TabTypeEnum("TabNewbieMustPlay_3_19", 39, 52);
        TabNewbieMustPlay_3_19 = r37;
        TabTypeEnum r38 = new TabTypeEnum("TabChannelClientEntrance", 40, 53);
        TabChannelClientEntrance = r38;
        TabTypeEnum r39 = new TabTypeEnum("TabRec", 41, 54);
        TabRec = r39;
        TabTypeEnum r40 = new TabTypeEnum("TabFindPlayedUsers", 42, 55);
        TabFindPlayedUsers = r40;
        TabTypeEnum r41 = new TabTypeEnum("TabGameAndH5Ent", 43, 56);
        TabGameAndH5Ent = r41;
        TabTypeEnum r42 = new TabTypeEnum("TabListenTogetherEnt", 44, 57);
        TabListenTogetherEnt = r42;
        TabTypeEnum r43 = new TabTypeEnum("TabChannelSpecialEnt", 45, 58);
        TabChannelSpecialEnt = r43;
        TabTypeEnum r44 = new TabTypeEnum("TabRedGemStoneEnt", 46, 59);
        TabRedGemStoneEnt = r44;
        TabTypeEnum r45 = new TabTypeEnum("TabRecommand_3_37", 47, 60);
        TabRecommand_3_37 = r45;
        TabTypeEnum r46 = new TabTypeEnum("TabGameVideo", 48, 61);
        TabGameVideo = r46;
        TabTypeEnum r47 = new TabTypeEnum("TabFriendInRoom", 49, 62);
        TabFriendInRoom = r47;
        TabTypeEnum r48 = new TabTypeEnum("TabGameEvaluateRec", 50, 63);
        TabGameEvaluateRec = r48;
        TabTypeEnum r49 = new TabTypeEnum("TabGameRankMini", 51, 64);
        TabGameRankMini = r49;
        TabTypeEnum r50 = new TabTypeEnum("TabTopPullDown", 52, 65);
        TabTopPullDown = r50;
        TabTypeEnum r51 = new TabTypeEnum("TabTypeGameTagChannels", 53, 66);
        TabTypeGameTagChannels = r51;
        TabTypeEnum r52 = new TabTypeEnum("TabTypeGameNewContent", 54, 67);
        TabTypeGameNewContent = r52;
        TabTypeEnum r53 = new TabTypeEnum("TabTypeDiscoverPeopleForBBS", 55, 68);
        TabTypeDiscoverPeopleForBBS = r53;
        TabTypeEnum r54 = new TabTypeEnum("TabTypeAutoRefreshGame", 56, 69);
        TabTypeAutoRefreshGame = r54;
        TabTypeEnum r55 = new TabTypeEnum("TabTypeMyGame", 57, 70);
        TabTypeMyGame = r55;
        TabTypeEnum r56 = new TabTypeEnum("TabTest1", 58, 1001);
        TabTest1 = r56;
        TabTypeEnum r57 = new TabTypeEnum("TabTest2", 59, 1002);
        TabTest2 = r57;
        TabTypeEnum r58 = new TabTypeEnum("TabTest3", 60, 1003);
        TabTest3 = r58;
        TabTypeEnum r59 = new TabTypeEnum("TabTest4", 61, 1004);
        TabTest4 = r59;
        TabTypeEnum r60 = new TabTypeEnum("TabTest5", 62, 1005);
        TabTest5 = r60;
        TabTypeEnum r61 = new TabTypeEnum("TabTest6", 63, 1006);
        TabTest6 = r61;
        TabTypeEnum r62 = new TabTypeEnum("TabTest7", 64, 1007);
        TabTest7 = r62;
        TabTypeEnum r63 = new TabTypeEnum("TabTest8", 65, 1008);
        TabTest8 = r63;
        TabTypeEnum r64 = new TabTypeEnum("TabTest9", 66, 1009);
        TabTest9 = r64;
        TabTypeEnum r65 = new TabTypeEnum("TabTest10", 67, 1010);
        TabTest10 = r65;
        TabTypeEnum r66 = new TabTypeEnum("TabTypeTodayRec", 68, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        TabTypeTodayRec = r66;
        TabTypeEnum r67 = new TabTypeEnum("TabTypeTodayChannelClassify", 69, 10001);
        TabTypeTodayChannelClassify = r67;
        TabTypeEnum r68 = new TabTypeEnum("TabTypeQuickJoin", 70, 10002);
        TabTypeQuickJoin = r68;
        TabTypeEnum r69 = new TabTypeEnum("TabMLBBOper", 71, 10003);
        TabMLBBOper = r69;
        TabTypeEnum r70 = new TabTypeEnum("TabTypeTodayRecFamily", 72, 10004);
        TabTypeTodayRecFamily = r70;
        TabTypeEnum r71 = new TabTypeEnum("TabTypeTodayBottomMoreFunJump", 73, 10005);
        TabTypeTodayBottomMoreFunJump = r71;
        TabTypeEnum r72 = new TabTypeEnum("TabTypeSocialMatch", 74, 10006);
        TabTypeSocialMatch = r72;
        TabTypeEnum r73 = new TabTypeEnum("TabTypeGamePageRec", 75, 11000);
        TabTypeGamePageRec = r73;
        TabTypeEnum r74 = new TabTypeEnum("TabNewPlayWithFriend", 76, 11001);
        TabNewPlayWithFriend = r74;
        TabTypeEnum r75 = new TabTypeEnum("TabTypeAdvertising", 77, 11002);
        TabTypeAdvertising = r75;
        TabTypeEnum r76 = new TabTypeEnum("UNRECOGNIZED", 78, -1);
        UNRECOGNIZED = r76;
        $VALUES = new TabTypeEnum[]{r0, r1, r3, r5, r6, r8, r10, r12, r4, r2, r14, r13, r15, r7, r11, r9, r16, r17, r18, r19, r110, r20, r111, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76};
        ADAPTER = ProtoAdapter.newEnumAdapter(TabTypeEnum.class);
    }

    private TabTypeEnum(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TabTypeEnum fromValue(int r1) {
        if (r1 == 0) goto L170;
        if (r1 == 1) goto L168;
        if (r1 == 11) goto L166;
        switch(r1) {
            case 13: goto L164;
            case 14: goto L162;
            case 15: goto L160;
            case 16: goto L158;
            case 17: goto L156;
            case 18: goto L154;
            case 19: goto L152;
            case 20: goto L150;
            case 21: goto L148;
            case 22: goto L146;
            case 23: goto L144;
            case 24: goto L142;
            case 25: goto L140;
            case 26: goto L138;
            case 27: goto L136;
            case 28: goto L134;
            case 29: goto L132;
            case 30: goto L130;
            case 31: goto L128;
            case 32: goto L126;
            case 33: goto L124;
            case 34: goto L122;
            case 35: goto L120;
            case 36: goto L118;
            case 37: goto L116;
            case 38: goto L114;
            case 39: goto L112;
            case 40: goto L110;
            case 41: goto L108;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 44: goto L106;
            case 45: goto L104;
            case 46: goto L102;
            case 47: goto L100;
            case 48: goto L98;
            default: goto L9;
        };
    L9:
        switch(r1) {
            case 50: goto L96;
            case 51: goto L94;
            case 52: goto L92;
            case 53: goto L90;
            case 54: goto L88;
            case 55: goto L86;
            case 56: goto L84;
            case 57: goto L82;
            case 58: goto L80;
            case 59: goto L78;
            case 60: goto L76;
            case 61: goto L74;
            case 62: goto L72;
            case 63: goto L70;
            case 64: goto L68;
            case 65: goto L66;
            case 66: goto L64;
            case 67: goto L62;
            case 68: goto L60;
            case 69: goto L58;
            case 70: goto L56;
            default: goto L10;
        };
    L10:
        switch(r1) {
            case 1001: goto L54;
            case 1002: goto L52;
            case 1003: goto L50;
            case 1004: goto L48;
            case 1005: goto L46;
            case 1006: goto L44;
            case 1007: goto L42;
            case 1008: goto L40;
            case 1009: goto L38;
            case 1010: goto L36;
            default: goto L11;
        };
    L11:
        switch(r1) {
            case 10000: goto L34;
            case 10001: goto L32;
            case 10002: goto L30;
            case 10003: goto L28;
            case 10004: goto L26;
            case 10005: goto L24;
            case 10006: goto L22;
            default: goto L12;
        };
    L12:
        switch(r1) {
            case 11000: goto L20;
            case 11001: goto L18;
            case 11002: goto L16;
            default: goto L14;
        };
    L14:
        return UNRECOGNIZED;
    L16:
        return TabTypeAdvertising;
    L18:
        return TabNewPlayWithFriend;
    L20:
        return TabTypeGamePageRec;
    L22:
        return TabTypeSocialMatch;
    L24:
        return TabTypeTodayBottomMoreFunJump;
    L26:
        return TabTypeTodayRecFamily;
    L28:
        return TabMLBBOper;
    L30:
        return TabTypeQuickJoin;
    L32:
        return TabTypeTodayChannelClassify;
    L34:
        return TabTypeTodayRec;
    L36:
        return TabTest10;
    L38:
        return TabTest9;
    L40:
        return TabTest8;
    L42:
        return TabTest7;
    L44:
        return TabTest6;
    L46:
        return TabTest5;
    L48:
        return TabTest4;
    L50:
        return TabTest3;
    L52:
        return TabTest2;
    L54:
        return TabTest1;
    L56:
        return TabTypeMyGame;
    L58:
        return TabTypeAutoRefreshGame;
    L60:
        return TabTypeDiscoverPeopleForBBS;
    L62:
        return TabTypeGameNewContent;
    L64:
        return TabTypeGameTagChannels;
    L66:
        return TabTopPullDown;
    L68:
        return TabGameRankMini;
    L70:
        return TabGameEvaluateRec;
    L72:
        return TabFriendInRoom;
    L74:
        return TabGameVideo;
    L76:
        return TabRecommand_3_37;
    L78:
        return TabRedGemStoneEnt;
    L80:
        return TabChannelSpecialEnt;
    L82:
        return TabListenTogetherEnt;
    L84:
        return TabGameAndH5Ent;
    L86:
        return TabFindPlayedUsers;
    L88:
        return TabRec;
    L90:
        return TabChannelClientEntrance;
    L92:
        return TabNewbieMustPlay_3_19;
    L94:
        return TabHot_3_19;
    L96:
        return TabRankGame;
    L98:
        return TabNewGameRec;
    L100:
        return TabNotPlayRecently;
    L102:
        return TabTagDownloadedButNotPlay;
    L104:
        return TabTagGameRec;
    L106:
        return TabResembleGame;
    L108:
        return TabTagGameAutoFill;
    L110:
        return TabClassify;
    L112:
        return TabDeepLinkBanner;
    L114:
        return TabBBSInvitation;
    L116:
        return TabTalkTopicTag;
    L118:
        return TabTagBannerGame;
    L120:
        return TabGrayTabGames;
    L122:
        return TabTags;
    L124:
        return TabRoomGameSlider;
    L126:
        return TabStandalone;
    L128:
        return TabRoomTab;
    L130:
        return TabBanner;
    L132:
        return TabClassification;
    L134:
        return TabRoomList;
    L136:
        return TabRoomGames;
    L138:
        return TabNearby;
    L140:
        return TabYouMayKnow;
    L142:
        return TabNeverPlayed;
    L144:
        return TabMyFavourite;
    L146:
        return TabHot;
    L148:
        return TabReservation;
    L150:
        return TabNewGame;
    L152:
        return TabGoldcoin;
    L154:
        return TabMoreGame;
    L156:
        return TabNearbyPlaying;
    L158:
        return TabFriendsPlaying;
    L160:
        return TabPlayTime;
    L162:
        return TabNewbieAdvance;
    L164:
        return TabNewbieMustPlay;
    L166:
        return TabClientEnt;
    L168:
        return TabRaw;
    L170:
        return TabNone;
    }

    public static TabTypeEnum valueOf(String r1) {
        return (TabTypeEnum) Enum.valueOf(TabTypeEnum.class, r1);
    }

    public static TabTypeEnum[] values() {
        return (TabTypeEnum[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
