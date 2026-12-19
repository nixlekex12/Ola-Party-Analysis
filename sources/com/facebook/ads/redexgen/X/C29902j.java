package com.facebook.ads.redexgen.X;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C29902j extends Drawable {
    public static InterfaceC29892i A0G;
    public static byte[] A0H;
    public static String[] A0I;
    public static final double A0J = 0.0d;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public ColorStateList A04;
    public Paint A05;
    public Paint A06;
    public Paint A07;
    public Path A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final RectF A0F;

    public static String A03(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0H, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A0I;
        String r1 = r2[5];
        String r0 = r2[4];
        if (r1.length() != r0.length()) goto L6;
        String[] r9 = A0I;
        r9[5] = "Hial5Dc7DTVcebgm6Z";
        r9[4] = "T1onITFvXBLfXkfgru";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 69);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A05() {
        A0H = new byte[]{114, 124, 17, 41, 47, 40, 124, 62, 57, 124, 98, 97, 124, 108, 115, 84, 76, 91, 86, 83, 94, 26, 87, 91, 66, 26, 73, 82, 91, 94, 85, 77, 26, 73, 83, 64, 95, 26, 8, 47, 55, 32, 45, 40, 37, 97, 51, 32, 37, 40, 52, 50, 97, 1, 38, 62, 41, 36, 33, 44, 104, 59, 32, 41, 44, 39, Utf8.REPLACEMENT_BYTE, 104, 59, 33, 50, 45, 104};
    }

    static {
        A0I = new String[]{"YEFrjfwCEWu", "", "GYovhjhdb5Je", "S1Fz", "LeiEw92n2EsObareFd", "xgqXw3gEiUgyln4SIM", "kGClknFKKNldAaaK4EgXWOsNKvCYjz7L", "I70UDyBH67pytg1dUxrP2KgAWNh3bG3K"};
        A05();
        A0J = Math.cos(Math.toRadians(45.0d));
    }

    public C29902j(Resources r5, ColorStateList r6, float r7, float r8, float r9) {
        this.A0A = true;
        this.A09 = true;
        this.A0B = false;
        this.A0E = 922746880;
        this.A0D = 50331648;
        this.A0C = AbstractC29852e.A09;
        this.A07 = new Paint(5);
        A07(r6);
        Paint r1 = new Paint(5);
        this.A05 = r1;
        r1.setStyle(Paint.Style.FILL);
        this.A00 = (int) (0.5f + r7);
        this.A0F = new RectF();
        Paint r0 = new Paint(this.A05);
        this.A06 = r0;
        r0.setAntiAlias(false);
        A06(r8, r9);
    }

    public static float A00(float r5, float r6, boolean r7) {
        if (r7 == false) goto L9;
        double r4 = r5;
        if (A0I[2].length() == 3) goto L8;
        String[] r2 = A0I;
        r2[5] = "P9aPeBSvznAhF57KLP";
        r2[4] = "W3RUpaMuYeMV1XeTAU";
        return (float) (r4 + ((1.0d - A0J) * ((double) r6)));
    L8:
        throw new RuntimeException();
    L9:
        return r5;
    }

    public static float A01(float r5, float r6, boolean r7) {
        if (r7 == false) goto L7;
        return (float) (((double) (1.5f * r5)) + ((1.0d - A0J) * ((double) r6)));
    L7:
        return 1.5f * r5;
    }

    private int A02(float r5) {
        int r2 = (int) (0.5f + r5);
        if ((r2 % 2) != 1) goto L10;
        int r3 = r2 - 1;
        String[] r4 = A0I;
        String r1 = r4[0];
        String r0 = r4[3];
        int r6 = r1.length();
        int i = r0.length();
        if (r6 == i) goto L9;
        String[] r7 = A0I;
        r7[0] = "0g5GSSLFt9w";
        r7[3] = "EJV6";
        return r3;
    L9:
        throw new RuntimeException();
    L10:
        return r2;
    }

    private void A04() {
        float r3 = this.A00;
        RectF r5 = new RectF(-r3, -r3, r3, r3);
        RectF r7 = new RectF(r5);
        float r1 = this.A03;
        r7.inset(-r1, -r1);
        Path r2 = this.A08;
        if (r2 != null) goto L7;
        this.A08 = new Path();
    L5:
        this.A08.setFillType(Path.FillType.EVEN_ODD);
        this.A08.moveTo(-this.A00, 0.0f);
        this.A08.rLineTo(-this.A03, 0.0f);
        this.A08.arcTo(r7, 180.0f, 90.0f, false);
        this.A08.arcTo(r5, 270.0f, -90.0f, false);
        this.A08.close();
        float r4 = this.A00;
        float r6 = r4 / (this.A03 + r4);
        Paint r8 = this.A05;
        float r10 = this.A03 + this.A00;
        int r9 = this.A0E;
        r8.setShader(new RadialGradient(0.0f, 0.0f, r10, new int[]{r9, r9, this.A0D}, new float[]{0.0f, r6, 1.0f}, Shader.TileMode.CLAMP));
        Paint r11 = this.A06;
        float r12 = this.A00;
        float startRatio = this.A03;
        float r13 = (-r12) + startRatio;
        float r14 = (-r12) - startRatio;
        int r15 = this.A0E;
        r11.setShader(new LinearGradient(0.0f, r13, 0.0f, r14, new int[]{r15, r15, this.A0D}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
        this.A06.setAntiAlias(false);
        return;
    L7:
        r2.reset();
        goto L5
    }

    private void A06(float r6, float r7) {
        String r4 = A03(0, 14, 25);
        if (r6 < 0.0f) goto L27;
        if (A0I[1].length() != 0) goto L7;
        A0I[2] = "3ZLq2wnsXXEHTe1p9";
        if (r7 < 0.0f) goto L25;
        float r2 = A02(r6);
        float r1 = A02(r7);
        if (r2 <= r1) goto L16;
        r2 = r1;
        if (this.A0B == true) goto L16;
        this.A0B = true;
    L16:
        if (this.A02 == r2) goto L18;
    L20:
        this.A02 = r2;
        this.A01 = r1;
        float r3 = 1.5f * r2;
        if (A0I[2].length() == 3) goto L7;
        A0I[2] = "TJpNel9JPCCGijw6acwFd0iMJz";
        this.A03 = (int) ((r3 + this.A0C) + 0.5f);
        this.A0A = true;
        invalidateSelf();
        return;
    L18:
        if (this.A01 != r1) goto L20;
        return;
    L25:
        throw new IllegalArgumentException(A03(14, 24, 127) + r7 + r4);
    L7:
        throw new RuntimeException();
    L27:
        throw new IllegalArgumentException(A03(53, 20, 13) + r6 + r4);
    }

    private void A07(ColorStateList r7) {
        if (r7 != null) goto L4;
        r7 = ColorStateList.valueOf(0);
    L4:
        this.A04 = r7;
        Paint r4 = this.A07;
        int[] r5 = getState();
        int r3 = this.A04.getDefaultColor();
        if (A0I[2].length() == 3) goto L9;
        String[] r2 = A0I;
        r2[0] = "VZiE9OVYqDu";
        r2[3] = "EWr6";
        r4.setColor(r7.getColorForState(r5, r3));
        return;
    L9:
        throw new RuntimeException();
    }

    private void A08(Canvas r16) {
        float r0 = this.A00;
        float r11 = (-r0) - this.A03;
        float edgeShadowTop = this.A0C;
        float r1 = r0 + edgeShadowTop;
        float edgeShadowTop2 = this.A02;
        float inset = r1 + (edgeShadowTop2 / 2.0f);
        float edgeShadowTop3 = inset * 2.0f;
        boolean r7 = true;
        if ((this.A0F.width() - edgeShadowTop3) <= 0.0f) goto L26;
        boolean r4 = true;
    L5:
        float edgeShadowTop4 = inset * 2.0f;
        if ((this.A0F.height() - edgeShadowTop4) <= 0.0f) goto L25;
    L7:
        int r3 = r16.save();
        float r2 = this.A0F.left + inset;
        float edgeShadowTop5 = this.A0F.top;
        r16.translate(r2, edgeShadowTop5 + inset);
        r16.drawPath(this.A08, this.A05);
        if (r4 == false) goto L10;
        float edgeShadowTop6 = inset * 2.0f;
        float r12 = this.A0F.width() - edgeShadowTop6;
        float edgeShadowTop7 = this.A00;
        r16.drawRect(0.0f, r11, r12, -edgeShadowTop7, this.A06);
    L10:
        r16.restoreToCount(r3);
        int r5 = r16.save();
        float r6 = this.A0F.right - inset;
        float edgeShadowTop8 = this.A0F.bottom;
        r16.translate(r6, edgeShadowTop8 - inset);
        r16.rotate(180.0f);
        r16.drawPath(this.A08, this.A05);
        if (r4 == false) goto L13;
        float edgeShadowTop9 = inset * 2.0f;
        float r13 = this.A0F.width() - edgeShadowTop9;
        float edgeShadowTop10 = this.A00;
        float r14 = -edgeShadowTop10;
        float edgeShadowTop11 = this.A03;
        r16.drawRect(0.0f, r11, r13, r14 + edgeShadowTop11, this.A06);
    L13:
        r16.restoreToCount(r5);
        int r8 = r16.save();
        float r9 = this.A0F.left + inset;
        float edgeShadowTop12 = this.A0F.bottom;
        r16.translate(r9, edgeShadowTop12 - inset);
        if (A0I[2].length() == 3) goto L28;
        A0I[2] = "QAUm";
        r16.rotate(270.0f);
        r16.drawPath(this.A08, this.A05);
        if (r7 == false) goto L18;
        float edgeShadowTop13 = inset * 2.0f;
        float r15 = this.A0F.height() - edgeShadowTop13;
        float edgeShadowTop14 = this.A00;
        r16.drawRect(0.0f, r11, r15, -edgeShadowTop14, this.A06);
    L18:
        r16.restoreToCount(r8);
        int r10 = r16.save();
        float r17 = this.A0F.right - inset;
        float r18 = this.A0F.top;
        if (A0I[2].length() == 3) goto L28;
        A0I[2] = "4hs9knzgsM3vbS2";
        r16.translate(r17, r18 + inset);
        r16.rotate(90.0f);
        r16.drawPath(this.A08, this.A05);
        if (r7 == false) goto L23;
        r16.drawRect(0.0f, r11, this.A0F.height() - (2.0f * inset), -this.A00, this.A06);
    L23:
        r16.restoreToCount(r10);
        return;
    L28:
        throw new RuntimeException();
    L25:
        r7 = false;
        goto L7
    L26:
        r4 = false;
        goto L5
    }

    private void A09(Rect r7) {
        float r5 = this.A01 * 1.5f;
        RectF r4 = this.A0F;
        float r3 = r7.left;
        float verticalOffset = this.A01;
        float r6 = r3 + verticalOffset;
        float r2 = r7.top + r5;
        float r1 = r7.right;
        float verticalOffset2 = this.A01;
        float r8 = r1 - verticalOffset2;
        float verticalOffset3 = r7.bottom;
        r4.set(r6, r2, r8, verticalOffset3 - r5);
        A04();
    }

    public final float A0A() {
        return this.A00;
    }

    public final float A0B() {
        return this.A01;
    }

    public final float A0C() {
        float r2 = this.A01;
        float r3 = Math.max(r2, (this.A00 + this.A0C) + ((r2 * 1.5f) / 2.0f)) * 2.0f;
        float r1 = this.A01 * 1.5f;
        float content = this.A0C;
        return ((r1 + content) * 2.0f) + r3;
    }

    public final float A0D() {
        float r2 = this.A01;
        float r3 = Math.max(r2, (this.A00 + this.A0C) + (r2 / 2.0f)) * 2.0f;
        float r1 = this.A01;
        float content = this.A0C;
        return ((r1 + content) * 2.0f) + r3;
    }

    public final float A0E() {
        return this.A02;
    }

    public final ColorStateList A0F() {
        return this.A04;
    }

    public final void A0G(float r5) {
        if (r5 < 0.0f) goto L10;
        float r1 = (int) (0.5f + r5);
        if (this.A00 != r1) goto L7;
        return;
    L7:
        this.A00 = r1;
        this.A0A = true;
        invalidateSelf();
        return;
    L10:
        throw new IllegalArgumentException(A03(38, 15, 4) + r5 + A03(0, 14, 25));
    }

    public final void A0H(float r2) {
        A06(this.A02, r2);
    }

    public final void A0I(float r2) {
        A06(r2, this.A01);
    }

    public final void A0J(ColorStateList r1) {
        A07(r1);
        invalidateSelf();
    }

    public final void A0K(Rect r1) {
        getPadding(r1);
    }

    public final void A0L(boolean r1) {
        this.A09 = r1;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r5) {
        if (this.A0A == false) goto L5;
        A09(getBounds());
        this.A0A = false;
    L5:
        r5.translate(0.0f, this.A02 / 2.0f);
        A08(r5);
        r5.translate(0.0f, (-this.A02) / 2.0f);
        A0G.A5E(r5, this.A0F, this.A00, this.A07);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect r5) {
        int r3 = (int) Math.ceil(A01(this.A01, this.A00, this.A09));
        int vOffset = (int) Math.ceil(A00(this.A01, this.A00, this.A09));
        r5.set(vOffset, r3, vOffset, r3);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList r0 = this.A04;
        if (r0 == null) goto L7;
        if (r0.isStateful() == false) goto L7;
    L8:
        return true;
    L7:
        if (super.isStateful() == true) goto L8;
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect r2) {
        super.onBoundsChange(r2);
        this.A0A = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] r3) {
        ColorStateList r1 = this.A04;
        int r2 = r1.getColorForState(r3, r1.getDefaultColor());
        int newColor = this.A07.getColor();
        if (newColor != r2) goto L6;
        return false;
    L6:
        this.A07.setColor(r2);
        this.A0A = true;
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r2) {
        this.A07.setAlpha(r2);
        this.A05.setAlpha(r2);
        this.A06.setAlpha(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter r2) {
        this.A07.setColorFilter(r2);
    }
}
