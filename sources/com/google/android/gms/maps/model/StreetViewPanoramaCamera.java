package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "StreetViewPanoramaCameraCreator")
@SafeParcelable.Reserved({1})
public class StreetViewPanoramaCamera extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaCamera> CREATOR = null;

    @SafeParcelable.Field(id = 4)
    public final float bearing;

    @SafeParcelable.Field(id = 3)
    public final float tilt;

    @SafeParcelable.Field(id = 2)
    public final float zoom;

    @NonNull
    private final StreetViewPanoramaOrientation zzeg;

    public static final class Builder {
        public float bearing;
        public float tilt;
        public float zoom;

        public Builder() {
        }

        public Builder(@NonNull StreetViewPanoramaCamera r2) {
            Preconditions.checkNotNull(r2, "StreetViewPanoramaCamera");
            this.zoom = r2.zoom;
            this.bearing = r2.bearing;
            this.tilt = r2.tilt;
        }

        public final Builder bearing(float r1) {
            this.bearing = r1;
            return this;
        }

        public final StreetViewPanoramaCamera build() {
            return new StreetViewPanoramaCamera(this.zoom, this.tilt, this.bearing);
        }

        public final Builder orientation(StreetViewPanoramaOrientation r2) {
            Preconditions.checkNotNull(r2, "StreetViewPanoramaOrientation");
            this.tilt = r2.tilt;
            this.bearing = r2.bearing;
            return this;
        }

        public final Builder tilt(float r1) {
            this.tilt = r1;
            return this;
        }

        public final Builder zoom(float r1) {
            this.zoom = r1;
            return this;
        }
    }

    static {
        CREATOR = new zzm();
    }

    @SafeParcelable.Constructor
    public StreetViewPanoramaCamera(@SafeParcelable.Param(id = 2) float r7, @SafeParcelable.Param(id = 3) float r8, @SafeParcelable.Param(id = 4) float r9) {
        if ((-90.0f) <= r8) goto L5;
    L7:
        boolean r0 = false;
    L8:
        StringBuilder r2 = new StringBuilder(62);
        r2.append("Tilt needs to be between -90 and 90 inclusive: ");
        r2.append(r8);
        Preconditions.checkArgument(r0, r2.toString());
        if (r7 > 0.0d) goto L11;
        r7 = 0.0f;
    L11:
        this.zoom = r7;
        this.tilt = 0.0f + r8;
        if (r9 > 0.0d) goto L14;
        float r1 = (r9 % 360.0f) + 360.0f;
    L15:
        this.bearing = r1 % 360.0f;
        this.zzeg = new StreetViewPanoramaOrientation.Builder().tilt(r8).bearing(r9).build();
        return;
    L14:
        r1 = r9;
        goto L15
    L5:
        if (r8 > 90.0f) goto L7;
        r0 = true;
        goto L8
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Builder builder(@NonNull StreetViewPanoramaCamera r1) {
        return new Builder(r1);
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof StreetViewPanoramaCamera) == true) goto L8;
        return false;
    L8:
        StreetViewPanoramaCamera r6 = (StreetViewPanoramaCamera) r5;
        if (Float.floatToIntBits(this.zoom) == Float.floatToIntBits(r6.zoom)) goto L11;
    L15:
        return false;
    L11:
        if (Float.floatToIntBits(this.tilt) != Float.floatToIntBits(r6.tilt)) goto L15;
        if (Float.floatToIntBits(this.bearing) != Float.floatToIntBits(r6.bearing)) goto L15;
        return true;
    }

    @NonNull
    public StreetViewPanoramaOrientation getOrientation() {
        return this.zzeg;
    }

    public int hashCode() {
        return Objects.hashCode(new Object[]{Float.valueOf(this.zoom), Float.valueOf(this.tilt), Float.valueOf(this.bearing)});
    }

    public String toString() {
        return Objects.toStringHelper(this).add("zoom", Float.valueOf(this.zoom)).add("tilt", Float.valueOf(this.tilt)).add("bearing", Float.valueOf(this.bearing)).toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel r3, int r4) {
        int r5 = SafeParcelWriter.beginObjectHeader(r3);
        SafeParcelWriter.writeFloat(r3, 2, this.zoom);
        SafeParcelWriter.writeFloat(r3, 3, this.tilt);
        SafeParcelWriter.writeFloat(r3, 4, this.bearing);
        SafeParcelWriter.finishObjectHeader(r3, r5);
    }
}
