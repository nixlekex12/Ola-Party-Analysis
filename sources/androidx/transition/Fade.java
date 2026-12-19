package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class Fade extends Visibility {

    class a extends w {
        final /* synthetic */ View a;
        final /* synthetic */ Fade b;

        a(Fade r1, View r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionEnd(@NonNull Transition r3) {
            l0.h(this.a, 1.0f);
            l0.a(this.a);
            r3.removeListener(this);
        }
    }

    private static class b extends AnimatorListenerAdapter {
        private final View a;
        private boolean b;

        b(View r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            l0.h(this.a, 1.0f);
            if (this.b == false) goto L6;
            this.a.setLayerType(0, null);
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r3) {
            if (ViewCompat.X(this.a) == true) goto L5;
            return;
        L5:
            if (this.a.getLayerType() != 0) goto L9;
            this.b = true;
            this.a.setLayerType(2, null);
            return;
        }
    }

    public Fade() {
    }

    public Fade(int r1) {
        setMode(r1);
    }

    @SuppressLint({"RestrictedApi"})
    public Fade(Context r4, AttributeSet r5) {
        super(r4, r5);
        TypedArray r6 = r4.obtainStyledAttributes(r5, v.f);
        setMode(androidx.core.content.res.m.g(r6, (XmlResourceParser) r5, "fadingMode", 0, getMode()));
        r6.recycle();
    }

    private Animator b(View r3, float r4, float r5) {
        if (r4 != r5) goto L6;
        return null;
    L6:
        l0.h(r3, r4);
        ObjectAnimator r6 = ObjectAnimator.ofFloat(r3, l0.b, new float[]{r5});
        r6.addListener(new b(r3));
        addListener(new a(this, r3));
        return r6;
    }

    private static float c(b0 r1, float r2) {
        if (r1 == null) goto L7;
        Float r3 = (Float) r1.a.get("android:fade:transitionAlpha");
        if (r3 != null) goto L6;
        return r2;
    L6:
        return r3.floatValue();
    L7:
        return r2;
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(@NonNull b0 r3) {
        super.captureStartValues(r3);
        r3.a.put("android:fade:transitionAlpha", Float.valueOf(l0.c(r3.b)));
    }

    @Override // androidx.transition.Visibility
    public Animator onAppear(ViewGroup r2, View r3, b0 r4, b0 r5) {
        float r6 = 0.0f;
        float r7 = c(r4, 0.0f);
        if (r7 == 1.0f) goto L7;
        r6 = r7;
    L7:
        return b(r3, r6, 1.0f);
    }

    @Override // androidx.transition.Visibility
    public Animator onDisappear(ViewGroup r1, View r2, b0 r3, b0 r4) {
        l0.e(r2);
        return b(r2, c(r3, 1.0f), 0.0f);
    }
}
