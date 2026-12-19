package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaqs {
    private int zza;
    private int zzb;

    public zzaqs() {
        this.zza = 2500;
    }

    public final int zza() {
        return this.zzb;
    }

    public final int zzb() {
        return this.zza;
    }

    public final void zzc(zzarn r5) throws zzarn {
        int r0 = this.zzb + 1;
        this.zzb = r0;
        int r2 = this.zza;
        this.zza = r2 + r2;
        if (r0 > 1) goto L5;
        return;
    L5:
        throw r5;
    }
}
