package pl.droidsonroids.gif;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes12.dex */
public class k {

    @SuppressLint({"StaticFieldLeak"})
    private static Context a;

    private static Context a() {
        if (a != null) goto L10;
        a = (Context) Class.forName("android.app.ActivityThread").getDeclaredMethod("currentApplication", new Class[0]).invoke(null, new Object[0]);     // Catch: Exception -> L6
    L6:
        e = move-exception;
        throw new IllegalStateException("LibraryLoader not initialized. Call LibraryLoader.initialize() before using library classes.", e);
    L10:
        return a;
    }

    static void b() {
        com.yy.hiyo.aab.aop.a.d("pl_droidsonroids_gif");     // Catch: UnsatisfiedLinkError -> L5
        return;
    L5:
        pl.droidsonroids.relinker.b.a(a(), "pl_droidsonroids_gif");
    }
}
