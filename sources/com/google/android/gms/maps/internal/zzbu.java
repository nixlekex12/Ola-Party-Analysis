package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.StreetViewPanoramaCamera;
import com.google.android.gms.maps.model.StreetViewPanoramaLocation;
import com.google.android.gms.maps.model.StreetViewPanoramaOrientation;
import com.google.android.gms.maps.model.StreetViewSource;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbu extends com.google.android.gms.internal.maps.zza implements IStreetViewPanoramaDelegate {
    zzbu(IBinder r2) {
        super(r2, "com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void animateTo(StreetViewPanoramaCamera r2, long r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        r0.writeLong(r3);
        zzb(9, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void enablePanning(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(2, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void enableStreetNames(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(4, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void enableUserNavigation(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(3, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void enableZoom(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(1, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final StreetViewPanoramaCamera getPanoramaCamera() throws RemoteException {
        Parcel r0 = zza(10, zza());
        StreetViewPanoramaCamera r1 = (StreetViewPanoramaCamera) com.google.android.gms.internal.maps.zzc.zza(r0, StreetViewPanoramaCamera.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final StreetViewPanoramaLocation getStreetViewPanoramaLocation() throws RemoteException {
        Parcel r0 = zza(14, zza());
        StreetViewPanoramaLocation r1 = (StreetViewPanoramaLocation) com.google.android.gms.internal.maps.zzc.zza(r0, StreetViewPanoramaLocation.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final boolean isPanningGesturesEnabled() throws RemoteException {
        Parcel r0 = zza(6, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final boolean isStreetNamesEnabled() throws RemoteException {
        Parcel r0 = zza(8, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final boolean isUserNavigationEnabled() throws RemoteException {
        Parcel r0 = zza(7, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final boolean isZoomGesturesEnabled() throws RemoteException {
        Parcel r0 = zza(5, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final IObjectWrapper orientationToPoint(StreetViewPanoramaOrientation r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        Parcel r3 = zza(19, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final StreetViewPanoramaOrientation pointToOrientation(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        Parcel r3 = zza(18, r0);
        StreetViewPanoramaOrientation r1 = (StreetViewPanoramaOrientation) com.google.android.gms.internal.maps.zzc.zza(r3, StreetViewPanoramaOrientation.CREATOR);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void setOnStreetViewPanoramaCameraChangeListener(zzbh r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        zzb(16, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void setOnStreetViewPanoramaChangeListener(zzbj r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        zzb(15, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void setOnStreetViewPanoramaClickListener(zzbl r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        zzb(17, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void setOnStreetViewPanoramaLongClickListener(zzbn r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        zzb(20, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void setPosition(LatLng r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        zzb(12, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void setPositionWithID(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzb(11, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void setPositionWithRadius(LatLng r2, int r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        r0.writeInt(r3);
        zzb(13, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void setPositionWithRadiusAndSource(LatLng r2, int r3, StreetViewSource r4) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        r0.writeInt(r3);
        com.google.android.gms.internal.maps.zzc.zza(r0, r4);
        zzb(22, r0);
    }

    @Override // com.google.android.gms.maps.internal.IStreetViewPanoramaDelegate
    public final void setPositionWithSource(LatLng r2, StreetViewSource r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        com.google.android.gms.internal.maps.zzc.zza(r0, r3);
        zzb(21, r0);
    }
}
