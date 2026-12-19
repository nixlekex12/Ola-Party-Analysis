package ikxd.msg;

import com.applovin.mediation.MaxErrorCodes;
import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.support.api.entity.auth.AuthCode;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.inmobi.commons.core.configs.CrashConfig;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes10.dex */
public final enum PushSourceType extends Enum<PushSourceType> implements WireEnum {
    private static final /* synthetic */ PushSourceType[] $VALUES = null;
    public static final ProtoAdapter<PushSourceType> ADAPTER = null;
    public static final PushSourceType UNRECOGNIZED = null;
    public static final PushSourceType kPushSource3DPartyInviteCode = null;
    public static final PushSourceType kPushSourceAIEncourage = null;
    public static final PushSourceType kPushSourceAIGameSevenDay = null;
    public static final PushSourceType kPushSourceAIInviteGame = null;
    public static final PushSourceType kPushSourceAIPraise = null;
    public static final PushSourceType kPushSourceAISneerAt = null;
    public static final PushSourceType kPushSourceAcceptInviteJoin = null;
    public static final PushSourceType kPushSourceAddMaster = null;
    public static final PushSourceType kPushSourceAddrlist = null;
    public static final PushSourceType kPushSourceAddrlistQuiz = null;
    public static final PushSourceType kPushSourceAnchorBroker2 = null;
    public static final PushSourceType kPushSourceAndroidGuaranteeGame = null;
    public static final PushSourceType kPushSourceAndroidGuaranteeReccRoom = null;
    public static final PushSourceType kPushSourceBBS = null;
    public static final PushSourceType kPushSourceBBSAtMe = null;
    public static final PushSourceType kPushSourceBBSCommentHighQuality = null;
    public static final PushSourceType kPushSourceBBSCommentLike = null;
    public static final PushSourceType kPushSourceBBSCommentReply = null;
    public static final PushSourceType kPushSourceBBSFocusTagNewPost = null;
    public static final PushSourceType kPushSourceBBSNotifyPlus = null;
    public static final PushSourceType kPushSourceBBSPostDiscuss = null;
    public static final PushSourceType kPushSourceBBSPostLike = null;
    public static final PushSourceType kPushSourceBBSRobotLike = null;
    public static final PushSourceType kPushSourceBBSTagNewPost = null;
    public static final PushSourceType kPushSourceBBSZoneDigest = null;
    public static final PushSourceType kPushSourceBBSZoneRemoval = null;
    public static final PushSourceType kPushSourceBBSZoneTop = null;
    public static final PushSourceType kPushSourceBalloonShootingOfficialAccount = null;
    public static final PushSourceType kPushSourceBisConnection = null;
    public static final PushSourceType kPushSourceBotInvite = null;
    public static final PushSourceType kPushSourceCashHouseApplyPass = null;
    public static final PushSourceType kPushSourceCashHouseBeExpelledNotify = null;
    public static final PushSourceType kPushSourceCashHouseBoomHouse = null;
    public static final PushSourceType kPushSourceCashHouseFriendAddByInvited = null;
    public static final PushSourceType kPushSourceCashHouseFriendApply = null;
    public static final PushSourceType kPushSourceCashHouseGetMoneyNotify = null;
    public static final PushSourceType kPushSourceCashHouseLoginReceiveBricksNotify = null;
    public static final PushSourceType kPushSourceCashHouseMoneyStolenNotify = null;
    public static final PushSourceType kPushSourceCashHouseReceiveCashNotify = null;
    public static final PushSourceType kPushSourceChannel = null;
    public static final PushSourceType kPushSourceChannelAct = null;
    public static final PushSourceType kPushSourceChannelActivity = null;
    public static final PushSourceType kPushSourceChannelAt = null;
    public static final PushSourceType kPushSourceChannelBase = null;
    public static final PushSourceType kPushSourceChannelChangeBoard = null;
    public static final PushSourceType kPushSourceChannelDIYPush = null;
    public static final PushSourceType kPushSourceChannelEmoji = null;
    public static final PushSourceType kPushSourceChannelFamilyTransferOwner = null;
    public static final PushSourceType kPushSourceChannelGameInvite = null;
    public static final PushSourceType kPushSourceChannelImage = null;
    public static final PushSourceType kPushSourceChannelInvite = null;
    public static final PushSourceType kPushSourceChannelLightUp = null;
    public static final PushSourceType kPushSourceChannelOtherSitdownFollow = null;
    public static final PushSourceType kPushSourceChannelOtherSitdownFriend = null;
    public static final PushSourceType kPushSourceChannelTxt = null;
    public static final PushSourceType kPushSourceChannelWeakRelation = null;
    public static final PushSourceType kPushSourceChickenManor = null;
    public static final PushSourceType kPushSourceChickenManorDrive = null;
    public static final PushSourceType kPushSourceChickenManorInvite = null;
    public static final PushSourceType kPushSourceChickenManorLeaveMessage = null;
    public static final PushSourceType kPushSourceCityPlayGame = null;
    public static final PushSourceType kPushSourceClient = null;
    public static final PushSourceType kPushSourceClientGuarantee = null;
    public static final PushSourceType kPushSourceCoinLockGuideGame = null;
    public static final PushSourceType kPushSourceCoinLottery = null;
    public static final PushSourceType kPushSourceCoinUnlockGuideGame = null;
    public static final PushSourceType kPushSourceCoinUnlockGuideMall = null;
    public static final PushSourceType kPushSourceConstellationGameInvite = null;
    public static final PushSourceType kPushSourceCoreUserInvite = null;
    public static final PushSourceType kPushSourceCustomPush = null;
    public static final PushSourceType kPushSourceDafuweng = null;
    public static final PushSourceType kPushSourceDepositWarnNotify = null;
    public static final PushSourceType kPushSourceDiscoverpeople = null;
    public static final PushSourceType kPushSourceFbAddrlist = null;
    public static final PushSourceType kPushSourceFemaleAnchor = null;
    public static final PushSourceType kPushSourceFloatPush = null;
    public static final PushSourceType kPushSourceFollow = null;
    public static final PushSourceType kPushSourceFollowHostNotice = null;
    public static final PushSourceType kPushSourceFriend = null;
    public static final PushSourceType kPushSourceFriendMaster = null;
    public static final PushSourceType kPushSourceFriendPlayGame = null;
    public static final PushSourceType kPushSourceFriendsJoinHago = null;
    public static final PushSourceType kPushSourceGameDownloadFinish = null;
    public static final PushSourceType kPushSourceGameInvite = null;
    public static final PushSourceType kPushSourceGameOffical = null;
    public static final PushSourceType kPushSourceGamePublic = null;
    public static final PushSourceType kPushSourceGamePublicCaroms = null;
    public static final PushSourceType kPushSourceGamePublicDafuweng = null;
    public static final PushSourceType kPushSourceGamePublicFriedGoldenFlower = null;
    public static final PushSourceType kPushSourceGamePublicIceHockey = null;
    public static final PushSourceType kPushSourceGamePublicLudo = null;
    public static final PushSourceType kPushSourceGamePublicPlaneTycoon = null;
    public static final PushSourceType kPushSourceGamePublicSwordFighting = null;
    public static final PushSourceType kPushSourceGamePublicTableTennis = null;
    public static final PushSourceType kPushSourceGameRecommend = null;
    public static final PushSourceType kPushSourceGangupRewardInfoNotify = null;
    public static final PushSourceType kPushSourceGirlGameInvite = null;
    public static final PushSourceType kPushSourceGoldCoin1 = null;
    public static final PushSourceType kPushSourceGoldCoin2 = null;
    public static final PushSourceType kPushSourceGoldCoin3 = null;
    public static final PushSourceType kPushSourceGoldCoin4 = null;
    public static final PushSourceType kPushSourceGoldCoinNewUser = null;
    public static final PushSourceType kPushSourceGoldGift = null;
    public static final PushSourceType kPushSourceGoldMallAward = null;
    public static final PushSourceType kPushSourceGroupAt = null;
    public static final PushSourceType kPushSourceGroupPartyStart = null;
    public static final PushSourceType kPushSourceGroupPost = null;
    public static final PushSourceType kPushSourceGrowthActDiwaliItemNotify = null;
    public static final PushSourceType kPushSourceGrowthActDiwaliTaskNotify = null;
    public static final PushSourceType kPushSourceGrowthExper = null;
    public static final PushSourceType kPushSourceGuest1 = null;
    public static final PushSourceType kPushSourceGuest2 = null;
    public static final PushSourceType kPushSourceGuest3 = null;
    public static final PushSourceType kPushSourceGuest4 = null;
    public static final PushSourceType kPushSourceHighCoins = null;
    public static final PushSourceType kPushSourceIMGift = null;
    public static final PushSourceType kPushSourceIMInternal = null;
    public static final PushSourceType kPushSourceImLucky = null;
    public static final PushSourceType kPushSourceInactionGame = null;
    public static final PushSourceType kPushSourceInactionRoom = null;
    public static final PushSourceType kPushSourceInactionSocial = null;
    public static final PushSourceType kPushSourceIndependentGameAIInvite = null;
    public static final PushSourceType kPushSourceInformAgainst = null;
    public static final PushSourceType kPushSourceInviteJoin = null;
    public static final PushSourceType kPushSourceJoinAgree = null;
    public static final PushSourceType kPushSourceJoinApply = null;
    public static final PushSourceType kPushSourceJoinReject = null;
    public static final PushSourceType kPushSourceKHActiveUser = null;
    public static final PushSourceType kPushSourceKHNewUser = null;
    public static final PushSourceType kPushSourceKHOnMic = null;
    public static final PushSourceType kPushSourceKHOpenGame = null;
    public static final PushSourceType kPushSourceKSigningAssisatant = null;
    public static final PushSourceType kPushSourceKtvBiz = null;
    public static final PushSourceType kPushSourceLike = null;
    public static final PushSourceType kPushSourceLowActivateRecall = null;
    public static final PushSourceType kPushSourceLowActiveGame = null;
    public static final PushSourceType kPushSourceLowActiveSociality = null;
    public static final PushSourceType kPushSourceLowActiveStrategyFriend = null;
    public static final PushSourceType kPushSourceLowActiveStrategyGame = null;
    public static final PushSourceType kPushSourceLowActiveStrategyGift = null;
    public static final PushSourceType kPushSourceLowActiveStrategyLike = null;
    public static final PushSourceType kPushSourceLowActiveStrategyRoom = null;
    public static final PushSourceType kPushSourceLowActiveStrategySocial = null;
    public static final PushSourceType kPushSourceLowActiveVoiceRoom = null;
    public static final PushSourceType kPushSourceLowCoins = null;
    public static final PushSourceType kPushSourceLowInnings = null;
    public static final PushSourceType kPushSourceMoneyBuildingBlocks = null;
    public static final PushSourceType kPushSourceMoneyCouples = null;
    public static final PushSourceType kPushSourceMoneyDress3D = null;
    public static final PushSourceType kPushSourceMoneyFamily = null;
    public static final PushSourceType kPushSourceMoneyFamilyParty = null;
    public static final PushSourceType kPushSourceMoneyFirstPack = null;
    public static final PushSourceType kPushSourceMoneyFleetTask = null;
    public static final PushSourceType kPushSourceMoneyGashapon = null;
    public static final PushSourceType kPushSourceMoneyGoldBeanRecharge = null;
    public static final PushSourceType kPushSourceMoneyLiveRank = null;
    public static final PushSourceType kPushSourceMoneyNoble = null;
    public static final PushSourceType kPushSourceMoneyNoble5 = null;
    public static final PushSourceType kPushSourceMoneyNobleCard = null;
    public static final PushSourceType kPushSourceMoneyNobleCare = null;
    public static final PushSourceType kPushSourceMoneyNobleLottery = null;
    public static final PushSourceType kPushSourceMoneyPKReward = null;
    public static final PushSourceType kPushSourceMoneyPayLevel = null;
    public static final PushSourceType kPushSourceMoneyRecallNoble = null;
    public static final PushSourceType kPushSourceMoneyRecallNoble5 = null;
    public static final PushSourceType kPushSourceMoneyRedPacket = null;
    public static final PushSourceType kPushSourceMoneySpinach = null;
    public static final PushSourceType kPushSourceMoneyTurnoverMsg = null;
    public static final PushSourceType kPushSourceMoneyVipID = null;
    public static final PushSourceType kPushSourceMoneyWealthRank = null;
    public static final PushSourceType kPushSourceMoneyWeekCard = null;
    public static final PushSourceType kPushSourceMoneyWithdrawGuide = null;
    public static final PushSourceType kPushSourceMorningWish = null;
    public static final PushSourceType kPushSourceNTPickMe = null;
    public static final PushSourceType kPushSourceNearAnchor = null;
    public static final PushSourceType kPushSourceNearby = null;
    public static final PushSourceType kPushSourceNearbyMaster = null;
    public static final PushSourceType kPushSourceNewImMsg = null;
    public static final PushSourceType kPushSourceNewUserNoCoinGame = null;
    public static final PushSourceType kPushSourceNewUserNoCoinMall = null;
    public static final PushSourceType kPushSourceNoBehaviorOptimize = null;
    public static final PushSourceType kPushSourceNoLogin1 = null;
    public static final PushSourceType kPushSourceNoLogin2 = null;
    public static final PushSourceType kPushSourceNoLogin3 = null;
    public static final PushSourceType kPushSourceNormalOfficalNotify = null;
    public static final PushSourceType kPushSourceNotEnterGoldGame = null;
    public static final PushSourceType kPushSourceOfficalMsg = null;
    public static final PushSourceType kPushSourceOlaCashPacketParty = null;
    public static final PushSourceType kPushSourceOlaNewUser = null;
    public static final PushSourceType kPushSourceOlaNewUserStage1 = null;
    public static final PushSourceType kPushSourceOlaNewUserStage2 = null;
    public static final PushSourceType kPushSourceOlaNewUserStage3 = null;
    public static final PushSourceType kPushSourceOnlinePush = null;
    public static final PushSourceType kPushSourceOnmicro = null;
    public static final PushSourceType kPushSourceOther = null;
    public static final PushSourceType kPushSourceOtherFriend = null;
    public static final PushSourceType kPushSourceOutOfLine = null;
    public static final PushSourceType kPushSourcePayRecall = null;
    public static final PushSourceType kPushSourcePickMe = null;
    public static final PushSourceType kPushSourcePlatformFollowBBS = null;
    public static final PushSourceType kPushSourcePlatformFriendChannelSitdown = null;
    public static final PushSourceType kPushSourcePlatformGameUserGuideChannel = null;
    public static final PushSourceType kPushSourcePostTagRemoved = null;
    public static final PushSourceType kPushSourcePushLab = null;
    public static final PushSourceType kPushSourcePushMgr = null;
    public static final PushSourceType kPushSourceRadioActiveDeclineUser = null;
    public static final PushSourceType kPushSourceRecc = null;
    public static final PushSourceType kPushSourceRedPoint = null;
    public static final PushSourceType kPushSourceRemoveMaster = null;
    public static final PushSourceType kPushSourceReportNotify = null;
    public static final PushSourceType kPushSourceRepresentationNotify = null;
    public static final PushSourceType kPushSourceReturnCoin = null;
    public static final PushSourceType kPushSourceReturnCoinBeans = null;
    public static final PushSourceType kPushSourceReturnUsers = null;
    public static final PushSourceType kPushSourceRevenueChannelFansNotify = null;
    public static final PushSourceType kPushSourceRevenueOfficial = null;
    public static final PushSourceType kPushSourceRevenuePlayground = null;
    public static final PushSourceType kPushSourceRevenueShowRoom = null;
    public static final PushSourceType kPushSourceRevenueShowRoomFollow = null;
    public static final PushSourceType kPushSourceRewardingOffical = null;
    public static final PushSourceType kPushSourceRichtreeAskAnniversaryPendant = null;
    public static final PushSourceType kPushSourceRichtreeDaily = null;
    public static final PushSourceType kPushSourceRichtreeDailyGold = null;
    public static final PushSourceType kPushSourceRichtreeDrive = null;
    public static final PushSourceType kPushSourceRichtreeGold = null;
    public static final PushSourceType kPushSourceRichtreeLeaveMessage = null;
    public static final PushSourceType kPushSourceRichtreeOffical = null;
    public static final PushSourceType kPushSourceRichtreePetFeed = null;
    public static final PushSourceType kPushSourceRichtreePetFeed2 = null;
    public static final PushSourceType kPushSourceRichtreePetPowerZero = null;
    public static final PushSourceType kPushSourceRichtreeRebindWithdraw = null;
    public static final PushSourceType kPushSourceRichtreeSteal = null;
    public static final PushSourceType kPushSourceRichtreeWithdrawFail = null;
    public static final PushSourceType kPushSourceRichtreeWithdrawSuccess = null;
    public static final PushSourceType kPushSourceRichtreeWorkerNotify = null;
    public static final PushSourceType kPushSourceRoomRecommend = null;
    public static final PushSourceType kPushSourceRoomRrec = null;
    public static final PushSourceType kPushSourceRoomTeamupMatch = null;
    public static final PushSourceType kPushSourceSameCity = null;
    public static final PushSourceType kPushSourceSignInNotify = null;
    public static final PushSourceType kPushSourceSlotMachine = null;
    public static final PushSourceType kPushSourceSocialDiscoverPeople = null;
    public static final PushSourceType kPushSourceTagAdmin = null;
    public static final PushSourceType kPushSourceThreeWin = null;
    public static final PushSourceType kPushSourceTurnoverDiamond = null;
    public static final PushSourceType kPushSourceTurnoverOrder = null;
    public static final PushSourceType kPushSourceUGCTag = null;
    public static final PushSourceType kPushSourceUInfoViolations = null;
    public static final PushSourceType kPushSourceUnknown = null;
    public static final PushSourceType kPushSourceUnregUserSocial = null;
    public static final PushSourceType kPushSourceUserChat = null;
    public static final PushSourceType kPushSourceVegetealDaily = null;
    public static final PushSourceType kPushSourceVirtualRoomInvite = null;
    public static final PushSourceType kPushSourceWemeet = null;
    public static final PushSourceType kPushSourceYesterdayGame = null;
    private final int value;

    static {
        PushSourceType r0 = new PushSourceType("kPushSourceUnknown", 0, 0);
        kPushSourceUnknown = r0;
        PushSourceType r1 = new PushSourceType("kPushSourceFriend", 1, 1);
        kPushSourceFriend = r1;
        PushSourceType r3 = new PushSourceType("kPushSourceGameInvite", 2, 2);
        kPushSourceGameInvite = r3;
        PushSourceType r5 = new PushSourceType("kPushSourceAddrlistQuiz", 3, 3);
        kPushSourceAddrlistQuiz = r5;
        PushSourceType r7 = new PushSourceType("kPushSourceOnlinePush", 4, 4);
        kPushSourceOnlinePush = r7;
        PushSourceType r9 = new PushSourceType("kPushSourceCustomPush", 5, 5);
        kPushSourceCustomPush = r9;
        PushSourceType r11 = new PushSourceType("kPushSourceFloatPush", 6, 6);
        kPushSourceFloatPush = r11;
        PushSourceType r13 = new PushSourceType("kPushSourceNearby", 7, 7);
        kPushSourceNearby = r13;
        PushSourceType r15 = new PushSourceType("kPushSourceOther", 8, 10);
        kPushSourceOther = r15;
        PushSourceType r12 = new PushSourceType("kPushSourceTurnoverOrder", 9, 11);
        kPushSourceTurnoverOrder = r12;
        PushSourceType r8 = new PushSourceType("kPushSourceTurnoverDiamond", 10, 12);
        kPushSourceTurnoverDiamond = r8;
        PushSourceType r14 = new PushSourceType("kPushSourceMorningWish", 11, 13);
        kPushSourceMorningWish = r14;
        PushSourceType r10 = new PushSourceType("kPushSourceLowInnings", 12, 14);
        kPushSourceLowInnings = r10;
        PushSourceType r6 = new PushSourceType("kPushSourceOnmicro", 13, 15);
        kPushSourceOnmicro = r6;
        PushSourceType r4 = new PushSourceType("kPushSourceThreeWin", 14, 16);
        kPushSourceThreeWin = r4;
        PushSourceType r16 = new PushSourceType("kPushSourceFriendPlayGame", 15, 17);
        kPushSourceFriendPlayGame = r16;
        PushSourceType r17 = new PushSourceType("kPushSourceCityPlayGame", 16, 18);
        kPushSourceCityPlayGame = r17;
        PushSourceType r18 = new PushSourceType("kPushSourceFriendMaster", 17, 19);
        kPushSourceFriendMaster = r18;
        PushSourceType r19 = new PushSourceType("kPushSourceNearbyMaster", 18, 20);
        kPushSourceNearbyMaster = r19;
        PushSourceType r20 = new PushSourceType("kPushSourceGirlGameInvite", 19, 21);
        kPushSourceGirlGameInvite = r20;
        PushSourceType r21 = new PushSourceType("kPushSourceConstellationGameInvite", 20, 22);
        kPushSourceConstellationGameInvite = r21;
        PushSourceType r22 = new PushSourceType("kPushSourceIMGift", 21, 23);
        kPushSourceIMGift = r22;
        PushSourceType r23 = new PushSourceType("kPushSourceRoomRecommend", 22, 24);
        kPushSourceRoomRecommend = r23;
        PushSourceType r2 = new PushSourceType("kPushSourceGameRecommend", 23, 25);
        kPushSourceGameRecommend = r2;
        PushSourceType r24 = new PushSourceType("kPushSourceFemaleAnchor", 24, 26);
        kPushSourceFemaleAnchor = r24;
        PushSourceType r25 = new PushSourceType("kPushSourceLowActiveGame", 25, 27);
        kPushSourceLowActiveGame = r25;
        PushSourceType r26 = new PushSourceType("kPushSourceLowActiveVoiceRoom", 26, 28);
        kPushSourceLowActiveVoiceRoom = r26;
        PushSourceType r27 = new PushSourceType("kPushSourceLowActiveSociality", 27, 29);
        kPushSourceLowActiveSociality = r27;
        PushSourceType r28 = new PushSourceType("kPushSourceImLucky", 28, 35);
        kPushSourceImLucky = r28;
        PushSourceType r29 = new PushSourceType("kPushSourceChannel", 29, 36);
        kPushSourceChannel = r29;
        PushSourceType r30 = new PushSourceType("kPushSourcePayRecall", 30, 37);
        kPushSourcePayRecall = r30;
        PushSourceType r31 = new PushSourceType("kPushSourceGamePublic", 31, 38);
        kPushSourceGamePublic = r31;
        PushSourceType r32 = new PushSourceType("kPushSourceBBS", 32, 39);
        kPushSourceBBS = r32;
        PushSourceType r33 = new PushSourceType("kPushSourceBBSTagNewPost", 33, 40);
        kPushSourceBBSTagNewPost = r33;
        PushSourceType r34 = new PushSourceType("kPushSourceBBSAtMe", 34, 41);
        kPushSourceBBSAtMe = r34;
        PushSourceType r35 = new PushSourceType("kPushSourceBBSZoneTop", 35, 42);
        kPushSourceBBSZoneTop = r35;
        PushSourceType r36 = new PushSourceType("kPushSourceBBSZoneDigest", 36, 43);
        kPushSourceBBSZoneDigest = r36;
        PushSourceType r37 = new PushSourceType("kPushSourceBBSZoneRemoval", 37, 44);
        kPushSourceBBSZoneRemoval = r37;
        PushSourceType r38 = new PushSourceType("kPushSourceAndroidGuaranteeReccRoom", 38, 48);
        kPushSourceAndroidGuaranteeReccRoom = r38;
        PushSourceType r39 = new PushSourceType("kPushSourceAndroidGuaranteeGame", 39, 49);
        kPushSourceAndroidGuaranteeGame = r39;
        PushSourceType r40 = new PushSourceType("kPushSourceVegetealDaily", 40, 50);
        kPushSourceVegetealDaily = r40;
        PushSourceType r41 = new PushSourceType("kPushSourceDafuweng", 41, 51);
        kPushSourceDafuweng = r41;
        PushSourceType r42 = new PushSourceType("kPushSourceGoldCoinNewUser", 42, 52);
        kPushSourceGoldCoinNewUser = r42;
        PushSourceType r43 = new PushSourceType("kPushSourceClientGuarantee", 43, 53);
        kPushSourceClientGuarantee = r43;
        PushSourceType r44 = new PushSourceType("kPushSourceRichtreeGold", 44, 54);
        kPushSourceRichtreeGold = r44;
        PushSourceType r45 = new PushSourceType("kPushSourceRichtreeSteal", 45, 55);
        kPushSourceRichtreeSteal = r45;
        PushSourceType r46 = new PushSourceType("kPushSourceRichtreeDrive", 46, 56);
        kPushSourceRichtreeDrive = r46;
        PushSourceType r47 = new PushSourceType("kPushSourceRichtreeDaily", 47, 57);
        kPushSourceRichtreeDaily = r47;
        PushSourceType r48 = new PushSourceType("kPushSourceGameOffical", 48, 58);
        kPushSourceGameOffical = r48;
        PushSourceType r49 = new PushSourceType("kPushSourceVirtualRoomInvite", 49, 59);
        kPushSourceVirtualRoomInvite = r49;
        PushSourceType r50 = new PushSourceType("kPushSourceChannelTxt", 50, 60);
        kPushSourceChannelTxt = r50;
        PushSourceType r51 = new PushSourceType("kPushSourceChannelImage", 51, 61);
        kPushSourceChannelImage = r51;
        PushSourceType r52 = new PushSourceType("kPushSourceChannelGameInvite", 52, 62);
        kPushSourceChannelGameInvite = r52;
        PushSourceType r53 = new PushSourceType("kPushSourceChannelAt", 53, 63);
        kPushSourceChannelAt = r53;
        PushSourceType r54 = new PushSourceType("kPushSourceChannelEmoji", 54, 64);
        kPushSourceChannelEmoji = r54;
        PushSourceType r55 = new PushSourceType("kPushSourceNotEnterGoldGame", 55, 65);
        kPushSourceNotEnterGoldGame = r55;
        PushSourceType r56 = new PushSourceType("kPushSourceLowCoins", 56, 66);
        kPushSourceLowCoins = r56;
        PushSourceType r57 = new PushSourceType("kPushSourceHighCoins", 57, 67);
        kPushSourceHighCoins = r57;
        PushSourceType r58 = new PushSourceType("kPushSourceCoinUnlockGuideGame", 58, 68);
        kPushSourceCoinUnlockGuideGame = r58;
        PushSourceType r59 = new PushSourceType("kPushSourceCoinUnlockGuideMall", 59, 69);
        kPushSourceCoinUnlockGuideMall = r59;
        PushSourceType r60 = new PushSourceType("kPushSourceCoinLockGuideGame", 60, 70);
        kPushSourceCoinLockGuideGame = r60;
        PushSourceType r61 = new PushSourceType("kPushSourceCoinLottery", 61, 71);
        kPushSourceCoinLottery = r61;
        PushSourceType r62 = new PushSourceType("kPushSourceNoLogin1", 62, 72);
        kPushSourceNoLogin1 = r62;
        PushSourceType r63 = new PushSourceType("kPushSourceNoLogin2", 63, 73);
        kPushSourceNoLogin2 = r63;
        PushSourceType r64 = new PushSourceType("kPushSourceNoLogin3", 64, 74);
        kPushSourceNoLogin3 = r64;
        PushSourceType r65 = new PushSourceType("kPushSourceGuest1", 65, 75);
        kPushSourceGuest1 = r65;
        PushSourceType r66 = new PushSourceType("kPushSourceGuest2", 66, 76);
        kPushSourceGuest2 = r66;
        PushSourceType r67 = new PushSourceType("kPushSourceGuest3", 67, 77);
        kPushSourceGuest3 = r67;
        PushSourceType r68 = new PushSourceType("kPushSourceGuest4", 68, 78);
        kPushSourceGuest4 = r68;
        PushSourceType r69 = new PushSourceType("kPushSourceNearAnchor", 69, 79);
        kPushSourceNearAnchor = r69;
        PushSourceType r70 = new PushSourceType("kPushSourceSameCity", 70, 80);
        kPushSourceSameCity = r70;
        PushSourceType r71 = new PushSourceType("kPushSourceBisConnection", 71, 81);
        kPushSourceBisConnection = r71;
        PushSourceType r72 = new PushSourceType("kPushSourceBBSPostDiscuss", 72, 82);
        kPushSourceBBSPostDiscuss = r72;
        PushSourceType r73 = new PushSourceType("kPushSourceBBSCommentReply", 73, 83);
        kPushSourceBBSCommentReply = r73;
        PushSourceType r74 = new PushSourceType("kPushSourceBBSPostLike", 74, 84);
        kPushSourceBBSPostLike = r74;
        PushSourceType r75 = new PushSourceType("kPushSourceBBSCommentLike", 75, 85);
        kPushSourceBBSCommentLike = r75;
        PushSourceType r76 = new PushSourceType("kPushSourceOutOfLine", 76, 86);
        kPushSourceOutOfLine = r76;
        PushSourceType r77 = new PushSourceType("kPushSourceLike", 77, 87);
        kPushSourceLike = r77;
        PushSourceType r78 = new PushSourceType("kPushSourceOtherFriend", 78, 88);
        kPushSourceOtherFriend = r78;
        PushSourceType r79 = new PushSourceType("kPushSourceGrowthExper", 79, 89);
        kPushSourceGrowthExper = r79;
        PushSourceType r80 = new PushSourceType("kPushSourceWemeet", 80, 90);
        kPushSourceWemeet = r80;
        PushSourceType r81 = new PushSourceType("kPushSourceDiscoverpeople", 81, 91);
        kPushSourceDiscoverpeople = r81;
        PushSourceType r82 = new PushSourceType("kPushSourceRecc", 82, 92);
        kPushSourceRecc = r82;
        PushSourceType r83 = new PushSourceType("kPushSourceMoneyWithdrawGuide", 83, 93);
        kPushSourceMoneyWithdrawGuide = r83;
        PushSourceType r84 = new PushSourceType("kPushSourceAIEncourage", 84, 94);
        kPushSourceAIEncourage = r84;
        PushSourceType r85 = new PushSourceType("kPushSourcePickMe", 85, 95);
        kPushSourcePickMe = r85;
        PushSourceType r86 = new PushSourceType("kPushSourceRichtreeDailyGold", 86, 96);
        kPushSourceRichtreeDailyGold = r86;
        PushSourceType r87 = new PushSourceType("kPushSourcePushLab", 87, 98);
        kPushSourcePushLab = r87;
        PushSourceType r88 = new PushSourceType("kPushSourcePushMgr", 88, 99);
        kPushSourcePushMgr = r88;
        PushSourceType r89 = new PushSourceType("kPushSourceReturnCoin", 89, 100);
        kPushSourceReturnCoin = r89;
        PushSourceType r90 = new PushSourceType("kPushSourceGamePublicTableTennis", 90, 110);
        kPushSourceGamePublicTableTennis = r90;
        PushSourceType r91 = new PushSourceType("kPushSourceGamePublicLudo", 91, 111);
        kPushSourceGamePublicLudo = r91;
        PushSourceType r92 = new PushSourceType("kPushSourceGamePublicDafuweng", 92, 112);
        kPushSourceGamePublicDafuweng = r92;
        PushSourceType r93 = new PushSourceType("kPushSourceGamePublicIceHockey", 93, 113);
        kPushSourceGamePublicIceHockey = r93;
        PushSourceType r94 = new PushSourceType("kPushSourceGamePublicCaroms", 94, 114);
        kPushSourceGamePublicCaroms = r94;
        PushSourceType r95 = new PushSourceType("kPushSourceGamePublicPlaneTycoon", 95, 115);
        kPushSourceGamePublicPlaneTycoon = r95;
        PushSourceType r96 = new PushSourceType("kPushSourceGamePublicFriedGoldenFlower", 96, 116);
        kPushSourceGamePublicFriedGoldenFlower = r96;
        PushSourceType r97 = new PushSourceType("kPushSourceGamePublicSwordFighting", 97, 117);
        kPushSourceGamePublicSwordFighting = r97;
        PushSourceType r98 = new PushSourceType("kPushSourceGameDownloadFinish", 98, 118);
        kPushSourceGameDownloadFinish = r98;
        PushSourceType r99 = new PushSourceType("kPushSourceLowActiveStrategySocial", 99, 1001);
        kPushSourceLowActiveStrategySocial = r99;
        PushSourceType r100 = new PushSourceType("kPushSourceLowActiveStrategyGift", 100, 1002);
        kPushSourceLowActiveStrategyGift = r100;
        PushSourceType r101 = new PushSourceType("kPushSourceLowActiveStrategyLike", 101, 1003);
        kPushSourceLowActiveStrategyLike = r101;
        PushSourceType r102 = new PushSourceType("kPushSourceLowActiveStrategyGame", LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 1004);
        kPushSourceLowActiveStrategyGame = r102;
        PushSourceType r103 = new PushSourceType("kPushSourceLowActiveStrategyRoom", 103, 1005);
        kPushSourceLowActiveStrategyRoom = r103;
        PushSourceType r104 = new PushSourceType("kPushSourceLowActiveStrategyFriend", LocationRequest.PRIORITY_LOW_POWER, 1006);
        kPushSourceLowActiveStrategyFriend = r104;
        PushSourceType r105 = new PushSourceType("kPushSourcePlatformGameUserGuideChannel", LocationRequest.PRIORITY_NO_POWER, 1007);
        kPushSourcePlatformGameUserGuideChannel = r105;
        PushSourceType r106 = new PushSourceType("kPushSourcePlatformFriendChannelSitdown", 106, 1008);
        kPushSourcePlatformFriendChannelSitdown = r106;
        PushSourceType r107 = new PushSourceType("kPushSourcePlatformFollowBBS", 107, 1009);
        kPushSourcePlatformFollowBBS = r107;
        PushSourceType r108 = new PushSourceType("kPushSourceIndependentGameAIInvite", 108, 1010);
        kPushSourceIndependentGameAIInvite = r108;
        PushSourceType r109 = new PushSourceType("kPushSourceBBSRobotLike", 109, 1011);
        kPushSourceBBSRobotLike = r109;
        PushSourceType r110 = new PushSourceType("kPushSourceBBSNotifyPlus", 110, 1012);
        kPushSourceBBSNotifyPlus = r110;
        PushSourceType r111 = new PushSourceType("kPushSourceChannelOtherSitdownFollow", 111, 1013);
        kPushSourceChannelOtherSitdownFollow = r111;
        PushSourceType r112 = new PushSourceType("kPushSourceChannelOtherSitdownFriend", 112, 1014);
        kPushSourceChannelOtherSitdownFriend = r112;
        PushSourceType r113 = new PushSourceType("kPushSourceChannelChangeBoard", 113, 1015);
        kPushSourceChannelChangeBoard = r113;
        PushSourceType r114 = new PushSourceType("kPushSourceChannelLightUp", 114, 1016);
        kPushSourceChannelLightUp = r114;
        PushSourceType r115 = new PushSourceType("kPushSourceNewImMsg", 115, 1017);
        kPushSourceNewImMsg = r115;
        PushSourceType r116 = new PushSourceType("kPushSourceChannelInvite", 116, 1018);
        kPushSourceChannelInvite = r116;
        PushSourceType r117 = new PushSourceType("kPushSourceUserChat", 117, 1019);
        kPushSourceUserChat = r117;
        PushSourceType r118 = new PushSourceType("kPushSourceAddrlist", 118, 1020);
        kPushSourceAddrlist = r118;
        PushSourceType r119 = new PushSourceType("kPushSourceInformAgainst", 119, 1021);
        kPushSourceInformAgainst = r119;
        PushSourceType r120 = new PushSourceType("kPushSourceAIInviteGame", 120, 1022);
        kPushSourceAIInviteGame = r120;
        PushSourceType r121 = new PushSourceType("kPushSourceAISneerAt", 121, 1023);
        kPushSourceAISneerAt = r121;
        PushSourceType r122 = new PushSourceType("kPushSourceAIPraise", 122, Segment.SHARE_MINIMUM);
        kPushSourceAIPraise = r122;
        PushSourceType r123 = new PushSourceType("kPushSourceReportNotify", 123, 1025);
        kPushSourceReportNotify = r123;
        PushSourceType r124 = new PushSourceType("kPushSourceNormalOfficalNotify", 124, 1026);
        kPushSourceNormalOfficalNotify = r124;
        PushSourceType r125 = new PushSourceType("kPushSourceDepositWarnNotify", 125, 1027);
        kPushSourceDepositWarnNotify = r125;
        PushSourceType r126 = new PushSourceType("kPushSourceRepresentationNotify", 126, 1028);
        kPushSourceRepresentationNotify = r126;
        PushSourceType r127 = new PushSourceType("kPushSourceUGCTag", 127, 1029);
        kPushSourceUGCTag = r127;
        PushSourceType r128 = new PushSourceType("kPushSourceFollow", TJ.FLAG_FORCESSE3, 1030);
        kPushSourceFollow = r128;
        PushSourceType r129 = new PushSourceType("kPushSourceChannelWeakRelation", 129, 1031);
        kPushSourceChannelWeakRelation = r129;
        PushSourceType r130 = new PushSourceType("kPushSourceAIGameSevenDay", 130, 1032);
        kPushSourceAIGameSevenDay = r130;
        PushSourceType r131 = new PushSourceType("kPushSourceChannelDIYPush", 131, 1033);
        kPushSourceChannelDIYPush = r131;
        PushSourceType r132 = new PushSourceType("kPushSourceJoinApply", 132, 1101);
        kPushSourceJoinApply = r132;
        PushSourceType r133 = new PushSourceType("kPushSourceJoinAgree", 133, 1102);
        kPushSourceJoinAgree = r133;
        PushSourceType r134 = new PushSourceType("kPushSourceJoinReject", 134, 1103);
        kPushSourceJoinReject = r134;
        PushSourceType r135 = new PushSourceType("kPushSourceAddMaster", 135, 1104);
        kPushSourceAddMaster = r135;
        PushSourceType r136 = new PushSourceType("kPushSourceRemoveMaster", 136, 1105);
        kPushSourceRemoveMaster = r136;
        PushSourceType r137 = new PushSourceType("kPushSourceInviteJoin", 137, 1106);
        kPushSourceInviteJoin = r137;
        PushSourceType r138 = new PushSourceType("kPushSourceAcceptInviteJoin", 138, 1107);
        kPushSourceAcceptInviteJoin = r138;
        PushSourceType r139 = new PushSourceType("kPushSourceChannelActivity", 139, 1108);
        kPushSourceChannelActivity = r139;
        PushSourceType r140 = new PushSourceType("kPushSourceGroupPartyStart", 140, 1110);
        kPushSourceGroupPartyStart = r140;
        PushSourceType r141 = new PushSourceType("kPushSourceGroupPost", 141, 1112);
        kPushSourceGroupPost = r141;
        PushSourceType r142 = new PushSourceType("kPushSourceGroupAt", 142, 1113);
        kPushSourceGroupAt = r142;
        PushSourceType r143 = new PushSourceType("kPushSourceGrowthActDiwaliTaskNotify", 143, AdError.INTERNAL_ERROR_CODE);
        kPushSourceGrowthActDiwaliTaskNotify = r143;
        PushSourceType r144 = new PushSourceType("kPushSourceGrowthActDiwaliItemNotify", 144, AdError.CACHE_ERROR_CODE);
        kPushSourceGrowthActDiwaliItemNotify = r144;
        PushSourceType r145 = new PushSourceType("kPushSourceRichtreeWithdrawSuccess", 145, AdError.INTERNAL_ERROR_2003);
        kPushSourceRichtreeWithdrawSuccess = r145;
        PushSourceType r146 = new PushSourceType("kPushSourceRichtreeWithdrawFail", 146, AdError.INTERNAL_ERROR_2004);
        kPushSourceRichtreeWithdrawFail = r146;
        PushSourceType r147 = new PushSourceType("kPushSourceRichtreeRebindWithdraw", 147, 2005);
        kPushSourceRichtreeRebindWithdraw = r147;
        PushSourceType r148 = new PushSourceType("kPushSourceRichtreeOffical", 148, AdError.INTERNAL_ERROR_2006);
        kPushSourceRichtreeOffical = r148;
        PushSourceType r149 = new PushSourceType("kPushSourceGoldMallAward", 149, 2007);
        kPushSourceGoldMallAward = r149;
        PushSourceType r150 = new PushSourceType("kPushSourceRedPoint", 150, AdError.REMOTE_ADS_SERVICE_ERROR);
        kPushSourceRedPoint = r150;
        PushSourceType r151 = new PushSourceType("kPushSourceGoldCoin1", 151, AdError.INTERSTITIAL_AD_TIMEOUT);
        kPushSourceGoldCoin1 = r151;
        PushSourceType r152 = new PushSourceType("kPushSourceGoldCoin2", 152, 2010);
        kPushSourceGoldCoin2 = r152;
        PushSourceType r153 = new PushSourceType("kPushSourceGoldCoin3", 153, 2011);
        kPushSourceGoldCoin3 = r153;
        PushSourceType r154 = new PushSourceType("kPushSourceGoldCoin4", 154, 2012);
        kPushSourceGoldCoin4 = r154;
        PushSourceType r155 = new PushSourceType("kPushSourceGoldGift", 155, 2013);
        kPushSourceGoldGift = r155;
        PushSourceType r156 = new PushSourceType("kPushSourceFbAddrlist", 156, 2014);
        kPushSourceFbAddrlist = r156;
        PushSourceType r157 = new PushSourceType("kPushSourceYesterdayGame", 157, 2015);
        kPushSourceYesterdayGame = r157;
        PushSourceType r158 = new PushSourceType("kPushSourceInactionGame", 158, 2016);
        kPushSourceInactionGame = r158;
        PushSourceType r159 = new PushSourceType("kPushSourceInactionRoom", 159, 2017);
        kPushSourceInactionRoom = r159;
        PushSourceType r160 = new PushSourceType("kPushSourceInactionSocial", 160, 2018);
        kPushSourceInactionSocial = r160;
        PushSourceType r161 = new PushSourceType("kPushSourceUnregUserSocial", 161, 2019);
        kPushSourceUnregUserSocial = r161;
        PushSourceType r162 = new PushSourceType("kPushSourceRewardingOffical", 162, 2020);
        kPushSourceRewardingOffical = r162;
        PushSourceType r163 = new PushSourceType("kPushSourceNewUserNoCoinGame", 163, 2021);
        kPushSourceNewUserNoCoinGame = r163;
        PushSourceType r164 = new PushSourceType("kPushSourceNewUserNoCoinMall", 164, 2022);
        kPushSourceNewUserNoCoinMall = r164;
        PushSourceType r165 = new PushSourceType("kPushSourceCoreUserInvite", 165, 2023);
        kPushSourceCoreUserInvite = r165;
        PushSourceType r166 = new PushSourceType("kPushSourceRadioActiveDeclineUser", 166, 2024);
        kPushSourceRadioActiveDeclineUser = r166;
        PushSourceType r167 = new PushSourceType("kPushSourcePostTagRemoved", 167, 2025);
        kPushSourcePostTagRemoved = r167;
        PushSourceType r168 = new PushSourceType("kPushSourceTagAdmin", 168, 2026);
        kPushSourceTagAdmin = r168;
        PushSourceType r169 = new PushSourceType("kPushSourceOlaNewUser", 169, 2027);
        kPushSourceOlaNewUser = r169;
        PushSourceType r170 = new PushSourceType("kPushSourceSlotMachine", 170, 2028);
        kPushSourceSlotMachine = r170;
        PushSourceType r171 = new PushSourceType("kPushSourceSignInNotify", 171, 2029);
        kPushSourceSignInNotify = r171;
        PushSourceType r172 = new PushSourceType("kPushSourceOlaNewUserStage1", 172, 2030);
        kPushSourceOlaNewUserStage1 = r172;
        PushSourceType r173 = new PushSourceType("kPushSourceOlaNewUserStage2", 173, 2031);
        kPushSourceOlaNewUserStage2 = r173;
        PushSourceType r174 = new PushSourceType("kPushSourceOlaNewUserStage3", 174, 2033);
        kPushSourceOlaNewUserStage3 = r174;
        PushSourceType r175 = new PushSourceType("kPushSourceFriendsJoinHago", 175, 2034);
        kPushSourceFriendsJoinHago = r175;
        PushSourceType r176 = new PushSourceType("kPushSourceOlaCashPacketParty", 176, 2035);
        kPushSourceOlaCashPacketParty = r176;
        PushSourceType r177 = new PushSourceType("kPushSourceReturnCoinBeans", 177, 2036);
        kPushSourceReturnCoinBeans = r177;
        PushSourceType r178 = new PushSourceType("kPushSourceChickenManor", 178, 2037);
        kPushSourceChickenManor = r178;
        PushSourceType r179 = new PushSourceType("kPushSourceChannelFamilyTransferOwner", 179, 2038);
        kPushSourceChannelFamilyTransferOwner = r179;
        PushSourceType r180 = new PushSourceType("kPushSourceNoBehaviorOptimize", 180, 2039);
        kPushSourceNoBehaviorOptimize = r180;
        PushSourceType r181 = new PushSourceType("kPushSourceBBSCommentHighQuality", 181, 2040);
        kPushSourceBBSCommentHighQuality = r181;
        PushSourceType r182 = new PushSourceType("kPushSourceFollowHostNotice", 182, 2041);
        kPushSourceFollowHostNotice = r182;
        PushSourceType r183 = new PushSourceType("kPushSourceClient", 183, AdError.MEDIATION_ERROR_CODE);
        kPushSourceClient = r183;
        PushSourceType r184 = new PushSourceType("kPushSourceRevenueChannelFansNotify", 184, 4001);
        kPushSourceRevenueChannelFansNotify = r184;
        PushSourceType r185 = new PushSourceType("kPushSourceRevenuePlayground", 185, 4002);
        kPushSourceRevenuePlayground = r185;
        PushSourceType r186 = new PushSourceType("kPushSourceRevenueOfficial", 186, 4003);
        kPushSourceRevenueOfficial = r186;
        PushSourceType r187 = new PushSourceType("kPushSourceRevenueShowRoom", 187, 4101);
        kPushSourceRevenueShowRoom = r187;
        PushSourceType r188 = new PushSourceType("kPushSourceRevenueShowRoomFollow", 188, 4102);
        kPushSourceRevenueShowRoomFollow = r188;
        PushSourceType r189 = new PushSourceType("kPushSourceRichtreeWorkerNotify", 189, 5002);
        kPushSourceRichtreeWorkerNotify = r189;
        PushSourceType r190 = new PushSourceType("kPushSourceRichtreePetPowerZero", 190, 5003);
        kPushSourceRichtreePetPowerZero = r190;
        PushSourceType r191 = new PushSourceType("kPushSourceRichtreePetFeed", 191, 5004);
        kPushSourceRichtreePetFeed = r191;
        PushSourceType r192 = new PushSourceType("kPushSourceRichtreePetFeed2", 192, 5005);
        kPushSourceRichtreePetFeed2 = r192;
        PushSourceType r193 = new PushSourceType("kPushSourceRichtreeLeaveMessage", 193, 5006);
        kPushSourceRichtreeLeaveMessage = r193;
        PushSourceType r194 = new PushSourceType("kPushSourceRichtreeAskAnniversaryPendant", 194, 5007);
        kPushSourceRichtreeAskAnniversaryPendant = r194;
        PushSourceType r195 = new PushSourceType("kPushSourceChickenManorLeaveMessage", 195, 5008);
        kPushSourceChickenManorLeaveMessage = r195;
        PushSourceType r196 = new PushSourceType("kPushSourceChickenManorInvite", 196, 5009);
        kPushSourceChickenManorInvite = r196;
        PushSourceType r197 = new PushSourceType("kPushSourceChickenManorDrive", 197, 5010);
        kPushSourceChickenManorDrive = r197;
        PushSourceType r198 = new PushSourceType("kPushSourceBalloonShootingOfficialAccount", 198, 5050);
        kPushSourceBalloonShootingOfficialAccount = r198;
        PushSourceType r199 = new PushSourceType("kPushSourceCashHouseBoomHouse", 199, 6001);
        kPushSourceCashHouseBoomHouse = r199;
        PushSourceType r200 = new PushSourceType("kPushSourceCashHouseFriendApply", CrashConfig.DEFAULT_MAX_NO_OF_LINES, 6002);
        kPushSourceCashHouseFriendApply = r200;
        PushSourceType r201 = new PushSourceType("kPushSourceCashHouseApplyPass", 201, 6003);
        kPushSourceCashHouseApplyPass = r201;
        PushSourceType r202 = new PushSourceType("kPushSourceCashHouseFriendAddByInvited", 202, AuthCode.StatusCode.PERMISSION_NOT_EXIST);
        kPushSourceCashHouseFriendAddByInvited = r202;
        PushSourceType r203 = new PushSourceType("kPushSourceCashHouseGetMoneyNotify", 203, AuthCode.StatusCode.PERMISSION_NOT_AUTHORIZED);
        kPushSourceCashHouseGetMoneyNotify = r203;
        PushSourceType r204 = new PushSourceType("kPushSourceCashHouseMoneyStolenNotify", MaxErrorCodes.NO_FILL, AuthCode.StatusCode.PERMISSION_EXPIRED);
        kPushSourceCashHouseMoneyStolenNotify = r204;
        PushSourceType r205 = new PushSourceType("kPushSourceCashHouseBeExpelledNotify", 205, 6007);
        kPushSourceCashHouseBeExpelledNotify = r205;
        PushSourceType r206 = new PushSourceType("kPushSourceCashHouseLoginReceiveBricksNotify", 206, 6008);
        kPushSourceCashHouseLoginReceiveBricksNotify = r206;
        PushSourceType r207 = new PushSourceType("kPushSourceCashHouseReceiveCashNotify", 207, 6009);
        kPushSourceCashHouseReceiveCashNotify = r207;
        PushSourceType r208 = new PushSourceType("kPushSourceGangupRewardInfoNotify", 208, 6050);
        kPushSourceGangupRewardInfoNotify = r208;
        PushSourceType r209 = new PushSourceType("kPushSourceChannelAct", 209, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR_CODE);
        kPushSourceChannelAct = r209;
        PushSourceType r210 = new PushSourceType("kPushSourceNTPickMe", 210, JosStatusCodes.RTN_CODE_NO_SUPPORT_JOS);
        kPushSourceNTPickMe = r210;
        PushSourceType r211 = new PushSourceType("kPushSourceKHNewUser", 211, 9001);
        kPushSourceKHNewUser = r211;
        PushSourceType r212 = new PushSourceType("kPushSourceKHActiveUser", 212, ConnectionResult.DRIVE_EXTERNAL_STORAGE_REQUIRED);
        kPushSourceKHActiveUser = r212;
        PushSourceType r213 = new PushSourceType("kPushSourceKHOnMic", 213, ConnectionResult.RESTRICTED_PROFILE);
        kPushSourceKHOnMic = r213;
        PushSourceType r214 = new PushSourceType("kPushSourceKHOpenGame", 214, ConnectionResult.SERVICE_UPDATING);
        kPushSourceKHOpenGame = r214;
        PushSourceType r215 = new PushSourceType("kPushSourceKSigningAssisatant", 215, ConnectionResult.SIGN_IN_FAILED);
        kPushSourceKSigningAssisatant = r215;
        PushSourceType r216 = new PushSourceType("kPushSourceBBSFocusTagNewPost", 216, 120);
        kPushSourceBBSFocusTagNewPost = r216;
        PushSourceType r217 = new PushSourceType("kPushSource3DPartyInviteCode", 217, 10004);
        kPushSource3DPartyInviteCode = r217;
        PushSourceType r218 = new PushSourceType("kPushSourceIMInternal", 218, 121);
        kPushSourceIMInternal = r218;
        PushSourceType r219 = new PushSourceType("kPushSourceBotInvite", 219, 122);
        kPushSourceBotInvite = r219;
        PushSourceType r220 = new PushSourceType("kPushSourceLowActivateRecall", 220, 1035);
        kPushSourceLowActivateRecall = r220;
        PushSourceType r221 = new PushSourceType("kPushSourceReturnUsers", 221, 1036);
        kPushSourceReturnUsers = r221;
        PushSourceType r222 = new PushSourceType("kPushSourceAnchorBroker2", 222, 123);
        kPushSourceAnchorBroker2 = r222;
        PushSourceType r223 = new PushSourceType("kPushSourceMoneyFirstPack", 223, 4201);
        kPushSourceMoneyFirstPack = r223;
        PushSourceType r224 = new PushSourceType("kPushSourceMoneyFamily", 224, 4202);
        kPushSourceMoneyFamily = r224;
        PushSourceType r225 = new PushSourceType("kPushSourceMoneyFamilyParty", 225, 4203);
        kPushSourceMoneyFamilyParty = r225;
        PushSourceType r226 = new PushSourceType("kPushSourceMoneySpinach", 226, 4204);
        kPushSourceMoneySpinach = r226;
        PushSourceType r227 = new PushSourceType("kPushSourceMoneyWeekCard", 227, 4205);
        kPushSourceMoneyWeekCard = r227;
        PushSourceType r228 = new PushSourceType("kPushSourceMoneyPKReward", 228, 4206);
        kPushSourceMoneyPKReward = r228;
        PushSourceType r229 = new PushSourceType("kPushSourceMoneyWealthRank", 229, 4207);
        kPushSourceMoneyWealthRank = r229;
        PushSourceType r230 = new PushSourceType("kPushSourceMoneyNobleLottery", 230, 4208);
        kPushSourceMoneyNobleLottery = r230;
        PushSourceType r231 = new PushSourceType("kPushSourceMoneyGoldBeanRecharge", 231, 4209);
        kPushSourceMoneyGoldBeanRecharge = r231;
        PushSourceType r232 = new PushSourceType("kPushSourceMoneyBuildingBlocks", 232, 4210);
        kPushSourceMoneyBuildingBlocks = r232;
        PushSourceType r233 = new PushSourceType("kPushSourceMoneyRecallNoble", 233, 4211);
        kPushSourceMoneyRecallNoble = r233;
        PushSourceType r234 = new PushSourceType("kPushSourceMoneyNoble", 234, 4212);
        kPushSourceMoneyNoble = r234;
        PushSourceType r235 = new PushSourceType("kPushSourceMoneyGashapon", 235, 4213);
        kPushSourceMoneyGashapon = r235;
        PushSourceType r236 = new PushSourceType("kPushSourceMoneyTurnoverMsg", 236, 4214);
        kPushSourceMoneyTurnoverMsg = r236;
        PushSourceType r237 = new PushSourceType("kPushSourceMoneyRecallNoble5", 237, 4215);
        kPushSourceMoneyRecallNoble5 = r237;
        PushSourceType r238 = new PushSourceType("kPushSourceMoneyPayLevel", 238, 4216);
        kPushSourceMoneyPayLevel = r238;
        PushSourceType r239 = new PushSourceType("kPushSourceMoneyNobleCare", 239, 4217);
        kPushSourceMoneyNobleCare = r239;
        PushSourceType r240 = new PushSourceType("kPushSourceMoneyNoble5", 240, 4218);
        kPushSourceMoneyNoble5 = r240;
        PushSourceType r241 = new PushSourceType("kPushSourceMoneyVipID", 241, 4219);
        kPushSourceMoneyVipID = r241;
        PushSourceType r242 = new PushSourceType("kPushSourceMoneyRedPacket", 242, 4220);
        kPushSourceMoneyRedPacket = r242;
        PushSourceType r243 = new PushSourceType("kPushSourceMoneyFleetTask", 243, 4221);
        kPushSourceMoneyFleetTask = r243;
        PushSourceType r244 = new PushSourceType("kPushSourceMoneyCouples", 244, 4222);
        kPushSourceMoneyCouples = r244;
        PushSourceType r245 = new PushSourceType("kPushSourceMoneyNobleCard", 245, 4223);
        kPushSourceMoneyNobleCard = r245;
        PushSourceType r246 = new PushSourceType("kPushSourceMoneyLiveRank", 246, 4224);
        kPushSourceMoneyLiveRank = r246;
        PushSourceType r247 = new PushSourceType("kPushSourceMoneyDress3D", 247, 4225);
        kPushSourceMoneyDress3D = r247;
        PushSourceType r248 = new PushSourceType("kPushSourceChannelBase", 248, 1202);
        kPushSourceChannelBase = r248;
        PushSourceType r249 = new PushSourceType("kPushSourceKtvBiz", 249, 119);
        kPushSourceKtvBiz = r249;
        PushSourceType r250 = new PushSourceType("kPushSourceRoomTeamupMatch", 250, 6051);
        kPushSourceRoomTeamupMatch = r250;
        PushSourceType r251 = new PushSourceType("kPushSourceRoomRrec", 251, 1037);
        kPushSourceRoomRrec = r251;
        PushSourceType r252 = new PushSourceType("kPushSourceOfficalMsg", 252, 1038);
        kPushSourceOfficalMsg = r252;
        PushSourceType r253 = new PushSourceType("kPushSourceUInfoViolations", 253, 1039);
        kPushSourceUInfoViolations = r253;
        PushSourceType r254 = new PushSourceType("kPushSourceSocialDiscoverPeople", 254, 124);
        kPushSourceSocialDiscoverPeople = r254;
        PushSourceType r255 = new PushSourceType("UNRECOGNIZED", 255, -1);
        UNRECOGNIZED = r255;
        $VALUES = new PushSourceType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r12, r8, r14, r10, r6, r4, r16, r17, r18, r19, r20, r21, r22, r23, r2, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139, r140, r141, r142, r143, r144, r145, r146, r147, r148, r149, r150, r151, r152, r153, r154, r155, r156, r157, r158, r159, r160, r161, r162, r163, r164, r165, r166, r167, r168, r169, r170, r171, r172, r173, r174, r175, r176, r177, r178, r179, r180, r181, r182, r183, r184, r185, r186, r187, r188, r189, r190, r191, r192, r193, r194, r195, r196, r197, r198, r199, r200, r201, r202, r203, r204, r205, r206, r207, r208, r209, r210, r211, r212, r213, r214, r215, r216, r217, r218, r219, r220, r221, r222, r223, r224, r225, r226, r227, r228, r229, r230, r231, r232, r233, r234, r235, r236, r237, r238, r239, r240, r241, r242, r243, r244, r245, r246, r247, r248, r249, r250, r251, r252, r253, r254, r255};
        ADAPTER = ProtoAdapter.newEnumAdapter(PushSourceType.class);
    }

    private PushSourceType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static PushSourceType fromValue(int r1) {
        if (r1 == 1112) goto L526;
        if (r1 == 1113) goto L524;
        switch(r1) {
            case 0: goto L522;
            case 1: goto L520;
            case 2: goto L518;
            case 3: goto L516;
            case 4: goto L514;
            case 5: goto L512;
            case 6: goto L510;
            case 7: goto L508;
            default: goto L7;
        };
    L7:
        switch(r1) {
            case 10: goto L506;
            case 11: goto L504;
            case 12: goto L502;
            case 13: goto L500;
            case 14: goto L498;
            case 15: goto L496;
            case 16: goto L494;
            case 17: goto L492;
            case 18: goto L490;
            case 19: goto L488;
            case 20: goto L486;
            case 21: goto L484;
            case 22: goto L482;
            case 23: goto L480;
            case 24: goto L478;
            case 25: goto L476;
            case 26: goto L474;
            case 27: goto L472;
            case 28: goto L470;
            case 29: goto L468;
            default: goto L8;
        };
    L8:
        switch(r1) {
            case 35: goto L466;
            case 36: goto L464;
            case 37: goto L462;
            case 38: goto L460;
            case 39: goto L458;
            case 40: goto L456;
            case 41: goto L454;
            case 42: goto L452;
            case 43: goto L450;
            case 44: goto L448;
            default: goto L9;
        };
    L9:
        switch(r1) {
            case 48: goto L446;
            case 49: goto L444;
            case 50: goto L442;
            case 51: goto L440;
            case 52: goto L438;
            case 53: goto L436;
            case 54: goto L434;
            case 55: goto L432;
            case 56: goto L430;
            case 57: goto L428;
            case 58: goto L426;
            case 59: goto L424;
            case 60: goto L422;
            case 61: goto L420;
            case 62: goto L418;
            case 63: goto L416;
            case 64: goto L414;
            case 65: goto L412;
            case 66: goto L410;
            case 67: goto L408;
            case 68: goto L406;
            case 69: goto L404;
            case 70: goto L402;
            case 71: goto L400;
            case 72: goto L398;
            case 73: goto L396;
            case 74: goto L394;
            case 75: goto L392;
            case 76: goto L390;
            case 77: goto L388;
            case 78: goto L386;
            case 79: goto L384;
            case 80: goto L382;
            case 81: goto L380;
            case 82: goto L378;
            case 83: goto L376;
            case 84: goto L374;
            case 85: goto L372;
            case 86: goto L370;
            case 87: goto L368;
            case 88: goto L366;
            case 89: goto L364;
            case 90: goto L362;
            case 91: goto L360;
            case 92: goto L358;
            case 93: goto L356;
            case 94: goto L354;
            case 95: goto L352;
            case 96: goto L350;
            case 1110: goto L348;
            case 1202: goto L346;
            case 2001: goto L344;
            case 2002: goto L342;
            case 2003: goto L340;
            case 2004: goto L338;
            case 2005: goto L336;
            case 2006: goto L334;
            case 2007: goto L332;
            case 2008: goto L330;
            case 2009: goto L328;
            case 2010: goto L326;
            case 2011: goto L324;
            case 2012: goto L322;
            case 2013: goto L320;
            case 2014: goto L318;
            case 2015: goto L316;
            case 2016: goto L314;
            case 2017: goto L312;
            case 2018: goto L310;
            case 2019: goto L308;
            case 2020: goto L306;
            case 2021: goto L304;
            case 2022: goto L302;
            case 2023: goto L300;
            case 2024: goto L298;
            case 2025: goto L296;
            case 2026: goto L294;
            case 2027: goto L292;
            case 2028: goto L290;
            case 2029: goto L288;
            case 2030: goto L286;
            case 2031: goto L284;
            case 2033: goto L282;
            case 2034: goto L280;
            case 2035: goto L278;
            case 2036: goto L276;
            case 2037: goto L274;
            case 2038: goto L272;
            case 2039: goto L270;
            case 2040: goto L268;
            case 2041: goto L266;
            case 3001: goto L264;
            case 4001: goto L262;
            case 4002: goto L260;
            case 4003: goto L258;
            case 4101: goto L256;
            case 4102: goto L254;
            case 4201: goto L252;
            case 4202: goto L250;
            case 4203: goto L248;
            case 4204: goto L246;
            case 4205: goto L244;
            case 4206: goto L242;
            case 4207: goto L240;
            case 4208: goto L238;
            case 4209: goto L236;
            case 4210: goto L234;
            case 4211: goto L232;
            case 4212: goto L230;
            case 4213: goto L228;
            case 4214: goto L226;
            case 4215: goto L224;
            case 4216: goto L222;
            case 4217: goto L220;
            case 4218: goto L218;
            case 4219: goto L216;
            case 4220: goto L214;
            case 4221: goto L212;
            case 4222: goto L210;
            case 4223: goto L208;
            case 4224: goto L206;
            case 4225: goto L204;
            case 5002: goto L202;
            case 5003: goto L200;
            case 5004: goto L198;
            case 5005: goto L196;
            case 5006: goto L194;
            case 5007: goto L192;
            case 5008: goto L190;
            case 5009: goto L188;
            case 5010: goto L186;
            case 5050: goto L184;
            case 6001: goto L182;
            case 6002: goto L180;
            case 6003: goto L178;
            case 6004: goto L176;
            case 6005: goto L174;
            case 6006: goto L172;
            case 6007: goto L170;
            case 6008: goto L168;
            case 6009: goto L166;
            case 6050: goto L164;
            case 6051: goto L162;
            case 7001: goto L160;
            case 8001: goto L158;
            case 9001: goto L156;
            case 9002: goto L154;
            case 9003: goto L152;
            case 9004: goto L150;
            case 9005: goto L148;
            case 10004: goto L146;
            default: goto L10;
        };
    L10:
        switch(r1) {
            case 98: goto L144;
            case 99: goto L142;
            case 100: goto L140;
            default: goto L11;
        };
    L11:
        switch(r1) {
            case 110: goto L138;
            case 111: goto L136;
            case 112: goto L134;
            case 113: goto L132;
            case 114: goto L130;
            case 115: goto L128;
            case 116: goto L126;
            case 117: goto L124;
            case 118: goto L122;
            case 119: goto L120;
            case 120: goto L118;
            case 121: goto L116;
            case 122: goto L114;
            case 123: goto L112;
            case 124: goto L110;
            default: goto L12;
        };
    L12:
        switch(r1) {
            case 1001: goto L108;
            case 1002: goto L106;
            case 1003: goto L104;
            case 1004: goto L102;
            case 1005: goto L100;
            case 1006: goto L98;
            case 1007: goto L96;
            case 1008: goto L94;
            case 1009: goto L92;
            case 1010: goto L90;
            case 1011: goto L88;
            case 1012: goto L86;
            case 1013: goto L84;
            case 1014: goto L82;
            case 1015: goto L80;
            case 1016: goto L78;
            case 1017: goto L76;
            case 1018: goto L74;
            case 1019: goto L72;
            case 1020: goto L70;
            case 1021: goto L68;
            case 1022: goto L66;
            case 1023: goto L64;
            case 1024: goto L62;
            case 1025: goto L60;
            case 1026: goto L58;
            case 1027: goto L56;
            case 1028: goto L54;
            case 1029: goto L52;
            case 1030: goto L50;
            case 1031: goto L48;
            case 1032: goto L46;
            case 1033: goto L44;
            default: goto L13;
        };
    L13:
        switch(r1) {
            case 1035: goto L42;
            case 1036: goto L40;
            case 1037: goto L38;
            case 1038: goto L36;
            case 1039: goto L34;
            default: goto L14;
        };
    L14:
        switch(r1) {
            case 1101: goto L32;
            case 1102: goto L30;
            case 1103: goto L28;
            case 1104: goto L26;
            case 1105: goto L24;
            case 1106: goto L22;
            case 1107: goto L20;
            case 1108: goto L18;
            default: goto L16;
        };
    L16:
        return UNRECOGNIZED;
    L18:
        return kPushSourceChannelActivity;
    L20:
        return kPushSourceAcceptInviteJoin;
    L22:
        return kPushSourceInviteJoin;
    L24:
        return kPushSourceRemoveMaster;
    L26:
        return kPushSourceAddMaster;
    L28:
        return kPushSourceJoinReject;
    L30:
        return kPushSourceJoinAgree;
    L32:
        return kPushSourceJoinApply;
    L34:
        return kPushSourceUInfoViolations;
    L36:
        return kPushSourceOfficalMsg;
    L38:
        return kPushSourceRoomRrec;
    L40:
        return kPushSourceReturnUsers;
    L42:
        return kPushSourceLowActivateRecall;
    L44:
        return kPushSourceChannelDIYPush;
    L46:
        return kPushSourceAIGameSevenDay;
    L48:
        return kPushSourceChannelWeakRelation;
    L50:
        return kPushSourceFollow;
    L52:
        return kPushSourceUGCTag;
    L54:
        return kPushSourceRepresentationNotify;
    L56:
        return kPushSourceDepositWarnNotify;
    L58:
        return kPushSourceNormalOfficalNotify;
    L60:
        return kPushSourceReportNotify;
    L62:
        return kPushSourceAIPraise;
    L64:
        return kPushSourceAISneerAt;
    L66:
        return kPushSourceAIInviteGame;
    L68:
        return kPushSourceInformAgainst;
    L70:
        return kPushSourceAddrlist;
    L72:
        return kPushSourceUserChat;
    L74:
        return kPushSourceChannelInvite;
    L76:
        return kPushSourceNewImMsg;
    L78:
        return kPushSourceChannelLightUp;
    L80:
        return kPushSourceChannelChangeBoard;
    L82:
        return kPushSourceChannelOtherSitdownFriend;
    L84:
        return kPushSourceChannelOtherSitdownFollow;
    L86:
        return kPushSourceBBSNotifyPlus;
    L88:
        return kPushSourceBBSRobotLike;
    L90:
        return kPushSourceIndependentGameAIInvite;
    L92:
        return kPushSourcePlatformFollowBBS;
    L94:
        return kPushSourcePlatformFriendChannelSitdown;
    L96:
        return kPushSourcePlatformGameUserGuideChannel;
    L98:
        return kPushSourceLowActiveStrategyFriend;
    L100:
        return kPushSourceLowActiveStrategyRoom;
    L102:
        return kPushSourceLowActiveStrategyGame;
    L104:
        return kPushSourceLowActiveStrategyLike;
    L106:
        return kPushSourceLowActiveStrategyGift;
    L108:
        return kPushSourceLowActiveStrategySocial;
    L110:
        return kPushSourceSocialDiscoverPeople;
    L112:
        return kPushSourceAnchorBroker2;
    L114:
        return kPushSourceBotInvite;
    L116:
        return kPushSourceIMInternal;
    L118:
        return kPushSourceBBSFocusTagNewPost;
    L120:
        return kPushSourceKtvBiz;
    L122:
        return kPushSourceGameDownloadFinish;
    L124:
        return kPushSourceGamePublicSwordFighting;
    L126:
        return kPushSourceGamePublicFriedGoldenFlower;
    L128:
        return kPushSourceGamePublicPlaneTycoon;
    L130:
        return kPushSourceGamePublicCaroms;
    L132:
        return kPushSourceGamePublicIceHockey;
    L134:
        return kPushSourceGamePublicDafuweng;
    L136:
        return kPushSourceGamePublicLudo;
    L138:
        return kPushSourceGamePublicTableTennis;
    L140:
        return kPushSourceReturnCoin;
    L142:
        return kPushSourcePushMgr;
    L144:
        return kPushSourcePushLab;
    L146:
        return kPushSource3DPartyInviteCode;
    L148:
        return kPushSourceKSigningAssisatant;
    L150:
        return kPushSourceKHOpenGame;
    L152:
        return kPushSourceKHOnMic;
    L154:
        return kPushSourceKHActiveUser;
    L156:
        return kPushSourceKHNewUser;
    L158:
        return kPushSourceNTPickMe;
    L160:
        return kPushSourceChannelAct;
    L162:
        return kPushSourceRoomTeamupMatch;
    L164:
        return kPushSourceGangupRewardInfoNotify;
    L166:
        return kPushSourceCashHouseReceiveCashNotify;
    L168:
        return kPushSourceCashHouseLoginReceiveBricksNotify;
    L170:
        return kPushSourceCashHouseBeExpelledNotify;
    L172:
        return kPushSourceCashHouseMoneyStolenNotify;
    L174:
        return kPushSourceCashHouseGetMoneyNotify;
    L176:
        return kPushSourceCashHouseFriendAddByInvited;
    L178:
        return kPushSourceCashHouseApplyPass;
    L180:
        return kPushSourceCashHouseFriendApply;
    L182:
        return kPushSourceCashHouseBoomHouse;
    L184:
        return kPushSourceBalloonShootingOfficialAccount;
    L186:
        return kPushSourceChickenManorDrive;
    L188:
        return kPushSourceChickenManorInvite;
    L190:
        return kPushSourceChickenManorLeaveMessage;
    L192:
        return kPushSourceRichtreeAskAnniversaryPendant;
    L194:
        return kPushSourceRichtreeLeaveMessage;
    L196:
        return kPushSourceRichtreePetFeed2;
    L198:
        return kPushSourceRichtreePetFeed;
    L200:
        return kPushSourceRichtreePetPowerZero;
    L202:
        return kPushSourceRichtreeWorkerNotify;
    L204:
        return kPushSourceMoneyDress3D;
    L206:
        return kPushSourceMoneyLiveRank;
    L208:
        return kPushSourceMoneyNobleCard;
    L210:
        return kPushSourceMoneyCouples;
    L212:
        return kPushSourceMoneyFleetTask;
    L214:
        return kPushSourceMoneyRedPacket;
    L216:
        return kPushSourceMoneyVipID;
    L218:
        return kPushSourceMoneyNoble5;
    L220:
        return kPushSourceMoneyNobleCare;
    L222:
        return kPushSourceMoneyPayLevel;
    L224:
        return kPushSourceMoneyRecallNoble5;
    L226:
        return kPushSourceMoneyTurnoverMsg;
    L228:
        return kPushSourceMoneyGashapon;
    L230:
        return kPushSourceMoneyNoble;
    L232:
        return kPushSourceMoneyRecallNoble;
    L234:
        return kPushSourceMoneyBuildingBlocks;
    L236:
        return kPushSourceMoneyGoldBeanRecharge;
    L238:
        return kPushSourceMoneyNobleLottery;
    L240:
        return kPushSourceMoneyWealthRank;
    L242:
        return kPushSourceMoneyPKReward;
    L244:
        return kPushSourceMoneyWeekCard;
    L246:
        return kPushSourceMoneySpinach;
    L248:
        return kPushSourceMoneyFamilyParty;
    L250:
        return kPushSourceMoneyFamily;
    L252:
        return kPushSourceMoneyFirstPack;
    L254:
        return kPushSourceRevenueShowRoomFollow;
    L256:
        return kPushSourceRevenueShowRoom;
    L258:
        return kPushSourceRevenueOfficial;
    L260:
        return kPushSourceRevenuePlayground;
    L262:
        return kPushSourceRevenueChannelFansNotify;
    L264:
        return kPushSourceClient;
    L266:
        return kPushSourceFollowHostNotice;
    L268:
        return kPushSourceBBSCommentHighQuality;
    L270:
        return kPushSourceNoBehaviorOptimize;
    L272:
        return kPushSourceChannelFamilyTransferOwner;
    L274:
        return kPushSourceChickenManor;
    L276:
        return kPushSourceReturnCoinBeans;
    L278:
        return kPushSourceOlaCashPacketParty;
    L280:
        return kPushSourceFriendsJoinHago;
    L282:
        return kPushSourceOlaNewUserStage3;
    L284:
        return kPushSourceOlaNewUserStage2;
    L286:
        return kPushSourceOlaNewUserStage1;
    L288:
        return kPushSourceSignInNotify;
    L290:
        return kPushSourceSlotMachine;
    L292:
        return kPushSourceOlaNewUser;
    L294:
        return kPushSourceTagAdmin;
    L296:
        return kPushSourcePostTagRemoved;
    L298:
        return kPushSourceRadioActiveDeclineUser;
    L300:
        return kPushSourceCoreUserInvite;
    L302:
        return kPushSourceNewUserNoCoinMall;
    L304:
        return kPushSourceNewUserNoCoinGame;
    L306:
        return kPushSourceRewardingOffical;
    L308:
        return kPushSourceUnregUserSocial;
    L310:
        return kPushSourceInactionSocial;
    L312:
        return kPushSourceInactionRoom;
    L314:
        return kPushSourceInactionGame;
    L316:
        return kPushSourceYesterdayGame;
    L318:
        return kPushSourceFbAddrlist;
    L320:
        return kPushSourceGoldGift;
    L322:
        return kPushSourceGoldCoin4;
    L324:
        return kPushSourceGoldCoin3;
    L326:
        return kPushSourceGoldCoin2;
    L328:
        return kPushSourceGoldCoin1;
    L330:
        return kPushSourceRedPoint;
    L332:
        return kPushSourceGoldMallAward;
    L334:
        return kPushSourceRichtreeOffical;
    L336:
        return kPushSourceRichtreeRebindWithdraw;
    L338:
        return kPushSourceRichtreeWithdrawFail;
    L340:
        return kPushSourceRichtreeWithdrawSuccess;
    L342:
        return kPushSourceGrowthActDiwaliItemNotify;
    L344:
        return kPushSourceGrowthActDiwaliTaskNotify;
    L346:
        return kPushSourceChannelBase;
    L348:
        return kPushSourceGroupPartyStart;
    L350:
        return kPushSourceRichtreeDailyGold;
    L352:
        return kPushSourcePickMe;
    L354:
        return kPushSourceAIEncourage;
    L356:
        return kPushSourceMoneyWithdrawGuide;
    L358:
        return kPushSourceRecc;
    L360:
        return kPushSourceDiscoverpeople;
    L362:
        return kPushSourceWemeet;
    L364:
        return kPushSourceGrowthExper;
    L366:
        return kPushSourceOtherFriend;
    L368:
        return kPushSourceLike;
    L370:
        return kPushSourceOutOfLine;
    L372:
        return kPushSourceBBSCommentLike;
    L374:
        return kPushSourceBBSPostLike;
    L376:
        return kPushSourceBBSCommentReply;
    L378:
        return kPushSourceBBSPostDiscuss;
    L380:
        return kPushSourceBisConnection;
    L382:
        return kPushSourceSameCity;
    L384:
        return kPushSourceNearAnchor;
    L386:
        return kPushSourceGuest4;
    L388:
        return kPushSourceGuest3;
    L390:
        return kPushSourceGuest2;
    L392:
        return kPushSourceGuest1;
    L394:
        return kPushSourceNoLogin3;
    L396:
        return kPushSourceNoLogin2;
    L398:
        return kPushSourceNoLogin1;
    L400:
        return kPushSourceCoinLottery;
    L402:
        return kPushSourceCoinLockGuideGame;
    L404:
        return kPushSourceCoinUnlockGuideMall;
    L406:
        return kPushSourceCoinUnlockGuideGame;
    L408:
        return kPushSourceHighCoins;
    L410:
        return kPushSourceLowCoins;
    L412:
        return kPushSourceNotEnterGoldGame;
    L414:
        return kPushSourceChannelEmoji;
    L416:
        return kPushSourceChannelAt;
    L418:
        return kPushSourceChannelGameInvite;
    L420:
        return kPushSourceChannelImage;
    L422:
        return kPushSourceChannelTxt;
    L424:
        return kPushSourceVirtualRoomInvite;
    L426:
        return kPushSourceGameOffical;
    L428:
        return kPushSourceRichtreeDaily;
    L430:
        return kPushSourceRichtreeDrive;
    L432:
        return kPushSourceRichtreeSteal;
    L434:
        return kPushSourceRichtreeGold;
    L436:
        return kPushSourceClientGuarantee;
    L438:
        return kPushSourceGoldCoinNewUser;
    L440:
        return kPushSourceDafuweng;
    L442:
        return kPushSourceVegetealDaily;
    L444:
        return kPushSourceAndroidGuaranteeGame;
    L446:
        return kPushSourceAndroidGuaranteeReccRoom;
    L448:
        return kPushSourceBBSZoneRemoval;
    L450:
        return kPushSourceBBSZoneDigest;
    L452:
        return kPushSourceBBSZoneTop;
    L454:
        return kPushSourceBBSAtMe;
    L456:
        return kPushSourceBBSTagNewPost;
    L458:
        return kPushSourceBBS;
    L460:
        return kPushSourceGamePublic;
    L462:
        return kPushSourcePayRecall;
    L464:
        return kPushSourceChannel;
    L466:
        return kPushSourceImLucky;
    L468:
        return kPushSourceLowActiveSociality;
    L470:
        return kPushSourceLowActiveVoiceRoom;
    L472:
        return kPushSourceLowActiveGame;
    L474:
        return kPushSourceFemaleAnchor;
    L476:
        return kPushSourceGameRecommend;
    L478:
        return kPushSourceRoomRecommend;
    L480:
        return kPushSourceIMGift;
    L482:
        return kPushSourceConstellationGameInvite;
    L484:
        return kPushSourceGirlGameInvite;
    L486:
        return kPushSourceNearbyMaster;
    L488:
        return kPushSourceFriendMaster;
    L490:
        return kPushSourceCityPlayGame;
    L492:
        return kPushSourceFriendPlayGame;
    L494:
        return kPushSourceThreeWin;
    L496:
        return kPushSourceOnmicro;
    L498:
        return kPushSourceLowInnings;
    L500:
        return kPushSourceMorningWish;
    L502:
        return kPushSourceTurnoverDiamond;
    L504:
        return kPushSourceTurnoverOrder;
    L506:
        return kPushSourceOther;
    L508:
        return kPushSourceNearby;
    L510:
        return kPushSourceFloatPush;
    L512:
        return kPushSourceCustomPush;
    L514:
        return kPushSourceOnlinePush;
    L516:
        return kPushSourceAddrlistQuiz;
    L518:
        return kPushSourceGameInvite;
    L520:
        return kPushSourceFriend;
    L522:
        return kPushSourceUnknown;
    L524:
        return kPushSourceGroupAt;
    L526:
        return kPushSourceGroupPost;
    }

    public static PushSourceType valueOf(String r1) {
        return (PushSourceType) Enum.valueOf(PushSourceType.class, r1);
    }

    public static PushSourceType[] values() {
        return (PushSourceType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
