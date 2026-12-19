package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgfg extends zzges {

    @CheckForNull
    private zzgff zza;

    zzgfg(zzgax r2, boolean r3, Executor r4, Callable r5) {
        super(r2, r3, false);
        this.zza = new zzgfe(this, r5, r4);
        zzv();
    }

    static /* bridge */ /* synthetic */ void zzG(zzgfg r0, zzgff r1) {
        r0.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzges
    final void zzf(int r1, @CheckForNull Object r2) {
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    protected final void zzq() {
        zzgff r0 = this.zza;
        if (r0 == null) goto L6;
        r0.zzh();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzges
    final void zzu() {
        zzgff r0 = this.zza;
        if (r0 == null) goto L6;
        r0.zzf();
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzges
    final void zzy(int r2) {
        super.zzy(r2);
        if (r2 != 1) goto L6;
        this.zza = null;
        return;
    }
}
