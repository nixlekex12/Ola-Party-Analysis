package com.yy.weight.press;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.yy.base.ani.g;

/* JADX INFO: loaded from: classes10.dex */
public class d {

    class a implements View.OnTouchListener {
        final /* synthetic */ TimeInterpolator a;
        final /* synthetic */ b b;

        a(TimeInterpolator r1, b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r3, MotionEvent r4) {
            d.g(r3, r4, this.a, this.b);
            return false;
        }
    }

    public static class b {
        public static b d;
        public int a;
        public int b;
        public float c;

        static {
            d = new b();
        }

        public b() {
            this.a = 100;
            this.b = 60;
            this.c = 0.9f;
        }
    }

    private static void a(View r7, TimeInterpolator r8, b r9) {
        if (r7 != null) goto L4;
        return;
    L4:
        r7.setPivotX(r7.getMeasuredWidth() / 2.0f);
        r7.setPivotY(r7.getMeasuredHeight() / 2.0f);
        int r0 = r9.b;
        ObjectAnimator r2 = g.b(r7, "scaleX", new float[]{1.0f, r9.c});
        ObjectAnimator r10 = g.b(r7, "scaleY", new float[]{1.0f, r9.c});
        r2.setInterpolator(r8);
        r10.setInterpolator(r8);
        long r11 = r0;
        r2.setDuration(r11);
        r10.setDuration(r11);
        r2.start();
        r10.start();
    }

    private static void b(View r7, TimeInterpolator r8, b r9) {
        if (r7 != null) goto L4;
        return;
    L4:
        r7.setPivotX(r7.getMeasuredWidth() / 2.0f);
        r7.setPivotY(r7.getMeasuredHeight() / 2.0f);
        float r0 = r7.getScaleX();
        float r1 = r7.getScaleY();
        int r10 = r9.a;
        ObjectAnimator r3 = g.b(r7, "scaleX", new float[]{r0, 1.0f});
        ObjectAnimator r11 = g.b(r7, "scaleY", new float[]{r1, 1.0f});
        r3.setInterpolator(r8);
        r11.setInterpolator(r8);
        long r12 = r10;
        r3.setDuration(r12);
        r11.setDuration(r12);
        r3.start();
        r11.start();
    }

    public static void c(View r1) {
        d(r1, false);
    }

    public static void d(View r1, boolean r2) {
        e(r1, r2, b.d);
    }

    public static void e(View r1, boolean r2, b r3) {
        if (r2 == false) goto L4;
    L6:
        if (r1 != null) goto L8;
        return;
    L8:
        r1.setOnTouchListener(new a(new AccelerateDecelerateInterpolator(), r3));
        return;
    L4:
        if (com.yy.weight.a.a.a() == true) goto L6;
    }

    public static void f(View r1, MotionEvent r2, TimeInterpolator r3) {
        g(r1, r2, r3, b.d);
    }

    public static void g(View r1, MotionEvent r2, TimeInterpolator r3, b r4) {
        int r5 = r2.getAction();
        if (r5 != 0) goto L5;
        a(r1, r3, r4);
        return;
    L5:
        if (r5 != 1) goto L7;
    L9:
        b(r1, r3, r4);
        return;
    L7:
        if (r5 == 3) goto L9;
    }
}
