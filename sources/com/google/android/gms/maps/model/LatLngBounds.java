package com.google.android.gms.maps.model;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.GoogleMapOptions;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "LatLngBoundsCreator")
@SafeParcelable.Reserved({1})
public final class LatLngBounds extends AbstractSafeParcelable implements ReflectedParcelable {

    @KeepForSdk
    public static final Parcelable.Creator<LatLngBounds> CREATOR = null;

    @SafeParcelable.Field(id = 3)
    public final LatLng northeast;

    @SafeParcelable.Field(id = 2)
    public final LatLng southwest;

    public static final class Builder {
        private double zzdh;
        private double zzdi;
        private double zzdj;
        private double zzdk;

        public Builder() {
            this.zzdh = Double.POSITIVE_INFINITY;
            this.zzdi = Double.NEGATIVE_INFINITY;
            this.zzdj = Double.NaN;
            this.zzdk = Double.NaN;
        }

        public final LatLngBounds build() {
            Preconditions.checkState(!Double.isNaN(this.zzdj), "no included points");
            return new LatLngBounds(new LatLng(this.zzdh, this.zzdj), new LatLng(this.zzdi, this.zzdk));
        }

        public final Builder include(LatLng r9) {
            this.zzdh = Math.min(this.zzdh, r9.latitude);
            this.zzdi = Math.max(this.zzdi, r9.latitude);
            double r0 = r9.longitude;
            if (Double.isNaN(this.zzdj) == false) goto L5;
            this.zzdj = r0;
        L21:
            this.zzdk = r0;
        L22:
            return this;
        L5:
            double r2 = this.zzdj;
            double r4 = this.zzdk;
            boolean r10 = false;
            if (r2 > r4) goto L13;
            if (r2 <= r0) goto L10;
        L17:
            if (r10 == true) goto L22;
            if (LatLngBounds.zzc(r2, r0) >= LatLngBounds.zzd(this.zzdk, r0)) goto L21;
            this.zzdj = r0;
            goto L22
        L10:
            if (r0 > r4) goto L17;
        L16:
            r10 = true;
            goto L17
        L13:
            if (r2 <= r0) goto L16;
            if (r0 > r4) goto L17;
            goto L16
        }
    }

    static {
        CREATOR = new zze();
    }

    @SafeParcelable.Constructor
    public LatLngBounds(@SafeParcelable.Param(id = 2) LatLng r8, @SafeParcelable.Param(id = 3) LatLng r9) {
        Preconditions.checkNotNull(r8, "null southwest");
        Preconditions.checkNotNull(r9, "null northeast");
        double r0 = r9.latitude;
        double r2 = r8.latitude;
        if (r0 < r2) goto L5;
        boolean r1 = true;
    L6:
        Preconditions.checkArgument(r1, "southern latitude exceeds northern latitude (%s > %s)", new Object[]{Double.valueOf(r2), Double.valueOf(r9.latitude)});
        this.southwest = r8;
        this.northeast = r9;
        return;
    L5:
        r1 = false;
        goto L6
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LatLngBounds createFromAttributes(Context r0, AttributeSet r1) {
        return GoogleMapOptions.zza(r0, r1);
    }

    private static double zza(double r0, double r2) {
        return ((r0 - r2) + 360.0d) % 360.0d;
    }

    private final boolean zza(double r8) {
        double r0 = this.southwest.longitude;
        double r2 = this.northeast.longitude;
        if (r0 > r2) goto L11;
        if (r0 <= r8) goto L7;
    L9:
        return false;
    L7:
        if (r8 > r2) goto L9;
        return true;
    L11:
        if (r0 > r8) goto L13;
    L16:
        return true;
    L13:
        if (r8 <= r2) goto L16;
        return false;
    }

    private static double zzb(double r0, double r2) {
        return ((r2 - r0) + 360.0d) % 360.0d;
    }

    static /* synthetic */ double zzc(double r0, double r2) {
        return zza(r0, r2);
    }

    static /* synthetic */ double zzd(double r0, double r2) {
        return zzb(r0, r2);
    }

    public final boolean contains(LatLng r8) {
        double r0 = r8.latitude;
        if (this.southwest.latitude <= r0) goto L5;
    L7:
        boolean r1 = false;
    L8:
        if (r1 == true) goto L10;
    L12:
        return false;
    L10:
        if (zza(r8.longitude) == false) goto L12;
        return true;
    L5:
        if (r0 > this.northeast.latitude) goto L7;
        r1 = true;
        goto L8
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof LatLngBounds) == true) goto L8;
        return false;
    L8:
        LatLngBounds r6 = (LatLngBounds) r5;
        if (this.southwest.equals(r6.southwest) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.northeast.equals(r6.northeast) == false) goto L13;
        return true;
    }

    public final LatLng getCenter() {
        LatLng r0 = this.southwest;
        double r1 = r0.latitude;
        LatLng r3 = this.northeast;
        double r2 = (r1 + r3.latitude) / 2.0d;
        double r6 = r3.longitude;
        double r8 = r0.longitude;
        if (r8 <= r6) goto L7;
        r6 = r6 + 360.0d;
    L7:
        return new LatLng(r2, (r6 + r8) / 2.0d);
    }

    public final int hashCode() {
        return Objects.hashCode(new Object[]{this.southwest, this.northeast});
    }

    public final LatLngBounds including(LatLng r15) {
        double r0 = Math.min(this.southwest.latitude, r15.latitude);
        double r2 = Math.max(this.northeast.latitude, r15.latitude);
        double r4 = this.northeast.longitude;
        double r6 = this.southwest.longitude;
        double r8 = r15.longitude;
        if (zza(r8) == true) goto L9;
        if (zza(r6, r8) >= zzb(r4, r8)) goto L7;
        r6 = r8;
        goto L9
    L7:
        r4 = r8;
    L9:
        return new LatLngBounds(new LatLng(r0, r6), new LatLng(r2, r4));
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("southwest", this.southwest).add("northeast", this.northeast).toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, this.southwest, r6, false);
        SafeParcelWriter.writeParcelable(r5, 3, this.northeast, r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }
}
