package com.google.android.gms.maps;

import android.graphics.Point;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import com.google.android.gms.maps.model.StreetViewSource;

/* JADX INFO: loaded from: classes3.dex */
public class StreetViewPanorama {
    private final IStreetViewPanoramaDelegate zzbo;

    public interface OnStreetViewPanoramaCameraChangeListener {
        void onStreetViewPanoramaCameraChange(StreetViewPanoramaCamera r1);
    }

    public interface OnStreetViewPanoramaChangeListener {
        void onStreetViewPanoramaChange(StreetViewPanoramaLocation r1);
    }

    public interface OnStreetViewPanoramaClickListener {
        void onStreetViewPanoramaClick(StreetViewPanoramaOrientation r1);
    }

    public interface OnStreetViewPanoramaLongClickListener {
        void onStreetViewPanoramaLongClick(StreetViewPanoramaOrientation r1);
    }

    public StreetViewPanorama(@NonNull IStreetViewPanoramaDelegate r2) {
        this.zzbo = (IStreetViewPanoramaDelegate) Preconditions.checkNotNull(r2, "delegate");
    }

    public void animateTo(StreetViewPanoramaCamera r2, long r3) {
        this.zzbo.animateTo(r2, r3);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public StreetViewPanoramaLocation getLocation() {
        return this.zzbo.getStreetViewPanoramaLocation();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public StreetViewPanoramaCamera getPanoramaCamera() {
        return this.zzbo.getPanoramaCamera();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public boolean isPanningGesturesEnabled() {
        return this.zzbo.isPanningGesturesEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public boolean isStreetNamesEnabled() {
        return this.zzbo.isStreetNamesEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public boolean isUserNavigationEnabled() {
        return this.zzbo.isUserNavigationEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public boolean isZoomGesturesEnabled() {
        return this.zzbo.isZoomGesturesEnabled();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public Point orientationToPoint(StreetViewPanoramaOrientation r2) {
        IObjectWrapper r3 = this.zzbo.orientationToPoint(r2);     // Catch: RemoteException -> L8
        if (r3 != null) goto L6;
        return null;
    L6:
        return (Point) ObjectWrapper.unwrap(r3);
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public StreetViewPanoramaOrientation pointToOrientation(Point r2) {
        return this.zzbo.pointToOrientation(ObjectWrapper.wrap(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnStreetViewPanoramaCameraChangeListener(OnStreetViewPanoramaCameraChangeListener r3) {
        if (r3 != null) goto L5;
        this.zzbo.setOnStreetViewPanoramaCameraChangeListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzbo.setOnStreetViewPanoramaCameraChangeListener(new zzae(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnStreetViewPanoramaChangeListener(OnStreetViewPanoramaChangeListener r3) {
        if (r3 != null) goto L5;
        this.zzbo.setOnStreetViewPanoramaChangeListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzbo.setOnStreetViewPanoramaChangeListener(new zzad(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnStreetViewPanoramaClickListener(OnStreetViewPanoramaClickListener r3) {
        if (r3 != null) goto L5;
        this.zzbo.setOnStreetViewPanoramaClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzbo.setOnStreetViewPanoramaClickListener(new zzaf(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final void setOnStreetViewPanoramaLongClickListener(OnStreetViewPanoramaLongClickListener r3) {
        if (r3 != null) goto L5;
        this.zzbo.setOnStreetViewPanoramaLongClickListener(null);     // Catch: RemoteException -> L7
        return;
    L5:
        this.zzbo.setOnStreetViewPanoramaLongClickListener(new zzag(this, r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public void setPanningGesturesEnabled(boolean r2) {
        this.zzbo.enablePanning(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public void setPosition(LatLng r2) {
        this.zzbo.setPosition(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public void setPosition(LatLng r2, int r3) {
        this.zzbo.setPositionWithRadius(r2, r3);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public void setPosition(LatLng r2, int r3, StreetViewSource r4) {
        this.zzbo.setPositionWithRadiusAndSource(r2, r3, r4);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public void setPosition(LatLng r2, StreetViewSource r3) {
        this.zzbo.setPositionWithSource(r2, r3);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public void setPosition(String r2) {
        this.zzbo.setPositionWithID(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public void setStreetNamesEnabled(boolean r2) {
        this.zzbo.enableStreetNames(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public void setUserNavigationEnabled(boolean r2) {
        this.zzbo.enableUserNavigation(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public void setZoomGesturesEnabled(boolean r2) {
        this.zzbo.enableZoom(r2);     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
