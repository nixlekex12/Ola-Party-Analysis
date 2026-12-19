package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes.dex */
public final class l0 {

    @RequiresApi
    static class a {
        @DoNotInline
        static int a(MenuItem r0) {
            return k0.a(r0);
        }

        @DoNotInline
        static CharSequence b(MenuItem r0) {
            return d0.a(r0);
        }

        @DoNotInline
        static ColorStateList c(MenuItem r0) {
            return b0.a(r0);
        }

        @DoNotInline
        static PorterDuff.Mode d(MenuItem r0) {
            return f0.a(r0);
        }

        @DoNotInline
        static int e(MenuItem r0) {
            return g0.a(r0);
        }

        @DoNotInline
        static CharSequence f(MenuItem r0) {
            return i0.a(r0);
        }

        @DoNotInline
        static MenuItem g(MenuItem r0, char r1, int r2) {
            return a0.a(r0, r1, r2);
        }

        @DoNotInline
        static MenuItem h(MenuItem r0, CharSequence r1) {
            return c0.a(r0, r1);
        }

        @DoNotInline
        static MenuItem i(MenuItem r0, ColorStateList r1) {
            return z.a(r0, r1);
        }

        @DoNotInline
        static MenuItem j(MenuItem r0, PorterDuff.Mode r1) {
            return h0.a(r0, r1);
        }

        @DoNotInline
        static MenuItem k(MenuItem r0, char r1, int r2) {
            return y.a(r0, r1, r2);
        }

        @DoNotInline
        static MenuItem l(MenuItem r0, char r1, char r2, int r3, int r4) {
            return e0.a(r0, r1, r2, r3, r4);
        }

        @DoNotInline
        static MenuItem m(MenuItem r0, CharSequence r1) {
            return j0.a(r0, r1);
        }
    }

    @Nullable
    public static MenuItem a(@NonNull MenuItem r1, @Nullable b r2) {
        if ((r1 instanceof androidx.core.internal.view.b) == true) goto L5;
        Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
        return r1;
    L5:
        return ((androidx.core.internal.view.b) r1).b(r2);
    }

    public static void b(@NonNull MenuItem r2, char r3, int r4) {
        if ((r2 instanceof androidx.core.internal.view.b) == false) goto L6;
        ((androidx.core.internal.view.b) r2).setAlphabeticShortcut(r3, r4);
        return;
    L6:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        a.g(r2, r3, r4);
        return;
    }

    public static void c(@NonNull MenuItem r2, @Nullable CharSequence r3) {
        if ((r2 instanceof androidx.core.internal.view.b) == false) goto L6;
        ((androidx.core.internal.view.b) r2).setContentDescription(r3);
        return;
    L6:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        a.h(r2, r3);
        return;
    }

    public static void d(@NonNull MenuItem r2, @Nullable ColorStateList r3) {
        if ((r2 instanceof androidx.core.internal.view.b) == false) goto L6;
        ((androidx.core.internal.view.b) r2).setIconTintList(r3);
        return;
    L6:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        a.i(r2, r3);
        return;
    }

    public static void e(@NonNull MenuItem r2, @Nullable PorterDuff.Mode r3) {
        if ((r2 instanceof androidx.core.internal.view.b) == false) goto L6;
        ((androidx.core.internal.view.b) r2).setIconTintMode(r3);
        return;
    L6:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        a.j(r2, r3);
        return;
    }

    public static void f(@NonNull MenuItem r2, char r3, int r4) {
        if ((r2 instanceof androidx.core.internal.view.b) == false) goto L6;
        ((androidx.core.internal.view.b) r2).setNumericShortcut(r3, r4);
        return;
    L6:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        a.k(r2, r3, r4);
        return;
    }

    public static void g(@NonNull MenuItem r2, @Nullable CharSequence r3) {
        if ((r2 instanceof androidx.core.internal.view.b) == false) goto L6;
        ((androidx.core.internal.view.b) r2).setTooltipText(r3);
        return;
    L6:
        if (Build.VERSION.SDK_INT < 26) goto L10;
        a.m(r2, r3);
        return;
    }
}
