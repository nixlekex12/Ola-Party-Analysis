package com.yy.hiyo.module.performancemonitor.perfcollect.ani;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.os.Build;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.Animation;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.opt.OptStrategy;
import com.yy.appbase.unifyconfig.config.opt.ani.AniOptConfigItem;
import com.yy.appbase.unifyconfig.config.opt.general.monitor.GeneralMonitorConfigData;
import com.yy.appbase.util.i;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.f;
import com.yy.base.memoryrecycle.views.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.r;
import com.yy.hiidostatis.api.StatisContent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes8.dex */
public class b implements com.yy.base.ani.c {

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AniOptConfigItem r0 = com.yy.appbase.unifyconfig.config.opt.ani.a.b("animator");
            if (r0 != null) goto L5;
        L11:
            d1.u("animator_opt_switch", false);
            return;
        L5:
            if (r0.totalSwitch == false) goto L11;
            if (r0.enableMonitor == false) goto L11;
            if (d1.g("animator_opt_switch", false) == true) goto L13;
            d1.u("animator_opt_switch", r0.enableMonitor);
            com.yy.base.ani.b.g(new b());
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.ani.b$b, reason: collision with other inner class name */
    private static class C2126b {
        private static g.a a;

        /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.ani.b$b$a */
        class a implements g.a {

            /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.ani.b$b$a$a, reason: collision with other inner class name */
            class RunnableC2127a implements Runnable {
                final /* synthetic */ g a;
                final /* synthetic */ a b;

                RunnableC2127a(a r1, g r2) {
                    this.b = r1;
                    this.a = r2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    C2126b.d(this.a);
                }
            }

            a() {
            }

            @Override // com.yy.base.memoryrecycle.views.g.a
            public /* synthetic */ void onStartAnimation(g r1, Animation r2) {
                f.a(this, r1, r2);
            }

            @Override // com.yy.base.memoryrecycle.views.g.a
            public void onViewInvisible(g r4) {
                u.X(new RunnableC2127a(this, r4), 1000);
            }

            @Override // com.yy.base.memoryrecycle.views.g.a
            public void onViewVisible(g r1) {
                C2126b.c(r1);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.ani.b$b$b, reason: collision with other inner class name */
        class C2128b implements com.yy.appbase.unifyconfig.config.opt.ani.a.b {
            final /* synthetic */ int a;
            final /* synthetic */ com.yy.base.ani.d b;
            final /* synthetic */ View c;
            final /* synthetic */ Animator d;

            C2128b(int r1, com.yy.base.ani.d r2, View r3, Animator r4) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
            public boolean a() {
                Animator r0 = this.d;
                if ((r0 instanceof ValueAnimator) == false) goto L8;
                if (((ValueAnimator) r0).getRepeatCount() != (-1)) goto L12;
                return true;
            L12:
                return false;
            L8:
                if ((r0 instanceof ObjectAnimator) == true) goto L10;
                return false;
            L10:
                if (((ObjectAnimator) r0).getRepeatCount() != (-1)) goto L15;
                return true;
            L15:
                return false;
            }

            @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
            public int b() {
                View r0 = this.c;
                if (r0 != null) goto L7;
                return -1;
            L7:
                return r0.getId();
            }

            @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
            public String c() {
                View r0 = this.c;
                if (r0 != null) goto L7;
                return "";
            L7:
                return r0.getClass().getName();
            }

            @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
            public String d() {
                Object r0 = com.yy.base.ani.b.d(this.d);
                if (r0 != null) goto L5;
                return "";
            L5:
                return r0.getClass().getSimpleName();
            }

            @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
            public String getId() {
                if (this.c != null) goto L5;
                return "";
            L5:
                String r0 = this.b.g();
                if (p1.E(r0) == true) goto L8;
            L14:
                if (r0 != null) goto L17;
                return "";
            L17:
                return r0;
            L8:
                if (b() <= 0) goto L14;
                r0 = this.c.getResources().getResourceEntryName(this.c.getId());     // Catch: Throwable -> L11
            L13:
                this.b.p(r0);
            L11:
                th = move-exception;
                m.e("AniManager", th);
                goto L13
            }

            @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
            public String getTag() {
                return this.b.e();
            }

            @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
            public int getType() {
                return this.a;
            }

            @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
            public String getWindowName() {
                String r0 = this.b.h();
                if (this.c != null) goto L5;
            L9:
                if (r0 != null) goto L12;
                return "";
            L12:
                return r0;
            L5:
                if (p1.E(r0) == false) goto L9;
                AbstractWindow r1 = r.getHisWidow(this.c);
                if (r1 == null) goto L9;
                r0 = r1.getWindowName();
                this.b.q(r0);
                goto L9
            }
        }

        static {
            a = new a();
        }

        static /* synthetic */ boolean a(int r0, Animator r1, com.yy.base.ani.d r2, boolean r3) {
            return o(r0, r1, r2, r3);
        }

        static /* synthetic */ com.yy.appbase.unifyconfig.config.opt.ani.a.b b(Animator r0, com.yy.base.ani.d r1, int r2) {
            return f(r0, r1, r2);
        }

        static /* synthetic */ void c(g r0) {
            i(r0);
        }

        static /* synthetic */ void d(g r0) {
            e(r0);
        }

        private static void e(g r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            if (r6.isWindowInVisible() == false) goto L6;
        L8:
            ArrayList r0 = b.d(r6);
            if (r0 != null) goto L11;
            return;
        L11:
            Iterator r1 = r0.iterator();
        L13:
            if (r1.hasNext() == false) goto L38;
            d r2 = (d) r1.next();
            if (r2 == null) goto L13;
            if (r2.f() != r6) goto L13;
            Animator r3 = r2.c();
            if (r3 == null) goto L13;
            if (r3.isRunning() == false) goto L13;
            b.e("animator isRuning,but view hide:%s!", new Object[]{com.yy.base.ani.a.a(r3)});
            c.a(r3, r2);
            goto L13
        L38:
            return;
        L6:
            if (r6.isAttachToWindow() == false) goto L8;
        }

        private static com.yy.appbase.unifyconfig.config.opt.ani.a.b f(Animator r2, com.yy.base.ani.d r3, int r4) {
            Object r0 = r3.f();
            if ((r0 instanceof View) == false) goto L5;
            View r1 = (View) r0;
        L7:
            return new C2128b(r4, r3, r1, r2);
        L5:
            r1 = null;
            goto L7
        }

        private static long g(Animator r7) {
            if ((r7 instanceof ValueAnimator) == false) goto L9;
            int r0 = ((ValueAnimator) r7).getRepeatCount();
            if (r0 != (-1)) goto L14;
            return -1;
        L14:
            return r7.getStartDelay() + (((long) (r0 + 1)) * r7.getDuration());
        L9:
            if (Build.VERSION.SDK_INT < 24) goto L12;
            return com.yy.hiyo.module.performancemonitor.perfcollect.ani.c.a(r7);
        L12:
            return r7.getStartDelay() + r7.getDuration();
        }

        private static void h(Animator r13, com.yy.base.ani.d r14) {
            if (r14 != null) goto L5;
            return;
        L5:
            if (r13 != r14.c()) goto L32;
            long r0 = r14.b();
            if (r13 != null) goto L9;
            return;
        L9:
            if (r13.isPaused() == true) goto L11;
            return;
        L11:
            if (r0 <= 0) goto L35;
            long r4 = g(r13);
            long r6 = SystemClock.elapsedRealtime() - r0;
            if (r4 != (-1)) goto L15;
        L18:
            m.l("AniManager_Animator", "optAni resume ani:%s,tag:%s", new Object[]{com.yy.base.ani.a.a(r13), r14.e()});
            if (r4 != (-1)) goto L21;
        L30:
            r13.resume();
            return;
        L21:
            if ((r13 instanceof ValueAnimator) == false) goto L30;
            ValueAnimator r15 = (ValueAnimator) r13;
            int r1 = r15.getRepeatCount();
            if ((r4 - r6) <= 0) goto L30;
            if (r1 <= 0) goto L30;
            if (r6 <= 0) goto L30;
            int r2 = r1 - ((int) (r6 / r13.getDuration()));
            if (r2 < 0) goto L30;
            r15.setRepeatCount(r2);
            m.l("AniManager_Animator", "optAni resume update ani:%s, repeatNum:%d, newRepeatNum:%d", new Object[]{r13, Integer.valueOf(r1), Integer.valueOf(r2)});
            goto L30
        L15:
            if (r6 < r4) goto L18;
            m.l("AniManager_Animator", "optAni end ani:%s, tag:%s", new Object[]{r13, r14.e()});
            r13.end();
            return;
        L35:
            return;
        }

        private static void i(g r4) {
            ArrayList r0 = b.d(r4);
            if (r0 != null) goto L9;
            if (com.yy.base.utils.g.e() == false) goto L33;
            m.l("AniManager_Animator", "handleViewVisible animators is empty!", new Object[0]);
            return;
        L33:
            return;
        L9:
            if (com.yy.base.utils.g.e() == false) goto L11;
            m.l("AniManager_Animator", "handleViewVisible:%s", new Object[]{r0});
        L11:
            Iterator r1 = r0.iterator();
        L13:
            if (r1.hasNext() == false) goto L23;
            d r2 = (d) r1.next();
            if (r2 == null) goto L13;
            if (r2.f() != r4) goto L13;
            Animator r3 = r2.c();
            if (r3 == null) goto L13;
            h(r3, r2);
            goto L13
        }

        public static void j(d r2) {
            if (r2 == null) goto L10;
            g r0 = r2.f();
            if (r0 != null) goto L6;
            return;
        L6:
            if (r2.c() == null) goto L8;
            b.f(r0, r2);
        L8:
            r0.addListener(a);
            return;
        }

        public static void k(Animator r2, com.yy.base.ani.d r3) {
            if (r3 == null) goto L5;
            r3.o(0);
            r3.i();
            return;
        }

        public static void l(Animator r2, com.yy.base.ani.d r3) {
            if (r3 == null) goto L5;
            r3.o(0);
            r3.j();
            return;
        }

        public static void m(Animator r2, com.yy.base.ani.d r3) {
            if (r3 == null) goto L5;
            r3.o(0);
            r3.k();
            return;
        }

        public static void n(Animator r2, com.yy.base.ani.d r3) {
            if (r3 == null) goto L5;
            r3.o(0);
            r3.l();
            return;
        }

        private static boolean o(int r10, Animator r11, com.yy.base.ani.d r12, boolean r13) {
            if (r12 != null) goto L6;
            return false;
        L6:
            if (r12.c() != r11) goto L39;
            if (r11 == null) goto L39;
            if (r11.isStarted() == false) goto L39;
            if (r13 == true) goto L13;
            int r3 = 2;
        L14:
            com.yy.appbase.unifyconfig.config.opt.ani.a.b r4 = f(r11, r12, r3);
            OptStrategy r5 = com.yy.appbase.unifyconfig.config.opt.ani.a.c("animator", r4);
            if (r5 != null) goto L17;
        L23:
            if (r5 != null) goto L25;
        L28:
            boolean r14 = false;
        L29:
            if (r14 == false) goto L39;
            c.c(r10, r4, 1, "ani_autopause");
            g r15 = r12.f();
            if (r13 == false) goto L36;
            if (r15 == null) goto L36;
            if (r15.isWindowInVisible() == false) goto L36;
            String r16 = "Animator_StartHold";
        L37:
            i.a(r16);
            return true;
        L36:
            r16 = "Animator_AutoPause";
            goto L37
        L25:
            if (r5.type != 3) goto L28;
            r11.end();
            m.l("AniManager_Animator", "optAni end ani:%s, %d, tag:%s", new Object[]{r11, Integer.valueOf(r10), r12.e()});
        L27:
            r14 = true;
            goto L29
        L17:
            if (r5.type != 2) goto L23;
            r12.o(SystemClock.elapsedRealtime());
            r11.pause();
            m.l("AniManager_Animator", "optAni pause ani:%s, %d, tag:%s", new Object[]{r11, Integer.valueOf(r10), r12.e()});
            long r6 = g(r11);
            if (r6 == (-1)) goto L27;
            if (r6 <= 0) goto L27;
            r12.a((int) (r6 - (SystemClock.elapsedRealtime() - r12.d())));
            goto L27
        L13:
            r3 = 1;
        L39:
            return false;
        }
    }

    private static class c {
        public static void a(Animator r1, com.yy.base.ani.d r2) {
            b(r1, r2, false);
        }

        public static void b(Animator r4, com.yy.base.ani.d r5, boolean r6) {
            if (r5 != null) goto L4;
            r5 = com.yy.base.ani.b.c(r4);
        L4:
            if (r5 != null) goto L7;
            return;
        L7:
            if (com.yy.base.g.t == true) goto L9;
            int r0 = 0;
        L10:
            if (r0 != (-1)) goto L18;
            g r2 = r5.f();
            if (r2 == null) goto L18;
            if (r2.isAttachToWindow() == true) goto L16;
        L17:
            r0 = 1;
            goto L18
        L16:
            if (r2.isWindowInVisible() == true) goto L17;
        L18:
            if (r0 == (-1)) goto L27;
            Object r1 = com.yy.base.ani.b.d(r4);
            if (r0 != 0) goto L22;
            String r3 = "Ani is Active, but app is background";
        L23:
            b.c(r3, r4, r1, r5);
            if (C2126b.a(r0, r4, r5, r6) == true) goto L28;
            d(r0, r4, r5);
            return;
        L28:
            return;
        L22:
            r3 = "Ani is Active, but view is invisible";
            goto L23
        L27:
            return;
        L9:
            r0 = -1;
            goto L10
        }

        static void c(int r3, com.yy.appbase.unifyconfig.config.opt.ani.a.b r4, int r5, String r6) {
            AniOptConfigItem r0 = com.yy.appbase.unifyconfig.config.opt.ani.a.b("animator");
            if (r0 == null) goto L14;
            GeneralMonitorConfigData r1 = r0.stat;
            if (r1 != null) goto L7;
            return;
        L7:
            if (r1.isPerfSwitchOn(r5, -1, r6, null) == false) goto L16;
            StatisContent r2 = new StatisContent();
            r2.h("act", "hagoperfmonitor");
            r2.f("perftype", 6);
            r2.f("subtype", 2);
            r2.f("hyat", r5);
            if (p1.G(r4.getTag()) == false) goto L11;
            StringBuilder r7 = new StringBuilder();
            r7.append(r6);
            r7.append("_");
            r7.append(r4.getWindowName());
            r7.append("_");
            r7.append(r4.b());
            r7.append("_");
            String r8 = r4.getTag();
        L12:
            r7.append(r8);
            r2.h("hyid", r7.toString());
            r2.h("hyw", com.yy.base.g.u);
            r2.f("hyfg", r3);
            com.yy.yylite.commonbase.hiido.i.M(r2);
            return;
        L11:
            r7 = new StringBuilder();
            r7.append(r6);
            r7.append("_");
            r7.append(r4.getWindowName());
            r7.append("_");
            r7.append(r4.b());
            r7.append("_");
            r7.append(r4.d());
            r7.append("_");
            r8 = r4.c();
            goto L12
        L16:
            return;
        }

        static void d(int r1, Animator r2, com.yy.base.ani.d r3) {
            if (r3 == null) goto L5;
            c(r1, C2126b.b(r2, r3, 2), 2, "invisible_ani");
            return;
        }
    }

    private static class d extends com.yy.base.ani.d {
        private Runnable h;

        class a implements Runnable {
            final /* synthetic */ d a;

            a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                Object r0 = this.a.f();
                if ((r0 instanceof View) == false) goto L8;
                AbstractWindow r1 = r.getHisWidow((View) r0);
                if (r1 == null) goto L9;
                d.r(this.a, r1.getName());
                return;
            L9:
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.ani.b$d$b, reason: collision with other inner class name */
        class RunnableC2129b implements Runnable {
            final /* synthetic */ d a;

            RunnableC2129b(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                Animator r0 = this.a.c();
                if (r0 != null) goto L5;
                return;
            L5:
                if (r0.isPaused() == true) goto L7;
                return;
            L7:
                if (this.a.b() <= 0) goto L12;
                r0.end();
                return;
            }
        }

        static {
        }

        public d(Animator r1) {
            super(r1);
        }

        static /* synthetic */ String r(d r0, String r1) {
            r0.e = r1;
            return r1;
        }

        @Override // com.yy.base.ani.d
        public void a(int r6) {
            Animator r0 = c();
            if (r0 == null) goto L18;
            Runnable r1 = this.h;
            if (r1 == null) goto L7;
            u.Y(r1);
            this.h = null;
        L7:
            if (r6 > 0) goto L14;
            if (r0.isPaused() == true) goto L11;
            return;
        L11:
            if (b() <= 0) goto L20;
            r0.end();
            return;
        L20:
            return;
        L14:
            if (this.h != null) goto L16;
            this.h = new RunnableC2129b(this);
        L16:
            u.X(this.h, r6);
            return;
        }

        @Override // com.yy.base.ani.d
        public void i() {
            Runnable r0 = this.h;
            if (r0 == null) goto L5;
            u.Y(r0);
        L5:
            this.h = null;
        }

        @Override // com.yy.base.ani.d
        public void j() {
            Runnable r0 = this.h;
            if (r0 == null) goto L5;
            u.Y(r0);
        L5:
            this.h = null;
        }

        @Override // com.yy.base.ani.d
        public void k() {
            Runnable r0 = this.h;
            if (r0 == null) goto L5;
            u.Y(r0);
        L5:
            this.h = null;
        }

        @Override // com.yy.base.ani.d
        public void l() {
            super.l();
            Runnable r0 = this.h;
            if (r0 == null) goto L5;
            u.Y(r0);
        L5:
            this.h = null;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.yy.base.ani.d
        public void n(g r2) {
            if (this.b == r2) goto L5;
            super.p("");
        L5:
            if (r2 == 0) goto L7;
            this.b = new WeakReference(r2);
        L7:
            C2126b.j(this);
            if (r2.isAttachToWindow() == true) goto L10;
        L14:
            u.W(new a(this));
            return;
        L10:
            if ((r2 instanceof View) == false) goto L14;
            AbstractWindow r3 = r.getHisWidow((View) r2);
            if (r3 == null) goto L16;
            this.e = r3.getName();
            return;
        }
    }

    public b() {
    }

    static /* synthetic */ void c(String r0, Animator r1, Object r2, com.yy.base.ani.d r3) {
        j(r0, r1, r2, r3);
    }

    static /* synthetic */ ArrayList d(g r0) {
        return g(r0);
    }

    static /* synthetic */ void e(String r0, Object[] r1) {
        i(r0, r1);
    }

    static /* synthetic */ void f(g r0, d r1) {
        l(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private static ArrayList<d> g(g r2) {
        if ((r2 instanceof View) == false) goto L9;
        Object r3 = ((View) r2).getTag(R.id.yy_animator_array_id);
        if ((r3 instanceof ArrayList) == true) goto L8;
        return null;
    L8:
        return new ArrayList((ArrayList) r3);
    L9:
        return null;
    }

    public static void h() {
        if (d1.g("animator_opt_switch", false) == false) goto L5;
        i("init switch on!", new Object[0]);
        com.yy.base.ani.b.g(new b());
        return;
    L5:
        i("init switch off!", new Object[0]);
    }

    private static void i(String r2, Object... r3) {
        if (com.yy.base.utils.g.e() == true) goto L5;
        return;
    L5:
        if (d1.g("key_force_log_perf_stack", false) == false) goto L9;
        m.l("AniManager_Animator", r2, r3);
        return;
    }

    private static void j(String r6, Animator r7, Object r8, com.yy.base.ani.d r9) {
        Object r4 = "";
        if (r9 == null) goto L13;
        Object[] r5 = new Object[5];
        r5[0] = r6;
        r5[1] = r9.e();
        r5[2] = r7;
        if (r8 != null) goto L7;
        r8 = "";
    L7:
        r5[3] = r8;
        if (com.yy.base.utils.g.e() == true) goto L10;
    L12:
        r5[4] = r4;
        i("%s:id %s\n ani %s\n listener %s\n target %s", r5);
        return;
    L10:
        if (r9.f() == null) goto L12;
        r4 = r9.f();
        goto L12
    L13:
        Object[] r10 = new Object[3];
        r10[0] = r6;
        r10[1] = r7;
        if (r8 != null) goto L16;
        r8 = "";
    L16:
        r10[2] = r8;
        i("%s:ani %s, listener %s", r10);
    }

    public static void k() {
        u.X(new a(), 5000);
    }

    private static void l(g r8, d r9) {
        if (r9 != null) goto L4;
        return;
    L4:
        if ((r8 instanceof View) == false) goto L30;
        View r0 = (View) r8;
        Object r2 = r0.getTag(R.id.yy_animator_array_id);
        if ((r2 instanceof ArrayList) == true) goto L9;
        ArrayList r3 = new ArrayList(3);
    L8:
        boolean r4 = false;
    L19:
        if (r4 == true) goto L21;
        r3.add(r9);
        i("setTargetView:%s,%s,%s", new Object[]{com.yy.base.ani.a.a(r9.c()), r8, com.yy.base.ani.a.a(r9.c())});
    L21:
        r0.setTag(R.id.yy_animator_array_id, r3);
        return;
    L9:
        r3 = (ArrayList) r2;
        if (r3.size() <= 50) goto L12;
        r3.clear();
    L12:
        Iterator r5 = r3.iterator();
    L14:
        if (r5.hasNext() == false) goto L8;
        d r7 = (d) r5.next();
        if (r7 == null) goto L14;
        if (r7 != r9) goto L14;
        r4 = true;
        goto L19
    }

    @Override // com.yy.base.ani.c
    public com.yy.base.ani.d a(Animator r2) {
        return new d(r2);
    }

    @Override // com.yy.base.ani.c
    public void b(Animator r3) {
        if (com.yy.base.utils.g.e() == false) goto L6;
        i("onAnimationCreate:%s", new Object[]{com.yy.base.ani.a.a(r3)});
        return;
    }

    @Override // com.yy.base.ani.c
    public void onAnimationCancel(Animator r5) {
        com.yy.base.ani.d r0 = com.yy.base.ani.b.c(r5);
        if (com.yy.base.utils.g.e() == false) goto L9;
        Object[] r1 = new Object[2];
        r1[0] = com.yy.base.ani.a.a(r5);
        if (r0 == null) goto L7;
        String r3 = r0.e();
    L8:
        r1[1] = r3;
        i("onAnimationCancel:%s, %s", r1);
        goto L9
    L7:
        r3 = "";
    L9:
        C2126b.k(r5, r0);
    }

    @Override // com.yy.base.ani.c
    public void onAnimationEnd(Animator r5) {
        com.yy.base.ani.d r0 = com.yy.base.ani.b.c(r5);
        if (com.yy.base.utils.g.e() == false) goto L9;
        Object[] r1 = new Object[2];
        r1[0] = com.yy.base.ani.a.a(r5);
        if (r0 == null) goto L7;
        String r3 = r0.e();
    L8:
        r1[1] = r3;
        i("onAnimationEnd:%s, %s", r1);
        goto L9
    L7:
        r3 = "";
    L9:
        C2126b.l(r5, r0);
    }

    @Override // com.yy.base.ani.c
    public void onAnimationPause(Animator r4) {
        com.yy.base.ani.d r0 = com.yy.base.ani.b.c(r4);
        if (com.yy.base.utils.g.e() == false) goto L10;
        Object[] r1 = new Object[2];
        r1[0] = com.yy.base.ani.a.a(r4);
        if (r0 == null) goto L7;
        String r2 = r0.e();
    L8:
        r1[1] = r2;
        i("onAnimationPause:%s, %s", r1);
        return;
    L7:
        r2 = "";
        goto L8
    }

    @Override // com.yy.base.ani.c
    public void onAnimationRepeat(Animator r5) {
        com.yy.base.ani.d r0 = com.yy.base.ani.b.c(r5);
        if (com.yy.base.utils.g.e() == false) goto L9;
        Object[] r1 = new Object[2];
        r1[0] = com.yy.base.ani.a.a(r5);
        if (r0 == null) goto L7;
        String r3 = r0.e();
    L8:
        r1[1] = r3;
        i("onAnimationRepeat:%s, %s", r1);
        goto L9
    L7:
        r3 = "";
    L9:
        c.a(r5, r0);
    }

    @Override // com.yy.base.ani.c
    public void onAnimationResume(Animator r5) {
        com.yy.base.ani.d r0 = com.yy.base.ani.b.c(r5);
        if (com.yy.base.utils.g.e() == false) goto L9;
        Object[] r1 = new Object[2];
        r1[0] = com.yy.base.ani.a.a(r5);
        if (r0 == null) goto L7;
        String r3 = r0.e();
    L8:
        r1[1] = r3;
        i("onAnimationResume:%s, %s", r1);
        goto L9
    L7:
        r3 = "";
    L9:
        C2126b.m(r5, r0);
        c.a(r5, r0);
    }

    @Override // com.yy.base.ani.c
    public void onAnimationStart(Animator r6) {
        com.yy.base.ani.d r0 = com.yy.base.ani.b.c(r6);
        if (com.yy.base.utils.g.e() == false) goto L9;
        Object[] r1 = new Object[2];
        r1[0] = com.yy.base.ani.a.a(r6);
        if (r0 == null) goto L7;
        String r3 = r0.e();
    L8:
        r1[1] = r3;
        i("onAnimationStart:%s, %s", r1);
        goto L9
    L7:
        r3 = "";
    L9:
        C2126b.n(r6, r0);
        c.b(r6, r0, true);
    }
}
