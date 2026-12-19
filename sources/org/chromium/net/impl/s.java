package org.chromium.net.impl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public final class s extends org.chromium.net.o {
    private final org.chromium.net.o b;

    public s(org.chromium.net.o r2) {
        super(r2.a());
        this.b = r2;
    }

    @Override // org.chromium.net.o
    public Executor a() {
        return this.b.a();
    }

    @Override // org.chromium.net.o
    public void b(int r2, long r3, int r5) {
        this.b.b(r2, r3, r5);
    }

    public boolean equals(Object r2) {
        if (r2 != null) goto L4;
        return false;
    L4:
        if ((r2 instanceof s) == true) goto L7;
        return false;
    L7:
        return this.b.equals(((s) r2).b);
    }

    public int hashCode() {
        return this.b.hashCode();
    }
}
