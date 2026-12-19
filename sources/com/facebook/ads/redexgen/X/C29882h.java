package com.facebook.ads.redexgen.X;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2h, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29882h extends Drawable {
    public static String[] A0B;
    public float A00;
    public float A01;
    public ColorStateList A02;
    public ColorStateList A03;
    public PorterDuff.Mode A04;
    public PorterDuffColorFilter A05;
    public boolean A06;
    public boolean A07;
    public final Paint A08;
    public final Rect A09;
    public final RectF A0A;

    static {
        A0B = new String[]{"T9wgumyFZzBjgPRGtDdJxLvchQp6QtpG", "xAIRNqL7iCFb3fPQiKZF3NTrJvk1jHZM", "ZgdHDniCqFTu42359joO0C6Ag3Vf", "B7cBDxdThu3WyyPp08FnAoyqG101l2nd", "DdfMTEhfrXSGZiDoy5ozadnlnRXF", "hm2CCp2b2B9ckvgWvW8I2z4A1orNEdGj", "Fmv", "My1KyA5OUXEJybi78YH1RSZcU6CRiPjd"};
    }

    public C29882h(ColorStateList r3, float r4) {
        this.A06 = false;
        this.A07 = true;
        this.A04 = PorterDuff.Mode.SRC_IN;
        this.A01 = r4;
        this.A08 = new Paint(5);
        A01(r3);
        this.A0A = new RectF();
        this.A09 = new Rect();
    }

    private PorterDuffColorFilter A00(ColorStateList r3, PorterDuff.Mode r4) {
        if (r3 == null) goto L4;
        if (r4 != null) goto L7;
        return null;
    L7:
        return new PorterDuffColorFilter(r3.getColorForState(getState(), 0), r4);
    L4:
        return null;
    }

    private void A01(ColorStateList r4) {
        if (r4 != null) goto L4;
        r4 = ColorStateList.valueOf(0);
    L4:
        this.A02 = r4;
        this.A08.setColor(r4.getColorForState(getState(), this.A02.getDefaultColor()));
    }

    private void A02(Rect r7) {
        if (r7 != null) goto L4;
        r7 = getBounds();
    L4:
        this.A0A.set(r7.left, r7.top, r7.right, r7.bottom);
        this.A09.set(r7);
        if (this.A06 == false) goto L8;
        float r5 = C29902j.A01(this.A00, this.A01, this.A07);
        float vInset = C29902j.A00(this.A00, this.A01, this.A07);
        this.A09.inset((int) Math.ceil(vInset), (int) Math.ceil(r5));
        this.A0A.set(this.A09);
        return;
    }

    public final float A03() {
        return this.A00;
    }

    public final float A04() {
        return this.A01;
    }

    public final ColorStateList A05() {
        return this.A02;
    }

    public final void A06(float r2) {
        if (r2 != this.A01) goto L5;
        return;
    L5:
        this.A01 = r2;
        A02(null);
        invalidateSelf();
    }

    public final void A07(float r5, boolean r6, boolean r7) {
        if (r5 != this.A00) goto L17;
        boolean r3 = this.A06;
        if (A0B[0].charAt(18) == '8') goto L16;
        String[] r2 = A0B;
        r2[1] = "53dJ9AIfpWgAiYxHMCG9HZc2BFq1OE7v";
        r2[5] = "L0WiXVvsNCgFHVaJqnPv6kv4Mg7dMukq";
        if (r3 != r6) goto L17;
        boolean r4 = this.A07;
        if (A0B[0].charAt(18) == '8') goto L14;
        A0B[6] = "oRFcKwA3BVWliQpK";
        if (r4 != r7) goto L17;
        return;
    L14:
        throw new RuntimeException();
    L16:
        throw new RuntimeException();
    L17:
        this.A00 = r5;
        this.A06 = r6;
        this.A07 = r7;
        A02(null);
        invalidateSelf();
    }

    public final void A08(ColorStateList r1) {
        A01(r1);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r5) {
        Paint r3 = this.A08;
        if (this.A05 != null) goto L5;
    L11:
        boolean r2 = false;
    L7:
        RectF r1 = this.A0A;
        float r0 = this.A01;
        r5.drawRoundRect(r1, r0, r0, r3);
        if (r2 == false) goto L12;
        r3.setColorFilter(null);
        return;
    L12:
        return;
    L5:
        if (r3.getColorFilter() != null) goto L11;
        r3.setColorFilter(this.A05);
        r2 = true;
        goto L7
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline r3) {
        r3.setRoundRect(this.A09, this.A01);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList r0 = this.A03;
        if (r0 != null) goto L5;
    L6:
        ColorStateList r1 = this.A02;
        if (r1 == null) goto L11;
        if (r1.isStateful() == false) goto L11;
    L12:
        return true;
    L11:
        if (super.isStateful() == true) goto L12;
        return false;
    L5:
        if (r0.isStateful() == true) goto L12;
        goto L6
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect r1) {
        super.onBoundsChange(r1);
        A02(r1);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r5) {
        ColorStateList r1 = this.A02;
        int r2 = r1.getColorForState(r5, r1.getDefaultColor());
        int newColor = this.A08.getColor();
        if (r2 == newColor) goto L15;
        boolean r3 = true;
    L5:
        if (r3 == false) goto L7;
        this.A08.setColor(r2);
    L7:
        ColorStateList r4 = this.A03;
        if (r4 == null) goto L18;
        PorterDuff.Mode r0 = this.A04;
        if (r0 == null) goto L18;
        this.A05 = A00(r4, r0);
        String[] r6 = A0B;
        String r7 = r6[1];
        String r8 = r6[5];
        int r9 = r7.charAt(5);
        int newColor2 = r8.charAt(5);
        if (r9 == newColor2) goto L17;
        String[] r10 = A0B;
        r10[7] = "gw8aJamP4c9IyEoweL2kyhEgHCjeuWPe";
        r10[3] = "K8VP8qVoNq2cy5DWSBLK7jrCKGtgCHwn";
        return true;
    L17:
        throw new RuntimeException();
    L18:
        return r3;
    L15:
        r3 = false;
        goto L5
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r2) {
        this.A08.setAlpha(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter r2) {
        this.A08.setColorFilter(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList r2) {
        this.A03 = r2;
        this.A05 = A00(r2, this.A04);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode r2) {
        this.A04 = r2;
        this.A05 = A00(this.A03, r2);
        invalidateSelf();
    }
}
