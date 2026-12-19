package com.google.android.gms.internal.auth;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.auth.AccountChangeEventsResponse;

/* JADX INFO: loaded from: classes3.dex */
public final class zzd extends zza implements zzf {
    zzd(IBinder r2) {
        super(r2, "com.google.android.auth.IAuthManagerService");
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzd(String r2, Bundle r3) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        zzc.zzd(r0, r3);
        Parcel r4 = zzb(2, r0);
        Bundle r5 = (Bundle) zzc.zza(r4, Bundle.CREATOR);
        r4.recycle();
        return r5;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zze(Account r2, String r3, Bundle r4) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzd(r0, r2);
        r0.writeString(r3);
        zzc.zzd(r0, r4);
        Parcel r5 = zzb(5, r0);
        Bundle r6 = (Bundle) zzc.zza(r5, Bundle.CREATOR);
        r5.recycle();
        return r6;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzf(Account r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzd(r0, r2);
        Parcel r3 = zzb(7, r0);
        Bundle r1 = (Bundle) zzc.zza(r3, Bundle.CREATOR);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final Bundle zzg(String r2) throws RemoteException {
        Parcel r0 = zza();
        r0.writeString(r2);
        Parcel r3 = zzb(8, r0);
        Bundle r1 = (Bundle) zzc.zza(r3, Bundle.CREATOR);
        r3.recycle();
        return r1;
    }

    @Override // com.google.android.gms.internal.auth.zzf
    public final AccountChangeEventsResponse zzh(AccountChangeEventsRequest r2) throws RemoteException {
        Parcel r0 = zza();
        zzc.zzd(r0, r2);
        Parcel r3 = zzb(3, r0);
        AccountChangeEventsResponse r1 = (AccountChangeEventsResponse) zzc.zza(r3, AccountChangeEventsResponse.CREATOR);
        r3.recycle();
        return r1;
    }
}
