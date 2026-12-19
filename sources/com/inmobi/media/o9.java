package com.inmobi.media;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class o9 extends View {

    @Nullable
    public Bitmap a;

    @Nullable
    public Canvas b;

    @Nullable
    public RectF c;

    @Nullable
    public RectF d;

    @NotNull
    public final Rect e;
    public long f;

    @NotNull
    public final Paint g;

    @NotNull
    public final Paint h;

    @NotNull
    public final Paint i;

    @NotNull
    public final Paint j;

    @NotNull
    public final Paint k;
    public float l;
    public long m;

    @Nullable
    public ValueAnimator n;

    @Nullable
    public b o;

    public static final class a implements ValueAnimator.AnimatorUpdateListener {

        @NotNull
        public WeakReference<o9> a;

        public a(@NotNull o9 r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            this.a = new WeakReference(r2);
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NotNull ValueAnimator r6) {
            Intrinsics.checkNotNullParameter(r6, "animation");
            o9 r0 = this.a.get();
            if (r0 != null) goto L5;
            return;
        L5:
            int r1 = r0.getVisibility();
            if (r1 != 4) goto L8;
        L14:
            Object r7 = r6.getAnimatedValue();
            if (r7 == null) goto L21;
            if (((Float) r7).floatValue() < 1.0d) goto L23;
            r0.a();
            return;
        L23:
            return;
        L21:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        L8:
            if (r1 == 8) goto L14;
            Object r8 = r6.getAnimatedValue();
            if (r8 == null) goto L13;
            r0.l = 360 * ((Float) r8).floatValue();
            r0.invalidate();
            return;
        L13:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
        }
    }

    public interface b {
        void a();
    }

    public o9(@Nullable Context r5) {
        super(r5);
        Paint r6 = new Paint();
        r6.setAntiAlias(true);
        r6.setColor(-723724);
        Unit r1 = Unit.a;
        this.g = r6;
        Paint r7 = new Paint();
        r7.setAntiAlias(true);
        r7.setColor(-16777216);
        r7.setTextAlign(Paint.Align.CENTER);
        r7.setAntiAlias(true);
        this.k = r7;
        this.e = new Rect();
        Paint r8 = new Paint();
        r8.setAntiAlias(true);
        r8.setColor(-16777216);
        this.h = r8;
        Paint r9 = new Paint();
        r9.setAntiAlias(true);
        r9.setColor(0);
        r9.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.i = r9;
        Paint r10 = new Paint();
        r10.setStyle(Paint.Style.STROKE);
        r10.setAntiAlias(true);
        r10.setColor(-16777216);
        this.j = r10;
    }

    public final void a() {
        b r0 = this.o;
        if (r0 == null) goto L6;
        r0.a();
    L6:
        ValueAnimator r1 = this.n;
        if (r1 == null) goto L10;
        r1.cancel();
    L10:
        this.n = null;
    }

    public final void b() {
        ValueAnimator r0 = ValueAnimator.ofFloat(new float[]{0.0f, 1.0f});
        r0.setDuration(TimeUnit.SECONDS.toMillis(this.f));
        r0.setInterpolator(new LinearInterpolator());
        r0.addUpdateListener(new a(this));
        Unit r1 = Unit.a;
        this.n = r0;
        r0.start();
    }

    @Override // android.view.View
    public void onDraw(@NotNull Canvas r11) {
        Intrinsics.checkNotNullParameter(r11, "canvas");
        Canvas r0 = this.b;
        if (r0 == null) goto L6;
        r0.drawColor(0, PorterDuff.Mode.CLEAR);
    L6:
        int r1 = getWidth() / 2;
        int r3 = getHeight() / 2;
        int r4 = Math.min(r1, r3);
        int r5 = w3.a.a((int) ((getWidth() * 7.0f) * 0.007f));
        float r2 = r1;
        float r6 = r3;
        r11.drawCircle(r2, r6, r4, this.g);
        r11.drawCircle(r2, r6, r4 - r5, this.j);
        ValueAnimator r7 = this.n;
        if (r7 == null) goto L19;
        int r8 = (int) (this.f - (r7.getCurrentPlayTime() / ((long) 1000)));
        Object r9 = r7.getAnimatedValue();
        if (r9 == null) goto L43;
        if (((Float) r9).floatValue() < 1.0d) goto L14;
        r8 = 0;
    L14:
        Paint r10 = this.k;
        Rect r12 = this.e;
        String r13 = String.valueOf(r8);
        r10.getTextBounds(r13, 0, r13.length(), r12);
        r11.drawText(r13, getWidth() / 2, (getHeight() / 2) + (((r10.descent() - r10.ascent()) / 2) - r10.descent()), r10);
        Object r14 = r7.getAnimatedValue();
        if (r14 == null) goto L41;
        if (((Float) r14).floatValue() < 1.0d) goto L19;
        a();
        goto L19
    L41:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
    L43:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Float");
    L19:
        float r15 = this.l;
        if (r15 <= 0.0f) goto L35;
        RectF r16 = this.c;
        if (r16 == null) goto L28;
        Canvas r17 = this.b;
        if (r17 == null) goto L28;
        r17.drawArc(r16, 270.0f, r15, true, this.h);
    L28:
        RectF r18 = this.d;
        if (r18 == null) goto L35;
        Canvas r19 = this.b;
        if (r19 == null) goto L35;
        r19.drawOval(r18, this.i);
    L35:
        Bitmap r20 = this.a;
        if (r20 == null) goto L44;
        r11.drawBitmap(r20, 0.0f, 0.0f, null);
        return;
    }

    @Override // android.view.View
    public void onMeasure(int r1, int r2) {
        super.onMeasure(r1, r1);
    }

    @Override // android.view.View
    public void onSizeChanged(int r5, int r6, int r7, int r8) {
        if (r5 != r7) goto L4;
        if (r6 != r8) goto L4;
    L5:
        super.onSizeChanged(r5, r6, r7, r8);
        w3 r9 = w3.a;
        float r10 = r9.a((int) ((getWidth() * 4.0f) * 0.007f));
        float r11 = r9.a((int) ((getWidth() * 14.0f) * 0.007f));
        float r0 = r9.a((int) ((getWidth() * 5.0f) * 0.007f));
        float r12 = r9.a((int) ((getWidth() * 1.5f) * 0.007f));
        RectF r13 = new RectF(r0, r0, getWidth() - r0, getHeight() - r0);
        this.c = r13;
        this.d = new RectF(r13.left + r10, r13.top + r10, r13.right - r10, r13.bottom - r10);
        this.j.setStrokeWidth(r12);
        this.k.setTextSize(r11);
        invalidate();
        return;
    L4:
        Bitmap r1 = Bitmap.createBitmap(r5, r6, Bitmap.Config.ARGB_8888);
        r1.eraseColor(0);
        this.a = r1;
        this.b = new Canvas(r1);
        goto L5
    }

    public final void setTimerEventsListener(@Nullable b r1) {
        this.o = r1;
    }

    public final void setTimerValue(long r1) {
        this.f = r1;
    }
}
