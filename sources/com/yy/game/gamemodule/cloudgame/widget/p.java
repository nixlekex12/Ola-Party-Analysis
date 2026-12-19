package com.yy.game.gamemodule.cloudgame.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.utils.e0;
import com.yy.game.databinding.u;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class p {

    @NotNull
    public static final a i = null;

    @NotNull
    private final Context a;

    @NotNull
    private final u b;

    @Nullable
    private View c;

    @Nullable
    private com.yy.game.gamemodule.cloudgame.d d;
    private boolean e;
    private boolean f;

    @Nullable
    private ObjectAnimator g;

    @Nullable
    private ViewGroup h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        i = new a(null);
    }

    public p(@NotNull Context r6) {
        Intrinsics.checkNotNullParameter(r6, "context");
        this.a = r6;
        LayoutInflater r3 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
        u r7 = u.c(r3, null, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(context, …ionPanelBinding::inflate)");
        this.b = r7;
        this.f = e0.f();
        r7.l.setOnClickListener(new k(this));
        r7.k.setOnClickListener(new l(this));
        r7.j.setOnClickListener(new m(this));
        r7.i.setOnClickListener(new n(this));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = u.c(r8, null, false);
        goto L7
    }

    public static /* synthetic */ void a(p r0, View r1) {
        f(r0, r1);
    }

    public static /* synthetic */ void b(p r0, View r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void c(p r0, View r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void d(p r0, View r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void e(p r0) {
        s(r0);
    }

    private static final void f(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.q(1);
        com.yy.game.gamemodule.cloudgame.d r2 = r0.d;
        if (r2 == null) goto L6;
        r2.H0(1);
        return;
    }

    private static final void g(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.q(2);
        com.yy.game.gamemodule.cloudgame.d r2 = r0.d;
        if (r2 == null) goto L6;
        r2.H0(2);
        return;
    }

    private static final void h(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.q(3);
        com.yy.game.gamemodule.cloudgame.d r2 = r0.d;
        if (r2 == null) goto L6;
        r2.H0(3);
        return;
    }

    private static final void i(p r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.q(4);
        com.yy.game.gamemodule.cloudgame.d r2 = r0.d;
        if (r2 == null) goto L6;
        r2.H0(4);
        return;
    }

    private final void j() {
        this.b.l.setSelected(false);
        this.b.k.setSelected(false);
        this.b.j.setSelected(false);
        this.b.i.setSelected(false);
        this.b.h.setVisibility(8);
        this.b.g.setVisibility(8);
        this.b.f.setVisibility(8);
        this.b.d.setVisibility(8);
    }

    private final void m() {
        ViewGroup r0 = this.h;
        if (r0 == null) goto L5;
        float r1 = r0.getWidth();
    L7:
        if (this.f == false) goto L9;
        ObjectAnimator r2 = com.yy.base.ani.g.a(k(), View.TRANSLATION_X, new float[]{-k().getWidth(), 0.0f});
    L10:
        this.g = r2;
        if (r2 == null) goto L14;
        r2.setDuration(300);
    L14:
        ObjectAnimator r3 = this.g;
        if (r3 == null) goto L19;
        r3.setInterpolator(new AccelerateDecelerateInterpolator());
        return;
    L19:
        return;
    L9:
        r2 = com.yy.base.ani.g.a(k(), View.TRANSLATION_X, new float[]{r1, r1 - k().getWidth()});
        goto L10
    L5:
        r1 = 0.0f;
        goto L7
    }

    private final void q(int r4) {
        j();
        if (r4 != 1) goto L5;
        this.b.l.setSelected(true);
        YYImageView r5 = this.b.h;
    L15:
        r5.setVisibility(0);
        return;
    L5:
        if (r4 != 2) goto L7;
        this.b.k.setSelected(true);
        r5 = this.b.g;
        goto L15
    L7:
        if (r4 != 3) goto L9;
        this.b.j.setSelected(true);
        r5 = this.b.f;
        goto L15
    L9:
        if (r4 != 4) goto L17;
        this.b.i.setSelected(true);
        r5 = this.b.d;
        goto L15
    }

    private static final void s(p r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.m();
        ObjectAnimator r2 = r1.g;
        if (r2 == null) goto L6;
        r2.start();
        return;
    }

    @NotNull
    public final View k() {
        if (this.c != null) goto L5;
        this.c = this.b.b();
        q(1);
        View r1 = this.c;
        Intrinsics.e(r1);
        r1.setClickable(true);
    L5:
        View r0 = this.c;
        Intrinsics.e(r0);
        return r0;
    }

    public final void l() {
        ObjectAnimator r0 = this.g;
        if (r0 == null) goto L5;
        r0.reverse();
    L5:
        this.e = false;
    }

    public final boolean n() {
        return this.e;
    }

    public final void o(@Nullable com.yy.game.gamemodule.cloudgame.d r1) {
        this.d = r1;
    }

    public final void p(boolean r1) {
        this.f = r1;
    }

    public final void r(@NotNull ViewGroup r5) {
        Intrinsics.checkNotNullParameter(r5, "container");
        this.h = r5;
        if (k().getParent() != null) goto L5;
        r5.addView(k(), new ViewGroup.LayoutParams(-2, -1));
        k().measure(-2, -1);
    L5:
        View r0 = k();
        if (this.f == false) goto L8;
        float r6 = -k().getMeasuredWidth();
    L9:
        r0.setTranslationX(r6);
        k().post(new o(this));
        this.e = true;
        return;
    L8:
        r6 = r5.getWidth();
        goto L9
    }
}
