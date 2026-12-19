package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "CircleOptionsCreator")
@SafeParcelable.Reserved({1})
public final class CircleOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<CircleOptions> CREATOR = null;

    @SafeParcelable.Field(getter = "getFillColor", id = 6)
    private int fillColor;

    @SafeParcelable.Field(getter = "getStrokeColor", id = 5)
    private int strokeColor;

    @SafeParcelable.Field(getter = "getCenter", id = 2)
    private LatLng zzcp;

    @SafeParcelable.Field(getter = "getRadius", id = 3)
    private double zzcq;

    @SafeParcelable.Field(getter = "getStrokeWidth", id = 4)
    private float zzcr;

    @SafeParcelable.Field(getter = "getZIndex", id = 7)
    private float zzcs;

    @SafeParcelable.Field(getter = "isVisible", id = 8)
    private boolean zzct;

    @SafeParcelable.Field(getter = "isClickable", id = 9)
    private boolean zzcu;

    @Nullable
    @SafeParcelable.Field(getter = "getStrokePattern", id = 10)
    private List<PatternItem> zzcv;

    static {
        CREATOR = new zzc();
    }

    public CircleOptions() {
        this.zzcr = 10.0f;
        this.strokeColor = -16777216;
        this.zzct = true;
    }

    @SafeParcelable.Constructor
    CircleOptions(@SafeParcelable.Param(id = 2) LatLng r1, @SafeParcelable.Param(id = 3) double r2, @SafeParcelable.Param(id = 4) float r4, @SafeParcelable.Param(id = 5) int r5, @SafeParcelable.Param(id = 6) int r6, @SafeParcelable.Param(id = 7) float r7, @SafeParcelable.Param(id = 8) boolean r8, @SafeParcelable.Param(id = 9) boolean r9, @Nullable @SafeParcelable.Param(id = 10) List<PatternItem> r10) {
        this.zzcp = r1;
        this.zzcq = r2;
        this.zzcr = r4;
        this.strokeColor = r5;
        this.fillColor = r6;
        this.zzcs = r7;
        this.zzct = r8;
        this.zzcu = r9;
        this.zzcv = r10;
    }

    public final CircleOptions center(LatLng r1) {
        this.zzcp = r1;
        return this;
    }

    public final CircleOptions clickable(boolean r1) {
        this.zzcu = r1;
        return this;
    }

    public final CircleOptions fillColor(int r1) {
        this.fillColor = r1;
        return this;
    }

    public final LatLng getCenter() {
        return this.zzcp;
    }

    public final int getFillColor() {
        return this.fillColor;
    }

    public final double getRadius() {
        return this.zzcq;
    }

    public final int getStrokeColor() {
        return this.strokeColor;
    }

    @Nullable
    public final List<PatternItem> getStrokePattern() {
        return this.zzcv;
    }

    public final float getStrokeWidth() {
        return this.zzcr;
    }

    public final float getZIndex() {
        return this.zzcs;
    }

    public final boolean isClickable() {
        return this.zzcu;
    }

    public final boolean isVisible() {
        return this.zzct;
    }

    public final CircleOptions radius(double r1) {
        this.zzcq = r1;
        return this;
    }

    public final CircleOptions strokeColor(int r1) {
        this.strokeColor = r1;
        return this;
    }

    public final CircleOptions strokePattern(@Nullable List<PatternItem> r1) {
        this.zzcv = r1;
        return this;
    }

    public final CircleOptions strokeWidth(float r1) {
        this.zzcr = r1;
        return this;
    }

    public final CircleOptions visible(boolean r1) {
        this.zzct = r1;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, getCenter(), r6, false);
        SafeParcelWriter.writeDouble(r5, 3, getRadius());
        SafeParcelWriter.writeFloat(r5, 4, getStrokeWidth());
        SafeParcelWriter.writeInt(r5, 5, getStrokeColor());
        SafeParcelWriter.writeInt(r5, 6, getFillColor());
        SafeParcelWriter.writeFloat(r5, 7, getZIndex());
        SafeParcelWriter.writeBoolean(r5, 8, isVisible());
        SafeParcelWriter.writeBoolean(r5, 9, isClickable());
        SafeParcelWriter.writeTypedList(r5, 10, getStrokePattern(), false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    public final CircleOptions zIndex(float r1) {
        this.zzcs = r1;
        return this;
    }
}
