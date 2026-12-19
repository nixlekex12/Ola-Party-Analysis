package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "PointOfInterestCreator")
@SafeParcelable.Reserved({1})
public final class PointOfInterest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PointOfInterest> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    public final LatLng latLng;

    @SafeParcelable.Field(id = 4)
    public final String name;

    @SafeParcelable.Field(id = 3)
    public final String placeId;

    static {
        CREATOR = new zzj();
    }

    @SafeParcelable.Constructor
    public PointOfInterest(@SafeParcelable.Param(id = 2) LatLng r1, @SafeParcelable.Param(id = 3) String r2, @SafeParcelable.Param(id = 4) String r3) {
        this.latLng = r1;
        this.placeId = r2;
        this.name = r3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, this.latLng, r6, false);
        SafeParcelWriter.writeString(r5, 3, this.placeId, false);
        SafeParcelWriter.writeString(r5, 4, this.name, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
