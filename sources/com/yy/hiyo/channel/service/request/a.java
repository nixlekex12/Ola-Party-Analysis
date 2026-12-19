package com.yy.hiyo.channel.service.request;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.yy.appbase.ui.dialog.m0;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.ChannelPermissionData;
import com.yy.hiyo.channel.base.bean.FamilyGateInfo;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.NoticeResp;
import com.yy.hiyo.channel.base.bean.n;
import com.yy.hiyo.channel.base.bean.n0;
import com.yy.hiyo.channel.base.bean.q;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.v0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.service.request.cinfo.c;
import com.yy.hiyo.channel.service.request.config.d;
import com.yy.hiyo.channel.service.request.join.e;
import com.yy.hiyo.channel.service.request.listentogether.ListenTogetherRequestManager;
import com.yy.hiyo.im.base.ChannelNoticeMessage;
import com.yy.hiyo.proto.r;
import common.Page;
import common.Result;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.mgr.GetNoticeReq;
import net.ihago.channel.srv.mgr.GetNoticeRes;
import net.ihago.channel.srv.mgr.NoticeItem;
import net.ihago.channel.srv.mgr.Notify;
import net.ihago.channel.srv.mgr.ReportBlockChannelReq;
import net.ihago.channel.srv.mgr.ReportBlockChannelRes;
import net.ihago.money.api.family.GetFamilyProfileRes;

/* JADX INFO: loaded from: classes7.dex */
public class a extends com.yy.hiyo.channel.base.a {
    private final e b;
    private final com.yy.hiyo.channel.service.request.role.a c;
    private final com.yy.hiyo.channel.service.request.cinfo.b d;
    private final d e;
    private final com.yy.hiyo.channel.service.request.msg.a f;
    private final com.yy.hiyo.channel.service.request.config.a g;
    private final com.yy.hiyo.channel.service.request.discovery.a h;
    private final c i;
    private final ListenTogetherRequestManager j;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.a$a, reason: collision with other inner class name */
    class C1720a extends com.yy.hiyo.proto.callback.d<ReportBlockChannelRes> {
        final /* synthetic */ j.f d;
        final /* synthetic */ String f;
        final /* synthetic */ long g;
        final /* synthetic */ a h;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.a$a$a, reason: collision with other inner class name */
        class RunnableC1721a implements Runnable {
            final /* synthetic */ C1720a a;

            RunnableC1721a(C1720a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                m.d("ChannelRequest", "pullBlackThisChannel Timeout!", new Object[0]);
                com.yy.hiyo.channel.base.a.o("channel/pullblack", SystemClock.uptimeMillis() - this.a.g, false, 99);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.a$a$b */
        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ C1720a c;

            b(C1720a r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                m.d("ChannelRequest", "pullBlackThisChannel netError code:%d, reason:%s!", new Object[]{Integer.valueOf(this.a), this.b});
                com.yy.hiyo.channel.base.a.o("channel/pullblack", SystemClock.uptimeMillis() - this.c.g, false, this.a);
            }
        }

        C1720a(a r1, j.f r2, String r3, long r4) {
            this.h = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        @UiThread
        @Deprecated
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((ReportBlockChannelRes) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new b(this, r3, r2));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC1721a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        @UiThread
        public /* bridge */ /* synthetic */ void l(@NonNull ReportBlockChannelRes r1, long r2, String r4) {
            n(r1, r2, r4);
        }

        @UiThread
        @Deprecated
        public void m(@Nullable ReportBlockChannelRes r2) {
            if (g.f == true) goto L6;
            return;
        L6:
            throw new RuntimeException("ChannelRequest error, use old result!");
        }

        @UiThread
        public void n(@NonNull ReportBlockChannelRes r11, long r12, String r14) {
            if (r.u(r12) == false) goto L9;
            j.f r13 = this.d;
            if (r13 == null) goto L7;
            r13.onSuccess(this.f);
        L7:
            m.l("ChannelRequest", "pullBlackThisChannel success cid:%s", new Object[]{this.f});
            long r5 = SystemClock.uptimeMillis() - this.g;
            boolean r7 = true;
        L8:
            com.yy.hiyo.channel.base.a.o("channel/pullblack", r5, r7, r12);
            return;
        L9:
            Object[] r15 = new Object[2];
            r15[0] = Long.valueOf(r12);
            Result r16 = r11.result;
            if (r16 == null) goto L12;
            String r17 = r16.errmsg;
        L13:
            r15[1] = r17;
            m.l("ChannelRequest", "pullBlackThisChannel code:%d,tips:%s", r15);
            r5 = SystemClock.uptimeMillis() - this.g;
            r7 = false;
            goto L8
        L12:
            r17 = "";
            goto L13
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<GetNoticeRes> {
        final /* synthetic */ com.yy.appbase.callback.b d;
        final /* synthetic */ long f;
        final /* synthetic */ a g;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.a$b$a, reason: collision with other inner class name */
        class RunnableC1722a implements Runnable {
            final /* synthetic */ GetNoticeRes a;
            final /* synthetic */ long b;
            final /* synthetic */ long c;
            final /* synthetic */ b d;

            /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.a$b$a$a, reason: collision with other inner class name */
            class RunnableC1723a implements Runnable {
                final /* synthetic */ List a;
                final /* synthetic */ RunnableC1722a b;

                RunnableC1723a(RunnableC1722a r1, List r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    ArrayList r0 = new ArrayList();
                    ArrayList r1 = new ArrayList();
                    Iterator r2 = this.a.iterator();
                L4:
                    if (r2.hasNext() == false) goto L11;
                    q r3 = (q) r2.next();
                    if (r3 == null) goto L4;
                    ChannelNoticeMessage r4 = com.yy.hiyo.channel.module.notice.a.h(r3, false);
                    if (r4 == null) goto L4;
                    r0.add(Long.valueOf(r4.getChannelOwnerId()));
                    r1.add(r4);
                    goto L4
                L11:
                    NoticeResp r5 = new NoticeResp();
                    RunnableC1722a r6 = this.b;
                    b r7 = r6.d;
                    r5.limit = r7.f;
                    r5.notice = r1;
                    r5.snap = r6.b;
                    r5.offset = r6.c;
                    com.yy.appbase.callback.b r8 = r7.d;
                    if (r8 == null) goto L22;
                    r8.O1(r5, new Object[0]);
                    return;
                }
            }

            RunnableC1722a(b r1, GetNoticeRes r2, long r3, long r5) {
                this.d = r1;
                this.a = r2;
                this.b = r3;
                this.c = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                GetNoticeRes r0 = this.a;
                if (r0 != null) goto L5;
                return;
            L5:
                List<NoticeItem> r1 = r0.items;
                ArrayList r2 = new ArrayList();
                Iterator<NoticeItem> r3 = r1.iterator();
            L7:
                if (r3.hasNext() == false) goto L13;
                r2.add(Notify.ADAPTER.decode(r3.next().payload));     // Catch: Exception -> L11
            L11:
                e = move-exception;
                com.yy.base.featurelog.d.b("FTChannelNotice", "parseNotify error:%s", new Object[]{e.toString()});
                goto L7
            L13:
                u.W(new RunnableC1723a(this, com.yy.hiyo.channel.service.notify.b.k(r2)));
            }
        }

        b(a r1, com.yy.appbase.callback.b r2, long r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, String r4, int r5) {
            String r6 = p1.p("getChannelNotice code:%s, reason:%s", new Object[]{Integer.valueOf(r5), r4});
            com.yy.base.featurelog.d.b("FTChannelNotice", r6, new Object[0]);
            com.yy.appbase.callback.b r7 = this.d;
            if (r7 == null) goto L5;
            r7.W8(-4, r6, new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.featurelog.d.b("FTChannelNotice", "getChannelNotice timeout", new Object[0]);
            com.yy.appbase.callback.b r0 = this.d;
            if (r0 == null) goto L5;
            r0.W8(-3, "getChannelNotice timeout", new Object[0]);
        L5:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetNoticeRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetNoticeRes r15, long r16, String r18) {
            super.l(r15, r16, r18);
            if (r.u(r16) == true) goto L8;
            String r0 = p1.p("getChannelNotice error, code:%s, msg:%s", new Object[]{Long.valueOf(r16), r18});
            com.yy.base.featurelog.d.b("FTChannelNotice", r0, new Object[0]);
            com.yy.appbase.callback.b r1 = this.d;
            if (r1 == null) goto L23;
            r1.W8(-1, r0, new Object[0]);
            return;
        L23:
            return;
        L8:
            Page r2 = r15.page;
            if (r2 != null) goto L11;
        L19:
            com.yy.appbase.callback.b r3 = this.d;
            if (r3 == null) goto L25;
            r3.W8(-2, "getChannelNotice not page or not result", new Object[0]);
            return;
        L25:
            return;
        L11:
            if (r15.result == null) goto L19;
            long r8 = r2.offset.longValue();
            long r10 = r2.snap.longValue();
            Long r6 = r2.offset;
            if (r6 != null) goto L15;
        L17:
            boolean r7 = false;
        L18:
            com.yy.base.featurelog.d.b("FTChannelNotice", "getChannelNotice success result offset:%s, snap:%s, totalCount:%s, hasMore:%b", new Object[]{r2.offset, r2.snap, r2.total, Boolean.valueOf(r7)});
            u.q(new RunnableC1722a(this, r15, r10, r8));
            return;
        L15:
            if (r6.equals(r15.page.total) == false) goto L17;
            r7 = true;
            goto L18
        }
    }

    public a() {
        this.b = new e();
        this.c = new com.yy.hiyo.channel.service.request.role.a();
        this.d = new com.yy.hiyo.channel.service.request.cinfo.b();
        this.e = new d();
        this.f = new com.yy.hiyo.channel.service.request.msg.a();
        this.g = new com.yy.hiyo.channel.service.request.config.a();
        this.h = new com.yy.hiyo.channel.service.request.discovery.a();
        this.i = new c();
        this.j = new ListenTogetherRequestManager();
    }

    public static void W(String r1, j.e r2) {
        e.a0(r1, r2, false);
    }

    public void A(String r7, String r8, long r9, l.d r11) {
        this.e.r(r7, r8, r9, r11);
    }

    public void B(String r2, n r3, com.yy.hiyo.channel.base.a.b r4) {
        this.d.I(r2, r3, r4);
    }

    public void C(long r2, long r4, long r6, com.yy.appbase.callback.b<NoticeResp> r8) {
        r.d r0 = new r.d();
        r0.b = r2;
        r0.c = r4;
        r0.a = r6;
        GetNoticeReq r3 = new GetNoticeReq.Builder().page(r.z(r0)).build();
        new m0();
        r.o().M(r3, new b(this, r8, r4));
    }

    public void D(String r2, r.d r3, com.yy.hiyo.channel.base.a.d r4) {
        this.c.D(r2, r3, r4);
    }

    public void E(String r2, r.d r3, com.yy.hiyo.channel.base.a.e r4) {
        this.c.E(r2, r3, r4);
    }

    public void F(boolean r2, com.yy.appbase.callback.b<ChannelPermissionData> r3, String r4) {
        this.g.q(r3, r2, r4);
    }

    public void G(l.e r2) {
        this.e.s(r2);
    }

    public void H(String r2, com.yy.appbase.callback.b<GetFamilyProfileRes> r3) {
        this.b.J(r2, r3);
    }

    public void I(com.yy.appbase.callback.b<Boolean> r2) {
        this.e.t(r2);
    }

    public void J(int r2, com.yy.appbase.callback.b<GroupChatClassificationData> r3) {
        this.i.c(r2, r3);
    }

    @Nullable
    public GroupChatClassificationData K(int r2) {
        return this.i.d(r2);
    }

    public void L(long r2, Page r4, com.yy.appbase.callback.b<com.yy.appbase.recommend.bean.j> r5) {
        this.h.q(r2, r4, r5);
    }

    public void M(String r2, y.e r3) {
        this.d.K(r2, r3);
    }

    public void N(com.yy.appbase.callback.b<MyJoinChannelItem> r2) {
        this.b.K(r2);
    }

    public void O(l.f r2) {
        this.b.L(r2);
    }

    public void P(String r3, r.d r4, com.yy.hiyo.channel.base.a.d r5) {
        this.c.H(r3, r4, false, r5);
    }

    public void Q(String r3, r.d r4, com.yy.hiyo.channel.base.a.d r5) {
        this.c.H(r3, r4, true, r5);
    }

    public void R(int r2, l.g r3) {
        this.j.p(r2, r3);
    }

    public void S(String r8, long r9, com.yy.hiyo.channel.base.a.c r11, boolean r12) {
        this.d.L("", r8, r9, r11, r12);
    }

    public void T(long r2, l.i r4, l.f r5) {
        this.b.P(r2, r4, r5);
    }

    public void U(String r2, n0 r3, d1.l r4) {
        this.c.I(r2, r3, r4);
    }

    public void V(String r7, long r8, j.d r10, int r11) {
        this.c.J(r7, r8, r10, r11);
    }

    public void X(String r11, j.f r12) {
        ReportBlockChannelReq r0 = new ReportBlockChannelReq.Builder().cid(r11).build();
        m.l("ChannelRequest", "pullBlackThisChannel cid:%s", new Object[]{r11});
        r.o().N(r11, r0, new C1720a(this, r12, r11, SystemClock.uptimeMillis()));
    }

    public void Y(boolean r1, boolean r2, boolean r3, List<Long> r4, d1.n r5) {
        com.yy.hiyo.channel.service.request.role.a.G(r1, r2, r3, r4, r5);
    }

    public void Z(String r2, String r3, boolean r4, com.yy.hiyo.channel.base.a.g r5) {
        this.d.Y(r2, r3, r4, r5);
    }

    public void a0(String r8, long r9, long r11, com.yy.hiyo.channel.base.a.g r13) {
        this.c.Q(r8, r9, r11, r13);
    }

    public void b0(String r2, String r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.Z(r2, r3, r4);
    }

    public void c0(String r7, int r8, String r9, int r10, com.yy.hiyo.channel.base.a.g r11) {
        this.d.a0(r7, r8, r9, r10, r11);
    }

    public void d0(String r2, int r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.b0(r2, r3, r4);
    }

    public void e0(String r2, String r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.c0(r2, r3, r4);
    }

    public void f0(String r2, String r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.d0(r2, r3, r4);
    }

    public void g0(String r2, boolean r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.f0(r2, r3, r4);
    }

    public void h0(String r8, long r9, int r11, String r12, d1.p r13) {
        this.c.S(r8, r9, r11, r12, r13);
    }

    public void i0(String r2, HashMap<Long, Integer> r3, String r4, d1.q r5) {
        this.c.T(r2, r3, r4, r5);
    }

    public void j0(String r2, String r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.g0(r2, r3, r4);
    }

    public void k0(String r2, int r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.h0(r2, r3, r4);
    }

    public void l0(String r2, int r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.i0(r2, r3, r4);
    }

    public void m0(String r9, boolean r10, double r11, double r13, com.yy.appbase.callback.b<Boolean> r15) {
        this.d.j0(r9, r10, r11, r13, r15);
    }

    public void n0(String r7, int r8, int r9, boolean r10, com.yy.hiyo.channel.base.a.g r11) {
        this.d.k0(r7, r8, r9, r10, r11);
    }

    public void o0(String r7, int r8, int r9, int r10, com.yy.hiyo.channel.base.a.g r11) {
        this.d.l0(r7, r8, r9, r10, r11);
    }

    public void p(String r2, String r3, boolean r4, d1.a r5) {
        this.c.p(r2, r3, r4, r5);
    }

    public void p0(String r2, int r3, int r4, com.yy.hiyo.channel.base.a.g r5) {
        this.d.m0(r2, r3, r4, r5);
    }

    public void q(String r7, String r8, String r9, String r10, d1.k r11) {
        this.c.z(r7, r8, r9, r10, r11);
    }

    public void q0(String r2, boolean r3, v0.g r4) {
        this.d.n0(r2, r3, r4);
    }

    public void r(String r2, FamilyGateInfo r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.B(r2, r3, r4);
    }

    public void r0(String r2, String r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.o0(r2, r3, r4);
    }

    public void s(String r2, com.yy.hiyo.channel.base.a.g r3) {
        this.d.C(r2, r3);
    }

    public void s0(String r2, String r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.p0(r2, r3, r4);
    }

    public void t(String r2) {
        this.d.D(r2);
    }

    public void t0(String r2, boolean r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.e0(r2, r3, r4);
    }

    public void u(String r2, j.b r3) {
        this.d.H(r2, r3);
    }

    public void u0(String r2, int r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.q0(r2, r3, r4);
    }

    public void v(com.yy.appbase.callback.b<List<GroupChatClassificationData>> r2) {
        this.i.a(r2);
    }

    public void v0(String r2, boolean r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.r0(r2, r3, r4);
    }

    @Nullable
    public List<GroupChatClassificationData> w() {
        return this.i.b();
    }

    public void w0(String r2, int r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.s0(r2, r3, r4);
    }

    public void x(com.yy.appbase.callback.b<List<com.yy.appbase.recommend.bean.j>> r2) {
        this.h.p(r2);
    }

    public void x0(String r2, boolean r3, com.yy.appbase.callback.b<Boolean> r4) {
        this.d.t0(r2, r3, r4);
    }

    public void y(String r2, long r3, com.yy.hiyo.channel.base.a.InterfaceC1205a r5) {
        this.c.A(r2, r3, r5);
    }

    public void y0(String r2, ArrayList<String> r3, com.yy.hiyo.channel.base.a.g r4) {
        this.d.u0(r2, r3, r4);
    }

    public void z(String r2, long r3, com.yy.hiyo.channel.base.a.f r5) {
        this.c.C(r2, r3, r5);
    }
}
