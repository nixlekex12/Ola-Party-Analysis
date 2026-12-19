package com.google.android.libraries.places.api.model;

import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzy extends RectangularBounds {
    private final LatLng zza;
    private final LatLng zzb;

    zzy(LatLng r1, LatLng r2) {
        if (r1 == null) goto L11;
        this.zza = r1;
        if (r2 == null) goto L9;
        this.zzb = r2;
        return;
    L9:
        throw new NullPointerException("Null northeast");
    L11:
        throw new NullPointerException("Null southwest");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RectangularBounds) == false) goto L12;
        RectangularBounds r6 = (RectangularBounds) r5;
        if (this.zza.equals(r6.getSouthwest()) == false) goto L12;
        if (this.zzb.equals(r6.getNortheast()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.RectangularBounds
    public final LatLng getNortheast() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.RectangularBounds
    public final LatLng getSouthwest() {
        return this.zza;
    }

    public final int hashCode() {
        int r0 = this.zza.hashCode() ^ 1000003;
        int r1 = r0 * 1000003;
        return r1 ^ this.zzb.hashCode();
    }

    public final String toString() {
        return "RectangularBounds{southwest=" + this.zza.toString() + ", northeast=" + this.zzb.toString() + "}";
    }
}
