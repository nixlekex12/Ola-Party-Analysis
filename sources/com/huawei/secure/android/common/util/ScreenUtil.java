package com.huawei.secure.android.common.util;

import android.app.Activity;
import android.view.Window;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessController;
import java.security.PrivilegedAction;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class ScreenUtil {

    private static class a implements PrivilegedAction {
        Method a;

        public a(Method r1) {
            this.a = r1;
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            Method r0 = this.a;
            if (r0 != null) goto L5;
            return null;
        L5:
            r0.setAccessible(true);
            return null;
        }
    }

    public ScreenUtil() {
    }

    private static void a(Activity r1, int r2) {
        if (r1 != null) goto L4;
    L8:
        LogsUtil.e("", "activity is null");
        return;
    L4:
        if (r1.isFinishing() == true) goto L8;
        r1.getWindow().addFlags(r2);
    }

    private static void b(Activity r1, int r2) {
        if (r1 != null) goto L4;
    L8:
        LogsUtil.e("", "activity is null");
        return;
    L4:
        if (r1.isFinishing() == true) goto L8;
        r1.getWindow().clearFlags(r2);
    }

    public static void disableScreenshots(Activity r1) {
        a(r1, Segment.SIZE);
    }

    public static void enableScreenshots(Activity r1) {
        b(r1, Segment.SIZE);
    }

    public static void hideOverlayWindows(Activity r7) {
        if (r7 != null) goto L5;
        return;
    L5:
        if (r7.isFinishing() == true) goto L21;
        Window r8 = r7.getWindow();     // Catch: IllegalAccessException -> L12 InvocationTargetException -> L13 NoSuchMethodException -> L14 ClassNotFoundException -> L15
        Class<?> r1 = Class.forName("android.view.Window");     // Catch: IllegalAccessException -> L12 InvocationTargetException -> L13 NoSuchMethodException -> L14 ClassNotFoundException -> L15
        Method r2 = r1.getDeclaredMethod("addPrivateFlags", new Class[]{Integer.TYPE});     // Catch: IllegalAccessException -> L12 InvocationTargetException -> L13 NoSuchMethodException -> L14 ClassNotFoundException -> L15
        AccessController.doPrivileged(new a(r2));     // Catch: IllegalAccessException -> L12 InvocationTargetException -> L13 NoSuchMethodException -> L14 ClassNotFoundException -> L15
        r2.invoke(r8, new Object[]{524288});     // Catch: IllegalAccessException -> L12 InvocationTargetException -> L13 NoSuchMethodException -> L14 ClassNotFoundException -> L15
    L22:
        return;
    L15:
        String r9 = "hideOverlayWindows ClassNotFoundException";
    L16:
        LogsUtil.e("ScreenUtil", r9);
        return;
    L12:
        r9 = "hideOverlayWindows IllegalAccessException";
    L14:
        r9 = "hideOverlayWindows NoSuchMethodException";
    L13:
        r9 = "hideOverlayWindows InvocationTargetException";
        goto L16
    }
}
