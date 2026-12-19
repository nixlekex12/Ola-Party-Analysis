package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaah extends IOException {
    public zzaah(Throwable r5) {
        String r0 = r5.getClass().getSimpleName();
        if (r5.getMessage() == null) goto L5;
        String r1 = ": ".concat(String.valueOf(r5.getMessage()));
    L6:
        super("Unexpected " + r0 + r1, r5);
        return;
    L5:
        r1 = "";
        goto L6
    }
}
