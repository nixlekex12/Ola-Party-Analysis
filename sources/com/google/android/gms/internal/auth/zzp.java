package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.common.api.internal.IStatusCallback;

/* JADX INFO: loaded from: classes3.dex */
public final class zzp extends zza {
    zzp(IBinder r2) {
        super(r2, "com.google.android.gms.auth.account.data.IGoogleAuthService");
    }

    public final void zzd(IStatusCallback r2, zzbw r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zze(r0, r2);
        zzc.zzd(r0, r3);
        zzc(2, r0);
    }

    public final void zze(zzm r2, AccountChangeEventsRequest r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zze(r0, r2);
        zzc.zzd(r0, r3);
        zzc(4, r0);
    }

    public final void zzf(zzo r2, Account r3, String r4, Bundle r5) throws RemoteException {
        Parcel r0 = zza();
        zzc.zze(r0, r2);
        zzc.zzd(r0, r3);
        r0.writeString(r4);
        zzc.zzd(r0, r5);
        zzc(1, r0);
    }

    public final void zzg(zzk r2, Account r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zze(r0, r2);
        zzc.zzd(r0, r3);
        zzc(6, r0);
    }

    public final void zzh(zzk r2, String r3) throws RemoteException {
        Parcel r0 = zza();
        zzc.zze(r0, r2);
        r0.writeString(r3);
        zzc(3, r0);
    }
}
