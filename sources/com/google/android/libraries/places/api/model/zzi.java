package com.google.android.libraries.places.api.model;

/* JADX INFO: loaded from: classes3.dex */
final class zzi extends zzbm {
    private int zza;
    private int zzb;
    private int zzc;
    private byte zzd;

    zzi() {
    }

    @Override // com.google.android.libraries.places.api.model.zzbm
    final zzbm zza(int r1) {
        this.zzc = r1;
        this.zzd = (byte) (this.zzd | 4);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzbm
    final zzbm zzb(int r1) {
        this.zzb = r1;
        this.zzd = (byte) (this.zzd | 2);
        return this;
    }

    final zzbm zzc(int r1) {
        this.zza = r1;
        this.zzd = (byte) (this.zzd | 1);
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.zzbm
    final LocalDate zzd() {
        if (this.zzd == 7) goto L16;
        StringBuilder r0 = new StringBuilder();
        if ((this.zzd & 1) != 0) goto L8;
        r0.append(" year");
    L8:
        if ((this.zzd & 2) != 0) goto L11;
        r0.append(" month");
    L11:
        if ((this.zzd & 4) != 0) goto L14;
        r0.append(" day");
    L14:
        throw new IllegalStateException("Missing required properties:".concat(r0.toString()));
    L16:
        return new zzao(this.zza, this.zzb, this.zzc);
    }
}
