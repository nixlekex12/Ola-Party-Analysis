package com.google.android.libraries.places.api.model;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzd extends AutocompletePrediction.Builder {
    private String zza;
    private Integer zzb;
    private List zzc;
    private String zzd;
    private String zze;
    private String zzf;
    private List zzg;
    private List zzh;
    private List zzi;

    zzd() {
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    @Nullable
    public final Integer getDistanceMeters() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    public final String getFullText() {
        String r0 = this.zzd;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"fullText\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    public final List<Place.Type> getPlaceTypes() {
        List<Place.Type> r0 = this.zzc;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"placeTypes\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    public final String getPrimaryText() {
        String r0 = this.zze;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"primaryText\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    public final String getSecondaryText() {
        String r0 = this.zzf;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"secondaryText\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    public final AutocompletePrediction.Builder setDistanceMeters(@Nullable Integer r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    public final AutocompletePrediction.Builder setFullText(String r2) {
        if (r2 == null) goto L6;
        this.zzd = r2;
        return this;
    L6:
        throw new NullPointerException("Null fullText");
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    public final AutocompletePrediction.Builder setPlaceTypes(List<Place.Type> r2) {
        if (r2 == null) goto L6;
        this.zzc = r2;
        return this;
    L6:
        throw new NullPointerException("Null placeTypes");
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    public final AutocompletePrediction.Builder setPrimaryText(String r2) {
        if (r2 == null) goto L6;
        this.zze = r2;
        return this;
    L6:
        throw new NullPointerException("Null primaryText");
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    public final AutocompletePrediction.Builder setSecondaryText(String r2) {
        if (r2 == null) goto L6;
        this.zzf = r2;
        return this;
    L6:
        throw new NullPointerException("Null secondaryText");
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    public final AutocompletePrediction.Builder zza(@Nullable List r1) {
        this.zzg = r1;
        return this;
    }

    final AutocompletePrediction.Builder zzb(String r2) {
        if (r2 == null) goto L6;
        this.zza = r2;
        return this;
    L6:
        throw new NullPointerException("Null placeId");
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    public final AutocompletePrediction.Builder zzc(@Nullable List r1) {
        this.zzh = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    public final AutocompletePrediction.Builder zzd(@Nullable List r1) {
        this.zzi = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction.Builder
    final AutocompletePrediction zze() {
        String r1 = this.zza;
        if (r1 == null) goto L15;
        List r3 = this.zzc;
        if (r3 == null) goto L15;
        String r4 = this.zzd;
        if (r4 == null) goto L15;
        String r5 = this.zze;
        if (r5 == null) goto L15;
        String r6 = this.zzf;
        if (r6 == null) goto L15;
        return new zzai(r1, this.zzb, r3, r4, r5, r6, this.zzg, this.zzh, this.zzi);
    L15:
        StringBuilder r0 = new StringBuilder();
        if (this.zza != null) goto L19;
        r0.append(" placeId");
    L19:
        if (this.zzc != null) goto L22;
        r0.append(" placeTypes");
    L22:
        if (this.zzd != null) goto L25;
        r0.append(" fullText");
    L25:
        if (this.zze != null) goto L28;
        r0.append(" primaryText");
    L28:
        if (this.zzf != null) goto L31;
        r0.append(" secondaryText");
    L31:
        throw new IllegalStateException("Missing required properties:".concat(r0.toString()));
    }
}
