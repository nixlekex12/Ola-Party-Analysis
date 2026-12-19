package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
class d0 {

    private static class a extends AnimatorListenerAdapter implements Transition.g {
        private final View a;
        private final View b;
        private final int c;
        private final int d;
        private int[] f;
        private float g;
        private float h;
        private final float i;
        private final float j;

        a(View r2, View r3, int r4, int r5, float r6, float r7) {
            this.b = r2;
            this.a = r3;
            this.c = r4 - Math.round(r2.getTranslationX());
            this.d = r5 - Math.round(r2.getTranslationY());
            this.i = r6;
            this.j = r7;
            int[] r8 = (int[]) r3.getTag(R.id.transition_position);
            this.f = r8;
            if (r8 == null) goto L6;
            r3.setTag(R.id.transition_position, null);
            return;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r4) {
            if (this.f != null) goto L5;
            this.f = new int[2];
        L5:
            this.f[0] = Math.round(this.c + this.b.getTranslationX());
            this.f[1] = Math.round(this.d + this.b.getTranslationY());
            this.a.setTag(R.id.transition_position, this.f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator r2) {
            this.g = this.b.getTranslationX();
            this.h = this.b.getTranslationY();
            this.b.setTranslationX(this.i);
            this.b.setTranslationY(this.j);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator r2) {
            this.b.setTranslationX(this.g);
            this.b.setTranslationY(this.h);
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionCancel(@NonNull Transition r1) {
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionEnd(@NonNull Transition r3) {
            this.b.setTranslationX(this.i);
            this.b.setTranslationY(this.j);
            r3.removeListener(this);
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionPause(@NonNull Transition r1) {
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionResume(@NonNull Transition r1) {
        }

        @Override // androidx.transition.Transition.g
        public void onTransitionStart(@NonNull Transition r1) {
        }
    }

    @Nullable
    static Animator a(@NonNull View r14, @NonNull b0 r15, int r16, int r17, float r18, float r19, float r20, float r21, @Nullable TimeInterpolator r22, @NonNull Transition r23) {
        float r2 = r14.getTranslationX();
        float r3 = r14.getTranslationY();
        int[] r4 = (int[]) r15.b.getTag(R.id.transition_position);
        if (r4 == null) goto L5;
        float r7 = (r4[0] - r16) + r2;
        float r5 = (r4[1] - r17) + r3;
    L6:
        int r8 = r16 + Math.round(r7 - r2);
        int r9 = r17 + Math.round(r5 - r3);
        r14.setTranslationX(r7);
        r14.setTranslationY(r5);
        if (r7 == r20) goto L9;
    L12:
        ObjectAnimator r6 = ObjectAnimator.ofPropertyValuesHolder(r14, new PropertyValuesHolder[]{PropertyValuesHolder.ofFloat(View.TRANSLATION_X, new float[]{r7, r20}), PropertyValuesHolder.ofFloat(View.TRANSLATION_Y, new float[]{r5, r21})});
        a r10 = new a(r14, r15.b, r8, r9, r2, r3);
        r23.addListener(r10);
        r6.addListener(r10);
        androidx.transition.a.a(r6, r10);
        r6.setInterpolator(r22);
        return r6;
    L9:
        if (r5 != r21) goto L12;
        return null;
    L5:
        r7 = r18;
        r5 = r19;
        goto L6
    }
}
