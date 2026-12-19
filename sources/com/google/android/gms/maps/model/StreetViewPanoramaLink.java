package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "StreetViewPanoramaLinkCreator")
@SafeParcelable.Reserved({1})
public class StreetViewPanoramaLink extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaLink> CREATOR = null;

    @SafeParcelable.Field(id = 3)
    public final float bearing;

    @SafeParcelable.Field(id = 2)
    public final String panoId;

    static {
        CREATOR = new zzn();
    }

    @SafeParcelable.Constructor
    public StreetViewPanoramaLink(@SafeParcelable.Param(id = 2) String r6, @SafeParcelable.Param(id = 3) float r7) {
        this.panoId = r6;
        if (r7 > 0.0d) goto L5;
        r7 = (r7 % 360.0f) + 360.0f;
    L5:
        this.bearing = r7 % 360.0f;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof StreetViewPanoramaLink) == true) goto L8;
        return false;
    L8:
        StreetViewPanoramaLink r6 = (StreetViewPanoramaLink) r5;
        if (this.panoId.equals(r6.panoId) == true) goto L11;
    L13:
        return false;
    L11:
        if (Float.floatToIntBits(this.bearing) != Float.floatToIntBits(r6.bearing)) goto L13;
        return true;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{this.panoId, Float.valueOf(this.bearing)});
    }

    public String toString() {
        return Objects.toStringHelper(this).add("panoId", this.panoId).add("bearing", Float.valueOf(this.bearing)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeString(r4, 2, this.panoId, false);
        SafeParcelWriter.writeFloat(r4, 3, this.bearing);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
