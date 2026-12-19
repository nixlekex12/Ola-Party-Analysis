package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
abstract class wl {
    protected final ro a;

    public static final class a extends ah {
        public a(String r4) {
            super(r4, null, false, 1);
        }
    }

    protected wl(ro r1) {
        this.a = r1;
    }

    protected abstract boolean a(yg r1);

    public final boolean a(yg r2, long r3) {
        if (a(r2) == true) goto L5;
    L7:
        return false;
    L5:
        if (b(r2, r3) == false) goto L7;
        return true;
    }

    protected abstract boolean b(yg r1, long r2);
}
