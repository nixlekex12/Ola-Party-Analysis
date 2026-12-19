package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LatLngCreator")
@SafeParcelable.Reserved({1})
public final class LatLng extends AbstractSafeParcelable implements ReflectedParcelable {

    @KeepForSdk
    public static final Parcelable.Creator<LatLng> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    public final double latitude;

    @SafeParcelable.Field(id = 3)
    public final double longitude;

    static {
        CREATOR = new zzf();
    }

    @SafeParcelable.Constructor
    public LatLng(@SafeParcelable.Param(id = 2) double r6, @SafeParcelable.Param(id = 3) double r8) {
        if ((-180.0d) <= r8) goto L5;
    L7:
        r8 = ((((r8 - 180.0d) % 360.0d) + 360.0d) % 360.0d) - 180.0d;
    L8:
        this.longitude = r8;
        this.latitude = Math.max(-90.0d, Math.min(90.0d, r6));
        return;
    L5:
        if (r8 >= 180.0d) goto L7;
        goto L7
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof LatLng) == true) goto L8;
        return false;
    L8:
        LatLng r9 = (LatLng) r8;
        if (Double.doubleToLongBits(this.latitude) == Double.doubleToLongBits(r9.latitude)) goto L11;
    L13:
        return false;
    L11:
        if (Double.doubleToLongBits(this.longitude) != Double.doubleToLongBits(r9.longitude)) goto L13;
        return true;
    }

    public final int hashCode() {
        long r0 = Double.doubleToLongBits(this.latitude);
        int r1 = ((int) (r0 ^ (r0 >>> 32))) + 31;
        long r3 = Double.doubleToLongBits(this.longitude);
        return (r1 * 31) + ((int) (r3 ^ (r3 >>> 32)));
    }

    public final String toString() {
        double r0 = this.latitude;
        double r2 = this.longitude;
        StringBuilder r4 = new StringBuilder(60);
        r4.append("lat/lng: (");
        r4.append(r0);
        r4.append(",");
        r4.append(r2);
        r4.append(")");
        return r4.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeDouble(r4, 2, this.latitude);
        SafeParcelWriter.writeDouble(r4, 3, this.longitude);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }
}
