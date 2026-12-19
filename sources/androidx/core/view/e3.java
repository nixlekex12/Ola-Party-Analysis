package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class e3 {
    private final WeakReference<View> a;
    int b;

    class a extends AnimatorListenerAdapter {
        final /* synthetic */ f3 a;
        final /* synthetic */ View b;
        final /* synthetic */ e3 c;

        a(e3 r1, f3 r2, View r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r2) {
            this.a.a(this.b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            this.a.b(this.b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r2) {
            this.a.c(this.b);
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static ViewPropertyAnimator a(ViewPropertyAnimator r0, Runnable r1) {
            return r0.withEndAction(r1);
        }

        @DoNotInline
        static ViewPropertyAnimator b(ViewPropertyAnimator r0) {
            return r0.withLayer();
        }

        @DoNotInline
        static ViewPropertyAnimator c(ViewPropertyAnimator r0, Runnable r1) {
            return r0.withStartAction(r1);
        }
    }

    @RequiresApi
    static class c {
        @DoNotInline
        static ViewPropertyAnimator a(ViewPropertyAnimator r0, ValueAnimator.AnimatorUpdateListener r1) {
            return r0.setUpdateListener(r1);
        }
    }

    e3(View r2) {
        this.b = -1;
        this.a = new WeakReference(r2);
    }

    public static /* synthetic */ void a(h3 r0, View r1, ValueAnimator r2) {
        e(r0, r1, r2);
    }

    private static /* synthetic */ void e(h3 r0, View r1, ValueAnimator r2) {
        r0.a(r1);
    }

    private void l(View r3, f3 r4) {
        if (r4 == null) goto L4;
        r3.animate().setListener(new a(this, r4, r3));
        return;
    L4:
        r3.animate().setListener(null);
    }

    @NonNull
    public e3 b(float r2) {
        View r0 = this.a.get();
        if (r0 == null) goto L5;
        r0.animate().alpha(r2);
    L5:
        return this;
    }

    public void c() {
        View r0 = this.a.get();
        if (r0 == null) goto L6;
        r0.animate().cancel();
        return;
    }

    public long d() {
        View r0 = this.a.get();
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.animate().getDuration();
    }

    @NonNull
    public e3 f(float r2) {
        View r0 = this.a.get();
        if (r0 == null) goto L5;
        r0.animate().rotation(r2);
    L5:
        return this;
    }

    @NonNull
    public e3 g(float r2) {
        View r0 = this.a.get();
        if (r0 == null) goto L5;
        r0.animate().scaleX(r2);
    L5:
        return this;
    }

    @NonNull
    public e3 h(float r2) {
        View r0 = this.a.get();
        if (r0 == null) goto L5;
        r0.animate().scaleY(r2);
    L5:
        return this;
    }

    @NonNull
    public e3 i(long r2) {
        View r0 = this.a.get();
        if (r0 == null) goto L5;
        r0.animate().setDuration(r2);
    L5:
        return this;
    }

    @NonNull
    public e3 j(@Nullable Interpolator r2) {
        View r0 = this.a.get();
        if (r0 == null) goto L5;
        r0.animate().setInterpolator(r2);
    L5:
        return this;
    }

    @NonNull
    public e3 k(@Nullable f3 r2) {
        View r0 = this.a.get();
        if (r0 == null) goto L5;
        l(r0, r2);
    L5:
        return this;
    }

    @NonNull
    public e3 m(long r2) {
        View r0 = this.a.get();
        if (r0 == null) goto L5;
        r0.animate().setStartDelay(r2);
    L5:
        return this;
    }

    @NonNull
    public e3 n(@Nullable final h3 r3) {
        final View r0 = this.a.get();
        if (r0 == null) goto L8;
        ValueAnimator.AnimatorUpdateListener r1 = null;
        if (r3 == null) goto L7;
        r1 = new d3(r3, r0);
    L7:
        c.a(r0.animate(), r1);
    L8:
        return this;
    }

    public void o() {
        View r0 = this.a.get();
        if (r0 == null) goto L6;
        r0.animate().start();
        return;
    }

    @NonNull
    public e3 p(float r2) {
        View r0 = this.a.get();
        if (r0 == null) goto L5;
        r0.animate().translationX(r2);
    L5:
        return this;
    }

    @NonNull
    public e3 q(float r2) {
        View r0 = this.a.get();
        if (r0 == null) goto L5;
        r0.animate().translationY(r2);
    L5:
        return this;
    }

    @NonNull
    public e3 r(@NonNull Runnable r2) {
        View r0 = this.a.get();
        if (r0 == null) goto L5;
        b.a(r0.animate(), r2);
    L5:
        return this;
    }

    @NonNull
    public e3 s(@NonNull Runnable r2) {
        View r0 = this.a.get();
        if (r0 == null) goto L5;
        b.c(r0.animate(), r2);
    L5:
        return this;
    }
}
