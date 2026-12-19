package com.google.android.libraries.places.api.model;

import androidx.annotation.RecentlyNonNull;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class RectangularBounds implements LocationBias, LocationRestriction {
    public RectangularBounds() {
    }

    @RecentlyNonNull
    public static RectangularBounds newInstance(@RecentlyNonNull LatLng r1, @RecentlyNonNull LatLng r2) {
        return newInstance(new LatLngBounds(r1, r2));
    }

    @RecentlyNonNull
    public static RectangularBounds newInstance(@RecentlyNonNull LatLngBounds r2) {
        zzx r0 = new zzx();
        r0.zzb(r2.southwest);
        r0.zza(r2.northeast);
        return r0.zzc();
    }

    @RecentlyNonNull
    public abstract LatLng getNortheast();

    @RecentlyNonNull
    public abstract LatLng getSouthwest();
}
