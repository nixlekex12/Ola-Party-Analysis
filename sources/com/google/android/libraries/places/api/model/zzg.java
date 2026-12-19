package com.google.android.libraries.places.api.model;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzg extends zzbk {
    private final int zza;
    private final int zzb;

    zzg(int r1, int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof zzbk) == false) goto L12;
        zzbk r6 = (zzbk) r5;
        if (this.zza != r6.zzb()) goto L12;
        if (this.zzb != r6.zza()) goto L12;
        return true;
    L12:
        return false;
    }

    public final int hashCode() {
        return ((this.zza ^ 1000003) * 1000003) ^ this.zzb;
    }

    public final String toString() {
        return "SubstringMatch{offset=" + this.zza + ", length=" + this.zzb + "}";
    }

    @Override // com.google.android.libraries.places.api.model.zzbk
    final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.zzbk
    final int zzb() {
        return this.zza;
    }
}
