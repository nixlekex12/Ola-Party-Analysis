package com.tradplus.ads.mgr.nativead.views;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.tradplus.ads.common.util.PxUtils;

/* JADX INFO: loaded from: classes4.dex */
public class CountDownAnimiView extends View {
    private float a;
    private int b;
    private int c;
    private int d;
    private Paint e;
    private RectF f;
    private int g;
    private int h;
    private c i;
    private Context j;

    class a implements ValueAnimator.AnimatorUpdateListener {
        final /* synthetic */ CountDownAnimiView a;

        a(CountDownAnimiView r1) {
            this.a = r1;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator r4) {
            CountDownAnimiView.a(this.a, (int) ((Float.valueOf(String.valueOf(r4.getAnimatedValue())).floatValue() / 100.0f) * 360.0f));
            if (CountDownAnimiView.b(this.a) == null) goto L5;
            CountDownAnimiView.b(this.a).a(CountDownAnimiView.c(this.a) - ((int) ((CountDownAnimiView.a(this.a) / 360.0f) * CountDownAnimiView.c(this.a))));
        L5:
            this.a.invalidate();
        }
    }

    class b extends AnimatorListenerAdapter {
        final /* synthetic */ CountDownAnimiView a;

        b(CountDownAnimiView r1) {
            this.a = r1;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator r2) {
            super.onAnimationEnd(r2);
            if (CountDownAnimiView.b(this.a) == null) goto L5;
            CountDownAnimiView.b(this.a).a();
        L5:
            this.a.setClickable(true);
        }
    }

    public interface c {
        void a();

        void a(int r1);
    }

    public CountDownAnimiView(Context r2) {
        this(r2, null);
        this.j = r2;
    }

    public CountDownAnimiView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
        this.j = r2;
    }

    public CountDownAnimiView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.j = r1;
        this.a = 4.0f;
        this.b = PxUtils.dpToPx(r1, 13);
        Paint r4 = new Paint(1);
        this.e = r4;
        r4.setAntiAlias(true);
        setWillNotDraw(false);
    }

    static /* synthetic */ int a(CountDownAnimiView r0) {
        return r0.h;
    }

    static /* synthetic */ int a(CountDownAnimiView r0, int r1) {
        r0.h = r1;
        return r1;
    }

    private ValueAnimator a(long r2) {
        ValueAnimator r0 = ValueAnimator.ofFloat(new float[]{0.0f, 100.0f});
        r0.setDuration(r2);
        r0.setInterpolator(new LinearInterpolator());
        r0.setRepeatCount(0);
        return r0;
    }

    static /* synthetic */ c b(CountDownAnimiView r0) {
        return r0.i;
    }

    static /* synthetic */ int c(CountDownAnimiView r0) {
        return r0.g;
    }

    @Override // android.view.View
    protected void onDraw(Canvas r10) {
        super.onDraw(r10);
        this.e.setColor(this.j.getResources().getColor(R.color.white));
        this.e.setStyle(Paint.Style.STROKE);
        this.e.setStrokeWidth(this.a);
        r10.drawArc(this.f, -90.0f, this.h - 360, false, this.e);
        Paint r0 = new Paint();
        r0.setAntiAlias(true);
        r0.setTextAlign(Paint.Align.CENTER);
        StringBuilder r1 = new StringBuilder();
        int r3 = this.g;
        r1.append(r3 - ((int) ((this.h / 360.0f) * r3)));
        r1.append("");
        String r2 = r1.toString();
        r0.setTextSize(this.b);
        r0.setColor(this.j.getResources().getColor(R.color.white));
        Paint.FontMetricsInt r4 = r0.getFontMetricsInt();
        RectF r5 = this.f;
        r10.drawText(r2, r5.centerX(), (int) ((((r5.bottom + r5.top) - r4.bottom) - r4.top) / 2.0f), r0);
    }

    @Override // android.view.View
    protected void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        super.onLayout(r1, r2, r3, r4, r5);
        this.c = getMeasuredWidth();
        this.d = getMeasuredHeight();
        float r6 = this.a / 2.0f;
        float r7 = 0.0f + r6;
        this.f = new RectF(r7, r7, this.c - r6, this.d - r6);
    }

    public void setAddCountDownListener(c r1) {
        this.i = r1;
    }

    public void setCountdownTime(int r1) {
        this.g = r1;
    }

    public void startCountDown() {
        setClickable(false);
        ValueAnimator r0 = a(this.g * 1000);
        r0.addUpdateListener(new a(this));
        r0.start();
        r0.addListener(new b(this));
    }
}
