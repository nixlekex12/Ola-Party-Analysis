package com.yy.im.chatim.ui;

import com.yy.im.chatim.IMContext;
import com.yy.im.module.room.holder.BigEmojiReceiveHolder;
import com.yy.im.module.room.holder.BigEmojiSendHolder;
import com.yy.im.module.room.holder.ChannelActNoticeHolder;
import com.yy.im.module.room.holder.ChannelInviteReceiverViewHolder;
import com.yy.im.module.room.holder.ChannelInviteSenderHolder;
import com.yy.im.module.room.holder.ChatBbsShareRevHolder;
import com.yy.im.module.room.holder.ChatBbsShareSendHolder;
import com.yy.im.module.room.holder.ChatChallengeReceivedMessageHolder;
import com.yy.im.module.room.holder.ChatChallengeSendMessageHolder;
import com.yy.im.module.room.holder.ChatChannelInviteReceiveHolder;
import com.yy.im.module.room.holder.ChatChannelInviteSendHolder;
import com.yy.im.module.room.holder.ChatChannelInviteShareHolder;
import com.yy.im.module.room.holder.ChatCommonTxtPicReceivedHolder;
import com.yy.im.module.room.holder.ChatCommonTxtPicSendHolder;
import com.yy.im.module.room.holder.ChatCpGuideHolder;
import com.yy.im.module.room.holder.ChatCreateTeamUpChannelTipHolder;
import com.yy.im.module.room.holder.ChatEmotionGuideHolder;
import com.yy.im.module.room.holder.ChatEmptyMessageHolder;
import com.yy.im.module.room.holder.ChatEnterTeamUpChannelReceivedHolder;
import com.yy.im.module.room.holder.ChatEnterTeamUpChannelSendHolder;
import com.yy.im.module.room.holder.ChatFavorMessageHolder;
import com.yy.im.module.room.holder.ChatFriendGuideHolder;
import com.yy.im.module.room.holder.ChatGameCardReceivedHolder;
import com.yy.im.module.room.holder.ChatGameCardSendHolder;
import com.yy.im.module.room.holder.ChatGameInviteNewReceiveHolder;
import com.yy.im.module.room.holder.ChatGameInviteNewSendHolder;
import com.yy.im.module.room.holder.ChatGameInvitePrecipitationReceiveHolder;
import com.yy.im.module.room.holder.ChatGameInviteReceiveHolder;
import com.yy.im.module.room.holder.ChatGameInviteSendHolder;
import com.yy.im.module.room.holder.ChatGameListRecommendHolder;
import com.yy.im.module.room.holder.ChatGameResultAndScoreHolder;
import com.yy.im.module.room.holder.ChatGiftWallRecvHolder;
import com.yy.im.module.room.holder.ChatGiftWallSendHolder;
import com.yy.im.module.room.holder.ChatGoSettingHolder;
import com.yy.im.module.room.holder.ChatHagoOfficialTipHolder;
import com.yy.im.module.room.holder.ChatLocalSystemMessageHolder;
import com.yy.im.module.room.holder.ChatMTDriftBottleSystemViewHolder;
import com.yy.im.module.room.holder.ChatMTProfileCardHolder;
import com.yy.im.module.room.holder.ChatMatchTimeMessageHolder;
import com.yy.im.module.room.holder.ChatMtMaskAcHolder;
import com.yy.im.module.room.holder.ChatMtOpenMaskHolder;
import com.yy.im.module.room.holder.ChatNewPostHolder;
import com.yy.im.module.room.holder.ChatNewPostHolderV2;
import com.yy.im.module.room.holder.ChatNewPostLikeHolder;
import com.yy.im.module.room.holder.ChatOutOfLineHolder;
import com.yy.im.module.room.holder.ChatProfileHolder;
import com.yy.im.module.room.holder.ChatProfileUpateHolder;
import com.yy.im.module.room.holder.ChatPushNoticeHolder;
import com.yy.im.module.room.holder.ChatReceivedMessageHolder;
import com.yy.im.module.room.holder.ChatRedPacketReceiveHolder;
import com.yy.im.module.room.holder.ChatRedPacketSendHolder;
import com.yy.im.module.room.holder.ChatRevokedRevHolder;
import com.yy.im.module.room.holder.ChatRovokedSentHolder;
import com.yy.im.module.room.holder.ChatSentMessageHolder;
import com.yy.im.module.room.holder.ChatServiceSystemMessageHolder;
import com.yy.im.module.room.holder.ChatShareBigRevHolder;
import com.yy.im.module.room.holder.ChatShareBigSendHolder;
import com.yy.im.module.room.holder.ChatShareMultiVideoRevHolder;
import com.yy.im.module.room.holder.ChatShareMultiVideoSendHolder;
import com.yy.im.module.room.holder.ChatShareSmallRevHolder;
import com.yy.im.module.room.holder.ChatShareSmallSendHolder;
import com.yy.im.module.room.holder.ChatSymbolProfileCardHolder;
import com.yy.im.module.room.holder.ChatSysNoticeHolder;
import com.yy.im.module.room.holder.ChatTeamUpGameCardReceivedHolder;
import com.yy.im.module.room.holder.ChatTeamUpGameCardSendHolder;
import com.yy.im.module.room.holder.ChatTeamUpGameCardTipHolder;
import com.yy.im.module.room.holder.ChatUserProfileHolder;
import com.yy.im.module.room.holder.GameReceiveResultHolder;
import com.yy.im.module.room.holder.GameRecommendHolder;
import com.yy.im.module.room.holder.GameScoreViewHolder;
import com.yy.im.module.room.holder.GameSendResultHolder;
import com.yy.im.module.room.holder.RandomMatchCardViewHolder;
import com.yy.im.module.room.holder.VoiceChatReceiveHolder;
import com.yy.im.module.room.holder.VoiceChatSendHolder;
import com.yy.im.module.room.holder.gift.ChatGiftRevHolder;
import com.yy.im.module.room.holder.gift.ChatGiftSenderHolder;
import com.yy.im.module.room.refactor.viewmodel.PrivacyGuideHolder;
import com.yy.im.module.room.refactor.viewmodel.r0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b {
    public b() {
    }

    public static /* synthetic */ Class a(IMContext r0, int r1, com.yy.im.model.a r2) {
        return c(r0, r1, r2);
    }

    private static final Class c(IMContext r0, int r1, com.yy.im.model.a r2) {
        Intrinsics.checkNotNullParameter(r0, "$context");
        Intrinsics.checkNotNullParameter(r2, "t");
        switch(r2.a.getMsgType()) {
            case 0: goto L118;
            case 1: goto L114;
            case 2: goto L4;
            case 3: goto L113;
            case 4: goto L4;
            case 5: goto L112;
            case 6: goto L4;
            case 7: goto L4;
            case 8: goto L4;
            case 9: goto L109;
            case 10: goto L4;
            case 11: goto L107;
            case 12: goto L4;
            case 13: goto L112;
            case 14: goto L118;
            case 15: goto L4;
            case 16: goto L106;
            case 17: goto L105;
            case 18: goto L104;
            case 19: goto L101;
            case 20: goto L4;
            case 21: goto L114;
            case 22: goto L4;
            case 23: goto L97;
            case 24: goto L4;
            case 25: goto L4;
            case 26: goto L4;
            case 27: goto L118;
            case 28: goto L4;
            case 29: goto L93;
            case 30: goto L89;
            case 31: goto L4;
            case 32: goto L4;
            case 33: goto L4;
            case 34: goto L4;
            case 35: goto L85;
            case 36: goto L83;
            case 37: goto L4;
            case 38: goto L4;
            case 39: goto L4;
            case 40: goto L82;
            case 41: goto L79;
            case 42: goto L4;
            case 43: goto L75;
            case 44: goto L4;
            case 45: goto L4;
            case 46: goto L4;
            case 47: goto L4;
            case 48: goto L4;
            case 49: goto L4;
            case 50: goto L4;
            case 51: goto L4;
            case 52: goto L73;
            case 53: goto L70;
            case 54: goto L66;
            case 55: goto L62;
            case 56: goto L60;
            case 57: goto L59;
            case 58: goto L56;
            case 59: goto L54;
            case 60: goto L53;
            case 61: goto L52;
            case 62: goto L49;
            case 63: goto L45;
            case 64: goto L43;
            case 65: goto L40;
            case 66: goto L118;
            case 67: goto L4;
            case 68: goto L38;
            case 69: goto L37;
            case 70: goto L36;
            case 71: goto L35;
            case 72: goto L32;
            case 73: goto L28;
            case 74: goto L26;
            case 75: goto L23;
            case 76: goto L4;
            case 77: goto L21;
            case 78: goto L20;
            case 79: goto L19;
            case 80: goto L18;
            case 81: goto L17;
            case 82: goto L4;
            case 83: goto L4;
            case 84: goto L4;
            case 85: goto L4;
            case 86: goto L4;
            case 87: goto L4;
            case 88: goto L4;
            case 89: goto L4;
            case 90: goto L4;
            case 91: goto L4;
            case 92: goto L14;
            case 93: goto L12;
            case 94: goto L11;
            case 95: goto L4;
            case 96: goto L10;
            case 97: goto L9;
            case 98: goto L8;
            case 99: goto L7;
            case 100: goto L6;
            case 101: goto L118;
            case 102: goto L5;
            default: goto L4;
        };
    L4:
        Object r3 = ChatLocalSystemMessageHolder.getBinder(r0);
    L122:
        return r3.getClass();
    L5:
        r3 = ChatServiceSystemMessageHolder.Companion.a(r0);
        goto L122
    L6:
        r3 = ChatSymbolProfileCardHolder.Companion.a(r0);
        goto L122
    L7:
        r3 = ChatMtOpenMaskHolder.Companion.a(r0);
        goto L122
    L8:
        r3 = ChatMtMaskAcHolder.Companion.a(r0);
    L115:
        Intrinsics.e(r3);
        goto L122
    L9:
        r3 = ChannelActNoticeHolder.Companion.a(r0);
        goto L122
    L10:
        return r0.class;
    L11:
        r3 = ChatMTDriftBottleSystemViewHolder.Companion.a(r0);
        goto L115
    L12:
        r3 = ChatMTProfileCardHolder.Companion.a(r0);
        goto L122
    L17:
        r3 = ChatCpGuideHolder.Companion.a(r0);
        goto L122
    L18:
        r3 = ChatGameResultAndScoreHolder.Companion.a(r0);
        goto L122
    L19:
        r3 = RandomMatchCardViewHolder.Companion.a(r0);
        goto L122
    L20:
        r3 = ChatHagoOfficialTipHolder.Companion.a(r0);
        goto L122
    L21:
        r3 = ChatProfileUpateHolder.getBinder(r0);
        goto L122
    L26:
        r3 = ChatCreateTeamUpChannelTipHolder.Companion.a(r0);
        goto L122
    L35:
        r3 = ChatTeamUpGameCardTipHolder.Companion.a(r0);
        goto L122
    L36:
        r3 = ChatUserProfileHolder.Companion.a(r0);
        goto L122
    L37:
        r3 = ChatNewPostLikeHolder.Companion.a(r0);
        goto L115
    L38:
        r3 = ChatNewPostHolderV2.Companion.a(r0);
        goto L115
    L43:
        r3 = ChatChannelInviteShareHolder.Companion.a(r0);
        goto L115
    L52:
        r3 = GameRecommendHolder.Companion.a(r0);
        goto L115
    L53:
        r3 = ChatEmotionGuideHolder.Companion.a(r0);
        goto L115
    L54:
        r3 = ChatGameListRecommendHolder.Companion.a(r0);
        goto L115
    L59:
        r3 = ChatNewPostHolder.Companion.a(r0);
        goto L115
    L60:
        r3 = GameScoreViewHolder.Companion.a(r0);
        goto L115
    L73:
        r3 = ChatGameInvitePrecipitationReceiveHolder.Companion.a(r0);
        goto L115
    L82:
        r3 = ChatFriendGuideHolder.getBinder(r0);
        goto L115
    L83:
        r3 = ChatEmptyMessageHolder.getBinder(r0);
        goto L115
    L104:
        r3 = ChatOutOfLineHolder.getBinder(r0);
        goto L115
    L105:
        r3 = ChatGoSettingHolder.getBinder(r0);
        goto L115
    L106:
        r3 = ChatMatchTimeMessageHolder.getBinder(r0);
        goto L115
    L107:
        r3 = ChatPushNoticeHolder.getBinder(r0);
        goto L115
    L112:
        r3 = ChatFavorMessageHolder.getBinder(r0);
        goto L115
    L113:
        r3 = ChatProfileHolder.getBinder(r0);
        goto L115
    L114:
        r3 = ChatSysNoticeHolder.getBinder(r0);
        goto L115
    L14:
        if (r2.a.isSendByMe() == false) goto L16;
        r3 = ChatGiftSenderHolder.Companion.a(r0);
        goto L122
    L16:
        r3 = ChatGiftRevHolder.Companion.a(r0);
        goto L122
    L23:
        if (r2.a.isSendByMe() == false) goto L25;
        r3 = ChatGiftWallSendHolder.Companion.a(r0);
        goto L122
    L25:
        r3 = ChatGiftWallRecvHolder.Companion.a(r0);
        goto L122
    L28:
        if (r2.a.isSendByMe() == false) goto L30;
        r3 = ChatEnterTeamUpChannelSendHolder.Companion.a(r0);
        goto L122
    L30:
        r3 = ChatEnterTeamUpChannelReceivedHolder.Companion.a(r0);
        goto L122
    L32:
        if (r2.a.isSendByMe() == false) goto L34;
        r3 = ChatTeamUpGameCardSendHolder.Companion.a(r0);
        goto L122
    L34:
        r3 = ChatTeamUpGameCardReceivedHolder.Companion.a(r0);
        goto L122
    L40:
        if (r2.a.isSendByMe() == false) goto L42;
        r3 = ChatBbsShareSendHolder.Companion.a(r0);
        goto L115
    L42:
        r3 = ChatBbsShareRevHolder.Companion.a(r0);
        goto L115
    L45:
        if (r2.a.isSendByMe() == false) goto L47;
        r3 = ChatShareMultiVideoSendHolder.Companion.a(r0);
        goto L115
    L47:
        r3 = ChatShareMultiVideoRevHolder.Companion.a(r0);
        goto L115
    L49:
        if (r2.a.isSendByMe() == false) goto L51;
        r3 = ChatRovokedSentHolder.getBinder(r0);
        goto L115
    L51:
        r3 = ChatRevokedRevHolder.getBinder(r0);
        goto L115
    L56:
        if (r2.a.isSendByMe() == false) goto L58;
        r3 = GameSendResultHolder.Companion.a(r0);
        goto L115
    L58:
        r3 = GameReceiveResultHolder.Companion.a(r0);
        goto L115
    L62:
        if (r2.a.isSendByMe() == false) goto L64;
        r3 = ChatGameCardSendHolder.Companion.a(r0);
        goto L115
    L64:
        r3 = ChatGameCardReceivedHolder.Companion.a(r0);
        goto L115
    L66:
        if (r2.a.isSendByMe() == false) goto L68;
        r3 = ChatShareSmallSendHolder.Companion.a(r0);
        goto L115
    L68:
        r3 = ChatShareSmallRevHolder.Companion.a(r0);
        goto L115
    L70:
        if (r2.a.isSendByMe() == false) goto L72;
        r3 = ChatShareBigSendHolder.Companion.a(r0);
        goto L115
    L72:
        r3 = ChatShareBigRevHolder.Companion.a(r0);
        goto L115
    L75:
        if (r2.a.isSendByMe() == false) goto L77;
        r3 = BigEmojiSendHolder.getBinder(r0);
        goto L115
    L77:
        r3 = BigEmojiReceiveHolder.getBinder(r0);
        goto L115
    L79:
        if (r2.a.isSendByMe() == false) goto L81;
        r3 = VoiceChatSendHolder.getBinder(r0);
        goto L115
    L81:
        r3 = VoiceChatReceiveHolder.getBinder(r0);
        goto L115
    L85:
        if (r2.a.isSendByMe() == false) goto L87;
        r3 = ChatChannelInviteSendHolder.getBinder(r0);
        goto L115
    L87:
        r3 = ChatChannelInviteReceiveHolder.getBinder(r0);
        goto L115
    L89:
        if (r2.a.isSendByMe() == false) goto L91;
        r3 = ChatRedPacketSendHolder.getBinder(r0);
        goto L115
    L91:
        r3 = ChatRedPacketReceiveHolder.getBinder(r0);
        goto L115
    L93:
        if (r2.a.isSendByMe() == false) goto L95;
        r3 = ChatCommonTxtPicSendHolder.getBinder(r0);
        goto L115
    L95:
        r3 = ChatCommonTxtPicReceivedHolder.getBinder(r0);
        goto L115
    L97:
        if (r2.a.isSendByMe() == false) goto L99;
        r3 = ChannelInviteSenderHolder.Companion.a(r0);
        goto L122
    L99:
        r3 = ChannelInviteReceiverViewHolder.Companion.a(r0);
        goto L122
    L101:
        if (r2.a.isSendByMe() == false) goto L103;
        r3 = ChatGameInviteNewSendHolder.Companion.a(r0);
        goto L115
    L103:
        r3 = ChatGameInviteNewReceiveHolder.Companion.a(r0);
        goto L115
    L109:
        if (r2.a.isSendByMe() == false) goto L111;
        r3 = ChatChallengeSendMessageHolder.getBinder(r0);
        goto L115
    L111:
        r3 = ChatChallengeReceivedMessageHolder.getBinder(r0);
        goto L115
    L118:
        if (r2.a.isSendByMe() == false) goto L120;
        r3 = ChatSentMessageHolder.getBinder(r0);
        goto L115
    L120:
        r3 = ChatReceivedMessageHolder.getBinder(r0);
        goto L115
    }

    public final void b(@NotNull final IMContext r4, @NotNull me.drakeet.multitype.f r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "mChatMessageAdapter");
        r5.v(com.yy.im.model.a.class).c(new me.drakeet.multitype.d[]{ChatGoSettingHolder.getBinder(r4), ChatProfileHolder.getBinder(r4), ChatSentMessageHolder.getBinder(r4), ChatReceivedMessageHolder.getBinder(r4), ChatLocalSystemMessageHolder.getBinder(r4), ChatSysNoticeHolder.getBinder(r4), ChatFavorMessageHolder.getBinder(r4), ChatChallengeSendMessageHolder.getBinder(r4), ChatChallengeReceivedMessageHolder.getBinder(r4), ChatPushNoticeHolder.getBinder(r4), ChatMatchTimeMessageHolder.getBinder(r4), ChatOutOfLineHolder.getBinder(r4), ChannelInviteReceiverViewHolder.Companion.a(r4), ChannelInviteSenderHolder.Companion.a(r4), ChatRedPacketReceiveHolder.getBinder(r4), ChatRedPacketSendHolder.getBinder(r4), ChatEmptyMessageHolder.getBinder(r4), ChatCommonTxtPicReceivedHolder.getBinder(r4), ChatCommonTxtPicSendHolder.getBinder(r4), ChatChannelInviteReceiveHolder.getBinder(r4), ChatChannelInviteSendHolder.getBinder(r4), ChatFriendGuideHolder.getBinder(r4), VoiceChatSendHolder.getBinder(r4), VoiceChatReceiveHolder.getBinder(r4), BigEmojiSendHolder.getBinder(r4), BigEmojiReceiveHolder.getBinder(r4), ChatShareBigRevHolder.Companion.a(r4), ChatShareBigSendHolder.Companion.a(r4), ChatShareSmallRevHolder.Companion.a(r4), ChatShareSmallSendHolder.Companion.a(r4), ChatShareMultiVideoRevHolder.Companion.a(r4), ChatShareMultiVideoSendHolder.Companion.a(r4), ChatGameInviteReceiveHolder.Companion.a(r4), ChatGameInviteSendHolder.Companion.a(r4), ChatGameInviteNewReceiveHolder.Companion.a(r4), ChatGameInviteNewSendHolder.Companion.a(r4), ChatNewPostHolder.Companion.a(r4), ChatGameInvitePrecipitationReceiveHolder.Companion.a(r4), ChatGameListRecommendHolder.Companion.a(r4), GameRecommendHolder.Companion.a(r4), ChatChannelInviteShareHolder.Companion.a(r4), ChatEmotionGuideHolder.Companion.a(r4), ChatGameCardSendHolder.Companion.a(r4), ChatGameCardReceivedHolder.Companion.a(r4), GameScoreViewHolder.Companion.a(r4), GameReceiveResultHolder.Companion.a(r4), GameSendResultHolder.Companion.a(r4), ChatBbsShareSendHolder.Companion.a(r4), ChatBbsShareRevHolder.Companion.a(r4), ChatRovokedSentHolder.getBinder(r4), ChatNewPostHolderV2.Companion.a(r4), ChatNewPostLikeHolder.Companion.a(r4), ChatRevokedRevHolder.getBinder(r4), ChatUserProfileHolder.Companion.a(r4), ChatTeamUpGameCardTipHolder.Companion.a(r4), ChatTeamUpGameCardSendHolder.Companion.a(r4), ChatTeamUpGameCardReceivedHolder.Companion.a(r4), ChatEnterTeamUpChannelSendHolder.Companion.a(r4), ChatEnterTeamUpChannelReceivedHolder.Companion.a(r4), ChatCreateTeamUpChannelTipHolder.Companion.a(r4), ChatGiftWallRecvHolder.Companion.a(r4), ChatGiftWallSendHolder.Companion.a(r4), ChatProfileUpateHolder.getBinder(r4), ChatHagoOfficialTipHolder.Companion.a(r4), RandomMatchCardViewHolder.Companion.a(r4), ChatGameResultAndScoreHolder.Companion.a(r4), ChatCpGuideHolder.Companion.a(r4), ChatGiftSenderHolder.Companion.a(r4), ChatGiftRevHolder.Companion.a(r4), ChatMTProfileCardHolder.Companion.a(r4), ChatMTDriftBottleSystemViewHolder.Companion.a(r4), PrivacyGuideHolder.Companion.a(r4), ChatMtMaskAcHolder.Companion.a(r4), ChatMtOpenMaskHolder.Companion.a(r4), ChatSymbolProfileCardHolder.Companion.a(r4), ChatServiceSystemMessageHolder.Companion.a(r4)}).b(new a(r4));
    }
}
