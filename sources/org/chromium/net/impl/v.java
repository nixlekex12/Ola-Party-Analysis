package org.chromium.net.impl;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
public final class v extends org.chromium.net.x.a {
    private final org.chromium.net.x.a b;

    public v(org.chromium.net.x.a r2) {
        super(r2.a());
        this.b = r2;
    }

    @Override // org.chromium.net.x.a
    public Executor a() {
        return this.b.a();
    }

    @Override // org.chromium.net.x.a
    public void b(org.chromium.net.x r2) {
        this.b.b(r2);
    }
}
