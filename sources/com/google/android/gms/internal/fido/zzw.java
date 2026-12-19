package com.google.android.gms.internal.fido;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.fido.u2f.api.common.RegisterRequestParams;
import com.google.android.gms.fido.u2f.api.common.SignRequestParams;

/* JADX INFO: loaded from: classes3.dex */
public final class zzw extends zza {
    zzw(IBinder r2) {
        super(r2, "com.google.android.gms.fido.u2f.internal.regular.IU2fAppService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzc(zzv r3, RegisterRequestParams r4) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzc.zza;
        r0.writeStrongBinder(r3);
        zzc.zzd(r0, r4);
        zzb(1, r0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzd(zzv r3, SignRequestParams r4) throws RemoteException {
        Parcel r0 = zza();
        int r1 = zzc.zza;
        r0.writeStrongBinder(r3);
        zzc.zzd(r0, r4);
        zzb(2, r0);
    }
}
