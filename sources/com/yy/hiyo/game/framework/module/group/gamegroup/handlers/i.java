package com.yy.hiyo.game.framework.module.group.gamegroup.handlers;

import biz.IMMsgItem;
import com.huawei.hms.common.internal.RequestManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelLeaveResp;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.n0;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.bean.y0;
import com.yy.hiyo.channel.base.service.b0;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.AcceptInvite;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.ApplyJoinResp;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.CommonResp;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.GroupId;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.ModifyAnnouncement;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.ModifyAvatar;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.ModifyName;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.OnlineUsers;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.OpenChannelPage;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.PullParams;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.RoleResp;
import com.yy.hiyo.game.framework.module.group.gamegroup.entity.SetRole;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.DisbandRes;
import net.ihago.channel.srv.mgr.JoinApplyRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class i extends com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c {

    @Nullable
    private com.yy.hiyo.channel.base.service.intercepter.a f;

    public static final class a implements d1.a {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        a(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void a(@Nullable String r5, int r6, @Nullable String r7, @Nullable Exception r8) {
            this.a.l(this.b, 10160, "acceptChannelInviteJoin onError cid:" + r5 + ", errorCode:" + r6 + ", errorTips:" + r7 + ", e:" + r8);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void b(@Nullable String r5, int r6) {
            this.a.l(this.b, 10165, "acceptChannelInviteJoin onFailByJoinedFrozeLimit applyCId:" + r5 + ", leftFrozeTime:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void c(@Nullable String r5, @Nullable String r6) {
            this.a.l(this.b, 10164, "acceptChannelInviteJoin onAlreadyJoined cid:" + r5 + ", inviteId:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void d(@Nullable String r5, long r6) {
            this.a.l(this.b, 10171, "acceptChannelInviteJoin onNoArrow cid:" + r5 + ", code:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void e(@Nullable String r5, @Nullable String r6) {
            this.a.l(this.b, 10163, "acceptChannelInviteJoin onFailByJoinedChannelLimit cid:" + r5 + ", inviteId:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void f(@Nullable String r5, long r6) {
            this.a.l(this.b, 10169, "acceptChannelInviteJoin onNotInChannel cid:" + r5 + ", code:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void g(@Nullable String r5, long r6) {
            this.a.l(this.b, 10170, "acceptChannelInviteJoin onOtherRejected cid:" + r5 + ", code:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void h(@Nullable String r5, long r6) {
            this.a.l(this.b, 10167, "acceptChannelInviteJoin onChannelBanned cid:" + r5 + ", code:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void i(@Nullable String r5, @Nullable String r6) {
            this.a.l(this.b, 10162, "acceptChannelInviteJoin onFailByMemberReachLimit cid:" + r5 + ", inviteId:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void j(@Nullable String r5, long r6) {
            this.a.l(this.b, 10168, "acceptChannelInviteJoin onChannelJoinBanForever cid:" + r5 + ", inviteId:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void l(@Nullable String r5, long r6) {
            this.a.l(this.b, 10166, "acceptChannelInviteJoin onChannelNoExit cid:" + r5 + ", errorCode:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void m(@Nullable String r5, @Nullable ChannelUser r6) {
            this.a.o(this.b, new CommonResp(0, null, 3, null));
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void n(@Nullable String r5, @Nullable String r6) {
            this.a.l(this.b, 10161, "acceptChannelInviteJoin onInviteAlreadyInvalidError cid:" + r5 + ", inviteId:" + r6);
        }
    }

    public static final class b implements d1.k {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        b(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void a(@Nullable String r5, int r6, @Nullable String r7, @Nullable Exception r8) {
            this.a.l(this.b, 10085, "applyJoin onError cid:" + r5 + " errorcode:" + r6 + ",  errorTips:" + r7 + ", e:" + r8);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void b(@Nullable String r4, int r5) {
            this.a.l(this.b, 10086, "applyJoin cid:" + r4 + " onHaveJoinedFamily");
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void c(@Nullable String r5) {
            this.a.l(this.b, 10085, "applyJoin cid:" + r5 + " onHaveJoinedFamily");
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void k(@Nullable String r2, @Nullable String r3, @Nullable ChannelUser r4) {
            i r5 = this.a;
            com.yy.hiyo.game.framework.module.group.gamegroup.e r6 = this.b;
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            r5.o(r6, new ApplyJoinResp(r3));
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void l(@Nullable String r5) {
            this.a.l(this.b, 10082, "applyJoin cid:" + r5 + " onFailByJoinedChannelLimit");
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void m(@Nullable String r5) {
            this.a.l(this.b, 10084, "applyJoin cid:" + r5 + " onAlreadyJoined");
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void n(@Nullable String r4, @Nullable String r5) {
            this.a.l(this.b, 1941, "applyJoin cid:" + r4 + " onFailByInOwnerBlackList");
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void o(@Nullable String r5) {
            this.a.l(this.b, 10083, "applyJoin cid:" + r5 + " onJoinBanForever");
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void p(@Nullable String r4, @NotNull JoinApplyRes r5) {
            Intrinsics.checkNotNullParameter(r5, "res");
            this.a.l(this.b, 10085, "applyJoin cid:" + r4 + " onHaveJoinedFamily");
        }

        @Override // com.yy.hiyo.channel.base.service.d1.k
        public void q(@Nullable String r5) {
            this.a.l(this.b, 10081, "applyJoin cid:" + r5 + " onFailByMemberReachLimit");
        }
    }

    public static final class c implements com.yy.hiyo.channel.base.service.j.b {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        c(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.j.b
        public void a(@Nullable String r5) {
            this.a.l(this.b, RequestManager.NOTIFY_CONNECT_SUCCESS, "channelId:" + r5 + ':' + r5 + " onFailByCannotDeleteTopChannel");
        }

        @Override // com.yy.hiyo.channel.base.service.j.b
        public void b(@Nullable String r3, @Nullable DisbandRes r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r7, "errorTips");
            this.a.l(this.b, RequestManager.NOTIFY_CONNECT_FAILED, "errorCode:" + r5 + ", errorTips:" + r7);
        }

        @Override // com.yy.hiyo.channel.base.service.j.b
        public void c(@Nullable String r5) {
            this.a.l(this.b, 10010, "channelId:" + r5 + " onFailByStillHasOthersIn");
        }

        @Override // com.yy.hiyo.channel.base.service.j.b
        public void onSuccess(@Nullable String r3) {
            if (r3 != null) goto L5;
            r3 = "";
        L5:
            GroupId r0 = new GroupId(r3);
            this.a.o(this.b, r0);
        }
    }

    public static final class d implements y.c {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        d(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r5, int r6, @Nullable String r7, @Nullable Exception r8) {
            this.a.l(this.b, 10130, "getChannelDetailInfo onError channelId:" + r5 + ", errorCode:" + r6 + ", errorTips:" + r7 + ", e:" + r8);
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r2, @Nullable ChannelDetailInfo r3) {
            this.a.o(this.b, r3);
        }
    }

    @SourceDebugExtension
    public static final class e implements d1.i {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        e(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void a(@Nullable com.yy.hiyo.channel.base.service.j r4, int r5, @Nullable String r6, @Nullable Exception r7) {
            this.a.l(this.b, 10110, "getMemberAndMasters onError channel:" + r4 + ", errorCode:" + r5 + ", e:" + r7);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.i
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r3, long r4, @Nullable List<ChannelUser> r6) {
            ArrayList r5 = new ArrayList();
            if (r6 == null) goto L8;
            Iterator<T> r7 = r6.iterator();
        L6:
            if (r7.hasNext() == false) goto L8;
            ChannelUser r8 = (ChannelUser) r7.next();
            com.yy.hiyo.game.framework.module.group.gamegroup.entity.ChannelUser r9 = new com.yy.hiyo.game.framework.module.group.gamegroup.entity.ChannelUser();
            r9.setUid(r8.uid);
            r9.setRole(r8.roleType);
            r9.setTime(r8.time);
            r9.setInviter(r8.inviter);
            String r10 = r8.remark;
            Intrinsics.checkNotNullExpressionValue(r10, "it.remark");
            r9.setRemark(r10);
            r5.add(r9);
        L8:
            this.a.o(this.b, r5);
        }
    }

    public static final class f implements d1.f {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        f(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void a(@Nullable String r5, int r6, @Nullable String r7, @Nullable Exception r8) {
            this.a.l(this.b, 10080, "channelId:" + r5 + ", errorcode:" + r6 + ", tips:" + r7 + ", e:" + r8);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.f
        public void onSuccess(@Nullable String r4, int r5) {
            i r0 = this.a;
            com.yy.hiyo.game.framework.module.group.gamegroup.e r1 = this.b;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.o(r1, new RoleResp(r5, r4));
        }
    }

    public static final class g implements d1.d {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        g(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.d
        public void a(@NotNull String r5, int r6, @NotNull String r7, @NotNull Exception r8) {
            Intrinsics.checkNotNullParameter(r5, "channel");
            Intrinsics.checkNotNullParameter(r7, "errorTips");
            Intrinsics.checkNotNullParameter(r8, "e");
            this.a.l(this.b, 10141, "getOnlineUsers error code: " + r6 + ", channel:" + r5 + ", tips:" + r7 + ", e:" + r8);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.d
        public void b(@NotNull String r11, @Nullable r.d r12, @Nullable y0 r13) {
            Intrinsics.checkNotNullParameter(r11, "channel");
            StringBuilder r14 = new StringBuilder();
            r14.append("fetchOnlineData size=");
            if (r13 == null) goto L7;
            List<Long> r0 = r13.c();
            if (r0 == null) goto L7;
            Integer r1 = Integer.valueOf(r0.size());
        L8:
            r14.append(r1);
            com.yy.base.logger.m.l("GGTAG_BaseGroupHandler", r14.toString(), new Object[0]);
            ArrayList r15 = new ArrayList();
            if (r13 != null) goto L11;
        L13:
            long r8 = 0;
            if (r12 == null) goto L16;
            long r2 = r12.c;
        L17:
            if (r12 == null) goto L19;
            long r4 = r12.b;
        L20:
            if (r12 == null) goto L22;
            long r6 = r12.a;
        L23:
            PullParams r16 = new PullParams(r2, r4, r6);
            if (r12 == null) goto L26;
            r8 = r12.d;
        L26:
            r16.setTotal(r8);
            this.a.o(this.b, new OnlineUsers(r15, r16));
            return;
        L22:
            r6 = 0;
            goto L23
        L19:
            r4 = 0;
            goto L20
        L16:
            r2 = 0;
            goto L17
        L11:
            if (r13.c() == null) goto L13;
            List<Long> r17 = r13.c();
            Intrinsics.checkNotNullExpressionValue(r17, "data.onlineUids");
            r15.addAll(r17);
        L7:
            r1 = null;
            goto L8
        }
    }

    public static final class h implements d1.l {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;
        final /* synthetic */ n0 c;

        h(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2, n0 r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void a(@Nullable String r5, int r6, @Nullable String r7, @Nullable Exception r8) {
            this.a.l(this.b, 10101, "joinChannelApprove onError, cid:" + r5 + ", applyId:" + this.c.a + ", code:" + r6 + ", tips:" + r7 + ", e:" + r8);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void b(@Nullable String r5, @Nullable String r6) {
            this.a.l(this.b, 10091, "joinChannelApprove onFailByMemberReachLimit, cid:" + r5 + ", applyId:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void c(@Nullable String r5, @Nullable String r6) {
            this.a.l(this.b, 10093, "joinChannelApprove onFailByMemberReachLimit, cid:" + r5 + ", applyId:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void d(@Nullable String r5, long r6) {
            this.a.l(this.b, 10099, "joinChannelApprove onNoArrow, cid:" + r5 + ", applyId:" + this.c.a + ", code;" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void e(@Nullable String r5, @Nullable String r6) {
            this.a.l(this.b, 10092, "joinChannelApprove onFailByMemberReachLimit, cid:" + r5 + ", applyId:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void f(@Nullable String r5, long r6) {
            this.a.l(this.b, 10097, "joinChannelApprove onNotInChannel, cid:" + r5 + ", code:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void g(@Nullable String r5, long r6) {
            this.a.l(this.b, 10098, "joinChannelApprove onOtherRejected, cid:" + r5 + ", applyId:" + this.c.a + ", code:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void h(@Nullable String r5, long r6) {
            this.a.l(this.b, 10095, "joinChannelApprove onChannelBanned, cid:" + r5 + ", applyId:" + this.c.a + ", code:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void i(@Nullable String r5, @Nullable String r6) {
            this.a.l(this.b, 10090, "joinChannelApprove onFailByMemberReachLimit, cid:" + r5 + ", applyId:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void j(@Nullable String r5, long r6) {
            this.a.l(this.b, 10096, "joinChannelApprove onChannelJoinBanForever, cid:" + r5 + ", applyId:" + this.c.a + ", code;" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void k(@Nullable String r1, @Nullable String r2, @Nullable ChannelUser r3) {
            this.a.o(this.b, this.c);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void l(@Nullable String r5, long r6) {
            this.a.l(this.b, 10094, "joinChannelApprove onChannelNoExit, cid:" + r5 + ", applyId:" + this.c.a + ", code:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void m(@Nullable String r5, long r6) {
            this.a.l(this.b, 10095, "joinChannelApprove onFailAlreadHaveFamily, cid:" + r5 + ", applyId:" + this.c.a + ", code:" + r6);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void n(@Nullable String r5, @Nullable String r6) {
            this.a.l(this.b, 10100, "joinChannelApprove onNoPermissionError, cid:" + r5 + ", applyId:" + r6);
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.group.gamegroup.handlers.i$i, reason: collision with other inner class name */
    public static final class C1846i implements com.yy.hiyo.channel.base.service.intercepter.a {
        C1846i() {
        }

        @Override // com.yy.hiyo.channel.base.service.intercepter.a
        public void a(boolean r1, @Nullable com.yy.hiyo.channel.base.service.j r2, @Nullable Runnable r3, @Nullable Runnable r4) {
            if (r4 == null) goto L5;
            r4.run();
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.intercepter.a
        public void b(boolean r1, @Nullable com.yy.hiyo.channel.base.service.j r2, @Nullable Runnable r3, @Nullable Runnable r4) {
            if (r4 == null) goto L5;
            r4.run();
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.intercepter.a
        public boolean c(@Nullable com.yy.hiyo.channel.base.service.j r1, @Nullable Runnable r2) {
            return true;
        }

        @Override // com.yy.hiyo.channel.base.service.intercepter.a
        public boolean d(@Nullable com.yy.hiyo.channel.base.service.j r1) {
            return true;
        }

        @Override // com.yy.hiyo.channel.base.service.intercepter.a
        public void e(@Nullable com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a r1) {
        }

        @Override // com.yy.hiyo.channel.base.service.intercepter.a
        public void f(boolean r1, @Nullable com.yy.hiyo.channel.base.service.j r2, @Nullable Runnable r3, @Nullable Runnable r4) {
            if (r4 == null) goto L5;
            r4.run();
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.intercepter.a
        public void g(@Nullable com.yy.hiyo.channel.base.service.intercepter.a.InterfaceC1215a r1) {
        }
    }

    public static final class j implements com.yy.hiyo.channel.base.service.j.c {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;
        final /* synthetic */ GroupId c;

        j(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2, GroupId r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void A(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10020, "onFailByOnlineLimit ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void B(@Nullable EnterParam r1, long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "resMsg");
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void C(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10029, "onFailByInviteClickMaxLimit ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void D(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "resMsg");
            this.a.l(this.b, 10172, "onModifyChannelLimit");
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void E(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10035, "onFailClientHardwareBad ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void a(@Nullable EnterParam r1, @Nullable String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 1941, "onInOwnerBlackList ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void b(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10034, "onFailEnterMultiVideoRoom ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void c(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10027, "onPrivateChannel ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void d(@Nullable String r1, @Nullable EnterParam r2, @NotNull String r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, "msgTip");
            Intrinsics.checkNotNullParameter(r6, "resMsg");
            this.a.l(this.b, 10032, "onRetryUnBannedChannel ent:" + r2 + ", cid:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void e(@Nullable EnterParam r1, @Nullable ChannelDetailInfo r2, @Nullable x r3) {
            this.a.o(this.b, this.c);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void f(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10037, "onFailChannelShowNumLimit ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void g(@Nullable EnterParam r1, @Nullable com.yy.hiyo.channel.base.bean.j r2, @NotNull String r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r3, "msgTip");
            Intrinsics.checkNotNullParameter(r6, "resMsg");
            this.a.l(this.b, 10025, "onChannelBanned ent:" + r1 + ", bannedData:" + r2);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void h(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10023, "onKickOffFrozenError ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void i(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10028, "onFailByInviteExpire ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void j(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10031, "onFailChannelAllDisBand ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void k(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10021, "onFailByNeedPassword ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void l(@Nullable EnterParam r1, @Nullable String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10053, "onNeedInvitationCode ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void m(@Nullable EnterParam r1, @Nullable String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10043, "onAgeLimit ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void n(@Nullable EnterParam r1, long r2, @Nullable String r4, long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r7, "resMsg");
            this.a.l(this.b, 10175, "onFailByBocaiNoPermit ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void o(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10036, "onFailNumberNoArrow ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void p(@Nullable EnterParam r5, int r6, @Nullable String r7, @Nullable Exception r8) {
            this.a.l(this.b, 10033, "joinChannelChat onError ent:" + r5 + ", errorCode:" + r6 + ", tips:" + r7 + ", e:" + r8);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void q(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10024, "onFailByChannelNotExist ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void r(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10022, "onFailByPasswordError ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void s(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 1900, "onInBlackList ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void t(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10038, "onFailSensitive ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void u(@Nullable EnterParam r1, @Nullable String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10174, "onSceneExpired ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void v(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10026, "onFailByPasswordTryTooFrequently ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void w(@Nullable EnterParam r1, @Nullable String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10173, "onNotScenePermit ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void x(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10030, "onFailChannelMatchFail ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void y(@Nullable EnterParam r1, @NotNull String r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "msgTip");
            Intrinsics.checkNotNullParameter(r5, "resMsg");
            this.a.l(this.b, 10023, "onCrossRegionNotAllow ent:" + r1);
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void z(@Nullable EnterParam r2, @Nullable String r3, long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, "resMsg");
            this.a.l(this.b, 10044, "onEnterLimitPopWindow ent:" + r2 + ", msg:" + r3);
        }
    }

    public static final class k implements com.yy.hiyo.channel.base.service.j.e {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        k(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void a(int r5, @Nullable String r6, @Nullable Exception r7) {
            this.a.l(this.b, 10040, "LeaveChannelChat onError code:" + r5 + ", tips:" + r6 + ", e:" + r7);
        }

        @Override // com.yy.hiyo.channel.base.service.j.e
        public void b(@Nullable String r2, @Nullable ChannelLeaveResp r3) {
            this.a.o(this.b, r3);
        }
    }

    public static final class l implements v0.d {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        l(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.d
        public void a(@Nullable String r4, boolean r5, boolean r6, @Nullable v0.h r7, @Nullable List<BaseImMsg> r8) {
            i r9 = this.a;
            com.yy.hiyo.game.framework.module.group.gamegroup.e r0 = this.b;
            com.yy.hiyo.im.r r1 = (com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class);
            if (r5 == true) goto L7;
            if (r6 == true) goto L7;
            boolean r10 = false;
        L8:
            if (r8 != null) goto L10;
        L11:
            r8 = new ArrayList();
        L12:
            r9.o(r0, r1.ek(new com.yy.hiyo.im.base.a(r10, r7, r8)));
            return;
        L10:
            if (r8.isEmpty() == false) goto L12;
        L7:
            r10 = true;
            goto L8
        }

        @Override // com.yy.hiyo.channel.base.service.v0.d
        @Nullable
        public BaseImMsg b(@Nullable String r2, @Nullable IMMsgItem r3, @Nullable ChannelPushContent r4) {
            com.yy.hiyo.channel.base.service.j r0 = this.a.f();
            if (r0 == null) goto L7;
            v0 r1 = r0.u3();
            if (r1 == null) goto L7;
            return r1.b(r2, r3, r4);
        L7:
            return null;
        }

        @Override // com.yy.hiyo.channel.base.service.v0.d
        public boolean c(@Nullable IMMsgItem r2) {
            if (r2 != null) goto L5;
            return true;
        L5:
            com.yy.hiyo.channel.base.service.j r0 = this.a.f();
            if (r0 == null) goto L10;
            v0 r1 = r0.u3();
            if (r1 == null) goto L10;
            Boolean r3 = Boolean.valueOf(r1.c(r2));
        L11:
            Intrinsics.e(r3);
            return r3.booleanValue();
        L10:
            r3 = null;
            goto L11
        }

        @Override // com.yy.hiyo.channel.base.service.v0.d
        public void onError(@Nullable String r5, int r6, @Nullable String r7) {
            this.a.l(this.b, 10150, "pull " + r5 + " msg err, code:" + r6 + ", tips:" + r7);
        }
    }

    public static final class m implements d1.p {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        m(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void a(@Nullable String r5, int r6, @Nullable String r7, @Nullable Exception r8) {
            this.a.l(this.b, 10110, "quitChannel onError channelId:" + r5 + ", errorCode:" + r6 + ", errorTips:" + r7 + ", e:" + r8);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void c(@Nullable String r5) {
            this.a.l(this.b, 10110, "quitChannel onHaveJoinedFamily cid:" + r5);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void d(@Nullable String r2, long r3, boolean r5) {
            i r4 = this.a;
            com.yy.hiyo.game.framework.module.group.gamegroup.e r6 = this.b;
            HashMap r0 = new HashMap();
            r0.put(Long.valueOf(r3), 1);
            Unit r7 = Unit.a;
            r4.o(r6, r0);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void e(@Nullable String r5) {
            this.a.l(this.b, 10110, "quitChannel onFailByJoinedLvLimit cid:" + r5);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void f() {
            this.a.l(this.b, 10110, "quitChannel onFailByMemberReachLimit");
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void g(@Nullable String r5) {
            this.a.l(this.b, 10110, "quitChannel onFailByAlreadyIsThisRole cid:" + r5);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void h(@Nullable String r5) {
            this.a.l(this.b, 10110, "quitChannel onNoPermissionError cid:" + r5);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.p
        public void i() {
            this.a.l(this.b, 10110, "quitChannel onFailByJoinedChannelLimit");
        }
    }

    public static final class n implements d1.q {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        n(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void a(@Nullable String r4, int r5, @Nullable String r6, @Nullable Exception r7) {
            this.a.l(this.b, 10110, "setRole onError channelId:" + r4 + ", errorCode:" + r5 + ", e:" + r7);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void b(@Nullable String r2, @Nullable HashMap<Long, d1.r> r3) {
            this.a.o(this.b, r3);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void c(@Nullable String r5) {
            this.a.l(this.b, 10110, "setRole onError channelId:" + r5);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.q
        public void e(@Nullable String r5) {
            this.a.l(this.b, 10110, "setRole onError channelId:" + r5);
        }
    }

    public static final class o implements y.l {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;
        final /* synthetic */ String c;

        o(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void a(@Nullable String r5, int r6, @Nullable String r7, @Nullable Exception r8) {
            this.a.l(this.b, 10072, "updateGroupAnnouncement onErrorchannelI:" + r5 + ", errorCode:" + r6 + ", errorTips:" + r7 + ", e:" + r8);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
            this.a.o(this.b, this.c);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void c() {
            this.a.l(this.b, 10071, "updateGroupAnnouncement onFailUnauthorized");
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void d() {
            b0.a(this);
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public void e() {
            this.a.l(this.b, 10070, "updateGroupAnnouncement onContainSensitiveWord");
        }

        @Override // com.yy.hiyo.channel.base.service.y.l
        public /* synthetic */ void f(String r1) {
            b0.b(this, r1);
        }
    }

    public static final class p implements y.h {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;

        p(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.h
        public void a(@Nullable String r5, int r6, @Nullable String r7, @Nullable Exception r8) {
            this.a.l(this.b, 10060, "updateGroupAvatar onErrorchannelI:" + r5 + ", errorCode:" + r6 + ", errorTips:" + r7 + ", e:" + r8);
        }

        @Override // com.yy.hiyo.channel.base.service.y.h
        public void onSuccess(@Nullable String r4) {
            i r0 = this.a;
            com.yy.hiyo.game.framework.module.group.gamegroup.e r1 = this.b;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            r0.o(r1, new ModifyAvatar(r4));
        }
    }

    public static final class q implements y.m {
        final /* synthetic */ i a;
        final /* synthetic */ com.yy.hiyo.game.framework.module.group.gamegroup.e b;
        final /* synthetic */ String c;

        q(i r1, com.yy.hiyo.game.framework.module.group.gamegroup.e r2, String r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void a(@Nullable String r5, int r6, @Nullable String r7, @Nullable Exception r8) {
            this.a.l(this.b, 10052, "updateGroupName onErrorchannelI:" + r5 + ", errorCode:" + r6 + ", errorTips:" + r7 + ", e:" + r8);
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void b(@Nullable com.yy.hiyo.channel.base.service.j r3) {
            this.a.o(this.b, this.c);
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void c(@Nullable String r5) {
            this.a.l(this.b, 10050, "updateGroupName renameLimit,msg:" + r5);
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void d() {
            this.a.l(this.b, 10172, "updateGroupName limitNoToast");
        }

        @Override // com.yy.hiyo.channel.base.service.y.m
        public void e() {
            this.a.l(this.b, 10051, "updateGroupName onContainSensitiveWord");
        }
    }

    public i() {
    }

    private final void A(String r4, com.yy.hiyo.game.framework.module.group.gamegroup.e r5) {
        PullParams r6 = (PullParams) com.yy.base.utils.json.a.j(r4, PullParams.class);
        r.d r0 = new r.d();
        r0.c = r6.getNum();
        r0.b = r6.getOffset();
        r0.a = r6.getSnap();
        com.yy.hiyo.channel.base.service.j r7 = f();
        if (r7 == null) goto L8;
        d1 r8 = r7.t3();
        if (r8 == null) goto L9;
        r8.a2(r0, new g(this, r5));
        return;
    L9:
        return;
    }

    private final void B(String r3, com.yy.hiyo.game.framework.module.group.gamegroup.e r4) {
        n0 r5 = (n0) com.yy.base.utils.json.a.j(r3, n0.class);
        com.yy.hiyo.channel.base.service.j r0 = f();
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.t5(r5, new h(this, r4, r5));
        return;
    L9:
        return;
    }

    private final void C(String r4, com.yy.hiyo.game.framework.module.group.gamegroup.e r5) {
        GroupId r6 = (GroupId) com.yy.base.utils.json.a.j(r4, GroupId.class);
        if (this.f != null) goto L5;
        this.f = new C1846i();
    L5:
        com.yy.hiyo.channel.base.service.j r0 = f();
        if (r0 == null) goto L10;
        t0 r1 = r0.D3();
        if (r1 == null) goto L10;
        r1.a3(this.f);
    L10:
        com.yy.hiyo.channel.base.service.j r2 = f();
        if (r2 == null) goto L14;
        r2.J0(EnterParam.obtain(r6.getGroupId(), 62), new j(this, r5, r6));
        return;
    }

    private final void D(String r1, final com.yy.hiyo.game.framework.module.group.gamegroup.e r2) {
        u.W(new com.yy.hiyo.game.framework.module.group.gamegroup.handlers.h(this, r2));
    }

    private static final void E(i r2, com.yy.hiyo.game.framework.module.group.gamegroup.e r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$groupRequestHandler");
        com.yy.hiyo.channel.base.service.j r0 = r2.f();
        if (r0 == null) goto L6;
        r0.Z2(new k(r2, r3));
        return;
    }

    private final void F(String r8, com.yy.hiyo.game.framework.module.group.gamegroup.e r9) {
        int r10 = EnterParam.e.g;
        OpenChannelPage r11 = (OpenChannelPage) com.yy.base.utils.json.a.j(r8, OpenChannelPage.class);
        if (r11 != null) goto L5;
    L10:
        com.yy.hiyo.channel.base.service.j r12 = f();
        if (r12 == null) goto L13;
        String r13 = r12.e();
    L14:
        String r0 = "";
        if (r13 != null) goto L17;
        r13 = "";
    L17:
        EnterParam r14 = EnterParam.obtain(r13, r10);
        com.yy.hiyo.game.framework.module.group.g r15 = g();
        if (r15 == null) goto L25;
        GameInfo r16 = r15.l();
        if (r16 == null) goto L25;
        String r17 = r16.getGid();
        if (r17 == null) goto L25;
        r0 = r17;
    L25:
        r14.inGameId = r0;
        r14.entryInfo = new EntryInfo(FirstEntType.GAME, r14.inGameId, null, 4, null);
        v.r().e(com.yy.appbase.a.d.f, r14);
        return;
    L13:
        r13 = null;
        goto L14
    L5:
        if (EnterParam.isGameOpenEntry(r11.getEntry()) == false) goto L8;
        r10 = r11.getEntry();
        goto L10
    L8:
        if (com.yy.base.g.f == false) goto L10;
        ToastUtils.q(com.yy.base.g.b, "非法entry：%d，需要开发确认！！！", r11.getEntry());
        goto L10
    }

    private final void G(String r5, com.yy.hiyo.game.framework.module.group.gamegroup.e r6) {
        if (((com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class)).Xn() == false) goto L5;
        return;
    L5:
        com.yy.hiyo.im.base.b r7 = ((com.yy.hiyo.im.r) ServiceManagerProxy.getService(com.yy.hiyo.im.r.class)).Gz(r5);
        com.yy.hiyo.channel.base.service.j r0 = f();
        if (r0 == null) goto L11;
        v0 r1 = r0.u3();
        if (r1 == null) goto L12;
        r1.N4(r7.a(), (int) r7.c(), r7.b(), new l(this, r6));
        return;
    L12:
        return;
    }

    private final void H(String r7, com.yy.hiyo.game.framework.module.group.gamegroup.e r8) {
        com.yy.hiyo.channel.base.service.j r9 = f();
        if (r9 == null) goto L8;
        d1 r0 = r9.t3();
        if (r0 == null) goto L9;
        r0.C2(com.yy.appbase.account.b.n(), 1, x(), new m(this, r8));
        return;
    L9:
        return;
    }

    private final void I(String r4, com.yy.hiyo.game.framework.module.group.gamegroup.e r5) {
        SetRole r6 = (SetRole) com.yy.base.utils.json.a.j(r4, SetRole.class);
        com.yy.hiyo.game.framework.module.group.g r0 = g();
        if (r0 == null) goto L5;
        r0.l();
    L5:
        com.yy.hiyo.channel.base.service.j r1 = f();
        if (r1 == null) goto L11;
        d1 r2 = r1.t3();
        if (r2 == null) goto L12;
        r2.w2(r6.getRoles(), x(), new n(this, r5));
        return;
    L12:
        return;
    }

    private final void J(String r5, com.yy.hiyo.game.framework.module.group.gamegroup.e r6) {
        com.yy.hiyo.channel.base.service.j r0 = f();
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.Y3(((ModifyAnnouncement) com.yy.base.utils.json.a.j(r5, ModifyAnnouncement.class)).getAnno(), true, new o(this, r6, r5));
        return;
    L9:
        return;
    }

    private final void K(String r3, com.yy.hiyo.game.framework.module.group.gamegroup.e r4) {
        com.yy.hiyo.channel.base.service.j r0 = f();
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.od(((ModifyAvatar) com.yy.base.utils.json.a.j(r3, ModifyAvatar.class)).getAvatarUrl(), new p(this, r4));
        return;
    L9:
        return;
    }

    private final void L(String r4, com.yy.hiyo.game.framework.module.group.gamegroup.e r5) {
        com.yy.hiyo.channel.base.service.j r0 = f();
        if (r0 == null) goto L8;
        y r1 = r0.x();
        if (r1 == null) goto L9;
        r1.L0(((ModifyName) com.yy.base.utils.json.a.j(r4, ModifyName.class)).getName(), new q(this, r5, r4));
        return;
    L9:
        return;
    }

    public static /* synthetic */ void s(i r0, com.yy.hiyo.game.framework.module.group.gamegroup.e r1) {
        E(r0, r1);
    }

    private final void t(String r4, com.yy.hiyo.game.framework.module.group.gamegroup.e r5) {
        AcceptInvite r6 = (AcceptInvite) com.yy.base.utils.json.a.j(r4, AcceptInvite.class);
        com.yy.hiyo.channel.base.service.j r0 = f();
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.Hd(r6.getInviteId(), r6.getAccept(), new a(this, r5));
        return;
    L9:
        return;
    }

    private final void u(String r3, com.yy.hiyo.game.framework.module.group.gamegroup.e r4) {
        com.yy.hiyo.channel.base.service.j r5 = f();
        if (r5 == null) goto L8;
        d1 r6 = r5.t3();
        if (r6 == null) goto L9;
        r6.kg(x(), new b(this, r4));
        return;
    L9:
        return;
    }

    private final void v(String r3, com.yy.hiyo.game.framework.module.group.gamegroup.e r4) {
        GroupId r5 = (GroupId) com.yy.base.utils.json.a.j(r3, GroupId.class);
        com.yy.hiyo.channel.base.service.j r0 = f();
        if (r0 == null) goto L6;
        r0.h3(r5.getGroupId(), new c(this, r4));
        return;
    }

    private final void w(String r2, com.yy.hiyo.game.framework.module.group.gamegroup.e r3) {
        com.yy.hiyo.channel.base.service.j r4 = f();
        if (r4 == null) goto L8;
        y r5 = r4.x();
        if (r5 == null) goto L9;
        r5.zb(new d(this, r3));
        return;
    L9:
        return;
    }

    private final String x() {
        com.yy.hiyo.game.framework.module.group.g r0 = g();
        if (r0 == null) goto L7;
        GameInfo r1 = r0.l();
        if (r1 == null) goto L7;
        String r2 = r1.gid;
    L9:
        if (Intrinsics.c(r2, "ludoduliyouxi_yn") == false) goto L12;
        return "65";
    L12:
        if (Intrinsics.c(r2, "diaoyu_dl") == false) goto L14;
        return "64";
    L14:
        return "0";
    L7:
        r2 = null;
        goto L9
    }

    private final void y(String r6, com.yy.hiyo.game.framework.module.group.gamegroup.e r7) {
        PullParams r8 = (PullParams) com.yy.base.utils.json.a.j(r6, PullParams.class);
        com.yy.hiyo.channel.base.service.j r0 = f();
        if (r0 == null) goto L8;
        d1 r1 = r0.t3();
        if (r1 == null) goto L9;
        r1.C9((int) r8.getNum(), (int) r8.getOffset(), new e(this, r7), r8.getAllowCache());
        return;
    L9:
        return;
    }

    private final void z(String r2, com.yy.hiyo.game.framework.module.group.gamegroup.e r3) {
        com.yy.hiyo.channel.base.service.j r4 = f();
        if (r4 == null) goto L8;
        d1 r5 = r4.t3();
        if (r5 == null) goto L9;
        r5.wd(new f(this, r3));
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c, com.yy.hiyo.game.framework.module.group.gamegroup.interfaces.b
    public void deInit() {
        com.yy.hiyo.channel.base.service.j r0 = f();
        if (r0 == null) goto L5;
        r0.Z2(null);
    L5:
        this.f = null;
        com.yy.hiyo.channel.base.service.j r1 = f();
        if (r1 == null) goto L10;
        t0 r2 = r1.D3();
        if (r2 == null) goto L10;
        r2.a3(null);
    L10:
        super.deInit();
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void k(@NotNull HashSet<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "mHandlerUris");
        r2.add("deleteChannel");
        r2.add("joinChannelChat");
        r2.add("leaveChannelChat");
        r2.add("updateGroupName");
        r2.add("updateGroupAvatar");
        r2.add("updateGroupAnnouncement");
        r2.add("getMyRole");
        r2.add("applyJoinChannel");
        r2.add("joinChannelApprove");
        r2.add("setRole");
        r2.add("getMemberAndMasters");
        r2.add("getChannelDetailInfo");
        r2.add("getOnlineUsers");
        r2.add("quitChannel");
        r2.add("pullMsg");
        r2.add("openChannelChatPage");
        r2.add("acceptChannelInviteJoin");
    }

    @Override // com.yy.hiyo.game.framework.module.group.gamegroup.handlers.c
    public void r(@Nullable String r2, @Nullable String r3, @NotNull com.yy.hiyo.game.framework.module.group.gamegroup.e r4) {
        Intrinsics.checkNotNullParameter(r4, "groupRequestHandler");
        if (r2 != null) goto L5;
        return;
    L5:
        switch(r2.hashCode()) {
            case -1621615676: goto L72;
            case -1593220195: goto L68;
            case -1177544847: goto L64;
            case -894382033: goto L60;
            case -807302220: goto L56;
            case -797042356: goto L52;
            case -745256917: goto L48;
            case -597842390: goto L44;
            case -477733740: goto L40;
            case -277657887: goto L36;
            case -226156804: goto L32;
            case -185390529: goto L28;
            case 534178008: goto L24;
            case 579412096: goto L20;
            case 635924280: goto L16;
            case 1583628558: goto L12;
            case 1984933880: goto L8;
            default: goto L93;
        };
    L93:
        return;
    L8:
        if (r2.equals("setRole") == false) goto L94;
        I(r3, r4);
        return;
    L94:
        return;
    L12:
        if (r2.equals("acceptChannelInviteJoin") == false) goto L95;
        t(r3, r4);
        return;
    L95:
        return;
    L16:
        if (r2.equals("getMyRole") == false) goto L96;
        z(r3, r4);
        return;
    L96:
        return;
    L20:
        if (r2.equals("openChannelChatPage") == false) goto L97;
        F(r3, r4);
        return;
    L97:
        return;
    L24:
        if (r2.equals("deleteChannel") == false) goto L98;
        v(r3, r4);
        return;
    L98:
        return;
    L28:
        if (r2.equals("getOnlineUsers") == false) goto L99;
        A(r3, r4);
        return;
    L99:
        return;
    L32:
        if (r2.equals("pullMsg") == false) goto L100;
        G(r3, r4);
        return;
    L100:
        return;
    L36:
        if (r2.equals("updateGroupName") == false) goto L101;
        L(r3, r4);
        return;
    L101:
        return;
    L40:
        if (r2.equals("joinChannelApprove") == false) goto L102;
        B(r3, r4);
        return;
    L102:
        return;
    L44:
        if (r2.equals("getMemberAndMasters") == false) goto L103;
        y(r3, r4);
        return;
    L103:
        return;
    L48:
        if (r2.equals("applyJoinChannel") == false) goto L104;
        u(r3, r4);
        return;
    L104:
        return;
    L52:
        if (r2.equals("getChannelDetailInfo") == false) goto L105;
        w(r3, r4);
        return;
    L105:
        return;
    L56:
        if (r2.equals("quitChannel") == false) goto L106;
        H(r3, r4);
        return;
    L106:
        return;
    L60:
        if (r2.equals("updateGroupAvatar") == false) goto L107;
        K(r3, r4);
        return;
    L107:
        return;
    L64:
        if (r2.equals("joinChannelChat") == false) goto L108;
        C(r3, r4);
        return;
    L108:
        return;
    L68:
        if (r2.equals("updateGroupAnnouncement") == false) goto L109;
        J(r3, r4);
        return;
    L109:
        return;
    L72:
        if (r2.equals("leaveChannelChat") == false) goto L110;
        D(r3, r4);
        return;
    }
}
