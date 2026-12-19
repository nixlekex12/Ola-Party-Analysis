package com.yy.hiyo.gamelist.home.presenter;

import com.live.party.R;
import com.yy.appbase.data.GamePlayInfoDBBean;
import com.yy.appbase.permission.checker.i;
import com.yy.base.env.l;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.framework.core.m;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.kvomodule.GameInfoModuleData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class d implements t {

    @NotNull
    private final m a;

    @NotNull
    private final a b;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ d a;

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.presenter.d$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1911a implements Runnable {
            final /* synthetic */ d a;

            public RunnableC1911a(d r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                boolean r0 = com.yy.appbase.permission.helper.e.y();
                if (r0 == true) goto L5;
                d.d(this.a);
            L5:
                u.W(new b(r0, this.a));
            }
        }

        static final class b implements Runnable {
            final /* synthetic */ boolean a;
            final /* synthetic */ d b;

            /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.presenter.d$a$b$a, reason: collision with other inner class name */
            static final class RunnableC1912a implements Runnable {
                final /* synthetic */ d a;

                /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.presenter.d$a$b$a$a, reason: collision with other inner class name */
                static final class RunnableC1913a implements Runnable {
                    final /* synthetic */ d a;

                    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.presenter.d$a$b$a$a$a, reason: collision with other inner class name */
                    static final class RunnableC1914a implements Runnable {
                        final /* synthetic */ d a;

                        RunnableC1914a(d r1) {
                            this.a = r1;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            d.d(this.a);
                        }
                    }

                    /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.presenter.d$a$b$a$a$b, reason: collision with other inner class name */
                    static final class RunnableC1915b implements Runnable {
                        public static final RunnableC1915b a = null;

                        static {
                            a = new RunnableC1915b();
                        }

                        RunnableC1915b() {
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            u.c0();
                        }
                    }

                    RunnableC1913a(d r1) {
                        this.a = r1;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        new i(g.b).a();     // Catch: Throwable -> L5
                    L7:
                        u.X(new RunnableC1914a(this.a), 300);
                        u.r(RunnableC1915b.a, 500);
                        return;
                    L5:
                        th = move-exception;
                        com.yy.base.logger.m.e("LocationPresenter", th);
                        goto L7
                    }
                }

                RunnableC1912a(d r1) {
                    this.a = r1;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    u.D().post(new RunnableC1913a(this.a));
                }
            }

            b(boolean r1, d r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a == false) goto L6;
                u.q(new RunnableC1912a(this.b));
                return;
            }
        }

        a(d r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (d.b(this.a) == false) goto L5;
        L8:
            boolean r0 = true;
        L9:
            com.yy.base.logger.m.l("LocationPresenter", "requestPermission delayBySplash " + r0, new Object[0]);
            if (r0 == false) goto L12;
        L20:
            com.yy.base.logger.m.l("LocationPresenter", "requestPermission 延迟请求定位", new Object[0]);
            if (r0 == false) goto L24;
            z.i().p(com.yy.framework.core.e.j, this.a);
            return;
        L24:
            return;
        L12:
            if (d.a(this.a) == true) goto L20;
            if (d.c(this.a) == false) goto L18;
            com.yy.base.logger.m.l("LocationPresenter", "needCheckHadPlayPkGame 没玩过PK，不弹窗", new Object[0]);
            return;
        L18:
            u.X(new RunnableC1911a(this.a), 0);
            return;
        L5:
            if (g.o == false) goto L8;
            r0 = false;
            goto L9
        }
    }

    public static final class b implements com.yy.appbase.permission.helper.a {
        b() {
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            com.yy.location.d.h();
        }
    }

    public d(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        this.a = r2;
        this.b = new a(this);
    }

    public static final /* synthetic */ boolean a(d r0) {
        return r0.e();
    }

    public static final /* synthetic */ boolean b(d r0) {
        return r0.f();
    }

    public static final /* synthetic */ boolean c(d r0) {
        return r0.g();
    }

    public static final /* synthetic */ void d(d r0) {
        r0.j();
    }

    private final boolean e() {
        com.yy.base.logger.m.l("LocationPresenter", "isDelayCheck firstInstalled: " + l.K() + ", startTenSecond: " + g.s, new Object[0]);
        if (d1.g("game_guide_", true) == false) goto L5;
    L8:
        return true;
    L5:
        if (g.s == false) goto L7;
        return false;
    L7:
        if (l.K() == true) goto L8;
        return false;
    }

    private final boolean f() {
        if (this.a.getActivity().findViewById(R.id.splash_window) != null) goto L5;
    L7:
        boolean r0 = false;
    L8:
        com.yy.base.logger.m.l("LocationPresenter", "isInSplash " + r0, new Object[0]);
        return r0;
    L5:
        if (Intrinsics.c(this.a.k2().e().getName(), "Splash") == false) goto L7;
        r0 = true;
        goto L8
    }

    private final boolean g() {
        com.yy.base.event.kvo.e r0 = com.yy.appbase.kvomodule.e.k(com.yy.hiyo.game.kvomodule.b.class);
        Object r2 = null;
        if ((r0 instanceof GameInfoModuleData) == false) goto L5;
        GameInfoModuleData r1 = (GameInfoModuleData) r0;
    L7:
        if (r1 == null) goto L20;
        List<GamePlayInfoDBBean> r3 = r1.getPlayInfoDBBeans();
        if (r3 == null) goto L20;
        Iterator<T> r4 = r3.iterator();
    L12:
        if (r4.hasNext() == false) goto L19;
        Object r5 = r4.next();
        if (((GamePlayInfoDBBean) r5).d() != 1) goto L16;
        boolean r6 = true;
    L17:
        if (r6 == false) goto L12;
        r2 = r5;
        goto L19
    L16:
        r6 = false;
    L19:
        r2 = (GamePlayInfoDBBean) r2;
    L20:
        com.yy.base.logger.m.l("LocationPresenter", "hadPlayPkGame " + r2, new Object[0]);
        if (r2 == null) goto L30;
        return false;
    L30:
        return true;
    L5:
        r1 = null;
        goto L7
    }

    private final void j() {
        com.yy.appbase.permission.helper.e.H(this.a.getActivity(), new b(), false);
    }

    private final void k() {
        com.yy.base.logger.m.l("LocationPresenter", "requestPermission", new Object[0]);
        u.X(this.b, 2000);
    }

    public final void h() {
        com.yy.base.logger.m.l("LocationPresenter", "onPause", new Object[0]);
        u.Z(this.b);
    }

    public final void i() {
        k();
    }

    @Override // com.yy.framework.core.t
    public void notify(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, "notify");
        if (r2.a != com.yy.framework.core.e.j) goto L6;
        k();
        return;
    }
}
