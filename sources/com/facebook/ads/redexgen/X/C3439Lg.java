package com.facebook.ads.redexgen.X;

import android.content.Context;
import android.os.Build;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3439Lg {
    public static byte[] A0I;
    public static String[] A0J;
    public static final String A0K = null;
    public float A00;
    public float A01;
    public float A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public View A0F;
    public View A0G;
    public boolean A0H;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0I, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 45);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        byte[] r3 = {-48, -60, -124, 120, -69, -60, -63, -69, -61, -65, -51, -71, -54, -68, -84, -63, -59, -67, -110, 120, -8, -5, -25, 6, 10, 0, 11, 0, 6, 5, -17, -16, -13, -33, -2, 2, -8, 3, -8, -2, -3, -24, -79, -70, -73, -79, -71, -110, -77, -70, -81, -57, -94, -73, -69, -77, 5, 14, 11, 5, 13, -6, -4, 5, 2, -4, 4, -14, -88, -79, -82, -88, -80, -86, -87, -101, -82, -86, -68, -103, -90, -84, -69, -60, -70, -86, -65, -61, -69, -16, -7, -17, -29, -94, -85, -95, -106, -97, -88, -85, -100, -98, -91, -94, -90, -92, -91, -79, 10, 20, -28, 13, 10, 4, 12, -24, 22, 2, 19, 5, -26, 15, 2, 3, 13, 6, 5, -37, -63, -20, -37, -34, -29, -17, -19, -46, 20, 3, 6, 11, 23, 21, -5, -53, -66, -68, -56, -53, -67, -62, -57, -64, 121, -62, -58, -55, -53, -66, -52, -52, -62, -56, -57, -109, 121, -59, -58, -77, -60, -58, -90, -69, -65, -73, -52, -51, -70, -53, -51, -79, 7, 8, -11, 6, 8, -19, 4, -10, -15, 1, -11};
        if (A0J[6].length() == 24) goto L7;
        A0J[5] = "KWAi";
        A0I = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A0J = new String[]{"UAfRYX1IJYK1F4gMurnkVir00q2Lzr", "W9rWnfjKrefpB8hDj8decpkzvyqzW", "KuE77vVQtzCska5bvEw0ie6MMkaH2LqI", "aCUXypAv16RVdaAbRrmoDPgF0pJQTLdN", "UhONC0e0tLrj", "Xpoa", "YCNHKjVOQFwEe4MjzAzWrTTEWfFYaS", "tXFOakpgFhvHBQhEUyJ4FZAKQx0U"};
        A02();
        A0K = C3439Lg.class.getSimpleName();
    }

    public C3439Lg() {
        this.A04 = -1;
        this.A05 = -1;
        this.A06 = -1;
        this.A03 = -1;
        this.A0C = -1;
        this.A09 = -1;
        this.A0E = -1;
        this.A0D = -1;
        this.A0A = -1;
        this.A0B = -1;
        this.A07 = -1;
        this.A08 = -1;
        this.A00 = -1.0f;
        this.A02 = -1.0f;
        this.A01 = -1.0f;
    }

    private LI A00() {
        View r1 = this.A0G;
        if (r1 == null) goto L7;
        View r0 = this.A0F;
        if (r0 == null) goto L7;
        if (r1 == r0) goto L12;
        return LI.A0G;
    L12:
        if (Build.VERSION.SDK_INT < 4) goto L14;
        Object r2 = this.A0G.getTag(LI.A02);
        if (r2 != null) goto L20;
        return LI.A0H;
    L20:
        if ((r2 instanceof LI) == true) goto L24;
        return LI.A0J;
    L24:
        return (LI) r2;
    L14:
        return LI.A0F;
    L7:
        return LI.A0I;
    }

    public final long A03() {
        if (A07() == false) goto L7;
        return System.currentTimeMillis() - this.A0C;
    L7:
        if (A0J[6].length() == 24) goto L11;
        A0J[5] = "dmN9";
        return -1;
    L11:
        throw new RuntimeException();
    }

    public final Map<String, String> A04() {
        if (this.A0H == true) goto L6;
        return null;
    L6:
        String r5 = String.valueOf((this.A02 * this.A01) / 2.0f);
        long r6 = this.A0C;
        if (r6 <= 0) goto L13;
        long r2 = this.A0D;
        if (r2 <= r6) goto L13;
        long r3 = r2 - r6;
    L11:
        HashMap r4 = new HashMap();
        String r7 = String.valueOf(this.A04);
        String radius = A01(20, 11, 106);
        r4.put(radius, r7);
        String r8 = String.valueOf(this.A05);
        String radius2 = A01(31, 11, 98);
        r4.put(radius2, r8);
        String r9 = String.valueOf(this.A06);
        String radius3 = A01(186, 5, 96);
        r4.put(radius3, r9);
        String r10 = String.valueOf(this.A03);
        String radius4 = A01(LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 6, 16);
        r4.put(radius4, r10);
        String r1 = A01(42, 14, 33);
        String radius5 = String.valueOf(r3);
        r4.put(r1, radius5);
        String r11 = String.valueOf(this.A0E);
        String radius6 = A01(165, 9, 37);
        r4.put(radius6, r11);
        String r12 = String.valueOf(this.A0D);
        String radius7 = A01(82, 7, 41);
        r4.put(radius7, r12);
        String r13 = String.valueOf(this.A0A);
        String radius8 = A01(174, 6, 44);
        r4.put(radius8, r13);
        String r14 = String.valueOf(this.A0B);
        String radius9 = A01(180, 6, 103);
        r4.put(radius9, r14);
        String r15 = String.valueOf(this.A07);
        String radius10 = A01(56, 6, 117);
        r4.put(radius10, r15);
        String r16 = String.valueOf(this.A08);
        String radius11 = A01(62, 6, 108);
        r4.put(radius11, r16);
        String r17 = String.valueOf(this.A07);
        String radius12 = A01(89, 4, 94);
        r4.put(radius12, r17);
        String r18 = String.valueOf(this.A08);
        String radius13 = A01(93, 4, 16);
        r4.put(radius13, r18);
        String r19 = String.valueOf(this.A00);
        String radius14 = A01(97, 5, 12);
        r4.put(radius14, r19);
        String radius15 = A01(129, 7, 77);
        r4.put(radius15, r5);
        String radius16 = A01(136, 7, 117);
        r4.put(radius16, r5);
        String r20 = String.valueOf(A00().A05());
        String radius17 = A01(68, 14, 24);
        r4.put(radius17, r20);
        return r4;
    L13:
        r3 = -1;
        goto L11
    }

    public final void A05() {
        this.A0C = System.currentTimeMillis();
        if (BuildConfigApi.isDebug() == false) goto L6;
        String r0 = A01(143, 22, 44) + this.A0C;
        return;
    }

    public final void A06(C3780Yn r8, MotionEvent r9, View r10, View r11) {
        if (r10 != null) goto L5;
        r8.A0E().AGu();
        return;
    L5:
        boolean r4 = this.A0H;
        if (A0J[5].length() != 4) goto L8;
        A0J[4] = "drnDCnvAjgSKiECIW4dLYcZdZ";
        if (r4 == true) goto L20;
        this.A0H = true;
        InputDevice touchDevice = r9.getDevice();
        if (touchDevice == null) goto L18;
        InputDevice.MotionRange r1 = touchDevice.getMotionRange(0);
        InputDevice.MotionRange r0 = touchDevice.getMotionRange(1);
        if (r1 == null) goto L18;
        if (r0 == null) goto L18;
        this.A01 = Math.min(r1.getRange(), r0.getRange());
    L18:
        if (this.A01 > 0.0f) goto L20;
        this.A01 = Math.min(r10.getMeasuredWidth(), r10.getMeasuredHeight());
    L20:
        int[] r2 = new int[2];
        r10.getLocationInWindow(r2);
        int[] r5 = new int[2];
        r11.getLocationInWindow(r5);
        switch(r9.getAction()) {
            case 0: goto L25;
            case 1: goto L24;
            case 2: goto L23;
            case 3: goto L24;
            default: goto L22;
        };
    L22:
        return;
    L23:
        float r6 = this.A00;
        float r7 = r6 - (r6 / this.A09);
        this.A00 = r7;
        float r3 = r9.getPressure();
        int r12 = this.A09;
        this.A00 = r7 + (r3 / r12);
        float r13 = this.A02;
        float r14 = r13 - (r13 / r12);
        this.A02 = r14;
        float r15 = r9.getSize();
        int r16 = this.A09;
        this.A02 = r14 + (r15 / r16);
        this.A09 = r16 + 1;
        return;
    L24:
        this.A0D = System.currentTimeMillis();
        this.A07 = (int) (((((int) (r9.getX() + 0.5f)) + r5[0]) - r2[0]) / LD.A02);
        int touchEndYInPx = (((int) (r9.getY() + 0.5f)) + r5[1]) - r2[1];
        this.A08 = (int) (touchEndYInPx / LD.A02);
        this.A0F = r11;
        return;
    L25:
        this.A04 = (int) (r2[0] / LD.A02);
        this.A05 = (int) (r2[1] / LD.A02);
        this.A06 = (int) (r10.getWidth() / LD.A02);
        this.A03 = (int) (r10.getHeight() / LD.A02);
        this.A09 = 1;
        this.A0E = System.currentTimeMillis();
        this.A0A = (int) (((((int) (r9.getX() + 0.5f)) + r5[0]) - r2[0]) / LD.A02);
        int touchStartYInPx = (((int) (r9.getY() + 0.5f)) + r5[1]) - r2[1];
        this.A0B = (int) (touchStartYInPx / LD.A02);
        this.A00 = r9.getPressure();
        this.A02 = r9.getSize();
        this.A0G = r11;
        return;
    L8:
        throw new RuntimeException();
    }

    public final boolean A07() {
        if (this.A0C == (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A08() {
        return this.A0H;
    }

    public final boolean A09(Context r9) {
        int r7 = C3369Ih.A06(r9);
        long r2 = A03();
        if (r7 >= 0) goto L5;
    L11:
        boolean r6 = false;
    L8:
        if (BuildConfigApi.isDebug() == false) goto L10;
        String r0 = A01(108, 21, 116) + r6 + A01(2, 18, 43) + r7 + A01(0, 2, 119) + r2;
    L10:
        return r6;
    L5:
        if (r2 >= r7) goto L11;
        r6 = true;
        goto L8
    }
}
