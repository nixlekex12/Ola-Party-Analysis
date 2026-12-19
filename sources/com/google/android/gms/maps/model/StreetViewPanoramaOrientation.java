package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "StreetViewPanoramaOrientationCreator")
@SafeParcelable.Reserved({1})
public class StreetViewPanoramaOrientation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOrientation> CREATOR = null;

    @SafeParcelable.Field(id = 3)
    public final float bearing;

    @SafeParcelable.Field(id = 2)
    public final float tilt;

    public static final class Builder {
        public float bearing;
        public float tilt;

        public Builder() {
        }

        public Builder(@NonNull StreetViewPanoramaOrientation r2) {
            Preconditions.checkNotNull(r2, "StreetViewPanoramaOrientation");
            this.bearing = r2.bearing;
            this.tilt = r2.tilt;
        }

        public final Builder bearing(float r1) {
            this.bearing = r1;
            return this;
        }

        public final StreetViewPanoramaOrientation build() {
            return new StreetViewPanoramaOrientation(this.tilt, this.bearing);
        }

        public final Builder tilt(float r1) {
            this.tilt = r1;
            return this;
        }
    }

    static {
        CREATOR = new zzp();
    }

    @SafeParcelable.Constructor
    public StreetViewPanoramaOrientation(@SafeParcelable.Param(id = 2) float r6, @SafeParcelable.Param(id = 3) float r7) {
        if ((-90.0f) <= r6) goto L5;
    L7:
        boolean r0 = false;
    L8:
        StringBuilder r2 = new StringBuilder(62);
        r2.append("Tilt needs to be between -90 and 90 inclusive: ");
        r2.append(r6);
        Preconditions.checkArgument(r0, r2.toString());
        this.tilt = r6 + 0.0f;
        if (r7 > 0.0d) goto L11;
        r7 = (r7 % 360.0f) + 360.0f;
    L11:
        this.bearing = r7 % 360.0f;
        return;
    L5:
        if (r6 > 90.0f) goto L7;
        r0 = true;
        goto L8
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Builder builder(@NonNull StreetViewPanoramaOrientation r1) {
        return new Builder(r1);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof StreetViewPanoramaOrientation) == true) goto L8;
        return false;
    L8:
        StreetViewPanoramaOrientation r6 = (StreetViewPanoramaOrientation) r5;
        if (Float.floatToIntBits(this.tilt) == Float.floatToIntBits(r6.tilt)) goto L11;
    L13:
        return false;
    L11:
        if (Float.floatToIntBits(this.bearing) != Float.floatToIntBits(r6.bearing)) goto L13;
        return true;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Float.valueOf(this.tilt), Float.valueOf(this.bearing)});
    }

    public String toString() {
        return Objects.toStringHelper(this).add("tilt", Float.valueOf(this.tilt)).add("bearing", Float.valueOf(this.bearing)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeFloat(r3, 2, this.tilt);
        SafeParcelWriter.writeFloat(r3, 3, this.bearing);
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }
}
