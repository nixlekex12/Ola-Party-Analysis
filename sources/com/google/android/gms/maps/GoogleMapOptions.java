package com.google.android.gms.maps;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.huawei.hms.api.ConnectionResult;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
@SafeParcelable.Class(creator = "GoogleMapOptionsCreator")
@SafeParcelable.Reserved({1})
public final class GoogleMapOptions extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = null;

    @SafeParcelable.Field(getter = "getMapType", id = 4)
    private int mapType;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getZOrderOnTopForParcel", id = 2, type = "byte")
    private Boolean zzaj;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getUseViewLifecycleInFragmentForParcel", id = 3, type = "byte")
    private Boolean zzak;

    @SafeParcelable.Field(getter = "getCamera", id = 5)
    private CameraPosition zzal;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getZoomControlsEnabledForParcel", id = 6, type = "byte")
    private Boolean zzam;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getCompassEnabledForParcel", id = 7, type = "byte")
    private Boolean zzan;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getScrollGesturesEnabledForParcel", id = 8, type = "byte")
    private Boolean zzao;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getZoomGesturesEnabledForParcel", id = 9, type = "byte")
    private Boolean zzap;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getTiltGesturesEnabledForParcel", id = 10, type = "byte")
    private Boolean zzaq;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getRotateGesturesEnabledForParcel", id = 11, type = "byte")
    private Boolean zzar;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getLiteModeForParcel", id = 12, type = "byte")
    private Boolean zzas;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getMapToolbarEnabledForParcel", id = 14, type = "byte")
    private Boolean zzat;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getAmbientEnabledForParcel", id = 15, type = "byte")
    private Boolean zzau;

    @SafeParcelable.Field(getter = "getMinZoomPreference", id = 16)
    private Float zzav;

    @SafeParcelable.Field(getter = "getMaxZoomPreference", id = 17)
    private Float zzaw;

    @SafeParcelable.Field(getter = "getLatLngBoundsForCameraTarget", id = 18)
    private LatLngBounds zzax;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getScrollGesturesEnabledDuringRotateOrZoomForParcel", id = ConnectionResult.SERVICE_MISSING_PERMISSION, type = "byte")
    private Boolean zzay;

    static {
        CREATOR = new zzaa();
    }

    public GoogleMapOptions() {
        this.mapType = -1;
    }

    @SafeParcelable.Constructor
    GoogleMapOptions(@SafeParcelable.Param(id = 2) byte r3, @SafeParcelable.Param(id = 3) byte r4, @SafeParcelable.Param(id = 4) int r5, @SafeParcelable.Param(id = 5) CameraPosition r6, @SafeParcelable.Param(id = 6) byte r7, @SafeParcelable.Param(id = 7) byte r8, @SafeParcelable.Param(id = 8) byte r9, @SafeParcelable.Param(id = 9) byte r10, @SafeParcelable.Param(id = 10) byte r11, @SafeParcelable.Param(id = 11) byte r12, @SafeParcelable.Param(id = 12) byte r13, @SafeParcelable.Param(id = 14) byte r14, @SafeParcelable.Param(id = 15) byte r15, @SafeParcelable.Param(id = 16) Float r16, @SafeParcelable.Param(id = 17) Float r17, @SafeParcelable.Param(id = 18) LatLngBounds r18, @SafeParcelable.Param(id = ConnectionResult.SERVICE_MISSING_PERMISSION) byte r19) {
        this.mapType = -1;
        this.zzaj = com.google.android.gms.maps.internal.zza.zza(r3);
        this.zzak = com.google.android.gms.maps.internal.zza.zza(r4);
        this.mapType = r5;
        this.zzal = r6;
        this.zzam = com.google.android.gms.maps.internal.zza.zza(r7);
        this.zzan = com.google.android.gms.maps.internal.zza.zza(r8);
        this.zzao = com.google.android.gms.maps.internal.zza.zza(r9);
        this.zzap = com.google.android.gms.maps.internal.zza.zza(r10);
        this.zzaq = com.google.android.gms.maps.internal.zza.zza(r11);
        this.zzar = com.google.android.gms.maps.internal.zza.zza(r12);
        this.zzas = com.google.android.gms.maps.internal.zza.zza(r13);
        this.zzat = com.google.android.gms.maps.internal.zza.zza(r14);
        this.zzau = com.google.android.gms.maps.internal.zza.zza(r15);
        this.zzav = r16;
        this.zzaw = r17;
        this.zzax = r18;
        this.zzay = com.google.android.gms.maps.internal.zza.zza(r19);
    }

    public static GoogleMapOptions createFromAttributes(Context r6, AttributeSet r7) {
        if (r6 == null) goto L52;
        if (r7 == null) goto L54;
        TypedArray r0 = r6.getResources().obtainAttributes(r7, new int[]{R.attr.ambientEnabled, R.attr.cameraBearing, R.attr.cameraMaxZoomPreference, R.attr.cameraMinZoomPreference, R.attr.cameraTargetLat, R.attr.cameraTargetLng, R.attr.cameraTilt, R.attr.cameraZoom, R.attr.latLngBoundsNorthEastLatitude, R.attr.latLngBoundsNorthEastLongitude, R.attr.latLngBoundsSouthWestLatitude, R.attr.latLngBoundsSouthWestLongitude, R.attr.liteMode, R.attr.mapType, R.attr.uiCompass, R.attr.uiMapToolbar, R.attr.uiRotateGestures, R.attr.uiScrollGestures, R.attr.uiScrollGesturesDuringRotateOrZoom, R.attr.uiTiltGestures, R.attr.uiZoomControls, R.attr.uiZoomGestures, R.attr.useViewLifecycle, R.attr.zOrderOnTop});
        GoogleMapOptions r1 = new GoogleMapOptions();
        if (r0.hasValue(13) == false) goto L9;
        r1.mapType(r0.getInt(13, -1));
    L9:
        if (r0.hasValue(23) == false) goto L12;
        r1.zOrderOnTop(r0.getBoolean(23, false));
    L12:
        if (r0.hasValue(22) == false) goto L15;
        r1.useViewLifecycleInFragment(r0.getBoolean(22, false));
    L15:
        if (r0.hasValue(14) == false) goto L18;
        r1.compassEnabled(r0.getBoolean(14, true));
    L18:
        if (r0.hasValue(16) == false) goto L21;
        r1.rotateGesturesEnabled(r0.getBoolean(16, true));
    L21:
        if (r0.hasValue(18) == false) goto L24;
        r1.scrollGesturesEnabledDuringRotateOrZoom(r0.getBoolean(18, true));
    L24:
        if (r0.hasValue(17) == false) goto L27;
        r1.scrollGesturesEnabled(r0.getBoolean(17, true));
    L27:
        if (r0.hasValue(19) == false) goto L30;
        r1.tiltGesturesEnabled(r0.getBoolean(19, true));
    L30:
        if (r0.hasValue(21) == false) goto L33;
        r1.zoomGesturesEnabled(r0.getBoolean(21, true));
    L33:
        if (r0.hasValue(20) == false) goto L36;
        r1.zoomControlsEnabled(r0.getBoolean(20, true));
    L36:
        if (r0.hasValue(12) == false) goto L39;
        r1.liteMode(r0.getBoolean(12, false));
    L39:
        if (r0.hasValue(15) == false) goto L42;
        r1.mapToolbarEnabled(r0.getBoolean(15, true));
    L42:
        if (r0.hasValue(0) == false) goto L45;
        r1.ambientEnabled(r0.getBoolean(0, false));
    L45:
        if (r0.hasValue(3) == false) goto L48;
        r1.minZoomPreference(r0.getFloat(3, Float.NEGATIVE_INFINITY));
    L48:
        if (r0.hasValue(3) == false) goto L50;
        r1.maxZoomPreference(r0.getFloat(2, Float.POSITIVE_INFINITY));
    L50:
        r1.latLngBoundsForCameraTarget(zza(r6, r7));
        r1.camera(zzb(r6, r7));
        r0.recycle();
        return r1;
    L54:
        return null;
    L52:
        return null;
    }

    public static LatLngBounds zza(Context r6, AttributeSet r7) {
        if (r6 == null) goto L30;
        if (r7 == null) goto L34;
        TypedArray r8 = r6.getResources().obtainAttributes(r7, new int[]{R.attr.ambientEnabled, R.attr.cameraBearing, R.attr.cameraMaxZoomPreference, R.attr.cameraMinZoomPreference, R.attr.cameraTargetLat, R.attr.cameraTargetLng, R.attr.cameraTilt, R.attr.cameraZoom, R.attr.latLngBoundsNorthEastLatitude, R.attr.latLngBoundsNorthEastLongitude, R.attr.latLngBoundsSouthWestLatitude, R.attr.latLngBoundsSouthWestLongitude, R.attr.liteMode, R.attr.mapType, R.attr.uiCompass, R.attr.uiMapToolbar, R.attr.uiRotateGestures, R.attr.uiScrollGestures, R.attr.uiScrollGesturesDuringRotateOrZoom, R.attr.uiTiltGestures, R.attr.uiZoomControls, R.attr.uiZoomGestures, R.attr.useViewLifecycle, R.attr.zOrderOnTop});
        if (r8.hasValue(10) == false) goto L9;
        Float r9 = Float.valueOf(r8.getFloat(10, 0.0f));
    L11:
        if (r8.hasValue(11) == false) goto L13;
        Float r1 = Float.valueOf(r8.getFloat(11, 0.0f));
    L15:
        if (r8.hasValue(8) == false) goto L17;
        Float r3 = Float.valueOf(r8.getFloat(8, 0.0f));
    L19:
        if (r8.hasValue(9) == false) goto L21;
        Float r2 = Float.valueOf(r8.getFloat(9, 0.0f));
    L22:
        r8.recycle();
        if (r9 == null) goto L31;
        if (r1 == null) goto L32;
        if (r3 == null) goto L33;
        if (r2 != null) goto L29;
        return null;
    L29:
        return new LatLngBounds(new LatLng(r9.floatValue(), r1.floatValue()), new LatLng(r3.floatValue(), r2.floatValue()));
    L33:
        return null;
    L32:
        return null;
    L31:
        return null;
    L21:
        r2 = null;
        goto L22
    L17:
        r3 = null;
        goto L19
    L13:
        r1 = null;
        goto L15
    L9:
        r9 = null;
        goto L11
    L34:
        return null;
    L30:
        return null;
    }

    public static CameraPosition zzb(Context r7, AttributeSet r8) {
        if (r7 == null) goto L24;
        if (r8 == null) goto L26;
        TypedArray r9 = r7.getResources().obtainAttributes(r8, new int[]{R.attr.ambientEnabled, R.attr.cameraBearing, R.attr.cameraMaxZoomPreference, R.attr.cameraMinZoomPreference, R.attr.cameraTargetLat, R.attr.cameraTargetLng, R.attr.cameraTilt, R.attr.cameraZoom, R.attr.latLngBoundsNorthEastLatitude, R.attr.latLngBoundsNorthEastLongitude, R.attr.latLngBoundsSouthWestLatitude, R.attr.latLngBoundsSouthWestLongitude, R.attr.liteMode, R.attr.mapType, R.attr.uiCompass, R.attr.uiMapToolbar, R.attr.uiRotateGestures, R.attr.uiScrollGestures, R.attr.uiScrollGesturesDuringRotateOrZoom, R.attr.uiTiltGestures, R.attr.uiZoomControls, R.attr.uiZoomGestures, R.attr.useViewLifecycle, R.attr.zOrderOnTop});
        if (r9.hasValue(4) == false) goto L8;
        float r10 = r9.getFloat(4, 0.0f);
    L10:
        if (r9.hasValue(5) == false) goto L12;
        float r0 = r9.getFloat(5, 0.0f);
    L13:
        LatLng r2 = new LatLng(r10, r0);
        CameraPosition.Builder r11 = CameraPosition.builder();
        r11.target(r2);
        if (r9.hasValue(7) == false) goto L17;
        r11.zoom(r9.getFloat(7, 0.0f));
    L17:
        if (r9.hasValue(1) == false) goto L20;
        r11.bearing(r9.getFloat(1, 0.0f));
    L20:
        if (r9.hasValue(6) == false) goto L22;
        r11.tilt(r9.getFloat(6, 0.0f));
    L22:
        r9.recycle();
        return r11.build();
    L12:
        r0 = 0.0f;
        goto L13
    L8:
        r10 = 0.0f;
        goto L10
    L26:
        return null;
    L24:
        return null;
    }

    public final GoogleMapOptions ambientEnabled(boolean r1) {
        this.zzau = Boolean.valueOf(r1);
        return this;
    }

    public final GoogleMapOptions camera(CameraPosition r1) {
        this.zzal = r1;
        return this;
    }

    public final GoogleMapOptions compassEnabled(boolean r1) {
        this.zzan = Boolean.valueOf(r1);
        return this;
    }

    public final Boolean getAmbientEnabled() {
        return this.zzau;
    }

    public final CameraPosition getCamera() {
        return this.zzal;
    }

    public final Boolean getCompassEnabled() {
        return this.zzan;
    }

    public final LatLngBounds getLatLngBoundsForCameraTarget() {
        return this.zzax;
    }

    public final Boolean getLiteMode() {
        return this.zzas;
    }

    public final Boolean getMapToolbarEnabled() {
        return this.zzat;
    }

    public final int getMapType() {
        return this.mapType;
    }

    public final Float getMaxZoomPreference() {
        return this.zzaw;
    }

    public final Float getMinZoomPreference() {
        return this.zzav;
    }

    public final Boolean getRotateGesturesEnabled() {
        return this.zzar;
    }

    public final Boolean getScrollGesturesEnabled() {
        return this.zzao;
    }

    public final Boolean getScrollGesturesEnabledDuringRotateOrZoom() {
        return this.zzay;
    }

    public final Boolean getTiltGesturesEnabled() {
        return this.zzaq;
    }

    public final Boolean getUseViewLifecycleInFragment() {
        return this.zzak;
    }

    public final Boolean getZOrderOnTop() {
        return this.zzaj;
    }

    public final Boolean getZoomControlsEnabled() {
        return this.zzam;
    }

    public final Boolean getZoomGesturesEnabled() {
        return this.zzap;
    }

    public final GoogleMapOptions latLngBoundsForCameraTarget(LatLngBounds r1) {
        this.zzax = r1;
        return this;
    }

    public final GoogleMapOptions liteMode(boolean r1) {
        this.zzas = Boolean.valueOf(r1);
        return this;
    }

    public final GoogleMapOptions mapToolbarEnabled(boolean r1) {
        this.zzat = Boolean.valueOf(r1);
        return this;
    }

    public final GoogleMapOptions mapType(int r1) {
        this.mapType = r1;
        return this;
    }

    public final GoogleMapOptions maxZoomPreference(float r1) {
        this.zzaw = Float.valueOf(r1);
        return this;
    }

    public final GoogleMapOptions minZoomPreference(float r1) {
        this.zzav = Float.valueOf(r1);
        return this;
    }

    public final GoogleMapOptions rotateGesturesEnabled(boolean r1) {
        this.zzar = Boolean.valueOf(r1);
        return this;
    }

    public final GoogleMapOptions scrollGesturesEnabled(boolean r1) {
        this.zzao = Boolean.valueOf(r1);
        return this;
    }

    public final GoogleMapOptions scrollGesturesEnabledDuringRotateOrZoom(boolean r1) {
        this.zzay = Boolean.valueOf(r1);
        return this;
    }

    public final GoogleMapOptions tiltGesturesEnabled(boolean r1) {
        this.zzaq = Boolean.valueOf(r1);
        return this;
    }

    public final String toString() {
        return Objects.toStringHelper(this).add("MapType", Integer.valueOf(this.mapType)).add("LiteMode", this.zzas).add("Camera", this.zzal).add("CompassEnabled", this.zzan).add("ZoomControlsEnabled", this.zzam).add("ScrollGesturesEnabled", this.zzao).add("ZoomGesturesEnabled", this.zzap).add("TiltGesturesEnabled", this.zzaq).add("RotateGesturesEnabled", this.zzar).add("ScrollGesturesEnabledDuringRotateOrZoom", this.zzay).add("MapToolbarEnabled", this.zzat).add("AmbientEnabled", this.zzau).add("MinZoomPreference", this.zzav).add("MaxZoomPreference", this.zzaw).add("LatLngBoundsForCameraTarget", this.zzax).add("ZOrderOnTop", this.zzaj).add("UseViewLifecycleInFragment", this.zzak).toString();
    }

    public final GoogleMapOptions useViewLifecycleInFragment(boolean r1) {
        this.zzak = Boolean.valueOf(r1);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        int r0 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeByte(r5, 2, com.google.android.gms.maps.internal.zza.zza(this.zzaj));
        SafeParcelWriter.writeByte(r5, 3, com.google.android.gms.maps.internal.zza.zza(this.zzak));
        SafeParcelWriter.writeInt(r5, 4, getMapType());
        SafeParcelWriter.writeParcelable(r5, 5, getCamera(), r6, false);
        SafeParcelWriter.writeByte(r5, 6, com.google.android.gms.maps.internal.zza.zza(this.zzam));
        SafeParcelWriter.writeByte(r5, 7, com.google.android.gms.maps.internal.zza.zza(this.zzan));
        SafeParcelWriter.writeByte(r5, 8, com.google.android.gms.maps.internal.zza.zza(this.zzao));
        SafeParcelWriter.writeByte(r5, 9, com.google.android.gms.maps.internal.zza.zza(this.zzap));
        SafeParcelWriter.writeByte(r5, 10, com.google.android.gms.maps.internal.zza.zza(this.zzaq));
        SafeParcelWriter.writeByte(r5, 11, com.google.android.gms.maps.internal.zza.zza(this.zzar));
        SafeParcelWriter.writeByte(r5, 12, com.google.android.gms.maps.internal.zza.zza(this.zzas));
        SafeParcelWriter.writeByte(r5, 14, com.google.android.gms.maps.internal.zza.zza(this.zzat));
        SafeParcelWriter.writeByte(r5, 15, com.google.android.gms.maps.internal.zza.zza(this.zzau));
        SafeParcelWriter.writeFloatObject(r5, 16, getMinZoomPreference(), false);
        SafeParcelWriter.writeFloatObject(r5, 17, getMaxZoomPreference(), false);
        SafeParcelWriter.writeParcelable(r5, 18, getLatLngBoundsForCameraTarget(), r6, false);
        SafeParcelWriter.writeByte(r5, 19, com.google.android.gms.maps.internal.zza.zza(this.zzay));
        SafeParcelWriter.finishObjectHeader(r5, r0);
    }

    public final GoogleMapOptions zOrderOnTop(boolean r1) {
        this.zzaj = Boolean.valueOf(r1);
        return this;
    }

    public final GoogleMapOptions zoomControlsEnabled(boolean r1) {
        this.zzam = Boolean.valueOf(r1);
        return this;
    }

    public final GoogleMapOptions zoomGesturesEnabled(boolean r1) {
        this.zzap = Boolean.valueOf(r1);
        return this;
    }
}
