package com.facebook.ads.redexgen.X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3S, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3S {
    public static Field A00;
    public static boolean A01;
    public static Field A02;
    public static Field A03;
    public static boolean A04;
    public static boolean A05;
    public static byte[] A06;
    public static String[] A07;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 72);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A06 = new byte[]{26, 54, 20, 20, 18, 4, 4, 30, 21, 30, 27, 30, 3, 14, 51, 18, 27, 18, 16, 22, 3, 18, 81, 113, 85, 82, 116, 89, 85, 91, 84, 72, 107, 75, 111, 104, 81, 111, 98, 114, 110, 14, 16, 23, 29, 22, 14};
    }

    static {
        A07 = new String[]{"L3s3T89NtFpuDxLEKy", "cPbOOnF1boG888iUsBU9Kxy6grpVf", "WRFzwzYh2MAqPiUxzG9bo2kJfp2KHcHO", "9vcbGLR2T7yxWMobTpRq8bB9U", "SibURF26AGynrFSfxWD5QUR4x22xGZFQ", "yTrIgm3menGhBZg1uO8L6V5Q1", "HbZuQ189OK2eO85oLGeDxMojN", "ndmjFhTTq"};
        A02();
        A01 = false;
    }

    public C3S() {
    }

    private final long A00() {
        return ValueAnimator.getFrameDelay();
    }

    public int A03(View r2) {
        return 0;
    }

    public int A04(View r2) {
        return 0;
    }

    public int A05(View r6) {
        if (A04 == false) goto L15;
    L7:
        Field r0 = A02;
        if (r0 != null) goto L17;
        return 0;
    L17:
        return ((Integer) r0.get(r6)).intValue();
    L19:
        return 0;
    L15:
        Field r1 = View.class.getDeclaredField(A01(22, 10, 116));     // Catch: NoSuchFieldException -> L13
        A02 = r1;     // Catch: NoSuchFieldException -> L13
        r1.setAccessible(true);     // Catch: NoSuchFieldException -> L13
    L6:
        A04 = true;
        goto L7
    }

    public int A06(View r6) {
        if (A05 == false) goto L15;
    L7:
        Field r0 = A03;
        if (r0 != null) goto L17;
        return 0;
    L17:
        return ((Integer) r0.get(r6)).intValue();
    L19:
        return 0;
    L15:
        Field r1 = View.class.getDeclaredField(A01(32, 9, 78));     // Catch: NoSuchFieldException -> L13
        A03 = r1;     // Catch: NoSuchFieldException -> L13
        r1.setAccessible(true);     // Catch: NoSuchFieldException -> L13
    L6:
        A05 = true;
        goto L7
    }

    public Display A07(View r5) {
        if (A0J(r5) == false) goto L10;
        Context r3 = r5.getContext();
        String[] r2 = A07;
        String r1 = r2[4];
        String r4 = r2[2];
        if (r1.charAt(26) != r4.charAt(26)) goto L7;
        String[] r6 = A07;
        r6[6] = "4a3eiuhXeUDn5EQ45doxduLNA";
        r6[5] = "KtzDkVpoyjscLRsaaF8xyCPTY";
        WindowManager wm = (WindowManager) r3.getSystemService(A01(41, 6, 49));
        return wm.getDefaultDisplay();
    L7:
        throw new RuntimeException();
    L10:
        return null;
    }

    public C30173k A08(View r1, C30173k r2) {
        return r2;
    }

    public C30173k A09(View r1, C30173k r2) {
        return r2;
    }

    public void A0A(View r1) {
        r1.postInvalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A0B(View r2) {
        if ((r2 instanceof C3A) == false) goto L6;
        ((C3A) r2).stopNestedScroll();
        return;
    }

    public void A0C(View r1, int r2) {
    }

    public void A0D(View r1, Drawable r2) {
        r1.setBackgroundDrawable(r2);
    }

    public final void A0E(View r2, AnonymousClass37 r3) {
        if (r3 != null) goto L6;
        View.AccessibilityDelegate r0 = null;
    L4:
        r2.setAccessibilityDelegate(r0);
        return;
    L6:
        r0 = r3.A00();
        goto L4
    }

    public void A0F(View r1, C3D r2) {
    }

    public void A0G(View r3, Runnable r4) {
        r3.postDelayed(r4, A00());
    }

    public void A0H(View r3, Runnable r4, long r5) {
        r3.postDelayed(r4, A00() + r5);
    }

    public boolean A0I(View r2) {
        return false;
    }

    public boolean A0J(View r2) {
        if (r2.getWindowToken() == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0K(View r7) {
        if (A01 == false) goto L6;
        return false;
    L6:
        if (A00 != null) goto L18;
        Field r0 = View.class.getDeclaredField(A01(0, 22, 63));     // Catch: Throwable -> L8
        A00 = r0;     // Catch: Throwable -> L8
        r0.setAccessible(true);     // Catch: Throwable -> L8
    L8:
        A01 = true;
        return false;
    L18:
        if (A00.get(r7) == null) goto L20;
        return true;
    L20:
        return false;
    L14:
        A01 = true;
        return false;
    }
}
