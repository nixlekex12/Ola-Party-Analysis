package androidx.core.widget;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    private static Method a;
    private static boolean b;
    private static Field c;
    private static boolean d;

    @RequiresApi
    static class a {
        @DoNotInline
        static void a(PopupWindow r0, View r1, int r2, int r3, int r4) {
            r0.showAsDropDown(r1, r2, r3, r4);
        }
    }

    @RequiresApi
    static class b {
        @DoNotInline
        static boolean a(PopupWindow r0) {
            return o.a(r0);
        }

        @DoNotInline
        static int b(PopupWindow r0) {
            return r.a(r0);
        }

        @DoNotInline
        static void c(PopupWindow r0, boolean r1) {
            p.a(r0, r1);
        }

        @DoNotInline
        static void d(PopupWindow r0, int r1) {
            q.a(r0, r1);
        }
    }

    public static void a(@NonNull PopupWindow r4, boolean r5) {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        b.c(r4, r5);
        return;
    L6:
        if (d == false) goto L22;
    L13:
        Field r0 = c;
        if (r0 == null) goto L25;
        r0.set(r4, Boolean.valueOf(r5));     // Catch: IllegalAccessException -> L17
        return;
    L17:
        e = move-exception;
        Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", e);
        return;
    L25:
        return;
    L22:
        Field r2 = PopupWindow.class.getDeclaredField("mOverlapAnchor");     // Catch: NoSuchFieldException -> L10
        c = r2;     // Catch: NoSuchFieldException -> L10
        r2.setAccessible(true);     // Catch: NoSuchFieldException -> L10
    L12:
        d = true;
    L10:
        e = move-exception;
        Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", e);
        goto L12
    }

    public static void b(@NonNull PopupWindow r6, int r7) {
        if (Build.VERSION.SDK_INT < 23) goto L6;
        b.d(r6, r7);
        return;
    L6:
        if (b == false) goto L17;
    L9:
        Method r0 = a;
        if (r0 == null) goto L20;
        r0.invoke(r6, new Object[]{Integer.valueOf(r7)});     // Catch: Exception -> L13
        return;
    L21:
        return;
    L20:
        return;
    L17:
        Method r1 = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", new Class[]{Integer.TYPE});     // Catch: Exception -> L14
        a = r1;     // Catch: Exception -> L14
        r1.setAccessible(true);     // Catch: Exception -> L14
    L8:
        b = true;
        goto L9
    }

    public static void c(@NonNull PopupWindow r0, @NonNull View r1, int r2, int r3, int r4) {
        a.a(r0, r1, r2, r3, r4);
    }
}
