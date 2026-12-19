package com.yy.hiyo.im.session;

import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.live.party.R;
import com.yy.appbase.data.BbsNoticeDBBean;
import com.yy.appbase.data.ChatSessionDBBean;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.SubAccountDBBean;
import com.yy.appbase.data.UserOnlineDBBean;
import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.kvomodule.BaseModuleData;
import com.yy.appbase.kvomodule.module.ImModule;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.opt.thread.ThreadProxyConfig;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.hiyo.game.base.config.GamePublicConfig;
import com.yy.hiyo.im.session.base.data.GameHistoryData;
import com.yy.hiyo.im.session.model.ChannelEntranceSession;
import com.yy.hiyo.im.session.model.ChatSession;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.ihago.base.api.subaccount.SAType;
import net.ihago.channel.srv.callact.ActInfo;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class i0 extends com.yy.appbase.kvomodule.c<ImModuleData> implements ImModule, com.yy.hiyo.im.session.interfaces.f {
    private com.yy.hiyo.im.session.h.a A;
    private j1 B;
    private final Runnable C;
    private androidx.lifecycle.u<com.yy.hiyo.channel.base.bean.family.b> D;
    private final androidx.lifecycle.u<List<ActInfo>> E;
    private boolean h;
    private boolean i;
    private com.yy.base.event.kvo.helper.a j;
    private com.yy.hiyo.im.session.localpush.d k;
    private LiveData<Map<Long, UserOnlineDBBean>> l;
    private final Map<Long, UserOnlineDBBean> m;
    private final androidx.lifecycle.u<Map<Long, UserOnlineDBBean>> n;
    private com.yy.hiyo.im.session.b o;
    private com.yy.hiyo.im.session.b p;
    private com.yy.hiyo.im.session.b q;
    private List<WeakReference<com.yy.appbase.kvomodule.callback.a>> r;
    private List<WeakReference<ImModule.a>> s;
    private androidx.lifecycle.u t;
    private final com.yy.base.taskexecutor.g u;
    private List<ChatSession> v;
    private int w;
    private com.yy.hiyo.im.session.bean.c x;
    private com.yy.hiyo.im.session.bean.c y;
    private com.yy.hiyo.im.session.bean.c z;

    class a implements Runnable {
        final /* synthetic */ com.yy.appbase.service.o a;
        final /* synthetic */ ChatSession b;
        final /* synthetic */ i0 c;

        a(i0 r1, com.yy.appbase.service.o r2, ChatSession r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.data.j r0 = this.a.Pk(ChatSessionDBBean.class);
            if (r0 == null) goto L6;
            r0.U(this.b.k(), true);
            return;
        }
    }

    class b implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ i0 b;

        b(i0 r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.service.o r0 = (com.yy.appbase.service.o) this.b.z0().U(com.yy.appbase.service.o.class);
            if (r0 != null) goto L6;
            return;
        L6:
            if (r.f(this.a) == false) goto L8;
            return;
        L8:
            ArrayList r1 = new ArrayList();
            Iterator r2 = this.a.iterator();
        L10:
            if (r2.hasNext() == false) goto L14;
            ChatSessionDBBean r3 = ((ChatSession) r2.next()).k();
            if (r3 == null) goto L10;
            r1.add(r3);
            goto L10
        L14:
            com.yy.appbase.data.j r4 = r0.Pk(ChatSessionDBBean.class);
            if (r4 == null) goto L23;
            r4.V(r1, true);
            return;
        }
    }

    class c implements Runnable {
        final /* synthetic */ com.yy.hiyo.im.session.model.e0 a;
        final /* synthetic */ i0 b;

        c(i0 r1, com.yy.hiyo.im.session.model.e0 r2) {
            this.b = r1;
            this.a = r2;
        }

        public static /* synthetic */ void a(c r0, ChatSession r1, String r2, ArrayList r3) {
            r0.f(r1, r2, r3);
        }

        public static /* synthetic */ void b(c r0, ChatSession r1) {
            r0.d(r1);
        }

        public static /* synthetic */ void c(c r0, ArrayList r1, String r2, ChatSession r3) {
            r0.e(r1, r2, r3);
        }

        private /* synthetic */ void d(ChatSession r3) {
            i0.q1(this.b, r3, false);
            this.b.q0(r3);
        }

        private /* synthetic */ void e(ArrayList r3, String r4, final ChatSession r5) {
            Iterator r6 = r3.iterator();
        L4:
            if (r6.hasNext() == false) goto L12;
            ImMessageDBBean r0 = (ImMessageDBBean) r6.next();
            if (r0.isSendByMe() == false) goto L4;
            if (p1.G(r4) == false) goto L4;
            if (r4.equals(r0.getSessionId()) == false) goto L4;
            boolean r7 = true;
        L13:
            if (r7 == true) goto L24;
            com.yy.base.taskexecutor.u.W(new l0(this, r5));
            return;
        L24:
            return;
        L12:
            r7 = false;
            goto L13
        }

        private /* synthetic */ void f(final ChatSession r3, final String r4, final ArrayList r5) {
            if (r5 != null) goto L4;
        L7:
            i0.q1(this.b, r3, true);
            return;
        L4:
            if (r5.isEmpty() == true) goto L7;
            i0.x1(this.b, new k0(this, r5, r4, r3));
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.appbase.service.o r0 = (com.yy.appbase.service.o) ServiceManagerProxy.d().U(com.yy.appbase.service.o.class);
            if (r0 != null) goto L5;
            return;
        L5:
            com.yy.appbase.data.j r1 = r0.Pk(ImMessageDBBean.class);
            if (r1 != null) goto L8;
            return;
        L8:
            final com.yy.hiyo.im.session.model.e0 r2 = this.a;
            final String r3 = r2.getSessionId();
            r1.F(new j0(this, r2, r3));
        }
    }

    class d implements Runnable {
        final /* synthetic */ com.yy.hiyo.im.session.h a;
        final /* synthetic */ ChatSession b;
        final /* synthetic */ Map c;
        final /* synthetic */ long d;
        final /* synthetic */ i0 f;

        d(i0 r1, com.yy.hiyo.im.session.h r2, ChatSession r3, Map r4, long r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.n(this.b, (UserOnlineDBBean) this.c.get(Long.valueOf(this.d)));
        }
    }

    class e extends com.yy.hiyo.im.session.b {
        final /* synthetic */ i0 c;

        e(i0 r1, int r2) {
            this.c = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.im.session.b
        void b() {
            c(0, R.layout.im_session_wemeet_item);
        }
    }

    class f extends com.yy.hiyo.im.session.b {
        final /* synthetic */ i0 c;

        f(i0 r1, int r2) {
            this.c = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.im.session.b
        void b() {
            c(0, R.layout.im_session_item_v2);
            c(1, R.layout.im_session_ad_item);
            c(2, R.layout.im_channel_entrace_session_item_v2);
        }
    }

    class g extends com.yy.hiyo.im.session.b {
        final /* synthetic */ i0 c;

        g(i0 r1, int r2) {
            this.c = r1;
            super(r2);
        }

        @Override // com.yy.hiyo.im.session.b
        void b() {
            c(0, R.layout.im_panel_singlechat_session_item);
            c(1, R.layout.im_session_ad_item);
            c(2, R.layout.im_channel_entrace_session_item_v2);
        }
    }

    class h extends com.yy.hiyo.im.session.bean.c<List<ChatSession>> {
        private Runnable b;
        final /* synthetic */ i0 c;

        h(i0 r1) {
            this.c = r1;
            this.b = new m0(this);
        }

        public static /* synthetic */ void c(h r0) {
            r0.d();
        }

        private /* synthetic */ void d() {
            g(i0.c1(this.c), i0.e1(this.c));
        }

        private void g(List<ChatSession> r6, int r7) {
            boolean r1 = true;
            if (r6 != null) goto L5;
        L15:
            ChatSession<Object> r8 = this.c.U1("-3");
            if (r8 == null) goto L18;
            i0.q1(this.c, r8, true);
            com.yy.base.logger.m.l("ImModuleImpl", "stranger session empty and remove exist", new Object[0]);
            return;
        L18:
            com.yy.base.logger.m.l("ImModuleImpl", "stranger session empty and entrance not exist", new Object[0]);
            return;
        L5:
            if (r6.isEmpty() == true) goto L15;
            if (r6.size() == (r7 + 1)) goto L11;
            r1 = false;
        L11:
            ArrayList r9 = new ArrayList(r6);
            ChatSession<Object> r10 = this.c.U1("-3");
            if (r10 != null) goto L14;
            com.yy.hiyo.im.session.model.f0 r11 = new com.yy.hiyo.im.session.model.f0(new com.yy.hiyo.im.session.model.g0(r9));
            i0.y1(this.c, r1);
            this.c.m(r11);
            com.yy.base.logger.m.l("ImModuleImpl", "stranger session null and append entrance", new Object[0]);
            return;
        L14:
            i0.z1(this.c, r10, r9);
            i0.y1(this.c, r1);
            i0.A1(this.c);
            com.yy.base.logger.m.l("ImModuleImpl", "stranger session not empty and update entrance", new Object[0]);
        }

        @Override // com.yy.hiyo.im.session.bean.c
        public /* bridge */ /* synthetic */ void a(List<ChatSession> r1, int r2) {
            e(r1, r2);
        }

        @Override // com.yy.hiyo.im.session.bean.c
        public /* bridge */ /* synthetic */ int b(List<ChatSession> r1) {
            return f(r1);
        }

        public void e(List<ChatSession> r3, int r4) {
            i0.d1(this.c, r3);
            i0.g1(this.c, r4);
            com.yy.base.taskexecutor.u.Y(this.b);
            com.yy.base.taskexecutor.u.X(this.b, 300);
        }

        public int f(List<ChatSession> r1) {
            if (r1 != null) goto L6;
            return 0;
        L6:
            return r1.size();
        }
    }

    class i extends com.yy.hiyo.im.session.bean.c<com.yy.hiyo.im.session.base.data.d> {
        final /* synthetic */ i0 b;

        i(i0 r1) {
            this.b = r1;
        }

        @Override // com.yy.hiyo.im.session.bean.c
        public /* bridge */ /* synthetic */ void a(com.yy.hiyo.im.session.base.data.d r1, int r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.im.session.bean.c
        public /* bridge */ /* synthetic */ int b(com.yy.hiyo.im.session.base.data.d r1) {
            return d(r1);
        }

        public void c(com.yy.hiyo.im.session.base.data.d r8, int r9) {
            com.yy.base.logger.m.l("ImModuleImpl", "game history begin oldSize=%s", new Object[]{Integer.valueOf(r9)});
            if (r8 != null) goto L8;
            ChatSession<Object> r10 = this.b.U1("-13");
            if (r10 == null) goto L7;
            i0.q1(this.b, r10, true);
            com.yy.base.logger.m.l("ImModuleImpl", "game history session empty and remove exist", new Object[0]);
            return;
        L7:
            com.yy.base.logger.m.l("ImModuleImpl", "game history session empty and entrance not exist", new Object[0]);
            return;
        L8:
            List r0 = new ArrayList(2);
            ChatSession<Object> r1 = this.b.U1("-13");
            r8.a();
            if (r8.a().size() <= 0) goto L19;
            Iterator<String> r4 = r8.a().iterator();
        L12:
            if (r4.hasNext() == false) goto L19;
            String r5 = r4.next();
            if (r5.isEmpty() == true) goto L12;
            if (r0.contains(r5) == true) goto L12;
            r0.add(r5);
        L19:
            if ((r1 instanceof com.yy.hiyo.im.session.model.p) == true) goto L21;
        L32:
            ArrayList r6 = new ArrayList(2);
            if (r0.size() <= 2) goto L35;
            r0 = r0.subList(0, 2);
        L35:
            r6.addAll(r0);
            if (r1 != null) goto L38;
            com.yy.hiyo.im.session.model.p r2 = new com.yy.hiyo.im.session.model.p(new com.yy.hiyo.im.session.model.o(r6));
            i0.B1(this.b, r2);
            this.b.m(r2);
            i0.A1(this.b);
            com.yy.base.logger.m.l("ImModuleImpl", "game history session null and append entrance", new Object[0]);
            return;
        L38:
            i0.C1(this.b, r1, r6, Math.max(r8.b(), 0) + Math.max(r1.E(), 0));
            i0.B1(this.b, r1);
            i0.A1(this.b);
            com.yy.base.logger.m.l("ImModuleImpl", "game history session not empty and update entrance", new Object[0]);
            return;
        L21:
            if (r0.size() >= 2) goto L32;
            List<String> r7 = ((com.yy.hiyo.im.session.model.p) r1).q().a();
            if (r7 == null) goto L32;
            if (r7.isEmpty() == true) goto L32;
            Iterator<String> r11 = r7.iterator();
        L28:
            if (r11.hasNext() == false) goto L32;
            String r12 = r11.next();
            if (r0.contains(r12) == true) goto L28;
            r0.add(r12);
            goto L28
        }

        public int d(com.yy.hiyo.im.session.base.data.d r1) {
            return 0;
        }
    }

    class j extends com.yy.hiyo.im.session.bean.c<List<ChatSession>> {
        final /* synthetic */ i0 b;

        j(i0 r1) {
            this.b = r1;
        }

        @Override // com.yy.hiyo.im.session.bean.c
        public /* bridge */ /* synthetic */ void a(List<ChatSession> r1, int r2) {
            c(r1, r2);
        }

        @Override // com.yy.hiyo.im.session.bean.c
        public /* bridge */ /* synthetic */ int b(List<ChatSession> r1) {
            return d(r1);
        }

        public void c(List<ChatSession> r7, int r8) {
            boolean r0 = true;
            com.yy.base.logger.m.l("ImModuleImpl", "game public begin oldSize=%s", new Object[]{Integer.valueOf(r8)});
            if (this.b.U1("-8") == null) goto L6;
            this.b.w("-8");
            com.yy.base.logger.m.l("ImModuleImpl", "delete oldOfficialEntrance", new Object[0]);
        L6:
            if (r7 != null) goto L8;
        L28:
            ChatSession<Object> r9 = this.b.U1("-6");
            if (r9 == null) goto L31;
            i0.q1(this.b, r9, true);
            com.yy.base.logger.m.l("ImModuleImpl", "game public session empty and remove exist", new Object[0]);
            return;
        L31:
            com.yy.base.logger.m.l("ImModuleImpl", "game public session empty and entrance not exist", new Object[0]);
            return;
        L8:
            if (r7.isEmpty() == true) goto L28;
            int r4 = r7.size();
            if (i0.D1(this.b, r4) == true) goto L20;
            com.yy.base.logger.m.l("ImModuleImpl", "gamePublicSessionsObs not isShowGamePublicEntrance", new Object[0]);
            if (this.b.U1("-6") == null) goto L18;
            com.yy.base.logger.m.l("ImModuleImpl", "gamePublicSessionsObs delete", new Object[0]);
            this.b.w("-6");
            Iterator<ChatSession> r10 = r7.iterator();
        L16:
            if (r10.hasNext() == false) goto L34;
            ChatSession r11 = r10.next();
            i0 r1 = this.b;
            i0.f1(r1, ((ImModuleData) i0.E1(r1)).normalChatSessions, r11);
            goto L16
        L34:
            return;
        L18:
            return;
        L20:
            if (r4 == (r8 + 1)) goto L23;
            r0 = false;
        L23:
            ArrayList r12 = new ArrayList(r7);
            ChatSession<Object> r13 = this.b.U1("-6");
            if (r13 != null) goto L26;
            com.yy.hiyo.im.session.model.r r14 = new com.yy.hiyo.im.session.model.r(new com.yy.hiyo.im.session.model.s(r12));
            i0.h1(this.b, r0);
            this.b.m(r14);
            com.yy.base.logger.m.l("ImModuleImpl", "game public session not empty and append entrance", new Object[0]);
        L27:
            i0 r15 = this.b;
            i0.k1(r15, ((ImModuleData) i0.j1(r15)).normalChatSessions, "4");
            i0 r16 = this.b;
            i0.k1(r16, ((ImModuleData) i0.l1(r16)).normalChatSessions, "5");
            return;
        L26:
            i0.i1(this.b, r13, r12);
            i0.h1(this.b, r0);
            i0.A1(this.b);
            com.yy.base.logger.m.l("ImModuleImpl", "game public session not empty and update entrance", new Object[0]);
            goto L27
        }

        public int d(List<ChatSession> r1) {
            if (r1 != null) goto L6;
            return 0;
        L6:
            return r1.size();
        }
    }

    class k implements com.yy.hiyo.im.session.h.a {
        final /* synthetic */ i0 a;

        class a extends r.a<ChatSession> {
            final /* synthetic */ k a;

            a(k r1) {
                this.a = r1;
            }

            @Override // com.yy.base.utils.r.a
            public /* bridge */ /* synthetic */ boolean b(ChatSession r1) {
                return c(r1);
            }

            public boolean c(ChatSession r1) {
                return r1 instanceof ChannelEntranceSession;
            }
        }

        k(i0 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void a(List<Object> r2) {
            this.a.F2(r2);
        }

        @Override // com.yy.hiyo.im.session.h.a
        public ChatSession<Object> b(@NotNull String r2) {
            return this.a.U1(r2);
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void c(@NotNull String r2) {
            i0.o1(this.a, r2);
        }

        @Override // com.yy.hiyo.im.session.h.a
        public com.yy.hiyo.im.session.localpush.d d() {
            return i0.r1(this.a);
        }

        @Override // com.yy.hiyo.im.session.h.a
        public List<ChatSession> e() {
            if (((ImModuleData) i0.s1(this.a)).normalChatSessions == null) goto L9;
            List<ChatSession> r0 = ((ImModuleData) i0.t1(this.a)).normalChatSessions.f();
            if (r0 == null) goto L9;
            return r.l(new a(this), new ArrayList(r0));
        L9:
            return new ArrayList();
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void f(List<SubAccountDBBean> r2) {
            this.a.P1(r2);
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void g(@NotNull ChatSession r2, boolean r3, boolean r4) {
            i0.q1(this.a, r2, r3);
            if (r4 == false) goto L6;
            i0.p1(this.a, r2);
            return;
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void h(ChatSession r2) {
            this.a.E2(r2);
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void i(ChatSession r2) {
            this.a.q0(r2);
        }

        @Override // com.yy.hiyo.im.session.h.a
        @NotNull
        public com.yy.hiyo.im.session.interfaces.f j() {
            return this.a;
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void k(ChatSession r2) {
            this.a.N2(r2);
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void l(@NotNull ChatSession r3, boolean r4) {
            i0.q1(this.a, r3, false);
            if (r4 == false) goto L6;
            i0.p1(this.a, r3);
            return;
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void m(@NotNull com.yy.hiyo.im.session.model.b r2, int r3) {
            i0.n1(this.a, r2, r3);
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void n(ChatSession r2) {
            this.a.O2(r2);
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void o(ChatSession r2) {
            this.a.d0(r2);
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void p(ChatSession r2) {
            i0.m1(this.a, r2);
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void q(ChatSession r2) {
            this.a.m(r2);
        }

        @Override // com.yy.hiyo.im.session.h.a
        public boolean r() {
            return this.a.X1();
        }

        @Override // com.yy.hiyo.im.session.h.a
        public void s(ChatSession r2) {
            this.a.C2(r2);
        }
    }

    class l implements com.yy.appbase.service.callback.e {
        final /* synthetic */ Map a;
        final /* synthetic */ i0 b;

        l(i0 r1, Map r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.appbase.service.callback.e
        public void a(Map<Long, Boolean> r4) {
            Iterator<Map.Entry<Long, Boolean>> r5 = r4.entrySet().iterator();
        L4:
            if (r5.hasNext() == false) goto L10;
            Map.Entry<Long, Boolean> r0 = r5.next();
            long r1 = r0.getKey().longValue();
            if (r0.getValue().booleanValue() == false) goto L4;
            String r2 = (String) this.a.get(Long.valueOf(r1));
            if (r2 == null) goto L4;
            ChatSession<Object> r3 = this.b.U1(r2);
            i0.q1(this.b, r3, false);
            this.b.m(r3);
            goto L4
        }

        @Override // com.yy.appbase.service.callback.e
        public void onFailed() {
        }
    }

    class m implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ i0 b;

        m(i0 r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<ChatSession> r0 = ((ImModuleData) i0.u1(this.b)).strangerChatSessions.f();
            Iterator r1 = this.a.iterator();
        L4:
            if (r1.hasNext() == false) goto L9;
            String r2 = (String) r1.next();
            ChatSession<Object> r3 = this.b.U1(r2);
            if (r.f(r0) == true) goto L8;
            r0.remove(r3);
        L8:
            i0.v1(this.b, r3);
            i0.p1(this.b, r3);
            goto L4
        L9:
            ((ImModuleData) i0.w1(this.b)).strangerChatSessions.n(r0);
        }
    }

    public i0(ImModuleData r6) {
        super(r6);
        this.j = new com.yy.base.event.kvo.helper.a(this);
        this.l = null;
        this.m = new HashMap();
        this.n = new e0(this);
        this.o = new e(this, 0);
        this.p = new f(this, 1);
        this.q = new g(this, 3);
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.t = new f0(this);
        this.u = com.yy.base.taskexecutor.u.h(1000, true);
        this.v = null;
        this.w = 0;
        this.x = new h(this);
        this.y = new i(this);
        this.z = new j(this);
        k r7 = new k(this);
        this.A = r7;
        this.B = new j1(r7);
        this.C = new g0(this);
        this.D = new h0(this);
        this.E = new com.yy.hiyo.im.session.k(this);
    }

    static /* synthetic */ void A1(i0 r0) {
        r0.M2();
    }

    private void A2(com.yy.hiyo.im.session.model.e0 r2) {
        if (r2.O() == false) goto L5;
        return;
    L5:
        Q1(new c(this, r2));
    }

    static /* synthetic */ void B1(i0 r0, ChatSession r1) {
        r0.J2(r1);
    }

    private void B2(@Nullable List<ChatSession> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.isEmpty() == false) goto L7;
        return;
    L7:
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("ImModuleImpl", "sort session start", new Object[0]);
        Iterator<ChatSession> r1 = r8.iterator();
    L10:
        if (r1.hasNext() == false) goto L12;
        ChatSession r3 = r1.next();
        com.yy.base.logger.m.l("ImModuleImpl", "sort session " + r3 + " presentation weight " + r3.v() + " presentation time " + r3.w(), new Object[0]);
        goto L10
    L12:
        com.yy.base.logger.m.l("ImModuleImpl", "sort session end", new Object[0]);
    L13:
        Collections.sort(r8, new v());
    }

    static /* synthetic */ void C1(i0 r0, ChatSession r1, List r2, int r3) {
        r0.I2(r1, r2, r3);
    }

    static /* synthetic */ boolean D1(i0 r0, int r1) {
        return r0.Y1(r1);
    }

    private void D2() {
        com.yy.base.taskexecutor.u.q(new com.yy.hiyo.im.session.j());
    }

    public static /* synthetic */ void E0(i0 r0, Map r1) {
        r0.R1(r1);
    }

    static /* synthetic */ BaseModuleData E1(i0 r0) {
        return r0.d;
    }

    public static /* synthetic */ void F0(i0 r0, List r1) {
        r0.n2(r1);
    }

    private void F1(List<ChatSession> r6, ChatSession r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        ChatSession r0 = null;
        Iterator<ChatSession> r1 = r6.iterator();
    L6:
        if (r1.hasNext() == false) goto L14;
        ChatSession r2 = r1.next();
        if (r2 == r7) goto L13;
        if (r2.equals(r7) == true) goto L13;
        if (p1.k(r2.getSessionId(), r7.getSessionId()) == false) goto L6;
    L13:
        r0 = r2;
    L14:
        if (r0 == null) goto L16;
        r6.remove(r0);
    L16:
        r6.add(r7);
    }

    public static /* synthetic */ void G0(i0 r0) {
        r0.m2();
    }

    private synchronized void G1(com.yy.hiyo.im.session.model.b r4, int r5) {
        monitor-enter(this);
        if (r4 != null) goto L21;
        monitor-exit(this);
        return;
    L21:
        r4.n0("0");     // Catch: Throwable -> L18
        List<ChatSession> r0 = ((ImModuleData) this.d).normalChatSessions.f();     // Catch: Throwable -> L18
        if (r0 != null) goto L10;
        r0 = new ArrayList();     // Catch: Throwable -> L18
    L10:
        if (r5 >= 0) goto L13;
        r5 = 0;
    L13:
        if (r0.size() >= r5) goto L15;
        r5 = r0.size();     // Catch: Throwable -> L18
    L15:
        r0.add(r5, r4);     // Catch: Throwable -> L18
        ((ImModuleData) this.d).normalChatSessions.q(r0);     // Catch: Throwable -> L18
        G2(r4);     // Catch: Throwable -> L18
        com.yy.base.logger.m.l("ImModuleImpl", "append to normal list:%s", new Object[]{r4});     // Catch: Throwable -> L18
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    private void G2(ChatSession r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.yy.appbase.service.o r0 = (com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class);
        if (r0 != null) goto L7;
        return;
    L7:
        Q1(new a(this, r0, r3));
    }

    public static /* synthetic */ int H0(ChatSession r0, ChatSession r1) {
        return s2(r0, r1);
    }

    private void H1(androidx.lifecycle.t<List<ChatSession>> r3, ChatSession r4) {
        if (r4 == null) goto L15;
        if (r3 == null) goto L16;
        List<ChatSession> r0 = r3.f();
        if (r0 != null) goto L8;
        r0 = new ArrayList();
    L8:
        F1(r0, r4);
        B2(r0);
        if (r3 != ((ImModuleData) this.d).normalChatSessions) goto L13;
        com.yy.hiyo.im.session.h r5 = this.B.a(com.yy.hiyo.im.session.model.b.class);
        if ((r5 instanceof com.yy.hiyo.im.session.presenter.a) == false) goto L13;
        ((com.yy.hiyo.im.session.presenter.a) r5).D(r0);
    L13:
        r3.q(r0);
        return;
    L16:
        return;
    }

    private void H2(List<ChatSession> r2) {
        Q1(new b(this, r2));
    }

    public static /* synthetic */ void I0(i0 r0) {
        r0.h2();
    }

    private void I1(androidx.lifecycle.t<List<ChatSession>> r4, List<ChatSession> r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r.f(r5) == true) goto L27;
        List<ChatSession> r0 = r4.f();
        if (r0 != null) goto L9;
        r0 = new ArrayList();
    L9:
        Iterator<ChatSession> r6 = r5.iterator();
    L11:
        if (r6.hasNext() == false) goto L17;
        ChatSession r1 = r6.next();
        if (r1 == null) goto L11;
        if (r0.contains(r1) == true) goto L11;
        r0.add(r1);
        goto L11
    L17:
        B2(r0);
        r4.q(r0);
        return;
    }

    private void I2(ChatSession r2, List<String> r3, int r4) {
        if ((r2 instanceof com.yy.hiyo.im.session.model.p) == false) goto L11;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.isEmpty() == true) goto L13;
        com.yy.hiyo.im.session.model.o r0 = (com.yy.hiyo.im.session.model.o) r2.q();
        r0.b(r3);
        r2.x0(r4);
        r2.D0(r0);
        if (com.yy.base.env.l.E() == false) goto L14;
        com.yy.base.logger.m.l("ImModuleImpl", "update strange session entrance cell:%s", new Object[]{r2.getSessionId()});
        return;
    L14:
        return;
    L13:
        return;
    }

    public static /* synthetic */ void J0() {
        v2();
    }

    private void J1() {
        boolean r0 = ((ImModuleData) this.d).mTotalListUnRead.getRedPoints();
        int r1 = ((ImModuleData) this.d).mTotalListUnRead.getCount();
        int r2 = (((ImModuleData) this.d).mNormalSessionUnread.getCount() + ((ImModuleData) this.d).mExtUnRead.getCount()) + 0;
        if (((ImModuleData) this.d).mNormalSessionUnread.getRedPoints() == false) goto L5;
    L8:
        boolean r4 = true;
    L9:
        ((ImModuleData) this.d).mTotalListUnRead.setRedPoints(r4);
        ((ImModuleData) this.d).mTotalListUnRead.setCount(r2);
        com.yy.base.logger.m.l("ImModuleImpl", "NormalSessionUnread:%d, mExtUnRea:%d", new Object[]{Integer.valueOf(((ImModuleData) this.d).mNormalSessionUnread.getCount()), Integer.valueOf(((ImModuleData) this.d).mExtUnRead.getCount())});
        com.yy.base.logger.m.l("ImModuleImpl", "checkTotalUnRead previousUnRead: " + r0 + ", redPoint: " + r4 + "; previousCount: " + r1 + ", unread: " + r2, new Object[0]);
        if (r0 != r4) goto L12;
        if (r1 != r2) goto L12;
        return;
    L12:
        y2();
        return;
    L5:
        if (((ImModuleData) this.d).mExtUnRead.getRedPoints() == true) goto L8;
        r4 = false;
        goto L9
    }

    private void J2(ChatSession r6) {
        boolean r1 = true;
        if (r6 == null) goto L19;
        com.yy.hiyo.im.session.h r2 = this.B.a(r6.getClass());
        if (r2 == null) goto L19;
        com.yy.hiyo.im.session.bean.f r3 = r2.i();
        if (r3 == null) goto L19;
        if (r3.a() != 0) goto L12;
        int r7 = r2.h(r6) + 0;
    L20:
        boolean r4 = false;
    L21:
        if (r7 == 0) goto L23;
    L25:
        if (r4 == false) goto L27;
    L29:
        r1 = r4;
    L30:
        ((ImModuleData) this.d).mGameHistorySessionUnread.setCount(r7);
        ((ImModuleData) this.d).mGameHistorySessionUnread.setRedPoints(r1);
        com.yy.base.logger.m.l("ImModuleImpl", "updateGameHistoryUnreadCounts count: " + r7 + ", readPoind: " + r1, new Object[0]);
        J1();
        return;
    L27:
        if (((ImModuleData) this.d).mGameHistorySessionUnread.getSuperUnread() == false) goto L29;
    L23:
        if (((ImModuleData) this.d).mGameHistorySessionUnread.getSuperUnread() == false) goto L25;
        r7 = r7 + 1;
        goto L25
    L12:
        if (r3.a() != 1) goto L19;
        if (r2.h(r6) <= 0) goto L16;
        boolean r8 = true;
    L17:
        if (r8 == false) goto L19;
        r7 = 0;
        r4 = true;
        goto L21
    L16:
        r8 = false;
    L19:
        r7 = 0;
        goto L20
    }

    public static /* synthetic */ void K0(i0 r0, com.yy.framework.core.m r1, com.yy.hiyo.channel.base.service.channelpartyactivity.b r2) {
        r0.q2(r1, r2);
    }

    private synchronized void K1(ChatSession r3) {
        monitor-enter(this);
        com.yy.appbase.service.o r0 = (com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class);     // Catch: Throwable -> L18
        if (r0 != null) goto L7;
        monitor-exit(this);
        return;
    L7:
        if (r3 == null) goto L16;
        String r4 = r3.getSessionId();     // Catch: Throwable -> L18
        if (p1.E(r4) == true) goto L16;
        com.yy.appbase.data.j r1 = r0.Pk(ChatSessionDBBean.class);     // Catch: Throwable -> L18
        if (r1 == null) goto L14;
        ArrayList r2 = new ArrayList();     // Catch: Throwable -> L18
        r2.add(r4);     // Catch: Throwable -> L18
        r1.x(r2);     // Catch: Throwable -> L18
    L14:
        monitor-exit(this);
        return;
    L16:
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    private void K2(ChatSession r2, List<ChatSession> r3) {
        if ((r2 instanceof com.yy.hiyo.im.session.model.r) == false) goto L11;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.isEmpty() == true) goto L13;
        com.yy.hiyo.im.session.model.s r0 = (com.yy.hiyo.im.session.model.s) r2.q();
        r0.a = r3;
        r2.D0(r0);
        if (com.yy.base.env.l.E() == false) goto L14;
        com.yy.base.logger.m.l("ImModuleImpl", "update game public session entrance cell:%s", new Object[]{r2.getSessionId()});
        return;
    L14:
        return;
    L13:
        return;
    }

    public static /* synthetic */ void L0(String r0, com.yy.appbase.data.j r1, ArrayList r2) {
        a2(r0, r1, r2);
    }

    private void L1(List<String> r3) {
        com.yy.appbase.service.o r0 = (com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class);
        if (r0 != null) goto L5;
        return;
    L5:
        com.yy.appbase.data.j r1 = r0.Pk(ChatSessionDBBean.class);
        if (r1 == null) goto L9;
        r1.x(r3);
        return;
    }

    private void L2(boolean r10) {
        com.yy.base.logger.m.l("ImModuleImpl", "updateGamePublicUnreadCounts hasAppend=%s", new Object[]{Boolean.valueOf(r10)});
        List<ChatSession> r1 = ((ImModuleData) this.d).gamePublicChatSessions.f();
        if (r1 != null) goto L5;
    L16:
        int r3 = 0;
        int r4 = 0;
        int r5 = 0;
    L17:
        if (r4 <= 0) goto L19;
        boolean r2 = false;
    L20:
        if (r4 <= 0) goto L22;
        ((ImModuleData) this.d).mGamePublicSessionUnread.setCount(r4);
    L23:
        ((ImModuleData) this.d).mGamePublicSessionUnread.setRedPoints(r2);
        com.yy.base.logger.m.l("ImModuleImpl", "update game public unread counts:%d, redPoint=%s, countTypeCount=%s", new Object[]{Integer.valueOf(r5), Boolean.valueOf(r2), Integer.valueOf(r4)});
        J1();
        return;
    L22:
        ((ImModuleData) this.d).mGamePublicSessionUnread.setCount(r3);
        goto L23
    L19:
        r2 = true;
        goto L20
    L5:
        if (r1.isEmpty() == true) goto L16;
        Iterator r6 = new ArrayList(r1).iterator();
        r3 = 0;
        r4 = 0;
        r5 = 0;
    L8:
        if (r6.hasNext() == false) goto L17;
        ChatSession r7 = (ChatSession) r6.next();
        com.yy.hiyo.im.session.h r8 = this.B.a(r7.getClass());
        if (r8 == null) goto L8;
        int r9 = r8.h(r7);
        if (r7.F() != 0) goto L14;
        r4 = r4 + r9;
    L15:
        r5 = r5 + r9;
        goto L8
    L14:
        r3 = r3 + r9;
        goto L15
    }

    public static /* synthetic */ void M0(ArrayList r0, String r1, com.yy.appbase.data.j r2) {
        Z1(r0, r1, r2);
    }

    private void M1(androidx.lifecycle.t<List<ChatSession>> r8, String r9) {
        com.yy.base.logger.m.l("ImModuleImpl", "deleteDataBySessionFrom from=%s", new Object[]{r9});
        if (r8 == null) goto L22;
        if (r9 == null) goto L23;
        List<ChatSession> r1 = r8.f();
        if (r1 != null) goto L9;
        return;
    L9:
        Iterator<ChatSession> r4 = r1.iterator();
    L11:
        if (r4.hasNext() == false) goto L15;
        ChatSession r5 = r4.next();
        if (r9.equals(r5.y()) == false) goto L11;
        com.yy.base.logger.m.l("ImModuleImpl", "deleteDataBySessionFrom remove=%s", new Object[]{r5.getTitle()});
        r4.remove();
        goto L11
    L15:
        r8.q(r1);
        return;
    L23:
        return;
    }

    private void M2() {
        this.u.execute(this.C);
    }

    public static /* synthetic */ void N0(i0 r0) {
        r0.w2();
    }

    private void N1(ChatSession r4, boolean r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        boolean r0 = false;
        List<ChatSession> r1 = ((ImModuleData) this.d).normalChatSessions.f();
        if (r.f(r1) == false) goto L7;
    L9:
        if (r0 == true) goto L15;
        List<ChatSession> r2 = ((ImModuleData) this.d).strangerChatSessions.f();
        if (r.f(r2) == true) goto L15;
        if (r2.remove(r4) == false) goto L15;
        ((ImModuleData) this.d).strangerChatSessions.q(r2);
    L15:
        List<ChatSession> r3 = ((ImModuleData) this.d).gamePublicChatSessions.f();
        if (r.f(r3) == false) goto L18;
    L20:
        if (r5 == false) goto L23;
        r4.C0();
        K1(r4);
        return;
    L23:
        return;
    L18:
        if (r3.remove(r4) == false) goto L20;
        ((ImModuleData) this.d).gamePublicChatSessions.q(r3);
        goto L20
    L7:
        if (r1.remove(r4) == false) goto L9;
        ((ImModuleData) this.d).normalChatSessions.q(r1);
        r0 = true;
        goto L9
    }

    public static /* synthetic */ void O0(com.yy.hiyo.im.session.h r0, ChannelEntranceSession r1, ChatSession r2) {
        l2(r0, r1, r2);
    }

    private void O1(ChatSession r3) {
        com.yy.appbase.service.o r0 = (com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class);
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 == null) goto L13;
        final String r4 = r3.getSessionId();
        if (p1.E(r4) == true) goto L15;
        final com.yy.appbase.data.j r1 = r0.Pk(ImMessageDBBean.class);
        if (r1 == null) goto L14;
        r1.F(new com.yy.hiyo.im.session.l(r4, r1));
        return;
    L14:
        return;
    L15:
        return;
    }

    public static /* synthetic */ void P0(i0 r0, ArrayList r1) {
        r0.e2(r1);
    }

    @MainThread
    private void P2() {
        List<ChatSession> r0 = ((ImModuleData) this.d).normalChatSessions.f();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == false) goto L8;
        return;
    L8:
        if (i1.c(r0, true) == false) goto L12;
        R2(r0);
        return;
    }

    public static /* synthetic */ void Q0(i0 r0, LiveData r1) {
        r0.b2(r1);
    }

    private void Q1(Runnable r2) {
        if (ThreadProxyConfig.h().b() == false) goto L5;
        r2.run();
        return;
    L5:
        com.yy.base.taskexecutor.u.q(r2);
    }

    private void Q2(Map<Long, UserOnlineDBBean> r10, List<ChatSession> r11) {
        monitor-enter(r11);
        if (r10 != null) goto L19;
    L14:
        monitor-exit(r11);     // Catch: Throwable -> L16
        return;
    L16:
        th = move-exception;
        throw th;
    L19:
        if (r10.isEmpty() == true) goto L14;
        Iterator<ChatSession> r0 = r11.iterator();     // Catch: Throwable -> L16
    L8:
        if (r0.hasNext() == false) goto L14;
        ChatSession r5 = r0.next();     // Catch: Throwable -> L16
        com.yy.hiyo.im.session.h r4 = this.B.a(r5.getClass());     // Catch: Throwable -> L16
        if (r4 == null) goto L8;
        long r7 = r4.f(r5);     // Catch: Throwable -> L16
        if (r10.containsKey(Long.valueOf(r7)) == false) goto L8;
        com.yy.base.taskexecutor.u.X(new d(this, r4, r5, r10, r7), 10);     // Catch: Throwable -> L16
        goto L8
    }

    public static /* synthetic */ void R0(int r0) {
        g2(r0);
    }

    @MainThread
    private synchronized void R1(Map<Long, UserOnlineDBBean> r8) {
        monitor-enter(this);
        this.m.putAll(r8);     // Catch: Throwable -> L31
        ArrayList r9 = new ArrayList(10);     // Catch: Throwable -> L31
        Iterator<Map.Entry<Long, UserOnlineDBBean>> r0 = this.m.entrySet().iterator();     // Catch: Throwable -> L31
    L5:
        if (r0.hasNext() == false) goto L12;
        Map.Entry<Long, UserOnlineDBBean> r1 = r0.next();     // Catch: Throwable -> L31
        if (Math.abs(r1.getValue().getUpdateTimestamp() - System.currentTimeMillis()) <= 600000) goto L9;
        boolean r2 = true;
    L10:
        if (r2 == false) goto L5;
        r9.add(r1.getKey());     // Catch: Throwable -> L31
        goto L5
    L9:
        r2 = false;
        goto L10
    L12:
        Iterator r10 = r9.iterator();     // Catch: Throwable -> L31
    L14:
        if (r10.hasNext() == false) goto L16;
        Long r3 = (Long) r10.next();     // Catch: Throwable -> L31
        this.m.remove(r3);     // Catch: Throwable -> L31
        goto L14
    L16:
        ArrayList r11 = new ArrayList();     // Catch: Throwable -> L31
        if (((ImModuleData) this.d).strangerChatSessions.f() == null) goto L22;
        if (((ImModuleData) this.d).strangerChatSessions.f().isEmpty() == true) goto L22;
        r11.addAll(((ImModuleData) this.d).strangerChatSessions.f());     // Catch: Throwable -> L31
    L22:
        if (((ImModuleData) this.d).normalChatSessions.f() == null) goto L27;
        if (((ImModuleData) this.d).normalChatSessions.f().isEmpty() == true) goto L27;
        r11.addAll(((ImModuleData) this.d).normalChatSessions.f());     // Catch: Throwable -> L31
    L27:
        if (r11.isEmpty() == true) goto L29;
        Q2(this.m, r11);     // Catch: Throwable -> L31
    L29:
        monitor-exit(this);
        return;
    L31:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ void S0(i0 r0, com.yy.framework.core.m r1, com.yy.hiyo.channel.base.service.f0 r2) {
        r0.p2(r1, r2);
    }

    private void S1(ChatSession r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if ((r2 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L8;
        ArrayList r0 = new ArrayList();
        r0.add(r2);
        T1(r0);
        return;
    }

    private void S2(ChatSession r2, List<ChatSession> r3) {
        if ((r2 instanceof com.yy.hiyo.im.session.model.f0) == false) goto L11;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.isEmpty() == true) goto L13;
        com.yy.hiyo.im.session.model.g0 r0 = (com.yy.hiyo.im.session.model.g0) r2.q();
        r0.a = r3;
        r2.D0(r0);
        if (com.yy.base.env.l.E() == false) goto L14;
        com.yy.base.logger.m.l("ImModuleImpl", "update strange session entrance cell:%s", new Object[]{r2.getSessionId()});
        return;
    L14:
        return;
    L13:
        return;
    }

    public static /* synthetic */ void T0(ArrayList r0, com.yy.appbase.data.j r1) {
        t2(r0, r1);
    }

    private void T1(List<ChatSession> r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (r4.isEmpty() == true) goto L28;
        ArrayList r0 = new ArrayList();
        Iterator r5 = new ArrayList(r4).iterator();
    L8:
        if (r5.hasNext() == false) goto L13;
        ChatSession r1 = (ChatSession) r5.next();
        if ((r1 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L8;
        r0.add(Long.valueOf(((com.yy.hiyo.im.session.model.e0) r1).Q0()));
        goto L8
    L13:
        if (r0.isEmpty() == true) goto L26;
        com.yy.appbase.service.g0 r6 = (com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class);
        final LiveData<Map<Long, UserOnlineDBBean>> r2 = null;
        if (r6 == null) goto L17;
        r2 = r6.r5(r0, true);
    L17:
        if (r2 == null) goto L27;
        com.yy.base.taskexecutor.u.W(new p(this, r2));
        return;
    L27:
        return;
    L26:
        return;
    }

    private void T2(boolean r9) {
        List<ChatSession> r10 = ((ImModuleData) this.d).strangerChatSessions.f();
        boolean r1 = true;
        if (r10 != null) goto L5;
    L24:
        int r2 = 0;
        boolean r3 = false;
    L25:
        if (r2 == 0) goto L27;
    L29:
        if (r3 == false) goto L31;
    L33:
        r1 = r3;
    L34:
        ((ImModuleData) this.d).mStrangerSessionUnread.setCount(r2);
        ((ImModuleData) this.d).mStrangerSessionUnread.setRedPoints(r1);
        com.yy.base.logger.m.l("ImModuleImpl", "updateStrangerUnreadCounts count: " + r2 + ", readPoind: " + r1, new Object[0]);
        J1();
        return;
    L31:
        if (((ImModuleData) this.d).mStrangerSessionUnread.getSuperUnread() == false) goto L33;
    L27:
        if (((ImModuleData) this.d).mStrangerSessionUnread.getSuperUnread() == false) goto L29;
        r2 = r2 + 1;
        goto L29
    L5:
        if (r10.isEmpty() == true) goto L24;
        Iterator r11 = new ArrayList(r10).iterator();
        r2 = 0;
        r3 = false;
    L8:
        if (r11.hasNext() == false) goto L25;
        ChatSession r4 = (ChatSession) r11.next();
        com.yy.hiyo.im.session.h r5 = this.B.a(r4.getClass());
        if (r5 == null) goto L8;
        com.yy.hiyo.im.session.bean.f r6 = r5.i();
        if (r6 == null) goto L8;
        if (r6.a() == 0) goto L15;
        if (r6.a() != 1) goto L8;
        if (r5.h(r4) <= 0) goto L21;
        boolean r7 = true;
    L22:
        if (r7 == false) goto L8;
        r3 = true;
        goto L8
    L21:
        r7 = false;
        goto L22
    L15:
        r2 = r2 + r5.h(r4);
        goto L8
    }

    public static /* synthetic */ void U0(com.yy.appbase.data.j r0, ArrayList r1) {
        u2(r0, r1);
    }

    public static /* synthetic */ void V0(i0 r0, List r1, List r2) {
        r0.r2(r1, r2);
    }

    private void V1(String r3) {
        ChatSession<Object> r4 = U1(r3);
        if (r4 == null) goto L38;
        r4.x0(0);
        G2(r4);
        if ((r4 instanceof com.yy.hiyo.im.session.model.p) == false) goto L9;
        J2(r4);
    L7:
        M2();
        return;
    L9:
        if ((r4 instanceof com.yy.hiyo.im.session.model.r) == false) goto L18;
        Iterator<ChatSession> r5 = ((ImModuleData) this.d).gamePublicChatSessions.f().iterator();
    L12:
        if (r5.hasNext() == false) goto L16;
        ChatSession r1 = r5.next();
        if (r1 == null) goto L12;
        r1.x0(0);
        goto L12
    L16:
        L2(false);
        return;
    L18:
        if ((r4 instanceof com.yy.hiyo.im.session.model.q) == false) goto L21;
    L19:
        L2(false);
        goto L7
    L21:
        if ((r4 instanceof com.yy.hiyo.im.session.model.v) == true) goto L19;
        if (r4.R() == false) goto L27;
        T2(false);
        return;
    L27:
        if ((r4 instanceof com.yy.hiyo.im.session.model.c) == false) goto L30;
        D2();
        goto L7
    L30:
        if ((r4 instanceof com.yy.hiyo.im.session.model.f0) == false) goto L7;
        Iterator<ChatSession> r6 = ((ImModuleData) this.d).strangerChatSessions.f().iterator();
    L33:
        if (r6.hasNext() == false) goto L37;
        ChatSession r2 = r6.next();
        if (r2 == null) goto L33;
        r2.x0(0);
        r2.d0(false);
        G2(r2);
        goto L33
    L37:
        T2(false);
        goto L7
    }

    public static /* synthetic */ void W0(i0 r0) {
        r0.o2();
    }

    private boolean W1(long r2) {
        return ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).Wk(r2).getBlacked();
    }

    public static /* synthetic */ void X0(i0 r0, com.yy.hiyo.channel.base.bean.family.b r1) {
        r0.i2(r1);
    }

    public static /* synthetic */ void Y0(i0 r0, com.yy.hiyo.channel.base.bean.family.b r1) {
        r0.k2(r1);
    }

    private boolean Y1(int r7) {
        GamePublicConfig r0 = (GamePublicConfig) UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_PUBLIC);
        if (r0 != null) goto L5;
    L9:
        return false;
    L5:
        if (r0.getSessionCountData() == null) goto L9;
        int r1 = r0.getSessionCountData().getSessionCount();
        com.yy.base.logger.m.l("ImModuleImpl", "size=%s，count=%s", new Object[]{Integer.valueOf(r7), Integer.valueOf(r1)});
        if (r7 < r1) goto L9;
        return true;
    }

    public static /* synthetic */ void Z0(i0 r0, List r1) {
        r0.f2(r1);
    }

    private static /* synthetic */ void Z1(ArrayList r3, String r4, com.yy.appbase.data.j r5) {
        ArrayList r0 = new ArrayList();
        Iterator r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        ImMessageDBBean r1 = (ImMessageDBBean) r6.next();
        if (r1 == null) goto L4;
        if (r4.equals(r1.getSessionId()) == false) goto L4;
        r0.add(r1);
        goto L4
    L10:
        r5.A(r0);
    }

    public static /* synthetic */ void a1(i0 r0, List r1, List r2, List r3) {
        r0.c2(r1, r2, r3);
    }

    private static /* synthetic */ void a2(final String r1, final com.yy.appbase.data.j r2, final ArrayList r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isEmpty() == true) goto L8;
        com.yy.base.taskexecutor.u.q(new t(r3, r1, r2));
        return;
    }

    public static /* synthetic */ void b1(i0 r0, ArrayList r1) {
        r0.d2(r1);
    }

    private /* synthetic */ void b2(LiveData r3) {
        LiveData<Map<Long, UserOnlineDBBean>> r0 = this.l;
        if (r0 == null) goto L5;
        r0.o(this.n);
        this.l = null;
    L5:
        this.l = r3;
        r3.k(this.n);
    }

    static /* synthetic */ List c1(i0 r0) {
        return r0.v;
    }

    private /* synthetic */ void c2(List r2, List r3, List r4) {
        ((ImModuleData) this.d).normalChatSessions.q(r2);
        ((ImModuleData) this.d).strangerChatSessions.q(r3);
        ((ImModuleData) this.d).gamePublicChatSessions.q(r4);
        z2(r3, r2);
        this.h = false;
        this.i = true;
        x2();
        GameHistoryData r5 = ((com.yy.hiyo.im.session.base.service.c) ServiceManagerProxy.d().U(com.yy.hiyo.im.session.base.service.c.class)).Zi();
        this.j.d(r5);
    }

    static /* synthetic */ List d1(i0 r0, List r1) {
        r0.v = r1;
        return r1;
    }

    private /* synthetic */ void d2(ArrayList r11) {
        StringBuilder r0 = new StringBuilder();
        r0.append("load chat session from db, size = ");
        if (r11 == null) goto L5;
        int r2 = r11.size();
    L6:
        r0.append(r2);
        com.yy.base.logger.m.l("ImModuleImpl", r0.toString(), new Object[0]);
        final ArrayList r1 = new ArrayList();
        final ArrayList r3 = new ArrayList();
        final ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        if (r11 != null) goto L9;
    L41:
        B2(r1);
        B2(r3);
        B2(r4);
        B2(r5);
        com.yy.base.taskexecutor.u.W(new y(this, r1, r3, r4));
        return;
    L9:
        if (r11.isEmpty() == true) goto L41;
        Iterator r12 = r11.iterator();
        boolean r6 = false;
    L12:
        if (r12.hasNext() == false) goto L41;
        ChatSession r7 = ChatSession.a((ChatSessionDBBean) r12.next());
        if (r7 == null) goto L12;
        if (r7.S() == false) goto L12;
        com.yy.hiyo.im.session.h r8 = this.B.a(r7.getClass());
        if (r8 == null) goto L35;
        if (r8.k(r7) == true) goto L12;
        if ((r7 instanceof com.yy.hiyo.im.session.model.f0) == false) goto L33;
        if (r6 == true) goto L27;
        r6 = true;
        goto L33
    L27:
        if (com.yy.base.utils.g.e() == true) goto L30;
        com.yy.base.logger.m.d("ImModuleImpl", "check multiple stranger entrance", new Object[0]);
        goto L12
    L30:
        throw new RuntimeException("multiple stranger entrance");
    L33:
        if (r8.g(r7) == false) goto L35;
        F1(r3, r7);
    L37:
        if ((r7 instanceof com.yy.hiyo.im.session.model.q) == true) goto L40;
        if ((r7 instanceof com.yy.hiyo.im.session.model.v) == false) goto L12;
    L40:
        r4.add(r7);
        F1(r4, r7);
    L35:
        F1(r1, r7);
        goto L37
    L5:
        r2 = 0;
        goto L6
    }

    static /* synthetic */ int e1(i0 r0) {
        return r0.w;
    }

    private /* synthetic */ void e2(final ArrayList r2) {
        com.yy.base.taskexecutor.u.q(new u(this, r2));
    }

    static /* synthetic */ void f1(i0 r0, androidx.lifecycle.t r1, ChatSession r2) {
        r0.H1(r1, r2);
    }

    private /* synthetic */ void f2(List r1) {
        M2();
    }

    static /* synthetic */ int g1(i0 r0, int r1) {
        r0.w = r1;
        return r1;
    }

    private static /* synthetic */ void g2(int r4) {
        com.yy.base.utils.g1.d().edit().putInt("pref_unread_counts" + com.yy.appbase.account.b.n(), r4).apply();
    }

    static /* synthetic */ void h1(i0 r0, boolean r1) {
        r0.L2(r1);
    }

    private /* synthetic */ void h2() {
        List<ChatSession> r0 = ((ImModuleData) this.d).normalChatSessions.f();
        if (r0 != null) goto L5;
    L42:
        final int r3 = 0;
        boolean r4 = false;
        int r5 = 0;
        boolean r6 = false;
    L43:
        boolean r1 = ((ImModuleData) this.d).mNormalSessionUnread.getRedPoints();
        int r7 = ((ImModuleData) this.d).mNormalSessionUnread.getCount();
        com.yy.base.logger.m.l("ImModuleImpl", "updateNormalUnreadCounts lastRedPoints: " + r1 + ", lastCount: " + r7 + ", value: " + r3, new Object[0]);
        if (r4 == r1) goto L46;
        ((ImModuleData) this.d).mNormalSessionUnread.setRedPoints(r4);
    L46:
        if (r7 == r3) goto L50;
        ((ImModuleData) this.d).mNormalSessionUnread.setCount(r3);
        com.yy.base.taskexecutor.u.q(new n(r3));
        if (r3 <= 0) goto L50;
        com.yy.base.logger.m.l("ImModuleImpl", "update normal unread counts:%d", new Object[]{Integer.valueOf(r3)});
    L50:
        ((ImModuleData) this.d).mChatPanelUnRead.setRedPoints(r6);
        ((ImModuleData) this.d).mChatPanelUnRead.setCount(r5);
        J1();
        return;
    L5:
        if (r0.isEmpty() == true) goto L42;
        Iterator r2 = new ArrayList(r0).iterator();
        r3 = 0;
        r4 = false;
        r5 = 0;
        r6 = false;
    L8:
        if (r2.hasNext() == false) goto L43;
        ChatSession r8 = (ChatSession) r2.next();
        if (r8.F() == 0) goto L11;
        if (r8.F() != 1) goto L8;
        if ((r8 instanceof com.yy.hiyo.im.session.model.f0) == true) goto L24;
        if (r8.E() <= 0) goto L31;
        boolean r9 = true;
    L32:
        if (r9 == false) goto L8;
        if ((r8 instanceof com.yy.hiyo.im.session.model.e0) == true) goto L41;
        if ((r8 instanceof ChannelEntranceSession) == false) goto L40;
        if (r8.t() == true) goto L41;
    L40:
        r4 = true;
    L41:
        r4 = true;
        r6 = true;
        goto L8
    L31:
        r9 = false;
        goto L32
    L24:
        int r10 = r8.E();
        if (r10 <= 0) goto L27;
        r10 = 1;
    L27:
        r3 = r3 + r10;
        goto L8
    L11:
        int r11 = r8.E();
        r3 = r3 + r11;
        if ((r8 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L16;
        if (SystemUtils.r(r8.getUid()) == true) goto L16;
    L19:
        r5 = r5 + r11;
    L16:
        if ((r8 instanceof ChannelEntranceSession) == false) goto L8;
        if (r8.t() == false) goto L8;
        goto L19
    }

    static /* synthetic */ void i1(i0 r0, ChatSession r1, List r2) {
        r0.K2(r1, r2);
    }

    private /* synthetic */ void i2(com.yy.hiyo.channel.base.bean.family.b r5) {
        List<ChatSession> r0 = ((ImModuleData) this.d).normalChatSessions.f();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L41;
        Iterator<ChatSession> r1 = r0.iterator();
    L9:
        if (r1.hasNext() == false) goto L42;
        ChatSession r2 = r1.next();
        if (r2 == null) goto L9;
        if (r2.q() == null) goto L9;
        if ((r2 instanceof ChannelEntranceSession) == false) goto L9;
        ChannelEntranceSession r3 = (ChannelEntranceSession) r2;
        if (r3.q().a() == null) goto L9;
        if (r3.q().a().isFamily() == false) goto L9;
        if (r5 != null) goto L23;
    L25:
        boolean r6 = false;
    L26:
        r3.V = r6;
        r2.notifyChange();
        return;
    L23:
        if (r5.e() == true) goto L25;
        r6 = true;
        goto L26
    L42:
        return;
    }

    static /* synthetic */ BaseModuleData j1(i0 r0) {
        return r0.d;
    }

    static /* synthetic */ void k1(i0 r0, androidx.lifecycle.t r1, String r2) {
        r0.M1(r1, r2);
    }

    private /* synthetic */ void k2(final com.yy.hiyo.channel.base.bean.family.b r4) {
        if (r4 != null) goto L4;
        String r0 = "lucky bag activity null";
    L5:
        com.yy.base.logger.m.b("ImModuleImpl", r0, new Object[0]);
        com.yy.base.taskexecutor.u.X(new o(this, r4), 3000);
        return;
    L4:
        r0 = r4.toString();
        goto L5
    }

    static /* synthetic */ BaseModuleData l1(i0 r0) {
        return r0.d;
    }

    private static /* synthetic */ void l2(com.yy.hiyo.im.session.h r1, ChannelEntranceSession r2, ChatSession r3) {
        if ((r1 instanceof com.yy.hiyo.im.session.presenter.w) == false) goto L5;
        ((com.yy.hiyo.im.session.presenter.w) r1).m0(r2);
    L5:
        r3.notifyChange();
    }

    static /* synthetic */ void m1(i0 r0, ChatSession r1) {
        r0.S1(r1);
    }

    private /* synthetic */ void m2() {
        List<ChatSession> r0 = this.A.e();
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == true) goto L52;
        com.yy.hiyo.channel.base.service.channelpartyactivity.b r1 = (com.yy.hiyo.channel.base.service.channelpartyactivity.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.channelpartyactivity.b.class);
        if (r1 != null) goto L10;
        return;
    L10:
        Iterator<ChatSession> r2 = r0.iterator();
    L12:
        if (r2.hasNext() == false) goto L53;
        final ChatSession r3 = r2.next();
        if (r3 == null) goto L12;
        if (r3.q() == null) goto L12;
        if ((r3 instanceof ChannelEntranceSession) == false) goto L12;
        final ChannelEntranceSession r4 = (ChannelEntranceSession) r3;
        if (r4.q().a() == null) goto L12;
        if (r4.q().a().isFamily() == true) goto L12;
        ActInfo r5 = r1.gk(r4.q().a().cid);
        if (r5 == null) goto L12;
        if (TextUtils.isEmpty(r5.act_id) == true) goto L12;
        if (com.yy.base.utils.d1.g("k_i_l_c_a_t_i_show" + r5.act_id, false) == true) goto L12;
        r4.Y = true;
        r4.Z = r5.name;
        r4.a0 = r5.act_id;
        final com.yy.hiyo.im.session.h r6 = this.B.a(r4.getClass());
        com.yy.base.taskexecutor.u.W(new x(r6, r4, r3));
        goto L12
    L53:
        return;
    }

    static /* synthetic */ void n1(i0 r0, com.yy.hiyo.im.session.model.b r1, int r2) {
        r0.G1(r1, r2);
    }

    private /* synthetic */ void n2(List r3) {
        if (r3 != null) goto L4;
        String r4 = "my join channel activity null";
    L5:
        com.yy.base.logger.m.b("cpt", r4, new Object[0]);
        com.yy.base.taskexecutor.u.r(new com.yy.hiyo.im.session.m(this), 3000);
        return;
    L4:
        r4 = "收到回调数据 " + r3.size() + " list= " + r3.toString();
        goto L5
    }

    static /* synthetic */ void o1(i0 r0, String r1) {
        r0.V1(r1);
    }

    private /* synthetic */ void o2() {
        this.k.a();
    }

    static /* synthetic */ void p1(i0 r0, ChatSession r1) {
        r0.O1(r1);
    }

    private /* synthetic */ void p2(com.yy.framework.core.m r2, com.yy.hiyo.channel.base.service.f0 r3) {
        r3.l9().j(r2.getActivity(), this.D);
    }

    static /* synthetic */ void q1(i0 r0, ChatSession r1, boolean r2) {
        r0.N1(r1, r2);
    }

    private /* synthetic */ void q2(com.yy.framework.core.m r3, com.yy.hiyo.channel.base.service.channelpartyactivity.b r4) {
        r4.yt().j(r3.getActivity(), this.E);
        r4.ff();
    }

    static /* synthetic */ com.yy.hiyo.im.session.localpush.d r1(i0 r0) {
        return r0.k;
    }

    private /* synthetic */ void r2(List r10, List r11) {
        ArrayList r0 = new ArrayList();
        if (r10 != null) goto L5;
    L7:
        if (r11 == null) goto L12;
        if (r11.isEmpty() == true) goto L12;
        r0.addAll(r11);
    L12:
        if (r0.isEmpty() == true) goto L29;
        HashSet r1 = new HashSet();
        HashMap r2 = new HashMap();
        ArrayList r3 = new ArrayList();
        Iterator<ChatSession> r4 = r0.iterator();
    L15:
        if (r4.hasNext() == false) goto L22;
        ChatSession r5 = r4.next();
        if ((r5 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L15;
        com.yy.hiyo.im.session.model.e0 r6 = (com.yy.hiyo.im.session.model.e0) r5;
        r6.I0(this);
        r1.add(Long.valueOf(r6.Q0()));
        if (r5.R() == false) goto L15;
        long r7 = r5.getUid();
        r3.add(Long.valueOf(r7));
        r2.put(Long.valueOf(r7), r5.getSessionId());
        goto L15
    L22:
        if (r3.isEmpty() == true) goto L27;
        com.yy.appbase.service.g0 r8 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r8 == null) goto L27;
        r8.bA(r3, new l(this, r2));
    L27:
        if (r1.isEmpty() == true) goto L29;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(new ArrayList(r1), null);
        T1(r0);
    L29:
        this.B.d(r10, r11);
        return;
    L5:
        if (r10.isEmpty() == true) goto L7;
        r0.addAll(r10);
        goto L7
    }

    static /* synthetic */ BaseModuleData s1(i0 r0) {
        return r0.d;
    }

    private static /* synthetic */ int s2(ChatSession r2, ChatSession r3) {
        if (r2 == null) goto L15;
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (r2.v() <= r3.v()) goto L10;
        return -1;
    L10:
        if (r2.v() >= r3.v()) goto L14;
        return 1;
    L14:
        return Long.compare(r3.w(), r2.w());
    L15:
        return 0;
    }

    static /* synthetic */ BaseModuleData t1(i0 r0) {
        return r0.d;
    }

    private static /* synthetic */ void t2(ArrayList r3, com.yy.appbase.data.j r4) {
        ArrayList r0 = new ArrayList();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        BbsNoticeDBBean r1 = (BbsNoticeDBBean) r5.next();
        if (r1.R() == true) goto L4;
        r1.y0(true);
        r0.add(r1);
        goto L4
    L9:
        if (r0.size() <= 0) goto L17;
        r4.V(r0, false);
        return;
    }

    static /* synthetic */ BaseModuleData u1(i0 r0) {
        return r0.d;
    }

    private static /* synthetic */ void u2(final com.yy.appbase.data.j r1, final ArrayList r2) {
        if (r.f(r2) == true) goto L6;
        com.yy.base.taskexecutor.u.q(new w(r2, r1));
        return;
    }

    static /* synthetic */ void v1(i0 r0, ChatSession r1) {
        r0.K1(r1);
    }

    private static /* synthetic */ void v2() {
        final com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) ServiceManagerProxy.d().U(com.yy.appbase.service.o.class)).Pk(BbsNoticeDBBean.class);
        r0.F(new q(r0));
    }

    static /* synthetic */ BaseModuleData w1(i0 r0) {
        return r0.d;
    }

    private void w2() {
        if (z0() == null) goto L13;
        com.yy.appbase.service.o r0 = (com.yy.appbase.service.o) z0().U(com.yy.appbase.service.o.class);
        if (r0 == null) goto L13;
        com.yy.appbase.data.j r1 = r0.Pk(ChatSessionDBBean.class);
        if (r1 != null) goto L11;
        this.h = false;
        return;
    L11:
        r1.F(new s(this));
        return;
    L13:
        this.h = false;
    }

    static /* synthetic */ void x1(i0 r0, Runnable r1) {
        r0.Q1(r1);
    }

    private void x2() {
        Iterator<WeakReference<ImModule.a>> r0 = this.s.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        WeakReference<ImModule.a> r1 = r0.next();
        if (r1 == null) goto L4;
        if (r1.get() == null) goto L4;
        r1.get().a();
        goto L4
    }

    static /* synthetic */ void y1(i0 r0, boolean r1) {
        r0.T2(r1);
    }

    private void y2() {
        Iterator r0 = new ArrayList(this.r).iterator();
    L4:
        if (r0.hasNext() == false) goto L12;
        WeakReference r1 = (WeakReference) r0.next();
        if (r1 == null) goto L7;
        com.yy.appbase.kvomodule.callback.a r2 = (com.yy.appbase.kvomodule.callback.a) r1.get();
        if (r2 == null) goto L7;
        r2.a(((ImModuleData) this.d).mTotalListUnRead);
    L7:
        r0.remove();
        goto L4
    }

    static /* synthetic */ void z1(i0 r0, ChatSession r1, List r2) {
        r0.S2(r1, r2);
    }

    private void z2(final List<ChatSession> r2, final List<ChatSession> r3) {
        com.yy.base.taskexecutor.u.q(new z(this, r2, r3));
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void A(String r1) {
        V1(r1);
    }

    @Override // com.yy.appbase.kvomodule.b
    protected void A0() {
        super.A0();
        this.h = false;
        this.i = false;
        if (this.d == 0) goto L21;
        com.yy.framework.core.m r0 = y0();
        if (r0 == null) goto L7;
        FragmentActivity r1 = r0.getActivity();
    L8:
        Data r2 = this.d;
        if (((ImModuleData) r2).normalChatSessions == null) goto L12;
        if (r1 == null) goto L12;
        ((ImModuleData) r2).normalChatSessions.p(r1);
    L12:
        Data r3 = this.d;
        if (((ImModuleData) r3).strangerChatSessions == null) goto L16;
        if (r1 == null) goto L16;
        ((ImModuleData) r3).strangerChatSessions.p(r1);
    L16:
        Data r4 = this.d;
        if (((ImModuleData) r4).gameHistoryChatSessions == null) goto L22;
        if (r1 == null) goto L23;
        ((ImModuleData) r4).gameHistoryChatSessions.p(r1);
        return;
    L23:
        return;
    L22:
        return;
    L7:
        r1 = null;
        goto L8
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void C(com.yy.appbase.kvomodule.callback.a r4, boolean r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        Iterator r0 = new ArrayList(this.r).iterator();
        boolean r1 = false;
    L6:
        if (r0.hasNext() == false) goto L15;
        WeakReference r2 = (WeakReference) r0.next();
        if (r2 == null) goto L9;
        com.yy.appbase.kvomodule.callback.a r3 = (com.yy.appbase.kvomodule.callback.a) r2.get();
        if (r3 == null) goto L9;
        if (r3 != r4) goto L6;
        r1 = true;
    L9:
        r0.remove();
    L15:
        if (r1 == true) goto L17;
        this.r.add(new WeakReference(r4));
    L17:
        if (r5 == false) goto L28;
        r4.a(((ImModuleData) this.d).mTotalListUnRead);
        return;
    }

    @Override // com.yy.appbase.kvomodule.c
    protected void C0() {
        super.C0();
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        F();
        return;
    }

    public void C2(Object r3) {
        if ((r3 instanceof ChatSession) == true) goto L5;
        return;
    L5:
        ChatSession r4 = (ChatSession) r3;
        if (this.B.a(r4.getClass()) != null) goto L9;
        com.yy.base.logger.m.d("ImModuleImpl", "session:%s not support!!!", new Object[]{r4});
        return;
    L9:
        H1(((ImModuleData) this.d).normalChatSessions, r4);
        G2(r4);
    }

    @Override // com.yy.appbase.kvomodule.c
    protected void D0() {
        super.D0();
        this.i = false;
        this.h = false;
        this.u.a();
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public int E() {
        if (((ImModuleData) this.d).normalChatSessions.f() != null) goto L7;
        return 0;
    L7:
        return ((ImModuleData) this.d).normalChatSessions.f().size();
    }

    public void E2(Object r3) {
        if ((r3 instanceof ChatSession) == true) goto L5;
        return;
    L5:
        ChatSession r4 = (ChatSession) r3;
        r4.n0("6");
        if (this.B.a(r4.getClass()) != null) goto L9;
        com.yy.base.logger.m.d("ImModuleImpl", "session:%s not support!!!", new Object[]{r4});
        return;
    L9:
        H1(((ImModuleData) this.d).normalChatSessions, r4);
        G2(r4);
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void F() {
        if (this.h == false) goto L5;
        return;
    L5:
        if (this.i == false) goto L8;
        return;
    L8:
        if (com.yy.appbase.account.b.n() <= 0) goto L12;
        this.h = true;
        com.yy.base.taskexecutor.u.r(new a0(this), 4000);
        return;
    }

    public void F2(List<Object> r9) {
        if (r.f(r9) == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<Object> r10 = r9.iterator();
    L7:
        if (r10.hasNext() == false) goto L20;
        Object r1 = r10.next();
        if ((r1 instanceof ChatSession) == false) goto L10;
        ChatSession r2 = (ChatSession) r1;
        if (r2.E() > 0) goto L14;
    L16:
        r2.n0("6");
        if (this.B.a(r2.getClass()) == null) goto L18;
        r0.add(r2);
        goto L7
    L18:
        com.yy.base.logger.m.d("ImModuleImpl", "session:%s not support!!!", new Object[]{r2});
        goto L7
    L14:
        if (com.yy.base.utils.g.e() == false) goto L16;
        com.yy.base.logger.m.l("ImModuleImpl", "updateChannelSessions session:%s unreadNum:%d!", new Object[]{r2.getSessionId(), Integer.valueOf(r2.E())});
        goto L16
    L10:
        com.yy.base.logger.m.d("ImModuleImpl", "session:%s not support!!!", new Object[0]);
        goto L7
    L20:
        I1(((ImModuleData) this.d).normalChatSessions, r0);
        H2(r0);
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void H(ImModule.a r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Iterator r0 = new ArrayList(this.s).iterator();
        boolean r1 = false;
    L6:
        if (r0.hasNext() == false) goto L15;
        WeakReference r2 = (WeakReference) r0.next();
        if (r2 == null) goto L9;
        ImModule.a r3 = (ImModule.a) r2.get();
        if (r3 == null) goto L9;
        if (r3 != r4) goto L6;
        r1 = true;
    L9:
        r0.remove();
    L15:
        if (r1 == true) goto L26;
        this.s.add(new WeakReference(r4));
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void J(boolean r3) {
        com.yy.hiyo.im.session.h r0 = this.B.a(ChannelEntranceSession.class);
        if ((r0 instanceof com.yy.hiyo.im.session.presenter.w) == false) goto L6;
        ((com.yy.hiyo.im.session.presenter.w) r0).k0(r3);
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public boolean K() {
        return this.i;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void L(Object r3, View r4, int r5, int r6) {
        if ((r3 instanceof ChatSession) == false) goto L8;
        com.yy.hiyo.im.session.h r0 = this.B.a(r3.getClass());
        if (r0 == null) goto L9;
        r0.j((ChatSession) r3, r4, r5, r6);
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public com.yy.appbase.kvomodule.module.a M(int r2) {
        if (r2 != 0) goto L6;
        return this.o;
    L6:
        if (r2 != 2) goto L10;
        return this.p;
    L10:
        if (r2 != 3) goto L14;
        return this.q;
    L14:
        return this.p;
    }

    public void N2(Object r3) {
        if ((r3 instanceof ChatSession) == true) goto L5;
        return;
    L5:
        ChatSession r4 = (ChatSession) r3;
        if (this.B.a(r4.getClass()) != null) goto L9;
        com.yy.base.logger.m.d("ImModuleImpl", "session:%s not support!!!", new Object[]{r4});
        return;
    L9:
        H1(((ImModuleData) this.d).normalChatSessions, r4);
        G2(r4);
    }

    public void O2(Object r3) {
        if ((r3 instanceof ChatSession) == true) goto L5;
        return;
    L5:
        ChatSession r4 = (ChatSession) r3;
        r4.n0("5");
        if (this.B.a(r4.getClass()) != null) goto L9;
        com.yy.base.logger.m.d("ImModuleImpl", "session:%s not support!!!", new Object[]{r4});
        return;
    L9:
        H1(((ImModuleData) this.d).normalChatSessions, r4);
        H1(((ImModuleData) this.d).gamePublicChatSessions, r4);
        G2(r4);
    }

    public void P1(List<SubAccountDBBean> r12) {
        if (r.f(r12) == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<SubAccountDBBean> r13 = r12.iterator();
    L7:
        if (r13.hasNext() == false) goto L13;
        SubAccountDBBean r1 = r13.next();
        if (r1.subAccountType != SAType.GAME.getValue()) goto L11;
        String r2 = r1.ownerId;
    L12:
        r0.add(r2);
        goto L7
    L11:
        r2 = r1.subAccountId;
        goto L12
    L13:
        List<ChatSession> r14 = ((ImModuleData) this.d).gamePublicChatSessions.f();
        if (r.f(r14) == true) goto L53;
        ArrayList r3 = new ArrayList();
        ArrayList r4 = new ArrayList();
        Iterator<ChatSession> r5 = r14.iterator();
    L17:
        if (r5.hasNext() == false) goto L32;
        ChatSession r6 = r5.next();
        if ((r6 instanceof com.yy.hiyo.im.session.model.q) == true) goto L20;
        if ((r6 instanceof com.yy.hiyo.im.session.model.v) == false) goto L17;
        String r7 = ((com.yy.hiyo.im.session.model.v) r6).q().getReserve1();
        if (p1.E(r7) == true) goto L17;
        if (r0.contains(r7) == true) goto L17;
        r3.add(r6);
        r4.add(r7);
        com.yy.base.logger.m.l("ImModuleImpl", "deleteUnsubscribe oa said=%s", new Object[]{r7});
        goto L17
    L20:
        com.yy.hiyo.im.session.model.q r8 = (com.yy.hiyo.im.session.model.q) r6;
        String r9 = r8.q().getReserve1();
        if (p1.E(r9) == true) goto L17;
        if (r0.contains(r9) == true) goto L17;
        r3.add(r6);
        r4.add(r8.getSessionId());
        com.yy.base.logger.m.l("ImModuleImpl", "deleteUnsubscribe gp said=%s", new Object[]{r9});
        goto L17
    L32:
        L1(r4);
        r14.removeAll(r3);
        ((ImModuleData) this.d).gamePublicChatSessions.q(r14);
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void Q(List<Object> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.size() == 0) goto L34;
        ArrayList r0 = new ArrayList(r8.size());
        Iterator<Object> r9 = r8.iterator();
    L8:
        if (r9.hasNext() == false) goto L20;
        Object r1 = r9.next();
        if ((r1 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L8;
        com.yy.hiyo.im.session.model.e0 r2 = (com.yy.hiyo.im.session.model.e0) r1;
        UserOnlineDBBean r3 = r2.H();
        if (r3 == null) goto L8;
        if ((System.currentTimeMillis() - r3.getUpdateTimestamp()) <= 120000) goto L16;
        boolean r4 = true;
    L17:
        if (r4 == false) goto L8;
        r0.add(r2);
        goto L8
    L16:
        r4 = false;
        goto L17
    L20:
        if (r0.size() <= 0) goto L33;
        T1(r0);
        return;
    L33:
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public boolean R() {
        return X1();
    }

    public void R2(List<?> r9) {
        if (r.f(r9) == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        Iterator<?> r10 = r9.iterator();
    L7:
        if (r10.hasNext() == false) goto L28;
        Object r2 = r10.next();
        if ((r2 instanceof ChatSession) == false) goto L7;
        ChatSession r3 = (ChatSession) r2;
        r3.n0("0");
        com.yy.hiyo.im.session.h r4 = this.B.a(r3.getClass());
        if (r4 == null) goto L13;
        long r5 = r4.f(r3);
        if (r5 > 0) goto L17;
    L27:
        r1.add(r3);
        goto L7
    L17:
        if (r0.contains(Long.valueOf(r5)) == true) goto L27;
        if (r5 == 10) goto L27;
        if (r5 == 14) goto L27;
        if (r5 == 11) goto L27;
        if (r5 == 13) goto L27;
        r0.add(Long.valueOf(r5));
        goto L27
    L13:
        com.yy.base.logger.m.d("ImModuleImpl", "session:%s not support!!!", new Object[]{r3});
        goto L7
    L28:
        I1(((ImModuleData) this.d).normalChatSessions, r1);
        H2(r1);
        if (r.f(r0) == true) goto L40;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, null);
        return;
    }

    public ChatSession<Object> U1(String r5) {
        if (p1.E(r5) == false) goto L5;
        return null;
    L5:
        List<ChatSession> r0 = ((ImModuleData) this.d).normalChatSessions.f();
        if (r0 != null) goto L8;
    L17:
        List<ChatSession> r1 = ((ImModuleData) this.d).strangerChatSessions.f();
        if (r1 != null) goto L20;
    L29:
        List<ChatSession> r2 = ((ImModuleData) this.d).gamePublicChatSessions.f();
        if (r2 != null) goto L32;
    L41:
        return null;
    L32:
        if (r2.isEmpty() == true) goto L41;
        Iterator<ChatSession> r3 = r2.iterator();
    L35:
        if (r3.hasNext() == false) goto L41;
        ChatSession<Object> r4 = r3.next();
        if (r4 == null) goto L35;
        if (r5.equals(r4.getSessionId()) == false) goto L35;
        return r4;
    L20:
        if (r1.isEmpty() == true) goto L29;
        Iterator<ChatSession> r6 = r1.iterator();
    L23:
        if (r6.hasNext() == false) goto L29;
        ChatSession<Object> r7 = r6.next();
        if (r7 == null) goto L23;
        if (r5.equals(r7.getSessionId()) == false) goto L23;
        return r7;
    L8:
        if (r0.isEmpty() == true) goto L17;
        Iterator<ChatSession> r8 = r0.iterator();
    L11:
        if (r8.hasNext() == false) goto L17;
        ChatSession<Object> r9 = r8.next();
        if (r9 == null) goto L11;
        if (r5.equals(r9.getSessionId()) == false) goto L11;
        return r9;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void V(long r6) {
        List<ChatSession> r0 = ((ImModuleData) this.d).strangerChatSessions.f();
        if (r0 == null) goto L10;
        Iterator<ChatSession> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        ChatSession r2 = r1.next();
        if (r2.getUid() != r6) goto L6;
        w(r2.getSessionId());
    L10:
        List<ChatSession> r3 = ((ImModuleData) this.d).normalChatSessions.f();
        if (r3 == null) goto L25;
        Iterator<ChatSession> r4 = r3.iterator();
    L14:
        if (r4.hasNext() == false) goto L26;
        ChatSession r5 = r4.next();
        if (r5.getUid() != r6) goto L14;
        w(r5.getSessionId());
        return;
    L26:
        return;
    }

    public boolean X1() {
        List<ChatSession> r0 = ((ImModuleData) this.d).gamePublicChatSessions.f();
        if (r0 != null) goto L5;
        return false;
    L5:
        if (Y1(r0.size()) == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public boolean Z() {
        return X1();
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void a() {
        if (r.f(this.B.b()) == true) goto L17;
        Iterator<com.yy.hiyo.im.session.h> r0 = this.B.b().iterator();
    L6:
        if (r0.hasNext() == false) goto L10;
        com.yy.hiyo.im.session.h r1 = r0.next();
        if (r1 == null) goto L6;
        r1.a();
        goto L6
    L10:
        P2();
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public androidx.lifecycle.t a0() {
        return ((ImModuleData) this.d).strangerChatSessions;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void b() {
        if (r.f(this.B.b()) == true) goto L10;
        Iterator<com.yy.hiyo.im.session.h> r0 = this.B.b().iterator();
    L6:
        if (r0.hasNext() == false) goto L16;
        com.yy.hiyo.im.session.h r1 = r0.next();
        if (r1 == null) goto L6;
        r1.b();
        goto L6
    L16:
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public int b0() {
        return ((ImModuleData) this.d).mTotalListUnRead.getCount();
    }

    @Override // com.yy.hiyo.im.session.interfaces.f
    public void d(com.yy.hiyo.im.session.model.e0 r3, BlacklistInfo r4) {
        if (W1(r4.getUid()) == false) goto L6;
        N1(r3, true);
        K1(r3);
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void d0(Object r3) {
        if ((r3 instanceof ChatSession) == true) goto L5;
        return;
    L5:
        ChatSession r4 = (ChatSession) r3;
        r4.n0("4");
        if (this.B.a(r4.getClass()) != null) goto L9;
        com.yy.base.logger.m.d("ImModuleImpl", "session:%s not support!!!", new Object[]{r4});
        return;
    L9:
        H1(((ImModuleData) this.d).normalChatSessions, r4);
        H1(((ImModuleData) this.d).gamePublicChatSessions, r4);
        G2(r4);
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public List<Long> e0(int r6) {
        ArrayList r0 = new ArrayList();
        List<ChatSession> r1 = ((ImModuleData) this.d).strangerChatSessions.f();
        if (r1 == null) goto L18;
        Iterator<ChatSession> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L18;
        ChatSession r3 = r2.next();
        if ((r3 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L6;
        if (r3.E() <= 0) goto L6;
        ImMessageDBBean r4 = (ImMessageDBBean) r3.q();
        if (r4 == null) goto L6;
        if (r4.getTags() == null) goto L6;
        if (r4.getTags().contains(Integer.valueOf(r6)) == false) goto L6;
        r0.add(Long.valueOf(r4.getUid()));
    L18:
        List<ChatSession> r5 = ((ImModuleData) this.d).normalChatSessions.f();
        if (r5 == null) goto L34;
        Iterator<ChatSession> r7 = r5.iterator();
    L22:
        if (r7.hasNext() == false) goto L34;
        ChatSession r8 = r7.next();
        if ((r8 instanceof com.yy.hiyo.im.session.model.e0) == false) goto L22;
        if (r8.E() <= 0) goto L22;
        ImMessageDBBean r9 = (ImMessageDBBean) r8.q();
        if (r9 == null) goto L22;
        if (r9.getTags() == null) goto L22;
        if (r9.getTags().contains(Integer.valueOf(r6)) == false) goto L22;
        r0.add(Long.valueOf(r9.getUid()));
    L34:
        return r0;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public androidx.lifecycle.t f0() {
        return ((ImModuleData) this.d).normalChatSessions;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void i0(List<String> r2) {
        com.yy.base.taskexecutor.u.q(new m(this, r2));
    }

    @Override // com.yy.hiyo.im.session.interfaces.f
    public void j0(com.yy.hiyo.im.session.model.e0 r3, RelationInfo r4, Relation r5) {
        if (W1(r4.getUid()) == false) goto L6;
        N1(r3, true);
        K1(r3);
        return;
    L6:
        if (r4.isFriend() == false) goto L9;
        N1(r3, false);
        m(r3);
        return;
    L9:
        if (r3.R() == false) goto L11;
        return;
    L11:
        if (r5 != Relation.FRIEND) goto L17;
        A2(r3);
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void k(String r1) {
        G2(U1(r1));
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public Pair<Integer, Integer> l(String r10) {
        com.yy.base.logger.m.l("ImModuleImpl", "sessionId :%s", new Object[]{r10});
        if (p1.E(r10) == true) goto L5;
        com.yy.appbase.kvomodule.a<List<ChatSession>> r1 = ((ImModuleData) this.d).normalChatSessions;
        ArrayList r5 = new ArrayList(0);
        if (r1 == null) goto L22;
        List<ChatSession> r2 = r1.f();
        if (r2 == null) goto L22;
        r5.clear();
        if (r2.isEmpty() == true) goto L22;
        r5.addAll(r2);
        int r3 = 0;
    L14:
        if (r3 >= r5.size()) goto L22;
        ChatSession r7 = (ChatSession) r5.get(r3);
        if (r7 == null) goto L21;
        if (r10.equals(r7.getSessionId()) == false) goto L21;
        com.yy.base.logger.m.l("ImModuleImpl", "sessionId :%s in normal:%s", new Object[]{r10, r7});
        return new Pair(Integer.valueOf(r7.E()), Integer.valueOf(r7.F()));
    L21:
        r3 = r3 + 1;
    L22:
        com.yy.appbase.kvomodule.a<List<ChatSession>> r4 = ((ImModuleData) this.d).strangerChatSessions;
        if (r4 == null) goto L38;
        List<ChatSession> r6 = r4.f();
        if (r6 == null) goto L38;
        r5.clear();
        if (r6.isEmpty() == true) goto L38;
        r5.addAll(r6);
        int r8 = 0;
    L30:
        if (r8 >= r5.size()) goto L38;
        ChatSession r9 = (ChatSession) r5.get(r8);
        if (r9 == null) goto L37;
        if (r10.equals(r9.getSessionId()) == false) goto L37;
        com.yy.base.logger.m.l("ImModuleImpl", "sessionId :%s in stranger:%s", new Object[]{r10, r9});
        return new Pair(Integer.valueOf(r9.E()), Integer.valueOf(r9.F()));
    L37:
        r8 = r8 + 1;
    L38:
        com.yy.appbase.kvomodule.a<List<ChatSession>> r11 = ((ImModuleData) this.d).gamePublicChatSessions;
        if (r11 == null) goto L54;
        List<ChatSession> r12 = r11.f();
        if (r12 == null) goto L54;
        r5.clear();
        if (r12.isEmpty() == true) goto L54;
        r5.addAll(r12);
        int r13 = 0;
    L46:
        if (r13 >= r5.size()) goto L54;
        ChatSession r14 = (ChatSession) r5.get(r13);
        if (r14 == null) goto L53;
        if (r10.equals(r14.getSessionId()) == false) goto L53;
        com.yy.base.logger.m.l("ImModuleImpl", "sessionId :%s in gamePublic:%s", new Object[]{r10, r14});
        return new Pair(Integer.valueOf(r14.E()), Integer.valueOf(r14.F()));
    L53:
        r13 = r13 + 1;
    L54:
        com.yy.base.logger.m.l("ImModuleImpl", "sessionId :%s not match!!!!", new Object[]{r10});
        return new Pair(0, 0);
    L5:
        return new Pair(0, 0);
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void m(Object r5) {
        if ((r5 instanceof ChatSession) == true) goto L5;
        return;
    L5:
        ChatSession r6 = (ChatSession) r5;
        r6.n0("0");
        com.yy.hiyo.im.session.h r0 = this.B.a(r6.getClass());
        if (r0 != null) goto L9;
        com.yy.base.logger.m.d("ImModuleImpl", "session:%s not support!!!", new Object[]{r6});
        return;
    L9:
        H1(((ImModuleData) this.d).normalChatSessions, r6);
        G2(r6);
        long r1 = r0.f(r6);
        if (r1 > 0) goto L12;
        return;
    L12:
        if (r1 != 10) goto L14;
        return;
    L14:
        if (r1 != 14) goto L16;
        return;
    L16:
        if (r1 != 11) goto L18;
        return;
    L18:
        if (r1 == 13) goto L25;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(Collections.singletonList(Long.valueOf(r1)), null);
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void m0(ImModule.a r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Iterator<WeakReference<ImModule.a>> r0 = this.s.iterator();
    L6:
        if (r0.hasNext() == false) goto L20;
        ImModule.a r1 = r0.next().get();
        if (r1 == null) goto L9;
        if (r1 != r3) goto L6;
        r0.remove();
        return;
    L9:
        r0.remove();
        goto L6
    }

    @Override // com.yy.hiyo.im.session.interfaces.f
    public void n(com.yy.hiyo.im.session.model.e0 r1, UserInfoKS r2) {
        if (r1.R() == false) goto L8;
        ChatSession<Object> r3 = U1("-3");
        if (r3 == null) goto L9;
        r3.I();
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.kvomodule.c, com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r2) {
        super.notify(r2);
        if (r2.a != com.yy.hiyo.im.session.constant.b.b) goto L6;
        M2();
        T2(false);
        L2(false);
        J2(U1("-13"));
        return;
    }

    @Override // com.yy.appbase.kvomodule.b, com.yy.appbase.kvomodule.d
    public synchronized void onDestroy() {
        monitor-enter(this);
        this.r.clear();     // Catch: Throwable -> L6
        super.onDestroy();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void onHide() {
        if (r.f(this.B.b()) == true) goto L10;
        Iterator<com.yy.hiyo.im.session.h> r0 = this.B.b().iterator();
    L6:
        if (r0.hasNext() == false) goto L16;
        com.yy.hiyo.im.session.h r1 = r0.next();
        if (r1 == null) goto L6;
        r1.onHide();
        goto L6
    L16:
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void onShow() {
        if (r.f(this.B.b()) == true) goto L10;
        Iterator<com.yy.hiyo.im.session.h> r0 = this.B.b().iterator();
    L6:
        if (r0.hasNext() == false) goto L16;
        com.yy.hiyo.im.session.h r1 = r0.next();
        if (r1 == null) goto L6;
        r1.onShow();
        goto L6
    L16:
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void q0(Object r7) {
        if ((r7 instanceof ChatSession) == true) goto L5;
        return;
    L5:
        ChatSession r0 = (ChatSession) r7;
        com.yy.hiyo.im.session.h r1 = this.B.a(r0.getClass());
        if (r1 != null) goto L9;
        com.yy.base.logger.m.d("ImModuleImpl", "session:%s not support!!!", new Object[]{r0});
        return;
    L9:
        long r4 = r1.f(r0);
        com.yy.appbase.service.g0 r2 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r2 == null) goto L12;
        boolean r3 = r2.pf(r4);
    L13:
        if (r3 == false) goto L16;
        com.yy.base.logger.m.l("ImModuleImpl", "userUid " + r4 + " is official account cannot set as stranger", new Object[0]);
        m(r7);
        return;
    L16:
        r0.n0("1");
        H1(((ImModuleData) this.d).strangerChatSessions, r0);
        H1(((ImModuleData) this.d).normalChatSessions, U1("-3"));
        G2(r0);
        if (r4 > 0) goto L19;
        return;
    L19:
        if (r4 != 10) goto L21;
        return;
    L21:
        if (r4 != 14) goto L23;
        return;
    L23:
        if (r4 != 11) goto L25;
        return;
    L25:
        if (r4 == 13) goto L32;
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(Collections.singletonList(Long.valueOf(r4)), null);
        return;
    L32:
        return;
    L12:
        r3 = false;
        goto L13
    }

    @Override // com.yy.appbase.kvomodule.b, com.yy.appbase.kvomodule.d
    public void s(com.yy.appbase.service.c0 r3, final com.yy.framework.core.m r4) {
        super.s(r3, r4);
        if (this.h == false) goto L5;
        return;
    L5:
        if (this.i == true) goto L13;
        this.k = new com.yy.hiyo.im.session.localpush.d(this.A);
        this.B.c(r4);
        ((ImModuleData) this.d).normalChatSessions.k(this.t);
        ((ImModuleData) this.d).strangerChatSessions.j(r4.getActivity(), this.x);
        ((ImModuleData) this.d).gamePublicChatSessions.j(r4.getActivity(), this.z);
        ((ImModuleData) this.d).gameHistoryChatSessions.j(r4.getActivity(), this.y);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.session.constant.b.b, this);
        F();
        com.yy.base.taskexecutor.u.X(new b0(this), 1000);
        if (ServiceManagerProxy.d() == null) goto L12;
        ServiceManagerProxy.d().d(com.yy.hiyo.channel.base.service.f0.class, new c0(this, r4));
        ServiceManagerProxy.d().d(com.yy.hiyo.channel.base.service.channelpartyactivity.b.class, new d0(this, r4));
        return;
    L12:
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public int t() {
        List<ChatSession> r0 = ((ImModuleData) this.d).normalChatSessions.f();
        int r2 = 0;
        if (r.f(r0) == true) goto L17;
        Iterator<ChatSession> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L17;
        ChatSession r3 = r1.next();
        if (r3.F() != 0) goto L13;
        if (r3.E() <= 0) goto L13;
    L11:
        r2 = r2 + 1;
    L13:
        if (r3.F() != 1) goto L6;
        if (r3.E() <= 0) goto L6;
    L17:
        return r2;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void t0(Object r3, View r4, int r5, int r6) {
        if ((r3 instanceof ChatSession) == false) goto L8;
        com.yy.hiyo.im.session.h r0 = this.B.a(r3.getClass());
        if (r0 == null) goto L9;
        ChatSession r7 = (ChatSession) r3;
        r0.m(r7, r4, r5, r6);
        r0.d(r7);
        return;
    L9:
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public androidx.lifecycle.t u() {
        return ((ImModuleData) this.d).gamePublicChatSessions;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void u0(boolean r3) {
        com.yy.hiyo.im.session.h r0 = this.B.a(ChannelEntranceSession.class);
        if ((r0 instanceof com.yy.hiyo.im.session.presenter.w) == false) goto L6;
        ((com.yy.hiyo.im.session.presenter.w) r0).j0(r3);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_last_game_history", sourceClass = GameHistoryData.class)
    public void updateGameHistory(com.yy.base.event.kvo.b r2) {
        Object r3 = r2.o();
        if ((r3 instanceof com.yy.hiyo.im.session.base.data.d) == false) goto L6;
        ((ImModuleData) this.d).gameHistoryChatSessions.q((com.yy.hiyo.im.session.base.data.d) r3);
        return;
    }

    @Override // com.yy.appbase.kvomodule.module.ImModule
    public void w(String r2) {
        ChatSession<Object> r3 = U1(r2);
        N1(r3, true);
        O1(r3);
    }

    @Override // com.yy.hiyo.im.session.interfaces.f
    public void x(com.yy.hiyo.im.session.model.e0 r2, RelationInfo r3) {
        if (r3.isFollow() == false) goto L5;
        N1(r2, false);
        m(r2);
        return;
    L5:
        if ("1".equals(r2.y()) == true) goto L9;
        A2(r2);
        return;
    }
}
