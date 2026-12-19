package net.ihago.rec.srv.home;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import okio.Segment;

/* JADX INFO: loaded from: classes11.dex */
public final enum TabUIType extends Enum<TabUIType> implements WireEnum {
    private static final /* synthetic */ TabUIType[] $VALUES = null;
    public static final ProtoAdapter<TabUIType> ADAPTER = null;
    public static final TabUIType TabUITypeBBSInvitation_people = null;
    public static final TabUIType TabUITypeBBS_DisCoverPeople = null;
    public static final TabUIType TabUITypeBanner = null;
    public static final TabUIType TabUITypeBannerRoom = null;
    public static final TabUIType TabUITypeBannerRoom_User = null;
    public static final TabUIType TabUITypeBigCardBannerGame = null;
    public static final TabUIType TabUITypeButton_n_3 = null;
    public static final TabUIType TabUITypeChannelClassifyTilingSlider = null;
    public static final TabUIType TabUITypeChannelClientEntrance = null;
    public static final TabUIType TabUITypeClientEnt = null;
    public static final TabUIType TabUITypeClient_SingleEnt = null;
    public static final TabUIType TabUITypeCommonSlider = null;
    public static final TabUIType TabUITypeDownloaded = null;
    public static final TabUIType TabUITypeGameBanner = null;
    public static final TabUIType TabUITypeGameGrid_long_1_n_slider = null;
    public static final TabUIType TabUITypeGameTagChannels = null;
    public static final TabUIType TabUITypeGameWithHeaderBanner = null;
    public static final TabUIType TabUITypeGameWithUserAvatar = null;
    public static final TabUIType TabUITypeGold_H5_Act = null;
    public static final TabUIType TabUITypeGrid_1_n_slider = null;
    public static final TabUIType TabUITypeGrid_2_n_slider = null;
    public static final TabUIType TabUITypeGrid_n_2 = null;
    public static final TabUIType TabUITypeGrid_n_2_Withtag = null;
    public static final TabUIType TabUITypeGrid_n_3 = null;
    public static final TabUIType TabUITypeGrid_n_3_Withtag = null;
    public static final TabUIType TabUITypeList_3_n_slider = null;
    public static final TabUIType TabUITypeNews = null;
    public static final TabUIType TabUITypeNone = null;
    public static final TabUIType TabUITypeTagGrid_n_3 = null;
    public static final TabUIType TabUITypeTags = null;
    public static final TabUIType TabUITypeTagsDefaultUI = null;
    public static final TabUIType TabUITypeTagsGameList = null;
    public static final TabUIType TabUITypeTalkTopicTag = null;
    public static final TabUIType TabUITypeTopPullDown = null;
    public static final TabUIType TabUITypeUsualGame = null;
    public static final TabUIType TabUIType_Advertising_High = null;
    public static final TabUIType TabUIType_Advertising_Low = null;
    public static final TabUIType TabUIType_DoubleItemBanner = null;
    public static final TabUIType TabUIType_ForYouFamilyRec = null;
    public static final TabUIType TabUIType_Game_Itemx3 = null;
    public static final TabUIType TabUIType_GoidCoin_Grade = null;
    public static final TabUIType TabUIType_MLBBOper = null;
    public static final TabUIType TabUIType_QuickJoin = null;
    public static final TabUIType TabUIType_Social_Match = null;
    public static final TabUIType TabUIType_Today_Bottom_MoreFun = null;
    public static final TabUIType TabUIType_Today_ChannelClassify_Ent = null;
    public static final TabUIType TabUIType_Today_ChannelClassify_User_BigAvatar = null;
    public static final TabUIType TabUIType_Today_ForYouRec = null;
    public static final TabUIType TabUIType_Today_ForYouRecWithoutTag = null;
    public static final TabUIType TabUIType_Today_ForYouRec_nx3 = null;
    public static final TabUIType TabUIType_Today_GoldCoin = null;
    public static final TabUIType TabUIType_Today_MLBB_Card = null;
    public static final TabUIType TabUIType_Today_MLBB_Card_BigIcon = null;
    public static final TabUIType TabUIType_Today_PartyFun_sideslip_LittleModule = null;
    public static final TabUIType TabUIType_Today_RecFamily_Channel_reception = null;
    public static final TabUIType TabYUTYoe_Today_RecFamily_List = null;
    public static final TabUIType UNRECOGNIZED = null;
    private final int value;

    static {
        TabUIType r0 = new TabUIType("TabUITypeNone", 0, 0);
        TabUITypeNone = r0;
        TabUIType r1 = new TabUIType("TabUITypeBanner", 1, 1);
        TabUITypeBanner = r1;
        TabUIType r3 = new TabUIType("TabUITypeGrid_n_2", 2, 2);
        TabUITypeGrid_n_2 = r3;
        TabUIType r5 = new TabUIType("TabUITypeGrid_n_3", 3, 3);
        TabUITypeGrid_n_3 = r5;
        TabUIType r7 = new TabUIType("TabUITypeButton_n_3", 4, 4);
        TabUITypeButton_n_3 = r7;
        TabUIType r9 = new TabUIType("TabUITypeBannerRoom", 5, 5);
        TabUITypeBannerRoom = r9;
        TabUIType r11 = new TabUIType("TabUITypeClientEnt", 6, 6);
        TabUITypeClientEnt = r11;
        TabUIType r13 = new TabUIType("TabUITypeNews", 7, 7);
        TabUITypeNews = r13;
        TabUIType r15 = new TabUIType("TabUITypeUsualGame", 8, 8);
        TabUITypeUsualGame = r15;
        TabUIType r14 = new TabUIType("TabUITypeCommonSlider", 9, 9);
        TabUITypeCommonSlider = r14;
        TabUIType r12 = new TabUIType("TabUITypeDownloaded", 10, 10);
        TabUITypeDownloaded = r12;
        TabUIType r10 = new TabUIType("TabUITypeTags", 11, 11);
        TabUITypeTags = r10;
        TabUIType r8 = new TabUIType("TabUITypeGameBanner", 12, 12);
        TabUITypeGameBanner = r8;
        TabUIType r6 = new TabUIType("TabUITypeGameWithHeaderBanner", 13, 13);
        TabUITypeGameWithHeaderBanner = r6;
        TabUIType r4 = new TabUIType("TabUITypeGrid_n_2_Withtag", 14, 14);
        TabUITypeGrid_n_2_Withtag = r4;
        TabUIType r2 = new TabUIType("TabUITypeGrid_n_3_Withtag", 15, 15);
        TabUITypeGrid_n_3_Withtag = r2;
        TabUIType r16 = new TabUIType("TabUITypeGold_H5_Act", 16, 16);
        TabUITypeGold_H5_Act = r16;
        TabUIType r17 = new TabUIType("TabUITypeTalkTopicTag", 17, 17);
        TabUITypeTalkTopicTag = r17;
        TabUIType r18 = new TabUIType("TabUITypeBBSInvitation_people", 18, 18);
        TabUITypeBBSInvitation_people = r18;
        TabUIType r19 = new TabUIType("TabUITypeBannerRoom_User", 19, 19);
        TabUITypeBannerRoom_User = r19;
        TabUIType r20 = new TabUIType("TabUITypeGrid_2_n_slider", 20, 20);
        TabUITypeGrid_2_n_slider = r20;
        TabUIType r21 = new TabUIType("TabUITypeGrid_1_n_slider", 21, 21);
        TabUITypeGrid_1_n_slider = r21;
        TabUIType r22 = new TabUIType("TabUITypeList_3_n_slider", 22, 22);
        TabUITypeList_3_n_slider = r22;
        TabUIType r23 = new TabUIType("TabUITypeBigCardBannerGame", 23, 25);
        TabUITypeBigCardBannerGame = r23;
        TabUIType r24 = new TabUIType("TabUITypeTagGrid_n_3", 24, 26);
        TabUITypeTagGrid_n_3 = r24;
        TabUIType r25 = new TabUIType("TabUITypeGameGrid_long_1_n_slider", 25, 28);
        TabUITypeGameGrid_long_1_n_slider = r25;
        TabUIType r26 = new TabUIType("TabUITypeChannelClientEntrance", 26, 29);
        TabUITypeChannelClientEntrance = r26;
        TabUIType r27 = new TabUIType("TabUITypeChannelClassifyTilingSlider", 27, 30);
        TabUITypeChannelClassifyTilingSlider = r27;
        TabUIType r28 = new TabUIType("TabUITypeTopPullDown", 28, 31);
        TabUITypeTopPullDown = r28;
        TabUIType r29 = new TabUIType("TabUITypeGameTagChannels", 29, 32);
        TabUITypeGameTagChannels = r29;
        TabUIType r30 = new TabUIType("TabUITypeTagsDefaultUI", 30, 33);
        TabUITypeTagsDefaultUI = r30;
        TabUIType r31 = new TabUIType("TabUITypeTagsGameList", 31, 34);
        TabUITypeTagsGameList = r31;
        TabUIType r32 = new TabUIType("TabUITypeGameWithUserAvatar", 32, 35);
        TabUITypeGameWithUserAvatar = r32;
        TabUIType r33 = new TabUIType("TabUITypeBBS_DisCoverPeople", 33, 36);
        TabUITypeBBS_DisCoverPeople = r33;
        TabUIType r34 = new TabUIType("TabUIType_GoidCoin_Grade", 34, 37);
        TabUIType_GoidCoin_Grade = r34;
        TabUIType r35 = new TabUIType("TabUIType_Today_ForYouRec", 35, 1000);
        TabUIType_Today_ForYouRec = r35;
        TabUIType r36 = new TabUIType("TabUIType_Today_GoldCoin", 36, 1001);
        TabUIType_Today_GoldCoin = r36;
        TabUIType r37 = new TabUIType("TabUIType_Today_ChannelClassify_Ent", 37, 1002);
        TabUIType_Today_ChannelClassify_Ent = r37;
        TabUIType r38 = new TabUIType("TabUITypeClient_SingleEnt", 38, 10003);
        TabUITypeClient_SingleEnt = r38;
        TabUIType r39 = new TabUIType("TabUIType_Today_ForYouRecWithoutTag", 39, 1003);
        TabUIType_Today_ForYouRecWithoutTag = r39;
        TabUIType r40 = new TabUIType("TabUIType_QuickJoin", 40, 1004);
        TabUIType_QuickJoin = r40;
        TabUIType r41 = new TabUIType("TabUIType_MLBBOper", 41, 1005);
        TabUIType_MLBBOper = r41;
        TabUIType r42 = new TabUIType("TabUIType_DoubleItemBanner", 42, 1006);
        TabUIType_DoubleItemBanner = r42;
        TabUIType r43 = new TabUIType("TabUIType_ForYouFamilyRec", 43, 1007);
        TabUIType_ForYouFamilyRec = r43;
        TabUIType r44 = new TabUIType("TabUIType_Today_ChannelClassify_User_BigAvatar", 44, 1008);
        TabUIType_Today_ChannelClassify_User_BigAvatar = r44;
        TabUIType r45 = new TabUIType("TabYUTYoe_Today_RecFamily_List", 45, 1009);
        TabYUTYoe_Today_RecFamily_List = r45;
        TabUIType r46 = new TabUIType("TabUIType_Today_ForYouRec_nx3", 46, 1010);
        TabUIType_Today_ForYouRec_nx3 = r46;
        TabUIType r47 = new TabUIType("TabUIType_Today_MLBB_Card", 47, 1011);
        TabUIType_Today_MLBB_Card = r47;
        TabUIType r48 = new TabUIType("TabUIType_Today_PartyFun_sideslip_LittleModule", 48, 1022);
        TabUIType_Today_PartyFun_sideslip_LittleModule = r48;
        TabUIType r49 = new TabUIType("TabUIType_Today_Bottom_MoreFun", 49, 1023);
        TabUIType_Today_Bottom_MoreFun = r49;
        TabUIType r50 = new TabUIType("TabUIType_Social_Match", 50, Segment.SHARE_MINIMUM);
        TabUIType_Social_Match = r50;
        TabUIType r51 = new TabUIType("TabUIType_Today_MLBB_Card_BigIcon", 51, 1025);
        TabUIType_Today_MLBB_Card_BigIcon = r51;
        TabUIType r52 = new TabUIType("TabUIType_Today_RecFamily_Channel_reception", 52, 1026);
        TabUIType_Today_RecFamily_Channel_reception = r52;
        TabUIType r53 = new TabUIType("TabUIType_Game_Itemx3", 53, 1100);
        TabUIType_Game_Itemx3 = r53;
        TabUIType r54 = new TabUIType("TabUIType_Advertising_High", 54, 1101);
        TabUIType_Advertising_High = r54;
        TabUIType r55 = new TabUIType("TabUIType_Advertising_Low", 55, 1102);
        TabUIType_Advertising_Low = r55;
        TabUIType r56 = new TabUIType("UNRECOGNIZED", 56, -1);
        UNRECOGNIZED = r56;
        $VALUES = new TabUIType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56};
        ADAPTER = ProtoAdapter.newEnumAdapter(TabUIType.class);
    }

    private TabUIType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static TabUIType fromValue(int r1) {
        if (r1 == 25) goto L126;
        if (r1 == 26) goto L124;
        if (r1 == 10003) goto L122;
        switch(r1) {
            case 0: goto L120;
            case 1: goto L118;
            case 2: goto L116;
            case 3: goto L114;
            case 4: goto L112;
            case 5: goto L110;
            case 6: goto L108;
            case 7: goto L106;
            case 8: goto L104;
            case 9: goto L102;
            case 10: goto L100;
            case 11: goto L98;
            case 12: goto L96;
            case 13: goto L94;
            case 14: goto L92;
            case 15: goto L90;
            case 16: goto L88;
            case 17: goto L86;
            case 18: goto L84;
            case 19: goto L82;
            case 20: goto L80;
            case 21: goto L78;
            case 22: goto L76;
            default: goto L9;
        };
    L9:
        switch(r1) {
            case 28: goto L74;
            case 29: goto L72;
            case 30: goto L70;
            case 31: goto L68;
            case 32: goto L66;
            case 33: goto L64;
            case 34: goto L62;
            case 35: goto L60;
            case 36: goto L58;
            case 37: goto L56;
            default: goto L10;
        };
    L10:
        switch(r1) {
            case 1000: goto L54;
            case 1001: goto L52;
            case 1002: goto L50;
            case 1003: goto L48;
            case 1004: goto L46;
            case 1005: goto L44;
            case 1006: goto L42;
            case 1007: goto L40;
            case 1008: goto L38;
            case 1009: goto L36;
            case 1010: goto L34;
            case 1011: goto L32;
            default: goto L11;
        };
    L11:
        switch(r1) {
            case 1022: goto L30;
            case 1023: goto L28;
            case 1024: goto L26;
            case 1025: goto L24;
            case 1026: goto L22;
            default: goto L12;
        };
    L12:
        switch(r1) {
            case 1100: goto L20;
            case 1101: goto L18;
            case 1102: goto L16;
            default: goto L14;
        };
    L14:
        return UNRECOGNIZED;
    L16:
        return TabUIType_Advertising_Low;
    L18:
        return TabUIType_Advertising_High;
    L20:
        return TabUIType_Game_Itemx3;
    L22:
        return TabUIType_Today_RecFamily_Channel_reception;
    L24:
        return TabUIType_Today_MLBB_Card_BigIcon;
    L26:
        return TabUIType_Social_Match;
    L28:
        return TabUIType_Today_Bottom_MoreFun;
    L30:
        return TabUIType_Today_PartyFun_sideslip_LittleModule;
    L32:
        return TabUIType_Today_MLBB_Card;
    L34:
        return TabUIType_Today_ForYouRec_nx3;
    L36:
        return TabYUTYoe_Today_RecFamily_List;
    L38:
        return TabUIType_Today_ChannelClassify_User_BigAvatar;
    L40:
        return TabUIType_ForYouFamilyRec;
    L42:
        return TabUIType_DoubleItemBanner;
    L44:
        return TabUIType_MLBBOper;
    L46:
        return TabUIType_QuickJoin;
    L48:
        return TabUIType_Today_ForYouRecWithoutTag;
    L50:
        return TabUIType_Today_ChannelClassify_Ent;
    L52:
        return TabUIType_Today_GoldCoin;
    L54:
        return TabUIType_Today_ForYouRec;
    L56:
        return TabUIType_GoidCoin_Grade;
    L58:
        return TabUITypeBBS_DisCoverPeople;
    L60:
        return TabUITypeGameWithUserAvatar;
    L62:
        return TabUITypeTagsGameList;
    L64:
        return TabUITypeTagsDefaultUI;
    L66:
        return TabUITypeGameTagChannels;
    L68:
        return TabUITypeTopPullDown;
    L70:
        return TabUITypeChannelClassifyTilingSlider;
    L72:
        return TabUITypeChannelClientEntrance;
    L74:
        return TabUITypeGameGrid_long_1_n_slider;
    L76:
        return TabUITypeList_3_n_slider;
    L78:
        return TabUITypeGrid_1_n_slider;
    L80:
        return TabUITypeGrid_2_n_slider;
    L82:
        return TabUITypeBannerRoom_User;
    L84:
        return TabUITypeBBSInvitation_people;
    L86:
        return TabUITypeTalkTopicTag;
    L88:
        return TabUITypeGold_H5_Act;
    L90:
        return TabUITypeGrid_n_3_Withtag;
    L92:
        return TabUITypeGrid_n_2_Withtag;
    L94:
        return TabUITypeGameWithHeaderBanner;
    L96:
        return TabUITypeGameBanner;
    L98:
        return TabUITypeTags;
    L100:
        return TabUITypeDownloaded;
    L102:
        return TabUITypeCommonSlider;
    L104:
        return TabUITypeUsualGame;
    L106:
        return TabUITypeNews;
    L108:
        return TabUITypeClientEnt;
    L110:
        return TabUITypeBannerRoom;
    L112:
        return TabUITypeButton_n_3;
    L114:
        return TabUITypeGrid_n_3;
    L116:
        return TabUITypeGrid_n_2;
    L118:
        return TabUITypeBanner;
    L120:
        return TabUITypeNone;
    L122:
        return TabUITypeClient_SingleEnt;
    L124:
        return TabUITypeTagGrid_n_3;
    L126:
        return TabUITypeBigCardBannerGame;
    }

    public static TabUIType valueOf(String r1) {
        return (TabUIType) Enum.valueOf(TabUIType.class, r1);
    }

    public static TabUIType[] values() {
        return (TabUIType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
