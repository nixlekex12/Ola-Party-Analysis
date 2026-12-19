package com.google.android.libraries.places.api.model;

import androidx.annotation.FloatRange;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzu extends PlaceLikelihood {
    private final Place zza;
    private final double zzb;

    zzu(Place r1, double r2) {
        if (r1 == null) goto L7;
        this.zza = r1;
        this.zzb = r2;
        return;
    L7:
        throw new NullPointerException("Null place");
    }

    public final boolean equals(Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof PlaceLikelihood) == false) goto L12;
        PlaceLikelihood r9 = (PlaceLikelihood) r8;
        if (this.zza.equals(r9.getPlace()) == false) goto L12;
        if (Double.doubleToLongBits(this.zzb) != Double.doubleToLongBits(r9.getLikelihood())) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.PlaceLikelihood
    @FloatRange
    public final double getLikelihood() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.PlaceLikelihood
    public final Place getPlace() {
        return this.zza;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        return (r0 * 1000003) ^ ((int) ((Double.doubleToLongBits(this.zzb) >>> 32) ^ Double.doubleToLongBits(this.zzb)));
    }

    public final String toString() {
        return "PlaceLikelihood{place=" + this.zza.toString() + ", likelihood=" + this.zzb + "}";
    }
}
