package com.google.android.gms.maps.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.maps.GoogleMapOptions;
import com.google.android.gms.maps.StreetViewPanoramaOptions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzf extends com.google.android.gms.internal.maps.zza implements zze {
    zzf(IBinder r2) {
        super(r2, "com.google.android.gms.maps.internal.ICreator");
    }

    @Override // com.google.android.gms.maps.internal.zze
    public final IMapViewDelegate zza(IObjectWrapper r3, GoogleMapOptions r4) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r3);
        com.google.android.gms.internal.maps.zzc.zza(r0, r4);
        Parcel r5 = zza(3, r0);
        IBinder r6 = r5.readStrongBinder();
        if (r6 != null) goto L5;
        IMapViewDelegate r7 = null;
    L9:
        r5.recycle();
        return r7;
    L5:
        IInterface r1 = r6.queryLocalInterface("com.google.android.gms.maps.internal.IMapViewDelegate");
        if ((r1 instanceof IMapViewDelegate) == false) goto L8;
        r7 = (IMapViewDelegate) r1;
        goto L9
    L8:
        r7 = new zzk(r6);
        goto L9
    }

    @Override // com.google.android.gms.maps.internal.zze
    public final IStreetViewPanoramaViewDelegate zza(IObjectWrapper r3, StreetViewPanoramaOptions r4) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r3);
        com.google.android.gms.internal.maps.zzc.zza(r0, r4);
        Parcel r5 = zza(7, r0);
        IBinder r6 = r5.readStrongBinder();
        if (r6 != null) goto L5;
        IStreetViewPanoramaViewDelegate r7 = null;
    L9:
        r5.recycle();
        return r7;
    L5:
        IInterface r1 = r6.queryLocalInterface("com.google.android.gms.maps.internal.IStreetViewPanoramaViewDelegate");
        if ((r1 instanceof IStreetViewPanoramaViewDelegate) == false) goto L8;
        r7 = (IStreetViewPanoramaViewDelegate) r1;
        goto L9
    L8:
        r7 = new zzbw(r6);
        goto L9
    }

    @Override // com.google.android.gms.maps.internal.zze
    public final void zza(IObjectWrapper r2, int r3) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r2);
        r0.writeInt(r3);
        zzb(6, r0);
    }

    @Override // com.google.android.gms.maps.internal.zze
    public final IMapFragmentDelegate zzc(IObjectWrapper r4) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r4);
        Parcel r5 = zza(2, r0);
        IBinder r1 = r5.readStrongBinder();
        if (r1 != null) goto L5;
        IMapFragmentDelegate r2 = null;
    L9:
        r5.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.maps.internal.IMapFragmentDelegate");
        if ((r3 instanceof IMapFragmentDelegate) == false) goto L8;
        r2 = (IMapFragmentDelegate) r3;
        goto L9
    L8:
        r2 = new zzj(r1);
        goto L9
    }

    @Override // com.google.android.gms.maps.internal.zze
    public final IStreetViewPanoramaFragmentDelegate zzd(IObjectWrapper r4) throws RemoteException {
        Parcel r0 = zza();
        com.google.android.gms.internal.maps.zzc.zza(r0, r4);
        Parcel r5 = zza(8, r0);
        IBinder r1 = r5.readStrongBinder();
        if (r1 != null) goto L5;
        IStreetViewPanoramaFragmentDelegate r2 = null;
    L9:
        r5.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.maps.internal.IStreetViewPanoramaFragmentDelegate");
        if ((r3 instanceof IStreetViewPanoramaFragmentDelegate) == false) goto L8;
        r2 = (IStreetViewPanoramaFragmentDelegate) r3;
        goto L9
    L8:
        r2 = new zzbv(r1);
        goto L9
    }

    @Override // com.google.android.gms.maps.internal.zze
    public final ICameraUpdateFactoryDelegate zze() throws RemoteException {
        Parcel r0 = zza(4, zza());
        IBinder r1 = r0.readStrongBinder();
        if (r1 != null) goto L5;
        ICameraUpdateFactoryDelegate r2 = null;
    L9:
        r0.recycle();
        return r2;
    L5:
        IInterface r3 = r1.queryLocalInterface("com.google.android.gms.maps.internal.ICameraUpdateFactoryDelegate");
        if ((r3 instanceof ICameraUpdateFactoryDelegate) == false) goto L8;
        r2 = (ICameraUpdateFactoryDelegate) r3;
        goto L9
    L8:
        r2 = new zzb(r1);
        goto L9
    }

    @Override // com.google.android.gms.maps.internal.zze
    public final com.google.android.gms.internal.maps.zze zzf() throws RemoteException {
        Parcel r0 = zza(5, zza());
        com.google.android.gms.internal.maps.zze r1 = com.google.android.gms.internal.maps.zzf.zzb(r0.readStrongBinder());
        r0.recycle();
        return r1;
    }
}
