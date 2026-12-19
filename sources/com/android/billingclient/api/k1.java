package com.android.billingclient.api;

import android.content.Context;
import android.content.IntentFilter;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes.dex */
final class k1 {
    private final Context a;
    private final j1 b;

    /* JADX WARN: Multi-variable type inference failed */
    k1(Context r1, m0 r2, e0 r3) {
        this.a = r1;
        this.b = new j1(this, null, r3, 0 == true ? 1 : 0);
    }

    k1(Context r7, m r8, c r9, e0 r10) {
        this.a = r7;
        this.b = new j1(this, r8, r9, r10, null);
    }

    static /* bridge */ /* synthetic */ j1 a(k1 r0) {
        return r0.b;
    }

    @Nullable
    final m0 b() {
        j1.a(this.b);
        return null;
    }

    @Nullable
    final m c() {
        return j1.b(this.b);
    }

    final void d() {
        IntentFilter r0 = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
        r0.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
        this.b.c(this.a, r0);
    }
}
