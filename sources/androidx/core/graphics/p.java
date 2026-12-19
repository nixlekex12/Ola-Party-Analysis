package androidx.core.graphics;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.Typeface$Builder;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
public class p extends j {
    protected final Class<?> g;
    protected final Constructor<?> h;
    protected final Method i;
    protected final Method j;
    protected final Method k;
    protected final Method l;
    protected final Method m;

    public p() {
        Class<?> r0 = null;
        Class<?> r1 = v();     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Constructor<?> r2 = w(r1);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r3 = s(r1);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r4 = t(r1);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r5 = x(r1);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r6 = r(r1);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        Method r7 = u(r1);     // Catch: NoSuchMethodException -> L5 Throwable -> L7
        r0 = r1;
    L9:
        this.g = r0;
        this.h = r2;
        this.i = r3;
        this.j = r4;
        this.k = r5;
        this.l = r6;
        this.m = r7;
        return;
    L7:
        e = move-exception;
        Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e.getClass().getName(), e);
        r7 = null;
        r2 = null;
        r3 = null;
        r4 = null;
        r5 = null;
        r6 = null;
        goto L9
    }

    @Nullable
    private Object l() {
        return this.h.newInstance(new Object[0]);
    L4:
        return null;
    }

    private void m(Object r3) {
        this.l.invoke(r3, new Object[0]);     // Catch: Throwable -> L4
        return;
    }

    private boolean n(Context r4, Object r5, String r6, int r7, int r8, int r9, @Nullable FontVariationAxis[] r10) {
        return ((Boolean) this.i.invoke(r5, new Object[]{r4.getAssets(), r6, 0, Boolean.FALSE, Integer.valueOf(r7), Integer.valueOf(r8), Integer.valueOf(r9), r10})).booleanValue();
    L5:
        return false;
    }

    private boolean o(Object r4, ByteBuffer r5, int r6, int r7, int r8) {
        return ((Boolean) this.j.invoke(r4, new Object[]{r5, Integer.valueOf(r6), null, Integer.valueOf(r7), Integer.valueOf(r8)})).booleanValue();
    L5:
        return false;
    }

    private boolean p(Object r4) {
        return ((Boolean) this.k.invoke(r4, new Object[0])).booleanValue();
    L5:
        return false;
    }

    private boolean q() {
        if (this.i != null) goto L6;
        Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
    L6:
        if (this.i == null) goto L8;
        return true;
    L8:
        return false;
    }

    @Override // androidx.core.graphics.j, androidx.core.graphics.g0
    @Nullable
    public Typeface a(Context r11, FontResourcesParserCompat.c r12, Resources r13, int r14) {
        if (q() == false) goto L5;
        Object r15 = l();
        if (r15 != null) goto L9;
        return null;
    L9:
        FontResourcesParserCompat.d[] r16 = r12.a();
        int r8 = r16.length;
        int r9 = 0;
    L10:
        if (r9 >= r8) goto L17;
        FontResourcesParserCompat.d r0 = r16[r9];
        String r3 = r0.a();
        int r4 = r0.c();
        int r5 = r0.e();
        boolean r6 = r0.f();
        FontVariationAxis[] r7 = o.a(r0.d());
        if (n(r11, r15, r3, r4, r5, r6 ? 1 : 0, r7) == false) goto L13;
        r9 = r9 + 1;
        goto L10
    L13:
        m(r15);
        return null;
    L17:
        if (p(r15) == true) goto L20;
        return null;
    L20:
        return i(r15);
    L5:
        return super.a(r11, r12, r13, r14);
    }

    @Override // androidx.core.graphics.j, androidx.core.graphics.g0
    @Nullable
    public Typeface b(Context r11, @Nullable CancellationSignal r12, @NonNull FontsContractCompat.b[] r13, int r14) {
        if (r13.length >= 1) goto L6;
        return null;
    L6:
        if (q() == true) goto L23;
        FontsContractCompat.b r15 = g(r13, r14);
        ContentResolver r16 = r11.getContentResolver();
        ParcelFileDescriptor r17 = r16.openFileDescriptor(r15.d(), "r", r12);     // Catch: IOException -> L22
        if (r17 != null) goto L48;
        if (r17 == null) goto L12;
        r17.close();     // Catch: IOException -> L22
    L12:
        return null;
    L48:
        Typeface r18 = n.a(m.a(l.a(new Typeface$Builder(r17.getFileDescriptor()), r15.e()), r15.f()));     // Catch: Throwable -> L16
        r17.close();     // Catch: IOException -> L22
        return r18;
    L16:
        th = move-exception;
        r17.close();     // Catch: Throwable -> L19
    L21:
        throw th;     // Catch: IOException -> L22
    L19:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L22
    L22:
        return null;
    L23:
        Map<Uri, ByteBuffer> r19 = h0.h(r11, r13, r12);
        Object r110 = l();
        if (r110 != null) goto L26;
        return null;
    L26:
        int r0 = r13.length;
        boolean r3 = false;
        int r9 = 0;
    L27:
        if (r9 >= r0) goto L37;
        FontsContractCompat.b r4 = r13[r9];
        ByteBuffer r5 = r19.get(r4.d());
        if (r5 == null) goto L36;
        if (o(r110, r5, r4.c(), r4.e(), r4.f() ? 1 : 0) == false) goto L33;
        r3 = true;
        goto L36
    L33:
        m(r110);
        return null;
    L36:
        r9 = r9 + 1;
        goto L27
    L37:
        if (r3 == true) goto L41;
        m(r110);
        return null;
    L41:
        if (p(r110) == true) goto L43;
        return null;
    L43:
        Typeface r111 = i(r110);
        if (r111 != null) goto L47;
        return null;
    L47:
        return Typeface.create(r111, r14);
    }

    @Override // androidx.core.graphics.g0
    @Nullable
    public Typeface d(Context r9, Resources r10, int r11, String r12, int r13) {
        if (q() == false) goto L5;
        Object r14 = l();
        if (r14 != null) goto L10;
        return null;
    L10:
        if (n(r9, r14, r12, 0, -1, -1, null) == true) goto L14;
        m(r14);
        return null;
    L14:
        if (p(r14) == true) goto L17;
        return null;
    L17:
        return i(r14);
    L5:
        return super.d(r9, r10, r11, r12, r13);
    }

    @Nullable
    protected Typeface i(Object r6) {
        Object r1 = Array.newInstance(this.g, 1);     // Catch: Throwable -> L5
        Array.set(r1, 0, r6);     // Catch: Throwable -> L5
        return (Typeface) this.m.invoke(null, new Object[]{r1, -1, -1});
    L5:
        return null;
    }

    protected Method r(Class<?> r3) throws NoSuchMethodException {
        return r3.getMethod("abortCreation", new Class[0]);
    }

    protected Method s(Class<?> r5) throws NoSuchMethodException {
        Class<?> r1 = Integer.TYPE;
        return r5.getMethod("addFontFromAssetManager", new Class[]{AssetManager.class, String.class, r1, Boolean.TYPE, r1, r1, r1, FontVariationAxis[].class});
    }

    protected Method t(Class<?> r5) throws NoSuchMethodException {
        Class<?> r1 = Integer.TYPE;
        return r5.getMethod("addFontFromBuffer", new Class[]{ByteBuffer.class, r1, FontVariationAxis[].class, r1, r1});
    }

    protected Method u(Class<?> r5) throws NoSuchMethodException {
        Class r6 = Integer.TYPE;
        Method r7 = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", new Class[]{Array.newInstance(r5, 1).getClass(), r6, r6});
        r7.setAccessible(true);
        return r7;
    }

    protected Class<?> v() throws ClassNotFoundException {
        return Class.forName("android.graphics.FontFamily");
    }

    protected Constructor<?> w(Class<?> r2) throws NoSuchMethodException {
        return r2.getConstructor(new Class[0]);
    }

    protected Method x(Class<?> r3) throws NoSuchMethodException {
        return r3.getMethod("freeze", new Class[0]);
    }
}
