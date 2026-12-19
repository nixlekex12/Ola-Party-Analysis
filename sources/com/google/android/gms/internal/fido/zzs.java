package com.google.android.gms.internal.fido;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;

/* JADX INFO: loaded from: classes3.dex */
public final class zzs extends zza {
    zzs(IBinder r2) {
        super(r2, "com.google.android.gms.fido.fido2.internal.regular.IFido2AppService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(zzr r3, PublicKeyCredentialCreationOptions r4) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzc.zza;
        r0.writeStrongBinder(r3);
        zzc.zzd(r0, r4);
        zzb(1, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzr r3, PublicKeyCredentialRequestOptions r4) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzc.zza;
        r0.writeStrongBinder(r3);
        zzc.zzd(r0, r4);
        zzb(2, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zze(zze r3) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzc.zza;
        r0.writeStrongBinder(r3);
        zzb(3, r0);
    }
}
