package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfvj extends zzgeh {
    Object zza;

    zzfvj(Object r1, Runnable r2) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    public final String zza() {
        Object r0 = this.zza;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    protected final void zzb() {
        this.zza = null;
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    public final boolean zzc(Object r1) {
        return super.zzc(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    public final boolean zzd(Throwable r1) {
        return super.zzd(r1);
    }
}
