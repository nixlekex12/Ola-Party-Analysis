package com.yy.hiyo.newhome.homgdialog.activity;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.q;
import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class g {
    private static boolean a;

    @SourceDebugExtension
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            m.l("HomeSignService.LocationCheckIn", "addLudoGameWindowMonitor", new Object[0]);
            DefaultWindow.addGlobalMonitor(new b());
        }
    }

    @SourceDebugExtension
    public static final class b implements DefaultWindow.a {

        @SourceDebugExtension
        public static final class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                GameInfo r0 = ((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).qw();
                if (r0 == null) goto L7;
                String r1 = r0.gid;
                if (r1 == null) goto L7;
                Intrinsics.checkNotNullExpressionValue(r1, "gid");
                boolean r2 = g.b(r1);
            L8:
                g.c(r2);
                m.l("HomeSignService.LocationCheckIn", "onShown: isLudoGame=" + g.a(), new Object[0]);
                return;
            L7:
                r2 = false;
                goto L8
            }
        }

        b() {
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void b(AbstractWindow r1) {
            q.c(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void c(AbstractWindow r1) {
            q.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void d(boolean r1, int r2, int r3, int r4, int r5) {
            q.g(this, r1, r2, r3, r4, r5);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public void e(@Nullable DefaultWindow r3) {
            q.i(this, r3);
            if (r3 == null) goto L5;
            String r4 = r3.getName();
        L7:
            if (Intrinsics.c(r4, "Game") == false) goto L10;
            u.X(new a(), 10000);
            return;
        L10:
            return;
        L5:
            r4 = null;
            goto L7
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void f(DefaultWindow r1) {
            q.f(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void h(AbstractWindow r1) {
            q.e(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void i(AbstractWindow r1) {
            q.h(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void l(DefaultWindow r1) {
            q.k(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void n(DefaultWindow r1) {
            q.d(this, r1);
        }

        @Override // com.yy.framework.core.ui.DefaultWindow.a
        public /* synthetic */ void p(DefaultWindow r1) {
            q.b(this, r1);
        }

        @Override // com.yy.framework.core.ui.a0
        public /* synthetic */ void q(AbstractWindow r1) {
            q.j(this, r1);
        }
    }

    static {
    }

    public static final /* synthetic */ boolean a() {
        return a;
    }

    public static final /* synthetic */ boolean b(String r0) {
        return f(r0);
    }

    public static final /* synthetic */ void c(boolean r0) {
        a = r0;
    }

    public static final void d(@NotNull HomeSignService r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        u.X(new a(), 2000);
    }

    public static final boolean e(@NotNull HomeSignService r1) {
        Intrinsics.checkNotNullParameter(r1, "<this>");
        return a;
    }

    private static final boolean f(String r1) {
        return Intrinsics.c(r1, "ludoduliyouxi_yn");
    }

    public static final void g(@NotNull HomeSignService r3) {
        Intrinsics.checkNotNullParameter(r3, "<this>");
        m.l("HomeSignService.LocationCheckIn", "resetCheckInPlayLudo", new Object[0]);
        a = false;
    }
}
