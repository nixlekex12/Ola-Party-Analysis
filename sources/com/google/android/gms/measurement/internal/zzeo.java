package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface zzeo extends IInterface {
    @Nullable
    String zzd(zzp r1) throws RemoteException;

    @Nullable
    List zze(zzp r1, boolean r2) throws RemoteException;

    List zzf(@Nullable String r1, @Nullable String r2, zzp r3) throws RemoteException;

    List zzg(String r1, @Nullable String r2, @Nullable String r3) throws RemoteException;

    List zzh(@Nullable String r1, @Nullable String r2, boolean r3, zzp r4) throws RemoteException;

    List zzi(String r1, @Nullable String r2, @Nullable String r3, boolean r4) throws RemoteException;

    void zzj(zzp r1) throws RemoteException;

    void zzk(zzav r1, zzp r2) throws RemoteException;

    void zzl(zzav r1, String r2, @Nullable String r3) throws RemoteException;

    void zzm(zzp r1) throws RemoteException;

    void zzn(zzab r1, zzp r2) throws RemoteException;

    void zzo(zzab r1) throws RemoteException;

    void zzp(zzp r1) throws RemoteException;

    void zzq(long r1, @Nullable String r3, @Nullable String r4, String r5) throws RemoteException;

    void zzr(Bundle r1, zzp r2) throws RemoteException;

    void zzs(zzp r1) throws RemoteException;

    void zzt(zzll r1, zzp r2) throws RemoteException;

    @Nullable
    byte[] zzu(zzav r1, String r2) throws RemoteException;
}
