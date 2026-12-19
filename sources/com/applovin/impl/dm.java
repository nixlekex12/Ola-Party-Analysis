package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
public class dm extends xl {
    private final a h;

    public interface a {
        void a(l0.a r1);
    }

    public dm(com.applovin.impl.sdk.k r3, a r4) {
        super("TaskCollectAdvertisingId", r3, true);
        this.h = r4;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.a.y() == null) goto L5;
        l0.a r0 = this.a.z().d();
    L6:
        this.h.a(r0);
        return;
    L5:
        r0 = this.a.x().f();
        goto L6
    }
}
