package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.PatternItem;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzj extends zza implements zzh {
    zzj(IBinder r2) {
        super(r2, "com.google.android.gms.maps.model.internal.ICircleDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final LatLng getCenter() throws RemoteException {
        Parcel r0 = zza(4, zza());
        LatLng r1 = (LatLng) zzc.zza(r0, LatLng.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final int getFillColor() throws RemoteException {
        Parcel r0 = zza(12, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final String getId() throws RemoteException {
        Parcel r0 = zza(2, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final double getRadius() throws RemoteException {
        Parcel r0 = zza(6, zza());
        double r1 = r0.readDouble();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final int getStrokeColor() throws RemoteException {
        Parcel r0 = zza(10, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final List<PatternItem> getStrokePattern() throws RemoteException {
        Parcel r0 = zza(22, zza());
        ArrayList r1 = r0.createTypedArrayList(PatternItem.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final float getStrokeWidth() throws RemoteException {
        Parcel r0 = zza(8, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final float getZIndex() throws RemoteException {
        Parcel r0 = zza(14, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final boolean isClickable() throws RemoteException {
        Parcel r0 = zza(20, zza());
        boolean r1 = zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final boolean isVisible() throws RemoteException {
        Parcel r0 = zza(16, zza());
        boolean r1 = zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final void remove() throws RemoteException {
        zzb(1, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final void setCenter(LatLng r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        zzb(3, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final void setClickable(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.writeBoolean(r0, r2);
        zzb(19, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final void setFillColor(int r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        zzb(11, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final void setRadius(double r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeDouble(r2);
        zzb(5, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final void setStrokeColor(int r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        zzb(9, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final void setStrokePattern(List<PatternItem> r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeTypedList(r2);
        zzb(21, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final void setStrokeWidth(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        zzb(7, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final void setVisible(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.writeBoolean(r0, r2);
        zzb(15, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final void setZIndex(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        zzb(13, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final boolean zzb(zzh r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        Parcel r3 = zza(17, r0);
        boolean r1 = zzc.zza(r3);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final void zze(IObjectWrapper r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        zzb(23, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final int zzj() throws RemoteException {
        Parcel r0 = zza(18, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzh
    public final IObjectWrapper zzk() throws RemoteException {
        Parcel r0 = zza(24, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }
}
