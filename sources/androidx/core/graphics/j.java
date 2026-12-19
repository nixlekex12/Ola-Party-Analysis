package androidx.core.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
class j extends g0 {
    private static Class<?> b;
    private static Constructor<?> c;
    private static Method d;
    private static Method e;
    private static boolean f;

    static {
    }

    j() {
    }

    private static boolean h(Object r3, String r4, int r5, boolean r6) {
        k();
        return ((Boolean) d.invoke(r3, new Object[]{r4, Integer.valueOf(r5), Boolean.valueOf(r6)})).booleanValue();
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private static Typeface i(Object r4) {
        k();
        Object r0 = Array.newInstance(b, 1);     // Catch: Throwable -> L5 IllegalAccessException -> L7
        Array.set(r0, 0, r4);     // Catch: Throwable -> L5 IllegalAccessException -> L7
        return (Typeface) e.invoke(null, new Object[]{r0});
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    private File j(@NonNull ParcelFileDescriptor r4) {
        String r5 = Os.readlink("/proc/self/fd/" + r4.getFd());     // Catch: ErrnoException -> L8
        if (OsConstants.S_ISREG(Os.stat(r5).st_mode) == false) goto L7;
        return new File(r5);
    L7:
        return null;
    }

    private static void k() {
        if (f == false) goto L5;
        return;
    L5:
        f = true;
        Constructor<?> r1 = null;
        Class<?> r2 = Class.forName("android.graphics.FontFamily");     // Catch: NoSuchMethodException -> L8 Throwable -> L10
        Constructor<?> r4 = r2.getConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L8 Throwable -> L10
        Method r5 = r2.getMethod("addFontWeightStyle", new Class[]{String.class, Integer.TYPE, Boolean.TYPE});     // Catch: NoSuchMethodException -> L8 Throwable -> L10
        Method r0 = Typeface.class.getMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(r2, 1).getClass()});     // Catch: NoSuchMethodException -> L8 Throwable -> L10
        r1 = r4;
    L12:
        c = r1;
        b = r2;
        d = r5;
        e = r0;
        return;
    L10:
        e = move-exception;
        Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
        r0 = null;
        r2 = null;
        r5 = null;
        goto L12
    }

    private static Object l() {
        k();
        return c.newInstance(new Object[0]);
    L5:
        e = move-exception;
        throw new RuntimeException(e);
    }

    @Override // androidx.core.graphics.g0
    public Typeface a(Context r8, FontResourcesParserCompat.c r9, Resources r10, int r11) {
        Object r12 = l();
        FontResourcesParserCompat.d[] r13 = r9.a();
        int r0 = r13.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L22;
        FontResourcesParserCompat.d r2 = r13[r1];
        File r3 = h0.e(r8);
        if (r3 == null) goto L6;
    L19:
        r3.delete();
        return null;
    L16:
        th = move-exception;
        r3.delete();
        throw th;
    L8:
        if (h0.c(r3, r10, r2.b()) == false) goto L9;
        boolean r4 = h(r12, r3.getPath(), r2.e(), r2.f());     // Catch: Throwable -> L16 RuntimeException -> L19
        r3.delete();
        if (r4 == false) goto L14;
        r1 = r1 + 1;
        goto L3
    L14:
        return null;
    L9:
        r3.delete();
        return null;
    L6:
        return null;
    L22:
        return i(r12);
    }

    @Override // androidx.core.graphics.g0
    public Typeface b(Context r4, CancellationSignal r5, @NonNull FontsContractCompat.b[] r6, int r7) {
        if (r6.length >= 1) goto L5;
        return null;
    L5:
        FontsContractCompat.b r8 = g(r6, r7);
        ContentResolver r9 = r4.getContentResolver();
        ParcelFileDescriptor r10 = r9.openFileDescriptor(r8.d(), "r", r5);     // Catch: IOException -> L36
        if (r10 != null) goto L37;
        if (r10 == null) goto L10;
        r10.close();     // Catch: IOException -> L36
    L10:
        return null;
    L37:
        File r11 = j(r10);     // Catch: Throwable -> L30
        if (r11 != null) goto L14;
    L19:
        FileInputStream r12 = new FileInputStream(r10.getFileDescriptor());     // Catch: Throwable -> L30
        Typeface r13 = super.c(r4, r12);     // Catch: Throwable -> L24
        r12.close();     // Catch: Throwable -> L30
        r10.close();     // Catch: IOException -> L36
        return r13;
    L24:
        th = move-exception;
        r12.close();     // Catch: Throwable -> L27
    L29:
        throw th;     // Catch: Throwable -> L30
    L27:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L30
        goto L29
    L14:
        if (r11.canRead() == false) goto L19;
        Typeface r14 = Typeface.createFromFile(r11);     // Catch: Throwable -> L30
        r10.close();     // Catch: IOException -> L36
        return r14;
    L30:
        th = move-exception;
        r10.close();     // Catch: Throwable -> L33
    L35:
        throw th;     // Catch: IOException -> L36
    L33:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L36
    L36:
        return null;
    }
}
