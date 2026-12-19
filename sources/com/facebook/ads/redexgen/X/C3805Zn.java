package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.huawei.hms.android.HwBuildEx;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3805Zn extends AnonymousClass51 {
    public static byte[] A06;
    public int A00;
    public int A01;
    public PointF A02;
    public final float A03;
    public final DecelerateInterpolator A04;
    public final LinearInterpolator A05;

    static {
        A06();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private final int A03(View r9, int r10) {
        AbstractC30464o r2 = A08();
        if (r2 != null) goto L5;
        return 0;
    L5:
        if (r2.A21() == false) goto L10;
        C30474p r1 = (C30474p) r9.getLayoutParams();
        return A0N(r2.A0o(r9) - r1.topMargin, r2.A0j(r9) + r1.bottomMargin, r2.A0g(), r2.A0X() - r2.A0d(), r10);
    L10:
        return 0;
    }

    public static String A04(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 35);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A06() {
        A06 = new byte[]{41, 12, 11, 0, 4, 23, 54, 8, 10, 10, 17, 13, 54, 6, 23, 10, 9, 9, 0, 23, 21, 35, 57, 108, Utf8.REPLACEMENT_BYTE, 36, 35, 57, 32, 40, 108, 35, 58, 41, 62, 62, 37, 40, 41, 108, 47, 35, 33, 60, 57, 56, 41, 31, 47, 62, 35, 32, 32, 26, 41, 47, 56, 35, 62, 10, 35, 62, 28, 35, Utf8.REPLACEMENT_BYTE, 37, 56, 37, 35, 34, 108, 59, 36, 41, 34, 108, 56, 36, 41, 108, 0, 45, 53, 35, 57, 56, 1, 45, 34, 45, 43, 41, 62, 108, 40, 35, 41, Utf8.REPLACEMENT_BYTE, 108, 34, 35, 56, 108, 37, 33, 60, 32, 41, 33, 41, 34, 56, 108, 42, 55, 56, 41, 121, 41, 43, 60, Utf8.REPLACEMENT_BYTE, 60, 43, 60, 55, 58, 60, 121, 42, 49, 54, 44, 53, 61, 121, 59, 60, 121, 54, 55, 60, 121, 54, Utf8.REPLACEMENT_BYTE, 121, 45, 49, 60, 121, 58, 54, 55, 42, 45, 56, 55, 45, 42, 121, 61, 60, Utf8.REPLACEMENT_BYTE, 48, 55, 60, 61, 121, 48, 55, 121, 10, 52, 54, 54, 45, 49, 10, 58, 43, 54, 53, 53, 60, 43, 117, 121, 42, 45, 56, 43, 45, 48, 55, 62, 121, 46, 48, 45, 49, 121, 10, 23, 24, 9, 6};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public int A0O(View r9, int r10) {
        AbstractC30464o r2 = A08();
        if (r2 != null) goto L5;
        return 0;
    L5:
        if (r2.A20() == false) goto L10;
        C30474p r1 = (C30474p) r9.getLayoutParams();
        return A0N(r2.A0k(r9) - r1.leftMargin, r2.A0n(r9) + r1.rightMargin, r2.A0e(), r2.A0h() - r2.A0f(), r10);
    L10:
        return 0;
    }

    public C3805Zn(Context r2) {
        this.A05 = new LinearInterpolator();
        this.A04 = new DecelerateInterpolator();
        this.A00 = 0;
        this.A01 = 0;
        this.A03 = A0J(r2.getResources().getDisplayMetrics());
    }

    private final int A00() {
        PointF r0 = this.A02;
        if (r0 != null) goto L5;
    L6:
        return 0;
    L5:
        if (r0.y == 0.0f) goto L6;
        if (this.A02.y <= 0.0f) goto L11;
        return 1;
    L11:
        return -1;
    }

    private int A01(int r2, int r3) {
        int before = r2 - r3;
        if ((r2 * before) > 0) goto L6;
        return 0;
    L6:
        return before;
    }

    private final void A07(C30564z r6) {
        PointF r2 = A0P(A07());
        if (r2 != null) goto L5;
    L8:
        r6.A03(A07());
        A09();
        return;
    L5:
        if (r2.x == 0.0f) goto L7;
    L10:
        A0B(r2);
        this.A02 = r2;
        this.A00 = (int) (r2.x * 10000.0f);
        this.A01 = (int) (r2.y * 10000.0f);
        int r4 = A0L(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
        int time = (int) (r4 * 1.2f);
        r6.A04((int) (this.A00 * 1.2f), (int) (this.A01 * 1.2f), time, this.A05);
        return;
    L7:
        if (r2.y != 0.0f) goto L10;
        goto L8
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass51
    public final void A0G() {
        this.A01 = 0;
        this.A00 = 0;
        this.A02 = null;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass51
    public final void A0H(int r3, int r4, AnonymousClass53 r5, C30564z r6) {
        if (A06() != 0) goto L6;
        A09();
        return;
    L6:
        this.A00 = A01(this.A00, r3);
        int r1 = A01(this.A01, r4);
        this.A01 = r1;
        if (this.A00 != 0) goto L11;
        if (r1 != 0) goto L12;
        A07(r6);
        return;
    L12:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass51
    public void A0I(View r7, AnonymousClass53 r8, C30564z r9) {
        int r5 = A0O(r7, A0K());
        int dx = A00();
        int r4 = A03(r7, dx);
        int dy = r5 * r5;
        int dx2 = r4 * r4;
        int time = A0M((int) Math.sqrt(dy + dx2));
        if (time <= 0) goto L6;
        int distance = -r5;
        int dy2 = -r4;
        r9.A04(distance, dy2, time, this.A04);
        return;
    }

    public float A0J(DisplayMetrics r3) {
        return 25.0f / r3.densityDpi;
    }

    public int A0K() {
        PointF r0 = this.A02;
        if (r0 != null) goto L5;
    L6:
        return 0;
    L5:
        if (r0.x == 0.0f) goto L6;
        if (this.A02.x <= 0.0f) goto L11;
        return 1;
    L11:
        return -1;
    }

    public int A0L(int r4) {
        return (int) Math.ceil(Math.abs(r4) * this.A03);
    }

    public final int A0M(int r5) {
        return (int) Math.ceil(((double) A0L(r5)) / 0.3356d);
    }

    public final int A0N(int r4, int r5, int r6, int r7, int r8) {
        switch(r8) {
            case -1: goto L16;
            case 0: goto L7;
            case 1: goto L6;
            default: goto L4;
        };
    L7:
        int r9 = r6 - r4;
        if (r9 <= 0) goto L10;
        return r9;
    L10:
        int r10 = r7 - r5;
        if (r10 >= 0) goto L13;
        return r10;
    L13:
        return 0;
    L4:
        throw new IllegalArgumentException(A04(113, 93, 122));
    L6:
        return r7 - r5;
    L16:
        return r6 - r4;
    }

    public PointF A0P(int r5) {
        Object r1 = A08();
        if ((r1 instanceof AnonymousClass50) == true) goto L5;
        Log.w(A04(0, 20, 70), A04(20, 93, 111) + AnonymousClass50.class.getCanonicalName());
        return null;
    L5:
        return ((AnonymousClass50) r1).A4O(r5);
    }
}
