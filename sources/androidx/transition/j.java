package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
class j implements h {
    private static Class<?> b;
    private static boolean c;
    private static Method d;
    private static boolean f;
    private static Method g;
    private static boolean h;
    private final View a;

    private j(@NonNull View r1) {
        this.a = r1;
    }

    static h b(View r5, ViewGroup r6, Matrix r7) {
        c();
        Method r0 = d;
        if (r0 != null) goto L11;
    L9:
        return null;
    L11:
        return new j((View) r0.invoke(null, new Object[]{r5, r6, r7}));
    L6:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    }

    private static void c() {
        if (f == false) goto L11;
        return;
    L11:
        d();     // Catch: NoSuchMethodException -> L7
        Method r1 = b.getDeclaredMethod("addGhost", new Class[]{View.class, ViewGroup.class, Matrix.class});     // Catch: NoSuchMethodException -> L7
        d = r1;     // Catch: NoSuchMethodException -> L7
        r1.setAccessible(true);     // Catch: NoSuchMethodException -> L7
    L9:
        f = true;
        return;
    L7:
        e = move-exception;
        Log.i("GhostViewApi21", "Failed to retrieve addGhost method", e);
        goto L9
    }

    private static void d() {
        if (c == true) goto L12;
        b = Class.forName("android.view.GhostView");     // Catch: ClassNotFoundException -> L6
    L8:
        c = true;
        return;
    L6:
        e = move-exception;
        Log.i("GhostViewApi21", "Failed to retrieve GhostView class", e);
        goto L8
    }

    private static void e() {
        if (h == false) goto L11;
        return;
    L11:
        d();     // Catch: NoSuchMethodException -> L7
        Method r1 = b.getDeclaredMethod("removeGhost", new Class[]{View.class});     // Catch: NoSuchMethodException -> L7
        g = r1;     // Catch: NoSuchMethodException -> L7
        r1.setAccessible(true);     // Catch: NoSuchMethodException -> L7
    L9:
        h = true;
        return;
    L7:
        e = move-exception;
        Log.i("GhostViewApi21", "Failed to retrieve removeGhost method", e);
        goto L9
    }

    static void f(View r4) {
        e();
        Method r0 = g;
        if (r0 != null) goto L12;
        return;
    L12:
        r0.invoke(null, new Object[]{r4});     // Catch: InvocationTargetException -> L7 IllegalAccessException -> L11
        goto L15
    L14:
        return;
    L7:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    }

    @Override // androidx.transition.h
    public void a(ViewGroup r1, View r2) {
    }

    @Override // androidx.transition.h
    public void setVisibility(int r2) {
        this.a.setVisibility(r2);
    }
}
