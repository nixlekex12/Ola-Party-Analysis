package com.google.android.gms.maps;

import android.graphics.Bitmap;
import android.location.Location;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.internal.IGoogleMapDelegate;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.GroundOverlay;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.IndoorBuilding;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PointOfInterest;
import com.google.android.gms.maps.model.Polygon;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.Polyline;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.TileOverlay;
import com.google.android.gms.maps.model.TileOverlayOptions;

/* JADX INFO: loaded from: classes3.dex */
public final class GoogleMap {
    private final IGoogleMapDelegate zzg;
    private UiSettings zzh;

    public interface CancelableCallback {
        void onCancel();

        void onFinish();
    }

    public interface InfoWindowAdapter {
        View getInfoContents(Marker r1);

        View getInfoWindow(Marker r1);
    }

    @Deprecated
    public interface OnCameraChangeListener {
        void onCameraChange(CameraPosition r1);
    }

    public interface OnCameraIdleListener {
        void onCameraIdle();
    }

    public interface OnCameraMoveCanceledListener {
        void onCameraMoveCanceled();
    }

    public interface OnCameraMoveListener {
        void onCameraMove();
    }

    public interface OnCameraMoveStartedListener {
        void onCameraMoveStarted(int r1);
    }

    public interface OnCircleClickListener {
        void onCircleClick(Circle r1);
    }

    public interface OnGroundOverlayClickListener {
        void onGroundOverlayClick(GroundOverlay r1);
    }

    public interface OnIndoorStateChangeListener {
        void onIndoorBuildingFocused();

        void onIndoorLevelActivated(IndoorBuilding r1);
    }

    public interface OnInfoWindowClickListener {
        void onInfoWindowClick(Marker r1);
    }

    public interface OnInfoWindowCloseListener {
        void onInfoWindowClose(Marker r1);
    }

    public interface OnInfoWindowLongClickListener {
        void onInfoWindowLongClick(Marker r1);
    }

    public interface OnMapClickListener {
        void onMapClick(LatLng r1);
    }

    public interface OnMapLoadedCallback {
        void onMapLoaded();
    }

    public interface OnMapLongClickListener {
        void onMapLongClick(LatLng r1);
    }

    public interface OnMarkerClickListener {
        boolean onMarkerClick(Marker r1);
    }

    public interface OnMarkerDragListener {
        void onMarkerDrag(Marker r1);

        void onMarkerDragEnd(Marker r1);

        void onMarkerDragStart(Marker r1);
    }

    public interface OnMyLocationButtonClickListener {
        boolean onMyLocationButtonClick();
    }

    @Deprecated
    public interface OnMyLocationChangeListener {
        void onMyLocationChange(Location r1);
    }

    public interface OnMyLocationClickListener {
        void onMyLocationClick(@NonNull Location r1);
    }

    public interface OnPoiClickListener {
        void onPoiClick(PointOfInterest r1);
    }

    public interface OnPolygonClickListener {
        void onPolygonClick(Polygon r1);
    }

    public interface OnPolylineClickListener {
        void onPolylineClick(Polyline r1);
    }

    public interface SnapshotReadyCallback {
        void onSnapshotReady(Bitmap r1);
    }

    private static final class zza extends com.google.android.gms.maps.internal.zzd {
        private final CancelableCallback zzai;

        zza(CancelableCallback r1) {
            this.zzai = r1;
        }

        @Override // com.google.android.gms.maps.internal.zzc
        public final void onCancel() {
            this.zzai.onCancel();
        }

        @Override // com.google.android.gms.maps.internal.zzc
        public final void onFinish() {
            this.zzai.onFinish();
        }
    }

    public GoogleMap(IGoogleMapDelegate r1) {
        this.zzg = (IGoogleMapDelegate) Preconditions.checkNotNull(r1);
    }

    public final Circle addCircle(CircleOptions r3) {
        return new Circle(this.zzg.addCircle(r3));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final GroundOverlay addGroundOverlay(GroundOverlayOptions r2) {
        com.google.android.gms.internal.maps.zzk r3 = this.zzg.addGroundOverlay(r2);     // Catch: RemoteException -> L8
        if (r3 == null) goto L6;
        return new GroundOverlay(r3);
    L6:
        return null;
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final Marker addMarker(MarkerOptions r2) {
        com.google.android.gms.internal.maps.zzt r3 = this.zzg.addMarker(r2);     // Catch: RemoteException -> L8
        if (r3 == null) goto L6;
        return new Marker(r3);
    L6:
        return null;
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final Polygon addPolygon(PolygonOptions r3) {
        return new Polygon(this.zzg.addPolygon(r3));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final Polyline addPolyline(PolylineOptions r3) {
        return new Polyline(this.zzg.addPolyline(r3));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final TileOverlay addTileOverlay(TileOverlayOptions r2) {
        com.google.android.gms.internal.maps.zzac r3 = this.zzg.addTileOverlay(r2);     // Catch: RemoteException -> L8
        if (r3 == null) goto L6;
        return new TileOverlay(r3);
    L6:
        return null;
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void animateCamera(CameraUpdate r2) {
        this.zzg.animateCamera(r2.zzb());     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void animateCamera(CameraUpdate r3, int r4, CancelableCallback r5) {
        IGoogleMapDelegate r0 = this.zzg;     // Catch: RemoteException -> L8
        IObjectWrapper r6 = r3.zzb();     // Catch: RemoteException -> L8
        if (r5 != null) goto L5;
        zza r7 = null;
    L6:
        r0.animateCameraWithDurationAndCallback(r6, r4, r7);     // Catch: RemoteException -> L8
        return;
    L5:
        r7 = new zza(r5);     // Catch: RemoteException -> L8
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void animateCamera(CameraUpdate r3, CancelableCallback r4) {
        IGoogleMapDelegate r0 = this.zzg;     // Catch: RemoteException -> L8
        IObjectWrapper r5 = r3.zzb();     // Catch: RemoteException -> L8
        if (r4 != null) goto L5;
        zza r6 = null;
    L6:
        r0.animateCameraWithCallback(r5, r6);     // Catch: RemoteException -> L8
        return;
    L5:
        r6 = new zza(r4);     // Catch: RemoteException -> L8
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void clear() {
        this.zzg.clear();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final CameraPosition getCameraPosition() {
        return this.zzg.getCameraPosition();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final IndoorBuilding getFocusedBuilding() {
        com.google.android.gms.internal.maps.zzn r0 = this.zzg.getFocusedBuilding();     // Catch: RemoteException -> L8
        if (r0 == null) goto L6;
        return new IndoorBuilding(r0);
    L6:
        return null;
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int getMapType() {
        return this.zzg.getMapType();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getMaxZoomLevel() {
        return this.zzg.getMaxZoomLevel();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final float getMinZoomLevel() {
        return this.zzg.getMinZoomLevel();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @Deprecated
    public final Location getMyLocation() {
        return this.zzg.getMyLocation();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final Projection getProjection() {
        return new Projection(this.zzg.getProjection());
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final UiSettings getUiSettings() {
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    L3:
        if (this.zzh != null) goto L5;
        this.zzh = new UiSettings(this.zzg.getUiSettings());     // Catch: RemoteException -> L7
    L5:
        return this.zzh;
    }

    public final boolean isBuildingsEnabled() {
        return this.zzg.isBuildingsEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isIndoorEnabled() {
        return this.zzg.isIndoorEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isMyLocationEnabled() {
        return this.zzg.isMyLocationEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isTrafficEnabled() {
        return this.zzg.isTrafficEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void moveCamera(CameraUpdate r2) {
        this.zzg.moveCamera(r2.zzb());     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void resetMinMaxZoomPreference() {
        this.zzg.resetMinMaxZoomPreference();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setBuildingsEnabled(boolean r2) {
        this.zzg.setBuildingsEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setContentDescription(String r2) {
        this.zzg.setContentDescription(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean setIndoorEnabled(boolean r2) {
        return this.zzg.setIndoorEnabled(r2);
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setInfoWindowAdapter(InfoWindowAdapter r3) {
        if (r3 != null) goto L5;
        this.zzg.setInfoWindowAdapter(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setInfoWindowAdapter(new zzg(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setLatLngBoundsForCameraTarget(LatLngBounds r2) {
        this.zzg.setLatLngBoundsForCameraTarget(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setLocationSource(LocationSource r3) {
        if (r3 != null) goto L5;
        this.zzg.setLocationSource(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setLocationSource(new zzl(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean setMapStyle(@Nullable MapStyleOptions r2) {
        return this.zzg.setMapStyle(r2);
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setMapType(int r2) {
        this.zzg.setMapType(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setMaxZoomPreference(float r2) {
        this.zzg.setMaxZoomPreference(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setMinZoomPreference(float r2) {
        this.zzg.setMinZoomPreference(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @RequiresPermission
    public final void setMyLocationEnabled(boolean r2) {
        this.zzg.setMyLocationEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @Deprecated
    public final void setOnCameraChangeListener(@Nullable OnCameraChangeListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnCameraChangeListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnCameraChangeListener(new zzt(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnCameraIdleListener(@Nullable OnCameraIdleListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnCameraIdleListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnCameraIdleListener(new zzx(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnCameraMoveCanceledListener(@Nullable OnCameraMoveCanceledListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnCameraMoveCanceledListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnCameraMoveCanceledListener(new zzw(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnCameraMoveListener(@Nullable OnCameraMoveListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnCameraMoveListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnCameraMoveListener(new zzv(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnCameraMoveStartedListener(@Nullable OnCameraMoveStartedListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnCameraMoveStartedListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnCameraMoveStartedListener(new zzu(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnCircleClickListener(OnCircleClickListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnCircleClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnCircleClickListener(new zzo(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnGroundOverlayClickListener(OnGroundOverlayClickListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnGroundOverlayClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnGroundOverlayClickListener(new zzn(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnIndoorStateChangeListener(OnIndoorStateChangeListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnIndoorStateChangeListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnIndoorStateChangeListener(new com.google.android.gms.maps.zza(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnInfoWindowClickListener(@Nullable OnInfoWindowClickListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnInfoWindowClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnInfoWindowClickListener(new zzd(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnInfoWindowCloseListener(@Nullable OnInfoWindowCloseListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnInfoWindowCloseListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnInfoWindowCloseListener(new zzf(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnInfoWindowLongClickListener(@Nullable OnInfoWindowLongClickListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnInfoWindowLongClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnInfoWindowLongClickListener(new zze(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnMapClickListener(@Nullable OnMapClickListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnMapClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnMapClickListener(new zzy(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnMapLoadedCallback(OnMapLoadedCallback r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnMapLoadedCallback(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnMapLoadedCallback(new zzk(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnMapLongClickListener(@Nullable OnMapLongClickListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnMapLongClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnMapLongClickListener(new zzz(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnMarkerClickListener(@Nullable OnMarkerClickListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnMarkerClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnMarkerClickListener(new zzb(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnMarkerDragListener(@Nullable OnMarkerDragListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnMarkerDragListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnMarkerDragListener(new zzc(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnMyLocationButtonClickListener(@Nullable OnMyLocationButtonClickListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnMyLocationButtonClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnMyLocationButtonClickListener(new zzi(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    @Deprecated
    public final void setOnMyLocationChangeListener(@Nullable OnMyLocationChangeListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnMyLocationChangeListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnMyLocationChangeListener(new zzh(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnMyLocationClickListener(@Nullable OnMyLocationClickListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnMyLocationClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnMyLocationClickListener(new zzj(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnPoiClickListener(OnPoiClickListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnPoiClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnPoiClickListener(new zzs(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnPolygonClickListener(OnPolygonClickListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnPolygonClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnPolygonClickListener(new zzp(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnPolylineClickListener(OnPolylineClickListener r3) {
        if (r3 != null) goto L5;
        this.zzg.setOnPolylineClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzg.setOnPolylineClickListener(new zzq(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setPadding(int r2, int r3, int r4, int r5) {
        this.zzg.setPadding(r2, r3, r4, r5);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setTrafficEnabled(boolean r2) {
        this.zzg.setTrafficEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void snapshot(SnapshotReadyCallback r2) {
        snapshot(r2, null);
    }

    public final void snapshot(SnapshotReadyCallback r3, Bitmap r4) {
        if (r4 == null) goto L4;
        IObjectWrapper r5 = ObjectWrapper.wrap(r4);
    L5:
        ObjectWrapper r6 = (ObjectWrapper) r5;
        this.zzg.snapshot(new zzr(this, r3), r6);     // Catch: RemoteException -> L8
        return;
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    L4:
        r5 = null;
        goto L5
    }

    public final void stopAnimation() {
        this.zzg.stopAnimation();     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
