package com.bytedance.sdk.component.icD.pvs;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class Mxy {
    private String icD;
    private String pvs;

    private Mxy(String r1) {
        this.pvs = r1;
    }

    public static Mxy pvs(String r1) {
        return new Mxy(r1);
    }

    public String pvs() {
        return this.pvs;
    }

    public Charset pvs(Charset r2) {
        String r0 = this.icD;     // Catch: IllegalArgumentException -> L6
        if (r0 == null) goto L9;
        return Charset.forName(r0);
    L9:
        return r2;
    L10:
        return r2;
    }
}
