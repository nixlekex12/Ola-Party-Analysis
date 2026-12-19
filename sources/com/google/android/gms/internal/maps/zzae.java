package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzae extends zza implements zzac {
    zzae(IBinder r2) {
        super(r2, "com.google.android.gms.maps.model.internal.ITileOverlayDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final void clearTileCache() throws RemoteException {
        zzb(2, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final boolean getFadeIn() throws RemoteException {
        Parcel r0 = zza(11, zza());
        boolean r1 = zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final String getId() throws RemoteException {
        Parcel r0 = zza(3, zza());
        String r1 = r0.readString();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final float getTransparency() throws RemoteException {
        Parcel r0 = zza(13, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final float getZIndex() throws RemoteException {
        Parcel r0 = zza(5, zza());
        float r1 = r0.readFloat();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final boolean isVisible() throws RemoteException {
        Parcel r0 = zza(7, zza());
        boolean r1 = zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final void remove() throws RemoteException {
        zzb(1, zza());
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final void setFadeIn(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.writeBoolean(r0, r2);
        zzb(10, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final void setTransparency(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        zzb(12, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final void setVisible(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.writeBoolean(r0, r2);
        zzb(6, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final void setZIndex(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        zzb(4, r0);
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final boolean zza(zzac r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        Parcel r3 = zza(8, r0);
        boolean r1 = zzc.zza(r3);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzac
    public final int zzj() throws RemoteException {
        Parcel r0 = zza(9, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }
}
