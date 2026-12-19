package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "PolylineOptionsCreator")
@SafeParcelable.Reserved({1})
public final class PolylineOptions extends AbstractSafeParcelable {
    public static final Parcelable.Creator<PolylineOptions> CREATOR = null;

    @SafeParcelable.Field(getter = "getColor", id = 4)
    private int color;

    @SafeParcelable.Field(getter = "getWidth", id = 3)
    private float width;

    @SafeParcelable.Field(getter = "getZIndex", id = 5)
    private float zzcs;

    @SafeParcelable.Field(getter = "isVisible", id = 6)
    private boolean zzct;

    @SafeParcelable.Field(getter = "isClickable", id = 8)
    private boolean zzcu;

    @SafeParcelable.Field(getter = "getPoints", id = 2)
    private final List<LatLng> zzdx;

    @SafeParcelable.Field(getter = "isGeodesic", id = 7)
    private boolean zzdz;

    @NonNull
    @SafeParcelable.Field(getter = "getStartCap", id = 9)
    private Cap zzec;

    @NonNull
    @SafeParcelable.Field(getter = "getEndCap", id = 10)
    private Cap zzed;

    @SafeParcelable.Field(getter = "getJointType", id = 11)
    private int zzee;

    @Nullable
    @SafeParcelable.Field(getter = "getPattern", id = 12)
    private List<PatternItem> zzef;

    static {
        CREATOR = new zzl();
    }

    public PolylineOptions() {
        this.width = 10.0f;
        this.color = -16777216;
        this.zzct = true;
        this.zzec = new ButtCap();
        this.zzed = new ButtCap();
        this.zzee = 0;
        this.zzef = null;
        this.zzdx = new ArrayList();
    }

    @SafeParcelable.Constructor
    PolylineOptions(@SafeParcelable.Param(id = 2) List r2, @SafeParcelable.Param(id = 3) float r3, @SafeParcelable.Param(id = 4) int r4, @SafeParcelable.Param(id = 5) float r5, @SafeParcelable.Param(id = 6) boolean r6, @SafeParcelable.Param(id = 7) boolean r7, @SafeParcelable.Param(id = 8) boolean r8, @Nullable @SafeParcelable.Param(id = 9) Cap r9, @Nullable @SafeParcelable.Param(id = 10) Cap r10, @SafeParcelable.Param(id = 11) int r11, @Nullable @SafeParcelable.Param(id = 12) List<PatternItem> r12) {
        this.width = 10.0f;
        this.color = -16777216;
        this.zzct = true;
        this.zzec = new ButtCap();
        this.zzed = new ButtCap();
        this.zzee = 0;
        this.zzef = null;
        this.zzdx = r2;
        this.width = r3;
        this.color = r4;
        this.zzcs = r5;
        this.zzct = r6;
        this.zzdz = r7;
        this.zzcu = r8;
        if (r9 == null) goto L5;
        this.zzec = r9;
    L5:
        if (r10 == null) goto L7;
        this.zzed = r10;
    L7:
        this.zzee = r11;
        this.zzef = r12;
    }

    public final PolylineOptions add(LatLng r2) {
        this.zzdx.add(r2);
        return this;
    }

    public final PolylineOptions add(LatLng... r2) {
        this.zzdx.addAll(Arrays.asList(r2));
        return this;
    }

    public final PolylineOptions addAll(Iterable<LatLng> r3) {
        Iterator<LatLng> r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        LatLng r0 = r4.next();
        this.zzdx.add(r0);
        goto L4
    L6:
        return this;
    }

    public final PolylineOptions clickable(boolean r1) {
        this.zzcu = r1;
        return this;
    }

    public final PolylineOptions color(int r1) {
        this.color = r1;
        return this;
    }

    public final PolylineOptions endCap(@NonNull Cap r2) {
        this.zzed = (Cap) Preconditions.checkNotNull(r2, "endCap must not be null");
        return this;
    }

    public final PolylineOptions geodesic(boolean r1) {
        this.zzdz = r1;
        return this;
    }

    public final int getColor() {
        return this.color;
    }

    @NonNull
    public final Cap getEndCap() {
        return this.zzed;
    }

    public final int getJointType() {
        return this.zzee;
    }

    @Nullable
    public final List<PatternItem> getPattern() {
        return this.zzef;
    }

    public final List<LatLng> getPoints() {
        return this.zzdx;
    }

    @NonNull
    public final Cap getStartCap() {
        return this.zzec;
    }

    public final float getWidth() {
        return this.width;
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

    public final PolylineOptions jointType(int r1) {
        this.zzee = r1;
        return this;
    }

    public final PolylineOptions pattern(@Nullable List<PatternItem> r1) {
        this.zzef = r1;
        return this;
    }

    public final PolylineOptions startCap(@NonNull Cap r2) {
        this.zzec = (Cap) Preconditions.checkNotNull(r2, "startCap must not be null");
        return this;
    }

    public final PolylineOptions visible(boolean r1) {
        this.zzct = r1;
        return this;
    }

    public final PolylineOptions width(float r1) {
        this.width = r1;
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeTypedList(r5, 2, getPoints(), false);
        SafeParcelWriter.writeFloat(r5, 3, getWidth());
        SafeParcelWriter.writeInt(r5, 4, getColor());
        SafeParcelWriter.writeFloat(r5, 5, getZIndex());
        SafeParcelWriter.writeBoolean(r5, 6, isVisible());
        SafeParcelWriter.writeBoolean(r5, 7, isGeodesic());
        SafeParcelWriter.writeBoolean(r5, 8, isClickable());
        SafeParcelWriter.writeParcelable(r5, 9, getStartCap(), r6, false);
        SafeParcelWriter.writeParcelable(r5, 10, getEndCap(), r6, false);
        SafeParcelWriter.writeInt(r5, 11, getJointType());
        SafeParcelWriter.writeTypedList(r5, 12, getPattern(), false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    public final PolylineOptions zIndex(float r1) {
        this.zzcs = r1;
        return this;
    }
}
