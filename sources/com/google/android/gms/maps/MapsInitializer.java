package com.google.android.gms.maps;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.maps.internal.zzbz;
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: loaded from: classes3.dex */
public final class MapsInitializer {

    @GuardedBy
    private static boolean zzbm;

    static {
    }

    private MapsInitializer() {
    }

    public static synchronized int initialize(Context r3) {
        monitor-enter(MapsInitializer.class);
        Preconditions.checkNotNull(r3, "Context is null");     // Catch: Throwable -> L22
        if (zzbm == false) goto L26;
        monitor-exit(MapsInitializer.class);
        return 0;
    L26:
        com.google.android.gms.maps.internal.zze r4 = zzbz.zza(r3);     // Catch: GooglePlayServicesNotAvailableException -> L18 Throwable -> L22
    L28:
        CameraUpdateFactory.zza(r4.zze());     // Catch: RemoteException -> L15 Throwable -> L22
        BitmapDescriptorFactory.zza(r4.zzf());     // Catch: RemoteException -> L15 Throwable -> L22
    L12:
        zzbm = true;     // Catch: Throwable -> L22
        monitor-exit(MapsInitializer.class);
        return 0;
    L15:
        e = move-exception;
        throw new RuntimeRemoteException(e);     // Catch: Throwable -> L22
    L18:
        e = move-exception;
        return e.errorCode;
    L22:
        th = move-exception;
        throw th;
    }
}
