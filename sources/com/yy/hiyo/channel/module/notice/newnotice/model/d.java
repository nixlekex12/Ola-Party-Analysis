package com.yy.hiyo.channel.module.notice.newnotice.model;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.n0;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.im.base.ChannelNoticeMessage;
import com.yy.hiyo.im.session.base.data.ChatPageModuleData;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.AcceptMemberInviteGuestReq;
import net.ihago.channel.srv.mgr.AcceptMemberInviteGuestRes;
import net.ihago.channel.srv.mgr.ClearNoticeReq;
import net.ihago.channel.srv.mgr.ClearNoticeRes;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.ProcessNoticeReq;
import net.ihago.channel.srv.mgr.ProcessNoticeRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d {

    @NotNull
    public static final d a = null;

    @NotNull
    private static final List<Long> b = null;

    public static final class a implements d1.a {
        private boolean a;
        final /* synthetic */ Function1<Integer, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        a(boolean r1, Function1<? super Integer, Unit> r2) {
            this.b = r2;
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void a(@NotNull String r3, int r4, @NotNull String r5, @NotNull Exception r6) {
            Intrinsics.checkNotNullParameter(r3, "cId");
            Intrinsics.checkNotNullParameter(r5, "errorTips");
            Intrinsics.checkNotNullParameter(r6, "e");
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole onError, cid:%s, errorCode:%s, errorTips:%s", new Object[]{r3, Integer.valueOf(r4), r5});
            if (r4 != ECode.INVITE_EXPIRE.getValue()) goto L5;
            this.b.invoke(3);
            return;
        L5:
            d.b(d.a, r4);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void b(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "applyCId");
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole onFailByJoinedFrozeLimit, applyCId:%s, leftFrozeTime:%s", new Object[]{r5, Integer.valueOf(r6)});
            int r7 = (int) s1.d.a(r6);
            if (r7 > 0) goto L5;
            r7 = 1;
        L5:
            ToastUtils.q(g.b, x0.l(R.string.tips_join_family_froze, new Object[]{Integer.valueOf(r7)}), 0);
            this.b.invoke(-2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void c(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            Intrinsics.checkNotNullParameter(r4, "inviteId");
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole onFailByJoinedChannelLimit, cid:%s, inviteId:%s", new Object[]{r3, r4});
            ToastUtils.l(g.b, R.string.tips_channel_notice_still_in_channel);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void d(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole onNoArrow, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_channel_notice_no_arrow);
            this.b.invoke(-2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void e(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            Intrinsics.checkNotNullParameter(r4, "inviteId");
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole onFailByJoinedChannelLimit, cid:%s, inviteId:%s", new Object[]{r3, r4});
            ToastUtils.l(g.b, R.string.tips_channel_notice_join_num_limit);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void f(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole onNotInChannel, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_channel_notice_not_in_channel);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void g(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole onOtherRejected, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_channel_notice_other_rejected);
            this.b.invoke(-2);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void h(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole onChannelBanned, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_channel_has_been_ban);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void i(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            Intrinsics.checkNotNullParameter(r4, "inviteId");
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole onFailByMemberReachLimit, cid:%s, inviteId:%s", new Object[]{r3, r4});
            ToastUtils.l(g.b, R.string.tips_channel_notice_num_limit);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void j(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole onChannelJoinBanForever, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_channel_notice_join_ban_forver);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void l(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole onChannelNoExit, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_channel_not_exist);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void m(@NotNull String r3, @NotNull ChannelUser r4) {
            Intrinsics.checkNotNullParameter(r3, "cId");
            Intrinsics.checkNotNullParameter(r4, "user");
            int r5 = 1;
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole success, accept:%s", new Object[]{Boolean.valueOf(this.a)});
            if (this.a == false) goto L5;
            r5 = 2;
        L5:
            this.b.invoke(Integer.valueOf(r5));
            z.i().l(y.b(com.yy.appbase.notify.a.M, Boolean.valueOf(this.a)));
        }

        @Override // com.yy.hiyo.channel.base.service.d1.a
        public void n(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "cId");
            Intrinsics.checkNotNullParameter(r4, "inviteId");
            com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole onInviteAlreadyInvalidError, cid:%s, inviteId:%s", new Object[]{r3, r4});
            ToastUtils.l(g.b, R.string.tips_channel_notice_already_changed);
        }
    }

    public static final class b implements d1.l {
        private boolean a;
        final /* synthetic */ Function1<Integer, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        b(boolean r1, Function1<? super Integer, Unit> r2) {
            this.b = r2;
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void a(@NotNull String r3, int r4, @NotNull String r5, @NotNull Exception r6) {
            Intrinsics.checkNotNullParameter(r3, "cId");
            Intrinsics.checkNotNullParameter(r5, "errorTips");
            Intrinsics.checkNotNullParameter(r6, "e");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onError, cid:%s, errorCode:%s, errorTips:%s", new Object[]{r3, Integer.valueOf(r4), r5});
            if (r4 != ECode.INVITE_EXPIRE.getValue()) goto L5;
            Function1<Integer, Unit> r7 = this.b;
            int r8 = 3;
        L6:
            r7.invoke(r8);
            return;
        L5:
            d.b(d.a, r4);
            r7 = this.b;
            r8 = -1;
            goto L6
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void b(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "cId");
            Intrinsics.checkNotNullParameter(r4, "applyId");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onApplyAlreadyInvalidError, cid:%s, applyId:%s", new Object[]{r3, r4});
            ToastUtils.l(g.b, R.string.tips_channel_notice_already_changed);
            this.b.invoke(-1);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void c(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "cId");
            Intrinsics.checkNotNullParameter(r4, "applyId");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onAlreadyJoined, cid:%s, applyId:%s", new Object[]{r3, r4});
            ToastUtils.l(g.b, R.string.tips_channel_notice_still_in_channel);
            this.b.invoke(-1);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void d(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onNoArrow, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_channel_notice_no_arrow);
            this.b.invoke(-1);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void e(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "cId");
            Intrinsics.checkNotNullParameter(r4, "applyId");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onFailByJoinedChannelLimit, cid:%s, applyId:%s", new Object[]{r3, r4});
            ToastUtils.l(g.b, R.string.tips_channel_notice_join_num_limit);
            this.b.invoke(-1);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void f(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onNotInChannel, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_channel_notice_not_in_channel);
            this.b.invoke(-1);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void g(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onOtherRejected, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_channel_notice_other_rejected);
            this.b.invoke(-1);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void h(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onChannelBanned, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_channel_has_been_ban);
            this.b.invoke(-1);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void i(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "cId");
            Intrinsics.checkNotNullParameter(r4, "applyId");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onFailByMemberReachLimit, cid:%s, applyId:%s", new Object[]{r3, r4});
            ToastUtils.l(g.b, R.string.tips_channel_notice_num_limit);
            this.b.invoke(-1);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void j(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onChannelJoinBanForever, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_channel_notice_join_ban_forver);
            this.b.invoke(-1);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void k(@NotNull String r2, @NotNull String r3, @NotNull ChannelUser r4) {
            Intrinsics.checkNotNullParameter(r2, "cId");
            Intrinsics.checkNotNullParameter(r3, "applyId");
            Intrinsics.checkNotNullParameter(r4, "user");
            int r5 = 1;
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply success, accept:%s", new Object[]{Boolean.valueOf(this.a)});
            if (this.a == false) goto L5;
            r5 = 2;
        L5:
            this.b.invoke(Integer.valueOf(r5));
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void l(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onChannelNoExit, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_channel_not_exist);
            this.b.invoke(-1);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void m(@NotNull String r3, long r4) {
            Intrinsics.checkNotNullParameter(r3, "cid");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onFailAlreadHaveFamily, cid:%s, code:%s", new Object[]{r3, Long.valueOf(r4)});
            ToastUtils.l(g.b, R.string.tips_already_in_other_family);
            this.b.invoke(-1);
        }

        @Override // com.yy.hiyo.channel.base.service.d1.l
        public void n(@NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r3, "cId");
            Intrinsics.checkNotNullParameter(r4, "applyId");
            com.yy.base.featurelog.d.b("FTChannelNotice", "apply onNoPermissionError, cid:%s, applyId:%s", new Object[]{r3, r4});
            ToastUtils.l(g.b, R.string.tips_channel_notice_no_permit);
            this.b.invoke(-1);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<ClearNoticeRes> {
        final /* synthetic */ Function0<Unit> d;

        c(Function0<Unit> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            ToastUtils.l(g.b, R.string.check_network_and_retry);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            ToastUtils.l(g.b, R.string.check_network_and_retry);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ClearNoticeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ClearNoticeRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.l(r2, r3, r5);
            if (r.u(r3) == true) goto L6;
            ToastUtils.l(g.b, R.string.check_network_and_retry);
            return;
        L6:
            ToastUtils.l(g.b, R.string.tips_channel_notice_finish_clean);
            this.d.invoke();
            z.i().l(y.b(com.yy.appbase.notify.a.L, new ChannelNoticeMessage()));
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.notice.newnotice.model.d$d, reason: collision with other inner class name */
    public static final class C1428d extends com.yy.hiyo.proto.callback.d<AcceptMemberInviteGuestRes> {
        private boolean d;
        final /* synthetic */ Function1<Integer, Unit> f;

        /* JADX WARN: Multi-variable type inference failed */
        C1428d(boolean r1, Function1<? super Integer, Unit> r2) {
            this.f = r2;
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @NotNull String r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "reason");
            ToastUtils.l(g.b, R.string.check_network_and_retry);
            this.f.invoke(-2);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r2) {
            ToastUtils.l(g.b, R.string.check_network_and_retry);
            this.f.invoke(-2);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(AcceptMemberInviteGuestRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull AcceptMemberInviteGuestRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            super.l(r2, r3, r5);
            if (r.u(r3) == true) goto L5;
            this.f.invoke(-1);
            ToastUtils.l(g.b, R.string.check_network_and_retry);
            return;
        L5:
            if (this.d == false) goto L7;
            int r4 = 2;
        L8:
            this.f.invoke(Integer.valueOf(r4));
            return;
        L7:
            r4 = 1;
            goto L8
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.d<ProcessNoticeRes> {
        e() {
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(ProcessNoticeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull ProcessNoticeRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
        }
    }

    static {
        a = new d();
        b = new ArrayList();
    }

    private d() {
    }

    private final void a(ChannelNoticeMessage r4, boolean r5, Function1<? super Integer, Unit> r6) {
        com.yy.base.featurelog.d.b("FTChannelNotice", "acceptRole, accept:%s", new Object[]{Boolean.valueOf(r5)});
        ((l) ServiceManagerProxy.getService(l.class)).tm(r4.getChannelId()).t3().Hd(r4.getSetId(), r5, new a(r5, r6));
    }

    public static final /* synthetic */ void b(d r0, int r1) {
        r0.l(r1);
    }

    private final void c(ChannelNoticeMessage r4, boolean r5, Function1<? super Integer, Unit> r6) {
        com.yy.base.featurelog.d.b("FTChannelNotice", "apply, accept:%s", new Object[]{Boolean.valueOf(r5)});
        n0 r0 = new n0();
        r0.b = r5;
        r0.a = r4.getApplyId();
        r0.c = "";
        ((l) ServiceManagerProxy.getService(l.class)).tm(r4.getChannelId()).t3().t5(r0, new b(r5, r6));
    }

    private final void f(ChannelNoticeMessage r3, boolean r4, Function1<? super Integer, Unit> r5) {
        AcceptMemberInviteGuestReq r6 = new AcceptMemberInviteGuestReq.Builder().accept(Boolean.valueOf(r4)).set_id(r3.getSetId().toString()).build();
        r.o().M(r6, new C1428d(r4, r5));
    }

    private final void l(int r2) {
        if (r2 != ECode.CHANNEL_BANNED.getValue()) goto L7;
        Context r3 = g.b;
        int r0 = R.string.tips_channel_has_been_ban;
    L5:
        ToastUtils.l(r3, r0);
        return;
    L7:
        if (r2 != ECode.CHANNEL_NOT_EXISTS.getValue()) goto L10;
        r3 = g.b;
        r0 = R.string.tips_channel_not_exist;
        goto L5
    L10:
        if (r2 != ECode.JOIN_BAN_FOREVER.getValue()) goto L13;
        r3 = g.b;
        r0 = R.string.tips_channel_notice_join_ban_forver;
        goto L5
    L13:
        if (r2 != ECode.NOT_IN_CHANNEL.getValue()) goto L16;
        r3 = g.b;
        r0 = R.string.tips_channel_notice_not_in_channel;
        goto L5
    L16:
        if (r2 != ECode.OTHER_REJECTED.getValue()) goto L19;
        r3 = g.b;
        r0 = R.string.tips_channel_notice_other_rejected;
        goto L5
    L19:
        if (r2 != ECode.NO_ARROW.getValue()) goto L21;
        r3 = g.b;
        r0 = R.string.tips_channel_notice_no_arrow;
        goto L5
    L21:
        r3 = g.b;
        r0 = R.string.check_network_and_retry;
        goto L5
    }

    public final void d(long r2, long r4, @NotNull Function0<Unit> r6) {
        Intrinsics.checkNotNullParameter(r6, "cb");
        ClearNoticeReq r3 = new ClearNoticeReq.Builder().min_seqid(Long.valueOf(r4)).max_seqid(Long.valueOf(r2)).build();
        r.o().M(r3, new c(r6));
    }

    public final void e(@NotNull ChannelNoticeMessage r3, boolean r4, @NotNull Function1<? super Integer, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "item");
        Intrinsics.checkNotNullParameter(r5, "cb");
        if (r3.getType() != 1) goto L7;
        a(r3, r4, r5);
        com.yy.hiyo.channel.cbase.channelhiido.a r6 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        String r7 = "5";
    L5:
        r6.C2(r7);
        return;
    L7:
        if (r3.getType() != 2) goto L10;
        c(r3, r4, r5);
        r6 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
        r7 = "3";
        goto L5
    L10:
        if (r3.getType() != 7) goto L14;
        f(r3, r4, r5);
        return;
    }

    public final void g(@NotNull String r5, @Nullable String r6) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        EnterParam r7 = EnterParam.obtain(r5, 22, r6);
        r7.entryInfo = new EntryInfo(FirstEntType.IM, "5", "-1");
        r0.obj = r7;
        v.r().v(r0);
    }

    public final void h(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.CHANNEL_ID);
        ChatPageModuleData r0 = ((com.yy.hiyo.im.session.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.im.session.base.service.a.class)).a();
        com.yy.hiyo.im.session.base.data.a r1 = new com.yy.hiyo.im.session.base.data.a(3, true);
        r1.g(r5);
        r0.setEnterChannelTabParam(r1);
    }

    public final void i() {
        Iterator<T> r0 = b.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        long r1 = ((Number) r0.next()).longValue();
        a.j(r1);
        goto L4
    }

    public final void j(long r2) {
        ProcessNoticeReq.Builder r0 = new ProcessNoticeReq.Builder();
        r0.seqids = kotlin.collections.r.e(Long.valueOf(r2));
        r.o().M(r0.build(), new e());
    }

    public final void k(long r3) {
        List<Long> r0 = b;
        if (r0.contains(Long.valueOf(r3)) == false) goto L5;
        return;
    L5:
        r0.add(Long.valueOf(r3));
    }
}
