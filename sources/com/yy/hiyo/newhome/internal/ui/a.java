package com.yy.hiyo.newhome.internal.ui;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.opensource.svgaplayer.SVGAImageView;
import com.scwang.smartrefresh.layout.api.i;
import com.scwang.smartrefresh.layout.constant.SpinnerStyle;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"RestrictedApi"})
@SourceDebugExtension
public final class a extends com.scwang.smartrefresh.layout.internal.b implements com.scwang.smartrefresh.layout.api.e {

    @Nullable
    private SVGAImageView c;

    public a(@NotNull Context r3) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, null, 0);
    }

    @Override // com.scwang.smartrefresh.layout.api.e
    public boolean a(boolean r1) {
        return true;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    @NotNull
    public SpinnerStyle getSpinnerStyle() {
        return SpinnerStyle.Translate;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public int h(@NotNull i r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "refreshLayout");
        SVGAImageView r0 = this.c;
        if (r0 == null) goto L5;
        r0.I();
    L5:
        SVGAImageView r1 = this.c;
        if (r1 != null) goto L8;
    L18:
        this.c = null;
        return super.h(r4, r5);
    L8:
        if (r1.getParent() == null) goto L18;
        if ((r1.getParent() instanceof ViewGroup) == false) goto L18;
        ViewParent r2 = r1.getParent();     // Catch: Exception -> L13
        Intrinsics.f(r2, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L13
        ((ViewGroup) r2).removeView(r1);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (g.f == false) goto L18;
        throw e;
    }

    @Override // com.scwang.smartrefresh.layout.internal.b, com.scwang.smartrefresh.layout.api.g
    public void k(boolean r7, float r8, int r9, int r10, int r11) {
        super.k(r7, r8, r9, r10, r11);
        if (this.c != null) goto L5;
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        SVGAImageView r12 = new SVGAImageView(r1, null, 0, 6, null);
        r12.setFillMode(SVGAImageView.FillMode.Forward);
        r12.setLoops(Integer.MAX_VALUE);
        float r13 = 54;
        RelativeLayout.LayoutParams r14 = new RelativeLayout.LayoutParams(w0.d(r13), w0.d(r13));
        r14.addRule(14);
        addView(r12, r14);
        this.c = r12;
    L5:
        SVGAImageView r15 = this.c;
        if (r15 != null) goto L8;
        return;
    L8:
        if (r15.m() == true) goto L12;
        ViewExtensionsKt.l(r15, "loading.svga", true);
        return;
    }
}
