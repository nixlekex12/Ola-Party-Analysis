package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.widget.CompoundButton;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    private static Field a;
    private static boolean b;

    @RequiresApi
    static class a {
        @DoNotInline
        static ColorStateList a(CompoundButton r0) {
            return r0.getButtonTintList();
        }

        @DoNotInline
        static PorterDuff.Mode b(CompoundButton r0) {
            return r0.getButtonTintMode();
        }

        @DoNotInline
        static void c(CompoundButton r0, ColorStateList r1) {
            r0.setButtonTintList(r1);
        }

        @DoNotInline
        static void d(CompoundButton r0, PorterDuff.Mode r1) {
            r0.setButtonTintMode(r1);
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static Drawable a(CompoundButton r0) {
            return e.a(r0);
        }
    }

    @Nullable
    public static Drawable a(@NonNull CompoundButton r4) {
        if (Build.VERSION.SDK_INT < 23) goto L7;
        return b.a(r4);
    L7:
        if (b == false) goto L23;
    L14:
        Field r0 = a;
        if (r0 != null) goto L21;
    L20:
        return null;
    L21:
        return (Drawable) r0.get(r4);
    L18:
        e = move-exception;
        Log.i("CompoundButtonCompat", "Failed to get button drawable via reflection", e);
        a = null;
        goto L20
    L23:
        Field r2 = CompoundButton.class.getDeclaredField("mButtonDrawable");     // Catch: NoSuchFieldException -> L11
        a = r2;     // Catch: NoSuchFieldException -> L11
        r2.setAccessible(true);     // Catch: NoSuchFieldException -> L11
    L13:
        b = true;
    L11:
        e = move-exception;
        Log.i("CompoundButtonCompat", "Failed to retrieve mButtonDrawable field", e);
        goto L13
    }

    @Nullable
    public static ColorStateList b(@NonNull CompoundButton r0) {
        return a.a(r0);
    }

    public static void c(@NonNull CompoundButton r0, @Nullable ColorStateList r1) {
        a.c(r0, r1);
    }

    public static void d(@NonNull CompoundButton r0, @Nullable PorterDuff.Mode r1) {
        a.d(r0, r1);
    }
}
