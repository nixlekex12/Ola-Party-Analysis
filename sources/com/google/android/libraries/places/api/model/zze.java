package com.google.android.libraries.places.api.model;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class zze extends AutocompletePrediction {
    private final String zza;
    private final Integer zzb;
    private final List zzc;
    private final String zzd;
    private final String zze;
    private final String zzf;
    private final List zzg;
    private final List zzh;
    private final List zzi;

    zze(String r1, @Nullable Integer r2, List r3, String r4, String r5, String r6, @Nullable List r7, @Nullable List r8, @Nullable List r9) {
        if (r1 == null) goto L23;
        this.zza = r1;
        this.zzb = r2;
        if (r3 == null) goto L21;
        this.zzc = r3;
        if (r4 == null) goto L19;
        this.zzd = r4;
        if (r5 == null) goto L17;
        this.zze = r5;
        if (r6 == null) goto L15;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        return;
    L15:
        throw new NullPointerException("Null secondaryText");
    L17:
        throw new NullPointerException("Null primaryText");
    L19:
        throw new NullPointerException("Null fullText");
    L21:
        throw new NullPointerException("Null placeTypes");
    L23:
        throw new NullPointerException("Null placeId");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AutocompletePrediction) == false) goto L46;
        AutocompletePrediction r6 = (AutocompletePrediction) r5;
        if (this.zza.equals(r6.getPlaceId()) == false) goto L46;
        Integer r1 = this.zzb;
        if (r1 != null) goto L15;
        if (r6.getDistanceMeters() != null) goto L46;
    L17:
        if (this.zzc.equals(r6.getPlaceTypes()) == false) goto L46;
        if (this.zzd.equals(r6.zza()) == false) goto L46;
        if (this.zze.equals(r6.zzb()) == false) goto L46;
        if (this.zzf.equals(r6.zzc()) == false) goto L46;
        List r2 = this.zzg;
        if (r2 != null) goto L30;
        if (r6.zzd() != null) goto L46;
    L31:
        List r3 = this.zzh;
        if (r3 != null) goto L37;
        if (r6.zze() != null) goto L46;
    L38:
        List r4 = this.zzi;
        List r7 = r6.zzf();
        if (r4 != null) goto L43;
        if (r7 != null) goto L46;
    L45:
        return true;
    L43:
        if (r4.equals(r7) == true) goto L45;
    L37:
        if (r3.equals(r6.zze()) == false) goto L46;
    L30:
        if (r2.equals(r6.zzd()) == false) goto L46;
    L15:
        if (r1.equals(r6.getDistanceMeters()) == true) goto L17;
    L46:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    @Nullable
    public final Integer getDistanceMeters() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public final String getPlaceId() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    public final List<Place.Type> getPlaceTypes() {
        return this.zzc;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        Integer r2 = this.zzb;
        int r3 = 0;
        if (r2 != null) goto L5;
        int r4 = 0;
    L6:
        int r1 = ((((((((((r0 * 1000003) ^ r4) * 1000003) ^ this.zzc.hashCode()) * 1000003) ^ this.zzd.hashCode()) * 1000003) ^ this.zze.hashCode()) * 1000003) ^ this.zzf.hashCode()) * 1000003;
        List r5 = this.zzg;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (r1 ^ r6) * 1000003;
        List r8 = this.zzh;
        if (r8 != null) goto L13;
        int r9 = 0;
    L14:
        int r10 = (r7 ^ r9) * 1000003;
        List r11 = this.zzi;
        if (r11 == null) goto L19;
        r3 = r11.hashCode();
    L19:
        return r10 ^ r3;
    L13:
        r9 = r8.hashCode();
        goto L14
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r4 = r2.hashCode();
        goto L6
    }

    public final String toString() {
        return "AutocompletePrediction{placeId=" + this.zza + ", distanceMeters=" + this.zzb + ", placeTypes=" + this.zzc.toString() + ", fullText=" + this.zzd + ", primaryText=" + this.zze + ", secondaryText=" + this.zzf + ", fullTextMatchedSubstrings=" + String.valueOf(this.zzg) + ", primaryTextMatchedSubstrings=" + String.valueOf(this.zzh) + ", secondaryTextMatchedSubstrings=" + String.valueOf(this.zzi) + "}";
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    final String zza() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    final String zzb() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    final String zzc() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    @Nullable
    final List zzd() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    @Nullable
    final List zze() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.api.model.AutocompletePrediction
    @Nullable
    final List zzf() {
        return this.zzi;
    }
}
