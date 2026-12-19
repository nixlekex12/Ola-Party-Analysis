package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzagn extends zzaeh {
    private final long zza;

    public zzagn(zzadv r3, long r4) {
        super(r3);
        if (r3.zzf() < r4) goto L5;
        boolean r5 = true;
    L6:
        zzeq.zzd(r5);
        this.zza = r4;
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzaeh, com.google.android.gms.internal.ads.zzadv
    public final long zzd() {
        return super.zzd() - this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzaeh, com.google.android.gms.internal.ads.zzadv
    public final long zze() {
        return super.zze() - this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzaeh, com.google.android.gms.internal.ads.zzadv
    public final long zzf() {
        return super.zzf() - this.zza;
    }
}
