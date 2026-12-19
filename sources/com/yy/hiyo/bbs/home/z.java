package com.yy.hiyo.bbs.home;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class z {

    @NotNull
    private final BBSHomeContext a;

    @NotNull
    private final DiscoveryPage b;

    public z(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        BBSHomeContext r0 = new BBSHomeContext(r3);
        this.a = r0;
        DiscoveryPage r4 = new DiscoveryPage(r0);
        this.b = r4;
        r4.setPresenter((i) r0.getPresenter(OlaBBSPresenter.class));
    }

    public static /* synthetic */ void a(z r0) {
        f(r0);
    }

    private static final void f(z r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("OlaDiscoverPage", "release", new Object[0]);
        DiscoveryPage r4 = r3.b;
        if (r4.getParent() != null) goto L5;
        return;
    L5:
        if ((r4.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r4.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r4);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    @NotNull
    public final View b() {
        return this.b;
    }

    public final void c() {
        this.a.E0(Lifecycle.Event.ON_PAUSE);
    }

    public final void d() {
        this.a.E0(Lifecycle.Event.ON_RESUME);
    }

    public final void e() {
        this.a.onDestroy();
        Runnable r0 = new y(this);
        com.yy.appbase.util.u.a.x("DiscoveryPage", r0, this.b, true);
    }
}
