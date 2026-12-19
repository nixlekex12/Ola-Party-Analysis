package androidx.transition;

import android.annotation.SuppressLint;
import android.os.Build;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class i0 {
    private static boolean a = true;
    private static Method b;
    private static boolean c;

    static {
    }

    static int a(@NonNull ViewGroup r7, int r8) {
        if (Build.VERSION.SDK_INT < 29) goto L7;
        return g0.a(r7, r8);
    L7:
        if (c == false) goto L19;
    L10:
        Method r0 = b;
        if (r0 != null) goto L17;
    L14:
        return r8;
    L17:
        return ((Integer) r0.invoke(r7, new Object[]{Integer.valueOf(r7.getChildCount()), Integer.valueOf(r8)})).intValue();
    L19:
        Class r6 = Integer.TYPE;     // Catch: NoSuchMethodException -> L16
        Method r1 = ViewGroup.class.getDeclaredMethod("getChildDrawingOrder", new Class[]{r6, r6});     // Catch: NoSuchMethodException -> L16
        b = r1;     // Catch: NoSuchMethodException -> L16
        r1.setAccessible(true);     // Catch: NoSuchMethodException -> L16
    L9:
        c = true;
        goto L10
    }

    static f0 b(@NonNull ViewGroup r1) {
        return new e0(r1);
    }

    @RequiresApi
    @SuppressLint({"NewApi"})
    private static void c(@NonNull ViewGroup r1, boolean r2) {
        if (a == false) goto L10;
        h0.a(r1, r2);     // Catch: NoSuchMethodError -> L6
        return;
    L6:
        a = false;
        return;
    }

    static void d(@NonNull ViewGroup r2, boolean r3) {
        if (Build.VERSION.SDK_INT < 29) goto L5;
        h0.a(r2, r3);
        return;
    L5:
        c(r2, r3);
    }
}
