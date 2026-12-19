package com.google.android.libraries.places.api.net;

import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.LocationBias;
import com.google.android.libraries.places.api.model.LocationRestriction;
import com.google.android.libraries.places.api.model.TypeFilter;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzk extends FindAutocompletePredictionsRequest {
    private final String zza;
    private final LocationBias zzb;
    private final LocationRestriction zzc;
    private final LatLng zzd;
    private final List zze;
    private final AutocompleteSessionToken zzf;
    private final TypeFilter zzg;
    private final List zzh;
    private final CancellationToken zzi;

    /* synthetic */ zzk(String r1, LocationBias r2, LocationRestriction r3, LatLng r4, List r5, AutocompleteSessionToken r6, TypeFilter r7, List r8, CancellationToken r9, zzj r10) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FindAutocompletePredictionsRequest) == false) goto L61;
        FindAutocompletePredictionsRequest r6 = (FindAutocompletePredictionsRequest) r5;
        String r1 = this.zza;
        if (r1 != null) goto L13;
        if (r6.getQuery() != null) goto L61;
    L14:
        LocationBias r2 = this.zzb;
        if (r2 != null) goto L20;
        if (r6.getLocationBias() != null) goto L61;
    L21:
        LocationRestriction r3 = this.zzc;
        if (r3 != null) goto L27;
        if (r6.getLocationRestriction() != null) goto L61;
    L28:
        LatLng r4 = this.zzd;
        if (r4 != null) goto L34;
        if (r6.getOrigin() != null) goto L61;
    L36:
        if (this.zze.equals(r6.getCountries()) == false) goto L61;
        AutocompleteSessionToken r7 = this.zzf;
        if (r7 != null) goto L43;
        if (r6.getSessionToken() != null) goto L61;
    L44:
        TypeFilter r8 = this.zzg;
        if (r8 != null) goto L50;
        if (r6.getTypeFilter() != null) goto L61;
    L52:
        if (this.zzh.equals(r6.getTypesFilter()) == false) goto L61;
        CancellationToken r9 = this.zzi;
        CancellationToken r10 = r6.getCancellationToken();
        if (r9 != null) goto L58;
        if (r10 != null) goto L61;
    L60:
        return true;
    L58:
        if (r9.equals(r10) == true) goto L60;
    L50:
        if (r8.equals(r6.getTypeFilter()) == false) goto L61;
    L43:
        if (r7.equals(r6.getSessionToken()) == false) goto L61;
    L34:
        if (r4.equals(r6.getOrigin()) == false) goto L61;
    L27:
        if (r3.equals(r6.getLocationRestriction()) == false) goto L61;
    L20:
        if (r2.equals(r6.getLocationBias()) == false) goto L61;
    L13:
        if (r1.equals(r6.getQuery()) == true) goto L14;
    L61:
        return false;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest, com.google.android.libraries.places.internal.zzgl
    @Nullable
    public final CancellationToken getCancellationToken() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    public final List<String> getCountries() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @Nullable
    public final LocationBias getLocationBias() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @Nullable
    public final LocationRestriction getLocationRestriction() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @Nullable
    public final LatLng getOrigin() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @Nullable
    public final String getQuery() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @Nullable
    public final AutocompleteSessionToken getSessionToken() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    @Nullable
    @Deprecated
    public final TypeFilter getTypeFilter() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsRequest
    public final List<String> getTypesFilter() {
        return this.zzh;
    }

    public final int hashCode() {
        String r0 = this.zza;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        LocationBias r3 = this.zzb;
        if (r3 != null) goto L9;
        int r4 = 0;
    L10:
        int r5 = r2 ^ 1000003;
        LocationRestriction r6 = this.zzc;
        if (r6 != null) goto L13;
        int r7 = 0;
    L14:
        int r8 = ((((r5 * 1000003) ^ r4) * 1000003) ^ r7) * 1000003;
        LatLng r9 = this.zzd;
        if (r9 != null) goto L17;
        int r10 = 0;
    L18:
        int r11 = (((r8 ^ r10) * 1000003) ^ this.zze.hashCode()) * 1000003;
        AutocompleteSessionToken r12 = this.zzf;
        if (r12 != null) goto L21;
        int r13 = 0;
    L22:
        int r14 = (r11 ^ r13) * 1000003;
        TypeFilter r15 = this.zzg;
        if (r15 != null) goto L25;
        int r16 = 0;
    L26:
        int r17 = (((r14 ^ r16) * 1000003) ^ this.zzh.hashCode()) * 1000003;
        CancellationToken r18 = this.zzi;
        if (r18 == null) goto L31;
        r1 = r18.hashCode();
    L31:
        return r17 ^ r1;
    L25:
        r16 = r15.hashCode();
        goto L26
    L21:
        r13 = r12.hashCode();
        goto L22
    L17:
        r10 = r9.hashCode();
        goto L18
    L13:
        r7 = r6.hashCode();
        goto L14
    L9:
        r4 = r3.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final String toString() {
        return "FindAutocompletePredictionsRequest{query=" + this.zza + ", locationBias=" + String.valueOf(this.zzb) + ", locationRestriction=" + String.valueOf(this.zzc) + ", origin=" + String.valueOf(this.zzd) + ", countries=" + this.zze.toString() + ", sessionToken=" + String.valueOf(this.zzf) + ", typeFilter=" + String.valueOf(this.zzg) + ", typesFilter=" + this.zzh.toString() + ", cancellationToken=" + String.valueOf(this.zzi) + "}";
    }
}
