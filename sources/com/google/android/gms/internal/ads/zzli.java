package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzli extends RuntimeException {
    public zzli(int r2) {
        if (r2 != 1) goto L5;
        String r3 = "Player release timed out.";
    L9:
        super(r3);
        return;
    L5:
        if (r2 == 2) goto L7;
        r3 = "Detaching surface timed out.";
        goto L9
    L7:
        r3 = "Setting foreground mode timed out.";
        goto L9
    }
}
