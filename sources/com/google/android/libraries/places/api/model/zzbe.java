package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes3.dex */
final class zzbe extends zzy {
    public static final Parcelable.Creator<zzbe> CREATOR = null;

    static {
        CREATOR = new zzbd();
    }

    zzbe(LatLng r1, LatLng r2) {
        super(r1, r2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r2, int r3) {
        r2.writeParcelable(getSouthwest(), r3);
        r2.writeParcelable(getNortheast(), r3);
    }
}
