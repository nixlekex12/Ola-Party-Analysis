package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
final class zzftr extends zzfty {
    private String zza;
    private byte zzb;
    private int zzc;

    zzftr() {
    }

    public final zzfty zza(String r1) {
        this.zza = "";
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfty
    public final zzfty zzb(boolean r1) {
        this.zzb = (byte) (this.zzb | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfty
    public final zzfty zzc(boolean r1) {
        this.zzb = (byte) (this.zzb | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfty
    public final zzftz zzd() {
        if (this.zzb == 3) goto L5;
    L11:
        StringBuilder r0 = new StringBuilder();
        if (this.zza != null) goto L15;
        r0.append(" fileOwner");
    L15:
        if ((this.zzb & 1) != 0) goto L18;
        r0.append(" hasDifferentDmaOwner");
    L18:
        if ((this.zzb & 2) != 0) goto L21;
        r0.append(" skipChecks");
    L21:
        if (this.zzc != 0) goto L24;
        r0.append(" filePurpose");
    L24:
        throw new IllegalStateException("Missing required properties:".concat(r0.toString()));
    L5:
        if (this.zza == null) goto L11;
        if (this.zzc == 0) goto L11;
        return new zzftt(this.zza, false, false, null, null, this.zzc, null);
    }

    @Override // com.google.android.gms.internal.ads.zzfty
    public final zzfty zze(int r1) {
        this.zzc = 1;
        return this;
    }
}
