package com.yy.hiyo.login.phone.windows;

import android.view.View;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;

/* JADX INFO: loaded from: classes8.dex */
public class w {
    private View a;
    private int b;
    private TranslateAnimation c;
    private long d;
    private long e;

    public w() {
        this.d = 500;
        this.e = 1000;
    }

    public static w a(View r1, int r2, long r3) {
        w r0 = new w();
        r0.a = r1;
        r0.b = r2;
        r0.e = r3;
        return r0;
    }

    private void d() {
        if (this.c != null) goto L6;
        this.a.setVisibility(0);
        TranslateAnimation r0 = new TranslateAnimation(-this.a.getMeasuredWidth(), this.b + this.a.getMeasuredWidth(), 0.0f, 0.0f);
        this.c = r0;
        r0.setFillAfter(false);
        this.c.setRepeatCount(-1);
        this.c.setDuration(this.d);
        this.c.setStartOffset(1000);
        this.a.startAnimation(this.c);
        this.c.setStartTime(AnimationUtils.currentAnimationTimeMillis() + this.e);
        return;
    }

    public void b(long r1) {
        this.d = r1;
    }

    public void c() {
        d();
    }

    public void e() {
        this.a.setVisibility(8);
        TranslateAnimation r0 = this.c;
        if (r0 == null) goto L6;
        r0.cancel();
        this.c = null;
        return;
    }
}
