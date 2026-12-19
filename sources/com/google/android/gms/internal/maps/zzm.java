package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;

/* JADX INFO: loaded from: classes3.dex */
public final class zzm extends zza implements zzk {
    zzm(IBinder r2) {
        super(r2, "com.google.android.gms.maps.model.internal.IGroundOverlayDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final float getBearing() throws RemoteException {
        Parcel r0 = zza(12, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final LatLngBounds getBounds() throws RemoteException {
        Parcel r0 = zza(10, zza());
        LatLngBounds r1 = (LatLngBounds) zzc.zza(r0, LatLngBounds.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final float getHeight() throws RemoteException {
        Parcel r0 = zza(8, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final String getId() throws RemoteException {
        Parcel r0 = zza(2, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final LatLng getPosition() throws RemoteException {
        Parcel r0 = zza(4, zza());
        LatLng r1 = (LatLng) zzc.zza(r0, LatLng.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final float getTransparency() throws RemoteException {
        Parcel r0 = zza(18, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final float getWidth() throws RemoteException {
        Parcel r0 = zza(7, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final float getZIndex() throws RemoteException {
        Parcel r0 = zza(14, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final boolean isClickable() throws RemoteException {
        Parcel r0 = zza(23, zza());
        boolean r1 = zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final boolean isVisible() throws RemoteException {
        Parcel r0 = zza(16, zza());
        boolean r1 = zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final void remove() throws RemoteException {
        zzb(1, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final void setBearing(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        zzb(11, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final void setClickable(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.writeBoolean(r0, r2);
        zzb(22, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final void setDimensions(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        zzb(5, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final void setPosition(LatLng r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        zzb(3, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final void setPositionFromBounds(LatLngBounds r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        zzb(9, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final void setTransparency(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        zzb(17, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final void setVisible(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.writeBoolean(r0, r2);
        zzb(15, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final void setZIndex(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        zzb(13, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final void zza(float r2, float r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        r0.writeFloat(r3);
        zzb(6, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final boolean zzb(zzk r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        Parcel r3 = zza(19, r0);
        boolean r1 = zzc.zza(r3);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final void zze(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        zzb(24, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final void zzf(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        zzb(21, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final int zzj() throws RemoteException {
        Parcel r0 = zza(20, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzk
    public final IObjectWrapper zzk() throws RemoteException {
        Parcel r0 = zza(25, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }
}
