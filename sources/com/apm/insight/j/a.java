package com.apm.insight.j;

import android.os.Handler;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Runnable {
    private Handler a;
    private final long b;
    private final long c;

    a(Handler r1, long r2, long r4) {
        this.a = r1;
        this.b = r2;
        this.c = r4;
    }

    void a() {
        long r0 = b();
        Handler r1 = this.a;
        if (r0 <= 0) goto L5;
        r1.postDelayed(this, b());
        return;
    L5:
        r1.post(this);
    }

    void a(long r4) {
        if (r4 <= 0) goto L5;
        this.a.postDelayed(this, r4);
        return;
    L5:
        this.a.post(this);
    }

    long b() {
        return this.b;
    }

    long c() {
        return this.c;
    }
}
