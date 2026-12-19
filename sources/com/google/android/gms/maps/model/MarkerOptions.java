package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "MarkerOptionsCreator")
@SafeParcelable.Reserved({1})
public final class MarkerOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<MarkerOptions> CREATOR = null;

    @SafeParcelable.Field(defaultValue = "1.0f", getter = "getAlpha", id = 14)
    private float alpha;

    @SafeParcelable.Field(getter = "getPosition", id = 2)
    private LatLng position;

    @SafeParcelable.Field(getter = "getZIndex", id = 15)
    private float zzcs;

    @SafeParcelable.Field(getter = "isVisible", id = 9)
    private boolean zzct;

    @SafeParcelable.Field(getter = "getAnchorU", id = 6)
    private float zzdb;

    @SafeParcelable.Field(getter = "getAnchorV", id = 7)
    private float zzdc;

    @SafeParcelable.Field(getter = "getTitle", id = 3)
    private String zzdn;

    @SafeParcelable.Field(getter = "getSnippet", id = 4)
    private String zzdo;

    @SafeParcelable.Field(getter = "getWrappedIconDescriptorImplBinder", id = 5, type = "android.os.IBinder")
    private BitmapDescriptor zzdp;

    @SafeParcelable.Field(getter = "isDraggable", id = 8)
    private boolean zzdq;

    @SafeParcelable.Field(getter = "isFlat", id = 10)
    private boolean zzdr;

    @SafeParcelable.Field(getter = "getRotation", id = 11)
    private float zzds;

    @SafeParcelable.Field(defaultValue = "0.5f", getter = "getInfoWindowAnchorU", id = 12)
    private float zzdt;

    @SafeParcelable.Field(getter = "getInfoWindowAnchorV", id = 13)
    private float zzdu;

    static {
        CREATOR = new zzh();
    }

    public MarkerOptions() {
        this.zzdb = 0.5f;
        this.zzdc = 1.0f;
        this.zzct = true;
        this.zzdt = 0.5f;
        this.alpha = 1.0f;
    }

    @SafeParcelable.Constructor
    MarkerOptions(@SafeParcelable.Param(id = 2) LatLng r5, @SafeParcelable.Param(id = 3) String r6, @SafeParcelable.Param(id = 4) String r7, @SafeParcelable.Param(id = 5) IBinder r8, @SafeParcelable.Param(id = 6) float r9, @SafeParcelable.Param(id = 7) float r10, @SafeParcelable.Param(id = 8) boolean r11, @SafeParcelable.Param(id = 9) boolean r12, @SafeParcelable.Param(id = 10) boolean r13, @SafeParcelable.Param(id = 11) float r14, @SafeParcelable.Param(id = 12) float r15, @SafeParcelable.Param(id = 13) float r16, @SafeParcelable.Param(id = 14) float r17, @SafeParcelable.Param(id = 15) float r18) {
        this.zzdb = 0.5f;
        this.zzdc = 1.0f;
        this.zzct = true;
        this.zzdt = 0.5f;
        this.alpha = 1.0f;
        this.position = r5;
        this.zzdn = r6;
        this.zzdo = r7;
        if (r8 != null) goto L5;
        BitmapDescriptor r1 = null;
    L6:
        this.zzdp = r1;
        this.zzdb = r9;
        this.zzdc = r10;
        this.zzdq = r11;
        this.zzct = r12;
        this.zzdr = r13;
        this.zzds = r14;
        this.zzdt = r15;
        this.zzdu = r16;
        this.alpha = r17;
        this.zzcs = r18;
        return;
    L5:
        r1 = new BitmapDescriptor(IObjectWrapper.Stub.asInterface(r8));
        goto L6
    }

    public final MarkerOptions alpha(float r1) {
        this.alpha = r1;
        return this;
    }

    public final MarkerOptions anchor(float r1, float r2) {
        this.zzdb = r1;
        this.zzdc = r2;
        return this;
    }

    public final MarkerOptions draggable(boolean r1) {
        this.zzdq = r1;
        return this;
    }

    public final MarkerOptions flat(boolean r1) {
        this.zzdr = r1;
        return this;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final float getAnchorU() {
        return this.zzdb;
    }

    public final float getAnchorV() {
        return this.zzdc;
    }

    public final BitmapDescriptor getIcon() {
        return this.zzdp;
    }

    public final float getInfoWindowAnchorU() {
        return this.zzdt;
    }

    public final float getInfoWindowAnchorV() {
        return this.zzdu;
    }

    public final LatLng getPosition() {
        return this.position;
    }

    public final float getRotation() {
        return this.zzds;
    }

    public final String getSnippet() {
        return this.zzdo;
    }

    public final String getTitle() {
        return this.zzdn;
    }

    public final float getZIndex() {
        return this.zzcs;
    }

    public final MarkerOptions icon(@Nullable BitmapDescriptor r1) {
        this.zzdp = r1;
        return this;
    }

    public final MarkerOptions infoWindowAnchor(float r1, float r2) {
        this.zzdt = r1;
        this.zzdu = r2;
        return this;
    }

    public final boolean isDraggable() {
        return this.zzdq;
    }

    public final boolean isFlat() {
        return this.zzdr;
    }

    public final boolean isVisible() {
        return this.zzct;
    }

    public final MarkerOptions position(@NonNull LatLng r2) {
        if (r2 == null) goto L6;
        this.position = r2;
        return this;
    L6:
        throw new IllegalArgumentException("latlng cannot be null - a position is required.");
    }

    public final MarkerOptions rotation(float r1) {
        this.zzds = r1;
        return this;
    }

    public final MarkerOptions snippet(@Nullable String r1) {
        this.zzdo = r1;
        return this;
    }

    public final MarkerOptions title(@Nullable String r1) {
        this.zzdn = r1;
        return this;
    }

    public final MarkerOptions visible(boolean r1) {
        this.zzct = r1;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, getPosition(), r6, false);
        SafeParcelWriter.writeString(r5, 3, getTitle(), false);
        SafeParcelWriter.writeString(r5, 4, getSnippet(), false);
        BitmapDescriptor r7 = this.zzdp;
        if (r7 != null) goto L5;
        IBinder r8 = null;
    L6:
        SafeParcelWriter.writeIBinder(r5, 5, r8, false);
        SafeParcelWriter.writeFloat(r5, 6, getAnchorU());
        SafeParcelWriter.writeFloat(r5, 7, getAnchorV());
        SafeParcelWriter.writeBoolean(r5, 8, isDraggable());
        SafeParcelWriter.writeBoolean(r5, 9, isVisible());
        SafeParcelWriter.writeBoolean(r5, 10, isFlat());
        SafeParcelWriter.writeFloat(r5, 11, getRotation());
        SafeParcelWriter.writeFloat(r5, 12, getInfoWindowAnchorU());
        SafeParcelWriter.writeFloat(r5, 13, getInfoWindowAnchorV());
        SafeParcelWriter.writeFloat(r5, 14, getAlpha());
        SafeParcelWriter.writeFloat(r5, 15, getZIndex());
        SafeParcelWriter.finishObjectHeader(r5, r0);
        return;
    L5:
        r8 = r7.zzb().asBinder();
        goto L6
    }

    public final MarkerOptions zIndex(float r1) {
        this.zzcs = r1;
        return this;
    }
}
