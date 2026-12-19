package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzfri extends zzfrf {
    private String zza;
    private boolean zzb;
    private boolean zzc;
    private byte zzd;

    zzfri() {
    }

    @Override // com.google.android.gms.internal.ads.zzfrf
    public final zzfrf zza(String r2) {
        if (r2 == null) goto L6;
        this.zza = r2;
        return this;
    L6:
        throw new NullPointerException("Null clientVersion");
    }

    @Override // com.google.android.gms.internal.ads.zzfrf
    public final zzfrf zzb(boolean r1) {
        this.zzc = true;
        this.zzd = (byte) (this.zzd | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfrf
    public final zzfrf zzc(boolean r1) {
        this.zzb = r1;
        this.zzd = (byte) (this.zzd | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfrf
    public final zzfrg zzd() {
        if (this.zzd != 3) goto L9;
        String r0 = this.zza;
        if (r0 == null) goto L9;
        return new zzfrk(r0, this.zzb, this.zzc, null);
    L9:
        StringBuilder r1 = new StringBuilder();
        if (this.zza != null) goto L13;
        r1.append(" clientVersion");
    L13:
        if ((this.zzd & 1) != 0) goto L16;
        r1.append(" shouldGetAdvertisingId");
    L16:
        if ((this.zzd & 2) != 0) goto L19;
        r1.append(" isGooglePlayServicesAvailable");
    L19:
        throw new IllegalStateException("Missing required properties:".concat(r1.toString()));
    }
}
