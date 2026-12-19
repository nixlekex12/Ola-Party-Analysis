package com.google.android.gms.internal.maps;

import android.graphics.Bitmap;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: loaded from: classes3.dex */
public final class zzg extends zza implements zze {
    zzg(IBinder r2) {
        super(r2, "com.google.android.gms.maps.model.internal.IBitmapDescriptorFactoryDelegate");
    }

    @Override // com.google.android.gms.internal.maps.zze
    public final IObjectWrapper zza(float r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeFloat(r2);
        Parcel r3 = zza(5, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zze
    public final IObjectWrapper zza(int r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeInt(r2);
        Parcel r3 = zza(1, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zze
    public final IObjectWrapper zza(Bitmap r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zza(r0, r2);
        Parcel r3 = zza(6, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zze
    public final IObjectWrapper zza(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        Parcel r3 = zza(2, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zze
    public final IObjectWrapper zzb(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        Parcel r3 = zza(3, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zze
    public final IObjectWrapper zzc(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        Parcel r3 = zza(7, r0);
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r3.readStrongBinder());
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.maps.zze
    public final IObjectWrapper zzi() throws RemoteException {
        Parcel r0 = zza(4, zza());
        IObjectWrapper r1 = IObjectWrapper.Stub.asInterface(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }
}
