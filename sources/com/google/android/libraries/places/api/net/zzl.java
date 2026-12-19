package com.google.android.libraries.places.api.net;

import com.google.android.libraries.places.api.model.AutocompletePrediction;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzl extends FindAutocompletePredictionsResponse {
    private final List zza;

    zzl(List r2) {
        if (r2 == null) goto L7;
        this.zza = r2;
        return;
    L7:
        throw new NullPointerException("Null autocompletePredictions");
    }

    public final boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof FindAutocompletePredictionsResponse) == true) goto L8;
        return false;
    L8:
        return this.zza.equals(((FindAutocompletePredictionsResponse) r2).getAutocompletePredictions());
    }

    @Override // com.google.android.libraries.places.api.net.FindAutocompletePredictionsResponse
    public final List<AutocompletePrediction> getAutocompletePredictions() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "FindAutocompletePredictionsResponse{autocompletePredictions=" + this.zza.toString() + "}";
    }
}
