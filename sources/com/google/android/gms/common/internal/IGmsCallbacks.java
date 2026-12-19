package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public interface IGmsCallbacks extends IInterface {
    void onPostInitComplete(int r1, @NonNull IBinder r2, @NonNull Bundle r3) throws RemoteException;

    void zzb(int r1, @NonNull Bundle r2) throws RemoteException;

    void zzc(int r1, IBinder r2, zzk r3) throws RemoteException;
}
