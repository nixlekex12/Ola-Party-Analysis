package com.google.android.libraries.places.api.model;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzm extends OpeningHours.Builder {
    private OpeningHours.HoursType zza;
    private List zzb;
    private List zzc;
    private List zzd;

    zzm() {
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours.Builder
    @Nullable
    public final OpeningHours.HoursType getHoursType() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours.Builder
    public final List<Period> getPeriods() {
        List<Period> r0 = this.zzb;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"periods\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours.Builder
    public final List<SpecialDay> getSpecialDays() {
        List<SpecialDay> r0 = this.zzc;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"specialDays\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours.Builder
    public final List<String> getWeekdayText() {
        List<String> r0 = this.zzd;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"weekdayText\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours.Builder
    public final OpeningHours.Builder setHoursType(@Nullable OpeningHours.HoursType r1) {
        this.zza = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours.Builder
    public final OpeningHours.Builder setPeriods(List<Period> r2) {
        if (r2 == null) goto L6;
        this.zzb = r2;
        return this;
    L6:
        throw new NullPointerException("Null periods");
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours.Builder
    public final OpeningHours.Builder setSpecialDays(List<SpecialDay> r2) {
        if (r2 == null) goto L6;
        this.zzc = r2;
        return this;
    L6:
        throw new NullPointerException("Null specialDays");
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours.Builder
    public final OpeningHours.Builder setWeekdayText(List<String> r2) {
        if (r2 == null) goto L6;
        this.zzd = r2;
        return this;
    L6:
        throw new NullPointerException("Null weekdayText");
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours.Builder
    final OpeningHours zza() {
        List r0 = this.zzb;
        if (r0 == null) goto L11;
        List r1 = this.zzc;
        if (r1 == null) goto L11;
        List r2 = this.zzd;
        if (r2 == null) goto L11;
        return new zzas(this.zza, r0, r1, r2);
    L11:
        StringBuilder r3 = new StringBuilder();
        if (this.zzb != null) goto L15;
        r3.append(" periods");
    L15:
        if (this.zzc != null) goto L18;
        r3.append(" specialDays");
    L18:
        if (this.zzd != null) goto L21;
        r3.append(" weekdayText");
    L21:
        throw new IllegalStateException("Missing required properties:".concat(r3.toString()));
    }
}
