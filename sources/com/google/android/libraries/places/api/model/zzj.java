package com.google.android.libraries.places.api.model;

import androidx.annotation.IntRange;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzj extends LocalDate {
    private final int zza;
    private final int zzb;
    private final int zzc;

    zzj(int r1, int r2, int r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LocalDate) == false) goto L14;
        LocalDate r6 = (LocalDate) r5;
        if (this.zza != r6.getYear()) goto L14;
        if (this.zzb != r6.getMonth()) goto L14;
        if (this.zzc != r6.getDay()) goto L14;
        return true;
    L14:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.LocalDate
    @IntRange
    public final int getDay() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.LocalDate
    @IntRange
    public final int getMonth() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.LocalDate
    public final int getYear() {
        return this.zza;
    }

    public final int hashCode() {
        return ((((this.zza ^ 1000003) * 1000003) ^ this.zzb) * 1000003) ^ this.zzc;
    }
}
