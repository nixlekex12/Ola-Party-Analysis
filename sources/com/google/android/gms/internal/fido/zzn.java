package com.google.android.gms.internal.fido;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialRequestOptions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzn extends zza {
    zzn(IBinder r2) {
        super(r2, "com.google.android.gms.fido.fido2.internal.privileged.IFido2PrivilegedService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(zzg r3, String r4) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzc.zza;
        r0.writeStrongBinder(r3);
        r0.writeString(r4);
        zzb(4, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzm r3, BrowserPublicKeyCredentialCreationOptions r4) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzc.zza;
        r0.writeStrongBinder(r3);
        zzc.zzd(r0, r4);
        zzb(1, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zze(zzm r3, BrowserPublicKeyCredentialRequestOptions r4) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzc.zza;
        r0.writeStrongBinder(r3);
        zzc.zzd(r0, r4);
        zzb(2, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzf(zze r3) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzc.zza;
        r0.writeStrongBinder(r3);
        zzb(3, r0);
    }
}
