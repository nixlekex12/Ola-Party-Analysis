package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "PolygonOptionsCreator")
@SafeParcelable.Reserved({1})
public final class PolygonOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolygonOptions> CREATOR = null;

    @SafeParcelable.Field(getter = "getFillColor", id = 6)
    private int fillColor;

    @SafeParcelable.Field(getter = "getStrokeColor", id = 5)
    private int strokeColor;

    @SafeParcelable.Field(getter = "getStrokeWidth", id = 4)
    private float zzcr;

    @SafeParcelable.Field(getter = "getZIndex", id = 7)
    private float zzcs;

    @SafeParcelable.Field(getter = "isVisible", id = 8)
    private boolean zzct;

    @SafeParcelable.Field(getter = "isClickable", id = 10)
    private boolean zzcu;

    @Nullable
    @SafeParcelable.Field(getter = "getStrokePattern", id = 12)
    private List<PatternItem> zzcv;

    @SafeParcelable.Field(getter = "getPoints", id = 2)
    private final List<LatLng> zzdx;

    @SafeParcelable.Field(getter = "getHolesForParcel", id = 3, type = "java.util.List")
    private final List<List<LatLng>> zzdy;

    @SafeParcelable.Field(getter = "isGeodesic", id = 9)
    private boolean zzdz;

    @SafeParcelable.Field(getter = "getStrokeJointType", id = 11)
    private int zzea;

    static {
        CREATOR = new zzk();
    }

    public PolygonOptions() {
        this.zzcr = 10.0f;
        this.strokeColor = -16777216;
        this.zzct = true;
        this.zzdx = new ArrayList();
        this.zzdy = new ArrayList();
    }

    @SafeParcelable.Constructor
    PolygonOptions(@SafeParcelable.Param(id = 2) List<LatLng> r1, @SafeParcelable.Param(id = 3) List r2, @SafeParcelable.Param(id = 4) float r3, @SafeParcelable.Param(id = 5) int r4, @SafeParcelable.Param(id = 6) int r5, @SafeParcelable.Param(id = 7) float r6, @SafeParcelable.Param(id = 8) boolean r7, @SafeParcelable.Param(id = 9) boolean r8, @SafeParcelable.Param(id = 10) boolean r9, @SafeParcelable.Param(id = 11) int r10, @Nullable @SafeParcelable.Param(id = 12) List<PatternItem> r11) {
        this.zzdx = r1;
        this.zzdy = r2;
        this.zzcr = r3;
        this.strokeColor = r4;
        this.fillColor = r5;
        this.zzcs = r6;
        this.zzct = r7;
        this.zzdz = r8;
        this.zzcu = r9;
        this.zzea = r10;
        this.zzcv = r11;
    }

    public final PolygonOptions add(LatLng r2) {
        this.zzdx.add(r2);
        return this;
    }

    public final PolygonOptions add(LatLng... r2) {
        this.zzdx.addAll(Arrays.asList(r2));
        return this;
    }

    public final PolygonOptions addAll(Iterable<LatLng> r3) {
        Iterator<LatLng> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        LatLng r0 = r4.next();
        this.zzdx.add(r0);
        goto L4
    L6:
        return this;
    }

    public final PolygonOptions addHole(Iterable<LatLng> r3) {
        ArrayList r0 = new ArrayList();
        Iterator<LatLng> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r0.add(r4.next());
        goto L4
    L6:
        this.zzdy.add(r0);
        return this;
    }

    public final PolygonOptions clickable(boolean r1) {
        this.zzcu = r1;
        return this;
    }

    public final PolygonOptions fillColor(int r1) {
        this.fillColor = r1;
        return this;
    }

    public final PolygonOptions geodesic(boolean r1) {
        this.zzdz = r1;
        return this;
    }

    public final int getFillColor() {
        return this.fillColor;
    }

    public final List<List<LatLng>> getHoles() {
        return this.zzdy;
    }

    public final List<LatLng> getPoints() {
        return this.zzdx;
    }

    public final int getStrokeColor() {
        return this.strokeColor;
    }

    public final int getStrokeJointType() {
        return this.zzea;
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

    public final boolean isGeodesic() {
        return this.zzdz;
    }

    public final boolean isVisible() {
        return this.zzct;
    }

    public final PolygonOptions strokeColor(int r1) {
        this.strokeColor = r1;
        return this;
    }

    public final PolygonOptions strokeJointType(int r1) {
        this.zzea = r1;
        return this;
    }

    public final PolygonOptions strokePattern(@Nullable List<PatternItem> r1) {
        this.zzcv = r1;
        return this;
    }

    public final PolygonOptions strokeWidth(float r1) {
        this.zzcr = r1;
        return this;
    }

    public final PolygonOptions visible(boolean r1) {
        this.zzct = r1;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r6 = SafeParcelWriter.beginObjectHeader(r4);
        SafeParcelWriter.writeTypedList(r4, 2, getPoints(), false);
        SafeParcelWriter.writeList(r4, 3, this.zzdy, false);
        SafeParcelWriter.writeFloat(r4, 4, getStrokeWidth());
        SafeParcelWriter.writeInt(r4, 5, getStrokeColor());
        SafeParcelWriter.writeInt(r4, 6, getFillColor());
        SafeParcelWriter.writeFloat(r4, 7, getZIndex());
        SafeParcelWriter.writeBoolean(r4, 8, isVisible());
        SafeParcelWriter.writeBoolean(r4, 9, isGeodesic());
        SafeParcelWriter.writeBoolean(r4, 10, isClickable());
        SafeParcelWriter.writeInt(r4, 11, getStrokeJointType());
        SafeParcelWriter.writeTypedList(r4, 12, getStrokePattern(), false);
        SafeParcelWriter.finishObjectHeader(r4, r6);
    }

    public final PolygonOptions zIndex(float r1) {
        this.zzcs = r1;
        return this;
    }
}
