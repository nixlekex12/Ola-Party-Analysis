package com.yy.game.gamemodule.cloudgame.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import com.yy.game.databinding.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class FunctionContainer extends YYFrameLayout implements com.yy.game.gamemodule.cloudgame.b, com.yy.game.gamemodule.cloudgame.d {

    @Nullable
    private com.yy.game.gamemodule.cloudgame.c a;

    @Nullable
    private ObjectAnimator b;
    private boolean c;

    @NotNull
    private final r d;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final kotlin.j g;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ FunctionContainer a;

        a(FunctionContainer r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationEnd(r2, r3);
            if (r3 == false) goto L6;
            FunctionContainer.Bc(this.a).f.setVisibility(8);
            FunctionContainer.Bc(this.a).b.setVisibility(0);
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            super.onAnimationStart(r2, r3);
            if (r3 == true) goto L6;
            FunctionContainer.Bc(this.a).f.setVisibility(0);
            FunctionContainer.Bc(this.a).b.setVisibility(8);
            return;
        }
    }

    public FunctionContainer(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public FunctionContainer(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.c = e0.f();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        r r8 = r.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…ontainerBinding::inflate)");
        this.d = r8;
        this.f = kotlin.k.b(new FunctionContainer$mInitialTask$2(this));
        this.g = kotlin.k.b(new FunctionContainer$mResolutionManager$2(this));
        r8.i.setOnClickListener(new d(this));
        r8.b.setOnClickListener(new e(this));
        r8.h.setOnClickListener(new f(this));
        r8.j.setOnClickListener(new g(this));
        r8.c.setCallback(this);
        getMResolutionManager().o(this);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r9 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = r.b(r9, this);
        goto L7
    }

    private static final void Ac(FunctionContainer r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getMResolutionManager().n() == false) goto L6;
        r1.getMResolutionManager().l();
        r1.d.f.setVisibility(0);
        r1.setClickable(false);
        return;
    }

    public static final /* synthetic */ r Bc(FunctionContainer r0) {
        return r0.d;
    }

    public static final /* synthetic */ ObjectAnimator Cc(FunctionContainer r0) {
        return r0.b;
    }

    private static final void Fc(FunctionContainer r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Ic(r1.c);
        r1.Kc();
    }

    private final void Ic(boolean r9) {
        float r0 = 0.0f;
        if (r9 == false) goto L5;
        this.b = com.yy.base.ani.g.a(this.d.f, View.TRANSLATION_X, new float[]{w0.d(36.0f) - this.d.f.getWidth(), 0.0f});
        getMResolutionManager().p(r9);
    L7:
        if (this.c == r9) goto L13;
        YYConstraintLayout r1 = this.d.f;
        if (r9 == true) goto L12;
        r0 = 180.0f;
    L12:
        r1.setRotationY(r0);
    L13:
        getMResolutionManager().p(r9);
        this.c = r9;
        ObjectAnimator r10 = this.b;
        Intrinsics.e(r10);
        Jc(r10);
        return;
    L5:
        this.b = com.yy.base.ani.g.a(this.d.f, View.TRANSLATION_X, new float[]{getWidth() - w0.d(36.0f), getWidth() - this.d.f.getWidth()});
        goto L7
    }

    private final void Jc(ObjectAnimator r3) {
        r3.setDuration(300);
        r3.setInterpolator(new AccelerateDecelerateInterpolator());
        r3.addListener(new a(this));
    }

    private final void Kc() {
        if (e0.i() == false) goto L6;
        this.d.f.setRotationY(180.0f);
        this.d.c.setRotationY(180.0f);
        this.d.f.setTranslationX(getWidth() - this.d.f.getWidth());
        this.d.c.setTranslationX(getWidth() - this.d.c.getWidth());
        return;
    }

    public static /* synthetic */ void gc(FunctionContainer r0) {
        Fc(r0);
    }

    private final Runnable getMInitialTask() {
        return (Runnable) this.f.getValue();
    }

    private final p getMResolutionManager() {
        return (p) this.g.getValue();
    }

    public static /* synthetic */ void hc(FunctionContainer r0, View r1) {
        wc(r0, r1);
    }

    public static /* synthetic */ void jc(FunctionContainer r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void lc(FunctionContainer r0, View r1) {
        uc(r0, r1);
    }

    public static /* synthetic */ void mc(FunctionContainer r0, View r1) {
        xc(r0, r1);
    }

    public static /* synthetic */ void pc(FunctionContainer r0, View r1) {
        qc(r0, r1);
    }

    private static final void qc(FunctionContainer r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.game.gamemodule.cloudgame.c r2 = r0.a;
        if (r2 == null) goto L6;
        r2.r();
        return;
    }

    private static final void uc(FunctionContainer r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ObjectAnimator r2 = r0.b;
        if (r2 == null) goto L6;
        r2.start();
        return;
    }

    private static final void wc(FunctionContainer r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.d.f.getVisibility() != r1.getVisibility()) goto L8;
        u.Z(r1.getMInitialTask());
        ObjectAnimator r3 = r1.b;
        if (r3 == null) goto L9;
        r3.reverse();
        return;
    L9:
        return;
    }

    private static final void xc(final FunctionContainer r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.d.f.setVisibility(8);
        u.Z(r1.getMInitialTask());
        r1.getMResolutionManager().r(r1);
        r1.setOnClickListener(new h(r1));
    }

    public final void Ec() {
        this.d.f.post(new i(this));
        u.X(getMInitialTask(), 10000);
    }

    @Override // com.yy.game.gamemodule.cloudgame.d
    public void H0(int r2) {
        com.yy.game.gamemodule.cloudgame.c r0 = this.a;
        if (r0 == null) goto L6;
        r0.H0(r2);
        return;
    }

    @Nullable
    public final com.yy.game.gamemodule.cloudgame.c getCallback() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCallback(@Nullable com.yy.game.gamemodule.cloudgame.c r1) {
        this.a = r1;
    }

    @Override // com.yy.game.gamemodule.cloudgame.b
    public void v5(int r4, boolean r5) {
        if (r4 != 1) goto L5;
        this.d.b.setVisibility(8);
        this.d.d.setVisibility(0);
        return;
    L5:
        if (r4 != 2) goto L11;
        this.d.b.setVisibility(0);
        this.d.d.setVisibility(8);
        r r6 = this.d;
        r6.f.setTranslationY(r6.c.getTranslationY());
        Ic(r5);
        return;
    }
}
