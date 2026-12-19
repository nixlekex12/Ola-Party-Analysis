package com.google.android.libraries.places.api.model;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes3.dex */
final class zzx extends zzbv {
    private LatLng zza;
    private LatLng zzb;

    zzx() {
    }

    @Override // com.google.android.libraries.places.api.model.zzbv
    final zzbv zza(LatLng r2) {
        if (r2 == null) goto L6;
        this.zzb = r2;
        return this;
    L6:
        throw new NullPointerException("Null northeast");
    }

    final zzbv zzb(LatLng r2) {
        if (r2 == null) goto L6;
        this.zza = r2;
        return this;
    L6:
        throw new NullPointerException("Null southwest");
    }

    @Override // com.google.android.libraries.places.api.model.zzbv
    final RectangularBounds zzc() {
        LatLng r0 = this.zza;
        if (r0 == null) goto L9;
        LatLng r1 = this.zzb;
        if (r1 == null) goto L9;
        return new zzbe(r0, r1);
    L9:
        StringBuilder r2 = new StringBuilder();
        if (this.zza != null) goto L13;
        r2.append(" southwest");
    L13:
        if (this.zzb != null) goto L16;
        r2.append(" northeast");
    L16:
        throw new IllegalStateException("Missing required properties:".concat(r2.toString()));
    }
}
