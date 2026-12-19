package com.applovin.impl.adview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.oj;
import com.applovin.impl.x3;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinTouchToClickListener implements View.OnTouchListener {
    private final long a;
    private final int b;
    private final int c;
    private final ClickRecognitionState d;
    private long e;
    private PointF f;
    private boolean g;
    private final Context h;
    private final OnClickListener i;

    public static final enum ClickRecognitionState extends Enum<ClickRecognitionState> {
        public static final ClickRecognitionState ACTION_DOWN = null;
        public static final ClickRecognitionState ACTION_POINTER_UP = null;
        public static final ClickRecognitionState ACTION_UP = null;
        public static final ClickRecognitionState DISABLED = null;
        private static final /* synthetic */ ClickRecognitionState[] a = null;

        static {
            DISABLED = new ClickRecognitionState("DISABLED", 0);
            ACTION_DOWN = new ClickRecognitionState("ACTION_DOWN", 1);
            ACTION_POINTER_UP = new ClickRecognitionState("ACTION_POINTER_UP", 2);
            ACTION_UP = new ClickRecognitionState("ACTION_UP", 3);
            a = a();
        }

        private ClickRecognitionState(String r1, int r2) {
            super(r1, r2);
        }

        private static /* synthetic */ ClickRecognitionState[] a() {
            return new ClickRecognitionState[]{DISABLED, ACTION_DOWN, ACTION_POINTER_UP, ACTION_UP};
        }

        public static ClickRecognitionState valueOf(String r1) {
            return (ClickRecognitionState) Enum.valueOf(ClickRecognitionState.class, r1);
        }

        public static ClickRecognitionState[] values() {
            return (ClickRecognitionState[]) a.clone();
        }
    }

    public interface OnClickListener {
        void onClick(View r1, MotionEvent r2);
    }

    public AppLovinTouchToClickListener(com.applovin.impl.sdk.k r3, oj r4, Context r5, OnClickListener r6) {
        this.a = ((Long) r3.a(oj.y0)).longValue();
        this.b = ((Integer) r3.a(oj.z0)).intValue();
        this.c = AppLovinSdkUtils.dpToPx(r5, ((Integer) r3.a(oj.E0)).intValue());
        int r7 = ((Integer) r3.a(r4)).intValue();
        this.d = ClickRecognitionState.values()[r7];
        this.h = r5;
        this.i = r6;
    }

    private float a(float r2) {
        return r2 / this.h.getResources().getDisplayMetrics().density;
    }

    private float a(PointF r3, PointF r4) {
        float r0 = r3.x - r4.x;
        float r5 = r3.y - r4.y;
        return a((float) Math.sqrt((r0 * r0) + (r5 * r5)));
    }

    private void a(View r2, MotionEvent r3) {
        this.i.onClick(r2, r3);
        this.g = true;
    }

    private boolean a(MotionEvent r7) {
        if (this.c > 0) goto L5;
        return true;
    L5:
        Point r0 = x3.b(this.h);
        float r2 = r7.getRawX();
        float r8 = r7.getRawY();
        int r3 = this.c;
        float r4 = r3;
        if (r2 >= r4) goto L8;
        return false;
    L8:
        if (r8 >= r4) goto L10;
        return false;
    L10:
        if (r2 <= (r0.x - r3)) goto L12;
        return false;
    L12:
        if (r8 > (r0.y - r3)) goto L19;
        return true;
    L19:
        return false;
    }

    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public boolean onTouch(View r10, MotionEvent r11) {
        int r0 = r11.getActionMasked();
        if (r0 == 0) goto L32;
        if (r0 == 1) goto L14;
        if (r0 == 6) goto L9;
    L37:
        return true;
    L9:
        if (this.g == true) goto L37;
        if (this.d != ClickRecognitionState.ACTION_POINTER_UP) goto L37;
    L35:
        a(r10, r11);
        goto L37
    L14:
        if (this.g == true) goto L19;
        if (this.d == ClickRecognitionState.ACTION_UP) goto L35;
    L19:
        if (this.d != ClickRecognitionState.DISABLED) goto L37;
        long r2 = SystemClock.elapsedRealtime() - this.e;
        float r1 = a(this.f, new PointF(r11.getX(), r11.getY()));
        if (this.g == true) goto L37;
        long r4 = this.a;
        if (r4 >= 0) goto L25;
    L26:
        int r3 = this.b;
        if (r3 < 0) goto L35;
        if (r1 >= r3) goto L37;
    L25:
        if (r2 >= r4) goto L37;
    L32:
        if (this.d == ClickRecognitionState.ACTION_DOWN) goto L34;
        this.e = SystemClock.elapsedRealtime();
        this.f = new PointF(r11.getX(), r11.getY());
        this.g = false;
        goto L37
    L34:
        if (a(r11) == false) goto L37;
        goto L35
    }
}
