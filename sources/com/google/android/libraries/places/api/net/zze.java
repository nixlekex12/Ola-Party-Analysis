package com.google.android.libraries.places.api.net;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.AutocompleteSessionToken;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zze extends FetchPlaceRequest.Builder {
    private String zza;
    private List zzb;
    private AutocompleteSessionToken zzc;
    private CancellationToken zzd;

    zze() {
    }

    @Override // com.google.android.libraries.places.api.net.FetchPlaceRequest.Builder
    @Nullable
    public final CancellationToken getCancellationToken() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPlaceRequest.Builder
    @Nullable
    public final AutocompleteSessionToken getSessionToken() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPlaceRequest.Builder
    public final FetchPlaceRequest.Builder setCancellationToken(@Nullable CancellationToken r1) {
        this.zzd = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPlaceRequest.Builder
    public final FetchPlaceRequest.Builder setSessionToken(@Nullable AutocompleteSessionToken r1) {
        this.zzc = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.net.FetchPlaceRequest.Builder
    final FetchPlaceRequest.Builder zza(List r2) {
        if (r2 == null) goto L6;
        this.zzb = r2;
        return this;
    L6:
        throw new NullPointerException("Null placeFields");
    }

    final FetchPlaceRequest.Builder zzb(String r2) {
        if (r2 == null) goto L6;
        this.zza = r2;
        return this;
    L6:
        throw new NullPointerException("Null placeId");
    }

    @Override // com.google.android.libraries.places.api.net.FetchPlaceRequest.Builder
    final FetchPlaceRequest zzc() {
        String r1 = this.zza;
        if (r1 == null) goto L9;
        List r2 = this.zzb;
        if (r2 == null) goto L9;
        return new zzg(r1, r2, this.zzc, this.zzd, null);
    L9:
        StringBuilder r0 = new StringBuilder();
        if (this.zza != null) goto L13;
        r0.append(" placeId");
    L13:
        if (this.zzb != null) goto L16;
        r0.append(" placeFields");
    L16:
        throw new IllegalStateException("Missing required properties:".concat(r0.toString()));
    }
}
