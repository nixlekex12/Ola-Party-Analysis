package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.VisibleForTesting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class IndoorBuilding {

    @NonNull
    private final com.google.android.gms.internal.maps.zzn zzdd;

    @NonNull
    private final zza zzde;

    @VisibleForTesting
    static class zza {
        public static final zza zzdf = null;

        static {
            zzdf = new zza();
        }

        private zza() {
        }

        @NonNull
        public static com.google.android.gms.internal.maps.zzq zza(IBinder r0) {
            return com.google.android.gms.internal.maps.zzr.zzf(r0);
        }

        @NonNull
        public static IndoorLevel zza(@NonNull com.google.android.gms.internal.maps.zzq r1) {
            return new IndoorLevel(r1);
        }
    }

    public IndoorBuilding(@NonNull com.google.android.gms.internal.maps.zzn r2) {
        this(r2, zza.zzdf);
    }

    @VisibleForTesting
    private IndoorBuilding(@NonNull com.google.android.gms.internal.maps.zzn r2, @NonNull zza r3) {
        this.zzdd = (com.google.android.gms.internal.maps.zzn) Preconditions.checkNotNull(r2, "delegate");
        this.zzde = (zza) Preconditions.checkNotNull(r3, "shim");
    }

    public final boolean equals(Object r2) {
        if ((r2 instanceof IndoorBuilding) == true) goto L11;
        return false;
    L11:
        return this.zzdd.zzb(((IndoorBuilding) r2).zzdd);
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int getActiveLevelIndex() {
        return this.zzdd.getActiveLevelIndex();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int getDefaultLevelIndex() {
        return this.zzdd.getDefaultLevelIndex();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final List<IndoorLevel> getLevels() {
        List<IBinder> r0 = this.zzdd.getLevels();     // Catch: RemoteException -> L8
        ArrayList r1 = new ArrayList(r0.size());     // Catch: RemoteException -> L8
        Iterator<IBinder> r2 = r0.iterator();     // Catch: RemoteException -> L8
    L4:
        if (r2.hasNext() == false) goto L7;
        r1.add(zza.zza(zza.zza(r2.next())));     // Catch: RemoteException -> L8
        goto L4
    L7:
        return r1;
    L8:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final int hashCode() {
        return this.zzdd.zzj();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }

    public final boolean isUnderground() {
        return this.zzdd.isUnderground();
    L4:
        e = move-exception;
        throw new RuntimeRemoteException(e);
    }
}
