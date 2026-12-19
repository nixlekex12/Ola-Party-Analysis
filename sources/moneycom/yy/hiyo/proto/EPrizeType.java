package moneycom.yy.hiyo.proto;

import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum EPrizeType extends Enum<EPrizeType> implements WireEnum {
    private static final /* synthetic */ EPrizeType[] $VALUES = null;
    public static final ProtoAdapter<EPrizeType> ADAPTER = null;
    public static final EPrizeType CommodityTypeAIPropTime = null;
    public static final EPrizeType CommodityTypeAstroMembership = null;
    public static final EPrizeType CommodityTypeAstroPowerPoint = null;
    public static final EPrizeType CommodityTypeCoinMallCurrency = null;
    public static final EPrizeType CommodityTypeCustom = null;
    public static final EPrizeType CommodityTypeCustomFace = null;
    public static final EPrizeType CommodityTypeCustomTime = null;
    public static final EPrizeType CommodityTypeEmpty = null;
    public static final EPrizeType CommodityTypeFurnitureCoupon = null;
    public static final EPrizeType CommodityTypeGameProp = null;
    public static final EPrizeType CommodityTypeGamePropLudo = null;
    public static final EPrizeType CommodityTypeGamePropLudoTime = null;
    public static final EPrizeType CommodityTypeGamePropTime = null;
    public static final EPrizeType CommodityTypeGeneralProp = null;
    public static final EPrizeType CommodityTypeHMProp = null;
    public static final EPrizeType CommodityTypeInfunActiveGift = null;
    public static final EPrizeType CommodityTypeInfunBigEmoji = null;
    public static final EPrizeType CommodityTypeInfunChatBubble = null;
    public static final EPrizeType CommodityTypeInfunCurrency = null;
    public static final EPrizeType CommodityTypeInfunGameplayPrivilege = null;
    public static final EPrizeType CommodityTypeInfunGift = null;
    public static final EPrizeType CommodityTypeInfunHeadIcon = null;
    public static final EPrizeType CommodityTypeInfunInShow = null;
    public static final EPrizeType CommodityTypeInfunMemberExp = null;
    public static final EPrizeType CommodityTypeInfunMicWave = null;
    public static final EPrizeType CommodityTypeInfunRoomBgPic = null;
    public static final EPrizeType CommodityTypeInfunRoomCover = null;
    public static final EPrizeType CommodityTypeInfunRoomFrame = null;
    public static final EPrizeType CommodityTypeInfunRoomLabel = null;
    public static final EPrizeType CommodityTypeInfunRoomScore = null;
    public static final EPrizeType CommodityTypeLabel = null;
    public static final EPrizeType CommodityTypeMakeUp = null;
    public static final EPrizeType CommodityTypeMallCoupon = null;
    public static final EPrizeType CommodityTypeMembershipPack = null;
    public static final EPrizeType CommodityTypeMotion = null;
    public static final EPrizeType CommodityTypeMount = null;
    public static final EPrizeType CommodityTypePalette = null;
    public static final EPrizeType CommodityTypePersonalDecorate = null;
    public static final EPrizeType CommodityTypeRoomPermission = null;
    public static final EPrizeType CommodityTypeRoomSeat = null;
    public static final EPrizeType CommodityTypeScene = null;
    public static final EPrizeType CommodityTypeSceneDecorate = null;
    public static final EPrizeType EPrizeBigEmoji = null;
    public static final EPrizeType EPrizeBigEmojiPiece = null;
    public static final EPrizeType EPrizeChatBubble = null;
    public static final EPrizeType EPrizeChatbubblePiece = null;
    public static final EPrizeType EPrizeCoffersDiamond = null;
    public static final EPrizeType EPrizeConsumeCoupon = null;
    public static final EPrizeType EPrizeCoupon = null;
    public static final EPrizeType EPrizeCustom = null;
    public static final EPrizeType EPrizeCustomTime = null;
    public static final EPrizeType EPrizeDailyDrawCoupon = null;
    public static final EPrizeType EPrizeDiamond = null;
    public static final EPrizeType EPrizeDiyPush = null;
    public static final EPrizeType EPrizeEmojiGashaponTicket = null;
    public static final EPrizeType EPrizeEmpty = null;
    public static final EPrizeType EPrizeFamilyReward = null;
    public static final EPrizeType EPrizeGameCoin = null;
    public static final EPrizeType EPrizeGift = null;
    public static final EPrizeType EPrizeGiftEffect = null;
    public static final EPrizeType EPrizeHagoGold = null;
    public static final EPrizeType EPrizeHammer = null;
    public static final EPrizeType EPrizeHat = null;
    public static final EPrizeType EPrizeHeadIcon = null;
    public static final EPrizeType EPrizeHeadIconPiece = null;
    public static final EPrizeType EPrizeInShow = null;
    public static final EPrizeType EPrizeInshowPiece = null;
    public static final EPrizeType EPrizeLevelQuickedCard = null;
    public static final EPrizeType EPrizeLiveCoverLabel = null;
    public static final EPrizeType EPrizeLuckyCard = null;
    public static final EPrizeType EPrizeMask = null;
    public static final EPrizeType EPrizeMaskPiece = null;
    public static final EPrizeType EPrizeMedal = null;
    public static final EPrizeType EPrizeMedalPiece = null;
    public static final EPrizeType EPrizeMicDynamic = null;
    public static final EPrizeType EPrizeMicIDMark = null;
    public static final EPrizeType EPrizeNobleExpCard = null;
    public static final EPrizeType EPrizeNone = null;
    public static final EPrizeType EPrizePackage = null;
    public static final EPrizeType EPrizePayLevelPower = null;
    public static final EPrizeType EPrizePayLevelScore = null;
    public static final EPrizeType EPrizePrivilegeMallTicket = null;
    public static final EPrizeType EPrizePrivilegePack = null;
    public static final EPrizeType EPrizeRechargePoint = null;
    public static final EPrizeType EPrizeRedPacket = null;
    public static final EPrizeType EPrizeRoomBGPiece = null;
    public static final EPrizeType EPrizeRoomBgPic = null;
    public static final EPrizeType EPrizeRoomCoverFrame = null;
    public static final EPrizeType EPrizeSVIPScore = null;
    public static final EPrizeType EPrizeShout = null;
    public static final EPrizeType EPrizeSvipvnScore = null;
    public static final EPrizeType EPrizeThemeRoomCard = null;
    public static final EPrizeType EPrizeUserCardBg = null;
    public static final EPrizeType EPrizeUserLevelScore = null;
    public static final EPrizeType EPrizeWheat = null;
    public static final EPrizeType UNRECOGNIZED = null;
    private final int value;

    static {
        EPrizeType r0 = new EPrizeType("EPrizeNone", 0, 0);
        EPrizeNone = r0;
        EPrizeType r1 = new EPrizeType("EPrizeHeadIcon", 1, 1);
        EPrizeHeadIcon = r1;
        EPrizeType r3 = new EPrizeType("EPrizeMedal", 2, 2);
        EPrizeMedal = r3;
        EPrizeType r5 = new EPrizeType("EPrizeInShow", 3, 3);
        EPrizeInShow = r5;
        EPrizeType r7 = new EPrizeType("EPrizePrivilegePack", 4, 4);
        EPrizePrivilegePack = r7;
        EPrizeType r9 = new EPrizeType("EPrizeGift", 5, 5);
        EPrizeGift = r9;
        EPrizeType r11 = new EPrizeType("EPrizeLuckyCard", 6, 6);
        EPrizeLuckyCard = r11;
        EPrizeType r13 = new EPrizeType("EPrizeDiamond", 7, 7);
        EPrizeDiamond = r13;
        EPrizeType r15 = new EPrizeType("EPrizeHagoGold", 8, 8);
        EPrizeHagoGold = r15;
        EPrizeType r14 = new EPrizeType("EPrizeRoomBgPic", 9, 9);
        EPrizeRoomBgPic = r14;
        EPrizeType r12 = new EPrizeType("EPrizeBigEmoji", 10, 10);
        EPrizeBigEmoji = r12;
        EPrizeType r10 = new EPrizeType("EPrizeCoupon", 11, 11);
        EPrizeCoupon = r10;
        EPrizeType r8 = new EPrizeType("EPrizeChatBubble", 12, 12);
        EPrizeChatBubble = r8;
        EPrizeType r6 = new EPrizeType("EPrizeMask", 13, 13);
        EPrizeMask = r6;
        EPrizeType r4 = new EPrizeType("EPrizeHammer", 14, 14);
        EPrizeHammer = r4;
        EPrizeType r2 = new EPrizeType("EPrizePrivilegeMallTicket", 15, 15);
        EPrizePrivilegeMallTicket = r2;
        EPrizeType r16 = new EPrizeType("EPrizePayLevelScore", 16, 16);
        EPrizePayLevelScore = r16;
        EPrizeType r17 = new EPrizeType("EPrizeSVIPScore", 17, 17);
        EPrizeSVIPScore = r17;
        EPrizeType r18 = new EPrizeType("EPrizeRedPacket", 18, 18);
        EPrizeRedPacket = r18;
        EPrizeType r19 = new EPrizeType("EPrizeGameCoin", 19, 19);
        EPrizeGameCoin = r19;
        EPrizeType r20 = new EPrizeType("EPrizeDailyDrawCoupon", 20, 20);
        EPrizeDailyDrawCoupon = r20;
        EPrizeType r21 = new EPrizeType("EPrizePayLevelPower", 21, 21);
        EPrizePayLevelPower = r21;
        EPrizeType r22 = new EPrizeType("EPrizeSvipvnScore", 22, 22);
        EPrizeSvipvnScore = r22;
        EPrizeType r23 = new EPrizeType("EPrizeDiyPush", 23, 23);
        EPrizeDiyPush = r23;
        EPrizeType r24 = new EPrizeType("EPrizePackage", 24, 24);
        EPrizePackage = r24;
        EPrizeType r25 = new EPrizeType("EPrizeUserCardBg", 25, 25);
        EPrizeUserCardBg = r25;
        EPrizeType r26 = new EPrizeType("EPrizeShout", 26, 26);
        EPrizeShout = r26;
        EPrizeType r27 = new EPrizeType("EPrizeCoffersDiamond", 27, 27);
        EPrizeCoffersDiamond = r27;
        EPrizeType r28 = new EPrizeType("EPrizeNobleExpCard", 28, 28);
        EPrizeNobleExpCard = r28;
        EPrizeType r29 = new EPrizeType("EPrizeLevelQuickedCard", 29, 29);
        EPrizeLevelQuickedCard = r29;
        EPrizeType r30 = new EPrizeType("EPrizeEmojiGashaponTicket", 30, 30);
        EPrizeEmojiGashaponTicket = r30;
        EPrizeType r31 = new EPrizeType("EPrizeUserLevelScore", 31, 31);
        EPrizeUserLevelScore = r31;
        EPrizeType r32 = new EPrizeType("EPrizeFamilyReward", 32, 32);
        EPrizeFamilyReward = r32;
        EPrizeType r33 = new EPrizeType("EPrizeGiftEffect", 33, 33);
        EPrizeGiftEffect = r33;
        EPrizeType r34 = new EPrizeType("EPrizeHat", 34, 34);
        EPrizeHat = r34;
        EPrizeType r35 = new EPrizeType("EPrizeRechargePoint", 35, 35);
        EPrizeRechargePoint = r35;
        EPrizeType r36 = new EPrizeType("EPrizeWheat", 36, 36);
        EPrizeWheat = r36;
        EPrizeType r37 = new EPrizeType("EPrizeLiveCoverLabel", 37, 37);
        EPrizeLiveCoverLabel = r37;
        EPrizeType r38 = new EPrizeType("EPrizeThemeRoomCard", 38, 38);
        EPrizeThemeRoomCard = r38;
        EPrizeType r39 = new EPrizeType("EPrizeMicDynamic", 39, 39);
        EPrizeMicDynamic = r39;
        EPrizeType r40 = new EPrizeType("EPrizeMicIDMark", 40, 40);
        EPrizeMicIDMark = r40;
        EPrizeType r41 = new EPrizeType("EPrizeConsumeCoupon", 41, 41);
        EPrizeConsumeCoupon = r41;
        EPrizeType r42 = new EPrizeType("EPrizeRoomCoverFrame", 42, 42);
        EPrizeRoomCoverFrame = r42;
        EPrizeType r43 = new EPrizeType("EPrizeEmpty", 43, 100);
        EPrizeEmpty = r43;
        EPrizeType r44 = new EPrizeType("EPrizeHeadIconPiece", 44, 101);
        EPrizeHeadIconPiece = r44;
        EPrizeType r45 = new EPrizeType("EPrizeMedalPiece", 45, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        EPrizeMedalPiece = r45;
        EPrizeType r46 = new EPrizeType("EPrizeInshowPiece", 46, 103);
        EPrizeInshowPiece = r46;
        EPrizeType r47 = new EPrizeType("EPrizeRoomBGPiece", 47, 109);
        EPrizeRoomBGPiece = r47;
        EPrizeType r48 = new EPrizeType("EPrizeBigEmojiPiece", 48, 110);
        EPrizeBigEmojiPiece = r48;
        EPrizeType r49 = new EPrizeType("EPrizeChatbubblePiece", 49, 112);
        EPrizeChatbubblePiece = r49;
        EPrizeType r50 = new EPrizeType("EPrizeMaskPiece", 50, 113);
        EPrizeMaskPiece = r50;
        EPrizeType r51 = new EPrizeType("EPrizeCustom", 51, 1000);
        EPrizeCustom = r51;
        EPrizeType r52 = new EPrizeType("EPrizeCustomTime", 52, 1001);
        EPrizeCustomTime = r52;
        EPrizeType r53 = new EPrizeType("CommodityTypePersonalDecorate", 53, 500);
        CommodityTypePersonalDecorate = r53;
        EPrizeType r54 = new EPrizeType("CommodityTypeSceneDecorate", 54, 501);
        CommodityTypeSceneDecorate = r54;
        EPrizeType r55 = new EPrizeType("CommodityTypeGeneralProp", 55, 502);
        CommodityTypeGeneralProp = r55;
        EPrizeType r56 = new EPrizeType("CommodityTypeMount", 56, 503);
        CommodityTypeMount = r56;
        EPrizeType r57 = new EPrizeType("CommodityTypeMakeUp", 57, 504);
        CommodityTypeMakeUp = r57;
        EPrizeType r58 = new EPrizeType("CommodityTypeMotion", 58, 505);
        CommodityTypeMotion = r58;
        EPrizeType r59 = new EPrizeType("CommodityTypeScene", 59, 506);
        CommodityTypeScene = r59;
        EPrizeType r60 = new EPrizeType("CommodityTypeFurnitureCoupon", 60, 507);
        CommodityTypeFurnitureCoupon = r60;
        EPrizeType r61 = new EPrizeType("CommodityTypeMembershipPack", 61, 508);
        CommodityTypeMembershipPack = r61;
        EPrizeType r62 = new EPrizeType("CommodityTypeMallCoupon", 62, 509);
        CommodityTypeMallCoupon = r62;
        EPrizeType r63 = new EPrizeType("CommodityTypeCustomFace", 63, 510);
        CommodityTypeCustomFace = r63;
        EPrizeType r64 = new EPrizeType("CommodityTypeRoomSeat", 64, 511);
        CommodityTypeRoomSeat = r64;
        EPrizeType r65 = new EPrizeType("CommodityTypeCoinMallCurrency", 65, 512);
        CommodityTypeCoinMallCurrency = r65;
        EPrizeType r66 = new EPrizeType("CommodityTypeHMProp", 66, 513);
        CommodityTypeHMProp = r66;
        EPrizeType r67 = new EPrizeType("CommodityTypeRoomPermission", 67, 514);
        CommodityTypeRoomPermission = r67;
        EPrizeType r68 = new EPrizeType("CommodityTypeAIPropTime", 68, 515);
        CommodityTypeAIPropTime = r68;
        EPrizeType r69 = new EPrizeType("CommodityTypeGameProp", 69, 517);
        CommodityTypeGameProp = r69;
        EPrizeType r70 = new EPrizeType("CommodityTypeGamePropTime", 70, 518);
        CommodityTypeGamePropTime = r70;
        EPrizeType r71 = new EPrizeType("CommodityTypeCustom", 71, 2500);
        CommodityTypeCustom = r71;
        EPrizeType r72 = new EPrizeType("CommodityTypeCustomTime", 72, 2501);
        CommodityTypeCustomTime = r72;
        EPrizeType r73 = new EPrizeType("CommodityTypeEmpty", 73, 2600);
        CommodityTypeEmpty = r73;
        EPrizeType r74 = new EPrizeType("CommodityTypeLabel", 74, 3000);
        CommodityTypeLabel = r74;
        EPrizeType r75 = new EPrizeType("CommodityTypePalette", 75, AdError.MEDIATION_ERROR_CODE);
        CommodityTypePalette = r75;
        EPrizeType r76 = new EPrizeType("CommodityTypeGamePropLudo", 76, JosStatusCodes.RTN_CODE_NO_SUPPORT_JOS);
        CommodityTypeGamePropLudo = r76;
        EPrizeType r77 = new EPrizeType("CommodityTypeGamePropLudoTime", 77, JosStatusCodes.RNT_CODE_NO_JOS_INFO);
        CommodityTypeGamePropLudoTime = r77;
        EPrizeType r78 = new EPrizeType("CommodityTypeAstroMembership", 78, 11000);
        CommodityTypeAstroMembership = r78;
        EPrizeType r79 = new EPrizeType("CommodityTypeAstroPowerPoint", 79, 11001);
        CommodityTypeAstroPowerPoint = r79;
        EPrizeType r80 = new EPrizeType("CommodityTypeInfunRoomLabel", 80, 12000);
        CommodityTypeInfunRoomLabel = r80;
        EPrizeType r81 = new EPrizeType("CommodityTypeInfunCurrency", 81, 12001);
        CommodityTypeInfunCurrency = r81;
        EPrizeType r82 = new EPrizeType("CommodityTypeInfunHeadIcon", 82, 12002);
        CommodityTypeInfunHeadIcon = r82;
        EPrizeType r83 = new EPrizeType("CommodityTypeInfunInShow", 83, 12003);
        CommodityTypeInfunInShow = r83;
        EPrizeType r84 = new EPrizeType("CommodityTypeInfunChatBubble", 84, 12004);
        CommodityTypeInfunChatBubble = r84;
        EPrizeType r85 = new EPrizeType("CommodityTypeInfunRoomBgPic", 85, 12005);
        CommodityTypeInfunRoomBgPic = r85;
        EPrizeType r86 = new EPrizeType("CommodityTypeInfunBigEmoji", 86, 12006);
        CommodityTypeInfunBigEmoji = r86;
        EPrizeType r87 = new EPrizeType("CommodityTypeInfunMicWave", 87, 12007);
        CommodityTypeInfunMicWave = r87;
        EPrizeType r88 = new EPrizeType("CommodityTypeInfunMemberExp", 88, 12008);
        CommodityTypeInfunMemberExp = r88;
        EPrizeType r89 = new EPrizeType("CommodityTypeInfunRoomScore", 89, 12009);
        CommodityTypeInfunRoomScore = r89;
        EPrizeType r90 = new EPrizeType("CommodityTypeInfunGift", 90, 12010);
        CommodityTypeInfunGift = r90;
        EPrizeType r91 = new EPrizeType("CommodityTypeInfunActiveGift", 91, 12011);
        CommodityTypeInfunActiveGift = r91;
        EPrizeType r92 = new EPrizeType("CommodityTypeInfunGameplayPrivilege", 92, 12012);
        CommodityTypeInfunGameplayPrivilege = r92;
        EPrizeType r93 = new EPrizeType("CommodityTypeInfunRoomCover", 93, 12013);
        CommodityTypeInfunRoomCover = r93;
        EPrizeType r94 = new EPrizeType("CommodityTypeInfunRoomFrame", 94, 12014);
        CommodityTypeInfunRoomFrame = r94;
        EPrizeType r95 = new EPrizeType("UNRECOGNIZED", 95, -1);
        UNRECOGNIZED = r95;
        $VALUES = new EPrizeType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95};
        ADAPTER = ProtoAdapter.newEnumAdapter(EPrizeType.class);
    }

    private EPrizeType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static EPrizeType fromValue(int r1) {
        if (r1 == 0) goto L239;
        if (r1 == 1) goto L237;
        if (r1 == 2) goto L235;
        if (r1 == 3) goto L233;
        if (r1 == 4) goto L231;
        if (r1 == 5) goto L229;
        if (r1 == 6) goto L227;
        if (r1 == 7) goto L225;
        if (r1 == 109) goto L223;
        if (r1 == 110) goto L221;
        if (r1 == 112) goto L219;
        if (r1 == 113) goto L217;
        if (r1 == 517) goto L215;
        if (r1 == 518) goto L213;
        if (r1 == 1000) goto L211;
        if (r1 == 1001) goto L209;
        if (r1 == 2500) goto L207;
        if (r1 == 2501) goto L205;
        if (r1 == 3000) goto L203;
        if (r1 == 3001) goto L201;
        if (r1 == 8001) goto L199;
        if (r1 == 8002) goto L197;
        switch(r1) {
            case 7: goto L225;
            case 8: goto L195;
            case 9: goto L193;
            case 10: goto L191;
            case 11: goto L189;
            case 12: goto L187;
            case 13: goto L185;
            case 14: goto L183;
            case 15: goto L181;
            case 16: goto L179;
            case 17: goto L177;
            case 18: goto L175;
            case 19: goto L173;
            case 20: goto L171;
            case 21: goto L169;
            case 22: goto L167;
            case 23: goto L165;
            case 24: goto L163;
            case 25: goto L161;
            case 26: goto L159;
            case 27: goto L157;
            case 28: goto L155;
            case 29: goto L153;
            case 30: goto L151;
            case 31: goto L149;
            case 32: goto L147;
            case 33: goto L145;
            case 34: goto L143;
            case 35: goto L141;
            case 36: goto L139;
            case 37: goto L137;
            case 38: goto L135;
            case 39: goto L133;
            case 40: goto L131;
            case 41: goto L129;
            case 42: goto L127;
            case 2600: goto L125;
            case 11000: goto L123;
            case 11001: goto L121;
            case 12000: goto L119;
            case 12001: goto L117;
            case 12002: goto L115;
            case 12003: goto L113;
            case 12004: goto L111;
            case 12005: goto L109;
            case 12006: goto L107;
            case 12007: goto L105;
            case 12008: goto L103;
            case 12009: goto L101;
            case 12010: goto L99;
            case 12011: goto L97;
            case 12012: goto L95;
            case 12013: goto L93;
            case 12014: goto L91;
            default: goto L46;
        };
    L46:
        switch(r1) {
            case 100: goto L89;
            case 101: goto L87;
            case 102: goto L85;
            case 103: goto L83;
            default: goto L47;
        };
    L47:
        switch(r1) {
            case 500: goto L81;
            case 501: goto L79;
            case 502: goto L77;
            case 503: goto L75;
            case 504: goto L73;
            case 505: goto L71;
            case 506: goto L69;
            case 507: goto L67;
            case 508: goto L65;
            case 509: goto L63;
            case 510: goto L61;
            case 511: goto L59;
            case 512: goto L57;
            case 513: goto L55;
            case 514: goto L53;
            case 515: goto L51;
            default: goto L49;
        };
    L49:
        return UNRECOGNIZED;
    L51:
        return CommodityTypeAIPropTime;
    L53:
        return CommodityTypeRoomPermission;
    L55:
        return CommodityTypeHMProp;
    L57:
        return CommodityTypeCoinMallCurrency;
    L59:
        return CommodityTypeRoomSeat;
    L61:
        return CommodityTypeCustomFace;
    L63:
        return CommodityTypeMallCoupon;
    L65:
        return CommodityTypeMembershipPack;
    L67:
        return CommodityTypeFurnitureCoupon;
    L69:
        return CommodityTypeScene;
    L71:
        return CommodityTypeMotion;
    L73:
        return CommodityTypeMakeUp;
    L75:
        return CommodityTypeMount;
    L77:
        return CommodityTypeGeneralProp;
    L79:
        return CommodityTypeSceneDecorate;
    L81:
        return CommodityTypePersonalDecorate;
    L83:
        return EPrizeInshowPiece;
    L85:
        return EPrizeMedalPiece;
    L87:
        return EPrizeHeadIconPiece;
    L89:
        return EPrizeEmpty;
    L91:
        return CommodityTypeInfunRoomFrame;
    L93:
        return CommodityTypeInfunRoomCover;
    L95:
        return CommodityTypeInfunGameplayPrivilege;
    L97:
        return CommodityTypeInfunActiveGift;
    L99:
        return CommodityTypeInfunGift;
    L101:
        return CommodityTypeInfunRoomScore;
    L103:
        return CommodityTypeInfunMemberExp;
    L105:
        return CommodityTypeInfunMicWave;
    L107:
        return CommodityTypeInfunBigEmoji;
    L109:
        return CommodityTypeInfunRoomBgPic;
    L111:
        return CommodityTypeInfunChatBubble;
    L113:
        return CommodityTypeInfunInShow;
    L115:
        return CommodityTypeInfunHeadIcon;
    L117:
        return CommodityTypeInfunCurrency;
    L119:
        return CommodityTypeInfunRoomLabel;
    L121:
        return CommodityTypeAstroPowerPoint;
    L123:
        return CommodityTypeAstroMembership;
    L125:
        return CommodityTypeEmpty;
    L127:
        return EPrizeRoomCoverFrame;
    L129:
        return EPrizeConsumeCoupon;
    L131:
        return EPrizeMicIDMark;
    L133:
        return EPrizeMicDynamic;
    L135:
        return EPrizeThemeRoomCard;
    L137:
        return EPrizeLiveCoverLabel;
    L139:
        return EPrizeWheat;
    L141:
        return EPrizeRechargePoint;
    L143:
        return EPrizeHat;
    L145:
        return EPrizeGiftEffect;
    L147:
        return EPrizeFamilyReward;
    L149:
        return EPrizeUserLevelScore;
    L151:
        return EPrizeEmojiGashaponTicket;
    L153:
        return EPrizeLevelQuickedCard;
    L155:
        return EPrizeNobleExpCard;
    L157:
        return EPrizeCoffersDiamond;
    L159:
        return EPrizeShout;
    L161:
        return EPrizeUserCardBg;
    L163:
        return EPrizePackage;
    L165:
        return EPrizeDiyPush;
    L167:
        return EPrizeSvipvnScore;
    L169:
        return EPrizePayLevelPower;
    L171:
        return EPrizeDailyDrawCoupon;
    L173:
        return EPrizeGameCoin;
    L175:
        return EPrizeRedPacket;
    L177:
        return EPrizeSVIPScore;
    L179:
        return EPrizePayLevelScore;
    L181:
        return EPrizePrivilegeMallTicket;
    L183:
        return EPrizeHammer;
    L185:
        return EPrizeMask;
    L187:
        return EPrizeChatBubble;
    L189:
        return EPrizeCoupon;
    L191:
        return EPrizeBigEmoji;
    L193:
        return EPrizeRoomBgPic;
    L195:
        return EPrizeHagoGold;
    L197:
        return CommodityTypeGamePropLudoTime;
    L199:
        return CommodityTypeGamePropLudo;
    L201:
        return CommodityTypePalette;
    L203:
        return CommodityTypeLabel;
    L205:
        return CommodityTypeCustomTime;
    L207:
        return CommodityTypeCustom;
    L209:
        return EPrizeCustomTime;
    L211:
        return EPrizeCustom;
    L213:
        return CommodityTypeGamePropTime;
    L215:
        return CommodityTypeGameProp;
    L217:
        return EPrizeMaskPiece;
    L219:
        return EPrizeChatbubblePiece;
    L221:
        return EPrizeBigEmojiPiece;
    L223:
        return EPrizeRoomBGPiece;
    L225:
        return EPrizeDiamond;
    L227:
        return EPrizeLuckyCard;
    L229:
        return EPrizeGift;
    L231:
        return EPrizePrivilegePack;
    L233:
        return EPrizeInShow;
    L235:
        return EPrizeMedal;
    L237:
        return EPrizeHeadIcon;
    L239:
        return EPrizeNone;
    }

    public static EPrizeType valueOf(String r1) {
        return (EPrizeType) Enum.valueOf(EPrizeType.class, r1);
    }

    public static EPrizeType[] values() {
        return (EPrizeType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
