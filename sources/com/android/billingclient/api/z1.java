package com.android.billingclient.api;

import com.google.android.gms.internal.play_billing.zzu;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class z1 implements Callable {
    final /* synthetic */ String a;
    final /* synthetic */ l b;
    final /* synthetic */ e c;

    z1(e r1, String r2, l r3) {
        this.c = r1;
        this.a = r2;
        this.b = r3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        w0 r0 = e.x(this.c, this.a, 9);
        if (r0.b() == null) goto L5;
        this.b.c(r0.a(), r0.b());
        return null;
    L5:
        this.b.c(r0.a(), zzu.zzk());
        return null;
    }
}
