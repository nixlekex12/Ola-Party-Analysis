package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "StreetViewPanoramaLocationCreator")
@SafeParcelable.Reserved({1})
public class StreetViewPanoramaLocation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaLocation> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    public final StreetViewPanoramaLink[] links;

    @SafeParcelable.Field(id = 4)
    public final String panoId;

    @SafeParcelable.Field(id = 3)
    public final LatLng position;

    static {
        CREATOR = new zzo();
    }

    @SafeParcelable.Constructor
    public StreetViewPanoramaLocation(@SafeParcelable.Param(id = 2) StreetViewPanoramaLink[] r1, @SafeParcelable.Param(id = 3) LatLng r2, @SafeParcelable.Param(id = 4) String r3) {
        this.links = r1;
        this.position = r2;
        this.panoId = r3;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof StreetViewPanoramaLocation) == true) goto L8;
        return false;
    L8:
        StreetViewPanoramaLocation r6 = (StreetViewPanoramaLocation) r5;
        if (this.panoId.equals(r6.panoId) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.position.equals(r6.position) == false) goto L13;
        return true;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.position, this.panoId});
    }

    public String toString() {
        return Objects.toStringHelper(this).add("panoId", this.panoId).add("position", this.position.toString()).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeTypedArray(r5, 2, this.links, r6, false);
        SafeParcelWriter.writeParcelable(r5, 3, this.position, r6, false);
        SafeParcelWriter.writeString(r5, 4, this.panoId, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
