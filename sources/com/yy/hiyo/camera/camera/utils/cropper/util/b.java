package com.yy.hiyo.camera.camera.utils.cropper.util;

import android.content.Context;
import android.util.Pair;
import android.util.TypedValue;
import com.yy.hiyo.camera.camera.utils.cropper.cropwindow.CropOverlayView;
import com.yy.hiyo.camera.camera.utils.cropper.cropwindow.handle.Handle;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Handle.values().length];
            a = r0;
            r0[Handle.TOP_LEFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L24:
            a[Handle.TOP_RIGHT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L28:
            a[Handle.BOTTOM_LEFT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L38:
            a[Handle.BOTTOM_RIGHT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L26:
            a[Handle.LEFT.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L30:
            a[Handle.TOP.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L32:
            a[Handle.RIGHT.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L34:
            a[Handle.BOTTOM.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L22:
            a[Handle.CENTER.ordinal()] = 9;     // Catch: NoSuchFieldError -> L21
            return;
        }
    }

    private static boolean a() {
        return !CropOverlayView.l();
    }

    public static Pair<Float, Float> b(Handle r1, float r2, float r3, float r4, float r5, float r6, float r7) {
        if (r1 != null) goto L5;
        return null;
    L5:
        float r0 = 0.0f;
        switch(a.a[r1.ordinal()]) {
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L14;
            case 4: goto L13;
            case 5: goto L12;
            case 6: goto L11;
            case 7: goto L10;
            case 8: goto L9;
            case 9: goto L8;
            default: goto L7;
        };
    L7:
        float r8 = 0.0f;
    L20:
        return new Pair(Float.valueOf(r0), Float.valueOf(r8));
    L8:
        r6 = (r6 + r4) / 2.0f;
        r5 = (r5 + r7) / 2.0f;
        goto L16
    L9:
        r8 = r7 - r3;
        goto L20
    L10:
        r0 = r6 - r2;
        goto L7
    L11:
        r8 = r5 - r3;
        goto L20
    L12:
        r0 = r4 - r2;
        goto L7
    L13:
        r0 = r6 - r2;
    L15:
        r8 = r7 - r3;
        goto L20
    L14:
        r0 = r4 - r2;
    L16:
        r0 = r6 - r2;
    L18:
        r8 = r5 - r3;
        goto L20
    L17:
        r0 = r4 - r2;
        goto L18
    }

    public static Handle c(float r6, float r7, float r8, float r9, float r10, float r11, float r12) {
        if (f(r6, r7, r8, r9, r12) == false) goto L6;
        return Handle.TOP_LEFT;
    L6:
        if (f(r6, r7, r10, r9, r12) == false) goto L9;
        return Handle.TOP_RIGHT;
    L9:
        if (f(r6, r7, r8, r11, r12) == false) goto L12;
        return Handle.BOTTOM_LEFT;
    L12:
        if (f(r6, r7, r10, r11, r12) == false) goto L15;
        return Handle.BOTTOM_RIGHT;
    L15:
        if (e(r6, r7, r8, r9, r10, r11) == false) goto L20;
        if (a() == false) goto L20;
    L42:
        return Handle.CENTER;
    L20:
        if (g(r6, r7, r8, r10, r9, r12) == false) goto L23;
        return Handle.TOP;
    L23:
        if (g(r6, r7, r8, r10, r11, r12) == false) goto L26;
        return Handle.BOTTOM;
    L26:
        if (h(r6, r7, r8, r9, r11, r12) == false) goto L29;
        return Handle.LEFT;
    L29:
        if (h(r6, r7, r10, r9, r11, r12) == false) goto L32;
        return Handle.RIGHT;
    L32:
        if (e(r6, r7, r8, r9, r10, r11) == true) goto L34;
    L36:
        return null;
    L34:
        if (a() == true) goto L36;
        goto L36
    }

    public static float d(Context r2) {
        return TypedValue.applyDimension(1, 24.0f, r2.getResources().getDisplayMetrics());
    }

    private static boolean e(float r0, float r1, float r2, float r3, float r4, float r5) {
        if (r0 > r2) goto L5;
        return false;
    L5:
        if (r0 < r4) goto L7;
        return false;
    L7:
        if (r1 > r3) goto L9;
        return false;
    L9:
        if (r1 >= r5) goto L16;
        return true;
    L16:
        return false;
    }

    private static boolean f(float r0, float r1, float r2, float r3, float r4) {
        if (Math.abs(r0 - r2) <= r4) goto L5;
        return false;
    L5:
        if (Math.abs(r1 - r3) > r4) goto L10;
        return true;
    L10:
        return false;
    }

    private static boolean g(float r0, float r1, float r2, float r3, float r4, float r5) {
        if (r0 > r2) goto L5;
        return false;
    L5:
        if (r0 < r3) goto L7;
        return false;
    L7:
        if (Math.abs(r1 - r4) > r5) goto L13;
        return true;
    L13:
        return false;
    }

    private static boolean h(float r0, float r1, float r2, float r3, float r4, float r5) {
        if (Math.abs(r0 - r2) <= r5) goto L5;
        return false;
    L5:
        if (r1 > r3) goto L7;
        return false;
    L7:
        if (r1 >= r4) goto L13;
        return true;
    L13:
        return false;
    }
}
