package com.yy.hiyo.bbs.bussiness.tag.topicsquare.channels;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.yy.base.utils.w0;
import com.yy.framework.core.ui.l;
import com.yy.hiyo.bbs.b1;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ViewConstructor"})
public final class i extends l {

    @NotNull
    private final e a;

    public i(@NotNull Context r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "tagId");
        super(r3);
        e r0 = new e(r4);
        this.a = r0;
        this.mShowAnim = createBottomShowAnimation();
        this.mHideAnim = createBottomHideAnimation();
        float r5 = (w0.g(r3) * 360) / 640.0f;
        TagLinkPage r6 = r0.a((FragmentActivity) r3);
        RelativeLayout.LayoutParams r1 = new RelativeLayout.LayoutParams(-1, (int) r5);
        r1.addRule(12);
        Unit r7 = Unit.a;
        setContent(r6, r1);
    }

    public static /* synthetic */ void U(i r0, ValueAnimator r1) {
        V(r0, r1);
    }

    private static final void V(i r1, ValueAnimator r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "animation");
        Object r3 = r2.getAnimatedValue();
        Intrinsics.f(r3, "null cannot be cast to non-null type kotlin.Float");
        r1.setBackgroundColor(Color.argb((int) (((Float) r3).floatValue() * 255), 0, 0, 0));
    }

    private final void dimBg(boolean r2) {
        if (r2 == false) goto L5;
        ValueAnimator r3 = com.yy.base.ani.h.ofFloat(new float[]{0.0f, 0.3f});
        String r0 = "ofFloat(0f, 0.3f)";
    L6:
        Intrinsics.checkNotNullExpressionValue(r3, r0);
        r3.addUpdateListener(new h(this));
        com.yy.base.ani.a.c(r3, this, "TagLinkPanel");
        r3.start();
        return;
    L5:
        r3 = com.yy.base.ani.h.ofFloat(new float[]{0.3f, 0.0f});
        r0 = "ofFloat(0.3f, 0f)";
        goto L6
    }

    @Override // com.yy.framework.core.ui.l, com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.framework.core.ui.l
    protected void onHide() {
        super.onHide();
        dimBg(false);
        this.a.b();
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShow() {
        super.onShow();
        dimBg(true);
        b1.a.k();
        this.a.d();
    }

    @Override // com.yy.framework.core.ui.l
    protected void onShown() {
        super.onShown();
        this.a.c();
    }
}
