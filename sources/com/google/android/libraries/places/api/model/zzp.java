package com.google.android.libraries.places.api.model;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzp extends Period {
    private final TimeOfWeek zza;
    private final TimeOfWeek zzb;

    zzp(@Nullable TimeOfWeek r1, @Nullable TimeOfWeek r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Period) == false) goto L22;
        Period r6 = (Period) r5;
        TimeOfWeek r1 = this.zza;
        if (r1 != null) goto L13;
        if (r6.getOpen() != null) goto L22;
    L14:
        TimeOfWeek r2 = this.zzb;
        TimeOfWeek r7 = r6.getClose();
        if (r2 != null) goto L19;
        if (r7 != null) goto L22;
    L21:
        return true;
    L19:
        if (r2.equals(r7) == true) goto L21;
    L13:
        if (r1.equals(r6.getOpen()) == true) goto L14;
    L22:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.Period
    @Nullable
    public final TimeOfWeek getClose() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.Period
    @Nullable
    public final TimeOfWeek getOpen() {
        return this.zza;
    }

    public final int hashCode() {
        TimeOfWeek r0 = this.zza;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        TimeOfWeek r3 = this.zzb;
        if (r3 == null) goto L11;
        r1 = r3.hashCode();
    L11:
        return ((r2 ^ 1000003) * 1000003) ^ r1;
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final String toString() {
        return "Period{open=" + String.valueOf(this.zza) + ", close=" + String.valueOf(this.zzb) + "}";
    }
}
