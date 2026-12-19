package com.yy.im.parse;

import android.content.Context;
import android.util.SparseArray;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.im.parse.item.MsgInnerChannelNotify;
import com.yy.im.parse.item.MsgInnerChannelSitDownNotify;
import com.yy.im.parse.item.MsgInnerRadioChannelNotify;
import com.yy.im.parse.item.a0;
import com.yy.im.parse.item.a1;
import com.yy.im.parse.item.b0;
import com.yy.im.parse.item.b1;
import com.yy.im.parse.item.c0;
import com.yy.im.parse.item.c1;
import com.yy.im.parse.item.d0;
import com.yy.im.parse.item.d1;
import com.yy.im.parse.item.e0;
import com.yy.im.parse.item.e1;
import com.yy.im.parse.item.f0;
import com.yy.im.parse.item.f1;
import com.yy.im.parse.item.g0;
import com.yy.im.parse.item.h0;
import com.yy.im.parse.item.h1;
import com.yy.im.parse.item.i;
import com.yy.im.parse.item.i0;
import com.yy.im.parse.item.i1;
import com.yy.im.parse.item.j;
import com.yy.im.parse.item.j0;
import com.yy.im.parse.item.j1;
import com.yy.im.parse.item.k;
import com.yy.im.parse.item.k1;
import com.yy.im.parse.item.l;
import com.yy.im.parse.item.l0;
import com.yy.im.parse.item.l1;
import com.yy.im.parse.item.m;
import com.yy.im.parse.item.m0;
import com.yy.im.parse.item.m1;
import com.yy.im.parse.item.n;
import com.yy.im.parse.item.n0;
import com.yy.im.parse.item.n1;
import com.yy.im.parse.item.o;
import com.yy.im.parse.item.o0;
import com.yy.im.parse.item.o1;
import com.yy.im.parse.item.p;
import com.yy.im.parse.item.p0;
import com.yy.im.parse.item.p1;
import com.yy.im.parse.item.q;
import com.yy.im.parse.item.q1;
import com.yy.im.parse.item.r0;
import com.yy.im.parse.item.r1;
import com.yy.im.parse.item.s;
import com.yy.im.parse.item.s0;
import com.yy.im.parse.item.t;
import com.yy.im.parse.item.t0;
import com.yy.im.parse.item.t1;
import com.yy.im.parse.item.u;
import com.yy.im.parse.item.u0;
import com.yy.im.parse.item.u1;
import com.yy.im.parse.item.v;
import com.yy.im.parse.item.v0;
import com.yy.im.parse.item.v1;
import com.yy.im.parse.item.w;
import com.yy.im.parse.item.w0;
import com.yy.im.parse.item.w1;
import com.yy.im.parse.item.x;
import com.yy.im.parse.item.x0;
import com.yy.im.parse.item.x1;
import com.yy.im.parse.item.y1;
import com.yy.im.parse.item.z;
import com.yy.im.parse.item.z0;
import com.yy.im.parse.item.z1;
import ikxd.msg.MsgInnerType;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class d {
    private final SparseArray<com.yy.im.chatim.a> a;
    private final SparseArray<a> b;
    private final w0 c;
    private final b d;

    public d(Context r3) {
        this.a = new SparseArray();
        this.b = new SparseArray();
        MsgParseHandler r0 = new MsgParseHandler(r3);
        this.d = r0;
        i(MsgInnerType.kMsgInnerTxt.getValue(), new r1(r0));
        i(MsgInnerType.kMsgInnerPic.getValue(), new b1(r0));
        i(MsgInnerType.kMsgInnerTxtPic.getValue(), new t1(r0));
        i(MsgInnerType.kMsgInnerLike.getValue(), new s0(r0));
        i(1000, new m(r0));
        i(MsgInnerType.kMsgInnerAgreeFriend.getValue(), new o(r0));
        i(MsgInnerType.kMsgInnerMatchFriend.getValue(), new t0());
        i(MsgInnerType.kMsgInnerEmojiLike.getValue(), new g0(r0));
        i(MsgInnerType.kMsgInnerReport.getValue(), new k1(r0));
        i(MsgInnerType.kMsgInnerEm.getValue(), new f0(r0));
        i(1001, new l(r0));
        i(MsgInnerType.kMsgInnerNewFriend.getValue(), new u0(r0));
        i(1002, new k());
        i(MsgInnerType.kMsgInnerFriend.getValue(), new j0(r0));
        i(MsgInnerType.kMsgInnerOutOfLine.getValue(), new a1());
        i(MsgInnerType.kMsgInnerContactsQuizRegisterNotify.getValue(), new d0(r0));
        i(MsgInnerType.kMsgInnerContactsQuizOfficialWelcome.getValue(), new c0(r0));
        i(MsgInnerType.kMsgInnerVoiceChatInvite.getValue(), new w1(r0));
        i(MsgInnerType.kMsgInnerRoomRedPacket.getValue(), new j1(r0));
        i(MsgInnerType.kMsgInnerPush.getValue(), new e1(r0));
        i(MsgInnerType.kMsgInnerCustomerServiceNotify.getValue(), new e0(r0));
        i(1003, new n());
        i(MsgInnerType.kMsgInnerRechargeGift.getValue(), new p0(r0));
        i(MsgInnerType.kMsgInnerRechargeWarn.getValue(), new h1(r0));
        i(MsgInnerType.kMsgInnerIMTxtPic.getValue(), new t1(r0));
        i(MsgInnerType.kMsgInnerFloating.getValue(), new h0(r0));
        i(MsgInnerType.kMsgInnerWinner.getValue(), new x1(r0));
        i(MsgInnerType.kMsgInnerChannelInvite.getValue(), new a0(r0));
        i(MsgInnerType.kMsgInnerGuideBindFBContact.getValue(), new x(r0));
        i(MsgInnerType.kMsgInnerClickTextJumpIM.getValue(), new i1(r0));
        i(MsgInnerType.kMsgInnerFriendGuide.getValue(), new j());
        i(MsgInnerType.kMsgInnerVoice.getValue(), new v1(r0));
        i(MsgInnerType.kMsgInnerBBS.getValue(), new u(r0));
        i(MsgInnerType.kMsgInnerBBSCommonNotify.getValue(), new q(r0));
        i(MsgInnerType.kMsgInnerBigEmoji.getValue(), new w(r0));
        i(MsgInnerType.kMsgInnerOfficialAccount.getValue(), new x0(r0));
        i(MsgInnerType.kMsgInnerSocialTxtPic.getValue(), new n1(r0));
        i(MsgInnerType.kMsgInnerAnchorChannelSitdownNotify.getValue(), new MsgInnerChannelSitDownNotify.a(r0));
        i(MsgInnerType.kMsgInnerFriendChannelSitdownNotify.getValue(), new MsgInnerChannelSitDownNotify.b(r0));
        i(MsgInnerType.kMsgInnerBBSNotify.getValue(), new t(r0));
        i(MsgInnerType.kMsgInnerIMImageIllegalNotify.getValue(), new r0(r0));
        i(MsgInnerType.kMsgInnerChannelNotify.getValue(), new MsgInnerChannelNotify(r0));
        i(MsgInnerType.kMsgInnerRadioPush.getValue(), new MsgInnerRadioChannelNotify(r0));
        i(MsgInnerType.kMsginnerShareSmallCard.getValue(), new m1(r0));
        i(MsgInnerType.KMsgInnerGiftwall.getValue(), new o0(r0));
        i(MsgInnerType.kMsgInnerBBSPost.getValue(), new p(r0));
        i(MsgInnerType.kMsgInnerBBSDigestPostNotify.getValue(), new s(r0));
        i(MsgInnerType.kMsgInnerRecharge.getValue(), new f1(r0));
        i(MsgInnerType.kMsgInnerFollow.getValue(), new i0(r0));
        i(MsgInnerType.kMsgInnerCertification.getValue(), new z(r0));
        i(MsgInnerType.kMsgInnerChannelMemberInivte.getValue(), new b0(r0));
        i(MsgInnerType.kMsgInnerExpressEmoji.getValue(), new m0(r0));
        i(MsgInnerType.kMsgInnerPostTagRemoved.getValue(), new d1(r0));
        i(MsgInnerType.kMsgInnerTagAdmin.getValue(), new q1(r0));
        i(MsgInnerType.kMsgInnerBbsShare.getValue(), new v(r0));
        i(MsgInnerType.kMsgInnerFriendsJoinHago.getValue(), new l0(r0));
        i(MsgInnerType.KMsgInnerFamilyRank.getValue(), new y1(r0));
        i(MsgInnerType.kMsgInnerCouples.getValue(), new v0(r0));
        i(MsgInnerType.kMsgInnerBBSLike.getValue(), new c1());
        i(1005, new z1(r0));
        i(1006, new i(r0));
        i(MsgInnerType.kMsgInnerFollowHostNotice.getValue(), new o1(r0));
        i(MsgInnerType.kMsgInnerOfficialTxtJump.getValue(), new z0(r0));
        i(MsgInnerType.kMsgInnerGift.getValue(), new n0(r0));
        i(MsgInnerType.kMsgInnerCP.getValue(), new l1(r0));
        i(MsgInnerType.kMsgSystem.getValue(), new p1(r0));
        i(MsgInnerType.kMsgInnerPushUnsealIM.getValue(), new u1());
        this.c = new w0();
    }

    public static /* synthetic */ void a() {
        f();
    }

    private com.yy.hiyo.im.base.data.c b(com.yy.hiyo.im.base.data.c r6, com.yy.hiyo.im.base.o r7) {
        if (r6 == null) goto L27;
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r7).first;
        if (r6.a() != null) goto L7;
        return r6;
    L7:
        if (r0 != null) goto L9;
    L14:
        r6.a().setUuid(r7.r());
        r6.a().setPushid(r7.j());
        r6.a().setMsgInnertype(r7.e());
        r6.a().setTags(r7.o());
        if (r7.s() == false) goto L27;
        ImMessageDBBean r1 = r6.a();
        r1.setMsgType(62);
        r1.setRevokeType(r7.k());
        if (r1.isSendByMe() == false) goto L20;
        String r8 = com.yy.base.utils.x0.k(R.string.im_revoked_msg_by_me);
    L19:
        r1.setContent(r8);
        goto L27
    L20:
        com.yy.appbase.service.g0 r9 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        UserInfoKS r2 = null;
        if (r9 == null) goto L23;
        r2 = r9.u3(r1.getUid());
    L23:
        if (r2 == null) goto L25;
        String r10 = r2.nick;
    L26:
        r8 = com.yy.base.utils.p1.o(com.yy.base.utils.x0.k(R.string.im_revoked_msg_by_other), new Object[]{r10});
        goto L19
    L25:
        r10 = "";
        goto L26
    L9:
        if (r0.has("source") == false) goto L11;
        r6.a().setSource(r0.optInt("source"));
    L11:
        int r3 = r0.optInt(RemoteMessageConst.TTL, 0);
        r6.a().setTtl(r3);
        r6.a().setFromDiscoveryPage(r0.optBoolean("isFromDiscoveryChange", false));
        if (r3 <= 0) goto L14;
        c(r3);
    L27:
        return r6;
    }

    private void c(int r6) {
        com.yy.base.logger.m.l("ImMsgParseDispatch", "checkExpiredTask ttl %d s", new Object[]{Integer.valueOf(r6)});
        com.yy.base.taskexecutor.u.X(new c(), ((long) (r6 + 30)) * 1000);
    }

    private com.yy.hiyo.im.base.data.c d(ImMessageDBBean r2, int r3) {
        com.yy.im.chatim.a r4 = this.a.get(r3);
        if (r4 == null) goto L6;
        return r4.c(r2);
    L6:
        return new com.yy.im.model.a(r2);
    }

    private com.yy.hiyo.im.base.data.c e(com.yy.hiyo.im.base.o r2, int r3) {
        com.yy.im.chatim.a r0 = this.a.get(r3);
        if (r0 == null) goto L5;
        com.yy.hiyo.im.base.data.c r4 = r0.d(r2);
    L10:
        return b(r4, r2);
    L5:
        a r5 = this.b.get(r3);
        if (r5 == null) goto L8;
        r4 = r5.a(r2);
        goto L10
    L8:
        r4 = this.c.a(r2);
        goto L10
    }

    private static /* synthetic */ void f() {
        ((com.yy.hiyo.im.session.base.c) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.c.class)).lp();
    }

    private void i(int r2, a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (this.b.get(r2) != null) goto L8;
        this.b.put(r2, r3);
        return;
    }

    public synchronized com.yy.hiyo.im.base.data.c g(ImMessageDBBean r4) {
        monitor-enter(this);
        com.yy.hiyo.im.base.data.c r0 = null;
        if (r4 != null) goto L19;
        monitor-exit(this);
        return null;
    L19:
        int r1 = r4.getMsgType();     // Catch: Throwable -> L16
        if (g.f == false) goto L20;
        r0 = d(r4, r1);     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return r0;
    L20:
        r0 = d(r4, r1);     // Catch: Exception -> L11 Throwable -> L16
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("ImMsgParseDispatch", e);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }

    public synchronized com.yy.hiyo.im.base.data.c h(com.yy.hiyo.im.base.o r8) {
        monitor-enter(this);
        com.yy.hiyo.im.base.data.c r0 = null;
        if (r8 != null) goto L21;
        monitor-exit(this);
        return null;
    L21:
        int r2 = (int) r8.e();     // Catch: Throwable -> L16
        com.yy.base.logger.m.l("ImMsgParseDispatch", "parseMsg sessionId:%s，msgInnertype:%d", new Object[]{r8.n(), Integer.valueOf(r2)});     // Catch: Throwable -> L16
        if (g.f == false) goto L19;
        r0 = e(r8, r2);     // Catch: Throwable -> L16
    L14:
        monitor-exit(this);
        return r0;
    L19:
        r0 = e(r8, r2);     // Catch: Exception -> L11 Throwable -> L16
    L11:
        e = move-exception;
        com.yy.base.logger.m.e("ImMsgParseDispatch", e);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }
}
