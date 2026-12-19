package com.google.android.gms.maps.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "CameraPositionCreator")
@SafeParcelable.Reserved({1})
public final class CameraPosition extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<CameraPosition> CREATOR = null;

    @SafeParcelable.Field(id = 5)
    public final float bearing;

    @SafeParcelable.Field(id = 2)
    public final LatLng target;

    @SafeParcelable.Field(id = 4)
    public final float tilt;

    @SafeParcelable.Field(id = 3)
    public final float zoom;

    public static final class Builder {
        private float bearing;
        private LatLng target;
        private float tilt;
        private float zoom;

        public Builder() {
        }

        public Builder(CameraPosition r2) {
            this.target = r2.target;
            this.zoom = r2.zoom;
            this.tilt = r2.tilt;
            this.bearing = r2.bearing;
        }

        public final Builder bearing(float r1) {
            this.bearing = r1;
            return this;
        }

        public final CameraPosition build() {
            return new CameraPosition(this.target, this.zoom, this.tilt, this.bearing);
        }

        public final Builder target(LatLng r1) {
            this.target = r1;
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
        CREATOR = new zza();
    }

    @SafeParcelable.Constructor
    public CameraPosition(@SafeParcelable.Param(id = 2) LatLng r6, @SafeParcelable.Param(id = 3) float r7, @SafeParcelable.Param(id = 4) float r8, @SafeParcelable.Param(id = 5) float r9) {
        Preconditions.checkNotNull(r6, "null camera target");
        if (0.0f <= r8) goto L5;
    L7:
        boolean r3 = false;
    L8:
        Preconditions.checkArgument(r3, "Tilt needs to be between 0 and 90 inclusive: %s", new Object[]{Float.valueOf(r8)});
        this.target = r6;
        this.zoom = r7;
        this.tilt = r8 + 0.0f;
        if (r9 > 0.0d) goto L11;
        r9 = (r9 % 360.0f) + 360.0f;
    L11:
        this.bearing = r9 % 360.0f;
        return;
    L5:
        if (r8 > 90.0f) goto L7;
        r3 = true;
        goto L8
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Builder builder(CameraPosition r1) {
        return new Builder(r1);
    }

    public static CameraPosition createFromAttributes(Context r0, AttributeSet r1) {
        return GoogleMapOptions.zzb(r0, r1);
    }

    public static final CameraPosition fromLatLngZoom(LatLng r2, float r3) {
        return new CameraPosition(r2, r3, 0.0f, 0.0f);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CameraPosition) == true) goto L8;
        return false;
    L8:
        CameraPosition r6 = (CameraPosition) r5;
        if (this.target.equals(r6.target) == true) goto L11;
    L17:
        return false;
    L11:
        if (Float.floatToIntBits(this.zoom) != Float.floatToIntBits(r6.zoom)) goto L17;
        if (Float.floatToIntBits(this.tilt) != Float.floatToIntBits(r6.tilt)) goto L17;
        if (Float.floatToIntBits(this.bearing) != Float.floatToIntBits(r6.bearing)) goto L17;
        return true;
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.target, Float.valueOf(this.zoom), Float.valueOf(this.tilt), Float.valueOf(this.bearing)});
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("target", this.target).add("zoom", Float.valueOf(this.zoom)).add("tilt", Float.valueOf(this.tilt)).add("bearing", Float.valueOf(this.bearing)).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, this.target, r6, false);
        SafeParcelWriter.writeFloat(r5, 3, this.zoom);
        SafeParcelWriter.writeFloat(r5, 4, this.tilt);
        SafeParcelWriter.writeFloat(r5, 5, this.bearing);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
