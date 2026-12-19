package com.google.android.libraries.places.api.model;

/* JADX INFO: loaded from: classes3.dex */
final class zzf extends zzbj {
    private int zza;
    private int zzb;
    private byte zzc;

    zzf() {
    }

    @Override // com.google.android.libraries.places.api.model.zzbj
    public final zzbj zza(int r1) {
        this.zzb = r1;
        this.zzc = (byte) (this.zzc | 2);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzbj
    public final zzbj zzb(int r1) {
        this.zza = r1;
        this.zzc = (byte) (this.zzc | 1);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzbj
    public final zzbk zzc() {
        if (this.zzc == 3) goto L13;
        StringBuilder r0 = new StringBuilder();
        if ((this.zzc & 1) != 0) goto L8;
        r0.append(" offset");
    L8:
        if ((this.zzc & 2) != 0) goto L11;
        r0.append(" length");
    L11:
        throw new IllegalStateException("Missing required properties:".concat(r0.toString()));
    L13:
        return new zzak(this.zza, this.zzb);
    }
}
