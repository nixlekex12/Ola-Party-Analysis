package com.facebook.ads.redexgen.X;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3504Nt extends View {
    public static byte[] A09;
    public static String[] A0A;
    public static final int A0B = 0;
    public float A00;
    public ObjectAnimator A01;
    public Bitmap A02;
    public final float A03;
    public final Paint A04;
    public final Paint A05;
    public final Paint A06;
    public final RectF A07;
    public final RectF A08;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A09, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 80);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A09 = new byte[]{0, 2, 31, 23, 2, 21, 3, 3};
    }

    static {
        A0A = new String[]{"Nbc6Jmo5XxwoSf0WsC4pNUwvbxxmeuzU", "Es2t6BS2", "WUgCzt6qD3CB9cjx4HsVq0Jqaz41VBuo", "hkZRo5NTzxOFCAK6tj2hPIlun6a", "TTjuir0T4YhatH37Odlm7BF", "mNho4RFDELoa", "9llBB27OMv3OwRnb05oM", "XnRgJ28VorNH"};
        A01();
        A0B = (int) (LD.A02 * 5.0f);
    }

    public C3504Nt(C3780Yn r5) {
        super(r5);
        float r3 = Resources.getSystem().getDisplayMetrics().density * 3.0f;
        this.A03 = r3;
        this.A00 = 0.0f;
        this.A01 = null;
        this.A07 = new RectF();
        this.A08 = new RectF();
        Paint r1 = new Paint(1);
        this.A04 = r1;
        r1.setStyle(Paint.Style.STROKE);
        r1.setStrokeWidth(r3);
        Paint r2 = new Paint(1);
        this.A05 = r2;
        r2.setStyle(Paint.Style.STROKE);
        r2.setStrokeWidth(r3);
        this.A06 = new Paint(1);
    }

    public final void A02(int r5, int r6, int r7) {
        this.A04.setColor(r5);
        this.A05.setColor(r6);
        this.A06.setColorFilter(new PorterDuffColorFilter(AbstractC29962p.A01(r6, r7), PorterDuff.Mode.SRC_ATOP));
    }

    @Override // android.view.View
    public final void clearAnimation() {
        ObjectAnimator r0 = this.A01;
        if (r0 == null) goto L10;
        r0.cancel();
        if (A0A[4].length() == 15) goto L9;
        A0A[0] = "vMfsJaJNlQJ6eTU2cMKDLU2YSzRmfzEH";
        this.A01 = null;
        return;
    L9:
        throw new RuntimeException();
    }

    public float getProgress() {
        return this.A00;
    }

    @Override // android.view.View
    public final void onDraw(Canvas r12) {
        super.onDraw(r12);
        r12.drawArc(this.A07, 0.0f, 360.0f, false, this.A04);
        float r8 = ((100.0f - this.A00) * 360.0f) / 100.0f;
        r12.drawArc(this.A07, -90.0f, r8, false, this.A05);
        Bitmap r4 = this.A02;
        if (r4 == null) goto L6;
        r12.drawBitmap(r4, new Rect(0, 0, this.A02.getWidth(), this.A02.getHeight()), this.A08, this.A06);
        return;
    }

    @Override // android.view.View
    public final void onMeasure(int r9, int r10) {
        int r7 = Math.min(getDefaultSize(getSuggestedMinimumHeight(), r10), getDefaultSize(getSuggestedMinimumWidth(), r9));
        setMeasuredDimension(r7, r7);
        RectF r5 = this.A07;
        float r4 = (this.A03 / 2.0f) + 0.0f;
        int min = getPaddingLeft();
        float r6 = r4 + min;
        float r3 = (this.A03 / 2.0f) + 0.0f;
        int min2 = getPaddingTop();
        float r8 = r3 + min2;
        float r2 = r7 - (this.A03 / 2.0f);
        int min3 = getPaddingRight();
        float r11 = r2 - min3;
        float r1 = r7 - (this.A03 / 2.0f);
        int min4 = getPaddingBottom();
        r5.set(r6, r8, r11, r1 - min4);
        RectF r12 = this.A08;
        float r13 = this.A07.left;
        int r14 = A0B;
        r12.set(r13 + r14, this.A07.top + r14, this.A07.right - r14, this.A07.bottom - r14);
    }

    public void setImage(EnumC3455Lw r2) {
        if (r2 != null) goto L6;
        Bitmap r0 = null;
    L4:
        this.A02 = r0;
        invalidate();
        return;
    L6:
        r0 = AbstractC3456Lx.A01(r2);
        goto L4
    }

    public void setProgress(float r2) {
        this.A00 = Math.min(r2, 100.0f);
        postInvalidate();
    }

    public void setProgressWithAnimation(float r5) {
        ObjectAnimator r2 = ObjectAnimator.ofFloat(this, A00(0, 8, 32), new float[]{r5});
        this.A01 = r2;
        r2.setDuration(400);
        this.A01.setInterpolator(new LinearInterpolator());
        this.A01.start();
    }
}
