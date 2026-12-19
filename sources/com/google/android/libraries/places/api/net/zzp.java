package com.google.android.libraries.places.api.net;

import com.google.android.libraries.places.api.model.PlaceLikelihood;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzp extends FindCurrentPlaceResponse {
    private final List zza;

    zzp(List r2) {
        if (r2 == null) goto L7;
        this.zza = r2;
        return;
    L7:
        throw new NullPointerException("Null placeLikelihoods");
    }

    public final boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof FindCurrentPlaceResponse) == true) goto L8;
        return false;
    L8:
        return this.zza.equals(((FindCurrentPlaceResponse) r2).getPlaceLikelihoods());
    }

    @Override // com.google.android.libraries.places.api.net.FindCurrentPlaceResponse
    public final List<PlaceLikelihood> getPlaceLikelihoods() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "FindCurrentPlaceResponse{placeLikelihoods=" + this.zza.toString() + "}";
    }
}
