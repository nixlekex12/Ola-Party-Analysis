package com.google.android.libraries.places.api.model;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
final class zzab extends TimeOfWeek.Builder {
    private LocalDate zza;
    private DayOfWeek zzb;
    private LocalTime zzc;
    private boolean zzd;
    private byte zze;

    zzab() {
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek.Builder
    public final TimeOfWeek build() {
        if (this.zze != 1) goto L11;
        DayOfWeek r0 = this.zzb;
        if (r0 == null) goto L11;
        LocalTime r1 = this.zzc;
        if (r1 == null) goto L11;
        return new zzbi(this.zza, r0, r1, this.zzd);
    L11:
        StringBuilder r2 = new StringBuilder();
        if (this.zzb != null) goto L15;
        r2.append(" day");
    L15:
        if (this.zzc != null) goto L18;
        r2.append(" time");
    L18:
        if (this.zze != 0) goto L21;
        r2.append(" truncated");
    L21:
        throw new IllegalStateException("Missing required properties:".concat(r2.toString()));
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek.Builder
    @Nullable
    public final LocalDate getDate() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek.Builder
    public final DayOfWeek getDay() {
        DayOfWeek r0 = this.zzb;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"day\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek.Builder
    public final LocalTime getTime() {
        LocalTime r0 = this.zzc;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"time\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek.Builder
    public final boolean isTruncated() {
        if (this.zze == 0) goto L7;
        return this.zzd;
    L7:
        throw new IllegalStateException("Property \"truncated\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek.Builder
    public final TimeOfWeek.Builder setDate(@Nullable LocalDate r1) {
        this.zza = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek.Builder
    public final TimeOfWeek.Builder setDay(DayOfWeek r2) {
        if (r2 == null) goto L6;
        this.zzb = r2;
        return this;
    L6:
        throw new NullPointerException("Null day");
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek.Builder
    public final TimeOfWeek.Builder setTime(LocalTime r2) {
        if (r2 == null) goto L6;
        this.zzc = r2;
        return this;
    L6:
        throw new NullPointerException("Null time");
    }

    @Override // com.google.android.libraries.places.api.model.TimeOfWeek.Builder
    public final TimeOfWeek.Builder setTruncated(boolean r1) {
        this.zzd = r1;
        this.zze = 1;
        return this;
    }
}
