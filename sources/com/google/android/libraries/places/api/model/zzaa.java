package com.google.android.libraries.places.api.model;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzaa extends SpecialDay {
    private final LocalDate zza;
    private final boolean zzb;

    zzaa(LocalDate r1, boolean r2) {
        if (r1 == null) goto L7;
        this.zza = r1;
        this.zzb = r2;
        return;
    L7:
        throw new NullPointerException("Null date");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SpecialDay) == false) goto L12;
        SpecialDay r6 = (SpecialDay) r5;
        if (this.zza.equals(r6.getDate()) == false) goto L12;
        if (this.zzb != r6.isExceptional()) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.SpecialDay
    public final LocalDate getDate() {
        return this.zza;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        if (true == this.zzb) goto L5;
        int r2 = 1237;
    L7:
        return (r0 * 1000003) ^ r2;
    L5:
        r2 = 1231;
        goto L7
    }

    @Override // com.google.android.libraries.places.api.model.SpecialDay
    public final boolean isExceptional() {
        return this.zzb;
    }

    public final String toString() {
        return "SpecialDay{date=" + this.zza.toString() + ", exceptional=" + this.zzb + "}";
    }
}
