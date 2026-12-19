package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableContainer;
import android.graphics.drawable.InsetDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import androidx.annotation.ColorInt;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static Method a;
    private static boolean b;
    private static Method c;
    private static boolean d;

    /* JADX INFO: renamed from: androidx.core.graphics.drawable.a$a, reason: collision with other inner class name */
    @RequiresApi
    static class C0041a {
        @DoNotInline
        static int a(Drawable r0) {
            return r0.getAlpha();
        }

        @DoNotInline
        static Drawable b(DrawableContainer.DrawableContainerState r0, int r1) {
            return r0.getChild(r1);
        }

        @DoNotInline
        static Drawable c(InsetDrawable r0) {
            return r0.getDrawable();
        }

        @DoNotInline
        static boolean d(Drawable r0) {
            return r0.isAutoMirrored();
        }

        @DoNotInline
        static void e(Drawable r0, boolean r1) {
            r0.setAutoMirrored(r1);
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static void a(Drawable r0, Resources.Theme r1) {
            r0.applyTheme(r1);
        }

        @DoNotInline
        static boolean b(Drawable r0) {
            return r0.canApplyTheme();
        }

        @DoNotInline
        static ColorFilter c(Drawable r0) {
            return r0.getColorFilter();
        }

        @DoNotInline
        static void d(Drawable r0, Resources r1, XmlPullParser r2, AttributeSet r3, Resources.Theme r4) throws XmlPullParserException, IOException {
            r0.inflate(r1, r2, r3, r4);
        }

        @DoNotInline
        static void e(Drawable r0, float r1, float r2) {
            r0.setHotspot(r1, r2);
        }

        @DoNotInline
        static void f(Drawable r0, int r1, int r2, int r3, int r4) {
            r0.setHotspotBounds(r1, r2, r3, r4);
        }

        @DoNotInline
        static void g(Drawable r0, int r1) {
            r0.setTint(r1);
        }

        @DoNotInline
        static void h(Drawable r0, ColorStateList r1) {
            r0.setTintList(r1);
        }

        @DoNotInline
        static void i(Drawable r0, PorterDuff.Mode r1) {
            r0.setTintMode(r1);
        }
    }

    @RequiresApi
    static class c {
        @DoNotInline
        static int a(Drawable r0) {
            return androidx.core.graphics.drawable.c.a(r0);
        }

        @DoNotInline
        static boolean b(Drawable r0, int r1) {
            return androidx.core.graphics.drawable.b.a(r0, r1);
        }
    }

    public static void a(@NonNull Drawable r0, @NonNull Resources.Theme r1) {
        b.a(r0, r1);
    }

    public static boolean b(@NonNull Drawable r0) {
        return b.b(r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c(@NonNull Drawable r3) {
        int r0 = Build.VERSION.SDK_INT;
        r3.clearColorFilter();
        if (r0 < 23) goto L6;
        return;
    L6:
        if ((r3 instanceof InsetDrawable) == false) goto L10;
        Drawable r4 = C0041a.c((InsetDrawable) r3);
    L8:
        c(r4);
        return;
    L10:
        if ((r3 instanceof r) == false) goto L13;
        r4 = ((r) r3).b();
        goto L8
    L13:
        if ((r3 instanceof DrawableContainer) == false) goto L26;
        DrawableContainer.DrawableContainerState r5 = (DrawableContainer.DrawableContainerState) ((DrawableContainer) r3).getConstantState();
        if (r5 == null) goto L27;
        int r1 = 0;
        int r2 = r5.getChildCount();
    L17:
        if (r1 >= r2) goto L29;
        Drawable r6 = C0041a.b(r5, r1);
        if (r6 == null) goto L21;
        c(r6);
    L21:
        r1 = r1 + 1;
        goto L17
    L29:
        return;
    L27:
        return;
    }

    public static int d(@NonNull Drawable r0) {
        return C0041a.a(r0);
    }

    @Nullable
    public static ColorFilter e(@NonNull Drawable r0) {
        return b.c(r0);
    }

    public static int f(@NonNull Drawable r6) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return c.a(r6);
    L7:
        if (d == false) goto L23;
    L14:
        Method r0 = c;
        if (r0 != null) goto L21;
    L20:
        return 0;
    L21:
        return ((Integer) r0.invoke(r6, new Object[0])).intValue();
    L18:
        e = move-exception;
        Log.i("DrawableCompat", "Failed to invoke getLayoutDirection() via reflection", e);
        c = null;
        goto L20
    L23:
        Method r3 = Drawable.class.getDeclaredMethod("getLayoutDirection", new Class[0]);     // Catch: NoSuchMethodException -> L11
        c = r3;     // Catch: NoSuchMethodException -> L11
        r3.setAccessible(true);     // Catch: NoSuchMethodException -> L11
    L13:
        d = true;
    L11:
        e = move-exception;
        Log.i("DrawableCompat", "Failed to retrieve getLayoutDirection() method", e);
        goto L13
    }

    public static void g(@NonNull Drawable r0, @NonNull Resources r1, @NonNull XmlPullParser r2, @NonNull AttributeSet r3, @Nullable Resources.Theme r4) throws XmlPullParserException, IOException {
        b.d(r0, r1, r2, r3, r4);
    }

    public static boolean h(@NonNull Drawable r0) {
        return C0041a.d(r0);
    }

    @Deprecated
    public static void i(@NonNull Drawable r0) {
        r0.jumpToCurrentState();
    }

    public static void j(@NonNull Drawable r0, boolean r1) {
        C0041a.e(r0, r1);
    }

    public static void k(@NonNull Drawable r0, float r1, float r2) {
        b.e(r0, r1, r2);
    }

    public static void l(@NonNull Drawable r0, int r1, int r2, int r3, int r4) {
        b.f(r0, r1, r2, r3, r4);
    }

    public static boolean m(@NonNull Drawable r7, int r8) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return c.b(r7, r8);
    L7:
        if (b == false) goto L22;
    L13:
        Method r0 = a;
        if (r0 != null) goto L20;
    L19:
        return false;
    L20:
        r0.invoke(r7, new Object[]{Integer.valueOf(r8)});     // Catch: Exception -> L17
        return true;
    L17:
        e = move-exception;
        Log.i("DrawableCompat", "Failed to invoke setLayoutDirection(int) via reflection", e);
        a = null;
        goto L19
    L22:
        Method r1 = Drawable.class.getDeclaredMethod("setLayoutDirection", new Class[]{Integer.TYPE});     // Catch: NoSuchMethodException -> L10
        a = r1;     // Catch: NoSuchMethodException -> L10
        r1.setAccessible(true);     // Catch: NoSuchMethodException -> L10
    L12:
        b = true;
    L10:
        e = move-exception;
        Log.i("DrawableCompat", "Failed to retrieve setLayoutDirection(int) method", e);
        goto L12
    }

    public static void n(@NonNull Drawable r0, @ColorInt int r1) {
        b.g(r0, r1);
    }

    public static void o(@NonNull Drawable r0, @Nullable ColorStateList r1) {
        b.h(r0, r1);
    }

    public static void p(@NonNull Drawable r0, @Nullable PorterDuff.Mode r1) {
        b.i(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T extends Drawable> T q(@NonNull Drawable r1) {
        if ((r1 instanceof r) == true) goto L5;
        return r1;
    L5:
        return (T) ((r) r1).b();
    }

    @NonNull
    public static Drawable r(@NonNull Drawable r2) {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        return r2;
    L6:
        if ((r2 instanceof q) == false) goto L8;
        return r2;
    L8:
        return new t(r2);
    }
}
