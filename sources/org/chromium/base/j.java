package org.chromium.base;

/* JADX INFO: loaded from: classes10.dex */
public class j {
    private static a a;

    public interface a {
        boolean a();

        boolean b();
    }

    public static void a(boolean r1) {
        if (org.chromium.build.a.a == true) goto L5;
        return;
    L5:
        a r0 = a;
        if (r0 != null) goto L8;
        return;
    L8:
        if (r1 == false) goto L10;
        boolean r2 = r0.b();
    L11:
        if (r2 == false) goto L14;
        return;
    L14:
        throw new JniException("Native method called before the native library was ready.");
    L10:
        r2 = r0.a();
        goto L11
    }
}
