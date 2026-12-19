package com.yy.hiyo.component.publicscreen;

import android.graphics.Bitmap;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import biz.IMMsgItem;
import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.FaceDbBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.l9;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.AssistGameFriendsBean;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.base.bean.ShareLinkBean;
import com.yy.hiyo.channel.base.bean.TeamUpGameFriendsBean;
import com.yy.hiyo.channel.base.bean.TeamUpGameInfoBean;
import com.yy.hiyo.channel.base.bean.TeamUpInfoBean;
import com.yy.hiyo.channel.base.bean.q1;
import com.yy.hiyo.channel.cbase.publicscreen.msg.AtComerMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.BigFaceMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeStateMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChannelNearbyPeopleMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.EnterRoomMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteCancelMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GameLobbyMatchStateMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.GrabCusPacketMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.InviteNewComerMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.JoinInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.OutsideGameInviteMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PlanTicketMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.RecommendSongMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.RevenueBodyMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.RevenueBottomBtnMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SwitchLBSMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.TextImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.TicketContent;
import com.yy.hiyo.channel.cbase.publicscreen.msg.VideoMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.WelcomeNewComerMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.holder.AtNewComerMsgHolder;
import com.yy.hiyo.component.publicscreen.holder.BillboardMsg;
import com.yy.hiyo.component.publicscreen.holder.ChallengeGameHolder;
import com.yy.hiyo.component.publicscreen.holder.ChallengeResultHolder;
import com.yy.hiyo.component.publicscreen.holder.ChannelLevelHolder;
import com.yy.hiyo.component.publicscreen.holder.DressPropReceiveMsgHolder;
import com.yy.hiyo.component.publicscreen.holder.FollowBackHolder;
import com.yy.hiyo.component.publicscreen.holder.FollowThanksHolder;
import com.yy.hiyo.component.publicscreen.holder.InvitedNewComerMsgHolder;
import com.yy.hiyo.component.publicscreen.holder.JoinInviteViewHolder;
import com.yy.hiyo.component.publicscreen.holder.LinkTagGuideHolder;
import com.yy.hiyo.component.publicscreen.holder.LocalSystemActMsgHolder;
import com.yy.hiyo.component.publicscreen.holder.LocalSystemTipMsgHolder;
import com.yy.hiyo.component.publicscreen.holder.ShareBbsViewHolder;
import com.yy.hiyo.component.publicscreen.holder.ShareBigViewHolder;
import com.yy.hiyo.component.publicscreen.holder.ShareSmallViewHolder;
import com.yy.hiyo.component.publicscreen.holder.SpeakGuideHolder;
import com.yy.hiyo.component.publicscreen.holder.UpdateProfileMsg;
import com.yy.hiyo.component.publicscreen.holder.WelcomeNewComerMsgHolder;
import com.yy.hiyo.component.publicscreen.holder.a2;
import com.yy.hiyo.component.publicscreen.holder.a4;
import com.yy.hiyo.component.publicscreen.holder.a5;
import com.yy.hiyo.component.publicscreen.holder.a6;
import com.yy.hiyo.component.publicscreen.holder.a8;
import com.yy.hiyo.component.publicscreen.holder.b3;
import com.yy.hiyo.component.publicscreen.holder.b5;
import com.yy.hiyo.component.publicscreen.holder.b6;
import com.yy.hiyo.component.publicscreen.holder.c1;
import com.yy.hiyo.component.publicscreen.holder.c7;
import com.yy.hiyo.component.publicscreen.holder.c8;
import com.yy.hiyo.component.publicscreen.holder.channelcategoryguide.ChannelCategorySettingGuideHolder;
import com.yy.hiyo.component.publicscreen.holder.channelcategoryguide.ChannelInviteFriendsHolder;
import com.yy.hiyo.component.publicscreen.holder.d3;
import com.yy.hiyo.component.publicscreen.holder.d7;
import com.yy.hiyo.component.publicscreen.holder.e1;
import com.yy.hiyo.component.publicscreen.holder.e2;
import com.yy.hiyo.component.publicscreen.holder.e4;
import com.yy.hiyo.component.publicscreen.holder.e8;
import com.yy.hiyo.component.publicscreen.holder.f5;
import com.yy.hiyo.component.publicscreen.holder.f7;
import com.yy.hiyo.component.publicscreen.holder.f8;
import com.yy.hiyo.component.publicscreen.holder.g3;
import com.yy.hiyo.component.publicscreen.holder.g8;
import com.yy.hiyo.component.publicscreen.holder.h1;
import com.yy.hiyo.component.publicscreen.holder.h2;
import com.yy.hiyo.component.publicscreen.holder.h3;
import com.yy.hiyo.component.publicscreen.holder.h5;
import com.yy.hiyo.component.publicscreen.holder.h7;
import com.yy.hiyo.component.publicscreen.holder.i1;
import com.yy.hiyo.component.publicscreen.holder.i5;
import com.yy.hiyo.component.publicscreen.holder.i6;
import com.yy.hiyo.component.publicscreen.holder.j2;
import com.yy.hiyo.component.publicscreen.holder.k5;
import com.yy.hiyo.component.publicscreen.holder.k6;
import com.yy.hiyo.component.publicscreen.holder.l2;
import com.yy.hiyo.component.publicscreen.holder.l3;
import com.yy.hiyo.component.publicscreen.holder.m1;
import com.yy.hiyo.component.publicscreen.holder.n4;
import com.yy.hiyo.component.publicscreen.holder.o1;
import com.yy.hiyo.component.publicscreen.holder.o4;
import com.yy.hiyo.component.publicscreen.holder.o7;
import com.yy.hiyo.component.publicscreen.holder.p2;
import com.yy.hiyo.component.publicscreen.holder.p3;
import com.yy.hiyo.component.publicscreen.holder.p5;
import com.yy.hiyo.component.publicscreen.holder.p6;
import com.yy.hiyo.component.publicscreen.holder.q4;
import com.yy.hiyo.component.publicscreen.holder.q7;
import com.yy.hiyo.component.publicscreen.holder.r5;
import com.yy.hiyo.component.publicscreen.holder.s3;
import com.yy.hiyo.component.publicscreen.holder.s5;
import com.yy.hiyo.component.publicscreen.holder.s6;
import com.yy.hiyo.component.publicscreen.holder.s7;
import com.yy.hiyo.component.publicscreen.holder.t5;
import com.yy.hiyo.component.publicscreen.holder.u5;
import com.yy.hiyo.component.publicscreen.holder.u7;
import com.yy.hiyo.component.publicscreen.holder.v1;
import com.yy.hiyo.component.publicscreen.holder.v2;
import com.yy.hiyo.component.publicscreen.holder.v3;
import com.yy.hiyo.component.publicscreen.holder.v5;
import com.yy.hiyo.component.publicscreen.holder.w6;
import com.yy.hiyo.component.publicscreen.holder.y1;
import com.yy.hiyo.component.publicscreen.holder.y2;
import com.yy.hiyo.component.publicscreen.holder.y5;
import com.yy.hiyo.component.publicscreen.holder.z7;
import com.yy.hiyo.component.publicscreen.msg.AvatarContentMsg;
import com.yy.hiyo.component.publicscreen.msg.BillboardTipMsg;
import com.yy.hiyo.component.publicscreen.msg.BubbleMessage;
import com.yy.hiyo.component.publicscreen.msg.ChannelCategorySettingGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelInviteFriendsMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelRobotoIntroduceMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelUpdateTipMsg;
import com.yy.hiyo.component.publicscreen.msg.CpMsg;
import com.yy.hiyo.component.publicscreen.msg.DressPropReceiveMsg;
import com.yy.hiyo.component.publicscreen.msg.FamilyLuckBagMsg;
import com.yy.hiyo.component.publicscreen.msg.FansClubCommonMsg;
import com.yy.hiyo.component.publicscreen.msg.FirstGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowBackMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowThanksMsg;
import com.yy.hiyo.component.publicscreen.msg.FollowUserMsg;
import com.yy.hiyo.component.publicscreen.msg.GameMatchMsg;
import com.yy.hiyo.component.publicscreen.msg.GameRankMsg;
import com.yy.hiyo.component.publicscreen.msg.GiftMsg;
import com.yy.hiyo.component.publicscreen.msg.GrabPacketMsg;
import com.yy.hiyo.component.publicscreen.msg.GroupGreetEmojiListMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinChannelGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.JoinTeamUpMsg;
import com.yy.hiyo.component.publicscreen.msg.KtvBbsMsg;
import com.yy.hiyo.component.publicscreen.msg.LatentFriendsMsg;
import com.yy.hiyo.component.publicscreen.msg.LocalSystemActTipMsg;
import com.yy.hiyo.component.publicscreen.msg.LocalSystemTipMsg;
import com.yy.hiyo.component.publicscreen.msg.PacketMsg;
import com.yy.hiyo.component.publicscreen.msg.PaidLiveInviteMsg;
import com.yy.hiyo.component.publicscreen.msg.Party3dSceneExpireMsg;
import com.yy.hiyo.component.publicscreen.msg.Party3dVerUpgradeMsg;
import com.yy.hiyo.component.publicscreen.msg.ReplyGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.ReplyTextMsg;
import com.yy.hiyo.component.publicscreen.msg.RequestPermissionMsg;
import com.yy.hiyo.component.publicscreen.msg.RoomGameMatchMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareBbsCardMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareBigCardMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareChannelMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareFamilyMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareLinkMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareSmallCardMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareTipMsg;
import com.yy.hiyo.component.publicscreen.msg.SpeakGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpCodeMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpFriendsMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpGameCardMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpInviteMsg;
import com.yy.hiyo.component.publicscreen.msg.TeamUpRoomMsg;
import com.yy.hiyo.component.publicscreen.msg.TopicJoinMsg;
import com.yy.hiyo.component.publicscreen.msg.VoiceMsg;
import com.yy.hiyo.component.publicscreen.transform.GroupGreetHelloMsgTransform;
import com.yy.hiyo.component.publicscreen.transform.a1;
import com.yy.hiyo.component.publicscreen.transform.r;
import com.yy.hiyo.component.publicscreen.transform.x0;
import com.yy.hiyo.component.publicscreen.transform.y0;
import com.yy.hiyo.component.publicscreen.transform.z0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.voice.base.offlinevoice.VoiceChatInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.mgr.ComerFlag;
import net.ihago.money.api.roommsg.RoomMsgStyleBody;
import net.ihago.money.api.roommsg.RoomMsgStyleBottom;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class j {
    public static final com.yy.hiyo.component.publicscreen.transform.q0 A = null;
    public static final com.yy.hiyo.component.publicscreen.transform.o0 B = null;
    private static final com.yy.hiyo.component.publicscreen.transform.a C = null;
    private static final com.yy.hiyo.component.publicscreen.transform.l D = null;
    private static final com.yy.hiyo.component.publicscreen.transform.n E = null;
    private static final com.yy.hiyo.component.publicscreen.transform.e0 F = null;
    private static final com.yy.hiyo.component.publicscreen.transform.h0 G = null;
    private static final com.yy.hiyo.component.publicscreen.transform.b0 H = null;
    private static final r I = null;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private static final com.yy.hiyo.component.publicscreen.transform.u0 f964J = null;
    private static final a1 K = null;
    private static final com.yy.hiyo.component.publicscreen.transform.q L = null;
    private static final com.yy.hiyo.component.publicscreen.transform.o M = null;
    private static final com.yy.hiyo.component.publicscreen.transform.p N = null;
    private static final com.yy.hiyo.component.publicscreen.transform.m O = null;
    private static final com.yy.hiyo.component.publicscreen.transform.d0 P = null;
    private static final z0 Q = null;
    private static final y0 R = null;
    private static final com.yy.hiyo.component.publicscreen.transform.x S = null;
    private static final com.yy.hiyo.component.publicscreen.transform.y T = null;
    private static final com.yy.hiyo.component.publicscreen.transform.s0 U = null;
    private static final com.yy.hiyo.component.publicscreen.transform.i V = null;
    private static final com.yy.hiyo.component.publicscreen.transform.g0 W = null;
    private static final com.yy.hiyo.component.publicscreen.transform.f0 X = null;
    private static final com.yy.hiyo.component.publicscreen.transform.n0 Y = null;
    private static final com.yy.hiyo.component.publicscreen.transform.m0 Z = null;
    public static int a = 1;
    private static final com.yy.hiyo.component.publicscreen.transform.j a0 = null;
    private static final com.yy.hiyo.component.publicscreen.transform.k0 b = null;
    private static final com.yy.hiyo.component.publicscreen.transform.a0 c = null;
    private static final com.yy.hiyo.component.publicscreen.transform.t d = null;
    private static final com.yy.hiyo.component.publicscreen.transform.b e = null;
    private static final com.yy.hiyo.component.publicscreen.transform.j0 f = null;
    private static final com.yy.hiyo.component.publicscreen.transform.s g = null;
    private static final com.yy.hiyo.component.publicscreen.transform.z h = null;
    private static final x0 i = null;
    private static final com.yy.hiyo.component.publicscreen.transform.l0 j = null;
    private static final com.yy.hiyo.component.publicscreen.transform.t0 k = null;
    private static final com.yy.hiyo.component.publicscreen.transform.c0 l = null;
    private static final com.yy.hiyo.component.publicscreen.transform.i0 m = null;
    private static final com.yy.hiyo.component.publicscreen.transform.u n = null;
    private static final com.yy.hiyo.component.publicscreen.transform.v o = null;
    private static final com.yy.hiyo.component.publicscreen.transform.e p = null;
    private static final com.yy.hiyo.component.publicscreen.transform.f q = null;
    private static final com.yy.hiyo.component.publicscreen.transform.g r = null;
    private static final com.yy.hiyo.component.publicscreen.transform.h s = null;
    private static final com.yy.hiyo.component.publicscreen.transform.w t = null;
    private static final com.yy.hiyo.component.publicscreen.transform.k u = null;
    private static final com.yy.hiyo.component.publicscreen.transform.v0 v = null;
    private static final com.yy.hiyo.component.publicscreen.transform.c w = null;
    public static final GroupGreetHelloMsgTransform x = null;
    public static final com.yy.hiyo.component.publicscreen.transform.r0 y = null;
    public static final com.yy.hiyo.component.publicscreen.transform.p0 z = null;

    static {
        b = new com.yy.hiyo.component.publicscreen.transform.k0();
        c = new com.yy.hiyo.component.publicscreen.transform.a0();
        d = new com.yy.hiyo.component.publicscreen.transform.t();
        e = new com.yy.hiyo.component.publicscreen.transform.b();
        f = new com.yy.hiyo.component.publicscreen.transform.j0();
        g = new com.yy.hiyo.component.publicscreen.transform.s();
        h = new com.yy.hiyo.component.publicscreen.transform.z();
        i = new x0();
        j = new com.yy.hiyo.component.publicscreen.transform.l0();
        k = new com.yy.hiyo.component.publicscreen.transform.t0();
        l = new com.yy.hiyo.component.publicscreen.transform.c0();
        m = new com.yy.hiyo.component.publicscreen.transform.i0();
        n = new com.yy.hiyo.component.publicscreen.transform.u();
        o = new com.yy.hiyo.component.publicscreen.transform.v();
        p = new com.yy.hiyo.component.publicscreen.transform.e();
        q = new com.yy.hiyo.component.publicscreen.transform.f();
        r = new com.yy.hiyo.component.publicscreen.transform.g();
        s = new com.yy.hiyo.component.publicscreen.transform.h();
        t = new com.yy.hiyo.component.publicscreen.transform.w();
        u = new com.yy.hiyo.component.publicscreen.transform.k();
        v = new com.yy.hiyo.component.publicscreen.transform.v0();
        w = new com.yy.hiyo.component.publicscreen.transform.c();
        x = new GroupGreetHelloMsgTransform();
        y = new com.yy.hiyo.component.publicscreen.transform.r0();
        z = new com.yy.hiyo.component.publicscreen.transform.p0();
        A = new com.yy.hiyo.component.publicscreen.transform.q0();
        B = new com.yy.hiyo.component.publicscreen.transform.o0();
        C = new com.yy.hiyo.component.publicscreen.transform.a();
        D = new com.yy.hiyo.component.publicscreen.transform.l();
        E = new com.yy.hiyo.component.publicscreen.transform.n();
        F = new com.yy.hiyo.component.publicscreen.transform.e0();
        G = new com.yy.hiyo.component.publicscreen.transform.h0();
        H = new com.yy.hiyo.component.publicscreen.transform.b0();
        I = new r();
        f964J = new com.yy.hiyo.component.publicscreen.transform.u0();
        K = new a1();
        L = new com.yy.hiyo.component.publicscreen.transform.q();
        M = new com.yy.hiyo.component.publicscreen.transform.o();
        N = new com.yy.hiyo.component.publicscreen.transform.p();
        O = new com.yy.hiyo.component.publicscreen.transform.m();
        P = new com.yy.hiyo.component.publicscreen.transform.d0();
        Q = new z0();
        R = new y0();
        S = new com.yy.hiyo.component.publicscreen.transform.x();
        T = new com.yy.hiyo.component.publicscreen.transform.y();
        U = new com.yy.hiyo.component.publicscreen.transform.s0();
        V = new com.yy.hiyo.component.publicscreen.transform.i();
        W = new com.yy.hiyo.component.publicscreen.transform.g0();
        X = new com.yy.hiyo.component.publicscreen.transform.f0();
        Y = new com.yy.hiyo.component.publicscreen.transform.n0();
        Z = new com.yy.hiyo.component.publicscreen.transform.m0();
        a0 = new com.yy.hiyo.component.publicscreen.transform.j();
    }

    public static GameLobbyMatchStateMsg A(String r2, String r3, int r4, int r5) {
        GameLobbyMatchStateMsg r0 = new GameLobbyMatchStateMsg();
        r0.setTeamId(r2);
        r0.setMatchState(r4);
        a(r3, r5, r0);
        MsgSection r6 = new MsgSection();
        r6.setType(IMSecType.IST_TEAM_INVALID.getValue());
        JSONObject r7 = com.yy.base.utils.json.a.e();
        r7.put("team_id", r2);     // Catch: JSONException -> L5
        r7.put("c_statev2", r4);     // Catch: JSONException -> L5
        r6.setContent(r7.toString());     // Catch: JSONException -> L5
    L7:
        ArrayList r8 = new ArrayList();
        r8.add(r6);
        r0.setSections(r8);
        return r0;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    private static void A0(int r2, String r3, String r4, String r5, String r6, String r7, String r8, String r9, boolean r10, String r11, ShareBigCardMsg r12, MsgSection r13) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("source", r2);     // Catch: JSONException -> L5
        r0.put("type", r3);     // Catch: JSONException -> L5
        r0.put("id", r4);     // Catch: JSONException -> L5
        r0.put("title", r5);     // Catch: JSONException -> L5
        r0.put("sub_title", r6);     // Catch: JSONException -> L5
        r0.put(RemoteMessageConst.Notification.CONTENT, r7);     // Catch: JSONException -> L5
        r0.put("jump_url", r8);     // Catch: JSONException -> L5
        r0.put("imgUrl", r9);     // Catch: JSONException -> L5
        r0.put("show_button", r10);     // Catch: JSONException -> L5
        r0.put("button_text", r11);     // Catch: JSONException -> L5
        r13.setContent(r0.toString());     // Catch: JSONException -> L5
    L7:
        ArrayList r14 = new ArrayList();
        r14.add(r13);
        r12.setSections(r14);
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    public static ImageMsg B(String r8, String r9, int r10, ImageMsg.a r11) {
        ImageMsg r0 = new ImageMsg();
        a(r8, r10, r0);
        MsgSection r12 = new MsgSection();
        r12.setType(IMSecType.IST_IMAGE.getValue());
        JSONObject r13 = com.yy.base.utils.json.a.e();
        int r1 = 0;
        if (r11 == null) goto L5;
        r1 = r11.a;
        int r2 = r11.b;
        String r3 = r11.c;
        int r4 = r11.d;
        int r5 = r11.e;
    L26:
        r13.put("width", r1);     // Catch: JSONException -> L22
        r13.put("high", r2);     // Catch: JSONException -> L22
        if (com.yy.base.imageloader.o.l(r9) == false) goto L9;
    L10:
        r13.put("isGif", true);     // Catch: JSONException -> L22
    L12:
        if (com.yy.base.imageloader.o.l(r3) == false) goto L14;
        r13.put("nanoUrl", r3);     // Catch: JSONException -> L22
    L14:
        if (r11 == null) goto L18;
        int r6 = r11.d;     // Catch: JSONException -> L22
        if (r6 <= 0) goto L18;
        r13.put(RemoteMessageConst.FROM, r6);     // Catch: JSONException -> L22
    L18:
        if (r11 == null) goto L20;
        r13.put("emoji_type", r11.e);     // Catch: JSONException -> L22
    L20:
        r12.setExtention(r13.toString());     // Catch: JSONException -> L22
    L24:
        r0.setWidth(r1);
        r0.setHigh(r2);
        r0.setScale(q0(r1, r2));
        r0.setUrlFrom(r4);
        r0.setNanoUrl(r3);
        ArrayList r14 = new ArrayList();
        r14.add(r12);
        r0.setSections(r14);
        r0.setLocalPath(r9);
        r0.setEmojiType(r5);
        return r0;
    L9:
        if (com.yy.base.imageloader.o.l(r3) == false) goto L12;
    L22:
        e = move-exception;
        e.printStackTrace();
        goto L24
    L5:
        r3 = null;
        r2 = 0;
        r4 = 0;
        r5 = 0;
        goto L26
    }

    private static void B0(int r2, String r3, String r4, String r5, String r6, String r7, String r8, String r9, boolean r10, String r11, ShareSmallCardMsg r12, MsgSection r13) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("source", r2);     // Catch: JSONException -> L5
        r0.put("type", r3);     // Catch: JSONException -> L5
        r0.put("id", r4);     // Catch: JSONException -> L5
        r0.put("title", r5);     // Catch: JSONException -> L5
        r0.put("sub_title", r6);     // Catch: JSONException -> L5
        r0.put(RemoteMessageConst.Notification.CONTENT, r7);     // Catch: JSONException -> L5
        r0.put("jump_url", r8);     // Catch: JSONException -> L5
        r0.put("imgUrl", r9);     // Catch: JSONException -> L5
        r0.put("circle_icon", r10);     // Catch: JSONException -> L5
        r0.put("smallUrl", r11);     // Catch: JSONException -> L5
        r13.setContent(r0.toString());     // Catch: JSONException -> L5
    L7:
        ArrayList r14 = new ArrayList();
        r14.add(r13);
        r12.setSections(r14);
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    public static OutsideGameInviteMsg C(String r2, String r3, int r4, GameInfo r5, int r6) {
        OutsideGameInviteMsg r0 = new OutsideGameInviteMsg();
        r0.setInviteId(r3);
        a(r2, r6, r0);
        r0.setGid(r5.gid);
        r0.setTemplate(r4);
        MsgSection r7 = new MsgSection();
        r7.setType(IMSecType.IST_OUTSIDE_GAME_INVITE.getValue());
        com.google.gson.m r8 = new com.google.gson.m();
        r8.n("type", Integer.valueOf(r5.getGameMode()));
        r8.o("game_id", r5.gid);
        r8.n("ver", Integer.valueOf(p1.V(r5.getModulerVer())));
        r8.o("invite_id", r3);
        r8.n("templ", Integer.valueOf(r5.getTeamTemplate()));
        r8.n("form_uid", Long.valueOf(com.yy.appbase.account.b.n()));
        UserInfoKS r9 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        r8.o("nick", r9.nick);
        r8.o(RemoteMessageConst.Notification.URL, r9.avatar);
        r8.n("sex", Integer.valueOf(r9.sex));
        r8.m("valid", Boolean.TRUE);
        r7.setContent(r8.toString());
        ArrayList r10 = new ArrayList();
        r10.add(r7);
        r0.setSections(r10);
        return r0;
    }

    public static BaseImMsg C0(String r0, IMMsgItem r1, ChannelPushContent r2) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return E0(r0, com.yy.hiyo.component.publicscreen.transform.d.d(r0, r1, r2));
    }

    public static PureTextMsg D(String r1, CharSequence r2, int r3, long r4) {
        PureTextMsg r0 = new PureTextMsg();
        r0.setMsgText(r2);
        b(r1, r3, r0, r4);
        ArrayList r5 = new ArrayList();
        MsgSection r6 = new MsgSection();
        r6.setType(IMSecType.IST_CLG_ESTPICKMEHATMSG.getValue());
        r6.setContent(r2.toString());
        r5.add(r6);
        r0.setSections(r5);
        return r0;
    }

    public static BaseImMsg D0(String r0, IMMsgItem r1, ChannelPushContent r2, boolean r3, boolean r4, boolean r5) {
        if (r1 != null) goto L5;
        return null;
    L5:
        BaseImMsg r6 = E0(r0, com.yy.hiyo.component.publicscreen.transform.d.e(r0, r1, r2, r3, r4));
        if (r5 == false) goto L10;
        List<MsgSection> r7 = r6.getSections();
        if (com.yy.base.utils.r.f(r7) == true) goto L10;
        r7.get(0).setType(IMSecType.IST_REVOKE_MSG.getValue());
    L10:
        return r6;
    }

    public static PureTextMsg E(String r2, CharSequence r3, int r4) {
        return F(r2, r3, r4, com.yy.appbase.account.b.n());
    }

    public static BaseImMsg E0(String r7, BaseImMsg r8) {
        if (r8 != null) goto L6;
        return null;
    L6:
        if (com.yy.hiyo.channel.component.textgroup.a.a(r8.getFlags(), 2) == true) goto L8;
        int r0 = p0(r8);
        if (r0 == IMSecType.IST_TAT.getValue()) goto L288;
        if (r0 == IMSecType.IST_TEXT.getValue()) goto L288;
        if (r0 == IMSecType.IST_CLG_ESTPICKMEHATMSG.getValue()) goto L288;
        if (r0 != IMSecType.IST_IMAGE.getValue()) goto L21;
        return c.f(r7, r8);
    L21:
        if (r0 != IMSecType.IST_AUDIO.getValue()) goto L25;
        return e.f(r7, r8);
    L25:
        if (r0 != IMSecType.IST_VIDEO.getValue()) goto L29;
        return K.f(r7, r8);
    L29:
        if (r0 != IMSecType.IST_GAME_INVITE.getValue()) goto L33;
        return d.f(r7, r8);
    L33:
        if (r0 != IMSecType.IST_CANCEL_GAME_INVITE.getValue()) goto L37;
        return g.f(r7, r8);
    L37:
        if (r0 != IMSecType.IST_RAND_EMOJI.getValue()) goto L41;
        return j.f(r7, r8);
    L41:
        if (r0 == IMSecType.IST_OPEN_VOICE_CHAT.getValue()) goto L286;
        if (r0 == IMSecType.IST_OPEN_VOICE_GAME.getValue()) goto L286;
        if (r0 == IMSecType.IST_CLOSE_VOICE_GAME.getValue()) goto L286;
        if (r0 == IMSecType.IST_SET_ROLE.getValue()) goto L284;
        if (r0 == IMSecType.IST_JOIN_APPLY.getValue()) goto L284;
        if (r0 == IMSecType.IST_SET_NAME.getValue()) goto L282;
        if (r0 == IMSecType.IST_BANNED.getValue()) goto L282;
        if (r0 == IMSecType.IST_KICKOFF.getValue()) goto L282;
        if (r0 == IMSecType.IST_SET_SPEAKMODE.getValue()) goto L282;
        if (r0 == IMSecType.IST_SET_JOINMODE.getValue()) goto L282;
        if (r0 == IMSecType.IST_ACCEPT_ROLE.getValue()) goto L282;
        if (r0 == IMSecType.IST_USER_ROLE_CHANGE.getValue()) goto L282;
        if (r0 == IMSecType.IST_JOIN_APPROVE.getValue()) goto L282;
        if (r0 == IMSecType.IST_WITHDRAW.getValue()) goto L282;
        if (r0 == IMSecType.IST_CLG_LABELTIP.getValue()) goto L282;
        if (r0 == IMSecType.IST_RISK_TIPS.getValue()) goto L282;
        if (r0 == IMSecType.IST_SET_TAGS.getValue()) goto L282;
        if (r0 == IMSecType.IST_GAME_CHANNEL_BULLETIN_MSG.getValue()) goto L282;
        if (r0 != IMSecType.IST_CREATE.getValue()) goto L84;
        FirstGuideMsg r9 = new FirstGuideMsg();
        r9.setTs(r8.getTs());
        r9.setValid(false);
        return r9;
    L84:
        if (r0 == IMSecType.IST_SET_VOICEMODE.getValue()) goto L280;
        if (r0 == IMSecType.IST_SET_PRIVATE.getValue()) goto L280;
        if (r0 != IMSecType.IST_CHANNEL_LIGHT_EFFECT.getValue()) goto L93;
        BaseImMsg r10 = m.f(r7, r8);
        r10.setValid(false);
        return r10;
    L93:
        if (r0 != IMSecType.IST_OUTSIDE_GAME_INVITE.getValue()) goto L97;
        return f.f(r7, r8);
    L97:
        if (r0 != IMSecType.IST_NEW_MEMBER_WELCOME.getValue()) goto L101;
        return x.f(r7, r8);
    L101:
        if (r0 != IMSecType.IST_CHANNEL_MANAGER_ROBOT_WELCOME_MSG.getValue()) goto L105;
        return y.g(r7, r8);
    L105:
        if (r0 != IMSecType.IST_CHANNEL_MANAGER_ROBOT_TAT_MSG.getValue()) goto L109;
        return z.f(r7, r8);
    L109:
        if (r0 != IMSecType.IST_CHANNEL_ROBOT_SYS_MSG.getValue()) goto L113;
        return A.f(r7, r8);
    L113:
        if (r0 != IMSecType.IST_CHANNEL_ROBOT_MSG.getValue()) goto L117;
        return B.f(r7, r8);
    L117:
        if (com.yy.hiyo.channel.component.textgroup.a.a(r8.getFlags(), 16) == false) goto L121;
        return i.j(r7, r8);
    L121:
        if (r0 != IMSecType.IST_INVITE_TEAM.getValue()) goto L125;
        return n.f(r7, r8);
    L125:
        if (r0 != IMSecType.IST_TEAM_INVALID.getValue()) goto L129;
        return o.f(r7, r8);
    L129:
        if (r0 != IMSecType.IST_CLG_CREATE.getValue()) goto L133;
        return p.g(r7, r8);
    L133:
        if (r0 != IMSecType.IST_CLG_GAMERANK.getValue()) goto L137;
        return q.f(r7, r8);
    L137:
        if (r0 != IMSecType.IST_CLG_GAMERESULT.getValue()) goto L141;
        return r.g(r7, r8);
    L141:
        if (r0 != IMSecType.IST_CLG_STATECHANGE.getValue()) goto L145;
        return s.f(r7, r8);
    L145:
        if (r0 != IMSecType.IST_TEAM_GAME_FINISH.getValue()) goto L149;
        return t.f(r7, r8);
    L149:
        if (r0 != IMSecType.IST_CHANNEL_NEW_BBS_POST.getValue()) goto L153;
        return u.f(r7, r8);
    L153:
        if (r0 != IMSecType.IST_AVATAR_TEXT.getValue()) goto L157;
        return w.f(r7, r8);
    L157:
        if (r0 == IMSecType.IST_SHARE_TO_CHANNEL.getValue()) goto L278;
        if (r0 == IMSecType.IST_SHARE_TO_TOP_CHANNEL.getValue()) goto L278;
        if (r0 == IMSecType.IST_SHARE_TO_SUB_CHANNEL.getValue()) goto L278;
        if (r0 != IMSecType.IST_ANCHOR_SIT_DOWN.getValue()) goto L168;
        return C.f(r7, r8);
    L168:
        if (x0(r0) == false) goto L176;
        if (a == 1) goto L172;
        PureTextMsg r11 = b.g(r7, r8);
        BillboardMsg r12 = new BillboardMsg(r11);
        r12.setContent(r11.getMsgText());
        return r12;
    L172:
        return b.g(r7, r8);
    L176:
        if (r0 != IMSecType.IST_ENTER_CHANNEL.getValue()) goto L180;
        return D.f(r7, r8);
    L180:
        if (r0 == IMSecType.IST_RECV_DIAMOND.getValue()) goto L276;
        if (r0 == IMSecType.IST_SEND_DIAMOND.getValue()) goto L276;
        if (r0 != IMSecType.IST_KTV_POST.getValue()) goto L189;
        return F.f(r7, r8);
    L189:
        if (r0 != IMSecType.IST_LINK_TAG.getValue()) goto L193;
        return G.f(r7, r8);
    L193:
        if (r0 != IMSecType.IST_LUDO_INVITE.getValue()) goto L197;
        return H.f(r7, r8);
    L197:
        if (r0 != IMSecType.IST_GAME_CHANNEL_IMAGE_MSG.getValue()) goto L201;
        return I.g(r7, r8);
    L201:
        if (r0 != IMSecType.IST_CHANNEL_YOUTU_SHARE.getValue()) goto L205;
        return f964J.f(r7, r8);
    L205:
        if (r0 != IMSecType.IST_FAMILY_UPGRADE_INFO.getValue()) goto L209;
        return L.f(r7, r8);
    L209:
        if (r0 != IMSecType.IST_FAMILY_COMMON_CLICK_MSG.getValue()) goto L213;
        return M.f(r7, r8);
    L213:
        if (r0 != IMSecType.IST_CREATE_LUCKY_BAG.getValue()) goto L217;
        return N.f(r7, r8);
    L217:
        if (r0 != IMSecType.IST_FAMILY_CALL_MSG.getValue()) goto L221;
        return O.f(r7, r8);
    L221:
        if (r0 != IMSecType.IST_CHANNEL_TEAMUP_START_GAME_MSG.getValue()) goto L225;
        return P.f(r7, r8);
    L225:
        if (r0 != IMSecType.IST_CHANNEL_TEAMUP_GAME_CARD.getValue()) goto L229;
        return Q.f(r7, r8);
    L229:
        if (r0 != IMSecType.IST_CHANNEL_ASSIST_GAME_FOLLOW.getValue()) goto L233;
        return W.f(r7, r8);
    L233:
        if (r0 != IMSecType.IST_CHANNEL_CALLACT.getValue()) goto L237;
        return T.f(r7, r8);
    L237:
        if (r0 != IMSecType.IST_PARTY_CALLACT.getValue()) goto L241;
        return U.f(r7, r8);
    L241:
        if (r0 == IMSecType.IST_CHANNEL_CATEGORY_SETTING_GUIDE_MSG.getValue()) goto L274;
        if (r0 == IMSecType.IST_CHANNEL_INVITE_FRIENDS_MSG.getValue()) goto L274;
        if (r0 == IMSecType.IST_CHANNEL_ROBOTO_INTRODUCE_MSG.getValue()) goto L274;
        if (r0 != IMSecType.IST_TEAM_UP_CODE.getValue()) goto L252;
        return R.f(r7, r8);
    L252:
        if (r0 != IMSecType.IST_GAME_RANK.getValue()) goto L256;
        return S.f(r7, r8);
    L256:
        if (r0 != IMSecType.IST_LACK_USER_INFO.getValue()) goto L260;
        return X.f(r7, r8);
    L260:
        if (r0 != IMSecType.IST_CHANNEL_IM_REPLY.getValue()) goto L264;
        return Y.f(r7, r8);
    L264:
        if (r0 != IMSecType.IST_REPLY_GUIDE.getValue()) goto L268;
        return Z.f(r7, r8);
    L268:
        if (r0 == IMSecType.IST_FM_GROWUP_MSG.getValue()) goto L270;
        com.yy.base.logger.m.d("MsgItemFactory", "not support msg!!!msgId:%s, msgFlags:%d, sender:%d", new Object[]{r7, Long.valueOf(r8.getFlags()), Long.valueOf(r8.getFrom())});
        SysTextMsg r13 = i.j(r7, r8);
        r13.setValid(true);
        r13.setSysMsg(com.yy.base.utils.x0.k(R.string.tips_not_support_msg));
        r13.setSessionTips(com.yy.base.utils.x0.k(R.string.title_session_nosupport_msg));
        r13.setUnSupport(true);
        return r13;
    L270:
        return a0.f(r7, r8);
    L274:
        return V.f(r7, r8);
    L276:
        return E.f(r7, r8);
    L278:
        return v.k(r7, r8);
    L280:
        return i.j(r7, r8);
    L282:
        return i.j(r7, r8);
    L284:
        return l.f(r7, r8);
    L286:
        return k.g(r7, r8);
    L288:
        if (com.yy.hiyo.channel.component.textgroup.a.a(r8.getFlags(), 1) == false) goto L294;
        if (r0 == IMSecType.IST_SET_BULLETIN.getValue()) goto L294;
        return i.j(r7, r8);
    L294:
        if (r0 != IMSecType.IST_TEXT.getValue()) goto L300;
        if (com.yy.hiyo.channel.component.textgroup.a.b(r8, IMSecType.IST_IMAGE.getValue()) == false) goto L300;
        TextImageMsg r1 = new TextImageMsg(r8);
        r1.setTextMsg(b.g(r7, r8));
        r1.setImageMsg(c.f(r7, r8));
        r1.setDataChange(new Object());
        return r1;
    L300:
        return b.g(r7, r8);
    L8:
        return h.f(r7, r8);
    }

    public static PureTextMsg F(String r1, CharSequence r2, int r3, long r4) {
        PureTextMsg r0 = new PureTextMsg();
        r0.setMsgTextUnbind(r2);
        b(r1, r3, r0, r4);
        ArrayList r5 = new ArrayList();
        MsgSection r6 = new MsgSection();
        r6.setType(IMSecType.IST_TEXT.getValue());
        if (r2 != null) goto L5;
        String r7 = "";
    L6:
        r6.setContent(r7);
        r5.add(r6);
        r0.setSections(r5);
        return r0;
    L5:
        r7 = r2.toString();
        goto L6
    }

    public static SpeakGuideMsg G(String r1, long r2, int r4) {
        SpeakGuideMsg r0 = new SpeakGuideMsg();
        b(r1, r4, r0, r2);
        return r0;
    }

    public static SysTextMsg H(Spannable r5, boolean r6, int r7) {
        SysTextMsg r0 = new SysTextMsg();
        b("", 1, r0, 0);
        r0.setFlags(1);
        ArrayList r1 = new ArrayList();
        MsgSection r2 = new MsgSection();
        r2.setType(r7);
        r2.setContent(r5.toString());
        r1.add(r2);
        r0.setSections(r1);
        r0.setSysMsg(r5);
        r0.setAtMeMsg(r6);
        return r0;
    }

    public static SysTextMsg I(CharSequence r1, int r2) {
        return H(new SpannableString(r1), false, r2);
    }

    public static SysTextMsg J(String r2) {
        return H(new SpannableString(r2), false, IMSecType.IST_TEXT.getValue());
    }

    public static VideoMsg K(String r2, int r3, String r4, String r5, String r6, int r7, int r8, long r9) {
        VideoMsg r0 = new VideoMsg();
        a(r2, r3, r0);
        MsgSection r10 = new MsgSection();
        r10.setType(IMSecType.IST_VIDEO.getValue());
        JSONObject r11 = com.yy.base.utils.json.a.e();
        r11.put("width", r7);     // Catch: JSONException -> L5
        r11.put("height", r8);     // Catch: JSONException -> L5
        r11.put("duration", r9);     // Catch: JSONException -> L5
        r11.put("coverUrl", r6);     // Catch: JSONException -> L5
        r10.setExtention(r11.toString());     // Catch: JSONException -> L5
    L7:
        r0.setWidth(r7);
        r0.setHeight(r8);
        r0.setLocalPath(r4);
        r0.setLocalCoverPath(r5);
        r0.setCoverUrl(r6);
        r0.setDuration(r9);
        ArrayList r12 = new ArrayList();
        r12.add(r10);
        r0.setSections(r12);
        return r0;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    public static PureTextMsg L(String r3, int r4) {
        if (ChannelDefine.a(r4) == false) goto L5;
        int r0 = -1;
    L7:
        if (r4 != 400) goto L10;
        CharSequence r5 = l9.b.d(r0);
    L13:
        PureTextMsg r6 = F(r3, r5, 0, 0);
        r6.setMsgState(1);
        return r6;
    L10:
        if (ChannelDefine.a(r4) == false) goto L12;
        r5 = l9.b.b(r0);
        goto L13
    L12:
        r5 = l9.b.a(r0);
        goto L13
    L5:
        r0 = com.yy.base.utils.x0.b(R.color.color_fed77a);
        goto L7
    }

    public static PacketMsg M(String r1, com.yy.hiyo.wallet.base.revenue.redpacket.room.c r2, long r3, int r5) {
        PacketMsg r0 = new PacketMsg();
        b(r1, r5, r0, r3);
        r0.setPacketMsg(r2);
        return r0;
    }

    public static RequestPermissionMsg N(String r3, int r4, String r5) {
        RequestPermissionMsg r0 = new RequestPermissionMsg(r4);
        r0.setMyNick(r5);
        r0.setAtMeMsg(true);
        b(r3, -1, r0, 0);
        return r0;
    }

    public static ReplyGuideMsg O(String r3, String r4, int r5) {
        ReplyGuideMsg r0 = new ReplyGuideMsg(r3);
        b(r4, r5, r0, 0);
        ArrayList r6 = new ArrayList();
        MsgSection r7 = new MsgSection();
        r7.setType(IMSecType.IST_REPLY_GUIDE.getValue());
        r7.setContent(r3);
        r6.add(r7);
        r0.setSections(r6);
        return r0;
    }

    public static ReplyTextMsg P(BaseImMsg r13, String r14, int r15, String r16, @Nullable String r17, long r18) {
        String r1 = r16;
        String r10 = com.yy.hiyo.channel.cbase.publicscreen.d.a.a(r13);
        String r7 = r13.getMsgId();
        long r8 = r13.getTs() * 1000;
        String r2 = r13.getMsgId();
        long r11 = r13.getTs() * 1000;
        if ((r13 instanceof ReplyTextMsg) == false) goto L5;
        ReplyTextMsg r0 = (ReplyTextMsg) r13;
        String r3 = r0.getRootId();
        long r5 = r0.getRootTs();
        String r4 = r3;
    L6:
        ReplyTextMsg r6 = new ReplyTextMsg(r4, r5, r7, r8, r10);
        r6.setMsgTextUnbind(r1);
        b(r14, r15, r6, com.yy.appbase.account.b.n());
        ArrayList r9 = new ArrayList();
        MsgSection r12 = new MsgSection();
        r12.setType(IMSecType.IST_CHANNEL_IM_REPLY.getValue());
        r12.setContent(r6.quoteToJson());
        r9.add(r12);
        String r19 = "";
        if (p1.G(r17) == true) goto L9;
    L11:
        MsgSection r20 = new MsgSection();
        r20.setType(IMSecType.IST_TEXT.getValue());
        if (r1 == null) goto L15;
        r19 = r1;
    L15:
        r20.setContent(r19);
        r9.add(r20);
        r6.setSections(r9);
        com.yy.hiyo.component.publicscreen.transform.k0.i(r6);
        return r6;
    L9:
        if (r18 <= 0) goto L11;
        r1 = r1.replace("@" + r17, "");
        r9.add(com.yy.hiyo.component.publicscreen.msg.d.a(r17, r18));
        goto L11
    L5:
        r4 = r2;
        r5 = r11;
        goto L6
    }

    public static BaseImMsg Q(String r1, long r2, RoomMsgStyleBody r4) {
        RevenueBodyMsg r0 = new RevenueBodyMsg(r4);
        b(r1, 1, r0, r2);
        return r0;
    }

    public static BaseImMsg R(String r1, long r2, RoomMsgStyleBottom r4) {
        RevenueBottomBtnMsg r0 = new RevenueBottomBtnMsg(r4);
        b(r1, 1, r0, r2);
        return r0;
    }

    public static RoomGameMatchMsg S(String r3, long r4, String r6, String r7) {
        RoomGameMatchMsg r0 = new RoomGameMatchMsg();
        b("", 1, r0, r4);
        r0.setNick(r3);
        r0.setAvatarUrl(r6);
        r0.setShowTips(r7);
        return r0;
    }

    public static BaseImMsg T(String r17, int r18, int r19, String r20, String r21, String r22, String r23, String r24, String r25, String r26, boolean r27, int r28, String r29, boolean r30, String r31, String r32) {
        ShareBbsCardMsg r15 = new ShareBbsCardMsg();
        a(r17, r18, r15);
        MsgSection r13 = new MsgSection();
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("share_ui_type", "share_ui_bbs");     // Catch: JSONException -> L5
        r13.setExtention(r0.toString());     // Catch: JSONException -> L5
    L7:
        r13.setType(s0(r28));
        z0(r19, r20, r21, r22, r23, r24, r25, r26, r27, r29, r15, r13, r31, r32);
        r15.setRole(r18);
        r15.setSource(r19);
        r15.setType(r20);
        r15.setId(r21);
        r15.setTitle(r22);
        r15.setSubTitle(r23);
        r15.setContent(r24);
        r15.setJumpUrl(r25);
        r15.setImgUrl(r26);
        r15.setShowCircleIcon(r27);
        r15.setSmallImageUrl(r29);
        return r15;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    public static BaseImMsg U(String r15, int r16, int r17, String r18, String r19, String r20, String r21, String r22, String r23, String r24, boolean r25, String r26, int r27) {
        ShareBigCardMsg r14 = new ShareBigCardMsg();
        a(r15, r16, r14);
        MsgSection r13 = new MsgSection();
        r13.setType(s0(r27));
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("share_ui_type", "share_ui_type_big");     // Catch: JSONException -> L5
        r13.setExtention(r0.toString());     // Catch: JSONException -> L5
    L7:
        A0(r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r14, r13);
        r14.setRole(r16);
        r14.setSource(r17);
        r14.setType(r18);
        r14.setId(r19);
        r14.setTitle(r20);
        r14.setSubTitle(r21);
        r14.setContent(r22);
        r14.setJumpUrl(r23);
        r14.setImgUrl(r24);
        r14.setShowBtn(r25);
        r14.setButtonText(r26);
        return r14;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    public static ShareChannelMsg V(String r4, com.yy.hiyo.channel.base.bean.p1 r5, int r6) {
        ShareChannelMsg r0 = new ShareChannelMsg();
        a(r4, r6, r0);
        ArrayList r7 = new ArrayList();
        r0.setChannelId(r5.w());
        r0.getJoinChannelState().setCid(r5.w());
        MsgSection r8 = new MsgSection();
        com.google.gson.m r1 = new com.google.gson.m();
        r1.o("channel_id", r5.w());
        r8.setContent(r1.toString());
        com.google.gson.m r2 = new com.google.gson.m();
        r2.o("share_ui_type", "share_ui_channel");
        r8.setExtention(r2.toString());
        r7.add(r8);
        r0.setSections(r7);
        r8.setType(s0(r5.f()));
        return r0;
    }

    public static ShareFamilyMsg W(String r4, q1 r5, int r6) {
        ShareFamilyMsg r0 = new ShareFamilyMsg();
        r0.setChannelId(r5.w());
        a(r4, r6, r0);
        ArrayList r7 = new ArrayList();
        MsgSection r8 = new MsgSection();
        com.google.gson.m r1 = new com.google.gson.m();
        r1.o("channel_id", r5.w());
        r8.setContent(r1.toString());
        com.google.gson.m r2 = new com.google.gson.m();
        r2.o("share_ui_type", "share_ui_family");
        r8.setExtention(r2.toString());
        r7.add(r8);
        r0.setSections(r7);
        r8.setType(s0(r5.f()));
        return r0;
    }

    public static ShareGuideMsg X(String r3, int r4, long r5) {
        ShareGuideMsg r0 = new ShareGuideMsg("");
        ArrayList r1 = new ArrayList(1);
        b(r3, r4, r0, r5);
        MsgSection r6 = new MsgSection();
        r6.setType(IMSecType.IST_TEXT.getValue());
        r1.add(r6);
        r1.add(r6);
        r0.setSections(r1);
        return r0;
    }

    public static ImageMsg Y(String r5, int r6, String r7, ImageMsg.a r8, int r9) {
        ImageMsg r0 = new ImageMsg();
        a(r5, r6, r0);
        MsgSection r10 = new MsgSection();
        r10.setType(s0(r9));
        r10.setContent(r7);
        JSONObject r11 = com.yy.base.utils.json.a.e();
        r11.put("shareImage", true);     // Catch: Exception -> L7
        r11.put("share_ui_type", "share_ui_pure_image");     // Catch: Exception -> L7
        if (r8 == null) goto L9;
        r11.put("width", r8.a);     // Catch: Exception -> L7
        r11.put("height", r8.b);     // Catch: Exception -> L7
    L9:
        r10.setExtention(r11.toString());
        ArrayList r12 = new ArrayList(1);
        r12.add(r10);
        r0.setSections(r12);
        if (r8 == null) goto L12;
        r0.setWidth(r8.a);
        r0.setHigh(r8.b);
        r0.setScale(q0(r8.a, r8.b));
    L12:
        r0.setShareImage(true);
        r0.setLocalPath(r7);
        return r0;
    L7:
        e = move-exception;
        com.yy.base.logger.m.c("MsgItemFactory", "parse share image json error: %s", e, new Object[0]);
        goto L9
    }

    public static ShareLinkMsg Z(String r1, int r2, ShareLinkBean r3) {
        ShareLinkMsg r0 = new ShareLinkMsg(r3);
        a(r1, r2, r0);
        ArrayList r4 = new ArrayList();
        MsgSection r5 = new MsgSection();
        r5.setContent(com.yy.base.utils.json.a.o(r3));
        r5.setType(IMSecType.IST_CHANNEL_YOUTU_SHARE.getValue());
        r4.add(r5);
        r0.setSections(r4);
        return r0;
    }

    private static void a(String r2, int r3, BaseImMsg r4) {
        b(r2, r3, r4, com.yy.appbase.account.b.n());
    }

    public static BaseImMsg a0(String r15, int r16, int r17, String r18, String r19, String r20, String r21, String r22, String r23, String r24, boolean r25, int r26, String r27, boolean r28) {
        ShareSmallCardMsg r14 = new ShareSmallCardMsg();
        a(r15, r16, r14);
        MsgSection r13 = new MsgSection();
        JSONObject r0 = com.yy.base.utils.json.a.e();
        if (r28 == true) goto L14;
        String r3 = "share_ui_type_small";
    L5:
        r0.put("share_ui_type", r3);     // Catch: JSONException -> L6
        r13.setExtention(r0.toString());     // Catch: JSONException -> L6
    L12:
        r13.setType(s0(r26));
        B0(r17, r18, r19, r20, r21, r22, r23, r24, r25, r27, r14, r13);
        r14.setRole(r16);
        r14.setSource(r17);
        r14.setType(r18);
        r14.setId(r19);
        r14.setTitle(r20);
        r14.setSubTitle(r21);
        r14.setContent(r22);
        r14.setJumpUrl(r23);
        r14.setImgUrl(r24);
        r14.setShowCircleIcon(r25);
        r14.setSmallImageUrl(r27);
        return r14;
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L12
    L14:
        com.yy.base.logger.m.l("MsgItemFactory", "SHARE_UI_TYPE_SMALL_MULTI_VIDEO", new Object[0]);     // Catch: JSONException -> L6
        r3 = "share_ui_type_small_multi_video";
        goto L5
    }

    public static void b(String r4, int r5, BaseImMsg r6, long r7) {
        r6.setTs(r0() / 1000);
        r6.setCid(r4);
        r6.setRoleUnbind(r5);
        r6.setFrom(r7);
        r6.setSeqid(r6.getSeqid());
        UserInfoKS r8 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r7);
        if (r8 == null) goto L6;
        r6.setSex(r8.sex);
        r6.setNick(r8.nick);
        r6.setAvatarUrl(r8.avatar);
    L6:
        if (d1.g("key_high_frequency_request ", true) == true) goto L8;
        v0(r6);
        w0(r6);
    L8:
        String r9 = o0();
        r6.setCseq(r9);
        r6.setMsgId(r9);
    }

    public static PureTextMsg b0(String r3, CharSequence r4, int r5, int r6) {
        PureTextMsg r0 = new PureTextMsg();
        r0.setMsgText(r4);
        a(r3, r5, r0);
        ArrayList r7 = new ArrayList(1);
        MsgSection r8 = new MsgSection();
        r8.setType(s0(r6));
        r8.setContent(r4.toString());
        JSONObject r9 = com.yy.base.utils.json.a.e();
        r9.put("share_ui_type", "share_ui_pure_text");     // Catch: Exception -> L5
        r8.setExtention(r9.toString());     // Catch: Exception -> L5
    L7:
        r7.add(r8);
        r0.setSections(r7);
        return r0;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("MsgItemFactory", "gen share text error: %s", e, new Object[0]);
        goto L7
    }

    public static AvatarContentMsg c(CharSequence r5) {
        AvatarContentMsg r0 = new AvatarContentMsg();
        b("", 1, r0, 0);
        r0.setDefaultIconRes(R.drawable.icon_turntable_item);
        r0.setDefaultBg(R.drawable.shape_turntable_item);
        r0.setCharSequence(r5);
        return r0;
    }

    public static ShareTipMsg c0(String r3, String r4, int r5, long r6) {
        ShareTipMsg r0 = new ShareTipMsg(r3);
        ArrayList r1 = new ArrayList(1);
        b(r4, r5, r0, r6);
        MsgSection r7 = new MsgSection();
        r7.setType(IMSecType.IST_TEXT.getValue());
        r7.setContent(r3);
        r1.add(r7);
        r0.setSections(r1);
        return r0;
    }

    public static BigFaceMsg d(String r4, long r5, int r7, FaceDbBean r8, boolean r9, Bitmap r10, String r11) {
        BigFaceMsg r0 = new BigFaceMsg();
        r0.showAnimate = r9;
        b(r4, r7, r0, r5);
        r0.setFaceId(r8.getFaceId());
        MsgSection r6 = new MsgSection();
        r6.setType(IMSecType.IST_RAND_EMOJI.getValue());
        List<FaceDbBean.a> r12 = r8.getRandoms();
        JSONObject r13 = com.yy.base.utils.json.a.e();
        r13.put("faceId", r8.getFaceId());     // Catch: JSONException -> L11
        if (com.yy.base.utils.r.f(r12) == true) goto L13;
        JSONArray r14 = new JSONArray();     // Catch: JSONException -> L11
        Iterator<FaceDbBean.a> r15 = r12.iterator();     // Catch: JSONException -> L11
    L7:
        if (r15.hasNext() == false) goto L9;
        FaceDbBean.a r16 = r15.next();     // Catch: JSONException -> L11
        JSONObject r1 = com.yy.base.utils.json.a.e();     // Catch: JSONException -> L11
        r1.put("key", r16.a);     // Catch: JSONException -> L11
        r1.put("lowerbound", r16.b);     // Catch: JSONException -> L11
        r1.put("upperbound", r16.c);     // Catch: JSONException -> L11
        r14.put(r1);     // Catch: JSONException -> L11
        goto L7
    L9:
        r13.put("randoms", r14);     // Catch: JSONException -> L11
    L13:
        r6.setContent(r13.toString());
        r0.getSections().add(r6);
        r0.setFaceDbBean(r8);
        f5.u0(r0.getCseq(), r10, r11);
        return r0;
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L13
    }

    public static SwitchLBSMsg d0(String r3, String r4) {
        SwitchLBSMsg r0 = new SwitchLBSMsg();
        r0.setMyNick(r4);
        r0.setAtMeMsg(true);
        b(r3, -1, r0, 0);
        return r0;
    }

    public static CpMsg e(String r1, String r2, long r3, int r5, String r6, String r7, String r8) {
        CpMsg r0 = new CpMsg();
        r0.setJumpUrl(r8);
        r0.setContent(r2);
        r0.setLeftAvatar(r6);
        r0.setRightAvatar(r7);
        b(r1, r5, r0, r3);
        return r0;
    }

    public static SysTextMsg e0(String r1, String r2) {
        return f0(r1, r2, com.yy.base.utils.x0.k(R.string.hago_app_name));
    }

    public static ChallengeStateMsg f(String r2, int r3, long r4, String r6, int r7, String r8) {
        ChallengeStateMsg r0 = new ChallengeStateMsg();
        a(r2, r3, r0);
        MsgSection r5 = new MsgSection();
        r5.setType(IMSecType.IST_CLG_STATECHANGE.getValue());
        JSONObject r9 = com.yy.base.utils.json.a.e();
        r9.put("team_id", r6);     // Catch: JSONException -> L5
        r9.put("c_state", r7);     // Catch: JSONException -> L5
        r9.put("c_uid", r4);     // Catch: JSONException -> L5
        r9.put("card_id", r8);     // Catch: JSONException -> L5
        r5.setContent(r9.toString());     // Catch: JSONException -> L5
    L7:
        ArrayList r10 = new ArrayList();
        r10.add(r5);
        r0.setSections(r10);
        return r0;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    public static SysTextMsg f0(String r3, String r4, String r5) {
        SysTextMsg r0 = new SysTextMsg();
        r0.setSysMsg(r4);
        a(r3, -1, r0);
        r0.setFlags(1);
        r0.setMsgState(1);
        ArrayList r6 = new ArrayList();
        MsgSection r1 = new MsgSection();
        r1.setType(IMSecType.IST_TEXT.getValue());
        r1.setContent(r4);
        r6.add(r1);
        r0.setSections(r6);
        r0.setSystemName(r5);
        return r0;
    }

    public static PlanTicketMsg g(String r8, String r9, int r10) {
        PlanTicketMsg r0 = new PlanTicketMsg();
        a(r8, r10, r0);
        ArrayList r11 = new ArrayList();
        MsgSection r12 = new MsgSection();
        TicketContent r7 = new TicketContent(r9, com.yy.appbase.account.b.n(), System.currentTimeMillis());
        r12.setContent(com.yy.base.utils.json.a.o(r7));
        r12.setType(IMSecType.IST_ENTER_CHANNEL.getValue());
        r11.add(r12);
        r0.setSections(r11);
        r0.setContent(r7);
        return r0;
    }

    public static TeamUpFriendsMsg g0(String r1, int r2, long r3, TeamUpGameFriendsBean r5) {
        TeamUpFriendsMsg r0 = new TeamUpFriendsMsg(r5);
        b(r1, r2, r0, r3);
        MsgSection r4 = new MsgSection();
        r4.setType(IMSecType.IST_CHANNEL_TEAM_UP_GAME_FOLLOW.getValue());
        r4.setContent(com.yy.base.utils.json.a.o(r5));
        if (r5 != null) goto L5;
    L9:
        String r6 = "false";
    L10:
        r4.setExtention(r6);
        ArrayList r7 = new ArrayList();
        r7.add(r4);
        r0.setSections(r7);
        return r0;
    L5:
        if (r5.getList() == null) goto L9;
        if (r5.getList().size() <= 1) goto L9;
        r6 = "true";
        goto L10
    }

    public static EnterRoomMsg h(String r4, long r5, String r7, boolean r8, int r9, boolean r10, String r11, boolean r12, int r13, NotifyDataDefine.JoinNotify r14) {
        EnterRoomMsg r0 = new EnterRoomMsg();
        String r1 = "";
        b("", 1, r0, r5);
        if (p1.G(r4) == false) goto L5;
        r4 = r4.replace("\n", "");
    L5:
        if (r4 == null) goto L8;
        r1 = r4;
    L8:
        r0.setNick(r1);
        r0.setUid(r5);
        r0.setIconUrl(r7);
        r0.setBBSEntry(r8);
        r0.setSource(r9);
        r0.setNobleEntry(r10);
        r0.setNobleIcon(r11);
        r0.setOwner(r12);
        r0.setUpgradeLabelId(r14.labelId);
        r0.vipCard = r14.cards;
        if (r13 != ComerFlag.CF_FIRST_RECHARGE.getValue()) goto L12;
        r0.setFirstCharge(true);
    L12:
        if (r14.newUserType != 1) goto L14;
        r0.setIsNewComer(true);
    L14:
        return r0;
    }

    public static TeamUpGameCardMsg h0(String r1, int r2, long r3, TeamUpGameInfoBean r5) {
        TeamUpGameCardMsg r0 = new TeamUpGameCardMsg(r5);
        b(r1, r2, r0, r3);
        MsgSection r4 = new MsgSection();
        r4.setType(IMSecType.IST_CHANNEL_TEAMUP_GAME_CARD.getValue());
        r4.setContent(com.yy.base.utils.json.a.o(r5));
        ArrayList r6 = new ArrayList();
        r6.add(r4);
        r0.setSections(r6);
        return r0;
    }

    public static FamilyLuckBagMsg i(long r3, long r5, String r7, boolean r8) {
        FamilyLuckBagMsg r0 = new FamilyLuckBagMsg();
        b("", 1, r0, r3);
        r0.setCount(r5);
        r0.setPrizeName(r7);
        r0.buildContent(r8);
        return r0;
    }

    public static JoinTeamUpMsg i0(String r1, int r2, long r3, TeamUpInfoBean r5) {
        JoinTeamUpMsg r0 = new JoinTeamUpMsg(r5);
        b(r1, r2, r0, r3);
        MsgSection r4 = new MsgSection();
        r4.setType(IMSecType.IST_CHANNEL_TEAMUP_START_GAME_MSG.getValue());
        r4.setContent(com.yy.base.utils.json.a.o(r5));
        ArrayList r6 = new ArrayList();
        r6.add(r4);
        r0.setSections(r6);
        return r0;
    }

    public static FansClubCommonMsg j(String r1, String r2, String r3, String r4) {
        return new FansClubCommonMsg(r1, r2, r3, r4);
    }

    public static TeamUpRoomMsg j0(@NonNull String r1) {
        return new TeamUpRoomMsg(r1);
    }

    public static FollowBackMsg k(long r1, int r3) {
        return new FollowBackMsg(r1, r3);
    }

    @NotNull
    public static BaseImMsg k0(@Nullable String r2, @Nullable String r3, @NotNull String r4, int r5) {
        TeamUpCodeMsg r0 = new TeamUpCodeMsg();
        r0.setBean(new com.yy.hiyo.component.publicscreen.msg.g(r4, r3));
        b(r2, r5, r0, com.yy.appbase.account.b.n());
        MsgSection r6 = new MsgSection();
        r6.setType(IMSecType.IST_TEAM_UP_CODE.getValue());
        r6.setContent(com.yy.base.utils.json.a.o(r0.getBean()));
        ArrayList r7 = new ArrayList();
        r7.add(r6);
        r0.setSections(r7);
        return r0;
    }

    public static FollowGuideMsg l(String r3, long r4, long r6, String r8, String r9, int r10) {
        FollowGuideMsg r0 = new FollowGuideMsg();
        b("", 1, r0, r6);
        r0.setFollowUid(Long.valueOf(r6));
        r0.setFollowName(r8);
        r0.setContentType(Long.valueOf(r4));
        r0.setChanneldId(r3);
        r0.setFollowAvater(r9);
        r0.setFollowSex(Integer.valueOf(r10));
        return r0;
    }

    public static SysTextMsg l0(String r2) {
        SysTextMsg r3 = e0(r2, "");
        r3.getSections().get(0).setType(IMSecType.IST_NOT_COMPACT_PLUGIN.getValue());
        return r3;
    }

    public static FollowUserMsg m(String r1, CharSequence r2, long r3, int r5, boolean r6) {
        FollowUserMsg r0 = new FollowUserMsg();
        b(r1, r5, r0, r3);
        r0.setFollowUid(Long.valueOf(r3));
        r0.setContent(r2);
        r0.setGiftGuide(r6);
        return r0;
    }

    public static VoiceMsg m0(String r2, String r3, long r4, int r6) {
        VoiceMsg r0 = new VoiceMsg();
        r0.setVoiceInfo(new VoiceChatInfo(r3, r4));
        a(r2, r6, r0);
        MsgSection r5 = new MsgSection();
        r5.setType(IMSecType.IST_AUDIO.getValue());
        r5.setContent(r3);
        r5.setExtention(com.yy.appbase.data.f.e().f("duration", Long.valueOf(r4)).a());
        ArrayList r7 = new ArrayList();
        r7.add(r5);
        r0.setSections(r7);
        return r0;
    }

    public static FollowThanksMsg n(long r3) {
        FollowThanksMsg r0 = new FollowThanksMsg();
        r0.setFollowUid(r3);
        r0.setTs(r0() / 1000);
        return r0;
    }

    public static com.yy.hiyo.component.publicscreen.holder.d n0(ViewGroup r7, int r8, int r9, boolean r10) {
        if (r8 == 0) goto L678;
        if (r8 == 100) goto L678;
        int r0 = R.layout.layout_c_sys_text_msg_basic_channel;
        boolean r2 = true;
        boolean r3 = false;
        if (r8 != 1) goto L9;
    L671:
        LayoutInflater r11 = LayoutInflater.from(r7.getContext());
        if (r9 == 1) goto L676;
        r0 = R.layout.layout_c_sys_text_msg_channel;
    L676:
        return new d7(r11.inflate(r0, r7, false));
    L9:
        if (r8 == 1000) goto L671;
        int r5 = R.layout.layout_c_text_msg;
        if (r8 != 2) goto L14;
    L666:
        LayoutInflater r1 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L670;
        r5 = R.layout.layout_c_text_self_msg;
    L670:
        return new a5(r1.inflate(r5, r7, false), true, r8);
    L14:
        if (r8 == 23) goto L666;
        if (r8 == 11) goto L666;
        if (r8 != 3) goto L21;
    L661:
        LayoutInflater r4 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L665;
        r5 = R.layout.layout_c_text_basic_msg;
    L665:
        return new a5(r4.inflate(r5, r7, false), false, r8);
    L21:
        if (r8 == 16) goto L661;
        int r6 = R.layout.layout_c_img_msg;
        if (r8 != 4) goto L31;
        LayoutInflater r12 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L29;
        r6 = R.layout.layout_c_img_self_msg;
    L29:
        return new l3(r12.inflate(r6, r7, false), true);
    L31:
        if (r8 != 5) goto L38;
        LayoutInflater r13 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L36;
        r6 = R.layout.layout_c_img_basic_msg;
    L36:
        return new l3(r13.inflate(r6, r7, false), false);
    L38:
        if (r8 != 57) goto L42;
        return new z7(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_c_txt_img_basic_msg, r7, false), false);
    L42:
        if (r8 != 6) goto L44;
    L650:
        LayoutInflater r14 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L654;
        if (r8 != 6) goto L654;
        int r15 = R.layout.layout_c_game_invite_self;
    L655:
        View r16 = r14.inflate(r15, r7, false);
        if (r8 == 6) goto L660;
        r2 = false;
    L660:
        return new h3(r16, r2);
    L654:
        r15 = R.layout.layout_c_game_invite;
        goto L655
    L44:
        if (r8 == 7) goto L650;
        if (r8 != 1001) goto L55;
        LayoutInflater r17 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L51;
        int r18 = R.layout.layout_c_group_first_guide_basic_channel;
    L53:
        return new com.yy.hiyo.component.publicscreen.holder.q1(r17.inflate(r18, r7, false));
    L51:
        r18 = R.layout.layout_c_group_first_guide_channel;
        goto L53
    L55:
        if (r8 == 13) goto L57;
        int r19 = R.layout.layout_random_emoji_msg;
        if (r8 != 22) goto L66;
        LayoutInflater r110 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L64;
        r19 = R.layout.layout_random_emoji_self_msg;
    L64:
        return new f5(r110.inflate(r19, r7, false), true);
    L66:
        if (r8 != 14) goto L77;
        LayoutInflater r20 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L70;
        r19 = R.layout.layout_random_emoji_basic_msg;
    L70:
        View r21 = r20.inflate(r19, r7, false);
        if (r8 == 22) goto L75;
        r2 = false;
    L75:
        return new f5(r21, r2);
    L77:
        if (r8 != 15) goto L84;
        if (r9 != 1) goto L82;
        return new com.yy.hiyo.component.publicscreen.holder.u(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_enter_basic_group_msg, r7, false));
    L82:
        return new com.yy.hiyo.component.publicscreen.holder.y0(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_enter_room_msg, r7, false));
    L84:
        if (r8 != 17) goto L92;
        LayoutInflater r111 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L88;
        int r22 = R.layout.layout_join_chanel_invite_basic_msg;
    L90:
        return new s3(r111.inflate(r22, r7, false));
    L88:
        r22 = R.layout.layout_join_chanel_invite_msg;
        goto L90
    L92:
        if (r8 != 9) goto L96;
        return new y2(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_grap_packet_msg, r7, false));
    L96:
        if (r8 != 10) goto L100;
        return new n4(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_packet_msg, r7, false));
    L100:
        if (r8 != 1047) goto L104;
        return new com.yy.hiyo.component.publicscreen.holder.p0(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_cp_msg, r7, false));
    L104:
        if (r8 != 8) goto L111;
        if (r9 != 14) goto L109;
        return new b5(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_radio_follow_msg, r7, false));
    L109:
        return new y1(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_radio_follow_msg, r7, false));
    L111:
        if (r8 != 1002) goto L115;
        return new a2(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_channel_mora_accept_item, r7, false));
    L115:
        if (r8 != 18) goto L119;
        return new com.yy.hiyo.component.publicscreen.holder.q(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_avatar_text_msg, r7, false));
    L119:
        if (r8 != 19) goto L123;
        return new v2(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_grap_packet_msg, r7, false));
    L123:
        if (r8 != 20) goto L131;
        LayoutInflater r112 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L127;
        int r23 = R.layout.layout_join_topic_basic_msg;
    L129:
        return new a8(r112.inflate(r23, r7, false));
    L127:
        r23 = R.layout.layout_join_topic_msg;
        goto L129
    L131:
        if (r8 != 12) goto L135;
        return new h5(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_recommend_song_msg, r7, false));
    L135:
        if (r8 != 21) goto L143;
        LayoutInflater r113 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L139;
        int r24 = R.layout.layout_request_permission_basic_msg;
    L141:
        return new p5(r113.inflate(r24, r7, false));
    L139:
        r24 = R.layout.layout_request_permission_msg;
        goto L141
    L143:
        if (r8 != 24) goto L147;
        return new g8(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_channel_voice_chat_self, r7, false), true);
    L147:
        if (r8 != 25) goto L151;
        return new f8(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_channel_voice_chat, r7, false), false);
    L151:
        if (r8 != 26) goto L153;
    L644:
        LayoutInflater r114 = LayoutInflater.from(r7.getContext());
        if (r8 != 26) goto L647;
        int r25 = R.layout.layout_c_outside_game_self_invite;
    L649:
        return new g3(r114.inflate(r25, r7, false), true);
    L647:
        r25 = R.layout.layout_c_outside_game_invite;
        goto L649
    L153:
        if (r8 == 34) goto L644;
        if (r8 == 1004) goto L158;
        int r26 = R.layout.layout_game_lobby_match_msg;
        if (r8 != 31) goto L162;
    L639:
        LayoutInflater r115 = LayoutInflater.from(r7.getContext());
        if (r8 != 31) goto L643;
        r26 = R.layout.layout_game_lobby_match_msg_self;
    L643:
        return new h2(r115.inflate(r26, r7, false), true);
    L162:
        if (r8 == 32) goto L639;
        if (r8 != 29) goto L167;
    L630:
        int r27 = R.layout.layout_challenge_card;
        if (r8 != 29) goto L633;
        r27 = R.layout.layout_challenge_self_card;
    L633:
        View r28 = LayoutInflater.from(r7.getContext()).inflate(r27, r7, false);
        if (r8 == 29) goto L638;
        r2 = false;
    L638:
        return new ChallengeGameHolder(r28, r2);
    L167:
        if (r8 == 30) goto L630;
        if (r8 != 28) goto L174;
        return new com.yy.hiyo.component.publicscreen.holder.z(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_challenge_rank_item, r7, false));
    L174:
        if (r8 == 27) goto L621;
        if (r8 == 33) goto L621;
        if (r8 != 35) goto L182;
        return new j2(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_game_lobby_match_msg, r7, false), false);
    L182:
        if (r8 != 36) goto L187;
        if (r9 != 1) goto L187;
        return new com.yy.hiyo.component.publicscreen.holder.n0(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_convert_text_to_common_card_msg, r7, false), false);
    L187:
        if (r8 != 37) goto L192;
        if (r9 != 1) goto L192;
        return new com.yy.hiyo.component.publicscreen.holder.n0(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_convert_text_to_common_card_msg_self, r7, false), true);
    L192:
        if (r8 != 38) goto L196;
        return new SpeakGuideHolder(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_speak_guide_msg, r7, false), false);
    L196:
        if (r8 != 1005) goto L200;
        return new c8(com.yy.hiyo.component.publicscreen.databinding.a.c(LayoutInflater.from(r7.getContext()), r7, false));
    L200:
        if (r8 != 1006) goto L204;
        return new com.yy.hiyo.component.publicscreen.holder.v(u0(r7, R.layout.channel_msg_item_billboard));
    L204:
        if (r8 == 39) goto L206;
        if (r8 == 40) goto L206;
    L214:
        if (r8 != 41) goto L218;
        return new b3(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_item_group_greet_emoji, r7, false), true);
    L218:
        if (r8 != 47) goto L222;
        return new i6(u0(r7, R.layout.share_channel_msg), false);
    L222:
        if (r8 != 63) goto L226;
        return new k6(com.yy.hiyo.component.publicscreen.databinding.l.c(LayoutInflater.from(r7.getContext()), r7, false));
    L226:
        if (r8 != 42) goto L234;
        LayoutInflater r116 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L230;
        int r29 = R.layout.layout_switch_lbs_basic_msg;
    L232:
        return new c7(r116.inflate(r29, r7, false));
    L230:
        r29 = R.layout.layout_switch_lbs_msg;
        goto L232
    L234:
        if (r8 != 1007) goto L238;
        return new JoinInviteViewHolder(com.yy.hiyo.component.publicscreen.databinding.d.c(LayoutInflater.from(r7.getContext()), r7, false));
    L238:
        if (r8 != 1008) goto L242;
        return new FollowThanksHolder(com.yy.hiyo.component.publicscreen.databinding.i.c(LayoutInflater.from(r7.getContext()), r7, false));
    L242:
        if (r8 == 43) goto L612;
        if (r8 == 45) goto L612;
        if (r8 == 44) goto L602;
        if (r8 == 46) goto L602;
        if (r8 == 60) goto L592;
        if (r8 == 61) goto L592;
        if (r8 == 55) goto L582;
        if (r8 == 56) goto L582;
        if (r8 != 48) goto L264;
        return new y5(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_item_robot_text_image_msg, r7, false), true);
    L264:
        if (r8 != 49) goto L268;
        return new t5(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_item_robot_tat_msg, r7, false), true);
    L268:
        if (r8 != 50) goto L276;
        LayoutInflater r117 = LayoutInflater.from(r7.getContext());
        if (r9 == 1) goto L274;
        r0 = R.layout.layout_c_sys_text_msg_channel;
    L274:
        return new v5(r117.inflate(r0, r7, false));
    L276:
        if (r8 != 51) goto L280;
        return new u5(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_item_robot_at_msg, r7, false), true);
    L280:
        if (r8 != 1009) goto L288;
        LayoutInflater r118 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L284;
        int r30 = R.layout.layout_self_plan_ticket_view;
    L286:
        return new com.yy.hiyo.component.publicscreen.holder.g0(r118.inflate(r30, r7, false), true);
    L284:
        r30 = R.layout.layout_others_plan_ticket_view;
        goto L286
    L288:
        if (r8 != 1010) goto L292;
        return new com.yy.hiyo.component.publicscreen.holder.g0(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_others_plan_ticket_view, r7, false), false);
    L292:
        if (r8 != 1011) goto L296;
        return new c1(LayoutInflater.from(r7.getContext()).inflate(R.layout.family_channel_diamond_msg, r7, false), false);
    L296:
        if (r8 != 52) goto L300;
        return new e4(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_ktv_share_msg, r7, false), false);
    L300:
        if (r8 != 53) goto L304;
        return new s5(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_revoked_text_self_msg, r7, false), true);
    L304:
        if (r8 != 54) goto L308;
        return new s5(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_revoked_text_other_msg, r7, false), false);
    L308:
        if (r8 != 58) goto L312;
        return new b6(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_room_game_match_msg, r7, false));
    L312:
        if (r8 != 1012) goto L316;
        return new p3(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_indie_game_msg_self, r7, false), true);
    L316:
        if (r8 != 1013) goto L320;
        return new p3(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_indie_game_msg_others, r7, false), false);
    L320:
        if (r8 != 59) goto L324;
        return new i1(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_family_sys_text_msg, r7, false));
    L324:
        if (r8 != 1016) goto L328;
        return new e2(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_game_channel_img_self, r7, false), true);
    L328:
        if (r8 != 1017) goto L332;
        return new e2(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_game_channel_img_other, r7, false), false);
    L332:
        if (r8 != 1014) goto L336;
        return new s6(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_share_link_msg_right, r7, false), true);
    L336:
        if (r8 != 1015) goto L340;
        return new s6(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_share_link_msg_left, r7, false), false);
    L340:
        if (r8 != 1032) goto L344;
        return new o1(LayoutInflater.from(r7.getContext()).inflate(R.layout.item_fans_common_layout, r7, false));
    L344:
        if (r8 != 1018) goto L348;
        return new com.yy.hiyo.component.publicscreen.holder.w(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_c_billboard_tip_msg, r7, false));
    L348:
        if (r8 != 1019) goto L352;
        return new w6(com.yy.hiyo.component.publicscreen.databinding.e.c(LayoutInflater.from(r7.getContext()), r7, false));
    L352:
        if (r8 != 62) goto L356;
        return new com.yy.hiyo.component.publicscreen.holder.e0(u0(r7, R.layout.layout_mic_nearby_tip_msg));
    L356:
        if (r8 != 1020) goto L360;
        return new e8(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_c_video_self_msg, r7, false), true);
    L360:
        if (r8 != 1021) goto L364;
        return new e8(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_c_video_msg, r7, false), false);
    L364:
        if (r8 != 1022) goto L371;
        if (r10 == false) goto L367;
        int r31 = R.layout.layout_family_get_lucky_bag_notice_msg;
    L369:
        return new h1(LayoutInflater.from(r7.getContext()).inflate(r31, r7, false), r10);
    L367:
        r31 = R.layout.layout_family_get_lucky_bag_notice_msg_basic;
        goto L369
    L371:
        if (r8 != 1023) goto L378;
        if (r10 == false) goto L374;
        int r32 = R.layout.layout_family_level_upgrade_msg;
    L376:
        return new m1(LayoutInflater.from(r7.getContext()).inflate(r32, r7, false), r10);
    L374:
        r32 = R.layout.layout_family_level_upgrade_msg_basic;
        goto L376
    L378:
        if (r8 != 1028) goto L385;
        if (r10 == false) goto L381;
        int r33 = R.layout.layout_family_common_click_msg_family;
    L383:
        return new e1(LayoutInflater.from(r7.getContext()).inflate(r33, r7, false), r10);
    L381:
        r33 = R.layout.layout_family_common_click_msg;
        goto L383
    L385:
        if (r8 != 1025) goto L393;
        LayoutInflater r34 = LayoutInflater.from(r7.getContext());
        if (r10 == false) goto L389;
        int r35 = R.layout.layout_family_call_msg_self_gray;
    L391:
        return new com.yy.hiyo.component.publicscreen.holder.a1(r34.inflate(r35, r7, false), true, r10);
    L389:
        r35 = R.layout.layout_family_call_msg_self;
        goto L391
    L393:
        if (r8 != 1026) goto L401;
        LayoutInflater r36 = LayoutInflater.from(r7.getContext());
        if (r10 == false) goto L397;
        int r37 = R.layout.layout_family_call_msg_other_gray;
    L399:
        return new com.yy.hiyo.component.publicscreen.holder.a1(r36.inflate(r37, r7, false), false, r10);
    L397:
        r37 = R.layout.layout_family_call_msg_other;
        goto L399
    L401:
        if (r8 != 1027) goto L405;
        return new p6(LayoutInflater.from(r7.getContext()).inflate(R.layout.share_guide_msg, r7, false));
    L405:
        if (r8 != 1029) goto L409;
        return new v1(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_radio_follow_guide_msg, r7, false));
    L409:
        if (r8 != 1030) goto L413;
        return new f7(LayoutInflater.from(r7.getContext()).inflate(R.layout.team_guide_msg, r7, false));
    L413:
        if (r8 != 1031) goto L417;
        return new com.yy.hiyo.component.publicscreen.msg.i(LayoutInflater.from(r7.getContext()).inflate(R.layout.share_guide_msg, r7, false));
    L417:
        if (r8 != 1052) goto L421;
        return new com.yy.hiyo.component.publicscreen.holder.i0(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_update_channel_tip_msg, r7, false));
    L421:
        if (r8 != 1033) goto L425;
        return new v3(LayoutInflater.from(r7.getContext()).inflate(R.layout.invite_join_team_up, r7, false));
    L425:
        if (r8 != 1035) goto L436;
        LayoutInflater r119 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L429;
        int r38 = R.layout.team_up_game_card_self;
    L430:
        View r39 = r119.inflate(r38, r7, false);
        if (r9 != 1) goto L434;
        r3 = true;
    L434:
        return new o7(r39, true, r3);
    L429:
        r38 = R.layout.team_up_game_card;
        goto L430
    L436:
        if (r8 != 1036) goto L448;
        LayoutInflater r120 = LayoutInflater.from(r7.getContext());
        if (r9 != 1) goto L440;
        int r40 = R.layout.team_up_game_card_other;
    L441:
        View r41 = r120.inflate(r40, r7, false);
        if (r9 == 1) goto L446;
        r2 = false;
    L446:
        return new o7(r41, false, r2);
    L440:
        r40 = R.layout.team_up_game_card;
        goto L441
    L448:
        if (r8 != 1037) goto L452;
        return new com.yy.hiyo.component.publicscreen.holder.i(LayoutInflater.from(r7.getContext()).inflate(R.layout.assist_game_follow_friends, r7, false), true);
    L452:
        if (r8 != 1038) goto L456;
        return new com.yy.hiyo.component.publicscreen.holder.l(LayoutInflater.from(r7.getContext()).inflate(R.layout.assist_game_follow_one_friends, r7, false), true);
    L456:
        if (r8 != 1039) goto L460;
        return new q7(LayoutInflater.from(r7.getContext()).inflate(R.layout.teamup_game_follow_friends, r7, false), true);
    L460:
        if (r8 != 1040) goto L464;
        return new s7(LayoutInflater.from(r7.getContext()).inflate(R.layout.teamup_game_follow_one_friends, r7, false), true);
    L464:
        if (r8 != 1034) goto L468;
        return new u7(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_item_guide_to_team_up_room, r7, false));
    L468:
        if (r8 != 1041) goto L476;
        if (ChannelDefine.b(r9) == false) goto L474;
        return new com.yy.hiyo.component.publicscreen.holder.c0(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_c_activity_self_msg, r7, false), true);
    L474:
        return new com.yy.hiyo.component.publicscreen.holder.q0(new YYView(r7.getContext()));
    L476:
        if (r8 != 1065) goto L480;
        return new a6(com.yy.hiyo.component.publicscreen.databinding.j.c(LayoutInflater.from(r7.getContext()), r7, false));
    L480:
        if (r8 != 1042) goto L488;
        if (ChannelDefine.b(r9) == false) goto L486;
        return new com.yy.hiyo.component.publicscreen.holder.c0(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_c_activity_msg, r7, false), false);
    L486:
        return new com.yy.hiyo.component.publicscreen.holder.q0(new YYView(r7.getContext()));
    L488:
        if (r8 != 1043) goto L492;
        return new ChannelCategorySettingGuideHolder(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_c_category_setting_guide, r7, false));
    L492:
        if (r8 != 1044) goto L496;
        return new ChannelInviteFriendsHolder(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_c_invite_friends, r7, false));
    L496:
        if (r8 != 1045) goto L500;
        return new com.yy.hiyo.component.publicscreen.holder.channelcategoryguide.j(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_c_roboto_introduce, r7, false));
    L500:
        if (r8 != 1046) goto L504;
        return new h7(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_team_up_code_msg, r7, false), true);
    L504:
        if (r8 != 1048) goto L508;
        return new p2(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_game_rank_msg_self, r7, false), true);
    L508:
        if (r8 != 1049) goto L512;
        return new p2(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_game_rank_msg_other, r7, false), true);
    L512:
        if (r8 != 1050) goto L516;
        return new com.yy.hiyo.component.publicscreen.holder.l0(LayoutInflater.from(r7.getContext()).inflate(R.layout.item_completed_userinfo_msg, r7, false));
    L516:
        if (r8 != 1051) goto L520;
        return new l2(LayoutInflater.from(r7.getContext()).inflate(R.layout.match_game_msg, r7, false));
    L520:
        if (r8 != 1054) goto L524;
        return new k5(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_reply_text_self, r7, false), true);
    L524:
        if (r8 != 1055) goto L528;
        return new k5(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_reply_text_other, r7, false), false);
    L528:
        if (r8 != 1056) goto L532;
        return new i5(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_reply_guide_vh, r7, false));
    L532:
        if (r8 != 1057) goto L536;
        return new ChannelLevelHolder(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_channel_level_vh, r7, false));
    L536:
        if (r8 != 1058) goto L540;
        return new r5(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_msg_revenue_rich_txt, r7, false));
    L540:
        if (r8 != 1059) goto L544;
        return new o4(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_party3d_scene_expired_msg, r7, false));
    L544:
        if (r8 != 1061) goto L548;
        return new q4(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_party3d_ver_upgrade_msg, r7, false));
    L548:
        if (r8 != 1060) goto L552;
        return new DressPropReceiveMsgHolder(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_dress_prop_receive_msg, r7, false));
    L552:
        if (r8 != 1062) goto L556;
        return new LocalSystemTipMsgHolder(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_local_system_tip_msg, r7, false));
    L556:
        if (r8 != 1063) goto L560;
        return new FollowBackHolder(com.yy.hiyo.component.publicscreen.databinding.h.c(LayoutInflater.from(r7.getContext()), r7, false));
    L560:
        if (r8 != 1064) goto L564;
        return new LocalSystemActMsgHolder(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_local_act_tip_msg, r7, false));
    L564:
        if (r8 != 1066) goto L568;
        return new com.yy.hiyo.component.publicscreen.msg.f(r7);
    L568:
        if (r8 != 1067) goto L572;
        return new InvitedNewComerMsgHolder(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_invited_new_comer_msg, r7, false));
    L572:
        if (r8 != 1068) goto L576;
        return new AtNewComerMsgHolder(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_at_new_comer_msg, r7, false));
    L576:
        if (r8 != 1069) goto L580;
        return new WelcomeNewComerMsgHolder(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_welcome_new_comer_msg, r7, false));
    L580:
        return new com.yy.hiyo.component.publicscreen.holder.q0(new YYView(r7.getContext()));
    L582:
        if (r8 != 55) goto L584;
        int r121 = R.layout.layout_share_multivideo_channel_item_left;
    L585:
        View r42 = u0(r7, r121);
        if (r8 == 56) goto L590;
        r2 = false;
    L590:
        return new ShareSmallViewHolder(r42, r2);
    L584:
        r121 = R.layout.layout_share_multivideo_channel_item_right;
    L592:
        if (r8 != 61) goto L594;
        int r122 = R.layout.layout_share_bbs_channel_item_left;
    L595:
        View r43 = u0(r7, r122);
        if (r8 == 60) goto L600;
        r2 = false;
    L600:
        return new ShareBbsViewHolder(r43, r2);
    L594:
        r122 = R.layout.layout_share_bbs_channel_item_right;
    L602:
        if (r8 != 44) goto L604;
        int r123 = R.layout.layout_share_small_channel_item_left;
    L605:
        View r44 = u0(r7, r123);
        if (r8 == 46) goto L610;
        r2 = false;
    L610:
        return new ShareSmallViewHolder(r44, r2);
    L604:
        r123 = R.layout.layout_share_small_channel_item_right;
    L612:
        if (r8 != 43) goto L614;
        int r124 = R.layout.layout_share_big_channel_item_left;
    L615:
        View r45 = u0(r7, r124);
        if (r8 == 45) goto L620;
        r2 = false;
    L620:
        return new ShareBigViewHolder(r45, r2);
    L614:
        r124 = R.layout.layout_share_big_channel_item_right;
    L206:
        if (r9 != 1) goto L214;
        int r46 = R.layout.layout_item_group_hello;
        if (r8 != 40) goto L210;
        r46 = R.layout.layout_item_group_hello_self;
    L212:
        return new d3(LayoutInflater.from(r7.getContext()).inflate(r46, r7, false), r2);
    L210:
        r2 = false;
    L621:
        int r47 = R.layout.layout_challenge_result;
        if (r8 != 33) goto L624;
        r47 = R.layout.layout_challenge_result_self;
    L624:
        View r48 = LayoutInflater.from(r7.getContext()).inflate(r47, r7, false);
        if (r8 == 33) goto L629;
        r2 = false;
    L629:
        return new ChallengeResultHolder(r48, r2);
    L158:
        return new LinkTagGuideHolder(com.yy.hiyo.component.publicscreen.databinding.b.c(LayoutInflater.from(r7.getContext()), r7, false));
    L57:
        return new a4(LayoutInflater.from(r7.getContext()).inflate(R.layout.layout_join_channel_guide, r7, false));
    L678:
        return new com.yy.hiyo.component.publicscreen.holder.q0(new YYView(r7.getContext()));
    }

    @NotNull
    public static BaseImMsg o(@Nullable String r2, @Nullable String r3, int r4, int r5, int r6) {
        GameRankMsg r0 = new GameRankMsg();
        r0.setBean(new com.yy.hiyo.component.publicscreen.msg.b(r3, r4, r5));
        b(r2, r6, r0, com.yy.appbase.account.b.n());
        MsgSection r7 = new MsgSection();
        r7.setType(IMSecType.IST_GAME_RANK.getValue());
        r7.setContent(com.yy.base.utils.json.a.o(r0.getBean()));
        ArrayList r8 = new ArrayList();
        r8.add(r7);
        r0.setSections(r8);
        return r0;
    }

    public static String o0() {
        return com.yy.appbase.account.b.n() + "_" + System.currentTimeMillis();
    }

    public static GiftMsg p(String r3, com.yy.hiyo.wallet.base.revenue.gift.param.a r4, int r5, int r6, int r7, boolean r8, boolean r9) {
        GiftMsg r0 = new GiftMsg(r4, r6);
        b(r3, r7, r0, r4.j());
        r0.setReceiveSeatIndex(r6);
        r0.setSenderSeatIndex(r5);
        r0.buildContent(r8, r9);
        return r0;
    }

    public static int p0(BaseImMsg r4) {
        List<MsgSection> r0 = r4.getSections();
        if (r0 != null) goto L5;
    L9:
        com.yy.base.logger.m.d("MsgItemFactory", "getViewType msgSections empty!!! msgId:%s, msgFlags:%d, sender:%d", new Object[]{r4.getCid(), Long.valueOf(r4.getFlags()), Long.valueOf(r4.getFrom())});
        return -1;
    L5:
        if (r0.isEmpty() == true) goto L9;
        return r0.get(0).getType();
    }

    public static GrabCusPacketMsg q(String r1, com.yy.hiyo.channel.cbase.publicscreen.msg.a r2, long r3, int r5) {
        GrabCusPacketMsg r0 = new GrabCusPacketMsg();
        b(r1, r5, r0, r3);
        r0.setCommonBtnMsgItem(r2);
        return r0;
    }

    public static float q0(int r3, int r4) {
        float r0 = 1.0f;
        if (r3 <= 0) goto L18;
        if (r4 <= 0) goto L18;
        float r5 = r3;
        if (r5 <= 90.0f) goto L9;
        float r6 = 90.0f / r5;
    L10:
        float r7 = r4;
        if (r7 <= 90.0f) goto L14;
        r0 = 90.0f / r7;
    L14:
        if (r6 <= r0) goto L17;
        return r6;
    L17:
        return r0;
    L9:
        r6 = 1.0f;
    L18:
        return 1.0f;
    }

    public static GrabPacketMsg r(String r1, com.yy.hiyo.wallet.base.revenue.redpacket.room.c r2, long r3, int r5) {
        GrabPacketMsg r0 = new GrabPacketMsg();
        b(r1, r5, r0, r3);
        r0.setPacketMsg(r2);
        return r0;
    }

    public static long r0() {
        long r0 = s1.k();
        if (r0 <= 0) goto L5;
        return r0;
    L5:
        return System.currentTimeMillis();
    }

    public static JoinChannelGuideMsg s(String r1, int r2) {
        JoinChannelGuideMsg r0 = new JoinChannelGuideMsg();
        a(r1, r2, r0);
        r0.setCid(r1);
        return r0;
    }

    public static int s0(int r1) {
        if (r1 != 0) goto L7;
        IMSecType r2 = IMSecType.IST_SHARE_TO_CHANNEL;
    L5:
        return r2.getValue();
    L7:
        if (r1 != 1) goto L9;
        r2 = IMSecType.IST_SHARE_TO_TOP_CHANNEL;
        goto L5
    L9:
        r2 = IMSecType.IST_SHARE_TO_SUB_CHANNEL;
        goto L5
    }

    public static KtvBbsMsg t(String r2, int r3, String r4, String r5) {
        KtvBbsMsg r0 = new KtvBbsMsg();
        r0.setSongName(r4);
        r0.setPostId(r5);
        a(r2, r3, r0);
        MsgSection r6 = new MsgSection();
        r6.setType(IMSecType.IST_KTV_POST.getValue());
        JSONObject r7 = com.yy.base.utils.json.a.e();
        r7.put("songName", r4);     // Catch: JSONException -> L5
        r7.put("postId", r5);     // Catch: JSONException -> L5
        r6.setContent(r7.toString());     // Catch: JSONException -> L5
    L7:
        ArrayList r8 = new ArrayList();
        r8.add(r6);
        r0.setSections(r8);
        return r0;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("MsgItemFactory", "generateKtvBbsMsg error:%s", new Object[]{e.toString()});
        goto L7
    }

    public static int t0(BaseImMsg r21, int r22) {
        if (r21 != null) goto L7;
        com.yy.base.logger.m.d("MsgItemFactory", "getViewType msg null!!!", new Object[0]);
        return 0;
    L7:
        if ((r21 instanceof com.yy.hiyo.channel.cbase.publicscreen.msg.d) == false) goto L202;
        if ((r21 instanceof FirstGuideMsg) == false) goto L13;
        return 1001;
    L13:
        if ((r21 instanceof JoinChannelGuideMsg) == false) goto L17;
        return 13;
    L17:
        if ((r21 instanceof EnterRoomMsg) == false) goto L21;
        return 15;
    L21:
        if ((r21 instanceof GiftMsg) == false) goto L24;
        return 11;
    L24:
        if ((r21 instanceof GrabPacketMsg) == false) goto L28;
        return 9;
    L28:
        if ((r21 instanceof CpMsg) == false) goto L32;
        return 1047;
    L32:
        if ((r21 instanceof PacketMsg) == false) goto L36;
        return 10;
    L36:
        if ((r21 instanceof FollowUserMsg) == false) goto L40;
        return 8;
    L40:
        if ((r21 instanceof RevenueBottomBtnMsg) == false) goto L44;
        return 1002;
    L44:
        if ((r21 instanceof AvatarContentMsg) == false) goto L48;
        return 18;
    L48:
        if ((r21 instanceof GrabCusPacketMsg) == false) goto L52;
        return 19;
    L52:
        if ((r21 instanceof TopicJoinMsg) == false) goto L56;
        return 20;
    L56:
        if ((r21 instanceof RecommendSongMsg) == false) goto L60;
        return 12;
    L60:
        if ((r21 instanceof RequestPermissionMsg) == false) goto L64;
        return 21;
    L64:
        if ((r21 instanceof SwitchLBSMsg) == false) goto L68;
        return 42;
    L68:
        if ((r21 instanceof SpeakGuideMsg) == false) goto L72;
        return 38;
    L72:
        if ((r21 instanceof UpdateProfileMsg) == false) goto L76;
        return 1005;
    L76:
        if ((r21 instanceof BillboardMsg) == false) goto L80;
        return 1006;
    L80:
        if ((r21 instanceof GroupGreetEmojiListMsg) == false) goto L83;
        return 41;
    L83:
        if ((r21 instanceof JoinInviteMsg) == false) goto L87;
        return 1007;
    L87:
        if ((r21 instanceof FollowThanksMsg) == false) goto L91;
        return 1008;
    L91:
        if ((r21 instanceof KtvBbsMsg) == false) goto L94;
        return 52;
    L94:
        if ((r21 instanceof BubbleMessage) == false) goto L97;
        return 11;
    L97:
        if ((r21 instanceof RoomGameMatchMsg) == false) goto L101;
        return 58;
    L101:
        if ((r21 instanceof FamilyLuckBagMsg) == false) goto L105;
        return 59;
    L105:
        if ((r21 instanceof ChannelNearbyPeopleMsg) == false) goto L109;
        return 62;
    L109:
        if ((r21 instanceof BillboardTipMsg) == false) goto L113;
        return 1018;
    L113:
        if ((r21 instanceof ShareTipMsg) == false) goto L117;
        return 1019;
    L117:
        if ((r21 instanceof ShareGuideMsg) == false) goto L121;
        return 1027;
    L121:
        if ((r21 instanceof FollowGuideMsg) == false) goto L125;
        return 1029;
    L125:
        if ((r21 instanceof TeamGuideMsg) == false) goto L129;
        return 1030;
    L129:
        if ((r21 instanceof TeamUpInviteMsg) == false) goto L133;
        return 1031;
    L133:
        if ((r21 instanceof FansClubCommonMsg) == false) goto L137;
        return 1032;
    L137:
        if ((r21 instanceof TeamUpRoomMsg) == false) goto L141;
        return 1034;
    L141:
        if ((r21 instanceof ChannelCategorySettingGuideMsg) == false) goto L144;
        return 1043;
    L144:
        if ((r21 instanceof ChannelInviteFriendsMsg) == false) goto L147;
        return 1044;
    L147:
        if ((r21 instanceof ChannelRobotoIntroduceMsg) == false) goto L150;
        return 1045;
    L150:
        if ((r21 instanceof GameMatchMsg) == false) goto L154;
        return 1051;
    L154:
        if ((r21 instanceof ChannelUpdateTipMsg) == false) goto L158;
        return 1052;
    L158:
        if ((r21 instanceof RevenueBodyMsg) == false) goto L162;
        return 1058;
    L162:
        if ((r21 instanceof Party3dSceneExpireMsg) == false) goto L166;
        return 1059;
    L166:
        if ((r21 instanceof DressPropReceiveMsg) == false) goto L170;
        return 1060;
    L170:
        if ((r21 instanceof Party3dVerUpgradeMsg) == false) goto L174;
        return 1061;
    L174:
        if ((r21 instanceof LocalSystemTipMsg) == false) goto L178;
        return 1062;
    L178:
        if ((r21 instanceof FollowBackMsg) == false) goto L182;
        return 1063;
    L182:
        if ((r21 instanceof LocalSystemActTipMsg) == false) goto L186;
        return 1064;
    L186:
        if ((r21 instanceof PaidLiveInviteMsg) == false) goto L190;
        return 1066;
    L190:
        if ((r21 instanceof InviteNewComerMsg) == false) goto L194;
        return 1067;
    L194:
        if ((r21 instanceof AtComerMsg) == false) goto L198;
        return 1068;
    L198:
        if ((r21 instanceof WelcomeNewComerMsg) == false) goto L202;
        return 1069;
    L202:
        if ((r21 instanceof TextImageMsg) == false) goto L206;
        return 57;
    L206:
        if ((r21 instanceof SysTextMsg) == true) goto L208;
    L210:
        long r11 = r21.getFlags();
        if (com.yy.hiyo.channel.component.textgroup.a.a(r11, 2) == false) goto L213;
        return 100;
    L213:
        long r15 = r21.getFrom();
        List<MsgSection> r13 = r21.getSections();
        if (r13 != null) goto L216;
    L585:
        com.yy.base.logger.m.d("MsgItemFactory", "getViewType msgSections empty!!! msgId:%s, msgFlags:%d, sender:%d", new Object[]{r21.getMsgId(), Long.valueOf(r11), Long.valueOf(r15)});
        return 0;
    L216:
        if (r13.isEmpty() == true) goto L585;
        if (r15 != com.yy.appbase.account.b.n()) goto L221;
        boolean r17 = true;
    L222:
        MsgSection r14 = r13.get(0);
        int r4 = r14.getType();
        if (r4 == IMSecType.IST_TAT.getValue()) goto L566;
        if (r4 == IMSecType.IST_TEXT.getValue()) goto L566;
        if (r4 == IMSecType.IST_CLG_ESTPICKMEHATMSG.getValue()) goto L566;
        if (r4 != IMSecType.IST_IMAGE.getValue()) goto L235;
        if (r17 == false) goto L591;
        return 4;
    L591:
        return 5;
    L235:
        if (r4 != IMSecType.IST_AUDIO.getValue()) goto L241;
        if (r17 == false) goto L238;
        return 24;
    L238:
        return 25;
    L241:
        if (r4 != IMSecType.IST_VIDEO.getValue()) goto L247;
        if (r17 == false) goto L244;
        return 1020;
    L244:
        return 1021;
    L247:
        if (r4 != IMSecType.IST_GAME_INVITE.getValue()) goto L253;
        if (r17 == false) goto L250;
        return 6;
    L250:
        return 7;
    L253:
        if ((r21 instanceof OutsideGameInviteMsg) == false) goto L259;
        if (r17 == false) goto L256;
        return 26;
    L256:
        return 34;
    L259:
        if (r4 != IMSecType.IST_RAND_EMOJI.getValue()) goto L265;
        if (r17 == false) goto L262;
        return 22;
    L262:
        return 14;
    L265:
        if (r4 != IMSecType.IST_OPEN_VOICE_CHAT.getValue()) goto L267;
    L561:
        if (r17 == false) goto L563;
        return 23;
    L563:
        return 16;
    L267:
        if (r4 == IMSecType.IST_OPEN_VOICE_GAME.getValue()) goto L561;
        if (r4 == IMSecType.IST_CLOSE_VOICE_GAME.getValue()) goto L561;
        if (r4 != IMSecType.IST_SET_ROLE.getValue()) goto L274;
        return 17;
    L274:
        if (r4 != IMSecType.IST_JOIN_APPLY.getValue()) goto L277;
        return 17;
    L277:
        if (r4 != IMSecType.IST_SET_NAME.getValue()) goto L279;
        return 1;
    L279:
        if (r4 != IMSecType.IST_BANNED.getValue()) goto L281;
        return 1;
    L281:
        if (r4 != IMSecType.IST_KICKOFF.getValue()) goto L283;
        return 1;
    L283:
        if (r4 != IMSecType.IST_SET_SPEAKMODE.getValue()) goto L285;
        return 1;
    L285:
        if (r4 != IMSecType.IST_SET_JOINMODE.getValue()) goto L287;
        return 1;
    L287:
        if (r4 != IMSecType.IST_ACCEPT_ROLE.getValue()) goto L289;
        return 1;
    L289:
        if (r4 != IMSecType.IST_USER_ROLE_CHANGE.getValue()) goto L291;
        return 1;
    L291:
        if (r4 != IMSecType.IST_JOIN_APPROVE.getValue()) goto L293;
        return 1;
    L293:
        if (r4 != IMSecType.IST_RISK_TIPS.getValue()) goto L295;
        return 1;
    L295:
        if (r4 != IMSecType.IST_WITHDRAW.getValue()) goto L297;
        return 1;
    L297:
        if (r4 != IMSecType.IST_GAME_CHANNEL_BULLETIN_MSG.getValue()) goto L300;
        return 1;
    L300:
        if (r4 != IMSecType.IST_SET_VOICEMODE.getValue()) goto L302;
        return 0;
    L302:
        if (r4 != IMSecType.IST_SET_PRIVATE.getValue()) goto L304;
        return 0;
    L304:
        if (r4 != IMSecType.IST_CHANNEL_LIGHT_EFFECT.getValue()) goto L307;
        return 0;
    L307:
        if (r4 != IMSecType.IST_CREATE.getValue()) goto L310;
        return 100;
    L310:
        if (r4 != IMSecType.IST_INVITE_TEAM.getValue()) goto L316;
        if (r17 == false) goto L313;
        return 31;
    L313:
        return 32;
    L316:
        if (r4 != IMSecType.IST_CLG_CREATE.getValue()) goto L322;
        if (r17 == false) goto L319;
        return 29;
    L319:
        return 30;
    L322:
        if (r4 != IMSecType.IST_CLG_GAMERESULT.getValue()) goto L328;
        if (r17 == false) goto L325;
        return 33;
    L325:
        return 27;
    L328:
        if (r4 != IMSecType.IST_CLG_GAMERANK.getValue()) goto L332;
        return 28;
    L332:
        if (r4 != IMSecType.IST_TEAM_GAME_FINISH.getValue()) goto L336;
        return 35;
    L336:
        if (r4 != IMSecType.IST_NEW_MEMBER_WELCOME.getValue()) goto L343;
        if (r17 == false) goto L340;
        return 40;
    L340:
        return 39;
    L343:
        if (r4 != IMSecType.IST_CHANNEL_NEW_MEMBER_EMOJI_LIST.getValue()) goto L346;
        return 41;
    L346:
        if (r4 != IMSecType.IST_SHARE_TO_CHANNEL.getValue()) goto L348;
    L507:
        String r0 = r14.getExtention();
        if (p1.G(r0) == true) goto L589;
    L554:
        return 1000;
    L589:
        String r1 = com.yy.base.utils.json.a.f(r0).optString("share_ui_type", "share_ui_type_big");     // Catch: JSONException -> L553
        if (TextUtils.equals(r1, "share_ui_type_big") == false) goto L516;
        if (r17 == true) goto L609;
        return 43;
    L609:
        return 45;
    L516:
        if (TextUtils.equals(r1, "share_ui_type_small") == false) goto L522;
        if (r17 == true) goto L610;
        return 44;
    L610:
        return 46;
    L522:
        if (TextUtils.equals(r1, "share_ui_type_small_multi_video") == false) goto L528;
        if (r17 == true) goto L611;
        return 55;
    L611:
        return 56;
    L528:
        if (TextUtils.equals(r1, "share_ui_pure_text") == false) goto L534;
        if (r17 == true) goto L612;
        return 3;
    L612:
        return 2;
    L534:
        if (TextUtils.equals(r1, "share_ui_pure_image") == false) goto L539;
        if (r17 == false) goto L613;
        return 4;
    L613:
        return 5;
    L539:
        if (TextUtils.equals(r1, "share_ui_channel") == false) goto L543;
        return 47;
    L543:
        if (TextUtils.equals(r1, "share_ui_bbs") == false) goto L548;
        if (r17 == true) goto L614;
        return 61;
    L614:
        return 60;
    L548:
        if (TextUtils.equals(r1, "share_ui_family") == false) goto L552;
        return 63;
    L552:
        return 1000;
    L553:
        com.yy.base.logger.m.d("MsgItemFactory", "parse text extend error", new Object[0]);
        goto L554
    L348:
        if (r4 == IMSecType.IST_SHARE_TO_TOP_CHANNEL.getValue()) goto L507;
        if (r4 == IMSecType.IST_SHARE_TO_SUB_CHANNEL.getValue()) goto L507;
        if (r4 != IMSecType.IST_CHANNEL_MANAGER_ROBOT_WELCOME_MSG.getValue()) goto L357;
        return 48;
    L357:
        if (r4 != IMSecType.IST_CHANNEL_MANAGER_ROBOT_TAT_MSG.getValue()) goto L361;
        return 49;
    L361:
        if (r4 != IMSecType.IST_CHANNEL_ROBOT_SYS_MSG.getValue()) goto L365;
        return 50;
    L365:
        if (r4 != IMSecType.IST_CHANNEL_ROBOT_MSG.getValue()) goto L369;
        return 51;
    L369:
        if (r4 != IMSecType.IST_ENTER_CHANNEL.getValue()) goto L375;
        if (r17 == false) goto L372;
        return 1009;
    L372:
        return 1010;
    L375:
        if (r4 != IMSecType.IST_SEND_DIAMOND.getValue()) goto L377;
        return 1011;
    L377:
        if (r4 != IMSecType.IST_RECV_DIAMOND.getValue()) goto L380;
        return 1011;
    L380:
        if (r4 != IMSecType.IST_KTV_POST.getValue()) goto L383;
        return 52;
    L383:
        if (r4 != IMSecType.IST_LINK_TAG.getValue()) goto L387;
        return 1004;
    L387:
        if (r4 != IMSecType.IST_REVOKE_MSG.getValue()) goto L393;
        if (r17 == false) goto L390;
        return 53;
    L390:
        return 54;
    L393:
        if (r4 != IMSecType.IST_LUDO_INVITE.getValue()) goto L399;
        if (r17 == false) goto L396;
        return 1012;
    L396:
        return 1013;
    L399:
        if (r4 != IMSecType.IST_CHANNEL_YOUTU_SHARE.getValue()) goto L406;
        if (r17 == false) goto L403;
        return 1014;
    L403:
        return 1015;
    L406:
        if (r4 != IMSecType.IST_GAME_CHANNEL_IMAGE_MSG.getValue()) goto L412;
        if (r17 == false) goto L409;
        return 1016;
    L409:
        return 1017;
    L412:
        if (r4 != IMSecType.IST_FAMILY_UPGRADE_INFO.getValue()) goto L416;
        return 1023;
    L416:
        if (r4 != IMSecType.IST_CREATE_LUCKY_BAG.getValue()) goto L420;
        return 1022;
    L420:
        if (r4 != IMSecType.IST_FAMILY_CALL_MSG.getValue()) goto L426;
        if (r17 == false) goto L423;
        return 1025;
    L423:
        return 1026;
    L426:
        if (r4 != IMSecType.IST_FAMILY_COMMON_CLICK_MSG.getValue()) goto L430;
        return 1028;
    L430:
        if (r4 != IMSecType.IST_CHANNEL_TEAMUP_START_GAME_MSG.getValue()) goto L434;
        return 1033;
    L434:
        if (r4 != IMSecType.IST_CHANNEL_TEAMUP_GAME_CARD.getValue()) goto L440;
        if (r17 == false) goto L437;
        return 1035;
    L437:
        return 1036;
    L440:
        if (r4 != IMSecType.IST_CHANNEL_ASSIST_GAME_FOLLOW.getValue()) goto L448;
        if (r14.getExtention().equals("true") == false) goto L445;
        return 1037;
    L445:
        return 1038;
    L448:
        if (r4 != IMSecType.IST_CHANNEL_TEAM_UP_GAME_FOLLOW.getValue()) goto L456;
        if (r14.getExtention().equals("true") == false) goto L453;
        return 1039;
    L453:
        return 1040;
    L456:
        if (r4 != IMSecType.IST_CHANNEL_CALLACT.getValue()) goto L462;
        if (r17 == false) goto L459;
        return 1041;
    L459:
        return 1042;
    L462:
        if (r4 != IMSecType.IST_PARTY_CALLACT.getValue()) goto L466;
        return 1065;
    L466:
        if (r4 != IMSecType.IST_CHANNEL_CATEGORY_SETTING_GUIDE_MSG.getValue()) goto L469;
        return 1043;
    L469:
        if (r4 != IMSecType.IST_CHANNEL_INVITE_FRIENDS_MSG.getValue()) goto L472;
        return 1044;
    L472:
        if (r4 != IMSecType.IST_CHANNEL_ROBOTO_INTRODUCE_MSG.getValue()) goto L476;
        return 1045;
    L476:
        if (r4 != IMSecType.IST_TEAM_UP_CODE.getValue()) goto L480;
        return 1046;
    L480:
        if (r4 != IMSecType.IST_GAME_RANK.getValue()) goto L486;
        if (r17 == false) goto L483;
        return 1048;
    L483:
        return 1049;
    L486:
        if (r4 != IMSecType.IST_LACK_USER_INFO.getValue()) goto L490;
        return 1050;
    L490:
        if (r4 != IMSecType.IST_CHANNEL_IM_REPLY.getValue()) goto L496;
        if (r17 == false) goto L493;
        return 1054;
    L493:
        return 1055;
    L496:
        if (r4 != IMSecType.IST_REPLY_GUIDE.getValue()) goto L500;
        return 1056;
    L500:
        if (r4 != IMSecType.IST_FM_GROWUP_MSG.getValue()) goto L503;
        return 1057;
    L503:
        com.yy.base.logger.m.d("MsgItemFactory", "not support msg!!!msgId:%s, msgFlags:%d, sender:%d, msgType:%d", new Object[]{r21.getMsgId(), Long.valueOf(r11), Long.valueOf(r15), Integer.valueOf(r4)});
        return 1000;
    L566:
        if (com.yy.hiyo.channel.component.textgroup.a.a(r11, 1) == false) goto L571;
        if (r4 == IMSecType.IST_SET_BULLETIN.getValue()) goto L571;
        return 1;
    L571:
        if (r4 != IMSecType.IST_TEXT.getValue()) goto L581;
        String r2 = r14.getExtention();
        if (p1.G(r2) == false) goto L581;
        if (com.yy.base.utils.json.a.f(r2).optBoolean("showCommonCard") == false) goto L581;
        if (r17 == false) goto L578;
        return 37;
    L578:
        return 36;
    L580:
        com.yy.base.logger.m.d("MsgItemFactory", "parse text extend error", new Object[0]);
    L581:
        if (r17 == false) goto L583;
        return 2;
    L583:
        return 3;
    L221:
        r17 = false;
        goto L222
    L208:
        if (((SysTextMsg) r21).isUnSupport() == false) goto L210;
        return 1;
    }

    public static LatentFriendsMsg u(String r1, int r2, long r3, AssistGameFriendsBean r5) {
        LatentFriendsMsg r0 = new LatentFriendsMsg(r5);
        b(r1, r2, r0, r3);
        MsgSection r4 = new MsgSection();
        r4.setType(IMSecType.IST_CHANNEL_ASSIST_GAME_FOLLOW.getValue());
        r4.setContent(com.yy.base.utils.json.a.o(r5));
        if (r5 != null) goto L5;
    L9:
        String r6 = "false";
    L10:
        r4.setExtention(r6);
        ArrayList r7 = new ArrayList();
        r7.add(r4);
        r0.setSections(r7);
        return r0;
    L5:
        if (r5.getList() == null) goto L9;
        if (r5.getList().size() <= 1) goto L9;
        r6 = "true";
        goto L10
    }

    private static View u0(ViewGroup r2, @LayoutRes int r3) {
        return LayoutInflater.from(r2.getContext()).inflate(r3, r2, false);
    }

    public static PureTextMsg v(String r2, CharSequence r3, int r4, long r5) {
        PureTextMsg r0 = new PureTextMsg();
        r0.setRobotMsgType(3);
        r0.setMsgTextUnbind(r3);
        b(r2, r4, r0, r5);
        ArrayList r6 = new ArrayList();
        MsgSection r7 = new MsgSection();
        r7.setType(IMSecType.IST_TEXT.getValue());
        r7.setContent(r3.toString());
        r6.add(r7);
        r0.setSections(r6);
        return r0;
    }

    private static void v0(BaseImMsg r5) {
        if (ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class) != null) goto L5;
        return;
    L5:
        if (r5 != null) goto L7;
        return;
    L7:
        if (com.yy.base.utils.r.e(r5.getCid()) == true) goto L24;
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 == null) goto L21;
        ChannelDetailInfo r1 = r0.x().a1();
        ChannelUser r2 = r0.r3().D4(r5.getCid());
        if (r2 == null) goto L22;
        r5.setChannelTitle(r2.title);
        r5.setChannelNick(r2.remark);
        if (r1 == null) goto L17;
        r5.setShowChannelNick(r1.baseInfo.isShowChannelNick);
    L17:
        if (r5.getFrom() > 0) goto L23;
        r5.setShowChannelNick(false);
        return;
    L23:
        return;
    L22:
        return;
    L21:
        return;
    }

    public static AvatarContentMsg w(String r2, CharSequence r3, int r4, long r5, String r7, int r8) {
        AvatarContentMsg r0 = new AvatarContentMsg();
        b(r2, r4, r0, r5);
        r0.setCharSequence(r3);
        r0.setIconUrl(r7);
        r0.setUid(r5);
        r0.setFromType(r8);
        ArrayList r6 = new ArrayList();
        MsgSection r9 = new MsgSection();
        r9.setType(IMSecType.IST_AVATAR_TEXT.getValue());
        r9.setContent(r3.toString());
        com.google.gson.m r1 = new com.google.gson.m();
        r1.n("uid", Long.valueOf(r5));
        r1.o(RemoteMessageConst.Notification.CONTENT, String.valueOf(r3));
        r1.o("avatars", r7);
        r1.n("fromType", Integer.valueOf(r8));
        r9.setContent(r1.toString());
        r6.add(r9);
        r0.setSections(r6);
        return r0;
    }

    private static void w0(BaseImMsg r6) {
        if (ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class) != null) goto L5;
        return;
    L5:
        if (r6 != null) goto L7;
        return;
    L7:
        if (com.yy.base.utils.r.e(r6.getCid()) == true) goto L24;
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 == null) goto L20;
        ChannelDetailInfo r1 = r0.x().a1();
        ChannelUser r2 = r0.r3().D4(r6.getCid());
        if (r2 == null) goto L21;
        String r3 = r0.V2().xM(r6.getCid(), r2.title);
        if (com.yy.base.utils.r.e(r3) == true) goto L22;
        r6.setShowChannelTitle(r1.baseInfo.isShowChannelTitle);
        r6.setChannelTitleName(r3);
        r6.setChannelTitle(r2.title);
        r6.setChannelTitleBg(r0.V2().xG(r2.title));
        if (r0.t3().O(com.yy.appbase.account.b.n()) == false) goto L23;
        r6.setShowChannelTitle(false);
        return;
    L23:
        return;
    L22:
        return;
    L21:
        return;
    L20:
        return;
    }

    public static GameInviteCancelMsg x(String r2, int r3, String r4, int r5) {
        GameInviteCancelMsg r0 = new GameInviteCancelMsg();
        a(r2, r3, r0);
        MsgSection r6 = new MsgSection();
        r6.setType(IMSecType.IST_CANCEL_GAME_INVITE.getValue());
        JSONObject r7 = com.yy.base.utils.json.a.e();
        r7.put("invite_id", r4);     // Catch: JSONException -> L5
        r7.put("type", r5);     // Catch: JSONException -> L5
        r6.setContent(r7.toString());     // Catch: JSONException -> L5
    L7:
        ArrayList r8 = new ArrayList();
        r8.add(r6);
        r0.setSections(r8);
        return r0;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    private static boolean x0(int r1) {
        if (r1 != IMSecType.IST_SET_BULLETIN.getValue()) goto L5;
        return true;
    L5:
        return false;
    }

    public static GameInviteMsg y(int r2, String r3, String r4, GameInfo r5, int r6) {
        GameInviteMsg r0 = new GameInviteMsg();
        r0.setPkId(r4);
        a(r3, r6, r0);
        r0.getGameInviteState().setState(r2);
        r0.getGameInviteState().setGameId(r5.gid);
        if (r2 != 2) goto L5;
        r0.getGameInviteState().setPendingState(3);
    L5:
        r0.getGameInviteState().setGameInfo(r5);
        MsgSection r7 = new MsgSection();
        r7.setType(IMSecType.IST_GAME_INVITE.getValue());
        com.google.gson.m r8 = new com.google.gson.m();
        r8.n("type", 0);
        r8.o("game_id", r5.gid);
        r8.n("ver", Integer.valueOf(p1.V(r5.getModulerVer())));
        r8.o("invite_id", r4);
        r8.n("templ", Integer.valueOf(r5.getTeamTemplate()));
        r8.n("form_uid", Long.valueOf(com.yy.appbase.account.b.n()));
        UserInfoKS r9 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(com.yy.appbase.account.b.n());
        r8.o("nick", r9.nick);
        r8.o(RemoteMessageConst.Notification.URL, r9.avatar);
        r8.n("sex", Integer.valueOf(r9.sex));
        r8.m("valid", Boolean.TRUE);
        r7.setContent(r8.toString());
        ArrayList r10 = new ArrayList();
        r10.add(r7);
        r0.setSections(r10);
        return r0;
    }

    public static boolean y0(IMMsgItem r3) {
        if (r3 != null) goto L5;
    L11:
        return false;
    L5:
        if (r3.sections.size() < 1) goto L11;
        if (r3.sections.get(0) == null) goto L11;
        if (r3.sections.get(0).type.intValue() != IMSecType.IST_NOT_COMPACT_PLUGIN.getValue()) goto L11;
        return true;
    }

    public static GameLobbyMatchMsg z(String r3, String r4, String r5, String r6, int r7, int r8, int r9, int r10) {
        GameLobbyMatchMsg r0 = new GameLobbyMatchMsg();
        r0.setTeamId(r4);
        r0.setOwnerUid(com.yy.appbase.account.b.n());
        r0.setDesc(r6);
        r0.setGid(r5);
        r0.setMatchState(r8);
        r0.setGameMode(Integer.valueOf(r9));
        r0.setWinCount(r10);
        a(r3, r7, r0);
        MsgSection r11 = new MsgSection();
        r11.setType(IMSecType.IST_INVITE_TEAM.getValue());
        JSONObject r12 = com.yy.base.utils.json.a.e();
        r12.put("team_id", r4);     // Catch: JSONException -> L5
        r12.put("owner_uid", com.yy.appbase.account.b.n());     // Catch: JSONException -> L5
        r12.put("gid", r5);     // Catch: JSONException -> L5
        r12.put("desc", r6);     // Catch: JSONException -> L5
        r12.put("win_count", r10);     // Catch: JSONException -> L5
        r11.setContent(r12.toString());     // Catch: JSONException -> L5
    L6:
        ArrayList r13 = new ArrayList();
        r13.add(r11);
        r0.setSections(r13);
        return r0;
    L5:
        com.yy.base.logger.m.d("MsgItemFactory", "generateLocalGameLobbyMatchMsg json error", new Object[0]);
        goto L6
    }

    private static void z0(int r2, String r3, String r4, String r5, String r6, String r7, String r8, String r9, boolean r10, String r11, ShareBbsCardMsg r12, MsgSection r13, String r14, String r15) {
        JSONObject r0 = com.yy.base.utils.json.a.e();
        r0.put("source", r2);     // Catch: JSONException -> L5
        r0.put("type", r3);     // Catch: JSONException -> L5
        r0.put("id", r4);     // Catch: JSONException -> L5
        r0.put("title", r5);     // Catch: JSONException -> L5
        r0.put("sub_title", r6);     // Catch: JSONException -> L5
        r0.put(RemoteMessageConst.Notification.CONTENT, r7);     // Catch: JSONException -> L5
        r0.put("jump_url", r8);     // Catch: JSONException -> L5
        r0.put("imgUrl", r9);     // Catch: JSONException -> L5
        r0.put("circle_icon", r10);     // Catch: JSONException -> L5
        r0.put("smallUrl", r11);     // Catch: JSONException -> L5
        r0.put("extra", r14);     // Catch: JSONException -> L5
        r0.put("reverse", r15);     // Catch: JSONException -> L5
        r13.setContent(r0.toString());     // Catch: JSONException -> L5
    L7:
        ArrayList r16 = new ArrayList();
        r16.add(r13);
        r12.setSections(r16);
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }
}
