package com.yy.hiyo.camera.base;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import com.yy.base.imageloader.g;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    @NotNull
    public static final b a = null;

    @Nullable
    private static Rect b;

    @Nullable
    private static Rect c;

    @Nullable
    private static WeakReference<Drawable> d;

    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ View a;
        final /* synthetic */ Function0<Unit> b;

        a(View r1, Function0<Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r2) {
            Intrinsics.checkNotNullParameter(r2, "animation");
            this.a.setAnimation(null);
            Function0<Unit> r3 = this.b;
            if (r3 == null) goto L6;
            r3.invoke();
            return;
        }
    }

    static {
        a = new b();
    }

    private b() {
    }

    @Nullable
    public final Rect a() {
        Rect r0 = b;
        b = null;
        return r0;
    }

    @Nullable
    public final Drawable b() {
        WeakReference<Drawable> r0 = d;
        if (r0 == null) goto L5;
        Drawable r1 = r0.get();
    L6:
        WeakReference<Drawable> r2 = d;
        if (r2 == null) goto L9;
        r2.clear();
    L9:
        return r1;
    L5:
        r1 = null;
        goto L6
    }

    public final void c(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "v");
        Rect r0 = new Rect();
        a.e(r3);
        r3.getGlobalVisibleRect(r0);
        b = r0;
    }

    public final void d(@NotNull Drawable r2) {
        Intrinsics.checkNotNullParameter(r2, "drawable");
        d = new WeakReference(r2);
    }

    public final void e(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "v");
        if ((r4 instanceof ImageView) == false) goto L8;
        ImageView r5 = (ImageView) r4;
        Bitmap r0 = g.m(r5.getDrawable());
        if (r0 == null) goto L9;
        d = new WeakReference(new BitmapDrawable(r5.getResources(), r0));
        return;
    L9:
        return;
    }

    public final void f(@NotNull View r10, @NotNull Rect r11, long r12, @Nullable Function0<Unit> r14) {
        Intrinsics.checkNotNullParameter(r10, "v");
        Intrinsics.checkNotNullParameter(r11, "startBoundsInt");
        c = r11;
        Rect r0 = new Rect();
        Point r1 = new Point();
        r10.getGlobalVisibleRect(r0, r1);
        r11.offset(-r1.x, -r1.y);
        r0.offset(-r1.x, -r1.y);
        RectF r2 = new RectF(r11);
        RectF r13 = new RectF(r0);
        if ((r13.width() / r13.height()) <= (r2.width() / r2.height())) goto L5;
        float r3 = r2.height() / r13.height();
        float r4 = (int) (((r13.width() * r3) - r2.width()) / 2);
        r2.left -= r4;
        r2.right += r4;
    L7:
        if (r3 > 0.0f) goto L9;
        r3 = 0.1f;
    L9:
        r10.setPivotX(0.0f);
        r10.setPivotY(0.0f);
        AnimatorSet r5 = new AnimatorSet();
        AnimatorSet.Builder r6 = r5.play(ObjectAnimator.ofFloat(r10, View.X, new float[]{r2.left, r13.left}));     // Catch: Exception -> L12
        r6.with(ObjectAnimator.ofFloat(r10, View.Y, new float[]{r2.top, r13.top}));     // Catch: Exception -> L12
        r6.with(ObjectAnimator.ofFloat(r10, View.SCALE_X, new float[]{r3, 1.0f}));     // Catch: Exception -> L12
        r6.with(ObjectAnimator.ofFloat(r10, View.SCALE_Y, new float[]{r3, 1.0f}));     // Catch: Exception -> L12
        r5.setDuration(r12);     // Catch: Exception -> L12
        r5.setInterpolator(new DecelerateInterpolator(1.5f));     // Catch: Exception -> L12
        r5.addListener(new a(r10, r14));     // Catch: Exception -> L12
        r10.setVisibility(0);     // Catch: Exception -> L12
        r5.start();     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
        r10.setVisibility(0);
        if (r14 == null) goto L19;
        r14.invoke();
        return;
    L19:
        return;
    L5:
        r3 = r2.width() / r13.width();
        float r7 = (int) (((r13.height() * r3) - r2.height()) / 2.0f);
        r2.top -= r7;
        r2.bottom += r7;
        goto L7
    }

    public final void g(@NotNull View r8, @NotNull Rect r9, @Nullable Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r8, "v");
        Intrinsics.checkNotNullParameter(r9, "startBoundsInt");
        f(r8, r9, 200, r10);
    }
}
