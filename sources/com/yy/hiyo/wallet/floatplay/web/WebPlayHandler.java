package com.yy.hiyo.wallet.floatplay.web;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.live.party.R;
import com.yy.appbase.f;
import com.yy.appbase.ui.webview.WebViewPage;
import com.yy.base.logger.m;
import com.yy.base.utils.e0;
import com.yy.base.utils.i;
import com.yy.base.utils.w0;
import com.yy.hiyo.wallet.floatplay.handler.g;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class WebPlayHandler extends com.yy.hiyo.wallet.floatplay.handler.a {

    @NotNull
    public static final b v = null;

    @NotNull
    private final j j;

    @NotNull
    private final j k;

    @NotNull
    private final j l;

    @NotNull
    private final j m;

    @Nullable
    private WebViewPage n;
    private float o;
    private float p;
    private int q;
    private final int r;
    private final int s;
    private int t;
    private int u;

    public static final class a implements View.OnTouchListener {
        final /* synthetic */ WebPlayHandler a;

        a(WebPlayHandler r1) {
            this.a = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@Nullable View r4, @Nullable MotionEvent r5) {
            if (r4 == null) goto L22;
            if (r5 == null) goto L22;
            if (r5.getAction() != 0) goto L11;
            WebPlayHandler.y(this.a).setScaleX(1.2f);
            WebPlayHandler.y(this.a).setScaleY(1.2f);
            WebPlayHandler.z(this.a, r5.getRawX());
            WebPlayHandler.A(this.a, r5.getRawY());
            return true;
        L11:
            if (r5.getAction() != 1) goto L13;
        L20:
            WebPlayHandler.y(this.a).setScaleX(1.0f);
            WebPlayHandler.y(this.a).setScaleY(1.0f);
            return true;
        L13:
            if (r5.getAction() == 3) goto L20;
            if (r5.getAction() != 2) goto L19;
            WebPlayHandler.x(this.a, r5.getRawX(), r5.getRawY());
            return true;
        L19:
            return false;
        L22:
            return false;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.appbase.service.web.d {
        final /* synthetic */ WebPlayHandler a;

        c(WebPlayHandler r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.web.d
        public void a() {
            m.l("FloatPlayWeb", "exitWebView", new Object[0]);
            this.a.a();
        }

        @Override // com.yy.appbase.service.web.d
        public void onRefreshComplete(@Nullable String r2, @Nullable String r3) {
            m.l("FloatPlayWeb", "onLoadFinish", new Object[0]);
        }

        @Override // com.yy.appbase.service.web.d
        public /* synthetic */ void showNetError(String r1, int r2, String r3, String r4) {
            com.yy.appbase.service.web.c.c(this, r1, r2, r3, r4);
        }
    }

    static {
        v = new b(null);
    }

    public WebPlayHandler(@NotNull final ViewGroup r4, @NotNull com.yy.hiyo.wallet.base.floatplay.a r5, @NotNull final g r6) {
        Intrinsics.checkNotNullParameter(r4, "container");
        Intrinsics.checkNotNullParameter(r5, "startParam");
        Intrinsics.checkNotNullParameter(r6, "handlerCallback");
        super(r4, r5, r6);
        this.j = k.b(new WebPlayHandler$rootView$2(r4));
        this.k = k.b(new WebPlayHandler$minBtn$2(r4));
        this.l = k.b(new WebPlayHandler$closeBtn$2(r4));
        this.m = k.b(new WebPlayHandler$dragBtn$2(r4));
        this.q = w0.j(r4.getContext());
        this.s = w0.g(r4.getContext()) - f.f;
        LayoutInflater.from(r4.getContext()).inflate(R.layout.view_float_play_web, r4, true);
        j(r5, G());
        this.q = w0.j(r4.getContext());
        G().setOnClickListener(new com.yy.hiyo.wallet.floatplay.web.b());
        D().setOnClickListener(new com.yy.hiyo.wallet.floatplay.web.c(this, r6));
        F().setOnClickListener(new d(this));
        E().setOnTouchListener(new a(this));
        E().post(new e(this));
        H(r5.f());
    }

    public static final /* synthetic */ void A(WebPlayHandler r0, float r1) {
        r0.p = r1;
    }

    private final void B() {
        m.l("FloatPlayWeb", "destroyWebView", new Object[0]);
        WebViewPage r0 = this.n;
        if (r0 != null) goto L5;
    L16:
        this.n = null;
        return;
    L5:
        if (r0.getParent() != null) goto L7;
    L15:
        r0.destroy();
        goto L16
    L7:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L15;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L10
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L10
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L10
    L10:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L15;
        throw e;
    }

    private final void C(float r8, float r9) {
        float r0 = r8 - this.o;
        float r1 = r9 - this.p;
        float r2 = G().getX() + r0;
        float r3 = G().getY() + r1;
        int r4 = this.u;
        if (r2 <= r4) goto L5;
    L9:
        float r5 = r4;
        this.o = r8;
        ViewGroup r10 = G();
        if (r2 <= r5) goto L12;
        int r6 = this.u;
    L13:
        r10.setX(r6);
    L14:
        int r11 = this.s;
        if (r3 > r11) goto L22;
        if (r3 < this.r) goto L22;
        if (Math.abs(r1) <= 5.0f) goto L28;
        G().setY(r3);
    L26:
        this.p = r9;
        return;
    L28:
        return;
    L22:
        if (r3 <= r11) goto L24;
        ViewGroup r12 = G();
        int r7 = this.s;
    L25:
        r12.setY(r7);
        goto L26
    L24:
        r12 = G();
        r7 = this.r;
        goto L25
    L12:
        r6 = this.t;
        goto L13
    L5:
        if (r2 < this.t) goto L9;
        if (Math.abs(r0) <= 5.0f) goto L14;
        this.o = r8;
        G().setX(r2);
        goto L14
    }

    private final ImageView D() {
        return (ImageView) this.l.getValue();
    }

    private final ImageView E() {
        return (ImageView) this.m.getValue();
    }

    private final ImageView F() {
        return (ImageView) this.k.getValue();
    }

    private final ViewGroup G() {
        return (ViewGroup) this.j.getValue();
    }

    private final void H(String r5) {
        m.l("FloatPlayWeb", "loadWeb url: %s", new Object[]{r5});
        if (this.n == null) goto L5;
        B();
    L5:
        WebViewPage r0 = new WebViewPage(h().getContext());
        this.n = r0;
        Intrinsics.e(r0);
        r0.setBackground(i.e("#88000000"));
        if (r0.getParent() != null) goto L8;
    L16:
        r0.setWebPageCallback(new c(this));
        ConstraintLayout.LayoutParams r2 = new ConstraintLayout.LayoutParams(0, 0);
        r2.h = 0;
        r2.k = 0;
        r2.q = 0;
        r2.s = 0;
        G().addView(r0, 0, r2);
        r0.lc("", r5);
        return;
    L8:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r3 = r0.getParent();     // Catch: Exception -> L11
        Intrinsics.f(r3, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
        ((ViewGroup) r3).removeView(r0);     // Catch: Exception -> L11
    L11:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L16;
        throw e;
    }

    public static /* synthetic */ void p(View r0) {
        t(r0);
    }

    public static /* synthetic */ void q(WebPlayHandler r0) {
        w(r0);
    }

    public static /* synthetic */ void r(WebPlayHandler r0, View r1) {
        v(r0, r1);
    }

    public static /* synthetic */ void s(WebPlayHandler r0, g r1, View r2) {
        u(r0, r1, r2);
    }

    private static final void t(View r0) {
    }

    private static final void u(WebPlayHandler r2, g r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$handlerCallback");
        m.l("FloatPlayWeb", "click closeBtn: %s", new Object[]{r2.toString()});
        r2.a();
        r3.b(r2);
    }

    private static final void v(WebPlayHandler r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b();
    }

    private static final void w(WebPlayHandler r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        int r0 = (r3.q - r3.E().getWidth()) - f.a;
        if (e0.f() == false) goto L5;
        int r1 = 0;
    L6:
        r3.t = r1;
        if (e0.f() == true) goto L10;
        r0 = 0;
    L10:
        r3.u = r0;
        return;
    L5:
        r1 = -r0;
        goto L6
    }

    public static final /* synthetic */ void x(WebPlayHandler r0, float r1, float r2) {
        r0.C(r1, r2);
    }

    public static final /* synthetic */ ImageView y(WebPlayHandler r0) {
        return r0.E();
    }

    public static final /* synthetic */ void z(WebPlayHandler r0, float r1) {
        r0.o = r1;
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.a, com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void a() {
        super.a();
        B();
        n().b(this);
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.a, com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void b() {
        super.b();
        B();
        h().removeView(G());
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.a, com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void destroy() {
        super.destroy();
        B();
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public boolean e() {
        return false;
    }

    @Override // com.yy.hiyo.wallet.floatplay.handler.a, com.yy.hiyo.wallet.floatplay.handler.b, com.yy.hiyo.wallet.floatplay.handler.f
    public void g() {
        super.g();
        ViewGroup r0 = G();
        if (r0.getParent() != null) goto L5;
    L13:
        h().addView(G());
        H(i().f());
        return;
    L5:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r1 = r0.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r1).removeView(r0);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }
}
