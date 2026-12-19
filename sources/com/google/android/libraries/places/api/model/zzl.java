package com.google.android.libraries.places.api.model;

import androidx.annotation.IntRange;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzl extends LocalTime {
    private final int zza;
    private final int zzb;

    zzl(int r1, int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LocalTime) == false) goto L12;
        LocalTime r6 = (LocalTime) r5;
        if (this.zza != r6.getHours()) goto L12;
        if (this.zzb != r6.getMinutes()) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.LocalTime
    @IntRange
    public final int getHours() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.LocalTime
    @IntRange
    public final int getMinutes() {
        return this.zzb;
    }

    public final int hashCode() {
        return ((this.zza ^ 1000003) * 1000003) ^ this.zzb;
    }

    public final String toString() {
        return "LocalTime{hours=" + this.zza + ", minutes=" + this.zzb + "}";
    }
}
