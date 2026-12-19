package com.yy.hiyo.channel.plugins.radio.bubble.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.yy.base.ani.h;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.logger.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public abstract class a extends RecycleImageView implements g {

    @NotNull
    public static final b p = null;

    @Nullable
    private final com.yy.appbase.callback.f m;

    @Nullable
    private PointF n;

    @NotNull
    private final ValueAnimator o;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.bubble.widget.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1628a implements Animator.AnimatorListener {
        final /* synthetic */ a a;

        C1628a(a r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r3) {
            Intrinsics.checkNotNullParameter(r3, "animation");
            com.yy.appbase.callback.f r0 = this.a.getAnimListener();
            if (r0 == null) goto L5;
            r0.onAnimationEnd(r3);
        L5:
            a r4 = this.a;
            if (r4.getParent() != null) goto L8;
            return;
        L8:
            if ((r4.getParent() instanceof ViewGroup) == false) goto L19;
            ViewParent r1 = r4.getParent();     // Catch: Exception -> L11
            Intrinsics.f(r1, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L11
            ((ViewGroup) r1).removeView(r4);     // Catch: Exception -> L11
            return;
        L11:
            e = move-exception;
            m.e("removeSelfFromParent", e);
            if (com.yy.base.g.f == false) goto L21;
            throw e;
        L21:
            return;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            com.yy.appbase.callback.f r0 = this.a.getAnimListener();
            if (r0 == null) goto L6;
            r0.onAnimationStart(r2);
            return;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        p = new b(null);
    }

    public a(@Nullable Context r1, @Nullable com.yy.appbase.callback.f r2) {
        super(r1);
        this.m = r2;
        ValueAnimator r3 = h.ofFloat(new float[]{0.0f, 1.0f});
        Intrinsics.checkNotNullExpressionValue(r3, "ofFloat(0f, 1f)");
        this.o = r3;
        r3.addListener(new C1628a(this));
    }

    @Nullable
    public final com.yy.appbase.callback.f getAnimListener() {
        return this.m;
    }

    @Nullable
    protected final PointF getCurPointF() {
        return this.n;
    }

    @NotNull
    protected final ValueAnimator getValueAnimator() {
        return this.o;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    protected final void setCurPointF(@Nullable PointF r1) {
        this.n = r1;
    }
}
