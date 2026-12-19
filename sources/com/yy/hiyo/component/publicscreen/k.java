package com.yy.hiyo.component.publicscreen;

import android.graphics.Bitmap;
import android.text.Spannable;
import biz.IMMsgItem;
import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.AssistGameFriendsBean;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.ShareLinkBean;
import com.yy.hiyo.channel.base.bean.TeamUpGameFriendsBean;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.TeamUpInfoBean;
import com.yy.hiyo.channel.base.bean.p1;
import com.yy.hiyo.channel.base.bean.q1;
import com.yy.hiyo.channel.base.bean.r;
import com.yy.hiyo.channel.cbase.publicscreen.msg.AtComerMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.BigFaceMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeStateMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchStateMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GrabCusPacketMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.InviteNewComerMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.OutsideGameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PlanTicketMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SwitchLBSMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.VideoMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.WelcomeNewComerMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.holder.BillboardMsg;
import com.yy.hiyo.component.publicscreen.msg.AvatarContentMsg;
import com.yy.hiyo.component.publicscreen.msg.BubbleMessage;
import com.yy.hiyo.component.publicscreen.msg.ChannelCategorySettingGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelInviteFriendsMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelRobotoIntroduceMsg;
import com.yy.hiyo.component.publicscreen.msg.CpMsg;
import com.yy.hiyo.component.publicscreen.msg.DressPropReceiveMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowUserMsg;
import com.yy.hiyo.component.publicscreen.msg.GameMatchMsg;
import com.yy.hiyo.component.publicscreen.msg.GiftMsg;
import com.yy.hiyo.component.publicscreen.msg.GrabPacketMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinTeamUpMsg;
import com.yy.hiyo.component.publicscreen.msg.KtvBbsMsg;
import com.yy.hiyo.component.publicscreen.msg.LatentFriendsMsg;
import com.yy.hiyo.component.publicscreen.msg.LocalSystemActTipMsg;
import com.yy.hiyo.component.publicscreen.msg.LocalSystemTipMsg;
import com.yy.hiyo.component.publicscreen.msg.PacketMsg;
import com.yy.hiyo.component.publicscreen.msg.PaidLiveInviteMsg;
import com.yy.hiyo.component.publicscreen.msg.Party3dSceneExpireMsg;
import com.yy.hiyo.component.publicscreen.msg.Party3dVerUpgradeMsg;
import com.yy.hiyo.component.publicscreen.msg.RequestPermissionMsg;
import com.yy.hiyo.component.publicscreen.msg.RoomGameMatchMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareChannelMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareFamilyMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareLinkMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareTipMsg;
import com.yy.hiyo.component.publicscreen.msg.SpeakGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpFriendsMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpGameCardMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpInviteMsg;
import com.yy.hiyo.component.publicscreen.msg.VoiceMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements com.yy.hiyo.channel.cbase.publicscreen.callback.g {
    public k() {
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg A(@Nullable String r1, @Nullable String r2, long r3, int r5, @Nullable String r6, @Nullable String r7, @Nullable String r8) {
        CpMsg r4 = j.e(r1, r2, r3, r5, r6, r7, r8);
        Intrinsics.checkNotNullExpressionValue(r4, "generateCPMsg(channelId,…ar, rightAvatar, jumpUrl)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public PureTextMsg B(@Nullable String r1, @Nullable CharSequence r2, int r3, long r4) {
        PureTextMsg r5 = j.D(r1, r2, r3, r4);
        Intrinsics.checkNotNullExpressionValue(r5, "generateLocalPickMeMsg(gid, content, role, uid)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg C(@Nullable String r1, @Nullable com.yy.hiyo.wallet.base.revenue.gift.param.a r2, int r3, int r4, int r5, boolean r6, boolean r7) {
        GiftMsg r8 = j.p(r1, r2, r3, r4, r5, r6, r7);
        Intrinsics.checkNotNullExpressionValue(r8, "generateGiftMsg(\n       …ideo, isParty3d\n        )");
        return r8;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @Nullable
    public BaseImMsg D(@NotNull String r2, @NotNull String r3, int r4, long r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        PureTextMsg r6 = j.v(r2, r3, r4, r5);
        if (r6 == null) goto L5;
        com.yy.hiyo.component.publicscreen.transform.k0.i(r6);
        return r6;
    L5:
        return null;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg E(@Nullable String r1, int r2, int r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, boolean r11, int r12, @Nullable String r13, boolean r14) {
        BaseImMsg r15 = j.a0(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
        Intrinsics.checkNotNullExpressionValue(r15, "generateShareSmallMsg(\n …l, isMultiVideo\n        )");
        return r15;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg F(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        return new GameMatchMsg(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg G(@Nullable String r1, @Nullable String r2, int r3, int r4) {
        GameLobbyMatchStateMsg r5 = j.A(r1, r2, r3, r4);
        Intrinsics.checkNotNullExpressionValue(r5, "generateLocalGameLobbyMa…teamId, gid, state, role)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @Nullable
    public BaseImMsg H(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable String r4) {
        return j.j(r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg I(@Nullable String r2, int r3, long r4, @NotNull TeamUpInfoBean r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        JoinTeamUpMsg r5 = j.i0(r2, r3, r4, r6);
        Intrinsics.checkNotNullExpressionValue(r5, "generateTeamUpMsg(gid, role, uid, info)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg J(@NotNull String r4, @NotNull List<GroupChatClassificationData> r5, @Nullable r r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "list");
        ChannelCategorySettingGuideMsg r0 = new ChannelCategorySettingGuideMsg();
        r0.setGid(r4);
        r0.setCseq(j.o0());
        r0.setRobotMsgType(1);
        r0.setChannelRobotInfo(r6);
        r0.setFlags(8);
        r0.getCategoryList().addAll(r5);
        MsgSection r7 = new MsgSection();
        r7.setType(IMSecType.IST_CHANNEL_CATEGORY_SETTING_GUIDE_MSG.getValue());
        r7.setContent(com.yy.base.utils.json.a.o(r5));
        r7.setExtention(r0.getGid());
        r0.setSections(kotlin.collections.r.e(r7));
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg K(@NotNull String r2, int r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "gameName");
        return new Party3dSceneExpireMsg(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg L(@Nullable String r1, int r2, @Nullable String r3) {
        RequestPermissionMsg r4 = j.N(r1, r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "generatePermissionReques…sg(channelId, type, nick)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg M() {
        return new PaidLiveInviteMsg();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg N(@Nullable String r2, @NotNull q1 r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "shareContent");
        ShareFamilyMsg r5 = j.W(r2, r3, r4);
        Intrinsics.checkNotNullExpressionValue(r5, "generateShareFamilyMsg(gid, shareContent, role)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg O(@Nullable String r1, @Nullable CharSequence r2, int r3, long r4, @Nullable String r6, int r7) {
        AvatarContentMsg r5 = j.w(r1, r2, r3, r4, r6, r7);
        Intrinsics.checkNotNullExpressionValue(r5, "generateLocalAvatarTextM…e, uid, avatar, fromType)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg P(@Nullable String r1, @Nullable com.yy.hiyo.wallet.base.revenue.redpacket.room.c r2, long r3, int r5) {
        GrabPacketMsg r4 = j.r(r1, r2, r3, r5);
        Intrinsics.checkNotNullExpressionValue(r4, "generateGrabPacketMsg(ch…elId, msgItem, uid, role)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public PureTextMsg Q(@Nullable String r1, @Nullable CharSequence r2, int r3) {
        PureTextMsg r4 = j.E(r1, r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "generateLocalPureTextMsg(gid, content, role)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg R(@NotNull String r2, @NotNull String r3, @Nullable String r4) {
        Intrinsics.checkNotNullParameter(r2, "msgIcon");
        Intrinsics.checkNotNullParameter(r3, "text");
        return new LocalSystemActTipMsg(r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg S(@Nullable String r1, int r2, long r3) {
        ShareGuideMsg r4 = j.X(r1, r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "generateShareGuideMsg(gid, role, uid)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg T(@Nullable String r2, @Nullable CharSequence r3, int r4, long r5) {
        PureTextMsg r6 = j.F(r2, r3, r4, r5);
        Intrinsics.checkNotNullExpressionValue(r6, "generateLocalPureTextMsg(gid, content, role, uid)");
        BillboardMsg r0 = new BillboardMsg(r6);
        r0.setMsgState(1);
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg U(@Nullable String r1, @Nullable com.yy.hiyo.wallet.base.revenue.redpacket.room.c r2, long r3, int r5) {
        PacketMsg r4 = j.M(r1, r2, r3, r5);
        Intrinsics.checkNotNullExpressionValue(r4, "generatePacketMsg(channelId, msgItem, uid, role)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg V(@Nullable CharSequence r2) {
        AvatarContentMsg r3 = j.c(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "generateAvatarContentMsg(spannableString)");
        return r3;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg W(@Nullable String r1, int r2, @Nullable String r3, @Nullable String r4) {
        KtvBbsMsg r5 = j.t(r1, r2, r3, r4);
        Intrinsics.checkNotNullExpressionValue(r5, "generateKtvBbsMsg(channe…, role, songName, postId)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg X(@Nullable String r1, @Nullable CharSequence r2, long r3, int r5, boolean r6) {
        FollowUserMsg r4 = j.m(r1, r2, r3, r5, r6);
        Intrinsics.checkNotNullExpressionValue(r4, "generateFollowMsg(channe…owUid, role, isGiftGuide)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg Y(@Nullable String r1, int r2, int r3, @Nullable String r4, @Nullable String r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, boolean r11, @Nullable String r12, int r13) {
        BaseImMsg r14 = j.U(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
        Intrinsics.checkNotNullExpressionValue(r14, "generateShareBigMsg(\n   …ext, shareLimit\n        )");
        return r14;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg Z(@Nullable String r2, @NotNull String r3, long r4, int r6) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        VoiceMsg r5 = j.m0(r2, r3, r4, r6);
        VoiceChatInfo r7 = r5.getVoiceInfo();
        if (r7 == null) goto L6;
        r7.setUrl(r3);
    L6:
        r5.setAudioUrl(r3);
        Intrinsics.checkNotNullExpressionValue(r5, "generateVoiceMsg(gid, ur….audioUrl = url\n        }");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    public void a(@NotNull String r2, @NotNull BaseImMsg r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MSGID);
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        j.E0(r2, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public ChallengeStateMsg a0(@Nullable String r1, int r2, long r3, @Nullable String r5, int r6, @Nullable String r7) {
        ChallengeStateMsg r4 = j.f(r1, r2, r3, r5, r6, r7);
        Intrinsics.checkNotNullExpressionValue(r4, "generateChallengeStateMs…, teamId, cState, cardId)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg b(@Nullable String r1, @Nullable IMMsgItem r2, @Nullable ChannelPushContent r3) {
        BaseImMsg r4 = j.C0(r1, r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "transformMsgItem(msgId, msg, pushContent)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BigFaceMsg b0(@Nullable String r1, long r2, int r4, @Nullable FaceDbBean r5, boolean r6, @Nullable Bitmap r7, @Nullable String r8) {
        BigFaceMsg r3 = j.d(r1, r2, r4, r5, r6, r7, r8);
        Intrinsics.checkNotNullExpressionValue(r3, "generateBigFaceMsg(chann…on, resultBm, resultPath)");
        return r3;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    public boolean c(@Nullable IMMsgItem r1) {
        return j.y0(r1);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public VideoMsg c0(@Nullable String r1, int r2, @Nullable String r3, @Nullable String r4, @Nullable String r5, int r6, int r7, long r8) {
        VideoMsg r9 = j.K(r1, r2, r3, r4, r5, r6, r7, r8);
        Intrinsics.checkNotNullExpressionValue(r9, "generateLocalVideoMsg(\n …       duration\n        )");
        return r9;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public PlanTicketMsg d(@Nullable String r1, @Nullable String r2, int r3) {
        PlanTicketMsg r4 = j.g(r1, r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "generateChannelPlanTicketMsg(cid, targetCid, role)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public PureTextMsg d0(@NotNull String r1, @NotNull String r2, int r3, long r4, @NotNull String r6, long r7) {
        Intrinsics.checkNotNullParameter(r1, RemoteMessageConst.Notification.CHANNEL_ID);
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        Intrinsics.checkNotNullParameter(r6, "nick");
        PureTextMsg r5 = j.F(r1, r2, r3, r4);
        r5.getSections().add(0, com.yy.hiyo.component.publicscreen.msg.d.a.b(r6, r4));
        com.yy.hiyo.component.publicscreen.transform.k0.i(r5);
        Intrinsics.checkNotNullExpressionValue(r5, "generateLocalPureTextMsg");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public SysTextMsg e(@Nullable String r1, @Nullable String r2) {
        SysTextMsg r3 = j.e0(r1, r2);
        Intrinsics.checkNotNullExpressionValue(r3, "generateSysTextMsg(gid, content)");
        return r3;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg e0(@Nullable String r1, @Nullable IMMsgItem r2, @Nullable ChannelPushContent r3, boolean r4, boolean r5, boolean r6) {
        BaseImMsg r7 = j.D0(r1, r2, r3, r4, r5, r6);
        Intrinsics.checkNotNullExpressionValue(r7, "transformMsgItem(\n      …itle, isRevoked\n        )");
        return r7;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg f(@Nullable r r4) {
        ChannelRobotoIntroduceMsg r0 = new ChannelRobotoIntroduceMsg();
        r0.setCseq(j.o0());
        r0.setRobotMsgType(1);
        r0.setChannelRobotInfo(r4);
        r0.setFlags(8);
        MsgSection r5 = new MsgSection();
        r5.setType(IMSecType.IST_CHANNEL_ROBOTO_INTRODUCE_MSG.getValue());
        r0.setSections(kotlin.collections.r.e(r5));
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public SysTextMsg f0(@Nullable Spannable r1, boolean r2, int r3) {
        SysTextMsg r4 = j.H(r1, r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "generateLocalTsSysMsg(ts, mention, type)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public ImageMsg g(@Nullable String r1, int r2, @Nullable String r3, @Nullable ImageMsg.a r4, int r5) {
        ImageMsg r6 = j.Y(r1, r2, r3, r4, r5);
        Intrinsics.checkNotNullExpressionValue(r6, "generateShareImageMsg(ci…mage, config, shareLimit)");
        return r6;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    public void g0(@Nullable String r1, int r2, @Nullable BaseImMsg r3, long r4) {
        j.b(r1, r2, r3, r4);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg h(@Nullable String r1, long r2, int r4) {
        SpeakGuideMsg r3 = j.G(r1, r2, r4);
        Intrinsics.checkNotNullExpressionValue(r3, "generateLocalSpeakGuideMsg(channelId, uid, role)");
        return r3;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public OutsideGameInviteMsg h0(@Nullable String r1, @Nullable String r2, int r3, @Nullable GameInfo r4, int r5) {
        OutsideGameInviteMsg r6 = j.C(r1, r2, r3, r4, r5);
        Intrinsics.checkNotNullExpressionValue(r6, "generateLocalOutsideGame…template, gameInfo, role)");
        return r6;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg i(@Nullable String r1, @Nullable p1 r2, int r3) {
        ShareChannelMsg r4 = j.V(r1, r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "generateShareChannelMsg(gid, shareContent, role)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg i0(@Nullable String r1, long r2, @Nullable String r4, @Nullable String r5) {
        RoomGameMatchMsg r3 = j.S(r1, r2, r4, r5);
        Intrinsics.checkNotNullExpressionValue(r3, "generateRoomGameMatchMsg(nick, uid, avatar, tips)");
        return r3;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public PureTextMsg j(@Nullable String r1, @Nullable CharSequence r2, int r3, long r4) {
        PureTextMsg r5 = j.F(r1, r2, r3, r4);
        Intrinsics.checkNotNullExpressionValue(r5, "generateLocalPureTextMsg(gid, content, role, uid)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public PureTextMsg j0(@Nullable String r2, @Nullable CharSequence r3, int r4, long r5, @NotNull UserInfoKS r7) {
        Intrinsics.checkNotNullParameter(r7, "it");
        PureTextMsg r6 = j.F(r2, r3, r4, r5);
        List<MsgSection> r8 = r6.getSections();
        com.yy.hiyo.component.publicscreen.msg.d.a r9 = com.yy.hiyo.component.publicscreen.msg.d.a;
        String r10 = r7.nick;
        Intrinsics.checkNotNullExpressionValue(r10, "it.nick");
        r8.add(0, r9.b(r10, r7.uid));
        com.yy.hiyo.component.publicscreen.transform.k0.i(r6);
        r6.setMsgState(1);
        Intrinsics.checkNotNullExpressionValue(r6, "generateLocalPureTextMsg");
        return r6;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg k() {
        return new TeamGuideMsg();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public ImageMsg k0(@Nullable String r1, @Nullable String r2, int r3, @Nullable ImageMsg.a r4) {
        ImageMsg r5 = j.B(r1, r2, r3, r4);
        Intrinsics.checkNotNullExpressionValue(r5, "generateLocalImageMsg(gi… localPath, role, config)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public SysTextMsg l(@Nullable CharSequence r1, int r2) {
        SysTextMsg r3 = j.I(r1, r2);
        Intrinsics.checkNotNullExpressionValue(r3, "generateLocalTsSysMsg(ts, type)");
        return r3;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg l0(long r2, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "avatar");
        Intrinsics.checkNotNullParameter(r5, "nick");
        return new AtComerMsg(r2, r4, r5);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg m(@Nullable String r2, @Nullable String r3, @NotNull String r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "code");
        BaseImMsg r6 = j.k0(r2, r3, r4, r5);
        Intrinsics.checkNotNullExpressionValue(r6, "generateTeamupCodeMsg(cid, gid, code, role)");
        return r6;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg m0(@Nullable String r2, int r3, long r4, @NotNull AssistGameFriendsBean r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        LatentFriendsMsg r5 = j.u(r2, r3, r4, r6);
        Intrinsics.checkNotNullExpressionValue(r5, "generateLatentFriendsMsg(gid, role, uid, info)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public PureTextMsg n(@Nullable String r1, @Nullable CharSequence r2, int r3, int r4) {
        PureTextMsg r5 = j.b0(r1, r2, r3, r4);
        Intrinsics.checkNotNullExpressionValue(r5, "generateShareTextMsg(cid…ontent, role, shareLimit)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg n0(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "cid");
        return new Party3dVerUpgradeMsg(r2, r3);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg o(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "senderName");
        Intrinsics.checkNotNullParameter(r3, "receiveName");
        Intrinsics.checkNotNullParameter(r4, "dressName");
        Intrinsics.checkNotNullParameter(r5, "dressUrl");
        return new DressPropReceiveMsg(r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg o0(long r4, int r6, @NotNull String r7, int r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r7, "bubbleIcon");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.Notification.CHANNEL_ID);
        BubbleMessage r0 = new BubbleMessage();
        r0.setContent(x0.l(R.string.bubble_count_local_message, new Object[]{Integer.valueOf(r6)}));
        r0.setBubbleIcon(r7);
        r0.setSenderRole(r8);
        r0.setChannelId(r9);
        r0.setSenderUid(r4);
        return r0.build();
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public GrabCusPacketMsg p(@Nullable String r1, @Nullable com.yy.hiyo.channel.cbase.publicscreen.msg.a r2, long r3, int r5) {
        GrabCusPacketMsg r4 = j.q(r1, r2, r3, r5);
        Intrinsics.checkNotNullExpressionValue(r4, "generateGrabCusPacketMsg…elId, msgItem, uid, role)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg p0(@Nullable String r1, @Nullable String r2, int r3, long r4) {
        ShareTipMsg r5 = j.c0(r1, r2, r3, r4);
        Intrinsics.checkNotNullExpressionValue(r5, "generateShareTipMsg(shareTip, gid, role, uid)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public SwitchLBSMsg q(@Nullable String r1, @Nullable String r2) {
        SwitchLBSMsg r3 = j.d0(r1, r2);
        Intrinsics.checkNotNullExpressionValue(r3, "generateSwitchLBSMsg(channelId, nick)");
        return r3;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg q0(@Nullable String r2, int r3, long r4, @NotNull TeamUpGameInfoBean r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        TeamUpGameCardMsg r5 = j.h0(r2, r3, r4, r6);
        Intrinsics.checkNotNullExpressionValue(r5, "generateTeamUpGameCardMsg(gid, role, uid, info)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg r(long r9, @NotNull String r11, @NotNull String r12, boolean r13, @NotNull String r14) {
        Intrinsics.checkNotNullParameter(r11, "avatar");
        Intrinsics.checkNotNullParameter(r12, "nick");
        Intrinsics.checkNotNullParameter(r14, "giftIcon");
        return new InviteNewComerMsg(r9, r11, r12, r13, r14);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg r0(@Nullable String r2, int r3, long r4, @NotNull TeamUpGameFriendsBean r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        TeamUpFriendsMsg r5 = j.g0(r2, r3, r4, r6);
        Intrinsics.checkNotNullExpressionValue(r5, "generateTeamUpFriendsMsg(gid, role, uid, info)");
        return r5;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg s(@NotNull String r4, @NotNull List<? extends com.yy.appbase.invite.a> r5, @Nullable r r6) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        Intrinsics.checkNotNullParameter(r5, "list");
        ChannelInviteFriendsMsg r0 = new ChannelInviteFriendsMsg();
        r0.setGid(r4);
        r0.setCseq(j.o0());
        r0.setRobotMsgType(1);
        r0.setChannelRobotInfo(r6);
        r0.setFlags(8);
        r0.getFriendsList().addAll(r5);
        MsgSection r7 = new MsgSection();
        r7.setType(IMSecType.IST_CHANNEL_INVITE_FRIENDS_MSG.getValue());
        r7.setContent(com.yy.base.utils.json.a.o(r5));
        r7.setExtention(r0.getGid());
        r0.setSections(kotlin.collections.r.e(r7));
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg s0(@Nullable String r3, int r4, int r5, @Nullable String r6, @Nullable String r7, @Nullable String r8, @Nullable String r9, @Nullable String r10, @Nullable String r11, @Nullable String r12, boolean r13, int r14, @Nullable String r15, boolean r16, @Nullable String r17, @Nullable String r18) {
        BaseImMsg r0 = j.T(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
        Intrinsics.checkNotNullExpressionValue(r0, "generateShareBbsMsg(\n   … extra, reverse\n        )");
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg t(@Nullable String r1, @Nullable String r2, int r3, int r4, int r5) {
        BaseImMsg r6 = j.o(r1, r2, r3, r4, r5);
        Intrinsics.checkNotNullExpressionValue(r6, "generateGameRankMsg(cid,…id, winCount, rate, role)");
        return r6;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg t0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "string");
        return new TeamUpInviteMsg(r2);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg u(long r2, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, "ownerAvatar");
        Intrinsics.checkNotNullParameter(r5, "ownerNick");
        return new WelcomeNewComerMsg(r2, r4, r5);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg u0(@Nullable String r1, @Nullable String r2, long r3, int r5) {
        VoiceMsg r4 = j.m0(r1, r2, r3, r5);
        Intrinsics.checkNotNullExpressionValue(r4, "generateVoiceMsg(gid, url, duration, role)");
        return r4;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg v(@Nullable String r1, @Nullable String r2, @Nullable String r3, @Nullable String r4, int r5, int r6, int r7, int r8) {
        GameLobbyMatchMsg r9 = j.z(r1, r2, r3, r4, r5, r6, r7, r8);
        Intrinsics.checkNotNullExpressionValue(r9, "generateLocalGameLobbyMa…tate, gameMode, winCount)");
        return r9;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public String w() {
        String r0 = j.o0();
        Intrinsics.checkNotNullExpressionValue(r0, "getLocalCseq()");
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg x(@NotNull String r2, @NotNull String r3, @NotNull String r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r2, "senderName");
        Intrinsics.checkNotNullParameter(r3, "text");
        Intrinsics.checkNotNullParameter(r4, "gid");
        return new LocalSystemTipMsg(r2, r3, r4, r5);
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public SysTextMsg y(@Nullable String r2) {
        SysTextMsg r3 = j.J(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "generateLocalTsSysMsg(ts)");
        return r3;
    }

    @Override // com.yy.hiyo.channel.cbase.publicscreen.callback.g
    @NotNull
    public BaseImMsg z(@Nullable String r1, int r2, @Nullable ShareLinkBean r3) {
        ShareLinkMsg r4 = j.Z(r1, r2, r3);
        Intrinsics.checkNotNullExpressionValue(r4, "generateShareLinkMsg(cid, role, shareBean)");
        return r4;
    }
}
