package com.google.android.libraries.places.api.net;

import androidx.annotation.Nullable;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzo extends FindCurrentPlaceRequest {
    private final List zza;
    private final CancellationToken zzb;

    /* synthetic */ zzo(List r1, CancellationToken r2, zzn r3) {
        this.zza = r1;
        this.zzb = r2;
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FindCurrentPlaceRequest) == false) goto L17;
        FindCurrentPlaceRequest r6 = (FindCurrentPlaceRequest) r5;
        if (this.zza.equals(r6.getPlaceFields()) == false) goto L17;
        CancellationToken r1 = this.zzb;
        CancellationToken r7 = r6.getCancellationToken();
        if (r1 != null) goto L14;
        if (r7 != null) goto L17;
    L16:
        return true;
    L14:
        if (r1.equals(r7) == true) goto L16;
    L17:
        return false;
    }

    @Override // com.google.android.libraries.places.api.net.FindCurrentPlaceRequest, com.google.android.libraries.places.internal.zzgl
    @Nullable
    public final CancellationToken getCancellationToken() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.net.FindCurrentPlaceRequest
    public final List<Place.Field> getPlaceFields() {
        return this.zza;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        CancellationToken r2 = this.zzb;
        if (r2 != null) goto L5;
        int r3 = 0;
    L7:
        return (r0 * 1000003) ^ r3;
    L5:
        r3 = r2.hashCode();
        goto L7
    }

    public final String toString() {
        return "FindCurrentPlaceRequest{placeFields=" + this.zza.toString() + ", cancellationToken=" + String.valueOf(this.zzb) + "}";
    }
}
