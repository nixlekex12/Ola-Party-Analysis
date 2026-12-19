package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbx extends com.google.android.gms.internal.maps.zza implements IUiSettingsDelegate {
    zzbx(IBinder r2) {
        super(r2, "com.google.android.gms.maps.internal.IUiSettingsDelegate");
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isCompassEnabled() throws RemoteException {
        Parcel r0 = zza(10, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isIndoorLevelPickerEnabled() throws RemoteException {
        Parcel r0 = zza(17, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isMapToolbarEnabled() throws RemoteException {
        Parcel r0 = zza(19, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isMyLocationButtonEnabled() throws RemoteException {
        Parcel r0 = zza(11, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isRotateGesturesEnabled() throws RemoteException {
        Parcel r0 = zza(15, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isScrollGesturesEnabled() throws RemoteException {
        Parcel r0 = zza(12, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isScrollGesturesEnabledDuringRotateOrZoom() throws RemoteException {
        Parcel r0 = zza(21, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isTiltGesturesEnabled() throws RemoteException {
        Parcel r0 = zza(14, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isZoomControlsEnabled() throws RemoteException {
        Parcel r0 = zza(9, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final boolean isZoomGesturesEnabled() throws RemoteException {
        Parcel r0 = zza(13, zza());
        boolean r1 = com.google.android.gms.internal.maps.zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setAllGesturesEnabled(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(8, r0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setCompassEnabled(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(2, r0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setIndoorLevelPickerEnabled(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(16, r0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setMapToolbarEnabled(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(18, r0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setMyLocationButtonEnabled(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(3, r0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setRotateGesturesEnabled(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(7, r0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setScrollGesturesEnabled(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(4, r0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setScrollGesturesEnabledDuringRotateOrZoom(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(20, r0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setTiltGesturesEnabled(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(6, r0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setZoomControlsEnabled(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(1, r0);
    }

    @Override // com.google.android.gms.maps.internal.IUiSettingsDelegate
    public final void setZoomGesturesEnabled(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.writeBoolean(r0, r2);
        zzb(5, r0);
    }
}
