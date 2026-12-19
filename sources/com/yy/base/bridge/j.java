package com.yy.base.bridge;

import android.app.Application;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.hgrouter.HgRouter;
import com.yy.base.activity.ActivityLifecycleImpl;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j {

    @NotNull
    public static final j a = null;
    private static final String b = null;

    public static final class a implements ActivityLifecycleImpl.e {
        a() {
        }

        @Override // com.yy.base.activity.ActivityLifecycleImpl.e
        public void a() {
            com.yy.base.a.l(j.e(), "onAppUIDestroyed", new Object[0]);
            HgRouter.o("hgroute_app_destroyed", false, 2, null);
            z.i().l(y.a(com.yy.framework.core.e.b));
        }

        @Override // com.yy.base.activity.ActivityLifecycleImpl.e
        public void b() {
            com.yy.base.a.l(j.e(), "onAppForeground", new Object[0]);
            com.hgrouter.lifecycle.f.a.k();
        }

        @Override // com.yy.base.activity.ActivityLifecycleImpl.e
        public void c() {
            com.yy.base.a.l(j.e(), "onAppBackground", new Object[0]);
            com.hgrouter.lifecycle.f.a.h();
        }
    }

    static {
        a = new j();
        b = j.class.getSimpleName();
    }

    private j() {
    }

    public static /* synthetic */ com.hgrouter.yyuri.compat.a a() {
        return m();
    }

    public static /* synthetic */ com.yy.framework.service.g b() {
        return k();
    }

    public static /* synthetic */ com.yy.framework.service.e c() {
        return j();
    }

    public static /* synthetic */ com.yy.framework.service.d d() {
        return l();
    }

    public static final /* synthetic */ String e() {
        return b;
    }

    @JvmStatic
    public static final void f(@NotNull Application r1) {
        Intrinsics.checkNotNullParameter(r1, "application");
        HgRouter.i(r1);
        ActivityLifecycleImpl.i().l(r1);
        a.i();
        com.hgrouter.service.b r0 = HgRouter.g(com.yy.framework.service.e.class);
        Intrinsics.e(r0);
        ((com.yy.framework.service.e) r0).Pu(r1);
        HgRouter.n("hgroute_app_created", true);
    }

    @JvmStatic
    public static final void g(@NotNull FragmentActivity r2) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        com.yy.base.g.c = r2;
        HgRouter.n("hgroute_before_main_activity_create", true);
        ActivityLifecycleImpl.i().s(r2.getClass().getName());
        com.hgrouter.service.b r0 = HgRouter.g(com.yy.framework.service.e.class);
        Intrinsics.e(r0);
        ((com.yy.framework.service.e) r0).Nx(r2);
        ActivityLifecycleImpl.i().a(new a());
    }

    @JvmStatic
    public static final void h(@Nullable Intent r4) {
        com.yy.base.g.h = true;
        HgRouter.o("hgroute_main_activity_created", false, 2, null);
        if (r4 == null) goto L6;
        com.hgrouter.yyuri.d.a(r4);
        return;
    }

    private final void i() {
        HgRouter.h().h(com.yy.framework.service.e.class, new f());
        HgRouter.h().h(com.yy.framework.service.g.class, new g());
        HgRouter.h().h(com.yy.framework.service.d.class, new h());
        HgRouter.h().h(com.hgrouter.yyuri.compat.a.class, new i());
    }

    private static final com.yy.framework.service.e j() {
        return new com.yy.framework.service.b();
    }

    private static final com.yy.framework.service.g k() {
        return new com.yy.framework.service.c();
    }

    private static final com.yy.framework.service.d l() {
        return new com.yy.framework.service.a();
    }

    private static final com.hgrouter.yyuri.compat.a m() {
        return new com.hgrouter.yyuri.compat.b();
    }
}
