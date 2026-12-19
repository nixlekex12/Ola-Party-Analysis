package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class y0 {
    private static Method a;
    private static boolean b;
    private static Field c;
    private static boolean d;

    y0() {
    }

    @SuppressLint({"PrivateApi"})
    private void b() {
        if (b == false) goto L11;
        return;
    L11:
        Class r5 = Integer.TYPE;     // Catch: NoSuchMethodException -> L7
        Method r1 = View.class.getDeclaredMethod("setFrame", new Class[]{r5, r5, r5, r5});     // Catch: NoSuchMethodException -> L7
        a = r1;     // Catch: NoSuchMethodException -> L7
        r1.setAccessible(true);     // Catch: NoSuchMethodException -> L7
    L9:
        b = true;
        return;
    L7:
        e = move-exception;
        Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", e);
        goto L9
    }

    public void a(@NonNull View r1) {
        throw null;
    }

    public float c(@NonNull View r1) {
        throw null;
    }

    public void d(@NonNull View r1) {
        throw null;
    }

    public void e(@NonNull View r1, @Nullable Matrix r2) {
        throw null;
    }

    public void f(@NonNull View r4, int r5, int r6, int r7, int r8) {
        b();
        Method r0 = a;
        if (r0 != null) goto L12;
        return;
    L12:
        r0.invoke(r4, new Object[]{Integer.valueOf(r5), Integer.valueOf(r6), Integer.valueOf(r7), Integer.valueOf(r8)});     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L11
        goto L15
    L14:
        return;
    L7:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    }

    public void g(@NonNull View r1, float r2) {
        throw null;
    }

    public void h(@NonNull View r4, int r5) {
        if (d == false) goto L16;
    L9:
        Field r0 = c;
        if (r0 == null) goto L18;
        int r1 = r0.getInt(r4);     // Catch: IllegalAccessException -> L13
        c.setInt(r4, r5 | (r1 & (-13)));     // Catch: IllegalAccessException -> L13
        return;
    L19:
        return;
    L18:
        return;
    L16:
        Field r2 = View.class.getDeclaredField("mViewFlags");     // Catch: NoSuchFieldException -> L7
        c = r2;     // Catch: NoSuchFieldException -> L7
        r2.setAccessible(true);     // Catch: NoSuchFieldException -> L7
    L8:
        d = true;
    L7:
        Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
        goto L8
    }

    public void i(@NonNull View r1, @NonNull Matrix r2) {
        throw null;
    }

    public void j(@NonNull View r1, @NonNull Matrix r2) {
        throw null;
    }
}
