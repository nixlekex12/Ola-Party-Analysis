package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
final class zzgn extends zzgq {
    private String zza;
    private int zzb;
    private byte zzc;
    private int zzd;

    zzgn() {
    }

    final zzgq zza(String r2) {
        if (r2 == null) goto L6;
        this.zza = r2;
        return this;
    L6:
        throw new NullPointerException("Null packageName");
    }

    @Override // com.google.android.libraries.places.internal.zzgq
    final zzgq zzb(int r1) {
        this.zzb = r1;
        this.zzc = 1;
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzgq
    final zzgr zzc() {
        if (this.zzc != 1) goto L11;
        String r0 = this.zza;
        if (r0 == null) goto L11;
        int r1 = this.zzd;
        if (r1 == 0) goto L11;
        return new zzgp(r0, this.zzb, r1, null);
    L11:
        StringBuilder r2 = new StringBuilder();
        if (this.zza != null) goto L15;
        r2.append(" packageName");
    L15:
        if (this.zzc != 0) goto L18;
        r2.append(" versionCode");
    L18:
        if (this.zzd != 0) goto L21;
        r2.append(" requestSource");
    L21:
        throw new IllegalStateException("Missing required properties:".concat(r2.toString()));
    }

    @Override // com.google.android.libraries.places.internal.zzgq
    public final zzgq zzd(int r1) {
        this.zzd = r1;
        return this;
    }
}
