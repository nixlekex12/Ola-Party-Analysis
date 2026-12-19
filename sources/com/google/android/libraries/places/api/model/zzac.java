package com.google.android.libraries.places.api.model;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzac extends TimeOfWeek {
    private final LocalDate zza;
    private final DayOfWeek zzb;
    private final LocalTime zzc;
    private final boolean zzd;

    zzac(@Nullable LocalDate r1, DayOfWeek r2, LocalTime r3, boolean r4) {
        this.zza = r1;
        if (r2 == null) goto L11;
        this.zzb = r2;
        if (r3 == null) goto L9;
        this.zzc = r3;
        this.zzd = r4;
        return;
    L9:
        throw new NullPointerException("Null time");
    L11:
        throw new NullPointerException("Null day");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TimeOfWeek) == false) goto L21;
        TimeOfWeek r6 = (TimeOfWeek) r5;
        LocalDate r1 = this.zza;
        if (r1 != null) goto L13;
        if (r6.getDate() != null) goto L21;
    L15:
        if (this.zzb.equals(r6.getDay()) == false) goto L21;
        if (this.zzc.equals(r6.getTime()) == false) goto L21;
        if (this.zzd != r6.isTruncated()) goto L21;
        return true;
    L13:
        if (r1.equals(r6.getDate()) == true) goto L15;
    L21:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek
    @Nullable
    public final LocalDate getDate() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek
    public final DayOfWeek getDay() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek
    public final LocalTime getTime() {
        return this.zzc;
    }

    public final int hashCode() {
        LocalDate r0 = this.zza;
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        int r2 = ((r1 ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        int r3 = (r2 * 1000003) ^ this.zzc.hashCode();
        if (true == this.zzd) goto L9;
        int r4 = 1237;
    L11:
        return (r3 * 1000003) ^ r4;
    L9:
        r4 = 1231;
        goto L11
    L5:
        r1 = r0.hashCode();
        goto L6
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek
    public final boolean isTruncated() {
        return this.zzd;
    }

    public final String toString() {
        return "TimeOfWeek{date=" + String.valueOf(this.zza) + ", day=" + this.zzb.toString() + ", time=" + this.zzc.toString() + ", truncated=" + this.zzd + "}";
    }
}
