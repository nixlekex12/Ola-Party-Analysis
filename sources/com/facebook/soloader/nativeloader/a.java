package com.facebook.soloader.nativeloader;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static b a;

    private a() {
    }

    public static void a(b r2) {
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L5:
        if (a != null) goto L10;
        a = r2;     // Catch: Throwable -> L11
        monitor-exit(a.class);     // Catch: Throwable -> L11
        return;
    L10:
        throw new IllegalStateException("Cannot re-initialize NativeLoader.");     // Catch: Throwable -> L11
    }

    public static void b(b r1) {
        if (c() == true) goto L6;
        a(r1);
        return;
    }

    public static boolean c() {
        monitor-enter(a.class);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (a == null) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(a.class);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    public static boolean d(String r1) {
        return e(r1, 0);
    }

    public static boolean e(String r2, int r3) {
        monitor-enter(a.class);
        b r1 = a;     // Catch: Throwable -> L11
        if (r1 == null) goto L10;
        monitor-exit(a.class);     // Catch: Throwable -> L11
        return r1.a(r2, r3);
    L10:
        throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }
}
