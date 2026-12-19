package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IInterface;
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
public interface zzam extends IInterface {
    @Deprecated
    Location zzd() throws RemoteException;

    ICancelToken zze(CurrentLocationRequest r1, zzao r2) throws RemoteException;

    LocationAvailability zzf(String r1) throws RemoteException;

    void zzg(GeofencingRequest r1, PendingIntent r2, zzak r3) throws RemoteException;

    void zzh(LocationSettingsRequest r1, zzaq r2, String r3) throws RemoteException;

    void zzi(zzai r1) throws RemoteException;

    void zzj(LastLocationRequest r1, zzao r2) throws RemoteException;

    void zzk(PendingIntent r1, IStatusCallback r2) throws RemoteException;

    void zzl(PendingIntent r1) throws RemoteException;

    void zzm(com.google.android.gms.location.zzbx r1, zzak r2) throws RemoteException;

    void zzn(PendingIntent r1, zzak r2, String r3) throws RemoteException;

    void zzo(String[] r1, zzak r2, String r3) throws RemoteException;

    void zzp(PendingIntent r1, IStatusCallback r2) throws RemoteException;

    void zzq(ActivityTransitionRequest r1, PendingIntent r2, IStatusCallback r3) throws RemoteException;

    void zzr(long r1, boolean r3, PendingIntent r4) throws RemoteException;

    void zzs(com.google.android.gms.location.zzl r1, PendingIntent r2, IStatusCallback r3) throws RemoteException;

    void zzt(PendingIntent r1, SleepSegmentRequest r2, IStatusCallback r3) throws RemoteException;

    @Deprecated
    void zzu(Location r1) throws RemoteException;

    void zzv(Location r1, IStatusCallback r2) throws RemoteException;

    @Deprecated
    void zzw(boolean r1) throws RemoteException;

    void zzx(boolean r1, IStatusCallback r2) throws RemoteException;

    void zzy(zzj r1) throws RemoteException;

    void zzz(zzbh r1) throws RemoteException;
}
