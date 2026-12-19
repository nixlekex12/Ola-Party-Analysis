package com.yy.hiyo.user.profile.widget;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.live.party.R;

/* JADX INFO: loaded from: classes9.dex */
public class e {
    private View a;
    private float b;
    private Animation c;
    private Animation d;

    public e(View r1, Context r2) {
        this.a = r1;
        this.c = AnimationUtils.loadAnimation(r2, R.anim.bottom_show);
        this.d = AnimationUtils.loadAnimation(r2, R.anim.bottom_dismiss);
    }

    private void b() {
        if (this.a.isShown() == false) goto L6;
        this.a.clearAnimation();
        this.a.startAnimation(this.d);
        this.a.setVisibility(8);
        return;
    }

    private void c() {
        if (this.a.isShown() == true) goto L6;
        this.a.clearAnimation();
        this.a.startAnimation(this.c);
        this.a.setVisibility(0);
        return;
    }

    public void a(MotionEvent r3) {
        int r0 = r3.getAction();
        if (r0 != 0) goto L5;
        this.b = r3.getRawY();
        return;
    L5:
        if (r0 != 2) goto L20;
        float r4 = r3.getRawY();
        float r1 = r4 - this.b;
        this.b = r4;
        if (r1 >= 0.0f) goto L13;
        if (Math.abs(r1) <= 10.0f) goto L13;
        b();
        return;
    L13:
        if (Math.abs(r1) <= 10.0f) goto L18;
        c();
        return;
    L18:
        return;
    }
}
