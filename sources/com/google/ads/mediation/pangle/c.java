package com.google.ads.mediation.pangle;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static int b = -1;
    private final e a;

    static {
    }

    public c(e r1) {
        this.a = r1;
    }

    public static int a() {
        return b;
    }

    public void b(int r2) {
        if (r2 == 0) goto L11;
        int r0 = 1;
        if (r2 == 1) goto L9;
        r0 = -1;
        if (this.a.d() == true) goto L13;
    L14:
        b = r0;
        return;
    L13:
        this.a.j(r0);
        goto L14
    L9:
        if (this.a.d() == false) goto L14;
    L11:
        r0 = 0;
        if (this.a.d() == false) goto L14;
        goto L13
    }
}
