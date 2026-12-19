package com.bumptech.glide.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.NinePatch;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hiyo.hgimage.glide.RuntimeContextKt;
import com.huawei.hms.api.ConnectionResult;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    private static final char[] a = null;
    private static final char[] b = null;

    @Nullable
    private static volatile Handler c;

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

    private m() {
    }

    public static void A(Runnable r1) {
        n().removeCallbacks(r1);
    }

    @NonNull
    public static String B(@NonNull byte[] r1) {
        char[] r0 = b;
        monitor-enter(r0);
        String r2 = f(r1, r0);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r2;
    L7:
        th = move-exception;
        throw th;
    }

    public static void a() {
        if (v() == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("You must call this method on a background thread");
    }

    public static void b() {
        if (w() == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("You must call this method on the main thread");
    }

    public static Drawable c(Context r7, Bitmap r8) {
        if (r8 == null) goto L7;
        byte[] r3 = r8.getNinePatchChunk();
        if (NinePatch.isNinePatchChunk(r3) == false) goto L10;
        Resources r1 = r7.getResources();
        k r9 = k.b(r3);
        Objects.requireNonNull(r9);
        return new NinePatchDrawable(r1, r8, r3, r9.a, null);
    L10:
        return new BitmapDrawable(r7.getResources(), r8);
    L7:
        return null;
    }

    public static boolean d(@Nullable Object r1, @Nullable Object r2) {
        if (r1 != null) goto L8;
        if (r2 != null) goto L5;
        return true;
    L5:
        return false;
    L8:
        if ((r1 instanceof com.bumptech.glide.load.model.l) == false) goto L12;
        return ((com.bumptech.glide.load.model.l) r1).a(r2);
    L12:
        return r1.equals(r2);
    }

    public static boolean e(@Nullable Object r0, @Nullable Object r1) {
        if (r0 != null) goto L7;
        if (r1 != null) goto L5;
        return true;
    L5:
        return false;
    L7:
        return r0.equals(r1);
    }

    @NonNull
    private static String f(@NonNull byte[] r5, @NonNull char[] r6) {
        int r0 = 0;
    L4:
        if (r0 >= r5.length) goto L7;
        int r1 = r5[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r2 = r0 * 2;
        char[] r3 = a;
        r6[r2] = r3[r1 >>> 4];
        r6[r2 + 1] = r3[r1 & 15];
        r0 = r0 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    @NonNull
    public static <T> Queue<T> g(int r1) {
        return new ArrayDeque(r1);
    }

    public static Drawable h(Context r1, File r2) {
        Bitmap r3 = RuntimeContextKt.a().d(r2.getAbsolutePath());
        if (r3 != null) goto L5;
        return null;
    L5:
        return c(r1, r3);
    }

    public static Drawable i(Context r1, File r2, BitmapFactory.Options r3) {
        Bitmap r4 = RuntimeContextKt.a().a(r2.getAbsolutePath(), r3);
        if (r4 != null) goto L5;
        return null;
    L5:
        return c(r1, r4);
    }

    public static int j(int r0, int r1, @Nullable Bitmap.Config r2) {
        return (r0 * r1) * l(r2);
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static int k(@NonNull Bitmap r3) {
        if (r3.isRecycled() == true) goto L5;
        return r3.getAllocationByteCount();
    L13:
        return r3.getHeight() * r3.getRowBytes();
    L5:
        if (RuntimeContextKt.g() == true) goto L9;
        return 0;
    L9:
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + r3 + "[" + r3.getWidth() + "x" + r3.getHeight() + "] " + r3.getConfig());
    }

    public static int l(@Nullable Bitmap.Config r3) {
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

    @NonNull
    public static <T> List<T> m(@NonNull Collection<T> r2) {
        ArrayList r0 = new ArrayList(r2.size());
        Iterator<T> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        T r1 = r3.next();
        if (r1 == null) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    private static Handler n() {
        if (c != null) goto L15;
        monitor-enter(m.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new Handler(Looper.getMainLooper());     // Catch: Throwable -> L11
    L9:
        monitor-exit(m.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    public static int o(float r1) {
        return p(r1, 17);
    }

    public static int p(float r0, int r1) {
        return r(Float.floatToIntBits(r0), r1);
    }

    public static int q(int r1) {
        return r(r1, 17);
    }

    public static int r(int r0, int r1) {
        return (r1 * 31) + r0;
    }

    public static int s(@Nullable Object r0, int r1) {
        if (r0 != null) goto L4;
        int r2 = 0;
    L6:
        return r(r2, r1);
    L4:
        r2 = r0.hashCode();
        goto L6
    }

    public static int t(boolean r0, int r1) {
        return r(r0 ? 1 : 0, r1);
    }

    public static boolean u(String r0, int r1) {
        if (r1 != 6) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean v() {
        return !w();
    }

    public static boolean w() {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean x(int r1) {
        if (r1 <= 0) goto L4;
    L7:
        return true;
    L4:
        if (r1 == Integer.MIN_VALUE) goto L7;
        return false;
    }

    public static boolean y(int r0, int r1) {
        if (x(r0) == true) goto L5;
    L7:
        return false;
    L5:
        if (x(r1) == false) goto L7;
        return true;
    }

    public static void z(Runnable r1) {
        n().post(r1);
    }
}
