package org.chromium.net.impl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public final class t extends org.chromium.net.p {
    private final org.chromium.net.p a;

    @Override // org.chromium.net.p
    public Executor a() {
        return this.a.a();
    }

    @Override // org.chromium.net.p
    public void b(int r2, long r3, int r5) {
        this.a.b(r2, r3, r5);
    }

    public boolean equals(Object r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if ((r2 instanceof t) == true) goto L7;
        return false;
    L7:
        return this.a.equals(((t) r2).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }
}
