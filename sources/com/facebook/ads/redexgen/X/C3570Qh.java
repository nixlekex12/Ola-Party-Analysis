package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.os.Build;
import android.widget.Button;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3570Qh extends Button {
    public static byte[] A07;
    public String A00;
    public String A01;
    public boolean A02;
    public final Paint A03;
    public final Path A04;
    public final Path A05;
    public final Path A06;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A07, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 4);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A07 = new byte[]{89, 104, 124, 122, 108, 118, 74, 71, 95};
    }

    public C3570Qh(C3780Yn r2) {
        this(r2, false);
    }

    public C3570Qh(C3780Yn r5, boolean r6) {
        super(r5);
        this.A02 = false;
        this.A01 = A00(5, 4, 34);
        this.A00 = A00(0, 5, 13);
        this.A04 = new Path();
        this.A05 = new Path();
        this.A06 = new Path();
        this.A03 = new C3569Qg(this, r6);
        A01();
        setClickable(true);
        AbstractC3447Lo.A0M(this, 0);
    }

    private void A01() {
        if (this.A02 == false) goto L7;
        String r0 = this.A01;
    L5:
        setContentDescription(r0);
        return;
    L7:
        r0 = this.A00;
        goto L5
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas r9) {
        if (r9.isHardwareAccelerated() == true) goto L5;
    L7:
        float r5 = Math.max(r9.getWidth(), r9.getHeight()) / 100.0f;
        if (this.A02 == false) goto L12;
        this.A06.rewind();
        float scaleFactor = r5 * 26.5f;
        float designedSize = r5 * 15.5f;
        this.A06.moveTo(scaleFactor, designedSize);
        float scaleFactor2 = r5 * 26.5f;
        float designedSize2 = 84.5f * r5;
        this.A06.lineTo(scaleFactor2, designedSize2);
        float scaleFactor3 = 90.0f * r5;
        float designedSize3 = 50.0f * r5;
        this.A06.lineTo(scaleFactor3, designedSize3);
        this.A06.lineTo(26.5f * r5, 15.5f * r5);
        this.A06.close();
        r9.drawPath(this.A06, this.A03);
    L10:
        super.onDraw(r9);
        return;
    L12:
        this.A04.rewind();
        float scaleFactor4 = r5 * 29.0f;
        float designedSize4 = r5 * 21.0f;
        this.A04.moveTo(scaleFactor4, designedSize4);
        float scaleFactor5 = r5 * 29.0f;
        float designedSize5 = r5 * 79.0f;
        this.A04.lineTo(scaleFactor5, designedSize5);
        float scaleFactor6 = r5 * 45.0f;
        float designedSize6 = r5 * 79.0f;
        this.A04.lineTo(scaleFactor6, designedSize6);
        float designedSize7 = r5 * 21.0f;
        this.A04.lineTo(45.0f * r5, designedSize7);
        float designedSize8 = r5 * 21.0f;
        this.A04.lineTo(29.0f * r5, designedSize8);
        this.A04.close();
        this.A05.rewind();
        float scaleFactor7 = r5 * 55.0f;
        float designedSize9 = r5 * 21.0f;
        this.A05.moveTo(scaleFactor7, designedSize9);
        float scaleFactor8 = r5 * 55.0f;
        float designedSize10 = r5 * 79.0f;
        this.A05.lineTo(scaleFactor8, designedSize10);
        float designedSize11 = r5 * 71.0f;
        this.A05.lineTo(designedSize11, 79.0f * r5);
        float designedSize12 = r5 * 21.0f;
        this.A05.lineTo(71.0f * r5, designedSize12);
        this.A05.lineTo(55.0f * r5, 21.0f * r5);
        this.A05.close();
        r9.drawPath(this.A04, this.A03);
        r9.drawPath(this.A05, this.A03);
        goto L10
    L5:
        if (Build.VERSION.SDK_INT >= 17) goto L7;
        setLayerType(1, null);
        goto L7
    }

    public void setChecked(boolean r1) {
        this.A02 = r1;
        A01();
        refreshDrawableState();
        invalidate();
    }

    public void setPauseAccessibilityLabel(String r1) {
        if (r1 == null) goto L5;
        this.A00 = r1;
        A01();
        return;
    }

    public void setPlayAccessibilityLabel(String r1) {
        if (r1 == null) goto L5;
        this.A01 = r1;
        A01();
        return;
    }
}
