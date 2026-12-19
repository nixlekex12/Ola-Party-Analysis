package com.android.billingclient.api;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzb;
import com.google.android.gms.internal.play_billing.zzfb;
import com.google.android.gms.internal.play_billing.zzff;
import com.google.android.gms.internal.play_billing.zzfm;
import com.google.android.gms.internal.play_billing.zzfy;
import com.google.android.gms.internal.play_billing.zzfz;
import com.google.android.gms.internal.play_billing.zzgd;

/* JADX INFO: loaded from: classes.dex */
final class j0 implements e0 {
    private final zzfm a;
    private final l0 b;

    j0(Context r2, zzfm r3) {
        this.b = new l0(r2);
        this.a = r3;
    }

    @Override // com.android.billingclient.api.e0
    public final void a(zzgd r3) {
        zzfy r0 = zzfz.zzv();     // Catch: Throwable -> L7
        zzfm r1 = this.a;     // Catch: Throwable -> L7
        if (r1 == null) goto L5;
        r0.zzk(r1);     // Catch: Throwable -> L7
    L5:
        r0.zzl(r3);     // Catch: Throwable -> L7
        this.b.a((zzfz) r0.zzc());     // Catch: Throwable -> L7
        return;
    L7:
        zzb.zzj("BillingLogger", "Unable to log.");
    }

    @Override // com.android.billingclient.api.e0
    public final void b(zzfb r3) {
        zzfy r0 = zzfz.zzv();     // Catch: Throwable -> L7
        zzfm r1 = this.a;     // Catch: Throwable -> L7
        if (r1 == null) goto L5;
        r0.zzk(r1);     // Catch: Throwable -> L7
    L5:
        r0.zzi(r3);     // Catch: Throwable -> L7
        this.b.a((zzfz) r0.zzc());     // Catch: Throwable -> L7
        return;
    L7:
        zzb.zzj("BillingLogger", "Unable to log.");
    }

    @Override // com.android.billingclient.api.e0
    public final void c(zzff r3) {
        zzfy r0 = zzfz.zzv();     // Catch: Throwable -> L7
        zzfm r1 = this.a;     // Catch: Throwable -> L7
        if (r1 == null) goto L5;
        r0.zzk(r1);     // Catch: Throwable -> L7
    L5:
        r0.zzj(r3);     // Catch: Throwable -> L7
        this.b.a((zzfz) r0.zzc());     // Catch: Throwable -> L7
        return;
    L7:
        zzb.zzj("BillingLogger", "Unable to log.");
    }
}
