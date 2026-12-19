package com.hgrouter;

import android.app.Application;
import android.os.Bundle;
import com.hgrouter.generated.m1;
import com.hgrouter.service.i;
import com.yy.base.f;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.service.g;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import kotlin.text.h;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class HgRouter {

    @NotNull
    public static final HgRouter a = null;

    @NotNull
    private static final AtomicBoolean b = null;

    @NotNull
    private static final i c = null;

    @NotNull
    private static final com.hgrouter.lifecycle.flow.a d = null;

    @NotNull
    private static final j e = null;
    private static boolean f;
    public static Application g;

    static {
        a = new HgRouter();
        b = new AtomicBoolean(false);
        c = new i();
        d = new com.hgrouter.lifecycle.flow.a();
        e = k.b(HgRouter$rootHandler$2.INSTANCE);
    }

    private HgRouter() {
    }

    public static /* synthetic */ void a() {
        k();
    }

    public static /* synthetic */ void b() {
        l();
    }

    public static /* synthetic */ void c(String r0) {
        p(r0);
    }

    @NotNull
    public static final com.hgrouter.lifecycle.flow.a e() {
        return d;
    }

    @NotNull
    public static final com.hgrouter.navigate.common.a f() {
        return (com.hgrouter.navigate.common.a) e.getValue();
    }

    @JvmStatic
    @Nullable
    public static final <T extends com.hgrouter.service.b> T g(@NotNull Class<T> r1) {
        Intrinsics.checkNotNullParameter(r1, "clazz");
        return (T) c.k(r1);
    }

    @NotNull
    public static final i h() {
        return c;
    }

    @JvmStatic
    public static final void i(@NotNull Application r2) {
        Intrinsics.checkNotNullParameter(r2, "application");
        a.j(r2, f);
    }

    private final void j(Application r6, boolean r7) {
        if (b.compareAndSet(false, true) == false) goto L14;
        com.hgrouter.stat.a.b("HgRouter.init");
        q(r6);
        com.yy.base.a.l("HgRouter", "HgRouter init start! async = " + r7, new Object[0]);
        m1.a(r6);
        com.hgrouter.lifecycle.flow.a r8 = d;
        r8.c();
        com.yy.base.a.b("HgRouter", "Hgrouter.init() method do @FlowTask init", new Object[0]);
        r8.j();
        com.yy.base.a.b("HgRouter", "Hgrouter.init() method do @FlowTask schedule", new Object[0]);
        o("HgRouter_Flow_Task_Initialization", false, 2, null);
        if (r7 == false) goto L7;
        f.g(new b());
    L8:
        com.hgrouter.navigate.a.b(f());
        if (r7 == false) goto L11;
        f.g(new c());
    L12:
        com.hgrouter.stat.a.a("HgRouter.init");
        return;
    L11:
        com.hgrouter.navigate.a.c();
        goto L12
    L7:
        c.p();
        goto L8
    }

    private static final void k() {
        c.p();
    }

    private static final void l() {
        com.hgrouter.navigate.a.c();
    }

    @JvmStatic
    public static final void m(boolean r1) {
        g r0 = (g) g(g.class);
        if (r0 == null) goto L10;
        m r2 = r0.getEnv();
        if (r2 == null) goto L11;
        com.yy.framework.core.ui.f r3 = r2.k2();
        if (r3 == null) goto L12;
        r3.o(r1);
        return;
    L12:
        return;
    L11:
        return;
    }

    @JvmStatic
    public static final void n(@NotNull final String r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "taskName");
        com.hgrouter.lifecycle.flow.a r0 = d;
        if (r0.f() == false) goto L5;
        com.hgrouter.lifecycle.flow.a.i(r0, r3, false, 2, null).k();
        return;
    L5:
        if (r4 == false) goto L7;
        r0.o(r3);
        return;
    L7:
        r0.a(new a(r3));
    }

    public static /* synthetic */ void o(String r0, boolean r1, int r2, Object r3) {
        if ((r2 & 2) == 0) goto L5;
        r1 = false;
    L5:
        n(r0, r1);
    }

    private static final void p(String r4) {
        Intrinsics.checkNotNullParameter(r4, "$taskName");
        com.hgrouter.lifecycle.flow.a.i(d, r4, false, 2, null).k();
    }

    public static final void r(boolean r0) {
        f = r0;
    }

    @JvmStatic
    public static final void s(@NotNull String r10, @NotNull Bundle r11) {
        Intrinsics.checkNotNullParameter(r10, "path");
        Intrinsics.checkNotNullParameter(r11, "extra");
        u(r10, r11, false, new com.hgrouter.navigate.hagowindow.a(), true, null, null, 64, null);
    }

    @JvmStatic
    public static final void t(@NotNull String r9, @Nullable Bundle r10, boolean r11, @Nullable g0 r12, boolean r13, @Nullable String r14, @NotNull AbstractWindow.WindowLayerType r15) {
        Intrinsics.checkNotNullParameter(r9, "path");
        Intrinsics.checkNotNullParameter(r15, "windowLayerType");
        if (h.P(r9, "/", false, 2, null) == false) goto L12;
        if (r14 == null) goto L6;
    L9:
        new com.hgrouter.navigate.hagowindow.b(a.d(), com.hgrouter.navigate.common.f.f + r9).C(r12).B(r11).E(r14).A(r13).D(r15).t("com.hgrouter.hgwindow.intent_extra", r10).q();
        return;
    L6:
        if (h.P(r9, "/hagowindow", false, 2, null) == false) goto L8;
        r14 = (String) r.k0(h.J0(r9, new String[]{"/"}, false, 0, 6, null), 2);
        goto L9
    L8:
        r14 = h.y0(r9, "/");
        goto L9
    L12:
        throw new IllegalArgumentException("path must start with /");
    }

    public static /* synthetic */ void u(String r1, Bundle r2, boolean r3, g0 r4, boolean r5, String r6, AbstractWindow.WindowLayerType r7, int r8, Object r9) {
        if ((r8 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r8 & 4) == 0) goto L9;
        r3 = false;
    L9:
        if ((r8 & 8) == 0) goto L12;
        r4 = new com.hgrouter.navigate.hagowindow.a();
    L12:
        if ((r8 & 16) == 0) goto L15;
        r5 = true;
    L15:
        if ((r8 & 32) == 0) goto L18;
        r6 = null;
    L18:
        if ((r8 & 64) == 0) goto L20;
        r7 = AbstractWindow.WindowLayerType.USE_BASE_AND_BAR_LAYER;
    L20:
        t(r1, r2, r3, r4, r5, r6, r7);
    }

    @NotNull
    public final Application d() {
        Application r0 = g;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("application");
        return null;
    }

    public final void q(@NotNull Application r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        g = r2;
    }
}
