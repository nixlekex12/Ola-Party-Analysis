package androidx.core.content.res;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DoNotInline;
import androidx.annotation.DrawableRes;
import androidx.annotation.FontRes;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class g {
    private static final ThreadLocal<TypedValue> a = null;

    @GuardedBy
    private static final WeakHashMap<d, SparseArray<c>> b = null;
    private static final Object c = null;

    @RequiresApi
    static class a {
        @DoNotInline
        static Drawable a(Resources r0, int r1, Resources.Theme r2) {
            return r0.getDrawable(r1, r2);
        }

        @DoNotInline
        static Drawable b(Resources r0, int r1, int r2, Resources.Theme r3) {
            return r0.getDrawableForDensity(r1, r2, r3);
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static int a(Resources r0, int r1, Resources.Theme r2) {
            return h.a(r0, r1, r2);
        }

        @NonNull
        @DoNotInline
        static ColorStateList b(@NonNull Resources r0, @ColorRes int r1, @Nullable Resources.Theme r2) {
            return i.a(r0, r1, r2);
        }
    }

    private static class c {
        final ColorStateList a;
        final Configuration b;
        final int c;

        c(@NonNull ColorStateList r1, @NonNull Configuration r2, @Nullable Resources.Theme r3) {
            this.a = r1;
            this.b = r2;
            if (r3 != null) goto L5;
            int r4 = 0;
        L6:
            this.c = r4;
            return;
        L5:
            r4 = r3.hashCode();
            goto L6
        }
    }

    private static final class d {
        final Resources a;
        final Resources.Theme b;

        d(@NonNull Resources r1, @Nullable Resources.Theme r2) {
            this.a = r1;
            this.b = r2;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L17:
            return false;
        L8:
            if (d.class != r5.getClass()) goto L17;
            d r6 = (d) r5;
            if (this.a.equals(r6.a) == true) goto L13;
        L15:
            return false;
        L13:
            if (androidx.core.util.c.a(this.b, r6.b) == false) goto L15;
            return true;
        }

        public int hashCode() {
            return androidx.core.util.c.b(new Object[]{this.a, this.b});
        }
    }

    public static abstract class e {
        public e() {
        }

        public static /* synthetic */ void a(e r0, int r1) {
            r0.lambda$callbackFailAsync$1(r1);
        }

        public static /* synthetic */ void b(e r0, Typeface r1) {
            r0.lambda$callbackSuccessAsync$0(r1);
        }

        @NonNull
        @RestrictTo
        public static Handler getHandler(@Nullable Handler r1) {
            if (r1 == null) goto L4;
            return r1;
        L4:
            return new Handler(Looper.getMainLooper());
        }

        private /* synthetic */ void lambda$callbackFailAsync$1(int r1) {
            onFontRetrievalFailed(r1);
        }

        private /* synthetic */ void lambda$callbackSuccessAsync$0(Typeface r1) {
            onFontRetrieved(r1);
        }

        @RestrictTo
        public final void callbackFailAsync(final int r2, @Nullable Handler r3) {
            getHandler(r3).post(new k(this, r2));
        }

        @RestrictTo
        public final void callbackSuccessAsync(@NonNull final Typeface r2, @Nullable Handler r3) {
            getHandler(r3).post(new j(this, r2));
        }

        public abstract void onFontRetrievalFailed(int r1);

        public abstract void onFontRetrieved(@NonNull Typeface r1);
    }

    public static final class f {

        @RequiresApi
        static class a {
            private static final Object a = null;
            private static Method b;
            private static boolean c;

            static {
                a = new Object();
            }

            @SuppressLint({"BanUncheckedReflection"})
            static void a(@NonNull Resources.Theme r6) {
                Object r0 = a;
                monitor-enter(r0);
            L23:
                th = move-exception;
                throw th;
            L6:
                if (c == false) goto L26;
            L13:
                Method r1 = b;     // Catch: Throwable -> L23
                if (r1 != null) goto L30;
            L21:
                monitor-exit(r0);     // Catch: Throwable -> L23
                return;
            L30:
                r1.invoke(r6, new Object[0]);     // Catch: InvocationTargetException -> L17 Throwable -> L19 Throwable -> L23
            L19:
                e = move-exception;
                Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e);     // Catch: Throwable -> L23
                b = null;     // Catch: Throwable -> L23
                goto L21
            L26:
                Method r3 = Resources.Theme.class.getDeclaredMethod("rebase", new Class[0]);     // Catch: NoSuchMethodException -> L10 Throwable -> L23
                b = r3;     // Catch: NoSuchMethodException -> L10 Throwable -> L23
                r3.setAccessible(true);     // Catch: NoSuchMethodException -> L10 Throwable -> L23
            L12:
                c = true;     // Catch: Throwable -> L23
                goto L13
            L10:
                e = move-exception;
                Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e);     // Catch: Throwable -> L23
                goto L12
            }
        }

        @RequiresApi
        static class b {
            @DoNotInline
            static void a(@NonNull Resources.Theme r0) {
                l.a(r0);
            }
        }

        public static void a(@NonNull Resources.Theme r2) {
            int r0 = Build.VERSION.SDK_INT;
            if (r0 < 29) goto L6;
            b.a(r2);
            return;
        L6:
            if (r0 < 23) goto L10;
            a.a(r2);
            return;
        }
    }

    static {
        a = new ThreadLocal();
        b = new WeakHashMap(0);
        c = new Object();
    }

    private static void a(@NonNull d r3, @ColorRes int r4, @NonNull ColorStateList r5, @Nullable Resources.Theme r6) {
        Object r0 = c;
        monitor-enter(r0);
        WeakHashMap<d, SparseArray<c>> r1 = b;     // Catch: Throwable -> L10
        SparseArray<c> r2 = r1.get(r3);     // Catch: Throwable -> L10
        if (r2 != null) goto L7;
        r2 = new SparseArray();     // Catch: Throwable -> L10
        r1.put(r3, r2);     // Catch: Throwable -> L10
    L7:
        r2.append(r4, new c(r5, r3.a.getConfiguration(), r6));     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    @Nullable
    private static ColorStateList b(@NonNull d r5, @ColorRes int r6) {
        Object r0 = c;
        monitor-enter(r0);
        SparseArray<c> r1 = b.get(r5);     // Catch: Throwable -> L26
        if (r1 != null) goto L7;
    L23:
        monitor-exit(r0);     // Catch: Throwable -> L26
        return null;
    L7:
        if (r1.size() <= 0) goto L23;
        c r2 = r1.get(r6);     // Catch: Throwable -> L26
        if (r2 == null) goto L23;
        if (r2.b.equals(r5.a.getConfiguration()) == false) goto L22;
        Resources.Theme r7 = r5.b;     // Catch: Throwable -> L26
        if (r7 == null) goto L15;
    L16:
        if (r7 == null) goto L22;
        if (r2.c != r7.hashCode()) goto L22;
    L19:
        ColorStateList r8 = r2.a;     // Catch: Throwable -> L26
        monitor-exit(r0);     // Catch: Throwable -> L26
        return r8;
    L15:
        if (r2.c == 0) goto L19;
    L22:
        r1.remove(r6);     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;
    }

    @ColorInt
    public static int c(@NonNull Resources r2, @ColorRes int r3, @Nullable Resources.Theme r4) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return b.a(r2, r3, r4);
    L7:
        return r2.getColor(r3);
    }

    @Nullable
    public static ColorStateList d(@NonNull Resources r2, @ColorRes int r3, @Nullable Resources.Theme r4) throws Resources.NotFoundException {
        d r0 = new d(r2, r4);
        ColorStateList r1 = b(r0, r3);
        if (r1 == null) goto L5;
        return r1;
    L5:
        ColorStateList r5 = k(r2, r3, r4);
        if (r5 == null) goto L10;
        a(r0, r3, r5, r4);
        return r5;
    L10:
        if (Build.VERSION.SDK_INT < 23) goto L14;
        return b.b(r2, r3, r4);
    L14:
        return r2.getColorStateList(r3);
    }

    @Nullable
    public static Drawable e(@NonNull Resources r0, @DrawableRes int r1, @Nullable Resources.Theme r2) throws Resources.NotFoundException {
        return a.a(r0, r1, r2);
    }

    @Nullable
    public static Drawable f(@NonNull Resources r0, @DrawableRes int r1, int r2, @Nullable Resources.Theme r3) throws Resources.NotFoundException {
        return a.b(r0, r1, r2, r3);
    }

    @Nullable
    public static Typeface g(@NonNull Context r8, @FontRes int r9) throws Resources.NotFoundException {
        if (r8.isRestricted() == false) goto L7;
        return null;
    L7:
        return m(r8, r9, new TypedValue(), 0, null, null, false, false);
    }

    @Nullable
    @RestrictTo
    public static Typeface h(@NonNull Context r8, @FontRes int r9, @NonNull TypedValue r10, int r11, @Nullable e r12) throws Resources.NotFoundException {
        if (r8.isRestricted() == false) goto L7;
        return null;
    L7:
        return m(r8, r9, r10, r11, r12, null, true, false);
    }

    public static void i(@NonNull Context r8, @FontRes int r9, @NonNull e r10, @Nullable Handler r11) throws Resources.NotFoundException {
        androidx.core.util.h.g(r10);
        if (r8.isRestricted() == false) goto L6;
        r10.callbackFailAsync(-4, r11);
        return;
    L6:
        m(r8, r9, new TypedValue(), 0, r10, r11, false, false);
    }

    @NonNull
    private static TypedValue j() {
        ThreadLocal<TypedValue> r0 = a;
        TypedValue r1 = r0.get();
        if (r1 != null) goto L6;
        TypedValue r2 = new TypedValue();
        r0.set(r2);
        return r2;
    L6:
        return r1;
    }

    @Nullable
    private static ColorStateList k(Resources r2, int r3, @Nullable Resources.Theme r4) {
        if (l(r2, r3) == false) goto L11;
        return null;
    L11:
        return androidx.core.content.res.c.a(r2, r2.getXml(r3), r4);
    L8:
        e = move-exception;
        Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e);
        return null;
    }

    private static boolean l(@NonNull Resources r2, @ColorRes int r3) {
        TypedValue r0 = j();
        r2.getValue(r3, r0, true);
        int r4 = r0.type;
        if (r4 >= 28) goto L5;
    L7:
        return false;
    L5:
        if (r4 > 31) goto L7;
        return true;
    }

    private static Typeface m(@NonNull Context r10, int r11, @NonNull TypedValue r12, int r13, @Nullable e r14, @Nullable Handler r15, boolean r16, boolean r17) {
        Resources r1 = r10.getResources();
        r1.getValue(r11, r12, true);
        Typeface r0 = n(r10, r1, r12, r11, r13, r14, r15, r16, r17);
        if (r0 != null) goto L9;
        if (r14 != null) goto L9;
        if (r17 == true) goto L9;
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(r11) + " could not be retrieved.");
    L9:
        return r0;
    }

    private static Typeface n(@NonNull Context r17, Resources r18, @NonNull TypedValue r19, int r20, int r21, @Nullable e r22, @Nullable Handler r23, boolean r24, boolean r25) {
        CharSequence r2 = r19.string;
        if (r2 == null) goto L41;
        String r14 = r2.toString();
        if (r14.startsWith("res/") == true) goto L9;
        if (r22 == null) goto L8;
        r22.callbackFailAsync(-3, r23);
    L8:
        return null;
    L9:
        Typeface r3 = androidx.core.graphics.i.f(r18, r20, r14, r19.assetCookie, r21);
        if (r3 == null) goto L14;
        if (r22 == null) goto L13;
        r22.callbackSuccessAsync(r3, r23);
    L13:
        return r3;
    L14:
        if (r25 == false) goto L42;
        return null;
    L42:
    L32:
        e = e;
        StringBuilder r1 = new StringBuilder();
        String r4 = "Failed to read xml resource ";
    L36:
        r1.append(r4);
        r1.append(r14);
        Log.e("ResourcesCompat", r1.toString(), e);
        if (r22 == null) goto L39;
        r22.callbackFailAsync(-3, r23);
    L39:
        return null;
    L34:
        e = e;
        r1 = new StringBuilder();
        r4 = "Failed to parse xml resource ";
        goto L36
    L17:
        if (r14.toLowerCase().endsWith(".xml") == false) goto L26;
        FontResourcesParserCompat.b r5 = FontResourcesParserCompat.b(r18.getXml(r20), r18);     // Catch: IOException -> L32 XmlPullParserException -> L34
        if (r5 != null) goto L25;
        Log.e("ResourcesCompat", "Failed to find font-family tag");     // Catch: IOException -> L32 XmlPullParserException -> L34
        if (r22 == null) goto L23;
        r22.callbackFailAsync(-3, r23);     // Catch: IOException -> L32 XmlPullParserException -> L34
    L23:
        return null;
    L25:
        return androidx.core.graphics.i.c(r17, r5, r18, r20, r14, r19.assetCookie, r21, r22, r23, r24);
    L26:
        Typeface r0 = androidx.core.graphics.i.d(r17, r18, r20, r14, r19.assetCookie, r21);     // Catch: IOException -> L32 XmlPullParserException -> L34
        if (r22 == null) goto L31;
        if (r0 == null) goto L30;
        r22.callbackSuccessAsync(r0, r23);     // Catch: IOException -> L32 XmlPullParserException -> L34
        goto L31
    L30:
        r22.callbackFailAsync(-3, r23);     // Catch: IOException -> L32 XmlPullParserException -> L34
    L31:
        return r0;
    L41:
        throw new Resources.NotFoundException("Resource \"" + r18.getResourceName(r20) + "\" (" + Integer.toHexString(r20) + ") is not a Font: " + r19);
    }
}
