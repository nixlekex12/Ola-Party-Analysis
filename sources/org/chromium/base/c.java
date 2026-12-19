package org.chromium.base;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import org.chromium.base.annotations.JNINamespace;

/* JADX INFO: loaded from: classes10.dex */
@JNINamespace
public class c {
    private static Context a;

    private static class a {
        private static SharedPreferences a;

        static {
            a = c.a();
        }

        static /* synthetic */ SharedPreferences a() {
            return a;
        }
    }

    static {
    }

    static /* synthetic */ SharedPreferences a() {
        return b();
    }

    private static SharedPreferences b() {
        n r0 = n.c();
        SharedPreferences r1 = PreferenceManager.getDefaultSharedPreferences(a);     // Catch: Throwable -> L7
        if (r0 == null) goto L6;
        r0.close();
    L6:
        return r1;
    L7:
        th = move-exception;
        if (r0 != null) goto L16;
    L13:
        throw th;
    L16:
        r0.close();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        th.addSuppressed(th);
        goto L13
    }

    public static SharedPreferences c() {
        return a.a();
    }

    public static Context d() {
        return a;
    }

    public static void e(Context r0) {
        f(r0);
    }

    private static void f(Context r1) {
        if (org.chromium.build.a.a == true) goto L5;
    L7:
        a = r1;
        return;
    L5:
        if ((r1 instanceof Application) == false) goto L7;
        r1 = new ContextWrapper(r1);
        goto L7
    }
}
