package com.google.android.gms.maps;

import android.graphics.Point;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.RuntimeRemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class CameraUpdateFactory {
    private static ICameraUpdateFactoryDelegate zzf;

    private CameraUpdateFactory() {
    }

    public static CameraUpdate newCameraPosition(CameraPosition r2) {
        return new CameraUpdate(zzc().newCameraPosition(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static CameraUpdate newLatLng(LatLng r2) {
        return new CameraUpdate(zzc().newLatLng(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds r2, int r3) {
        return new CameraUpdate(zzc().newLatLngBounds(r2, r3));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static CameraUpdate newLatLngBounds(LatLngBounds r2, int r3, int r4, int r5) {
        return new CameraUpdate(zzc().newLatLngBoundsWithSize(r2, r3, r4, r5));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static CameraUpdate newLatLngZoom(LatLng r2, float r3) {
        return new CameraUpdate(zzc().newLatLngZoom(r2, r3));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static CameraUpdate scrollBy(float r2, float r3) {
        return new CameraUpdate(zzc().scrollBy(r2, r3));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static CameraUpdate zoomBy(float r2) {
        return new CameraUpdate(zzc().zoomBy(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static CameraUpdate zoomBy(float r3, Point r4) {
        return new CameraUpdate(zzc().zoomByWithFocus(r3, r4.x, r4.y));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static CameraUpdate zoomIn() {
        return new CameraUpdate(zzc().zoomIn());
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static CameraUpdate zoomOut() {
        return new CameraUpdate(zzc().zoomOut());
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static CameraUpdate zoomTo(float r2) {
        return new CameraUpdate(zzc().zoomTo(r2));
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public static void zza(ICameraUpdateFactoryDelegate r0) {
        zzf = (ICameraUpdateFactoryDelegate) Preconditions.checkNotNull(r0);
    }

    private static ICameraUpdateFactoryDelegate zzc() {
        return (ICameraUpdateFactoryDelegate) Preconditions.checkNotNull(zzf, "CameraUpdateFactory is not initialized");
    }
}
