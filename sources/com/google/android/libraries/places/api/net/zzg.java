package com.google.android.libraries.places.api.net;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzg extends FetchPlaceRequest {
    private final String zza;
    private final List zzb;
    private final AutocompleteSessionToken zzc;
    private final CancellationToken zzd;

    /* synthetic */ zzg(String r1, List r2, AutocompleteSessionToken r3, CancellationToken r4, zzf r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FetchPlaceRequest) == false) goto L26;
        FetchPlaceRequest r6 = (FetchPlaceRequest) r5;
        if (this.zza.equals(r6.getPlaceId()) == false) goto L26;
        if (this.zzb.equals(r6.getPlaceFields()) == false) goto L26;
        AutocompleteSessionToken r1 = this.zzc;
        if (r1 != null) goto L17;
        if (r6.getSessionToken() != null) goto L26;
    L18:
        CancellationToken r2 = this.zzd;
        CancellationToken r7 = r6.getCancellationToken();
        if (r2 != null) goto L23;
        if (r7 != null) goto L26;
    L25:
        return true;
    L23:
        if (r2.equals(r7) == true) goto L25;
    L17:
        if (r1.equals(r6.getSessionToken()) == true) goto L18;
    L26:
        return false;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPlaceRequest, com.google.android.libraries.places.internal.zzgl
    @Nullable
    public final CancellationToken getCancellationToken() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPlaceRequest
    public final List<Place.Field> getPlaceFields() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPlaceRequest
    public final String getPlaceId() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPlaceRequest
    @Nullable
    public final AutocompleteSessionToken getSessionToken() {
        return this.zzc;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        int r1 = r0 * 1000003;
        int r2 = r1 ^ this.zzb.hashCode();
        AutocompleteSessionToken r3 = this.zzc;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = ((r2 * 1000003) ^ r5) * 1000003;
        CancellationToken r7 = this.zzd;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 ^ r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "FetchPlaceRequest{placeId=" + this.zza + ", placeFields=" + this.zzb.toString() + ", sessionToken=" + String.valueOf(this.zzc) + ", cancellationToken=" + String.valueOf(this.zzd) + "}";
    }
}
