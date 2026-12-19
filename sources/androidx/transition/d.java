package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Canvas;
import android.os.Build;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
class d {
    private static Method a;
    private static Method b;
    private static boolean c;

    @SuppressLint({"SoonBlockedPrivateApi"})
    static void a(@NonNull Canvas r5, boolean r6) {
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 29) goto L8;
        if (r6 == false) goto L6;
        b.a(r5);
        return;
    L6:
        c.a(r5);
        return;
    L8:
        if (r0 == 28) goto L29;
        if (c == false) goto L32;
    L14:
        if (r6 == true) goto L34;
    L20:
        if (r6 == true) goto L37;
        Method r7 = b;     // Catch: InvocationTargetException -> L18 IllegalAccessException -> L30
        if (r7 == null) goto L38;
        r7.invoke(r5, new Object[0]);     // Catch: InvocationTargetException -> L18 IllegalAccessException -> L30
    L18:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    L40:
        return;
    L39:
        return;
    L38:
        return;
    L37:
        return;
    L34:
        Method r1 = a;     // Catch: InvocationTargetException -> L18 IllegalAccessException -> L30
        if (r1 == null) goto L20;
        r1.invoke(r5, new Object[0]);     // Catch: InvocationTargetException -> L18 IllegalAccessException -> L30
        goto L20
    L32:
        Method r2 = Canvas.class.getDeclaredMethod("insertReorderBarrier", new Class[0]);     // Catch: NoSuchMethodException -> L31
        a = r2;     // Catch: NoSuchMethodException -> L31
        r2.setAccessible(true);     // Catch: NoSuchMethodException -> L31
        Method r3 = Canvas.class.getDeclaredMethod("insertInorderBarrier", new Class[0]);     // Catch: NoSuchMethodException -> L31
        b = r3;     // Catch: NoSuchMethodException -> L31
        r3.setAccessible(true);     // Catch: NoSuchMethodException -> L31
    L13:
        c = true;
        goto L14
    L29:
        throw new IllegalStateException("This method doesn't work on Pie!");
    }
}
