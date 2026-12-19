package ikxd.msg;

import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes10.dex */
public final enum MsgInnerType extends Enum<MsgInnerType> implements WireEnum {
    private static final /* synthetic */ MsgInnerType[] $VALUES = null;
    public static final ProtoAdapter<MsgInnerType> ADAPTER = null;
    public static final MsgInnerType KMsgInnerFamilyRank = null;
    public static final MsgInnerType KMsgInnerGiftwall = null;
    public static final MsgInnerType UNRECOGNIZED = null;
    public static final MsgInnerType kMsgInnerAcceptPk = null;
    public static final MsgInnerType kMsgInnerAgreeFriend = null;
    public static final MsgInnerType kMsgInnerAnchorChannelSitdownNotify = null;
    public static final MsgInnerType kMsgInnerBBS = null;
    public static final MsgInnerType kMsgInnerBBSCommonNotify = null;
    public static final MsgInnerType kMsgInnerBBSDigestPostNotify = null;
    public static final MsgInnerType kMsgInnerBBSLike = null;
    public static final MsgInnerType kMsgInnerBBSNotify = null;
    public static final MsgInnerType kMsgInnerBBSPost = null;
    public static final MsgInnerType kMsgInnerBbsShare = null;
    public static final MsgInnerType kMsgInnerBigEmoji = null;
    public static final MsgInnerType kMsgInnerCP = null;
    public static final MsgInnerType kMsgInnerCancelPk = null;
    public static final MsgInnerType kMsgInnerCertification = null;
    public static final MsgInnerType kMsgInnerChannelInvite = null;
    public static final MsgInnerType kMsgInnerChannelMemberInivte = null;
    public static final MsgInnerType kMsgInnerChannelNotify = null;
    public static final MsgInnerType kMsgInnerClickTextJumpIM = null;
    public static final MsgInnerType kMsgInnerCommonGuideNotify = null;
    public static final MsgInnerType kMsgInnerContactsQuizOfficialWelcome = null;
    public static final MsgInnerType kMsgInnerContactsQuizRegisterNotify = null;
    public static final MsgInnerType kMsgInnerCouples = null;
    public static final MsgInnerType kMsgInnerCustomerService = null;
    public static final MsgInnerType kMsgInnerCustomerServiceNotify = null;
    public static final MsgInnerType kMsgInnerDressupEmoji = null;
    public static final MsgInnerType kMsgInnerDressupEmojiV2 = null;
    public static final MsgInnerType kMsgInnerDressupInvite = null;
    public static final MsgInnerType kMsgInnerDressupInviteV2 = null;
    public static final MsgInnerType kMsgInnerEm = null;
    public static final MsgInnerType kMsgInnerEmojiLike = null;
    public static final MsgInnerType kMsgInnerExpressEmoji = null;
    public static final MsgInnerType kMsgInnerFeedback = null;
    public static final MsgInnerType kMsgInnerFloating = null;
    public static final MsgInnerType kMsgInnerFollow = null;
    public static final MsgInnerType kMsgInnerFollowHostNotice = null;
    public static final MsgInnerType kMsgInnerFriend = null;
    public static final MsgInnerType kMsgInnerFriendChannelSitdownNotify = null;
    public static final MsgInnerType kMsgInnerFriendGuide = null;
    public static final MsgInnerType kMsgInnerFriendsJoinHago = null;
    public static final MsgInnerType kMsgInnerGLike = null;
    public static final MsgInnerType kMsgInnerGameChannelGuideTxtPic = null;
    public static final MsgInnerType kMsgInnerGameGuideNotify = null;
    public static final MsgInnerType kMsgInnerGameNotify = null;
    public static final MsgInnerType kMsgInnerGamePublic = null;
    public static final MsgInnerType kMsgInnerGameTxtPic = null;
    public static final MsgInnerType kMsgInnerGif = null;
    public static final MsgInnerType kMsgInnerGift = null;
    public static final MsgInnerType kMsgInnerGuideBindFBContact = null;
    public static final MsgInnerType kMsgInnerIMImageIllegalNotify = null;
    public static final MsgInnerType kMsgInnerIMJump = null;
    public static final MsgInnerType kMsgInnerIMTxtPic = null;
    public static final MsgInnerType kMsgInnerIndependentGameInvite = null;
    public static final MsgInnerType kMsgInnerJumpGroupNotify = null;
    public static final MsgInnerType kMsgInnerLike = null;
    public static final MsgInnerType kMsgInnerLoginInfo = null;
    public static final MsgInnerType kMsgInnerMatchFriend = null;
    public static final MsgInnerType kMsgInnerMonthCardSubscribe = null;
    public static final MsgInnerType kMsgInnerNewFriend = null;
    public static final MsgInnerType kMsgInnerNewUserPath = null;
    public static final MsgInnerType kMsgInnerOfficialAccount = null;
    public static final MsgInnerType kMsgInnerOfficialTxtJump = null;
    public static final MsgInnerType kMsgInnerOpenMask = null;
    public static final MsgInnerType kMsgInnerOutOfLine = null;
    public static final MsgInnerType kMsgInnerPK = null;
    public static final MsgInnerType kMsgInnerPKOverdue = null;
    public static final MsgInnerType kMsgInnerPayload = null;
    public static final MsgInnerType kMsgInnerPic = null;
    public static final MsgInnerType kMsgInnerPlaceholdMax = null;
    public static final MsgInnerType kMsgInnerPlaceholdMin = null;
    public static final MsgInnerType kMsgInnerPostTagRemoved = null;
    public static final MsgInnerType kMsgInnerPush = null;
    public static final MsgInnerType kMsgInnerPushUnsealIM = null;
    public static final MsgInnerType kMsgInnerRadioPush = null;
    public static final MsgInnerType kMsgInnerRecharge = null;
    public static final MsgInnerType kMsgInnerRechargeGift = null;
    public static final MsgInnerType kMsgInnerRechargeWarn = null;
    public static final MsgInnerType kMsgInnerRejectPk = null;
    public static final MsgInnerType kMsgInnerReport = null;
    public static final MsgInnerType kMsgInnerRoomRedPacket = null;
    public static final MsgInnerType kMsgInnerShareBigCard = null;
    public static final MsgInnerType kMsgInnerSocialTxtPic = null;
    public static final MsgInnerType kMsgInnerTagAdmin = null;
    public static final MsgInnerType kMsgInnerTxt = null;
    public static final MsgInnerType kMsgInnerTxtPic = null;
    public static final MsgInnerType kMsgInnerUnknown = null;
    public static final MsgInnerType kMsgInnerVoice = null;
    public static final MsgInnerType kMsgInnerVoiceChatInvite = null;
    public static final MsgInnerType kMsgInnerVoiceChatJump = null;
    public static final MsgInnerType kMsgInnerWinner = null;
    public static final MsgInnerType kMsgInnerWolfAcceptPk = null;
    public static final MsgInnerType kMsgInnerWolfCancelPk = null;
    public static final MsgInnerType kMsgInnerWolfPK = null;
    public static final MsgInnerType kMsgInnerWolfRejectPk = null;
    public static final MsgInnerType kMsgMtProfile = null;
    public static final MsgInnerType kMsgSystem = null;
    public static final MsgInnerType kMsginnerShareSmallCard = null;
    private final int value;

    static {
        MsgInnerType r0 = new MsgInnerType("kMsgInnerUnknown", 0, 0);
        kMsgInnerUnknown = r0;
        MsgInnerType r1 = new MsgInnerType("kMsgInnerTxt", 1, 1);
        kMsgInnerTxt = r1;
        MsgInnerType r3 = new MsgInnerType("kMsgInnerPic", 2, 2);
        kMsgInnerPic = r3;
        MsgInnerType r5 = new MsgInnerType("kMsgInnerTxtPic", 3, 3);
        kMsgInnerTxtPic = r5;
        MsgInnerType r7 = new MsgInnerType("kMsgInnerPK", 4, 4);
        kMsgInnerPK = r7;
        MsgInnerType r9 = new MsgInnerType("kMsgInnerAcceptPk", 5, 5);
        kMsgInnerAcceptPk = r9;
        MsgInnerType r11 = new MsgInnerType("kMsgInnerRejectPk", 6, 6);
        kMsgInnerRejectPk = r11;
        MsgInnerType r13 = new MsgInnerType("kMsgInnerCancelPk", 7, 7);
        kMsgInnerCancelPk = r13;
        MsgInnerType r15 = new MsgInnerType("kMsgInnerPayload", 8, 8);
        kMsgInnerPayload = r15;
        MsgInnerType r14 = new MsgInnerType("kMsgInnerLike", 9, 9);
        kMsgInnerLike = r14;
        MsgInnerType r12 = new MsgInnerType("kMsgInnerFriend", 10, 10);
        kMsgInnerFriend = r12;
        MsgInnerType r10 = new MsgInnerType("kMsgInnerAgreeFriend", 11, 11);
        kMsgInnerAgreeFriend = r10;
        MsgInnerType r8 = new MsgInnerType("kMsgInnerEmojiLike", 12, 12);
        kMsgInnerEmojiLike = r8;
        MsgInnerType r6 = new MsgInnerType("kMsgInnerReport", 13, 13);
        kMsgInnerReport = r6;
        MsgInnerType r4 = new MsgInnerType("kMsgInnerFeedback", 14, 14);
        kMsgInnerFeedback = r4;
        MsgInnerType r2 = new MsgInnerType("kMsgInnerWolfAcceptPk", 15, 15);
        kMsgInnerWolfAcceptPk = r2;
        MsgInnerType r16 = new MsgInnerType("kMsgInnerWolfRejectPk", 16, 16);
        kMsgInnerWolfRejectPk = r16;
        MsgInnerType r17 = new MsgInnerType("kMsgInnerWolfCancelPk", 17, 17);
        kMsgInnerWolfCancelPk = r17;
        MsgInnerType r18 = new MsgInnerType("kMsgInnerWolfPK", 18, 18);
        kMsgInnerWolfPK = r18;
        MsgInnerType r19 = new MsgInnerType("kMsgInnerGLike", 19, 19);
        kMsgInnerGLike = r19;
        MsgInnerType r20 = new MsgInnerType("kMsgInnerEm", 20, 20);
        kMsgInnerEm = r20;
        MsgInnerType r21 = new MsgInnerType("kMsgInnerNewFriend", 21, 21);
        kMsgInnerNewFriend = r21;
        MsgInnerType r22 = new MsgInnerType("kMsgInnerMatchFriend", 22, 22);
        kMsgInnerMatchFriend = r22;
        MsgInnerType r23 = new MsgInnerType("kMsgInnerGif", 23, 23);
        kMsgInnerGif = r23;
        MsgInnerType r24 = new MsgInnerType("kMsgInnerOutOfLine", 24, 24);
        kMsgInnerOutOfLine = r24;
        MsgInnerType r25 = new MsgInnerType("kMsgInnerGameTxtPic", 25, 25);
        kMsgInnerGameTxtPic = r25;
        MsgInnerType r26 = new MsgInnerType("kMsgInnerIMJump", 26, 26);
        kMsgInnerIMJump = r26;
        MsgInnerType r27 = new MsgInnerType("kMsgInnerContactsQuizRegisterNotify", 27, 27);
        kMsgInnerContactsQuizRegisterNotify = r27;
        MsgInnerType r28 = new MsgInnerType("kMsgInnerContactsQuizOfficialWelcome", 28, 28);
        kMsgInnerContactsQuizOfficialWelcome = r28;
        MsgInnerType r29 = new MsgInnerType("kMsgInnerPush", 29, 29);
        kMsgInnerPush = r29;
        MsgInnerType r30 = new MsgInnerType("kMsgInnerVoiceChatInvite", 30, 30);
        kMsgInnerVoiceChatInvite = r30;
        MsgInnerType r31 = new MsgInnerType("kMsgInnerCustomerService", 31, 31);
        kMsgInnerCustomerService = r31;
        MsgInnerType r32 = new MsgInnerType("kMsgInnerDressupInvite", 32, 32);
        kMsgInnerDressupInvite = r32;
        MsgInnerType r33 = new MsgInnerType("kMsgInnerDressupEmoji", 33, 33);
        kMsgInnerDressupEmoji = r33;
        MsgInnerType r34 = new MsgInnerType("kMsgInnerGameNotify", 34, 34);
        kMsgInnerGameNotify = r34;
        MsgInnerType r35 = new MsgInnerType("kMsgInnerCustomerServiceNotify", 35, 35);
        kMsgInnerCustomerServiceNotify = r35;
        MsgInnerType r36 = new MsgInnerType("kMsgInnerVoiceChatJump", 36, 36);
        kMsgInnerVoiceChatJump = r36;
        MsgInnerType r37 = new MsgInnerType("kMsgInnerRechargeWarn", 37, 37);
        kMsgInnerRechargeWarn = r37;
        MsgInnerType r38 = new MsgInnerType("kMsgInnerRechargeGift", 38, 38);
        kMsgInnerRechargeGift = r38;
        MsgInnerType r39 = new MsgInnerType("kMsgInnerIMTxtPic", 39, 39);
        kMsgInnerIMTxtPic = r39;
        MsgInnerType r40 = new MsgInnerType("kMsgInnerFloating", 40, 40);
        kMsgInnerFloating = r40;
        MsgInnerType r41 = new MsgInnerType("kMsgInnerRoomRedPacket", 41, 41);
        kMsgInnerRoomRedPacket = r41;
        MsgInnerType r42 = new MsgInnerType("kMsgInnerWinner", 42, 42);
        kMsgInnerWinner = r42;
        MsgInnerType r43 = new MsgInnerType("kMsgInnerDressupInviteV2", 43, 43);
        kMsgInnerDressupInviteV2 = r43;
        MsgInnerType r44 = new MsgInnerType("kMsgInnerDressupEmojiV2", 44, 44);
        kMsgInnerDressupEmojiV2 = r44;
        MsgInnerType r45 = new MsgInnerType("kMsgInnerChannelInvite", 45, 45);
        kMsgInnerChannelInvite = r45;
        MsgInnerType r46 = new MsgInnerType("kMsgInnerGamePublic", 46, 46);
        kMsgInnerGamePublic = r46;
        MsgInnerType r47 = new MsgInnerType("kMsgInnerGuideBindFBContact", 47, 47);
        kMsgInnerGuideBindFBContact = r47;
        MsgInnerType r48 = new MsgInnerType("kMsgInnerClickTextJumpIM", 48, 48);
        kMsgInnerClickTextJumpIM = r48;
        MsgInnerType r49 = new MsgInnerType("kMsgInnerFriendGuide", 49, 49);
        kMsgInnerFriendGuide = r49;
        MsgInnerType r50 = new MsgInnerType("kMsgInnerVoice", 50, 50);
        kMsgInnerVoice = r50;
        MsgInnerType r51 = new MsgInnerType("kMsgInnerBBS", 51, 51);
        kMsgInnerBBS = r51;
        MsgInnerType r52 = new MsgInnerType("kMsgInnerBigEmoji", 52, 52);
        kMsgInnerBigEmoji = r52;
        MsgInnerType r53 = new MsgInnerType("kMsgInnerOfficialAccount", 53, 53);
        kMsgInnerOfficialAccount = r53;
        MsgInnerType r54 = new MsgInnerType("kMsgInnerSocialTxtPic", 54, 54);
        kMsgInnerSocialTxtPic = r54;
        MsgInnerType r55 = new MsgInnerType("kMsgInnerGameChannelGuideTxtPic", 55, 55);
        kMsgInnerGameChannelGuideTxtPic = r55;
        MsgInnerType r56 = new MsgInnerType("kMsgInnerGameGuideNotify", 56, 56);
        kMsgInnerGameGuideNotify = r56;
        MsgInnerType r57 = new MsgInnerType("kMsgInnerCommonGuideNotify", 57, 57);
        kMsgInnerCommonGuideNotify = r57;
        MsgInnerType r58 = new MsgInnerType("kMsgInnerAnchorChannelSitdownNotify", 58, 58);
        kMsgInnerAnchorChannelSitdownNotify = r58;
        MsgInnerType r59 = new MsgInnerType("kMsgInnerFriendChannelSitdownNotify", 59, 59);
        kMsgInnerFriendChannelSitdownNotify = r59;
        MsgInnerType r60 = new MsgInnerType("kMsgInnerBBSNotify", 60, 60);
        kMsgInnerBBSNotify = r60;
        MsgInnerType r61 = new MsgInnerType("kMsgInnerIMImageIllegalNotify", 61, 61);
        kMsgInnerIMImageIllegalNotify = r61;
        MsgInnerType r62 = new MsgInnerType("kMsgInnerChannelNotify", 62, 62);
        kMsgInnerChannelNotify = r62;
        MsgInnerType r63 = new MsgInnerType("kMsgInnerShareBigCard", 63, 63);
        kMsgInnerShareBigCard = r63;
        MsgInnerType r64 = new MsgInnerType("kMsginnerShareSmallCard", 64, 64);
        kMsginnerShareSmallCard = r64;
        MsgInnerType r65 = new MsgInnerType("kMsgInnerBBSPost", 65, 65);
        kMsgInnerBBSPost = r65;
        MsgInnerType r66 = new MsgInnerType("kMsgInnerBBSDigestPostNotify", 66, 66);
        kMsgInnerBBSDigestPostNotify = r66;
        MsgInnerType r67 = new MsgInnerType("kMsgInnerPKOverdue", 67, 67);
        kMsgInnerPKOverdue = r67;
        MsgInnerType r68 = new MsgInnerType("kMsgInnerFollow", 68, 68);
        kMsgInnerFollow = r68;
        MsgInnerType r69 = new MsgInnerType("kMsgInnerRecharge", 69, 69);
        kMsgInnerRecharge = r69;
        MsgInnerType r70 = new MsgInnerType("kMsgInnerBBSCommonNotify", 70, 70);
        kMsgInnerBBSCommonNotify = r70;
        MsgInnerType r71 = new MsgInnerType("kMsgInnerMonthCardSubscribe", 71, 71);
        kMsgInnerMonthCardSubscribe = r71;
        MsgInnerType r72 = new MsgInnerType("kMsgInnerRadioPush", 72, 72);
        kMsgInnerRadioPush = r72;
        MsgInnerType r73 = new MsgInnerType("kMsgInnerBBSLike", 73, 73);
        kMsgInnerBBSLike = r73;
        MsgInnerType r74 = new MsgInnerType("kMsgInnerNewUserPath", 74, 90);
        kMsgInnerNewUserPath = r74;
        MsgInnerType r75 = new MsgInnerType("kMsgInnerCertification", 75, 91);
        kMsgInnerCertification = r75;
        MsgInnerType r76 = new MsgInnerType("kMsgInnerChannelMemberInivte", 76, 92);
        kMsgInnerChannelMemberInivte = r76;
        MsgInnerType r77 = new MsgInnerType("kMsgInnerPostTagRemoved", 77, 93);
        kMsgInnerPostTagRemoved = r77;
        MsgInnerType r78 = new MsgInnerType("kMsgInnerTagAdmin", 78, 94);
        kMsgInnerTagAdmin = r78;
        MsgInnerType r79 = new MsgInnerType("kMsgInnerBbsShare", 79, 95);
        kMsgInnerBbsShare = r79;
        MsgInnerType r80 = new MsgInnerType("kMsgInnerIndependentGameInvite", 80, 96);
        kMsgInnerIndependentGameInvite = r80;
        MsgInnerType r81 = new MsgInnerType("kMsgInnerFriendsJoinHago", 81, 97);
        kMsgInnerFriendsJoinHago = r81;
        MsgInnerType r82 = new MsgInnerType("KMsgInnerFamilyRank", 82, 98);
        KMsgInnerFamilyRank = r82;
        MsgInnerType r83 = new MsgInnerType("KMsgInnerGiftwall", 83, 99);
        KMsgInnerGiftwall = r83;
        MsgInnerType r84 = new MsgInnerType("kMsgInnerFollowHostNotice", 84, 100);
        kMsgInnerFollowHostNotice = r84;
        MsgInnerType r85 = new MsgInnerType("kMsgInnerJumpGroupNotify", 85, 101);
        kMsgInnerJumpGroupNotify = r85;
        MsgInnerType r86 = new MsgInnerType("kMsgInnerCouples", 86, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
        kMsgInnerCouples = r86;
        MsgInnerType r87 = new MsgInnerType("kMsgInnerLoginInfo", 87, 103);
        kMsgInnerLoginInfo = r87;
        MsgInnerType r88 = new MsgInnerType("kMsgInnerOfficialTxtJump", 88, LocationRequest.PRIORITY_LOW_POWER);
        kMsgInnerOfficialTxtJump = r88;
        MsgInnerType r89 = new MsgInnerType("kMsgInnerGift", 89, LocationRequest.PRIORITY_NO_POWER);
        kMsgInnerGift = r89;
        MsgInnerType r90 = new MsgInnerType("kMsgMtProfile", 90, 106);
        kMsgMtProfile = r90;
        MsgInnerType r91 = new MsgInnerType("kMsgSystem", 91, 107);
        kMsgSystem = r91;
        MsgInnerType r92 = new MsgInnerType("kMsgInnerOpenMask", 92, 108);
        kMsgInnerOpenMask = r92;
        MsgInnerType r93 = new MsgInnerType("kMsgInnerPushUnsealIM", 93, 109);
        kMsgInnerPushUnsealIM = r93;
        MsgInnerType r94 = new MsgInnerType("kMsgInnerExpressEmoji", 94, 110);
        kMsgInnerExpressEmoji = r94;
        MsgInnerType r95 = new MsgInnerType("kMsgInnerCP", 95, 111);
        kMsgInnerCP = r95;
        MsgInnerType r96 = new MsgInnerType("kMsgInnerPlaceholdMin", 96, 1000);
        kMsgInnerPlaceholdMin = r96;
        MsgInnerType r97 = new MsgInnerType("kMsgInnerPlaceholdMax", 97, AdError.SERVER_ERROR_CODE);
        kMsgInnerPlaceholdMax = r97;
        MsgInnerType r98 = new MsgInnerType("UNRECOGNIZED", 98, -1);
        UNRECOGNIZED = r98;
        $VALUES = new MsgInnerType[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98};
        ADAPTER = ProtoAdapter.newEnumAdapter(MsgInnerType.class);
    }

    private MsgInnerType(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static MsgInnerType fromValue(int r1) {
        if (r1 == 1000) goto L205;
        if (r1 == 2000) goto L203;
        switch(r1) {
            case 0: goto L201;
            case 1: goto L199;
            case 2: goto L197;
            case 3: goto L195;
            case 4: goto L193;
            case 5: goto L191;
            case 6: goto L189;
            case 7: goto L187;
            case 8: goto L185;
            case 9: goto L183;
            case 10: goto L181;
            case 11: goto L179;
            case 12: goto L177;
            case 13: goto L175;
            case 14: goto L173;
            case 15: goto L171;
            case 16: goto L169;
            case 17: goto L167;
            case 18: goto L165;
            case 19: goto L163;
            case 20: goto L161;
            case 21: goto L159;
            case 22: goto L157;
            case 23: goto L155;
            case 24: goto L153;
            case 25: goto L151;
            case 26: goto L149;
            case 27: goto L147;
            case 28: goto L145;
            case 29: goto L143;
            case 30: goto L141;
            case 31: goto L139;
            case 32: goto L137;
            case 33: goto L135;
            case 34: goto L133;
            case 35: goto L131;
            case 36: goto L129;
            case 37: goto L127;
            case 38: goto L125;
            case 39: goto L123;
            case 40: goto L121;
            case 41: goto L119;
            case 42: goto L117;
            case 43: goto L115;
            case 44: goto L113;
            case 45: goto L111;
            case 46: goto L109;
            case 47: goto L107;
            case 48: goto L105;
            case 49: goto L103;
            case 50: goto L101;
            case 51: goto L99;
            case 52: goto L97;
            case 53: goto L95;
            case 54: goto L93;
            case 55: goto L91;
            case 56: goto L89;
            case 57: goto L87;
            case 58: goto L85;
            case 59: goto L83;
            case 60: goto L81;
            case 61: goto L79;
            case 62: goto L77;
            case 63: goto L75;
            case 64: goto L73;
            case 65: goto L71;
            case 66: goto L69;
            case 67: goto L67;
            case 68: goto L65;
            case 69: goto L63;
            case 70: goto L61;
            case 71: goto L59;
            case 72: goto L57;
            case 73: goto L55;
            default: goto L7;
        };
    L7:
        switch(r1) {
            case 90: goto L53;
            case 91: goto L51;
            case 92: goto L49;
            case 93: goto L47;
            case 94: goto L45;
            case 95: goto L43;
            case 96: goto L41;
            case 97: goto L39;
            case 98: goto L37;
            case 99: goto L35;
            case 100: goto L33;
            case 101: goto L31;
            case 102: goto L29;
            case 103: goto L27;
            case 104: goto L25;
            case 105: goto L23;
            case 106: goto L21;
            case 107: goto L19;
            case 108: goto L17;
            case 109: goto L15;
            case 110: goto L13;
            case 111: goto L11;
            default: goto L9;
        };
    L9:
        return UNRECOGNIZED;
    L11:
        return kMsgInnerCP;
    L13:
        return kMsgInnerExpressEmoji;
    L15:
        return kMsgInnerPushUnsealIM;
    L17:
        return kMsgInnerOpenMask;
    L19:
        return kMsgSystem;
    L21:
        return kMsgMtProfile;
    L23:
        return kMsgInnerGift;
    L25:
        return kMsgInnerOfficialTxtJump;
    L27:
        return kMsgInnerLoginInfo;
    L29:
        return kMsgInnerCouples;
    L31:
        return kMsgInnerJumpGroupNotify;
    L33:
        return kMsgInnerFollowHostNotice;
    L35:
        return KMsgInnerGiftwall;
    L37:
        return KMsgInnerFamilyRank;
    L39:
        return kMsgInnerFriendsJoinHago;
    L41:
        return kMsgInnerIndependentGameInvite;
    L43:
        return kMsgInnerBbsShare;
    L45:
        return kMsgInnerTagAdmin;
    L47:
        return kMsgInnerPostTagRemoved;
    L49:
        return kMsgInnerChannelMemberInivte;
    L51:
        return kMsgInnerCertification;
    L53:
        return kMsgInnerNewUserPath;
    L55:
        return kMsgInnerBBSLike;
    L57:
        return kMsgInnerRadioPush;
    L59:
        return kMsgInnerMonthCardSubscribe;
    L61:
        return kMsgInnerBBSCommonNotify;
    L63:
        return kMsgInnerRecharge;
    L65:
        return kMsgInnerFollow;
    L67:
        return kMsgInnerPKOverdue;
    L69:
        return kMsgInnerBBSDigestPostNotify;
    L71:
        return kMsgInnerBBSPost;
    L73:
        return kMsginnerShareSmallCard;
    L75:
        return kMsgInnerShareBigCard;
    L77:
        return kMsgInnerChannelNotify;
    L79:
        return kMsgInnerIMImageIllegalNotify;
    L81:
        return kMsgInnerBBSNotify;
    L83:
        return kMsgInnerFriendChannelSitdownNotify;
    L85:
        return kMsgInnerAnchorChannelSitdownNotify;
    L87:
        return kMsgInnerCommonGuideNotify;
    L89:
        return kMsgInnerGameGuideNotify;
    L91:
        return kMsgInnerGameChannelGuideTxtPic;
    L93:
        return kMsgInnerSocialTxtPic;
    L95:
        return kMsgInnerOfficialAccount;
    L97:
        return kMsgInnerBigEmoji;
    L99:
        return kMsgInnerBBS;
    L101:
        return kMsgInnerVoice;
    L103:
        return kMsgInnerFriendGuide;
    L105:
        return kMsgInnerClickTextJumpIM;
    L107:
        return kMsgInnerGuideBindFBContact;
    L109:
        return kMsgInnerGamePublic;
    L111:
        return kMsgInnerChannelInvite;
    L113:
        return kMsgInnerDressupEmojiV2;
    L115:
        return kMsgInnerDressupInviteV2;
    L117:
        return kMsgInnerWinner;
    L119:
        return kMsgInnerRoomRedPacket;
    L121:
        return kMsgInnerFloating;
    L123:
        return kMsgInnerIMTxtPic;
    L125:
        return kMsgInnerRechargeGift;
    L127:
        return kMsgInnerRechargeWarn;
    L129:
        return kMsgInnerVoiceChatJump;
    L131:
        return kMsgInnerCustomerServiceNotify;
    L133:
        return kMsgInnerGameNotify;
    L135:
        return kMsgInnerDressupEmoji;
    L137:
        return kMsgInnerDressupInvite;
    L139:
        return kMsgInnerCustomerService;
    L141:
        return kMsgInnerVoiceChatInvite;
    L143:
        return kMsgInnerPush;
    L145:
        return kMsgInnerContactsQuizOfficialWelcome;
    L147:
        return kMsgInnerContactsQuizRegisterNotify;
    L149:
        return kMsgInnerIMJump;
    L151:
        return kMsgInnerGameTxtPic;
    L153:
        return kMsgInnerOutOfLine;
    L155:
        return kMsgInnerGif;
    L157:
        return kMsgInnerMatchFriend;
    L159:
        return kMsgInnerNewFriend;
    L161:
        return kMsgInnerEm;
    L163:
        return kMsgInnerGLike;
    L165:
        return kMsgInnerWolfPK;
    L167:
        return kMsgInnerWolfCancelPk;
    L169:
        return kMsgInnerWolfRejectPk;
    L171:
        return kMsgInnerWolfAcceptPk;
    L173:
        return kMsgInnerFeedback;
    L175:
        return kMsgInnerReport;
    L177:
        return kMsgInnerEmojiLike;
    L179:
        return kMsgInnerAgreeFriend;
    L181:
        return kMsgInnerFriend;
    L183:
        return kMsgInnerLike;
    L185:
        return kMsgInnerPayload;
    L187:
        return kMsgInnerCancelPk;
    L189:
        return kMsgInnerRejectPk;
    L191:
        return kMsgInnerAcceptPk;
    L193:
        return kMsgInnerPK;
    L195:
        return kMsgInnerTxtPic;
    L197:
        return kMsgInnerPic;
    L199:
        return kMsgInnerTxt;
    L201:
        return kMsgInnerUnknown;
    L203:
        return kMsgInnerPlaceholdMax;
    L205:
        return kMsgInnerPlaceholdMin;
    }

    public static MsgInnerType valueOf(String r1) {
        return (MsgInnerType) Enum.valueOf(MsgInnerType.class, r1);
    }

    public static MsgInnerType[] values() {
        return (MsgInnerType[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
