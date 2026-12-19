package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
class k extends g0 {
    private static final Class<?> b = null;
    private static final Constructor<?> c = null;
    private static final Method d = null;
    private static final Method e = null;

    static {
        Constructor<?> r0 = null;
        Class<?> r1 = Class.forName("android.graphics.FontFamily");     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Constructor<?> r3 = r1.getConstructor(new Class[0]);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Class<?> r6 = Integer.TYPE;     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r4 = r1.getMethod("addFontWeightStyle", new Class[]{ByteBuffer.class, r6, List.class, r6, Boolean.TYPE});     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r2 = Typeface.class.getMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(r1, 1).getClass()});     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        r0 = r3;
    L9:
        c = r0;
        b = r1;
        d = r4;
        e = r2;
        return;
    L7:
        e = move-exception;
        Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
        r1 = null;
        r2 = null;
        r4 = null;
        goto L9
    }

    k() {
    }

    private static boolean h(Object r3, ByteBuffer r4, int r5, int r6, boolean r7) {
        return ((Boolean) d.invoke(r3, new Object[]{r4, Integer.valueOf(r5), null, Integer.valueOf(r6), Boolean.valueOf(r7)})).booleanValue();
    L5:
        return false;
    }

    private static Typeface i(Object r4) {
        Object r1 = Array.newInstance(b, 1);     // Catch: Throwable -> L5
        Array.set(r1, 0, r4);     // Catch: Throwable -> L5
        return (Typeface) e.invoke(null, new Object[]{r1});
    L5:
        return null;
    }

    public static boolean j() {
        Method r0 = d;
        if (r0 != null) goto L5;
        Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
    L5:
        if (r0 == null) goto L7;
        return true;
    L7:
        return false;
    }

    private static Object k() {
        return c.newInstance(new Object[0]);
    L4:
        return null;
    }

    @Override // androidx.core.graphics.g0
    @Nullable
    public Typeface a(Context r8, FontResourcesParserCompat.c r9, Resources r10, int r11) {
        Object r12 = k();
        if (r12 != null) goto L5;
        return null;
    L5:
        FontResourcesParserCompat.d[] r13 = r9.a();
        int r1 = r13.length;
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L15;
        FontResourcesParserCompat.d r3 = r13[r2];
        ByteBuffer r4 = h0.b(r8, r10, r3.b());
        if (r4 == null) goto L9;
        if (h(r12, r4, r3.c(), r3.e(), r3.f()) == false) goto L12;
        r2 = r2 + 1;
        goto L6
    L12:
        return null;
    L9:
        return null;
    L15:
        return i(r12);
    }

    @Override // androidx.core.graphics.g0
    @Nullable
    public Typeface b(Context r10, @Nullable CancellationSignal r11, @NonNull FontsContractCompat.b[] r12, int r13) {
        Object r0 = k();
        if (r0 != null) goto L5;
        return null;
    L5:
        androidx.collection.h r2 = new androidx.collection.h();
        int r3 = r12.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L16;
        FontsContractCompat.b r5 = r12[r4];
        Uri r6 = r5.d();
        ByteBuffer r7 = (ByteBuffer) r2.get(r6);
        if (r7 != null) goto L10;
        r7 = h0.f(r10, r11, r6);
        r2.put(r6, r7);
    L10:
        if (r7 == null) goto L11;
        if (h(r0, r7, r5.c(), r5.e(), r5.f()) == false) goto L14;
        r4 = r4 + 1;
        goto L6
    L14:
        return null;
    L11:
        return null;
    L16:
        Typeface r14 = i(r0);
        if (r14 != null) goto L20;
        return null;
    L20:
        return Typeface.create(r14, r13);
    }
}
