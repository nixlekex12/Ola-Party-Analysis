package com.yy.game.gamemodule.teamgame.helper;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private View a;
    private View b;
    private View c;
    private ObjectAnimator d;
    private AnimatorSet e;
    private boolean f;
    private Runnable g;

    /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.helper.a$a, reason: collision with other inner class name */
    class RunnableC0930a implements Runnable {
        final /* synthetic */ a a;

        /* JADX INFO: renamed from: com.yy.game.gamemodule.teamgame.helper.a$a$a, reason: collision with other inner class name */
        class C0931a implements Animator.AnimatorListener {
            final /* synthetic */ RunnableC0930a a;

            C0931a(RunnableC0930a r1) {
                this.a = r1;
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator r1) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator r5) {
                if (a.e(this.a.a) != null) goto L5;
                ObjectAnimator r6 = g.b(a.g(this.a.a), "scaleX", new float[]{1.0f, 1.3f, 1.0f});
                ObjectAnimator r0 = g.b(a.g(this.a.a), "scaleY", new float[]{1.0f, 1.3f, 1.0f});
                a.f(this.a.a, f.a());
                com.yy.base.ani.a.c(a.e(this.a.a), a.g(this.a.a), "");
                a.e(this.a.a).playTogether(new Animator[]{r6, r0});
                a.e(this.a.a).setInterpolator(new LinearInterpolator());
                a.e(this.a.a).setDuration(500);
            L5:
                a.e(this.a.a).start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator r1) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator r1) {
            }
        }

        RunnableC0930a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a.a(this.a) == true) goto L6;
            return;
        L6:
            if (a.b(this.a) == null) goto L8;
        L12:
            a.b(this.a).start();
            u.X(this, 2000);
            return;
        L8:
            if (e0.f() == false) goto L10;
            a r0 = this.a;
            ObjectAnimator r1 = g.b(a.d(r0), "translationX", new float[]{w0.d(5.0f), -w0.d(15.0f), w0.d(5.0f)});
        L11:
            a.c(r0, r1);
            a.b(this.a).setInterpolator(new LinearInterpolator());
            a.b(this.a).setDuration(800);
            a.b(this.a).addListener(new C0931a(this));
            goto L12
        L10:
            r0 = this.a;
            r1 = g.b(a.d(r0), "translationX", new float[]{-w0.d(5.0f), w0.d(15.0f), -w0.d(5.0f)});
            goto L11
        }
    }

    public a(View r2, View r3, View r4) {
        this.g = new RunnableC0930a(this);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    static /* synthetic */ boolean a(a r0) {
        return r0.h();
    }

    static /* synthetic */ ObjectAnimator b(a r0) {
        return r0.d;
    }

    static /* synthetic */ ObjectAnimator c(a r0, ObjectAnimator r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ View d(a r0) {
        return r0.c;
    }

    static /* synthetic */ AnimatorSet e(a r0) {
        return r0.e;
    }

    static /* synthetic */ AnimatorSet f(a r0, AnimatorSet r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ View g(a r0) {
        return r0.a;
    }

    private boolean h() {
        if (this.a != null) goto L5;
    L9:
        return false;
    L5:
        if (this.c == null) goto L9;
        if (this.b == null) goto L9;
        return true;
    }

    public void i() {
        if (h() == true) goto L5;
        return;
    L5:
        this.c.setVisibility(0);
        this.b.setVisibility(0);
        u.W(this.g);
        this.f = true;
    }

    public void j() {
        u.Y(this.g);
        this.c.setVisibility(8);
        this.b.setVisibility(8);
        this.f = false;
    }
}
