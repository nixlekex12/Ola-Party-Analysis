package com.google.android.gms.internal.maps;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp extends zza implements zzn {
    zzp(IBinder r2) {
        super(r2, "com.google.android.gms.maps.model.internal.IIndoorBuildingDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final int getActiveLevelIndex() throws RemoteException {
        Parcel r0 = zza(1, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final int getDefaultLevelIndex() throws RemoteException {
        Parcel r0 = zza(2, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final List<IBinder> getLevels() throws RemoteException {
        Parcel r0 = zza(3, zza());
        ArrayList<IBinder> r1 = r0.createBinderArrayList();
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final boolean isUnderground() throws RemoteException {
        Parcel r0 = zza(4, zza());
        boolean r1 = zzc.zza(r0);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final boolean zzb(zzn r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        Parcel r3 = zza(5, r0);
        boolean r1 = zzc.zza(r3);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zzn
    public final int zzj() throws RemoteException {
        Parcel r0 = zza(6, zza());
        int r1 = r0.readInt();
        r0.recycle();
        return r1;
    }
}
