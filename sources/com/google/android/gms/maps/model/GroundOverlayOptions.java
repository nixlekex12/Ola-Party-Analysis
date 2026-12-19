package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "GroundOverlayOptionsCreator")
@SafeParcelable.Reserved({1})
public final class GroundOverlayOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<GroundOverlayOptions> CREATOR = null;

    @SafeParcelable.Field(getter = "getBearing", id = 7)
    private float bearing;

    @SafeParcelable.Field(getter = "getHeight", id = 5)
    private float height;

    @SafeParcelable.Field(getter = "getWidth", id = 4)
    private float width;

    @SafeParcelable.Field(getter = "getZIndex", id = 8)
    private float zzcs;

    @SafeParcelable.Field(getter = "isVisible", id = 9)
    private boolean zzct;

    @SafeParcelable.Field(getter = "isClickable", id = 13)
    private boolean zzcu;

    @NonNull
    @SafeParcelable.Field(getter = "getWrappedImageDescriptorImplBinder", id = 2, type = "android.os.IBinder")
    private BitmapDescriptor zzcx;

    @SafeParcelable.Field(getter = "getLocation", id = 3)
    private LatLng zzcy;

    @SafeParcelable.Field(getter = "getBounds", id = 6)
    private LatLngBounds zzcz;

    @SafeParcelable.Field(getter = "getTransparency", id = 10)
    private float zzda;

    @SafeParcelable.Field(getter = "getAnchorU", id = 11)
    private float zzdb;

    @SafeParcelable.Field(getter = "getAnchorV", id = 12)
    private float zzdc;

    static {
        CREATOR = new zzd();
    }

    public GroundOverlayOptions() {
        this.zzct = true;
        this.zzdb = 0.5f;
        this.zzdc = 0.5f;
    }

    @SafeParcelable.Constructor
    GroundOverlayOptions(@SafeParcelable.Param(id = 2) IBinder r2, @SafeParcelable.Param(id = 3) LatLng r3, @SafeParcelable.Param(id = 4) float r4, @SafeParcelable.Param(id = 5) float r5, @SafeParcelable.Param(id = 6) LatLngBounds r6, @SafeParcelable.Param(id = 7) float r7, @SafeParcelable.Param(id = 8) float r8, @SafeParcelable.Param(id = 9) boolean r9, @SafeParcelable.Param(id = 10) float r10, @SafeParcelable.Param(id = 11) float r11, @SafeParcelable.Param(id = 12) float r12, @SafeParcelable.Param(id = 13) boolean r13) {
        this.zzct = true;
        this.zzdb = 0.5f;
        this.zzdc = 0.5f;
        this.zzcx = new BitmapDescriptor(IObjectWrapper.Stub.asInterface(r2));
        this.zzcy = r3;
        this.width = r4;
        this.height = r5;
        this.zzcz = r6;
        this.bearing = r7;
        this.zzcs = r8;
        this.zzct = r9;
        this.zzda = r10;
        this.zzdb = r11;
        this.zzdc = r12;
        this.zzcu = r13;
    }

    private final GroundOverlayOptions zza(LatLng r1, float r2, float r3) {
        this.zzcy = r1;
        this.width = r2;
        this.height = r3;
        return this;
    }

    public final GroundOverlayOptions anchor(float r1, float r2) {
        this.zzdb = r1;
        this.zzdc = r2;
        return this;
    }

    public final GroundOverlayOptions bearing(float r2) {
        this.bearing = ((r2 % 360.0f) + 360.0f) % 360.0f;
        return this;
    }

    public final GroundOverlayOptions clickable(boolean r1) {
        this.zzcu = r1;
        return this;
    }

    public final float getAnchorU() {
        return this.zzdb;
    }

    public final float getAnchorV() {
        return this.zzdc;
    }

    public final float getBearing() {
        return this.bearing;
    }

    public final LatLngBounds getBounds() {
        return this.zzcz;
    }

    public final float getHeight() {
        return this.height;
    }

    public final BitmapDescriptor getImage() {
        return this.zzcx;
    }

    public final LatLng getLocation() {
        return this.zzcy;
    }

    public final float getTransparency() {
        return this.zzda;
    }

    public final float getWidth() {
        return this.width;
    }

    public final float getZIndex() {
        return this.zzcs;
    }

    public final GroundOverlayOptions image(@NonNull BitmapDescriptor r2) {
        Preconditions.checkNotNull(r2, "imageDescriptor must not be null");
        this.zzcx = r2;
        return this;
    }

    public final boolean isClickable() {
        return this.zzcu;
    }

    public final boolean isVisible() {
        return this.zzct;
    }

    public final GroundOverlayOptions position(LatLng r5, float r6) {
        boolean r1 = true;
        if (this.zzcz != null) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkState(r0, "Position has already been set using positionFromBounds");
        if (r5 == null) goto L9;
        boolean r2 = true;
    L10:
        Preconditions.checkArgument(r2, "Location must be specified");
        if (r6 >= 0.0f) goto L14;
        r1 = false;
    L14:
        Preconditions.checkArgument(r1, "Width must be non-negative");
        return zza(r5, r6, -1.0f);
    L9:
        r2 = false;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    public final GroundOverlayOptions position(LatLng r6, float r7, float r8) {
        boolean r1 = true;
        if (this.zzcz != null) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkState(r0, "Position has already been set using positionFromBounds");
        if (r6 == null) goto L9;
        boolean r2 = true;
    L10:
        Preconditions.checkArgument(r2, "Location must be specified");
        if (r7 < 0.0f) goto L13;
        boolean r3 = true;
    L14:
        Preconditions.checkArgument(r3, "Width must be non-negative");
        if (r8 >= 0.0f) goto L18;
        r1 = false;
    L18:
        Preconditions.checkArgument(r1, "Height must be non-negative");
        return zza(r6, r7, r8);
    L13:
        r3 = false;
        goto L14
    L9:
        r2 = false;
        goto L10
    L5:
        r0 = false;
        goto L6
    }

    public final GroundOverlayOptions positionFromBounds(LatLngBounds r5) {
        LatLng r0 = this.zzcy;
        if (r0 != null) goto L5;
        boolean r1 = true;
    L6:
        String r2 = String.valueOf(r0);
        StringBuilder r3 = new StringBuilder(r2.length() + 46);
        r3.append("Position has already been set using position: ");
        r3.append(r2);
        Preconditions.checkState(r1, r3.toString());
        this.zzcz = r5;
        return this;
    L5:
        r1 = false;
        goto L6
    }

    public final GroundOverlayOptions transparency(float r3) {
        if (r3 >= 0.0f) goto L5;
    L7:
        boolean r0 = false;
    L8:
        Preconditions.checkArgument(r0, "Transparency must be in the range [0..1]");
        this.zzda = r3;
        return this;
    L5:
        if (r3 > 1.0f) goto L7;
        r0 = true;
        goto L8
    }

    public final GroundOverlayOptions visible(boolean r1) {
        this.zzct = r1;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeIBinder(r5, 2, this.zzcx.zzb().asBinder(), false);
        SafeParcelWriter.writeParcelable(r5, 3, getLocation(), r6, false);
        SafeParcelWriter.writeFloat(r5, 4, getWidth());
        SafeParcelWriter.writeFloat(r5, 5, getHeight());
        SafeParcelWriter.writeParcelable(r5, 6, getBounds(), r6, false);
        SafeParcelWriter.writeFloat(r5, 7, getBearing());
        SafeParcelWriter.writeFloat(r5, 8, getZIndex());
        SafeParcelWriter.writeBoolean(r5, 9, isVisible());
        SafeParcelWriter.writeFloat(r5, 10, getTransparency());
        SafeParcelWriter.writeFloat(r5, 11, getAnchorU());
        SafeParcelWriter.writeFloat(r5, 12, getAnchorV());
        SafeParcelWriter.writeBoolean(r5, 13, isClickable());
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    public final GroundOverlayOptions zIndex(float r1) {
        this.zzcs = r1;
        return this;
    }
}
