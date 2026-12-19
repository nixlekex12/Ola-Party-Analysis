package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.common.internal.ICancelToken;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LastLocationRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.SleepSegmentRequest;

/* JADX INFO: loaded from: classes3.dex */
public final class zzal extends zza implements zzam {
    zzal(IBinder r2) {
        super(r2, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final Location zzd() throws RemoteException {
        Parcel r0 = zzA(7, zza());
        Location r1 = (Location) zzc.zza(r0, Location.CREATOR);
        r0.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final ICancelToken zze(CurrentLocationRequest r2, zzao r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzc.zzd(r0, r3);
        Parcel r4 = zzA(87, r0);
        ICancelToken r5 = ICancelToken.Stub.asInterface(r4.readStrongBinder());
        r4.recycle();
        return r5;
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final LocationAvailability zzf(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        Parcel r3 = zzA(34, r0);
        LocationAvailability r1 = (LocationAvailability) zzc.zza(r3, LocationAvailability.CREATOR);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzg(GeofencingRequest r2, PendingIntent r3, zzak r4) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzc.zzc(r0, r3);
        zzc.zzd(r0, r4);
        zzB(57, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzh(LocationSettingsRequest r1, zzaq r2, String r3) throws RemoteException {
        Parcel r4 = zza();
        zzc.zzc(r4, r1);
        zzc.zzd(r4, r2);
        r4.writeString(null);
        zzB(63, r4);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzi(zzai r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzd(r0, r2);
        zzB(67, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzj(LastLocationRequest r2, zzao r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzc.zzd(r0, r3);
        zzB(82, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzk(PendingIntent r2, IStatusCallback r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzc.zzd(r0, r3);
        zzB(73, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzl(PendingIntent r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzB(6, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzm(com.google.android.gms.location.zzbx r2, zzak r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzc.zzd(r0, r3);
        zzB(74, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzn(PendingIntent r2, zzak r3, String r4) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzc.zzd(r0, r3);
        r0.writeString(r4);
        zzB(2, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzo(String[] r2, zzak r3, String r4) throws RemoteException {
        Parcel r0 = zza();
        r0.writeStringArray(r2);
        zzc.zzd(r0, r3);
        r0.writeString(r4);
        zzB(3, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzp(PendingIntent r2, IStatusCallback r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzc.zzd(r0, r3);
        zzB(69, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzq(ActivityTransitionRequest r2, PendingIntent r3, IStatusCallback r4) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzc.zzc(r0, r3);
        zzc.zzd(r0, r4);
        zzB(72, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzr(long r1, boolean r3, PendingIntent r4) throws RemoteException {
        Parcel r5 = zza();
        r5.writeLong(r1);
        zzc.zzb(r5, true);
        zzc.zzc(r5, r4);
        zzB(5, r5);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzs(com.google.android.gms.location.zzl r2, PendingIntent r3, IStatusCallback r4) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzc.zzc(r0, r3);
        zzc.zzd(r0, r4);
        zzB(70, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzt(PendingIntent r2, SleepSegmentRequest r3, IStatusCallback r4) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzc.zzc(r0, r3);
        zzc.zzd(r0, r4);
        zzB(79, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzu(Location r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzB(13, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzv(Location r2, IStatusCallback r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzc.zzd(r0, r3);
        zzB(85, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzw(boolean r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzb(r0, r2);
        zzB(12, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzx(boolean r2, IStatusCallback r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzb(r0, r2);
        zzc.zzd(r0, r3);
        zzB(84, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzy(zzj r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzB(75, r0);
    }

    @Override // com.google.android.gms.internal.location.zzam
    public final void zzz(zzbh r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzc(r0, r2);
        zzB(59, r0);
    }
}
