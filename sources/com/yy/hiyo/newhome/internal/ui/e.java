package com.yy.hiyo.newhome.internal.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.opensource.svgaplayer.SVGAImageView;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.constant.RefreshState;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.yy.appbase.callback.g;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"RestrictedApi"})
@SourceDebugExtension
public final class e extends com.scwang.smartrefresh.layout.internal.b implements com.scwang.smartrefresh.layout.api.f {

    @Nullable
    private SVGAImageView c;

    @Nullable
    private SVGAImageView d;

    @NotNull
    private final FrameLayout f;

    public static final class a extends g {
        final /* synthetic */ SVGAImageView a;

        a(SVGAImageView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(SVGAImageView r0) {
            c(r0);
        }

        private static final void c(SVGAImageView r3) {
            Intrinsics.checkNotNullParameter(r3, "$it");
            r3.H(0.45d, false);
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (Build.VERSION.SDK_INT < 24) goto L5;
            this.a.H(0.45d, false);
            return;
        L5:
            final SVGAImageView r0 = this.a;
            r0.postOnAnimation(new d(r0));
        }
    }

    public static final class b extends g {
        final /* synthetic */ SVGAImageView a;

        b(SVGAImageView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(SVGAImageView r0) {
            c(r0);
        }

        private static final void c(SVGAImageView r3) {
            Intrinsics.checkNotNullParameter(r3, "$it");
            r3.H(0.36d, true);
        }

        @Override // com.yy.appbase.callback.g, com.opensource.svgaplayer.e
        public void onFinished() {
            if (Build.VERSION.SDK_INT < 24) goto L5;
            this.a.H(0.36d, true);
            return;
        L5:
            final SVGAImageView r0 = this.a;
            r0.postOnAnimation(new f(r0));
        }
    }

    public e(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, null, 0);
        FrameLayout r0 = new FrameLayout(r4);
        this.f = r0;
        RelativeLayout.LayoutParams r5 = new RelativeLayout.LayoutParams(-1, w0.d(125));
        r5.addRule(14);
        addView(r0, r5);
    }

    public static /* synthetic */ void d(SVGAImageView r0) {
        o(r0);
    }

    public static /* synthetic */ void l(SVGAImageView r0) {
        n(r0);
    }

    private final void m() {
        SVGAImageView r0 = this.c;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        final SVGAImageView r1 = this.c;
        if (r1 == null) goto L8;
        r1.post(new com.yy.hiyo.newhome.internal.ui.b(r1));
    L8:
        this.c = null;
        SVGAImageView r2 = this.d;
        if (r2 == null) goto L11;
        r2.I();
    L11:
        final SVGAImageView r3 = this.d;
        if (r3 == null) goto L14;
        r3.post(new c(r3));
    L14:
        this.d = null;
    }

    private static final void n(SVGAImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "$it");
        if (r2.getParent() != null) goto L5;
        return;
    L5:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    private static final void o(SVGAImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "$it");
        if (r2.getParent() != null) goto L5;
        return;
    L5:
        if ((r2.getParent() instanceof ViewGroup) == false) goto L16;
        ViewParent r0 = r2.getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(r2);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L18;
        throw e;
    L18:
        return;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    @NotNull
    public SpinnerStyle getSpinnerStyle() {
        return SpinnerStyle.Translate;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public int h(@NotNull i r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "refreshLayout");
        m();
        return super.h(r2, r3);
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.listener.f
    public void i(@NotNull i r2, @NotNull RefreshState r3, @NotNull RefreshState r4) {
        Intrinsics.checkNotNullParameter(r2, "refreshLayout");
        Intrinsics.checkNotNullParameter(r3, "oldState");
        Intrinsics.checkNotNullParameter(r4, "newState");
        super.i(r2, r3, r4);
        if (r4 != RefreshState.PullDownCanceled) goto L6;
        m();
        return;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void j(@NotNull i r7, int r8, int r9) {
        Intrinsics.checkNotNullParameter(r7, "refreshLayout");
        super.j(r7, r8, r9);
        if (this.d != null) goto L5;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        SVGAImageView r10 = new SVGAImageView(r1, null, 0, 6, null);
        r10.setFillMode(SVGAImageView.FillMode.Forward);
        r10.setLoops(1);
        float r11 = 125;
        FrameLayout.LayoutParams r12 = new FrameLayout.LayoutParams(w0.d(r11), w0.d(r11));
        r12.gravity = 81;
        this.f.addView(r10, r12);
        this.d = r10;
    L5:
        SVGAImageView r13 = this.d;
        if (r13 != null) goto L8;
    L12:
        SVGAImageView r14 = this.c;
        if (r14 == null) goto L15;
        r14.I();
    L15:
        SVGAImageView r15 = this.c;
        if (r15 == null) goto L19;
        k.E(r15);
        return;
    L19:
        return;
    L8:
        if (r13.m() == true) goto L12;
        r13.setCallback(new b(r13));
        SVGAImageView r16 = this.d;
        if (r16 == null) goto L12;
        com.yy.hiyo.dyres.inner.d r17 = com.yy.hiyo.newhome.a.f;
        Intrinsics.checkNotNullExpressionValue(r17, "v5_header_release");
        ViewExtensionsKt.k(r16, r17);
        goto L12
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void k(boolean r7, float r8, int r9, int r10, int r11) {
        super.k(r7, r8, r9, r10, r11);
        if (r7 == true) goto L6;
        return;
    L6:
        if (this.c != null) goto L8;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        SVGAImageView r12 = new SVGAImageView(r1, null, 0, 6, null);
        r12.setFillMode(SVGAImageView.FillMode.Forward);
        r12.setLoops(1);
        float r13 = 50;
        FrameLayout.LayoutParams r14 = new FrameLayout.LayoutParams(w0.d(r13), w0.d(r13));
        r14.gravity = 81;
        this.f.addView(r12, r14);
        this.c = r12;
    L8:
        SVGAImageView r15 = this.c;
        if (r15 == null) goto L11;
        k.Y(r15);
    L11:
        SVGAImageView r16 = this.c;
        if (r16 == null) goto L17;
        float r17 = r8 * 1.2f;
        r16.setAlpha(Math.min(1.0f, r17));
        r16.setScaleX(Math.min(1.0f, r17));
        r16.setScaleY(Math.min(1.0f, r17));
        if (r16.m() == true) goto L18;
        r16.setCallback(new a(r16));
        com.yy.hiyo.dyres.inner.d r18 = com.yy.hiyo.newhome.a.e;
        Intrinsics.checkNotNullExpressionValue(r18, "v5_header_pull");
        ViewExtensionsKt.k(r16, r18);
        return;
    L18:
        return;
    }
}
