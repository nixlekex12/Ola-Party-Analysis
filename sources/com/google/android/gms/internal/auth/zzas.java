package com.google.android.gms.internal.auth;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.accounttransfer.DeviceMetaData;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzas extends zzb implements zzat {
    public zzas() {
        super("com.google.android.gms.auth.api.accounttransfer.internal.IAccountTransferCallbacks");
    }

    @Override // com.google.android.gms.internal.auth.zzb
    protected final boolean zza(int r1, Parcel r2, Parcel r3, int r4) throws RemoteException {
        switch(r1) {
            case 1: goto L11;
            case 2: goto L10;
            case 3: goto L9;
            case 4: goto L8;
            case 5: goto L7;
            case 6: goto L6;
            case 7: goto L5;
            default: goto L3;
        };
    L3:
        return false;
    L5:
        DeviceMetaData r5 = (DeviceMetaData) zzc.zza(r2, DeviceMetaData.CREATOR);
        zzc.zzb(r2);
        zzc(r5);
        return true;
    L6:
        byte[] r6 = r2.createByteArray();
        zzc.zzb(r2);
        zzb(r6);
        return true;
    L7:
        Status r7 = (Status) zzc.zza(r2, Status.CREATOR);
        zzc.zzb(r2);
        zzd(r7);
        return true;
    L8:
        zze();
        return true;
    L9:
        Status r8 = (Status) zzc.zza(r2, Status.CREATOR);
        com.google.android.gms.auth.api.accounttransfer.zzo r9 = (com.google.android.gms.auth.api.accounttransfer.zzo) zzc.zza(r2, com.google.android.gms.auth.api.accounttransfer.zzo.CREATOR);
        zzc.zzb(r2);
        zzg(r8, r9);
        return true;
    L10:
        Status r10 = (Status) zzc.zza(r2, Status.CREATOR);
        com.google.android.gms.auth.api.accounttransfer.zzw r11 = (com.google.android.gms.auth.api.accounttransfer.zzw) zzc.zza(r2, com.google.android.gms.auth.api.accounttransfer.zzw.CREATOR);
        zzc.zzb(r2);
        zzf(r10, r11);
        return true;
    L11:
        Status r12 = (Status) zzc.zza(r2, Status.CREATOR);
        zzc.zzb(r2);
        zzh(r12);
        return true;
    }
}
