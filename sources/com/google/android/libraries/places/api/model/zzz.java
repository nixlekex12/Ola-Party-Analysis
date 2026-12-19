package com.google.android.libraries.places.api.model;

/* JADX INFO: loaded from: classes3.dex */
final class zzz extends SpecialDay.Builder {
    private LocalDate zza;
    private boolean zzb;
    private byte zzc;

    zzz() {
    }

    @Override // com.google.android.libraries.places.api.model.SpecialDay.Builder
    public final SpecialDay build() {
        if (this.zzc != 1) goto L9;
        LocalDate r0 = this.zza;
        if (r0 == null) goto L9;
        return new zzbg(r0, this.zzb);
    L9:
        StringBuilder r1 = new StringBuilder();
        if (this.zza != null) goto L13;
        r1.append(" date");
    L13:
        if (this.zzc != 0) goto L16;
        r1.append(" exceptional");
    L16:
        throw new IllegalStateException("Missing required properties:".concat(r1.toString()));
    }

    @Override // com.google.android.libraries.places.api.model.SpecialDay.Builder
    public final LocalDate getDate() {
        LocalDate r0 = this.zza;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"date\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.SpecialDay.Builder
    public final boolean isExceptional() {
        if (this.zzc == 0) goto L7;
        return this.zzb;
    L7:
        throw new IllegalStateException("Property \"exceptional\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.SpecialDay.Builder
    public final SpecialDay.Builder setDate(LocalDate r2) {
        if (r2 == null) goto L6;
        this.zza = r2;
        return this;
    L6:
        throw new NullPointerException("Null date");
    }

    @Override // com.google.android.libraries.places.api.model.SpecialDay.Builder
    public final SpecialDay.Builder setExceptional(boolean r1) {
        this.zzb = r1;
        this.zzc = 1;
        return this;
    }
}
