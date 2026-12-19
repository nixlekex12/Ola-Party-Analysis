package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.text.Layout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3299Fn {
    public final float A00;
    public final float A01;
    public final float A02;
    public final float A03;
    public final float A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final Bitmap A0A;
    public final Layout.Alignment A0B;
    public final CharSequence A0C;
    public final boolean A0D;

    public C3299Fn(Bitmap r16, float r17, int r18, float r19, int r20, float r21, float r22) {
        this(null, null, r16, r19, 0, r20, r17, r18, Integer.MIN_VALUE, Float.MIN_VALUE, r21, r22, false, -16777216);
    }

    public C3299Fn(CharSequence r10) {
        this(r10, null, Float.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE, Integer.MIN_VALUE, Float.MIN_VALUE);
    }

    public C3299Fn(CharSequence r12, Layout.Alignment r13, float r14, int r15, int r16, float r17, int r18, float r19) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, false, -16777216);
    }

    public C3299Fn(CharSequence r16, Layout.Alignment r17, float r18, int r19, int r20, float r21, int r22, float r23, int r24, float r25) {
        this(r16, r17, null, r18, r19, r20, r21, r22, r24, r25, r23, Float.MIN_VALUE, false, -16777216);
    }

    public C3299Fn(CharSequence r16, Layout.Alignment r17, float r18, int r19, int r20, float r21, int r22, float r23, boolean r24, int r25) {
        this(r16, r17, null, r18, r19, r20, r21, r22, Integer.MIN_VALUE, Float.MIN_VALUE, r23, Float.MIN_VALUE, r24, r25);
    }

    public C3299Fn(CharSequence r1, Layout.Alignment r2, Bitmap r3, float r4, int r5, int r6, float r7, int r8, int r9, float r10, float r11, float r12, boolean r13, int r14) {
        this.A0C = r1;
        this.A0B = r2;
        this.A0A = r3;
        this.A01 = r4;
        this.A06 = r5;
        this.A05 = r6;
        this.A02 = r7;
        this.A07 = r8;
        this.A03 = r11;
        this.A00 = r12;
        this.A0D = r13;
        this.A09 = r14;
        this.A08 = r9;
        this.A04 = r10;
    }
}
