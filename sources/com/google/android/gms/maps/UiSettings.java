package com.google.android.gms.maps;

import android.os.RemoteException;
import com.google.android.gms.maps.internal.IUiSettingsDelegate;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class UiSettings {
    private final IUiSettingsDelegate zzcj;

    UiSettings(IUiSettingsDelegate r1) {
        this.zzcj = r1;
    }

    public final boolean isCompassEnabled() {
        return this.zzcj.isCompassEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isIndoorLevelPickerEnabled() {
        return this.zzcj.isIndoorLevelPickerEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isMapToolbarEnabled() {
        return this.zzcj.isMapToolbarEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isMyLocationButtonEnabled() {
        return this.zzcj.isMyLocationButtonEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isRotateGesturesEnabled() {
        return this.zzcj.isRotateGesturesEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isScrollGesturesEnabled() {
        return this.zzcj.isScrollGesturesEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isScrollGesturesEnabledDuringRotateOrZoom() {
        return this.zzcj.isScrollGesturesEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isTiltGesturesEnabled() {
        return this.zzcj.isTiltGesturesEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isZoomControlsEnabled() {
        return this.zzcj.isZoomControlsEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isZoomGesturesEnabled() {
        return this.zzcj.isZoomGesturesEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setAllGesturesEnabled(boolean r2) {
        this.zzcj.setAllGesturesEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setCompassEnabled(boolean r2) {
        this.zzcj.setCompassEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setIndoorLevelPickerEnabled(boolean r2) {
        this.zzcj.setIndoorLevelPickerEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setMapToolbarEnabled(boolean r2) {
        this.zzcj.setMapToolbarEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setMyLocationButtonEnabled(boolean r2) {
        this.zzcj.setMyLocationButtonEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setRotateGesturesEnabled(boolean r2) {
        this.zzcj.setRotateGesturesEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setScrollGesturesEnabled(boolean r2) {
        this.zzcj.setScrollGesturesEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setScrollGesturesEnabledDuringRotateOrZoom(boolean r2) {
        this.zzcj.setScrollGesturesEnabledDuringRotateOrZoom(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setTiltGesturesEnabled(boolean r2) {
        this.zzcj.setTiltGesturesEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setZoomControlsEnabled(boolean r2) {
        this.zzcj.setZoomControlsEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setZoomGesturesEnabled(boolean r2) {
        this.zzcj.setZoomGesturesEnabled(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
