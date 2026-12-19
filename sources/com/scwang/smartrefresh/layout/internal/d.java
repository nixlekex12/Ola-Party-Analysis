package com.scwang.smartrefresh.layout.internal;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.view.animation.LinearInterpolator;
import androidx.annotation.NonNull;
import com.yy.pushsvc.BuildConfig;

/* JADX INFO: loaded from: classes4.dex */
public class d extends c implements Animatable, ValueAnimator.AnimatorUpdateListener {
    protected int b;
    protected int c;
    protected int d;
    protected ValueAnimator f;
    protected Path g;

    public d() {
        this.g = new Path();
        ValueAnimator r0 = ValueAnimator.ofInt(new int[]{30, BuildConfig.VERSION_CODE});
        this.f = r0;
        r0.setDuration(10000);
        this.f.setInterpolator(new LinearInterpolator());
        this.f.setRepeatCount(-1);
        this.f.setRepeatMode(1);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r14) {
        Rect r0 = getBounds();
        int r1 = r0.width();
        int r2 = r0.height();
        int r3 = Math.max(1, r1 / 20);
        if (this.b == r1) goto L5;
    L6:
        this.g.reset();
        float r8 = r1 - r3;
        int r4 = r2 / 2;
        float r11 = r4;
        float r12 = r3;
        this.g.addCircle(r8, r11, r12, Path.Direction.CW);
        float r5 = r1 - (r3 * 5);
        this.g.addRect(r5, r4 - r3, r8, r4 + r3, Path.Direction.CW);
        this.g.addCircle(r5, r11, r12, Path.Direction.CW);
        this.b = r1;
        this.c = r2;
    L7:
        r14.save();
        float r6 = r1 / 2;
        float r7 = r2 / 2;
        r14.rotate(this.d, r6, r7);
        int r9 = 0;
    L9:
        if (r9 >= 12) goto L11;
        this.a.setAlpha((r9 + 5) * 17);
        r14.rotate(30.0f, r6, r7);
        r14.drawPath(this.g, this.a);
        r9 = r9 + 1;
        goto L9
    L11:
        r14.restore();
        return;
    L5:
        if (this.c == r2) goto L7;
        goto L6
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.f.isRunning();
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator r1) {
        this.d = (((Integer) r1.getAnimatedValue()).intValue() / 30) * 30;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (this.f.isRunning() == true) goto L6;
        this.f.addUpdateListener(this);
        this.f.start();
        return;
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (this.f.isRunning() == false) goto L6;
        this.f.removeAllListeners();
        this.f.removeAllUpdateListeners();
        this.f.cancel();
        return;
    }
}
