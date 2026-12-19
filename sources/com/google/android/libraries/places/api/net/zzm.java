package com.google.android.libraries.places.api.net;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.CancellationToken;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzm extends FindCurrentPlaceRequest.Builder {
    private List zza;
    private CancellationToken zzb;

    zzm() {
    }

    @Override // com.google.android.libraries.places.api.net.FindCurrentPlaceRequest.Builder
    @Nullable
    public final CancellationToken getCancellationToken() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.net.FindCurrentPlaceRequest.Builder
    public final FindCurrentPlaceRequest.Builder setCancellationToken(@Nullable CancellationToken r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.net.FindCurrentPlaceRequest.Builder
    final FindCurrentPlaceRequest.Builder zza(List r2) {
        if (r2 == null) goto L6;
        this.zza = r2;
        return this;
    L6:
        throw new NullPointerException("Null placeFields");
    }

    @Override // com.google.android.libraries.places.api.net.FindCurrentPlaceRequest.Builder
    final FindCurrentPlaceRequest zzb() {
        List r0 = this.zza;
        if (r0 == null) goto L7;
        return new zzo(r0, this.zzb, null);
    L7:
        throw new IllegalStateException("Missing required properties: placeFields");
    }
}
