package org.chromium.base;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.annotation.Nullable;
import dalvik.system.BaseDexClassLoader;
import dalvik.system.PathClassLoader;
import java.lang.reflect.Field;
import java.util.Arrays;
import org.chromium.base.annotations.CalledByNative;

/* JADX INFO: loaded from: classes10.dex */
public final class BundleUtils {
    private static Boolean a;
    private static final Object b = null;
    private static final androidx.collection.h<String, ClassLoader> c = null;

    static {
        b = new Object();
        c = new androidx.collection.h();
    }

    public BundleUtils() {
    }

    public static Context a(Context r7, String r8) {
        if (Build.VERSION.SDK_INT >= 26) goto L48;
        return r7;
    L48:
    L43:
        e = move-exception;
        throw new RuntimeException(e);
    L6:
        if (d(r7) == false) goto L8;
        Context r9 = org.chromium.base.compat.i.a(r7, r8);     // Catch: PackageManager.NameNotFoundException -> L43
    L12:
        ClassLoader r0 = r9.getClassLoader().getParent();     // Catch: PackageManager.NameNotFoundException -> L43
        Context r1 = c.d();     // Catch: PackageManager.NameNotFoundException -> L43
        boolean r3 = true;
        if (g() == true) goto L15;
    L20:
        boolean r2 = false;
    L21:
        androidx.collection.h<String, ClassLoader> r4 = c;     // Catch: PackageManager.NameNotFoundException -> L43
        monitor-enter(r4);     // Catch: PackageManager.NameNotFoundException -> L43
        if (r2 == true) goto L46;
    L27:
        ClassLoader r5 = r4.get(r8);     // Catch: Throwable -> L37
        if (r5 != null) goto L30;
        r4.put(r8, r9.getClassLoader());     // Catch: Throwable -> L37
    L33:
        r3 = r2;
    L34:
        monitor-exit(r4);     // Catch: Throwable -> L37
        org.chromium.base.metrics.a.a("Android.IsolatedSplits.ClassLoaderReplaced." + r8, r3);     // Catch: PackageManager.NameNotFoundException -> L43
        return r9;
    L37:
        th = move-exception;
        throw th;     // Catch: PackageManager.NameNotFoundException -> L43
    L30:
        if (r5.equals(r9.getClassLoader()) == true) goto L33;
        h(r9, r5);     // Catch: Throwable -> L37
        goto L34
    L46:
        if (r4.containsKey(r8) == true) goto L27;
        r4.put(r8, new PathClassLoader(r9.getApplicationInfo().splitSourceDirs[Arrays.binarySearch(org.chromium.base.compat.i.b(r9.getApplicationInfo()), r8)], r1.getClassLoader()));     // Catch: Throwable -> L37
        goto L27
    L15:
        if (r0.equals(BundleUtils.class.getClassLoader()) == true) goto L20;
        if (r1 == null) goto L20;
        if (r0.equals(r1.getClassLoader()) == true) goto L20;
        r2 = true;
        goto L21
    L8:
        Object r6 = c();     // Catch: PackageManager.NameNotFoundException -> L43
        monitor-enter(r6);     // Catch: PackageManager.NameNotFoundException -> L43
        r9 = org.chromium.base.compat.i.a(r7, r8);     // Catch: Throwable -> L40
        monitor-exit(r6);     // Catch: Throwable -> L40
    L40:
        th = move-exception;
        throw th;     // Catch: PackageManager.NameNotFoundException -> L43
    }

    @Nullable
    private static String b(String r3, String r4) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return null;
    L5:
        ApplicationInfo r0 = c.d().getApplicationInfo();
        String[] r2 = org.chromium.base.compat.i.b(r0);
        if (r2 != null) goto L8;
        return null;
    L8:
        int r5 = Arrays.binarySearch(r2, r4);
        if (r5 >= 0) goto L16;
        return null;
    L16:
        return r0.splitSourceDirs[r5] + "!/lib/" + ((String) r0.getClass().getField("primaryCpuAbi").get(r0)) + "/" + System.mapLibraryName(r3);
    L13:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public static Object c() {
        return b;
    }

    private static boolean d(Context r1) {
    L3:
        if ((r1 instanceof ContextWrapper) == false) goto L9;
        if ((r1 instanceof Application) == true) goto L6;
        r1 = ((ContextWrapper) r1).getBaseContext();
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public static boolean e() {
        if (org.chromium.build.a.c == true) goto L7;
        return false;
    L7:
        return a.booleanValue();
    }

    public static boolean f(Context r3, String r4) {
        if (Build.VERSION.SDK_INT >= 26) goto L5;
        return false;
    L5:
        String[] r5 = org.chromium.base.compat.i.b(r3.getApplicationInfo());
        if (r5 != null) goto L8;
        return false;
    L8:
        if (Arrays.asList(r5).contains(r4) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public static boolean g() {
        return org.chromium.build.a.d;
    }

    @Nullable
    @CalledByNative
    public static String getNativeLibraryPath(String r2, String r3) {
        n r0 = n.b();
        String r1 = ((BaseDexClassLoader) BundleUtils.class.getClassLoader()).findLibrary(r2);     // Catch: Throwable -> L17
        if (r1 == null) goto L8;
        if (r0 == null) goto L7;
        r0.close();
    L7:
        return r1;
    L8:
        String r4 = ((BaseDexClassLoader) c.d().getClassLoader()).findLibrary(r2);     // Catch: Throwable -> L17
        if (r4 == null) goto L13;
        if (r0 == null) goto L12;
        r0.close();
    L12:
        return r4;
    L13:
        String r5 = b(r2, r3);     // Catch: Throwable -> L17
        if (r0 == null) goto L16;
        r0.close();
    L16:
        return r5;
    L17:
        th = move-exception;
        if (r0 != null) goto L26;
    L23:
        throw th;
    L26:
        r0.close();     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        th.addSuppressed(th);
        goto L23
    }

    public static void h(Context r2, ClassLoader r3) {
    L3:
        if ((r2 instanceof ContextWrapper) == false) goto L10;
        r2 = ((ContextWrapper) r2).getBaseContext();
        goto L3
    L10:
        Field r0 = r2.getClass().getDeclaredField("mClassLoader");     // Catch: ReflectiveOperationException -> L7
        r0.setAccessible(true);     // Catch: ReflectiveOperationException -> L7
        r0.set(r2, r3);     // Catch: ReflectiveOperationException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeException("Error setting ClassLoader.", e);
    }

    @CalledByNative
    public static boolean isBundleForNative() {
        return e();
    }
}
