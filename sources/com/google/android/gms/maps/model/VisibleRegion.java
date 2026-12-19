package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "VisibleRegionCreator")
@SafeParcelable.Reserved({1})
public final class VisibleRegion extends AbstractSafeParcelable {
    public static final Parcelable.Creator<VisibleRegion> CREATOR = null;

    @SafeParcelable.Field(id = 4)
    public final LatLng farLeft;

    @SafeParcelable.Field(id = 5)
    public final LatLng farRight;

    @SafeParcelable.Field(id = 6)
    public final LatLngBounds latLngBounds;

    @SafeParcelable.Field(id = 2)
    public final LatLng nearLeft;

    @SafeParcelable.Field(id = 3)
    public final LatLng nearRight;

    static {
        CREATOR = new zzv();
    }

    @SafeParcelable.Constructor
    public VisibleRegion(@SafeParcelable.Param(id = 2) LatLng r1, @SafeParcelable.Param(id = 3) LatLng r2, @SafeParcelable.Param(id = 4) LatLng r3, @SafeParcelable.Param(id = 5) LatLng r4, @SafeParcelable.Param(id = 6) LatLngBounds r5) {
        this.nearLeft = r1;
        this.nearRight = r2;
        this.farLeft = r3;
        this.farRight = r4;
        this.latLngBounds = r5;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof VisibleRegion) == true) goto L8;
        return false;
    L8:
        VisibleRegion r6 = (VisibleRegion) r5;
        if (this.nearLeft.equals(r6.nearLeft) == true) goto L11;
    L19:
        return false;
    L11:
        if (this.nearRight.equals(r6.nearRight) == false) goto L19;
        if (this.farLeft.equals(r6.farLeft) == false) goto L19;
        if (this.farRight.equals(r6.farRight) == false) goto L19;
        if (this.latLngBounds.equals(r6.latLngBounds) == false) goto L19;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.nearLeft, this.nearRight, this.farLeft, this.farRight, this.latLngBounds});
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("nearLeft", this.nearLeft).add("nearRight", this.nearRight).add("farLeft", this.farLeft).add("farRight", this.farRight).add("latLngBounds", this.latLngBounds).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, this.nearLeft, r6, false);
        SafeParcelWriter.writeParcelable(r5, 3, this.nearRight, r6, false);
        SafeParcelWriter.writeParcelable(r5, 4, this.farLeft, r6, false);
        SafeParcelWriter.writeParcelable(r5, 5, this.farRight, r6, false);
        SafeParcelWriter.writeParcelable(r5, 6, this.latLngBounds, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
