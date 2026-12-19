package com.yy.weight.press;

import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.FloatRange;
import androidx.core.view.ViewCompat;
import androidx.core.view.e3;

/* JADX INFO: loaded from: classes10.dex */
public class c {

    class a implements View.OnTouchListener {
        final float a;
        final float b;
        final float c;
        final float d;
        final /* synthetic */ float f;
        final /* synthetic */ View g;
        final /* synthetic */ float h;

        a(float r1, View r2, float r3) {
            this.f = r1;
            this.g = r2;
            this.h = r3;
            this.a = 1.0f;
            this.b = r1;
            this.c = r2.getScaleX();
            this.d = r2.getScaleY();
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View r3, MotionEvent r4) {
            int r5 = r4.getAction();
            if (r5 != 0) goto L5;
            e3 r6 = ViewCompat.e(this.g).g(this.h).h(this.h).b(this.b);
            long r0 = 100;
        L8:
            r6.i(r0).o();
            return false;
        L5:
            if (r5 == 2) goto L11;
            r6 = ViewCompat.e(this.g).b(1.0f).g(this.c).h(this.d);
            r0 = 60;
            goto L8
        L11:
            return false;
        }
    }

    public static void a(View r1) {
        r1.setOnTouchListener(null);
    }

    public static void b(View r1) {
        c(r1, 0.5f);
    }

    public static void c(View r1, @FloatRange float r2) {
        d(r1, r2, 1.0f);
    }

    public static void d(View r1, @FloatRange float r2, float r3) {
        if (r1 != null) goto L4;
        return;
    L4:
        r1.setOnTouchListener(new a(r2, r1, r3));
    }

    public static void e(View... r4) {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        c(r4[r1], 0.5f);
        r1 = r1 + 1;
        goto L3
    }
}
