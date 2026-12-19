package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public final class e8 extends RuntimeException {
    public final int a;

    public e8(int r2) {
        super(a(r2));
        this.a = r2;
    }

    private static String a(int r1) {
        if (r1 != 1) goto L5;
        return "Player release timed out.";
    L5:
        if (r1 != 2) goto L7;
        return "Setting foreground mode timed out.";
    L7:
        if (r1 == 3) goto L10;
        return "Undefined timeout.";
    L10:
        return "Detaching surface timed out.";
    }
}
