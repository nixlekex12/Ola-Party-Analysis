package com.yy.hiyo.mixmodule.minilist.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.LinearLayout;
import com.live.party.R;
import com.yy.appbase.f;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class MiniListView extends YYLinearLayout implements com.yy.hiyo.mixmodule.minilist.a {

    @NotNull
    private final com.yy.hiyo.mixmodule.minilist.b a;
    private int b;
    private int c;

    @NotNull
    private final j d;

    @NotNull
    private final j f;
    private int g;
    private float h;
    private boolean i;
    private int j;

    @NotNull
    private final a k;

    public static final class a implements Animation.AnimationListener {
        final /* synthetic */ MiniListView a;

        a(MiniListView r1) {
            this.a = r1;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(@Nullable Animation r2) {
            MiniListView.z(this.a, false);
            MiniListView.u(this.a).p4();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(@Nullable Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(@Nullable Animation r2) {
            MiniListView.z(this.a, true);
        }
    }

    public MiniListView(@NotNull Context r5, @NotNull com.yy.hiyo.mixmodule.minilist.b r6, int r7, int r8) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "callBack");
        super(r5);
        this.a = r6;
        this.d = k.b(new MiniListView$rootView$2(this));
        this.f = k.b(new MiniListView$container$2(this));
        this.g = R.drawable.bg_left;
        this.h = 1.0f;
        View.inflate(getContext(), R.layout.layout_float_container, this);
        getRootView().setOnClickListener(new c(this));
        this.c = w0.g(r5);
        this.b = w0.j(r5);
        ViewGroup.LayoutParams r9 = getContainer().getLayoutParams();
        Intrinsics.f(r9, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams r10 = (LinearLayout.LayoutParams) r9;
        if (Math.abs(r8) >= (this.c / 2)) goto L5;
        getRootView().setGravity(48);
        r10.topMargin = Math.abs(r8) + f.f;
        r10.bottomMargin = 0;
    L6:
        getContainer().setLayoutParams(r10);
        YYLinearLayout r11 = getContainer();
        if (r7 != 0) goto L9;
        int r12 = 8388611;
    L10:
        r11.setGravity(r12);
        if (e0.f() == false) goto L14;
        if (r7 != 0) goto L14;
    L16:
        this.g = R.drawable.bg_left;
        this.h = -1.0f;
        this.j = 1;
    L18:
        this.k = new a(this);
        return;
    L14:
        if (e0.i() == false) goto L17;
        if (r7 != 0) goto L16;
    L17:
        this.g = R.drawable.bg_right;
        this.j = 0;
        this.h = 1.0f;
        goto L18
    L9:
        r12 = 8388613;
        goto L10
    L5:
        getRootView().setGravity(80);
        r10.bottomMargin = this.c - Math.abs(r8);
        r10.topMargin = 0;
        goto L6
    }

    private final Animation A() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, this.h, 1, 0.0f, 1, 0.0f, 1, 0.0f);
        r1.setDuration(300);
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        return r0;
    }

    private final Animation B() {
        AnimationSet r0 = new AnimationSet(false);
        TranslateAnimation r1 = new TranslateAnimation(1, 0.0f, 1, this.h, 1, 0.0f, 1, 0.0f);
        r1.setDuration(200);
        r0.addAnimation(r1);
        r0.setFillAfter(true);
        r0.setAnimationListener(this.k);
        return r0;
    }

    private final YYLinearLayout getContainer() {
        Object r0 = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-container>(...)");
        return (YYLinearLayout) r0;
    }

    private final YYLinearLayout getRootView() {
        Object r0 = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(r0, "<get-rootView>(...)");
        return (YYLinearLayout) r0;
    }

    public static /* synthetic */ void r(MiniListView r0, View r1) {
        s(r0, r1);
    }

    private static final void s(MiniListView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r0.i == true) goto L6;
        r0.getContainer().startAnimation(r0.B());
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.mixmodule.minilist.b u(MiniListView r0) {
        return r0.a;
    }

    public static final /* synthetic */ void z(MiniListView r0, boolean r1) {
        r0.i = r1;
    }

    @Override // com.yy.hiyo.mixmodule.minilist.a
    public void Q(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        getContainer().removeView(r2);
    }

    @Override // com.yy.hiyo.mixmodule.minilist.a
    public void b(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "view");
        LinearLayout.LayoutParams r0 = new LinearLayout.LayoutParams(w0.d(190.0f), f.j);
        r0.topMargin = -f.c;
        r4.setLayoutParams(r0);
        r4.setBackgroundResource(this.g);
        r4.setLayoutDirection(this.j);
        getContainer().addView(r4);
    }

    @Override // com.yy.hiyo.mixmodule.minilist.a
    @NotNull
    /* JADX INFO: renamed from: getContainer, reason: collision with other method in class */
    public ViewGroup mo788getContainer() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getContainer().startAnimation(A());
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        getContainer().removeAllViews();
        super.onDetachedFromWindow();
    }
}
