package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;

/* JADX INFO: loaded from: classes3.dex */
public final class zzv extends zza implements zzt {
    zzv(IBinder r2) {
        super(r2, "com.google.android.gms.maps.model.internal.IMarkerDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final float getAlpha() throws RemoteException {
        Parcel r0 = zza(26, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final String getId() throws RemoteException {
        Parcel r0 = zza(2, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final LatLng getPosition() throws RemoteException {
        Parcel r0 = zza(4, zza());
        LatLng r1 = (LatLng) zzc.zza(r0, LatLng.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final float getRotation() throws RemoteException {
        Parcel r0 = zza(23, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final String getSnippet() throws RemoteException {
        Parcel r0 = zza(8, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final String getTitle() throws RemoteException {
        Parcel r0 = zza(6, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final float getZIndex() throws RemoteException {
        Parcel r0 = zza(28, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void hideInfoWindow() throws RemoteException {
        zzb(12, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final boolean isDraggable() throws RemoteException {
        Parcel r0 = zza(10, zza());
        boolean r1 = zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final boolean isFlat() throws RemoteException {
        Parcel r0 = zza(21, zza());
        boolean r1 = zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final boolean isInfoWindowShown() throws RemoteException {
        Parcel r0 = zza(13, zza());
        boolean r1 = zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final boolean isVisible() throws RemoteException {
        Parcel r0 = zza(15, zza());
        boolean r1 = zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void remove() throws RemoteException {
        zzb(1, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setAlpha(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        zzb(25, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setAnchor(float r2, float r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        r0.writeFloat(r3);
        zzb(19, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setDraggable(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.writeBoolean(r0, r2);
        zzb(9, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setFlat(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.writeBoolean(r0, r2);
        zzb(20, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setInfoWindowAnchor(float r2, float r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        r0.writeFloat(r3);
        zzb(24, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setPosition(LatLng r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        zzb(3, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setRotation(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        zzb(22, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setSnippet(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzb(7, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setTitle(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzb(5, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setVisible(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.writeBoolean(r0, r2);
        zzb(14, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void setZIndex(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        zzb(27, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void showInfoWindow() throws RemoteException {
        zzb(11, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void zze(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        zzb(29, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final void zzg(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        zzb(18, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final int zzj() throws RemoteException {
        Parcel r0 = zza(17, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final boolean zzj(zzt r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        Parcel r3 = zza(16, r0);
        boolean r1 = zzc.zza(r3);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzt
    public final IObjectWrapper zzk() throws RemoteException {
        Parcel r0 = zza(30, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }
}
