package com.yy.hiyo.channel.base.utils;

import com.yy.appbase.data.ChannelPlayInfoBean;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.base.utils.r;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.EnterParam;
import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    @NotNull
    public static final b a = null;

    @Nullable
    private static com.yy.hiyo.channel.base.service.j b;

    @Nullable
    private static ChannelPlayInfoBean c;
    private static final Calendar d = null;
    private static int e;

    @NotNull
    private static final List<ChannelPlayInfoBean> f = null;

    @NotNull
    private static final List<ChannelPlayInfoBean> g = null;

    @NotNull
    private static final TreeMap<Long, ArrayList<ChannelPlayInfoBean>> h = null;

    @NotNull
    private static final Object i = null;

    @NotNull
    private static final Map<Long, Integer> j = null;

    @NotNull
    private static final List<Runnable> k = null;
    private static final Type l = null;

    @NotNull
    private static final t m = null;

    public static final class a extends com.google.gson.reflect.a<Map<Long, ? extends Integer>> {
        a() {
        }
    }

    @SourceDebugExtension
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ void a() {
            j();
        }

        public static /* synthetic */ void b() {
            u();
        }

        public static /* synthetic */ void c(ChannelPlayInfoBean r0, o r1) {
            k(r0, r1);
        }

        public static /* synthetic */ void d(ArrayList r0) {
            t(r0);
        }

        public static /* synthetic */ void e() {
            x();
        }

        public static /* synthetic */ void f() {
            y();
        }

        public static /* synthetic */ void g(o r0) {
            s(r0);
        }

        private final void h(ChannelPlayInfoBean r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            if (p1.G(r5.a()) == false) goto L11;
            long r0 = r5.b();
            ArrayList r2 = (ArrayList) l.f().get(Long.valueOf(r0));
            if (r2 != null) goto L8;
            r2 = new ArrayList();
            Long r1 = Long.valueOf(r0);
            l.f().put(r1, r2);
        L8:
            r2.add(r5);
            return;
        }

        private final void i(final ChannelPlayInfoBean r7) {
            if (r7 != null) goto L4;
            return;
        L4:
            if (l.i() != 2) goto L26;
            List r0 = l.m();
            monitor-enter(r0);
            l.m().add(r7);     // Catch: Throwable -> L23
            monitor-exit(r0);
            l.a.h(r7);
            Object r1 = l.h();
            monitor-enter(r1);
            Map r2 = l.g();     // Catch: Throwable -> L20
            Long r3 = Long.valueOf(r7.b());     // Catch: Throwable -> L20
            Integer r4 = (Integer) l.g().get(Long.valueOf(r7.b()));     // Catch: Throwable -> L20
            if (r4 == null) goto L14;
            int r5 = r4.intValue();     // Catch: Throwable -> L20
        L15:
            r2.put(r3, Integer.valueOf(r5 + 1));     // Catch: Throwable -> L20
            Unit r6 = Unit.a;     // Catch: Throwable -> L20
            monitor-exit(r1);
            u.q(new f());
            c0 r8 = ServiceManagerProxy.d();
            if (r8 == null) goto L33;
            r8.d(o.class, new g(r7));
            return;
        L33:
            return;
        L14:
            r5 = 0;
        L20:
            th = move-exception;
            throw th;
        L23:
            th = move-exception;
            throw th;
        L26:
            l.k().add(r7);
        }

        private static final void j() {
            com.yy.base.utils.json.a.q(l.a.n(), l.g(), l.b());
        }

        private static final void k(ChannelPlayInfoBean r1, o r2) {
            if (r2 == null) goto L7;
            com.yy.appbase.data.j r3 = r2.Pk(ChannelPlayInfoBean.class);
            if (r3 == null) goto L8;
            r3.u(r1);
            return;
        L8:
            return;
        }

        private final String n() {
            return com.yy.base.g.b.getFilesDir().getAbsolutePath() + File.separator + "channelWeekPlayInfo.json";
        }

        private final void o() {
            Object r0 = l.h();
            monitor-enter(r0);
            l.g().clear();     // Catch: Throwable -> L23
            Unit r1 = Unit.a;     // Catch: Throwable -> L23
            monitor-exit(r0);
            if (new File(n()).exists() == true) goto L9;
            return;
        L9:
            Map r2 = (Map) com.yy.base.utils.json.a.h(n(), l.b());
            com.yy.base.logger.m.l("ChannelPlayInfoService", "fileResult:" + r2, new Object[0]);
            Object r3 = l.h();
            monitor-enter(r3);
            if (r2 != null) goto L26;
        L21:
            monitor-exit(r3);
            return;
        L26:
            Iterator r4 = r2.entrySet().iterator();     // Catch: Throwable -> L18
        L14:
            if (r4.hasNext() == false) goto L16;
            Map.Entry r5 = (Map.Entry) r4.next();     // Catch: Throwable -> L18
            l.g().put(r5.getKey(), r5.getValue());     // Catch: Throwable -> L18
            goto L14
        L16:
            Unit r6 = Unit.a;     // Catch: Throwable -> L18
        L18:
            th = move-exception;
            throw th;
        L23:
            th = move-exception;
            throw th;
        }

        private final long p(long r2) {
            l.c().setTimeInMillis(r2);
            l.c().set(11, 0);
            l.c().set(12, 0);
            l.c().set(13, 0);
            l.c().set(14, 0);
            return l.c().getTimeInMillis();
        }

        private final void r() {
            c0 r0 = ServiceManagerProxy.d();
            if (r0 == null) goto L6;
            r0.d(o.class, new e());
            return;
        }

        private static final void s(o r5) {
            if (com.yy.appbase.account.b.n() > 0) goto L5;
        L14:
            com.yy.base.logger.m.l("ChannelPlayInfoService", "loadDataFromDB return uid <= 0, state:" + l.i(), new Object[0]);
            return;
        L5:
            if (l.i() == 1) goto L14;
            if (l.i() == 2) goto L14;
            if (r5 == null) goto L14;
            l.p(1);
            com.yy.appbase.data.j r6 = r5.Pk(ChannelPlayInfoBean.class);
            if (r6 == null) goto L16;
            r6.F(new j());
            return;
        }

        private static final void t(ArrayList r10) {
            List r0 = l.m();
            monitor-enter(r0);
            l.m().clear();     // Catch: Throwable -> L42
            if (r.f(r10) == true) goto L8;
            List r1 = l.m();     // Catch: Throwable -> L42
            Intrinsics.f(r10, "null cannot be cast to non-null type java.util.ArrayList<com.yy.appbase.data.ChannelPlayInfoBean>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yy.appbase.data.ChannelPlayInfoBean> }");     // Catch: Throwable -> L42
            r1.addAll(r10);     // Catch: Throwable -> L42
        L8:
            if (r.f(l.k()) == true) goto L10;
            l.m().addAll(l.k());     // Catch: Throwable -> L42
            l.k().clear();     // Catch: Throwable -> L42
        L10:
            Object r11 = l.h();     // Catch: Throwable -> L42
            monitor-enter(r11);     // Catch: Throwable -> L42
            l.g().clear();     // Catch: Throwable -> L39
            Unit r2 = Unit.a;     // Catch: Throwable -> L39
            monitor-exit(r11);     // Catch: Throwable -> L42
            long r3 = System.currentTimeMillis();     // Catch: Throwable -> L42
            long r4 = l.a.p(r3 - 518400000);     // Catch: Throwable -> L42
            Iterator r12 = l.m().iterator();     // Catch: Throwable -> L42
        L16:
            if (r12.hasNext() == false) goto L31;
            ChannelPlayInfoBean r5 = (ChannelPlayInfoBean) r12.next();     // Catch: Throwable -> L42
            l.a.h(r5);     // Catch: Throwable -> L42
            if (r5.b() < r4) goto L16;
            Object r6 = l.h();     // Catch: Throwable -> L42
            monitor-enter(r6);     // Catch: Throwable -> L42
            Map r7 = l.g();     // Catch: Throwable -> L28
            Long r8 = Long.valueOf(r5.b());     // Catch: Throwable -> L28
            Integer r9 = (Integer) l.g().get(Long.valueOf(r5.b()));     // Catch: Throwable -> L28
            if (r9 == null) goto L24;
            int r13 = r9.intValue();     // Catch: Throwable -> L28
        L25:
            r7.put(r8, Integer.valueOf(r13 + 1));     // Catch: Throwable -> L28
            Unit r14 = Unit.a;     // Catch: Throwable -> L28
            monitor-exit(r6);     // Catch: Throwable -> L42
            goto L16
        L24:
            r13 = 0;
            goto L25
        L28:
            th = move-exception;
            throw th;     // Catch: Throwable -> L42
        L31:
            Unit r15 = Unit.a;     // Catch: Throwable -> L42
            monitor-exit(r0);
            u.q(new k());
            l.p(2);
            Iterator r16 = l.l().iterator();
        L35:
            if (r16.hasNext() == false) goto L37;
            ((Runnable) r16.next()).run();
            goto L35
        L37:
            l.l().clear();
            return;
        L39:
            th = move-exception;
            throw th;     // Catch: Throwable -> L42
        L42:
            th = move-exception;
            throw th;
        }

        private static final void u() {
            com.yy.base.utils.json.a.q(l.a.n(), l.g(), l.b());
        }

        private static final void x() {
            z.i().p(com.yy.framework.core.e.s, l.j());
        }

        private static final void y() {
            z.i().p(com.yy.framework.core.e.g, l.j());
        }

        public final void l(@Nullable com.yy.hiyo.channel.base.service.j r5) {
            boolean r0 = true;
            if (r5 == null) goto L9;
            EnterParam r2 = r5.v();
            if (r2 == null) goto L9;
            if (r2.savingStatesForTeamUp != true) goto L9;
        L10:
            if (r0 == false) goto L13;
            return;
        L13:
            if (l.d() == null) goto L15;
            com.yy.hiyo.channel.base.service.j r1 = l.d();
            Intrinsics.e(r1);
            m(r1);
        L15:
            l.n(r5);
            com.yy.hiyo.channel.base.service.j r6 = l.d();
            if (r6 == null) goto L34;
            l.o(new ChannelPlayInfoBean());
            ChannelPlayInfoBean r3 = l.e();
            if (r3 == null) goto L21;
            r3.c(r6.e());
        L21:
            long r4 = System.currentTimeMillis();
            ChannelPlayInfoBean r7 = l.e();
            if (r7 == null) goto L25;
            r7.g(r4);
        L25:
            ChannelPlayInfoBean r8 = l.e();
            if (r8 == null) goto L29;
            r8.f(l.a.p(r4));
        L29:
            ChannelPlayInfoBean r9 = l.e();
            if (r9 == null) goto L35;
            r9.e(r6.R2().yf().mode);
            return;
        L35:
            return;
        L34:
            return;
        L9:
            r0 = false;
            goto L10
        }

        public final void m(@Nullable com.yy.hiyo.channel.base.service.j r4) {
            boolean r0 = true;
            if (r4 == null) goto L9;
            EnterParam r5 = r4.v();
            if (r5 == null) goto L9;
            if (r5.savingStatesForTeamUp != true) goto L9;
        L10:
            if (r0 == false) goto L13;
            return;
        L13:
            if (l.d() != null) goto L15;
            return;
        L15:
            if (l.e() == null) goto L31;
            com.yy.hiyo.channel.base.service.j r6 = l.d();
            if (r6 == null) goto L19;
            String r7 = r6.e();
        L20:
            ChannelPlayInfoBean r1 = l.e();
            if (r1 == null) goto L23;
            String r2 = r1.a();
        L25:
            if (Intrinsics.c(r7, r2) == false) goto L31;
            ChannelPlayInfoBean r8 = l.e();
            if (r8 == null) goto L30;
            r8.d(System.currentTimeMillis());
        L30:
            l.a.i(l.e());
            goto L31
        L23:
            r2 = null;
            goto L25
        L19:
            r7 = null;
        L31:
            l.n(null);
            return;
        L9:
            r0 = false;
            goto L10
        }

        public final int q() {
            long r0 = p(System.currentTimeMillis() - 518400000);
            if (l.i() == 2) goto L5;
            o();
        L5:
            Object r2 = l.h();
            monitor-enter(r2);
            Map r3 = l.g();     // Catch: Throwable -> L18
            LinkedHashMap r4 = new LinkedHashMap();     // Catch: Throwable -> L18
            Iterator r5 = r3.entrySet().iterator();     // Catch: Throwable -> L18
        L8:
            boolean r6 = false;
            if (r5.hasNext() == false) goto L15;
            Map.Entry r7 = (Map.Entry) r5.next();     // Catch: Throwable -> L18
            if (((Number) r7.getKey()).longValue() < r0) goto L13;
            r6 = true;
        L13:
            if (r6 == false) goto L8;
            r4.put(r7.getKey(), r7.getValue());     // Catch: Throwable -> L18
            goto L8
        L15:
            int r1 = r4.size();     // Catch: Throwable -> L18
            com.yy.base.logger.m.l("ChannelPlayInfoService", "getThisWeekPlayDaysSync:" + l.g().size() + ", weekPlay:" + r1, new Object[0]);     // Catch: Throwable -> L18
            monitor-exit(r2);
            return r1;
        L18:
            th = move-exception;
            throw th;
        }

        public final void v(@Nullable y r7) {
            boolean r0 = true;
            if (r7 != null) goto L5;
        L7:
            boolean r2 = false;
        L8:
            if (r2 == true) goto L10;
            if (r7 != null) goto L29;
        L31:
            r0 = false;
        L32:
            if (r0 == false) goto L40;
        L26:
            r();
            return;
        L40:
            return;
        L29:
            if (r7.a != com.yy.framework.core.e.g) goto L31;
        L10:
            if (com.yy.appbase.account.b.n() <= 0) goto L26;
            l.p(0);
            List r8 = l.m();
            monitor-enter(r8);
            l.m().clear();     // Catch: Throwable -> L23
            Unit r1 = Unit.a;     // Catch: Throwable -> L23
            monitor-exit(r8);
            l.l().clear();
            Object r9 = l.h();
            monitor-enter(r9);
            l.g().clear();     // Catch: Throwable -> L20
            monitor-exit(r9);
            l.k().clear();
            l.f().clear();
            return;
        L20:
            th = move-exception;
            throw th;
        L23:
            th = move-exception;
            throw th;
        L5:
            if (r7.a != com.yy.framework.core.e.s) goto L7;
            r2 = true;
            goto L8
        }

        public final void w() {
            com.yy.base.logger.m.l("ChannelPlayInfoService", "start...", new Object[0]);
            Object r0 = l.h();
            monitor-enter(r0);
            l.g().clear();     // Catch: Throwable -> L11
            Unit r1 = Unit.a;     // Catch: Throwable -> L11
            monitor-exit(r0);
            u.W(new h());
            if (com.yy.base.env.l.P == false) goto L9;
            r();
            return;
        L9:
            u.W(new i());
            return;
        L11:
            th = move-exception;
            throw th;
        }
    }

    static {
        b r0 = new b(null);
        a = r0;
        d = Calendar.getInstance();
        f = new ArrayList();
        g = new ArrayList();
        h = new TreeMap();
        i = new Object();
        j = new LinkedHashMap();
        k = new ArrayList();
        l = new a().getType();
        r0.w();
        m = new d();
    }

    public static /* synthetic */ void a(y r0) {
        q(r0);
    }

    public static final /* synthetic */ Type b() {
        return l;
    }

    public static final /* synthetic */ Calendar c() {
        return d;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.base.service.j d() {
        return b;
    }

    public static final /* synthetic */ ChannelPlayInfoBean e() {
        return c;
    }

    public static final /* synthetic */ TreeMap f() {
        return h;
    }

    public static final /* synthetic */ Map g() {
        return j;
    }

    public static final /* synthetic */ Object h() {
        return i;
    }

    public static final /* synthetic */ int i() {
        return e;
    }

    public static final /* synthetic */ t j() {
        return m;
    }

    public static final /* synthetic */ List k() {
        return g;
    }

    public static final /* synthetic */ List l() {
        return k;
    }

    public static final /* synthetic */ List m() {
        return f;
    }

    public static final /* synthetic */ void n(com.yy.hiyo.channel.base.service.j r0) {
        b = r0;
    }

    public static final /* synthetic */ void o(ChannelPlayInfoBean r0) {
        c = r0;
    }

    public static final /* synthetic */ void p(int r0) {
        e = r0;
    }

    private static final void q(y r1) {
        a.v(r1);
    }
}
