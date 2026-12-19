package com.tencent.tcr.sdk.plugin.impl;

import androidx.annotation.NonNull;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class d {
    public long a;
    public Runnable b;
    public ScheduledFuture<?> c;

    public d() {
    }

    public void a() {
        ScheduledFuture<?> r0 = this.c;
        if (r0 == null) goto L5;
        r0.cancel(false);
    L5:
        Runnable r1 = this.b;
        if (r1 == null) goto L9;
        this.c = com.tencent.tcr.sdk.hide.j.b.schedule(r1, this.a, TimeUnit.MILLISECONDS);
        return;
    }

    public void a(@NonNull Runnable r1, long r2) {
        this.b = r1;
        this.a = r2;
        a();
    }
}
