package commodity;

import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.xiaomi.push.BuildConfig;

/* JADX INFO: loaded from: classes10.dex */
public final enum CommodityType extends Enum<CommodityType> implements WireEnum {
    private static final /* synthetic */ CommodityType[] $VALUES = null;
    public static final ProtoAdapter<CommodityType> ADAPTER = null;
    public static final CommodityType CommodityType2DBigEmoji = null;
    public static final CommodityType CommodityType2DBigEmojiPiece = null;
    public static final CommodityType CommodityType2DChatBubble = null;
    public static final CommodityType CommodityType2DChatBubblePiece = null;
    public static final CommodityType CommodityType2DCoffersDiamond = null;
    public static final CommodityType CommodityType2DConsumeCoupon = null;
    public static final CommodityType CommodityType2DCoupon = null;
    public static final CommodityType CommodityType2DCustom = null;
    public static final CommodityType CommodityType2DCustomTime = null;
    public static final CommodityType CommodityType2DDailyDrawCoupon = null;
    public static final CommodityType CommodityType2DDiamond = null;
    public static final CommodityType CommodityType2DDiyPush = null;
    public static final CommodityType CommodityType2DEmojiGashaponTicket = null;
    public static final CommodityType CommodityType2DEmpty = null;
    public static final CommodityType CommodityType2DFamilyReward = null;
    public static final CommodityType CommodityType2DGameCoin = null;
    public static final CommodityType CommodityType2DGift = null;
    public static final CommodityType CommodityType2DGiftEffect = null;
    public static final CommodityType CommodityType2DHagoGold = null;
    public static final CommodityType CommodityType2DHammer = null;
    public static final CommodityType CommodityType2DHat = null;
    public static final CommodityType CommodityType2DHeadIcon = null;
    public static final CommodityType CommodityType2DHeadIconPiece = null;
    public static final CommodityType CommodityType2DInShow = null;
    public static final CommodityType CommodityType2DInshowPiece = null;
    public static final CommodityType CommodityType2DLevelQuickenCard = null;
    public static final CommodityType CommodityType2DLiveCoverLabel = null;
    public static final CommodityType CommodityType2DLuckyCard = null;
    public static final CommodityType CommodityType2DMask = null;
    public static final CommodityType CommodityType2DMaskPiece = null;
    public static final CommodityType CommodityType2DMedal = null;
    public static final CommodityType CommodityType2DMedalPiece = null;
    public static final CommodityType CommodityType2DMicDynamic = null;
    public static final CommodityType CommodityType2DMicIDMark = null;
    public static final CommodityType CommodityType2DNobleExpCard = null;
    public static final CommodityType CommodityType2DPackage = null;
    public static final CommodityType CommodityType2DPayLevelPower = null;
    public static final CommodityType CommodityType2DPayLevelScore = null;
    public static final CommodityType CommodityType2DPrivilegeMallTicket = null;
    public static final CommodityType CommodityType2DPrivilegePack = null;
    public static final CommodityType CommodityType2DRechargePoint = null;
    public static final CommodityType CommodityType2DRedPacket = null;
    public static final CommodityType CommodityType2DRoomBGPiece = null;
    public static final CommodityType CommodityType2DRoomBgPic = null;
    public static final CommodityType CommodityType2DRoomCoverFrame = null;
    public static final CommodityType CommodityType2DSVIPScore = null;
    public static final CommodityType CommodityType2DShout = null;
    public static final CommodityType CommodityType2DSvipvnScore = null;
    public static final CommodityType CommodityType2DThemeRoomCard = null;
    public static final CommodityType CommodityType2DUserCardBg = null;
    public static final CommodityType CommodityType2DUserLevelScore = null;
    public static final CommodityType CommodityType2DWheat = null;
    public static final CommodityType CommodityType2DWheatFrame = null;
    public static final CommodityType CommodityTypeAIPropTime = null;
    public static final CommodityType CommodityTypeAstroCurrency = null;
    public static final CommodityType CommodityTypeAstroLuckCrystal = null;
    public static final CommodityType CommodityTypeAstroMembership = null;
    public static final CommodityType CommodityTypeAstroPowerPoint = null;
    public static final CommodityType CommodityTypeChatCurrency = null;
    public static final CommodityType CommodityTypeCoinMallCurrency = null;
    public static final CommodityType CommodityTypeCrystal = null;
    public static final CommodityType CommodityTypeCurrency = null;
    public static final CommodityType CommodityTypeCustom = null;
    public static final CommodityType CommodityTypeCustomFace = null;
    public static final CommodityType CommodityTypeCustomTime = null;
    public static final CommodityType CommodityTypeEmpty = null;
    public static final CommodityType CommodityTypeFurnitureCoupon = null;
    public static final CommodityType CommodityTypeGameCurrency = null;
    public static final CommodityType CommodityTypeGameProp = null;
    public static final CommodityType CommodityTypeGamePropLudo = null;
    public static final CommodityType CommodityTypeGamePropLudoTime = null;
    public static final CommodityType CommodityTypeGamePropTime = null;
    public static final CommodityType CommodityTypeGeneralProp = null;
    public static final CommodityType CommodityTypeHMProp = null;
    public static final CommodityType CommodityTypeHMRevenueProp = null;
    public static final CommodityType CommodityTypeInfunActiveGift = null;
    public static final CommodityType CommodityTypeInfunBigEmoji = null;
    public static final CommodityType CommodityTypeInfunChatBubble = null;
    public static final CommodityType CommodityTypeInfunCurrency = null;
    public static final CommodityType CommodityTypeInfunEmpty = null;
    public static final CommodityType CommodityTypeInfunGameplayPrivilege = null;
    public static final CommodityType CommodityTypeInfunGift = null;
    public static final CommodityType CommodityTypeInfunHeadIcon = null;
    public static final CommodityType CommodityTypeInfunInShow = null;
    public static final CommodityType CommodityTypeInfunMemberExp = null;
    public static final CommodityType CommodityTypeInfunMicWave = null;
    public static final CommodityType CommodityTypeInfunRoomBgPic = null;
    public static final CommodityType CommodityTypeInfunRoomCover = null;
    public static final CommodityType CommodityTypeInfunRoomFrame = null;
    public static final CommodityType CommodityTypeInfunRoomLabel = null;
    public static final CommodityType CommodityTypeInfunRoomScore = null;
    public static final CommodityType CommodityTypeLabel = null;
    public static final CommodityType CommodityTypeMakeUp = null;
    public static final CommodityType CommodityTypeMallCoupon = null;
    public static final CommodityType CommodityTypeMembershipPack = null;
    public static final CommodityType CommodityTypeMotion = null;
    public static final CommodityType CommodityTypeMount = null;
    public static final CommodityType CommodityTypeNone = null;
    public static final CommodityType CommodityTypePalette = null;
    public static final CommodityType CommodityTypePersonalDecorate = null;
    public static final CommodityType CommodityTypeProp = null;
    public static final CommodityType CommodityTypeRoomPermission = null;
    public static final CommodityType CommodityTypeRoomSeat = null;
    public static final CommodityType CommodityTypeScene = null;
    public static final CommodityType CommodityTypeSceneDecorate = null;
    public static final CommodityType CommodityTypeVideoGPTCurrency = null;
    public static final CommodityType UNRECOGNIZED = null;
    private final int value;

    static {
        CommodityType r0 = new CommodityType("CommodityTypeNone", 0, 0);
        CommodityTypeNone = r0;
        CommodityType r1 = new CommodityType("CommodityTypeCrystal", 1, 1);
        CommodityTypeCrystal = r1;
        CommodityType r3 = new CommodityType("CommodityTypeGameCurrency", 2, 2);
        CommodityTypeGameCurrency = r3;
        CommodityType r5 = new CommodityType("CommodityTypeChatCurrency", 3, 3);
        CommodityTypeChatCurrency = r5;
        CommodityType r7 = new CommodityType("CommodityTypeCurrency", 4, 6);
        CommodityTypeCurrency = r7;
        CommodityType r9 = new CommodityType("CommodityTypeProp", 5, 100);
        CommodityTypeProp = r9;
        CommodityType r12 = new CommodityType("CommodityTypeHMRevenueProp", 6, 101);
        CommodityTypeHMRevenueProp = r12;
        CommodityType r15 = new CommodityType("CommodityTypePersonalDecorate", 7, 500);
        CommodityTypePersonalDecorate = r15;
        CommodityType r8 = new CommodityType("CommodityTypeSceneDecorate", 8, 501);
        CommodityTypeSceneDecorate = r8;
        CommodityType r6 = new CommodityType("CommodityTypeGeneralProp", 9, 502);
        CommodityTypeGeneralProp = r6;
        CommodityType r4 = new CommodityType("CommodityTypeMount", 10, 503);
        CommodityTypeMount = r4;
        CommodityType r2 = new CommodityType("CommodityTypeMakeUp", 11, 504);
        CommodityTypeMakeUp = r2;
        CommodityType r11 = new CommodityType("CommodityTypeMotion", 12, 505);
        CommodityTypeMotion = r11;
        CommodityType r13 = new CommodityType("CommodityTypeScene", 13, 506);
        CommodityTypeScene = r13;
        CommodityType r14 = new CommodityType("CommodityTypeFurnitureCoupon", 14, 507);
        CommodityTypeFurnitureCoupon = r14;
        CommodityType r16 = new CommodityType("CommodityTypeMembershipPack", 15, 508);
        CommodityTypeMembershipPack = r16;
        CommodityType r17 = new CommodityType("CommodityTypeMallCoupon", 16, 509);
        CommodityTypeMallCoupon = r17;
        CommodityType r18 = new CommodityType("CommodityTypeCustomFace", 17, 510);
        CommodityTypeCustomFace = r18;
        CommodityType r19 = new CommodityType("CommodityTypeRoomSeat", 18, 511);
        CommodityTypeRoomSeat = r19;
        CommodityType r110 = new CommodityType("CommodityTypeCoinMallCurrency", 19, 512);
        CommodityTypeCoinMallCurrency = r110;
        CommodityType r111 = new CommodityType("CommodityTypeHMProp", 20, 513);
        CommodityTypeHMProp = r111;
        CommodityType r10 = new CommodityType("CommodityTypeRoomPermission", 21, 514);
        CommodityTypeRoomPermission = r10;
        CommodityType r112 = new CommodityType("CommodityTypeAIPropTime", 22, 515);
        CommodityTypeAIPropTime = r112;
        CommodityType r113 = new CommodityType("CommodityTypeGameProp", 23, 517);
        CommodityTypeGameProp = r113;
        CommodityType r114 = new CommodityType("CommodityTypeGamePropTime", 24, 518);
        CommodityTypeGamePropTime = r114;
        CommodityType r115 = new CommodityType("CommodityTypeCustom", 25, 2500);
        CommodityTypeCustom = r115;
        CommodityType r116 = new CommodityType("CommodityTypeCustomTime", 26, 2501);
        CommodityTypeCustomTime = r116;
        CommodityType r117 = new CommodityType("CommodityTypeEmpty", 27, 2600);
        CommodityTypeEmpty = r117;
        CommodityType r118 = new CommodityType("CommodityTypeLabel", 28, 3000);
        CommodityTypeLabel = r118;
        CommodityType r119 = new CommodityType("CommodityTypePalette", 29, AdError.MEDIATION_ERROR_CODE);
        CommodityTypePalette = r119;
        CommodityType r120 = new CommodityType("CommodityTypeGamePropLudo", 30, JosStatusCodes.RTN_CODE_NO_SUPPORT_JOS);
        CommodityTypeGamePropLudo = r120;
        CommodityType r121 = new CommodityType("CommodityTypeGamePropLudoTime", 31, JosStatusCodes.RNT_CODE_NO_JOS_INFO);
        CommodityTypeGamePropLudoTime = r121;
        CommodityType r122 = new CommodityType("CommodityTypeAstroMembership", 32, 11000);
        CommodityTypeAstroMembership = r122;
        CommodityType r123 = new CommodityType("CommodityTypeAstroPowerPoint", 33, 11001);
        CommodityTypeAstroPowerPoint = r123;
        CommodityType r124 = new CommodityType("CommodityTypeAstroLuckCrystal", 34, 11002);
        CommodityTypeAstroLuckCrystal = r124;
        CommodityType r125 = new CommodityType("CommodityTypeAstroCurrency", 35, 11003);
        CommodityTypeAstroCurrency = r125;
        CommodityType r126 = new CommodityType("CommodityTypeInfunRoomLabel", 36, 12000);
        CommodityTypeInfunRoomLabel = r126;
        CommodityType r127 = new CommodityType("CommodityTypeInfunCurrency", 37, 12001);
        CommodityTypeInfunCurrency = r127;
        CommodityType r128 = new CommodityType("CommodityTypeInfunHeadIcon", 38, 12002);
        CommodityTypeInfunHeadIcon = r128;
        CommodityType r129 = new CommodityType("CommodityTypeInfunInShow", 39, 12003);
        CommodityTypeInfunInShow = r129;
        CommodityType r130 = new CommodityType("CommodityTypeInfunChatBubble", 40, 12004);
        CommodityTypeInfunChatBubble = r130;
        CommodityType r131 = new CommodityType("CommodityTypeInfunRoomBgPic", 41, 12005);
        CommodityTypeInfunRoomBgPic = r131;
        CommodityType r132 = new CommodityType("CommodityTypeInfunBigEmoji", 42, 12006);
        CommodityTypeInfunBigEmoji = r132;
        CommodityType r133 = new CommodityType("CommodityTypeInfunMicWave", 43, 12007);
        CommodityTypeInfunMicWave = r133;
        CommodityType r134 = new CommodityType("CommodityTypeInfunMemberExp", 44, 12008);
        CommodityTypeInfunMemberExp = r134;
        CommodityType r135 = new CommodityType("CommodityTypeInfunRoomScore", 45, 12009);
        CommodityTypeInfunRoomScore = r135;
        CommodityType r136 = new CommodityType("CommodityTypeInfunGift", 46, 12010);
        CommodityTypeInfunGift = r136;
        CommodityType r137 = new CommodityType("CommodityTypeInfunActiveGift", 47, 12011);
        CommodityTypeInfunActiveGift = r137;
        CommodityType r138 = new CommodityType("CommodityTypeInfunGameplayPrivilege", 48, 12012);
        CommodityTypeInfunGameplayPrivilege = r138;
        CommodityType r139 = new CommodityType("CommodityTypeInfunRoomCover", 49, 12013);
        CommodityTypeInfunRoomCover = r139;
        CommodityType r140 = new CommodityType("CommodityTypeInfunRoomFrame", 50, 12014);
        CommodityTypeInfunRoomFrame = r140;
        CommodityType r141 = new CommodityType("CommodityTypeInfunEmpty", 51, 12999);
        CommodityTypeInfunEmpty = r141;
        CommodityType r142 = new CommodityType("CommodityTypeVideoGPTCurrency", 52, 13000);
        CommodityTypeVideoGPTCurrency = r142;
        CommodityType r143 = new CommodityType("CommodityType2DHeadIcon", 53, 50001);
        CommodityType2DHeadIcon = r143;
        CommodityType r144 = new CommodityType("CommodityType2DMedal", 54, 50002);
        CommodityType2DMedal = r144;
        CommodityType r145 = new CommodityType("CommodityType2DInShow", 55, 50003);
        CommodityType2DInShow = r145;
        CommodityType r146 = new CommodityType("CommodityType2DPrivilegePack", 56, 50004);
        CommodityType2DPrivilegePack = r146;
        CommodityType r147 = new CommodityType("CommodityType2DGift", 57, 50005);
        CommodityType2DGift = r147;
        CommodityType r148 = new CommodityType("CommodityType2DLuckyCard", 58, 50006);
        CommodityType2DLuckyCard = r148;
        CommodityType r149 = new CommodityType("CommodityType2DDiamond", 59, 50007);
        CommodityType2DDiamond = r149;
        CommodityType r150 = new CommodityType("CommodityType2DHagoGold", 60, 50008);
        CommodityType2DHagoGold = r150;
        CommodityType r151 = new CommodityType("CommodityType2DRoomBgPic", 61, 50009);
        CommodityType2DRoomBgPic = r151;
        CommodityType r152 = new CommodityType("CommodityType2DBigEmoji", 62, 50010);
        CommodityType2DBigEmoji = r152;
        CommodityType r153 = new CommodityType("CommodityType2DCoupon", 63, BuildConfig.VERSION_CODE);
        CommodityType2DCoupon = r153;
        CommodityType r154 = new CommodityType("CommodityType2DChatBubble", 64, 50012);
        CommodityType2DChatBubble = r154;
        CommodityType r155 = new CommodityType("CommodityType2DMask", 65, 50013);
        CommodityType2DMask = r155;
        CommodityType r156 = new CommodityType("CommodityType2DHammer", 66, 50014);
        CommodityType2DHammer = r156;
        CommodityType r157 = new CommodityType("CommodityType2DPrivilegeMallTicket", 67, 50015);
        CommodityType2DPrivilegeMallTicket = r157;
        CommodityType r158 = new CommodityType("CommodityType2DPayLevelScore", 68, 50016);
        CommodityType2DPayLevelScore = r158;
        CommodityType r159 = new CommodityType("CommodityType2DSVIPScore", 69, 50017);
        CommodityType2DSVIPScore = r159;
        CommodityType r160 = new CommodityType("CommodityType2DRedPacket", 70, 50018);
        CommodityType2DRedPacket = r160;
        CommodityType r161 = new CommodityType("CommodityType2DGameCoin", 71, 50019);
        CommodityType2DGameCoin = r161;
        CommodityType r162 = new CommodityType("CommodityType2DDailyDrawCoupon", 72, 50020);
        CommodityType2DDailyDrawCoupon = r162;
        CommodityType r163 = new CommodityType("CommodityType2DPayLevelPower", 73, 50021);
        CommodityType2DPayLevelPower = r163;
        CommodityType r164 = new CommodityType("CommodityType2DSvipvnScore", 74, 50022);
        CommodityType2DSvipvnScore = r164;
        CommodityType r165 = new CommodityType("CommodityType2DDiyPush", 75, 50023);
        CommodityType2DDiyPush = r165;
        CommodityType r166 = new CommodityType("CommodityType2DPackage", 76, 50024);
        CommodityType2DPackage = r166;
        CommodityType r167 = new CommodityType("CommodityType2DUserCardBg", 77, 50025);
        CommodityType2DUserCardBg = r167;
        CommodityType r168 = new CommodityType("CommodityType2DShout", 78, 50026);
        CommodityType2DShout = r168;
        CommodityType r169 = new CommodityType("CommodityType2DCoffersDiamond", 79, 50027);
        CommodityType2DCoffersDiamond = r169;
        CommodityType r170 = new CommodityType("CommodityType2DNobleExpCard", 80, 50028);
        CommodityType2DNobleExpCard = r170;
        CommodityType r171 = new CommodityType("CommodityType2DLevelQuickenCard", 81, 50029);
        CommodityType2DLevelQuickenCard = r171;
        CommodityType r172 = new CommodityType("CommodityType2DEmojiGashaponTicket", 82, 50030);
        CommodityType2DEmojiGashaponTicket = r172;
        CommodityType r173 = new CommodityType("CommodityType2DUserLevelScore", 83, 50031);
        CommodityType2DUserLevelScore = r173;
        CommodityType r174 = new CommodityType("CommodityType2DFamilyReward", 84, 50032);
        CommodityType2DFamilyReward = r174;
        CommodityType r175 = new CommodityType("CommodityType2DGiftEffect", 85, 50033);
        CommodityType2DGiftEffect = r175;
        CommodityType r176 = new CommodityType("CommodityType2DHat", 86, 50034);
        CommodityType2DHat = r176;
        CommodityType r177 = new CommodityType("CommodityType2DRechargePoint", 87, 50035);
        CommodityType2DRechargePoint = r177;
        CommodityType r178 = new CommodityType("CommodityType2DWheat", 88, 50036);
        CommodityType2DWheat = r178;
        CommodityType r179 = new CommodityType("CommodityType2DLiveCoverLabel", 89, 50037);
        CommodityType2DLiveCoverLabel = r179;
        CommodityType r180 = new CommodityType("CommodityType2DThemeRoomCard", 90, 50038);
        CommodityType2DThemeRoomCard = r180;
        CommodityType r181 = new CommodityType("CommodityType2DMicDynamic", 91, 50039);
        CommodityType2DMicDynamic = r181;
        CommodityType r182 = new CommodityType("CommodityType2DMicIDMark", 92, 50040);
        CommodityType2DMicIDMark = r182;
        CommodityType r183 = new CommodityType("CommodityType2DConsumeCoupon", 93, 50041);
        CommodityType2DConsumeCoupon = r183;
        CommodityType r184 = new CommodityType("CommodityType2DRoomCoverFrame", 94, 50042);
        CommodityType2DRoomCoverFrame = r184;
        CommodityType r185 = new CommodityType("CommodityType2DEmpty", 95, 50100);
        CommodityType2DEmpty = r185;
        CommodityType r186 = new CommodityType("CommodityType2DHeadIconPiece", 96, 50101);
        CommodityType2DHeadIconPiece = r186;
        CommodityType r187 = new CommodityType("CommodityType2DMedalPiece", 97, 50102);
        CommodityType2DMedalPiece = r187;
        CommodityType r188 = new CommodityType("CommodityType2DInshowPiece", 98, 50103);
        CommodityType2DInshowPiece = r188;
        CommodityType r189 = new CommodityType("CommodityType2DRoomBGPiece", 99, 50109);
        CommodityType2DRoomBGPiece = r189;
        CommodityType r190 = new CommodityType("CommodityType2DBigEmojiPiece", 100, 50110);
        CommodityType2DBigEmojiPiece = r190;
        CommodityType r191 = new CommodityType("CommodityType2DChatBubblePiece", 101, 50112);
        CommodityType2DChatBubblePiece = r191;
        CommodityType r192 = new CommodityType("CommodityType2DMaskPiece", LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 50113);
        CommodityType2DMaskPiece = r192;
        CommodityType r193 = new CommodityType("CommodityType2DWheatFrame", 103, 50114);
        CommodityType2DWheatFrame = r193;
        CommodityType r194 = new CommodityType("CommodityType2DCustom", LocationRequest.PRIORITY_LOW_POWER, 51000);
        CommodityType2DCustom = r194;
        CommodityType r195 = new CommodityType("CommodityType2DCustomTime", LocationRequest.PRIORITY_NO_POWER, 51001);
        CommodityType2DCustomTime = r195;
        CommodityType r196 = new CommodityType("UNRECOGNIZED", 106, -1);
        UNRECOGNIZED = r196;
        $VALUES = new CommodityType[]{r0, r1, r3, r5, r7, r9, r12, r15, r8, r6, r4, r2, r11, r13, r14, r16, r17, r18, r19, r110, r111, r10, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144, r145, r146, r147, r148, r149, r150, r151, r152, r153, r154, r155, r156, r157, r158, r159, r160, r161, r162, r163, r164, r165, r166, r167, r168, r169, r170, r171, r172, r173, r174, r175, r176, r177, r178, r179, r180, r181, r182, r183, r184, r185, r186, r187, r188, r189, r190, r191, r192, r193, r194, r195, r196};
        ADAPTER = ProtoAdapter.newEnumAdapter(CommodityType.class);
    }

    private CommodityType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static CommodityType fromValue(int r1) {
        if (r1 == 0) goto L249;
        if (r1 == 1) goto L247;
        if (r1 == 2) goto L245;
        if (r1 == 3) goto L243;
        if (r1 == 100) goto L241;
        if (r1 == 101) goto L239;
        if (r1 == 517) goto L237;
        if (r1 == 518) goto L235;
        if (r1 == 2500) goto L233;
        if (r1 == 2501) goto L231;
        if (r1 == 3000) goto L229;
        if (r1 == 3001) goto L227;
        if (r1 == 8001) goto L225;
        if (r1 == 8002) goto L223;
        if (r1 == 12999) goto L221;
        if (r1 == 13000) goto L219;
        switch(r1) {
            case 6: goto L217;
            case 500: goto L215;
            case 501: goto L213;
            case 502: goto L211;
            case 503: goto L209;
            case 504: goto L207;
            case 505: goto L205;
            case 506: goto L203;
            case 507: goto L201;
            case 508: goto L199;
            case 509: goto L197;
            case 510: goto L195;
            case 511: goto L193;
            case 512: goto L191;
            case 513: goto L189;
            case 514: goto L187;
            case 515: goto L185;
            case 2600: goto L183;
            case 50001: goto L181;
            case 50002: goto L179;
            case 50003: goto L177;
            case 50004: goto L175;
            case 50005: goto L173;
            case 50006: goto L171;
            case 50007: goto L169;
            case 50008: goto L167;
            case 50009: goto L165;
            case 50010: goto L163;
            case 50011: goto L161;
            case 50012: goto L159;
            case 50013: goto L157;
            case 50014: goto L155;
            case 50015: goto L153;
            case 50016: goto L151;
            case 50017: goto L149;
            case 50018: goto L147;
            case 50019: goto L145;
            case 50020: goto L143;
            case 50021: goto L141;
            case 50022: goto L139;
            case 50023: goto L137;
            case 50024: goto L135;
            case 50025: goto L133;
            case 50026: goto L131;
            case 50027: goto L129;
            case 50028: goto L127;
            case 50029: goto L125;
            case 50030: goto L123;
            case 50031: goto L121;
            case 50032: goto L119;
            case 50033: goto L117;
            case 50034: goto L115;
            case 50035: goto L113;
            case 50036: goto L111;
            case 50037: goto L109;
            case 50038: goto L107;
            case 50039: goto L105;
            case 50040: goto L103;
            case 50041: goto L101;
            case 50042: goto L99;
            case 50100: goto L97;
            case 50101: goto L95;
            case 50102: goto L93;
            case 50103: goto L91;
            case 50109: goto L89;
            case 50110: goto L87;
            case 50112: goto L85;
            case 50113: goto L83;
            case 50114: goto L81;
            case 51000: goto L79;
            case 51001: goto L77;
            default: goto L34;
        };
    L34:
        switch(r1) {
            case 11000: goto L75;
            case 11001: goto L73;
            case 11002: goto L71;
            case 11003: goto L69;
            default: goto L35;
        };
    L35:
        switch(r1) {
            case 12000: goto L67;
            case 12001: goto L65;
            case 12002: goto L63;
            case 12003: goto L61;
            case 12004: goto L59;
            case 12005: goto L57;
            case 12006: goto L55;
            case 12007: goto L53;
            case 12008: goto L51;
            case 12009: goto L49;
            case 12010: goto L47;
            case 12011: goto L45;
            case 12012: goto L43;
            case 12013: goto L41;
            case 12014: goto L39;
            default: goto L37;
        };
    L37:
        return UNRECOGNIZED;
    L39:
        return CommodityTypeInfunRoomFrame;
    L41:
        return CommodityTypeInfunRoomCover;
    L43:
        return CommodityTypeInfunGameplayPrivilege;
    L45:
        return CommodityTypeInfunActiveGift;
    L47:
        return CommodityTypeInfunGift;
    L49:
        return CommodityTypeInfunRoomScore;
    L51:
        return CommodityTypeInfunMemberExp;
    L53:
        return CommodityTypeInfunMicWave;
    L55:
        return CommodityTypeInfunBigEmoji;
    L57:
        return CommodityTypeInfunRoomBgPic;
    L59:
        return CommodityTypeInfunChatBubble;
    L61:
        return CommodityTypeInfunInShow;
    L63:
        return CommodityTypeInfunHeadIcon;
    L65:
        return CommodityTypeInfunCurrency;
    L67:
        return CommodityTypeInfunRoomLabel;
    L69:
        return CommodityTypeAstroCurrency;
    L71:
        return CommodityTypeAstroLuckCrystal;
    L73:
        return CommodityTypeAstroPowerPoint;
    L75:
        return CommodityTypeAstroMembership;
    L77:
        return CommodityType2DCustomTime;
    L79:
        return CommodityType2DCustom;
    L81:
        return CommodityType2DWheatFrame;
    L83:
        return CommodityType2DMaskPiece;
    L85:
        return CommodityType2DChatBubblePiece;
    L87:
        return CommodityType2DBigEmojiPiece;
    L89:
        return CommodityType2DRoomBGPiece;
    L91:
        return CommodityType2DInshowPiece;
    L93:
        return CommodityType2DMedalPiece;
    L95:
        return CommodityType2DHeadIconPiece;
    L97:
        return CommodityType2DEmpty;
    L99:
        return CommodityType2DRoomCoverFrame;
    L101:
        return CommodityType2DConsumeCoupon;
    L103:
        return CommodityType2DMicIDMark;
    L105:
        return CommodityType2DMicDynamic;
    L107:
        return CommodityType2DThemeRoomCard;
    L109:
        return CommodityType2DLiveCoverLabel;
    L111:
        return CommodityType2DWheat;
    L113:
        return CommodityType2DRechargePoint;
    L115:
        return CommodityType2DHat;
    L117:
        return CommodityType2DGiftEffect;
    L119:
        return CommodityType2DFamilyReward;
    L121:
        return CommodityType2DUserLevelScore;
    L123:
        return CommodityType2DEmojiGashaponTicket;
    L125:
        return CommodityType2DLevelQuickenCard;
    L127:
        return CommodityType2DNobleExpCard;
    L129:
        return CommodityType2DCoffersDiamond;
    L131:
        return CommodityType2DShout;
    L133:
        return CommodityType2DUserCardBg;
    L135:
        return CommodityType2DPackage;
    L137:
        return CommodityType2DDiyPush;
    L139:
        return CommodityType2DSvipvnScore;
    L141:
        return CommodityType2DPayLevelPower;
    L143:
        return CommodityType2DDailyDrawCoupon;
    L145:
        return CommodityType2DGameCoin;
    L147:
        return CommodityType2DRedPacket;
    L149:
        return CommodityType2DSVIPScore;
    L151:
        return CommodityType2DPayLevelScore;
    L153:
        return CommodityType2DPrivilegeMallTicket;
    L155:
        return CommodityType2DHammer;
    L157:
        return CommodityType2DMask;
    L159:
        return CommodityType2DChatBubble;
    L161:
        return CommodityType2DCoupon;
    L163:
        return CommodityType2DBigEmoji;
    L165:
        return CommodityType2DRoomBgPic;
    L167:
        return CommodityType2DHagoGold;
    L169:
        return CommodityType2DDiamond;
    L171:
        return CommodityType2DLuckyCard;
    L173:
        return CommodityType2DGift;
    L175:
        return CommodityType2DPrivilegePack;
    L177:
        return CommodityType2DInShow;
    L179:
        return CommodityType2DMedal;
    L181:
        return CommodityType2DHeadIcon;
    L183:
        return CommodityTypeEmpty;
    L185:
        return CommodityTypeAIPropTime;
    L187:
        return CommodityTypeRoomPermission;
    L189:
        return CommodityTypeHMProp;
    L191:
        return CommodityTypeCoinMallCurrency;
    L193:
        return CommodityTypeRoomSeat;
    L195:
        return CommodityTypeCustomFace;
    L197:
        return CommodityTypeMallCoupon;
    L199:
        return CommodityTypeMembershipPack;
    L201:
        return CommodityTypeFurnitureCoupon;
    L203:
        return CommodityTypeScene;
    L205:
        return CommodityTypeMotion;
    L207:
        return CommodityTypeMakeUp;
    L209:
        return CommodityTypeMount;
    L211:
        return CommodityTypeGeneralProp;
    L213:
        return CommodityTypeSceneDecorate;
    L215:
        return CommodityTypePersonalDecorate;
    L217:
        return CommodityTypeCurrency;
    L219:
        return CommodityTypeVideoGPTCurrency;
    L221:
        return CommodityTypeInfunEmpty;
    L223:
        return CommodityTypeGamePropLudoTime;
    L225:
        return CommodityTypeGamePropLudo;
    L227:
        return CommodityTypePalette;
    L229:
        return CommodityTypeLabel;
    L231:
        return CommodityTypeCustomTime;
    L233:
        return CommodityTypeCustom;
    L235:
        return CommodityTypeGamePropTime;
    L237:
        return CommodityTypeGameProp;
    L239:
        return CommodityTypeHMRevenueProp;
    L241:
        return CommodityTypeProp;
    L243:
        return CommodityTypeChatCurrency;
    L245:
        return CommodityTypeGameCurrency;
    L247:
        return CommodityTypeCrystal;
    L249:
        return CommodityTypeNone;
    }

    public static CommodityType valueOf(String r1) {
        return (CommodityType) Enum.valueOf(CommodityType.class, r1);
    }

    public static CommodityType[] values() {
        return (CommodityType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
