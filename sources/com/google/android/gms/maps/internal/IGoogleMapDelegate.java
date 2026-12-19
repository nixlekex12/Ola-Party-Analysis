package com.google.android.gms.maps.internal;

import android.location.Location;
import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.GroundOverlayOptions;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.TileOverlayOptions;

/* JADX INFO: loaded from: classes3.dex */
public interface IGoogleMapDelegate extends IInterface {
    com.google.android.gms.internal.maps.zzh addCircle(CircleOptions r1) throws RemoteException;

    com.google.android.gms.internal.maps.zzk addGroundOverlay(GroundOverlayOptions r1) throws RemoteException;

    com.google.android.gms.internal.maps.zzt addMarker(MarkerOptions r1) throws RemoteException;

    com.google.android.gms.internal.maps.zzw addPolygon(PolygonOptions r1) throws RemoteException;

    com.google.android.gms.internal.maps.zzz addPolyline(PolylineOptions r1) throws RemoteException;

    com.google.android.gms.internal.maps.zzac addTileOverlay(TileOverlayOptions r1) throws RemoteException;

    void animateCamera(IObjectWrapper r1) throws RemoteException;

    void animateCameraWithCallback(IObjectWrapper r1, zzc r2) throws RemoteException;

    void animateCameraWithDurationAndCallback(IObjectWrapper r1, int r2, zzc r3) throws RemoteException;

    void clear() throws RemoteException;

    CameraPosition getCameraPosition() throws RemoteException;

    com.google.android.gms.internal.maps.zzn getFocusedBuilding() throws RemoteException;

    void getMapAsync(zzap r1) throws RemoteException;

    int getMapType() throws RemoteException;

    float getMaxZoomLevel() throws RemoteException;

    float getMinZoomLevel() throws RemoteException;

    Location getMyLocation() throws RemoteException;

    IProjectionDelegate getProjection() throws RemoteException;

    IUiSettingsDelegate getUiSettings() throws RemoteException;

    boolean isBuildingsEnabled() throws RemoteException;

    boolean isIndoorEnabled() throws RemoteException;

    boolean isMyLocationEnabled() throws RemoteException;

    boolean isTrafficEnabled() throws RemoteException;

    void moveCamera(IObjectWrapper r1) throws RemoteException;

    void onCreate(Bundle r1) throws RemoteException;

    void onDestroy() throws RemoteException;

    void onEnterAmbient(Bundle r1) throws RemoteException;

    void onExitAmbient() throws RemoteException;

    void onLowMemory() throws RemoteException;

    void onPause() throws RemoteException;

    void onResume() throws RemoteException;

    void onSaveInstanceState(Bundle r1) throws RemoteException;

    void onStart() throws RemoteException;

    void onStop() throws RemoteException;

    void resetMinMaxZoomPreference() throws RemoteException;

    void setBuildingsEnabled(boolean r1) throws RemoteException;

    void setContentDescription(String r1) throws RemoteException;

    boolean setIndoorEnabled(boolean r1) throws RemoteException;

    void setInfoWindowAdapter(zzh r1) throws RemoteException;

    void setLatLngBoundsForCameraTarget(LatLngBounds r1) throws RemoteException;

    void setLocationSource(ILocationSourceDelegate r1) throws RemoteException;

    boolean setMapStyle(MapStyleOptions r1) throws RemoteException;

    void setMapType(int r1) throws RemoteException;

    void setMaxZoomPreference(float r1) throws RemoteException;

    void setMinZoomPreference(float r1) throws RemoteException;

    void setMyLocationEnabled(boolean r1) throws RemoteException;

    void setOnCameraChangeListener(zzl r1) throws RemoteException;

    void setOnCameraIdleListener(zzn r1) throws RemoteException;

    void setOnCameraMoveCanceledListener(zzp r1) throws RemoteException;

    void setOnCameraMoveListener(zzr r1) throws RemoteException;

    void setOnCameraMoveStartedListener(zzt r1) throws RemoteException;

    void setOnCircleClickListener(zzv r1) throws RemoteException;

    void setOnGroundOverlayClickListener(zzx r1) throws RemoteException;

    void setOnIndoorStateChangeListener(zzz r1) throws RemoteException;

    void setOnInfoWindowClickListener(zzab r1) throws RemoteException;

    void setOnInfoWindowCloseListener(zzad r1) throws RemoteException;

    void setOnInfoWindowLongClickListener(zzaf r1) throws RemoteException;

    void setOnMapClickListener(zzaj r1) throws RemoteException;

    void setOnMapLoadedCallback(zzal r1) throws RemoteException;

    void setOnMapLongClickListener(zzan r1) throws RemoteException;

    void setOnMarkerClickListener(zzar r1) throws RemoteException;

    void setOnMarkerDragListener(zzat r1) throws RemoteException;

    void setOnMyLocationButtonClickListener(zzav r1) throws RemoteException;

    void setOnMyLocationChangeListener(zzax r1) throws RemoteException;

    void setOnMyLocationClickListener(zzaz r1) throws RemoteException;

    void setOnPoiClickListener(zzbb r1) throws RemoteException;

    void setOnPolygonClickListener(zzbd r1) throws RemoteException;

    void setOnPolylineClickListener(zzbf r1) throws RemoteException;

    void setPadding(int r1, int r2, int r3, int r4) throws RemoteException;

    void setTrafficEnabled(boolean r1) throws RemoteException;

    void setWatermarkEnabled(boolean r1) throws RemoteException;

    void snapshot(zzbs r1, IObjectWrapper r2) throws RemoteException;

    void snapshotForTest(zzbs r1) throws RemoteException;

    void stopAnimation() throws RemoteException;

    boolean useViewLifecycleWhenInFragment() throws RemoteException;
}
