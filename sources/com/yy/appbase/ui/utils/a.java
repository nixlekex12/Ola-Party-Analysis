package com.yy.appbase.ui.utils;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import com.yy.base.ani.f;
import com.yy.base.ani.g;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static int a = 10;
    private static Random b;

    /* JADX INFO: renamed from: com.yy.appbase.ui.utils.a$a, reason: collision with other inner class name */
    class C0776a implements Animator.AnimatorListener {
        final /* synthetic */ View a;

        C0776a(View r1) {
            this.a = r1;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            this.a.setVisibility(8);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator r1) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator r1) {
        }
    }

    static {
    }

    public static AnimatorSet a(View r4) {
        AnimatorSet r0 = f.a();
        com.yy.base.ani.a.c(r0, r4, "");
        r0.playTogether(new Animator[]{g.b(r4, "alpha", new float[]{1.0f, 0.0f})});
        r0.setDuration(300);
        r0.addListener(new C0776a(r4));
        return r0;
    }

    public static boolean b() {
        return !l.I();
    }

    public static int c(int r1) {
        return d(a, r1);
    }

    public static int d(int r1, int r2) {
        if (b != null) goto L5;
        b = new Random();
    L5:
        Random r0 = b;
        if (r2 > 0) goto L9;
        r2 = 100;
    L9:
        int r3 = r1 + r0.nextInt(r2);
        m.o();
        return r3;
    }
}
