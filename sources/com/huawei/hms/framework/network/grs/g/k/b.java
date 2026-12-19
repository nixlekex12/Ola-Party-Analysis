package com.huawei.hms.framework.network.grs.g.k;

import android.os.SystemClock;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private final Future<com.huawei.hms.framework.network.grs.g.d> a;
    private final long b;

    public b(Future<com.huawei.hms.framework.network.grs.g.d> r3) {
        this.a = r3;
        this.b = SystemClock.elapsedRealtime();
    }

    public Future<com.huawei.hms.framework.network.grs.g.d> a() {
        return this.a;
    }

    public boolean b() {
        if ((SystemClock.elapsedRealtime() - this.b) > 300000) goto L5;
        return true;
    L5:
        return false;
    }
}
