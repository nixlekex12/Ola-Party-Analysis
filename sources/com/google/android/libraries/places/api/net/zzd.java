package com.google.android.libraries.places.api.net;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes3.dex */
final class zzd extends FetchPhotoResponse {
    private final Bitmap zza;

    zzd(Bitmap r2) {
        if (r2 == null) goto L7;
        this.zza = r2;
        return;
    L7:
        throw new NullPointerException("Null bitmap");
    }

    public final boolean equals(Object r2) {
        if (r2 != this) goto L6;
        return true;
    L6:
        if ((r2 instanceof FetchPhotoResponse) == true) goto L8;
        return false;
    L8:
        return this.zza.equals(((FetchPhotoResponse) r2).getBitmap());
    }

    @Override // com.google.android.libraries.places.api.net.FetchPhotoResponse
    public final Bitmap getBitmap() {
        return this.zza;
    }

    public final int hashCode() {
        return this.zza.hashCode() ^ 1000003;
    }

    public final String toString() {
        return "FetchPhotoResponse{bitmap=" + this.zza.toString() + "}";
    }
}
