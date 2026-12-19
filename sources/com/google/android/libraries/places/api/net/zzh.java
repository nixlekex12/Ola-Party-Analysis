package com.google.android.libraries.places.api.net;

import com.google.android.libraries.places.api.model.Place;

/* JADX INFO: loaded from: classes3.dex */
final class zzh extends FetchPlaceResponse {
    private final Place zza;

    zzh(Place r2) {
        if (r2 == null) goto L7;
        this.zza = r2;
        return;
    L7:
        throw new NullPointerException("Null place");
    }

    public final boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof FetchPlaceResponse) == true) goto L8;
        return false;
    L8:
        return this.zza.equals(((FetchPlaceResponse) r2).getPlace());
    }

    @Override // com.google.android.libraries.places.api.net.FetchPlaceResponse
    public final Place getPlace() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "FetchPlaceResponse{place=" + this.zza.toString() + "}";
    }
}
