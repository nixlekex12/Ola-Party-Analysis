package com.yy.game.gamemodule.simplegame.single.list;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.yy.base.ani.f;
import com.yy.base.ani.g;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    class a implements View.OnTouchListener {
        private AnimatorSet a;
        private AnimatorSet b;

        a() {
        }

        public void a(View r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            if (this.a != null) goto L6;
            ObjectAnimator r0 = g.a(r6, View.SCALE_X, new float[]{1.0f, 0.9f});
            r0.setInterpolator(new AccelerateDecelerateInterpolator());
            ObjectAnimator r2 = g.a(r6, View.SCALE_Y, new float[]{1.0f, 0.9f});
            r2.setInterpolator(new AccelerateDecelerateInterpolator());
            AnimatorSet r3 = f.a();
            this.a = r3;
            com.yy.base.ani.a.c(r3, r6, "");
            this.a.playTogether(new Animator[]{r0, r2});
            this.a.setDuration(200);
        L6:
            this.a.start();
        }

        public void b(View r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            if (this.b != null) goto L6;
            ObjectAnimator r0 = g.a(r6, View.SCALE_X, new float[]{0.9f, 1.0f});
            r0.setInterpolator(new AccelerateDecelerateInterpolator());
            ObjectAnimator r2 = g.a(r6, View.SCALE_Y, new float[]{0.9f, 1.0f});
            r2.setInterpolator(new AccelerateDecelerateInterpolator());
            AnimatorSet r3 = f.a();
            this.b = r3;
            com.yy.base.ani.a.c(r3, r6, "");
            this.b.playTogether(new Animator[]{r0, r2});
            this.b.setDuration(200);
        L6:
            this.b.start();
        }

        public void c() {
            AnimatorSet r0 = this.a;
            if (r0 == null) goto L6;
            r0.cancel();
            return;
        }

        public void d() {
            AnimatorSet r0 = this.b;
            if (r0 == null) goto L6;
            r0.cancel();
            return;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r2, MotionEvent r3) {
            int r4 = r3.getAction();
            if (r4 != 0) goto L5;
            d();
            a(r2);
            return false;
        L5:
            if (r4 != 1) goto L7;
        L9:
            c();
            b(r2);
            return false;
        L7:
            if (r4 == 3) goto L9;
            return false;
        }
    }

    public static void a(View r1) {
        if (r1 == null) goto L5;
        r1.setOnTouchListener(new a());
        return;
    }
}
