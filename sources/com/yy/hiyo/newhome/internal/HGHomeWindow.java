package com.yy.hiyo.newhome.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.base.g;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.e;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.framework.core.ui.g0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.newhome.v5.HomePageV5;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
final class HGHomeWindow extends DefaultWindow {

    @NotNull
    public static final a d = null;

    @NotNull
    private final m a;

    @NotNull
    private final j b;

    @Nullable
    private String c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final d a(@NotNull m r8, @NotNull Context r9) {
            Intrinsics.checkNotNullParameter(r8, "env");
            Intrinsics.checkNotNullParameter(r9, "context");
            return new HomePageV5(r8, r9, null, 4, null);
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.appbase.useractionstat.b.o();
            com.yy.appbase.useractionstat.a.g();
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ HGHomeWindow a;

        public c(HGHomeWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (CommonExtensionsKt.k(HGHomeWindow.wc(this.a)) == true) goto L5;
            return;
        L5:
            if (Intrinsics.c(g.v, this.a.getName()) == false) goto L7;
            return;
        L7:
            if (this.a.getCurWindowShow() == false) goto L12;
            com.yy.base.logger.m.l("HomeController", "handle pendingUri", new Object[0]);
            ((i0) ServiceManagerProxy.c().U(i0.class)).nO(HGHomeWindow.wc(this.a));
            HGHomeWindow.xc(this.a, null);
            return;
        }
    }

    static {
        d = new a(null);
    }

    public HGHomeWindow(@NotNull final Context r3, @NotNull g0 r4, @NotNull m r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "callBacks");
        Intrinsics.checkNotNullParameter(r5, "env");
        super(r3, r4, AbstractWindow.WindowLayerType.USE_ALL_LAYER, "HomePageNew");
        this.a = r5;
        this.b = k.b(new HGHomeWindow$homeContainer$2(this, r3));
    }

    private final d Bc() {
        return (d) this.b.getValue();
    }

    public static final /* synthetic */ m uc(HGHomeWindow r0) {
        return r0.a;
    }

    public static final /* synthetic */ String wc(HGHomeWindow r0) {
        return r0.c;
    }

    public static final /* synthetic */ void xc(HGHomeWindow r0, String r1) {
        r0.c = r1;
    }

    public final void Ac() {
        com.yy.base.logger.m.l("HomeController", "addHomePage", new Object[0]);
        getBaseLayer().addView(Bc().getContentView());
        u.X(new b(), 0);
    }

    @Nullable
    public Void Cc() {
        return null;
    }

    public final void Ec(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "uri");
        com.yy.base.logger.m.l("HomeController", "setPendingUri " + r4, new Object[0]);
        this.c = r4;
    }

    @Override // com.yy.framework.core.ui.r
    public void beforeHide() {
        super.beforeHide();
        Bc().K0();
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow, android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(@Nullable KeyEvent r5) {
        boolean r0 = false;
        if (r5 != null) goto L5;
    L7:
        if (r0 == false) goto L14;
        if (r5.getAction() != 1) goto L14;
        if (Bc().onBackPress() == false) goto L14;
        return true;
    L14:
        return super.dispatchKeyEvent(r5);
    L5:
        if (r5.getKeyCode() != 4) goto L7;
        r0 = true;
        goto L7
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public /* bridge */ /* synthetic */ View getNeedOffsetView() {
        return (View) Cc();
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    public int getStatusBarColor() {
        return -1;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.framework.core.t
    public void notify(@NotNull y r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.NOTIFICATION);
        super.notify(r3);
        if (Intrinsics.c(this.a.k2().f(), this) == true) goto L5;
        return;
    L5:
        if (r3.a != e.e) goto L14;
        Object r4 = r3.b;
        if ((r4 instanceof Boolean) == true) goto L9;
        return;
    L9:
        if (Intrinsics.c(r4, Boolean.TRUE) == false) goto L11;
        onShown();
        return;
    L11:
        onHidden();
        return;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        z.i().p(e.e, this);
    }

    @Override // com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        Bc().M0();
    }

    @Override // com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        if (com.yy.appbase.account.b.n() <= 0) goto L6;
        Bc().L0();
        u.X(new c(this), 800);
        return;
    }
}
