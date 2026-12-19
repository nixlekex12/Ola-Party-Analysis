package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzmd implements zzlu {
    public final zzvj zza;
    public final Object zzb;
    public final List zzc;
    public int zzd;
    public boolean zze;

    public zzmd(zzvq r2, boolean r3) {
        this.zza = new zzvj(r2, r3);
        this.zzc = new ArrayList();
        this.zzb = new Object();
    }

    @Override // com.google.android.gms.internal.ads.zzlu
    public final zzdc zza() {
        return this.zza.zzC();
    }

    @Override // com.google.android.gms.internal.ads.zzlu
    public final Object zzb() {
        return this.zzb;
    }

    public final void zzc(int r1) {
        this.zzd = r1;
        this.zze = false;
        this.zzc.clear();
    }
}
