package com.yy.hiyo.bbs.base;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.h1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class PublishPostGuideView extends YYConstraintLayout {

    @NotNull
    private final com.yy.hiyo.bbs.base.databinding.b d;

    @Nullable
    private BasePostInfo f;
    private int g;

    @Nullable
    private ValueAnimator h;
    private int i;
    private int j;

    @Nullable
    private List<? extends com.yy.hiyo.share.base.a> k;

    public PublishPostGuideView(@NotNull Context r4, @NotNull AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attrs");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.bbs.base.databinding.b r7 = com.yy.hiyo.bbs.base.databinding.b.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…tSuccessBinding::inflate)");
        this.d = r7;
        this.g = 2;
        y3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = com.yy.hiyo.bbs.base.databinding.b.c(r8, this, true);
        goto L7
    }

    private static final void B3(PublishPostGuideView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.H3(r0.i);
    }

    private static final void C3(PublishPostGuideView r3, ValueAnimator r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "it");
        YYImageView r0 = r3.d.d;
        Object r1 = r4.getAnimatedValue();
        Intrinsics.f(r1, "null cannot be cast to non-null type kotlin.Float");
        r0.setScaleX(((Float) r1).floatValue());
        YYImageView r5 = r3.d.d;
        Object r6 = r4.getAnimatedValue();
        Intrinsics.f(r6, "null cannot be cast to non-null type kotlin.Float");
        r5.setScaleY(((Float) r6).floatValue());
    }

    private final void H3(int r10) {
        if (this.f == null) goto L6;
        com.yy.hiyo.bbs.base.service.c r0 = (com.yy.hiyo.bbs.base.service.c) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.c.class);
        BasePostInfo r1 = this.f;
        Intrinsics.e(r1);
        r0.cB(r1, new com.yy.hiyo.share.base.bean.c(0, "", "", r10), this.g);
        return;
    }

    public static /* synthetic */ String r3() {
        return w3();
    }

    public static /* synthetic */ void s3(PublishPostGuideView r0, ValueAnimator r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void t3(PublishPostGuideView r0, View r1) {
        B3(r0, r1);
    }

    public static /* synthetic */ void u3(PublishPostGuideView r0, View r1) {
        z3(r0, r1);
    }

    private final void v3() {
        if (this.k != null) goto L10;
        com.yy.hiyo.share.base.c r0 = (com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class);
        if (r0 == null) goto L8;
        this.k = r0.r0(new w());
    L8:
        if (this.k != null) goto L10;
        return;
    L10:
        int r1 = 0;
        List<? extends com.yy.hiyo.share.base.a> r2 = this.k;
        Intrinsics.e(r2);
        int r3 = r2.size();
        if (r3 >= 0) goto L13;
        return;
    L13:
        if (r1 > 1) goto L14;
        y.a r4 = y.d;
        List<? extends com.yy.hiyo.share.base.a> r5 = this.k;
        Intrinsics.e(r5);
        y r6 = r4.a(r5.get(r1));
        if (r1 == 0) goto L20;
        if (r1 != 1) goto L22;
        this.j = r6.a();
        this.d.c.setImageResource(r6.b());
        YYTextView r7 = this.d.g;
    L21:
        r7.setText(x0.k(r6.c()));
    L22:
        if (r1 == r3) goto L27;
        r1 = r1 + 1;
        goto L13
    L27:
        return;
    L20:
        this.i = r6.a();
        this.d.d.setImageResource(r6.b());
        r7 = this.d.h;
        goto L21
    }

    private static final String w3() {
        return "bbs";
    }

    private final void y3() {
        this.d.f.setOnClickListener(new t(this));
        this.d.k.setOnClickListener(new u(this));
        ValueAnimator r1 = com.yy.base.ani.h.ofFloat(new float[]{0.9f, 1.1f});
        this.h = r1;
        com.yy.base.ani.a.c(r1, this, "PublishPostGuideView");
        ValueAnimator r2 = this.h;
        if (r2 == null) goto L6;
        r2.setDuration(500);
    L6:
        ValueAnimator r3 = this.h;
        if (r3 == null) goto L10;
        r3.setRepeatCount(-1);
    L10:
        ValueAnimator r4 = this.h;
        if (r4 == null) goto L14;
        r4.setRepeatMode(2);
    L14:
        ValueAnimator r0 = this.h;
        if (r0 == null) goto L17;
        r0.addUpdateListener(new v(this));
    L17:
        v3();
    }

    private static final void z3(PublishPostGuideView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.H3(r0.j);
    }

    public final void D3(@Nullable Object r2, int r3) {
        if ((r2 instanceof h1) == false) goto L6;
        this.f = ((h1) r2).b();
        this.g = r3;
        return;
    }

    @Nullable
    public final List<com.yy.hiyo.share.base.a> getChannelList() {
        return this.k;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ValueAnimator r0 = this.h;
        if (r0 == null) goto L6;
        r0.start();
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator r0 = this.h;
        if (r0 == null) goto L6;
        r0.cancel();
        return;
    }

    @Override // android.view.View
    protected void onVisibilityChanged(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "changedView");
        super.onVisibilityChanged(r2, r3);
        if (com.yy.appbase.unifyconfig.config.opt.crash.a.j() == true) goto L5;
    L6:
        ValueAnimator r4 = this.h;
        if (r4 == null) goto L18;
        if (r3 != 0) goto L14;
        Intrinsics.e(r4);
        if (r4.isRunning() == true) goto L19;
        ValueAnimator r5 = this.h;
        if (r5 == null) goto L20;
        r5.start();
        return;
    L20:
        return;
    L19:
        return;
    L14:
        if (r4 == null) goto L22;
        r4.cancel();
        return;
    L22:
        return;
    L18:
        return;
    L5:
        if (Intrinsics.c(r2, this) == true) goto L6;
    }

    public final void setChannelList(@Nullable List<? extends com.yy.hiyo.share.base.a> r1) {
        this.k = r1;
    }
}
