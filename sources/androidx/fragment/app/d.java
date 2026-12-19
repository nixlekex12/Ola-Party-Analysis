package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.Transformation;
import androidx.annotation.AnimRes;
import androidx.annotation.NonNull;
import androidx.core.view.x0;
import com.live.party.R;

/* JADX INFO: loaded from: classes.dex */
class d {

    class a implements androidx.core.os.a.b {
        final /* synthetic */ Fragment a;

        a(Fragment r1) {
            this.a = r1;
        }

        @Override // androidx.core.os.a.b
        public void onCancel() {
            if (this.a.getAnimatingAway() == null) goto L5;
            View r0 = this.a.getAnimatingAway();
            this.a.setAnimatingAway(null);
            r0.clearAnimation();
        L5:
            this.a.setAnimator(null);
        }
    }

    class b implements Animation.AnimationListener {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ Fragment b;
        final /* synthetic */ t.g c;
        final /* synthetic */ androidx.core.os.a d;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a.b.getAnimatingAway() == null) goto L6;
                this.a.b.setAnimatingAway(null);
                b r0 = this.a;
                r0.c.a(r0.b, r0.d);
                return;
            }
        }

        b(ViewGroup r1, Fragment r2, t.g r3, androidx.core.os.a r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation r2) {
            this.a.post(new a(this));
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation r1) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation r1) {
        }
    }

    class c extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup a;
        final /* synthetic */ View b;
        final /* synthetic */ Fragment c;
        final /* synthetic */ t.g d;
        final /* synthetic */ androidx.core.os.a f;

        c(ViewGroup r1, View r2, Fragment r3, t.g r4, androidx.core.os.a r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r3) {
            this.a.endViewTransition(this.b);
            Animator r4 = this.c.getAnimator();
            this.c.setAnimator(null);
            if (r4 != null) goto L5;
            return;
        L5:
            if (this.a.indexOfChild(this.b) >= 0) goto L9;
            this.d.a(this.c, this.f);
            return;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.d$d, reason: collision with other inner class name */
    static class C0065d {
        public final Animation a;
        public final Animator b;

        C0065d(Animator r2) {
            this.b = r2;
            if (r2 == null) goto L6;
            return;
        L6:
            throw new IllegalStateException("Animator cannot be null");
        }

        C0065d(Animation r2) {
            this.a = r2;
            if (r2 == null) goto L6;
            return;
        L6:
            throw new IllegalStateException("Animation cannot be null");
        }
    }

    static class e extends AnimationSet implements Runnable {
        private final ViewGroup a;
        private final View b;
        private boolean c;
        private boolean d;
        private boolean f;

        e(@NonNull Animation r2, @NonNull ViewGroup r3, @NonNull View r4) {
            super(false);
            this.f = true;
            this.a = r3;
            this.b = r4;
            addAnimation(r2);
            r3.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long r3, @NonNull Transformation r5) {
            this.f = true;
            if (this.c == false) goto L7;
            return !this.d;
        L7:
            if (super.getTransformation(r3, r5) == true) goto L9;
            this.c = true;
            x0.a(this.a, this);
        L9:
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long r3, @NonNull Transformation r5, float r6) {
            this.f = true;
            if (this.c == false) goto L7;
            return !this.d;
        L7:
            if (super.getTransformation(r3, r5, r6) == true) goto L9;
            this.c = true;
            x0.a(this.a, this);
        L9:
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c == false) goto L5;
        L7:
            this.a.endViewTransition(this.b);
            this.d = true;
            return;
        L5:
            if (this.f == false) goto L7;
            this.f = false;
            this.a.post(this);
        }
    }

    static void a(@NonNull Fragment r7, @NonNull C0065d r8, @NonNull t.g r9) {
        View r2 = r7.mView;
        ViewGroup r1 = r7.mContainer;
        r1.startViewTransition(r2);
        androidx.core.os.a r5 = new androidx.core.os.a();
        r5.d(new a(r7));
        r9.b(r7, r5);
        if (r8.a == null) goto L5;
        e r0 = new e(r8.a, r1, r2);
        r7.setAnimatingAway(r7.mView);
        r0.setAnimationListener(new b(r1, r7, r9, r5));
        r7.mView.startAnimation(r0);
        return;
    L5:
        Animator r10 = r8.b;
        r7.setAnimator(r10);
        r10.addListener(new c(r1, r2, r7, r9, r5));
        r10.setTarget(r7.mView);
        r10.start();
    }

    private static int b(Fragment r0, boolean r1, boolean r2) {
        if (r2 == false) goto L8;
        if (r1 == false) goto L7;
        return r0.getPopEnterAnim();
    L7:
        return r0.getPopExitAnim();
    L8:
        if (r1 == false) goto L12;
        return r0.getEnterAnim();
    L12:
        return r0.getExitAnim();
    }

    static C0065d c(@NonNull Context r5, @NonNull Fragment r6, boolean r7, boolean r8) {
        int r0 = r6.getNextTransition();
        int r9 = b(r6, r7, r8);
        boolean r1 = false;
        r6.setAnimations(0, 0, 0, 0);
        ViewGroup r2 = r6.mContainer;
        if (r2 != null) goto L5;
    L7:
        ViewGroup r3 = r6.mContainer;
        if (r3 != null) goto L10;
    L12:
        Animation r4 = r6.onCreateAnimation(r0, r7, r9);
        if (r4 != null) goto L15;
        Animator r10 = r6.onCreateAnimator(r0, r7, r9);
        if (r10 != null) goto L19;
        if (r9 != 0) goto L23;
        if (r0 == 0) goto L23;
        r9 = d(r0, r7);
    L23:
        if (r9 == 0) goto L46;
        boolean r11 = "anim".equals(r5.getResources().getResourceTypeName(r9));
        if (r11 == true) goto L49;
    L34:
        if (r1 == true) goto L46;
        Animator r12 = AnimatorInflater.loadAnimator(r5, r9);     // Catch: RuntimeException -> L39
        if (r12 == null) goto L46;
        return new C0065d(r12);
    L39:
        e = move-exception;
        if (r11 == true) goto L45;
        Animation r13 = AnimationUtils.loadAnimation(r5, r9);
        if (r13 == null) goto L46;
        return new C0065d(r13);
    L45:
        throw e;
    L49:
        Animation r14 = AnimationUtils.loadAnimation(r5, r9);     // Catch: RuntimeException -> L31 Resources.NotFoundException -> L32
        if (r14 == null) goto L30;
        return new C0065d(r14);
        goto L34
    L30:
        r1 = true;
    L32:
        e = move-exception;
        throw e;
    L46:
        return null;
    L19:
        return new C0065d(r10);
    L15:
        return new C0065d(r4);
    L10:
        if (r3.getLayoutTransition() == null) goto L12;
        return null;
    L5:
        if (r2.getTag(R.id.visible_removing_fragment_view_tag) == null) goto L7;
        r6.mContainer.setTag(R.id.visible_removing_fragment_view_tag, null);
        goto L7
    }

    @AnimRes
    private static int d(int r1, boolean r2) {
        if (r1 != 4097) goto L5;
        if (r2 == false) goto L17;
        return R.animator.fragment_open_enter;
    L17:
        return R.animator.fragment_open_exit;
    L5:
        if (r1 != 4099) goto L7;
        if (r2 == false) goto L14;
        return R.animator.fragment_fade_enter;
    L14:
        return R.animator.fragment_fade_exit;
    L7:
        if (r1 == 8194) goto L9;
        return -1;
    L9:
        if (r2 == false) goto L11;
        return R.animator.fragment_close_enter;
    L11:
        return R.animator.fragment_close_exit;
    }
}
