package com.bytedance.sdk.component.adexpress.widget;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes.dex */
public class SplashDiffuseView extends View {
    private static int vG = 50;
    private ObjectAnimator Jd;
    private int icD;
    private Paint pvs;

    static {
    }

    public SplashDiffuseView(Context r2) {
        this(r2, null);
    }

    public SplashDiffuseView(Context r2, AttributeSet r3) {
        this(r2, r3, -1);
    }

    public SplashDiffuseView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.icD = 10;
        vG();
    }

    static /* synthetic */ int pvs(SplashDiffuseView r0, int r1) {
        r0.icD = r1;
        return r1;
    }

    static /* synthetic */ ObjectAnimator pvs(SplashDiffuseView r0) {
        return r0.Jd;
    }

    private void vG() {
        Paint r0 = new Paint();
        this.pvs = r0;
        r0.setAntiAlias(true);
        this.pvs.setColor(Color.parseColor("#FFFFFFFF"));
        this.pvs.setStyle(Paint.Style.STROKE);
        this.pvs.setStrokeWidth(18.0f);
        ObjectAnimator r1 = ObjectAnimator.ofFloat(this, "alpha", new float[]{1.0f, 0.0f});
        this.Jd = r1;
        r1.setDuration(200);
    }

    public void icD() {
        clearAnimation();
    }

    @Override // android.view.View
    public void invalidate() {
        if (hasWindowFocus() == false) goto L6;
        super.invalidate();
        return;
    }

    @Override // android.view.View
    public void onDraw(Canvas r11) {
        this.pvs.setShader(new LinearGradient(getMeasuredWidth() / 2, 0.0f, getMeasuredWidth() / 2, getMeasuredHeight(), -1, 16777215, Shader.TileMode.CLAMP));
        r11.drawCircle(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f, this.icD, this.pvs);
    }

    public void pvs() {
        int r0 = ((int) Math.min(getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f)) - 18;
        vG = r0;
        ValueAnimator r1 = ValueAnimator.ofInt(new int[]{10, r0});
        r1.setInterpolator(new PathInterpolator(0.0f, 0.2f, 0.3f, 1.0f));
        r1.setDuration(800);
        r1.addUpdateListener(new AnonymousClass1(this));
        r1.addListener(new AnonymousClass2(this));
        r1.start();
    }
}
