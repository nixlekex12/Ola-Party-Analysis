package com.google.android.gms.maps;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewSource;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "StreetViewPanoramaOptionsCreator")
@SafeParcelable.Reserved({1})
public final class StreetViewPanoramaOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<StreetViewPanoramaOptions> CREATOR = null;

    @SafeParcelable.Field(getter = "getPanoramaId", id = 3)
    private String panoId;

    @SafeParcelable.Field(getter = "getPosition", id = 4)
    private LatLng position;

    @SafeParcelable.Field(getter = "getUseViewLifecycleInFragmentForParcel", id = 10, type = "byte")
    private Boolean zzak;

    @SafeParcelable.Field(getter = "getZoomGesturesEnabledForParcel", id = 7, type = "byte")
    private Boolean zzap;

    @SafeParcelable.Field(getter = "getStreetViewPanoramaCamera", id = 2)
    private StreetViewPanoramaCamera zzbx;

    @SafeParcelable.Field(getter = "getRadius", id = 5)
    private Integer zzby;

    @SafeParcelable.Field(getter = "getUserNavigationEnabledForParcel", id = 6, type = "byte")
    private Boolean zzbz;

    @SafeParcelable.Field(getter = "getPanningGesturesEnabledForParcel", id = 8, type = "byte")
    private Boolean zzca;

    @SafeParcelable.Field(getter = "getStreetNamesEnabledForParcel", id = 9, type = "byte")
    private Boolean zzcb;

    @SafeParcelable.Field(getter = "getSource", id = 11)
    private StreetViewSource zzcc;

    static {
        CREATOR = new zzai();
    }

    public StreetViewPanoramaOptions() {
        Boolean r0 = Boolean.TRUE;
        this.zzbz = r0;
        this.zzap = r0;
        this.zzca = r0;
        this.zzcb = r0;
        this.zzcc = StreetViewSource.DEFAULT;
    }

    @SafeParcelable.Constructor
    StreetViewPanoramaOptions(@SafeParcelable.Param(id = 2) StreetViewPanoramaCamera r2, @SafeParcelable.Param(id = 3) String r3, @SafeParcelable.Param(id = 4) LatLng r4, @SafeParcelable.Param(id = 5) Integer r5, @SafeParcelable.Param(id = 6) byte r6, @SafeParcelable.Param(id = 7) byte r7, @SafeParcelable.Param(id = 8) byte r8, @SafeParcelable.Param(id = 9) byte r9, @SafeParcelable.Param(id = 10) byte r10, @SafeParcelable.Param(id = 11) StreetViewSource r11) {
        Boolean r0 = Boolean.TRUE;
        this.zzbz = r0;
        this.zzap = r0;
        this.zzca = r0;
        this.zzcb = r0;
        this.zzcc = StreetViewSource.DEFAULT;
        this.zzbx = r2;
        this.position = r4;
        this.zzby = r5;
        this.panoId = r3;
        this.zzbz = com.google.android.gms.maps.internal.zza.zza(r6);
        this.zzap = com.google.android.gms.maps.internal.zza.zza(r7);
        this.zzca = com.google.android.gms.maps.internal.zza.zza(r8);
        this.zzcb = com.google.android.gms.maps.internal.zza.zza(r9);
        this.zzak = com.google.android.gms.maps.internal.zza.zza(r10);
        this.zzcc = r11;
    }

    public final Boolean getPanningGesturesEnabled() {
        return this.zzca;
    }

    public final String getPanoramaId() {
        return this.panoId;
    }

    public final LatLng getPosition() {
        return this.position;
    }

    public final Integer getRadius() {
        return this.zzby;
    }

    public final StreetViewSource getSource() {
        return this.zzcc;
    }

    public final Boolean getStreetNamesEnabled() {
        return this.zzcb;
    }

    public final StreetViewPanoramaCamera getStreetViewPanoramaCamera() {
        return this.zzbx;
    }

    public final Boolean getUseViewLifecycleInFragment() {
        return this.zzak;
    }

    public final Boolean getUserNavigationEnabled() {
        return this.zzbz;
    }

    public final Boolean getZoomGesturesEnabled() {
        return this.zzap;
    }

    public final StreetViewPanoramaOptions panningGesturesEnabled(boolean r1) {
        this.zzca = Boolean.valueOf(r1);
        return this;
    }

    public final StreetViewPanoramaOptions panoramaCamera(StreetViewPanoramaCamera r1) {
        this.zzbx = r1;
        return this;
    }

    public final StreetViewPanoramaOptions panoramaId(String r1) {
        this.panoId = r1;
        return this;
    }

    public final StreetViewPanoramaOptions position(LatLng r1) {
        this.position = r1;
        return this;
    }

    public final StreetViewPanoramaOptions position(LatLng r1, StreetViewSource r2) {
        this.position = r1;
        this.zzcc = r2;
        return this;
    }

    public final StreetViewPanoramaOptions position(LatLng r1, Integer r2) {
        this.position = r1;
        this.zzby = r2;
        return this;
    }

    public final StreetViewPanoramaOptions position(LatLng r1, Integer r2, StreetViewSource r3) {
        this.position = r1;
        this.zzby = r2;
        this.zzcc = r3;
        return this;
    }

    public final StreetViewPanoramaOptions streetNamesEnabled(boolean r1) {
        this.zzcb = Boolean.valueOf(r1);
        return this;
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("PanoramaId", this.panoId).add("Position", this.position).add("Radius", this.zzby).add("Source", this.zzcc).add("StreetViewPanoramaCamera", this.zzbx).add("UserNavigationEnabled", this.zzbz).add("ZoomGesturesEnabled", this.zzap).add("PanningGesturesEnabled", this.zzca).add("StreetNamesEnabled", this.zzcb).add("UseViewLifecycleInFragment", this.zzak).toString();
    }

    public final StreetViewPanoramaOptions useViewLifecycleInFragment(boolean r1) {
        this.zzak = Boolean.valueOf(r1);
        return this;
    }

    public final StreetViewPanoramaOptions userNavigationEnabled(boolean r1) {
        this.zzbz = Boolean.valueOf(r1);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeParcelable(r5, 2, getStreetViewPanoramaCamera(), r6, false);
        SafeParcelWriter.writeString(r5, 3, getPanoramaId(), false);
        SafeParcelWriter.writeParcelable(r5, 4, getPosition(), r6, false);
        SafeParcelWriter.writeIntegerObject(r5, 5, getRadius(), false);
        SafeParcelWriter.writeByte(r5, 6, com.google.android.gms.maps.internal.zza.zza(this.zzbz));
        SafeParcelWriter.writeByte(r5, 7, com.google.android.gms.maps.internal.zza.zza(this.zzap));
        SafeParcelWriter.writeByte(r5, 8, com.google.android.gms.maps.internal.zza.zza(this.zzca));
        SafeParcelWriter.writeByte(r5, 9, com.google.android.gms.maps.internal.zza.zza(this.zzcb));
        SafeParcelWriter.writeByte(r5, 10, com.google.android.gms.maps.internal.zza.zza(this.zzak));
        SafeParcelWriter.writeParcelable(r5, 11, getSource(), r6, false);
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    public final StreetViewPanoramaOptions zoomGesturesEnabled(boolean r1) {
        this.zzap = Boolean.valueOf(r1);
        return this;
    }
}
