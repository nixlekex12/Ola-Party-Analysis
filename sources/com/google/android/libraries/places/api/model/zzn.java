package com.google.android.libraries.places.api.model;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzn extends OpeningHours {
    private final OpeningHours.HoursType zza;
    private final List zzb;
    private final List zzc;
    private final List zzd;

    zzn(@Nullable OpeningHours.HoursType r1, List r2, List r3, List r4) {
        this.zza = r1;
        if (r2 == null) goto L15;
        this.zzb = r2;
        if (r3 == null) goto L13;
        this.zzc = r3;
        if (r4 == null) goto L11;
        this.zzd = r4;
        return;
    L11:
        throw new NullPointerException("Null weekdayText");
    L13:
        throw new NullPointerException("Null specialDays");
    L15:
        throw new NullPointerException("Null periods");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OpeningHours) == false) goto L21;
        OpeningHours r6 = (OpeningHours) r5;
        OpeningHours.HoursType r1 = this.zza;
        if (r1 != null) goto L13;
        if (r6.getHoursType() != null) goto L21;
    L15:
        if (this.zzb.equals(r6.getPeriods()) == false) goto L21;
        if (this.zzc.equals(r6.getSpecialDays()) == false) goto L21;
        if (this.zzd.equals(r6.getWeekdayText()) == false) goto L21;
        return true;
    L13:
        if (r1.equals(r6.getHoursType()) == true) goto L15;
    L21:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours
    @Nullable
    public final OpeningHours.HoursType getHoursType() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours
    public final List<Period> getPeriods() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours
    public final List<SpecialDay> getSpecialDays() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.OpeningHours
    public final List<String> getWeekdayText() {
        return this.zzd;
    }

    public final int hashCode() {
        OpeningHours.HoursType r0 = this.zza;
        if (r0 != null) goto L5;
        int r1 = 0;
    L6:
        int r2 = ((r1 ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        int r3 = (r2 * 1000003) ^ this.zzc.hashCode();
        return (r3 * 1000003) ^ this.zzd.hashCode();
    L5:
        r1 = r0.hashCode();
        goto L6
    }

    public final String toString() {
        return "OpeningHours{hoursType=" + String.valueOf(this.zza) + ", periods=" + this.zzb.toString() + ", specialDays=" + this.zzc.toString() + ", weekdayText=" + this.zzd.toString() + "}";
    }
}
