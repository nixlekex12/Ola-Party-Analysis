package com.applovin.impl;

import android.content.Context;
import android.graphics.PointF;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
final class ko extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, ug.a {
    private final PointF a;
    private final PointF b;
    private final a c;
    private final float d;
    private final GestureDetector e;
    private volatile float f;

    public interface a {
        void a(PointF r1);

        boolean onSingleTapUp(MotionEvent r1);
    }

    public ko(Context r2, a r3, float r4) {
        this.a = new PointF();
        this.b = new PointF();
        this.c = r3;
        this.d = r4;
        this.e = new GestureDetector(r2, this);
        this.f = 3.1415927f;
    }

    @Override // com.applovin.impl.ug.a
    public void a(float[] r1, float r2) {
        this.f = -r2;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent r3) {
        this.a.set(r3.getX(), r3.getY());
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent r5, MotionEvent r6, float r7, float r8) {
        float r9 = (r6.getX() - this.a.x) / this.d;
        float r10 = r6.getY();
        PointF r11 = this.a;
        float r12 = (r10 - r11.y) / this.d;
        r11.set(r6.getX(), r6.getY());
        double r0 = this.f;
        float r13 = (float) Math.cos(r0);
        float r14 = (float) Math.sin(r0);
        PointF r1 = this.b;
        r1.x -= (r13 * r9) - (r14 * r12);
        float r2 = r1.y + ((r14 * r9) + (r13 * r12));
        r1.y = r2;
        r1.y = Math.max(-45.0f, Math.min(45.0f, r2));
        this.c.a(this.b);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent r2) {
        return this.c.onSingleTapUp(r2);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View r1, MotionEvent r2) {
        return this.e.onTouchEvent(r2);
    }
}
