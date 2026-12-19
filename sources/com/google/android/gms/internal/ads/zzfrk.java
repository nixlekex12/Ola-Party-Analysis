package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfrk extends zzfrg {
    private final String zza;
    private final boolean zzb;
    private final boolean zzc;

    /* synthetic */ zzfrk(String r1, boolean r2, boolean r3, zzfrj r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzfrg) == false) goto L14;
        zzfrg r6 = (zzfrg) r5;
        if (this.zza.equals(r6.zzb()) == false) goto L14;
        if (this.zzb != r6.zzd()) goto L14;
        if (this.zzc != r6.zzc()) goto L14;
        return true;
    L14:
        return false;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        int r3 = 1237;
        if (true == this.zzb) goto L5;
        int r2 = 1237;
    L6:
        int r1 = ((r0 * 1000003) ^ r2) * 1000003;
        if (true != this.zzc) goto L11;
        r3 = 1231;
    L11:
        return r1 ^ r3;
    L5:
        r2 = 1231;
        goto L6
    }

    public final String toString() {
        return "AdShield2Options{clientVersion=" + this.zza + ", shouldGetAdvertisingId=" + this.zzb + ", isGooglePlayServicesAvailable=" + this.zzc + "}";
    }

    @Override // com.google.android.gms.internal.ads.zzfrg
    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfrg
    public final boolean zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzfrg
    public final boolean zzd() {
        return this.zzb;
    }
}
