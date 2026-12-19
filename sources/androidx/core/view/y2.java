package androidx.core.view;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.Log;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class y2 {
    private static Method a;

    @RequiresApi
    static class a {
        @DoNotInline
        static float a(ViewConfiguration r0) {
            return x2.a(r0);
        }

        @DoNotInline
        static float b(ViewConfiguration r0) {
            return w2.a(r0);
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static int a(ViewConfiguration r0) {
            return a3.a(r0);
        }

        @DoNotInline
        static boolean b(ViewConfiguration r0) {
            return z2.a(r0);
        }
    }

    static {
        if (Build.VERSION.SDK_INT != 25) goto L10;
        a = ViewConfiguration.class.getDeclaredMethod("getScaledScrollFactor", new Class[0]);     // Catch: Exception -> L6
        return;
    L6:
        Log.i("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
        return;
    }

    private static float a(ViewConfiguration r3, Context r4) {
        if (Build.VERSION.SDK_INT < 25) goto L11;
        Method r0 = a;
        if (r0 == null) goto L11;
        return ((Integer) r0.invoke(r3, new Object[0])).intValue();
    L10:
        Log.i("ViewConfigCompat", "Could not find method getScaledScrollFactor() on ViewConfiguration");
    L11:
        TypedValue r5 = new TypedValue();
        if (r4.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, r5, true) == true) goto L14;
        return 0.0f;
    L14:
        return r5.getDimension(r4.getResources().getDisplayMetrics());
    }

    public static float b(@NonNull ViewConfiguration r2, @NonNull Context r3) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return a.a(r2);
    L7:
        return a(r2, r3);
    }

    public static int c(@NonNull ViewConfiguration r2) {
        if (Build.VERSION.SDK_INT < 28) goto L7;
        return b.a(r2);
    L7:
        return r2.getScaledTouchSlop() / 2;
    }

    @Deprecated
    public static int d(ViewConfiguration r0) {
        return r0.getScaledPagingTouchSlop();
    }

    public static float e(@NonNull ViewConfiguration r2, @NonNull Context r3) {
        if (Build.VERSION.SDK_INT < 26) goto L7;
        return a.b(r2);
    L7:
        return a(r2, r3);
    }

    public static boolean f(@NonNull ViewConfiguration r2, @NonNull Context r3) {
        if (Build.VERSION.SDK_INT >= 28) goto L5;
        Resources r4 = r3.getResources();
        int r5 = r4.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
        if (r5 != 0) goto L9;
    L11:
        return false;
    L9:
        if (r4.getBoolean(r5) == false) goto L11;
        return true;
    L5:
        return b.b(r2);
    }
}
