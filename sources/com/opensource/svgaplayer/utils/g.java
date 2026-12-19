package com.opensource.svgaplayer.utils;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes4.dex */
public final class g {
    private static final char[] a = null;
    private static final char[] b = null;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Bitmap.Config.values().length];
            a = r0;
            r0[Bitmap.Config.ALPHA_8.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            a[Bitmap.Config.RGB_565.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            a[Bitmap.Config.ARGB_4444.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            a[Bitmap.Config.RGBA_F16.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            a[Bitmap.Config.ARGB_8888.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    static {
        a = "0123456789abcdef".toCharArray();
        b = new char[64];
    }

    public static boolean a(@Nullable Object r0, @Nullable Object r1) {
        if (r0 != null) goto L7;
        if (r1 != null) goto L5;
        return true;
    L5:
        return false;
    L7:
        return r0.equals(r1);
    }

    @NonNull
    public static <T> Queue<T> b(int r1) {
        return new ArrayDeque(r1);
    }

    public static int c(int r0, int r1, @Nullable Bitmap.Config r2) {
        return (r0 * r1) * e(r2);
    }

    public static int d(@NonNull Bitmap r2) {
        if (r2.isRecycled() == false) goto L14;
        String r3 = "Cannot obtain size for recycled Bitmap: " + r2 + "[" + r2.getWidth() + "x" + r2.getHeight() + "] " + r2.getConfig();
        if (com.opensource.svgaplayer.d.l() == true) goto L9;
        com.opensource.svgaplayer.utils.log.d.g("Utils", r3);
        return 0;
    L9:
        throw new IllegalStateException(r3);
    L14:
        return r2.getAllocationByteCount();
    L13:
        return r2.getHeight() * r2.getRowBytes();
    }

    public static int e(@Nullable Bitmap.Config r3) {
        if (r3 != null) goto L4;
        r3 = Bitmap.Config.ARGB_8888;
    L4:
        int r4 = a.a[r3.ordinal()];
        if (r4 == 1) goto L13;
        if (r4 != 2) goto L8;
    L12:
        return 2;
    L8:
        if (r4 == 3) goto L12;
        if (r4 != 4) goto L17;
        return 8;
    L17:
        return 4;
    L13:
        return 1;
    }
}
