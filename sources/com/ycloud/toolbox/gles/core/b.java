package com.ycloud.toolbox.gles.core;

import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes5.dex */
public class b {
    private static boolean a;

    static {
    }

    public static f a() {
        if (c() == false) goto L6;
        return new a();
    L6:
        return new c();
    }

    public static f b(Object r1, int r2) {
        if (c() == false) goto L6;
        return new a(r1, r2);
    L6:
        return new c();
    }

    public static boolean c() {
        if (a == true) goto L5;
        return true;
    L5:
        return false;
    }

    public static com.ycloud.toolbox.gles.model.a d(int r1, int r2, SurfaceHolder r3) {
        if (c() == false) goto L7;
        return new com.ycloud.toolbox.gles.model.a(r1, r2, r3.getSurface());
    L7:
        return new com.ycloud.toolbox.gles.model.a(r1, r2, r3);
    }

    public static void e(boolean r0) {
        a = r0;
    }
}
