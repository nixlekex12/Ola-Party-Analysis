package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzj extends com.google.android.gms.common.internal.zzz {
    private final int zza;

    protected zzj(byte[] r3) {
        if (r3.length != 25) goto L5;
        boolean r0 = true;
    L6:
        Preconditions.checkArgument(r0);
        this.zza = Arrays.hashCode(r3);
        return;
    L5:
        r0 = false;
        goto L6
    }

    protected static byte[] zze(String r1) {
        return r1.getBytes("ISO-8859-1");
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    public final boolean equals(@Nullable Object r4) {
        if (r4 != null) goto L5;
    L17:
        return false;
    L5:
        if ((r4 instanceof com.google.android.gms.common.internal.zzaa) == false) goto L17;
        com.google.android.gms.common.internal.zzaa r5 = (com.google.android.gms.common.internal.zzaa) r4;     // Catch: RemoteException -> L15
        if (r5.zzc() == this.zza) goto L10;
        return false;
    L10:
        IObjectWrapper r6 = r5.zzd();     // Catch: RemoteException -> L15
        if (r6 != null) goto L13;
        return false;
    L13:
        byte[] r7 = (byte[]) ObjectWrapper.unwrap(r6);     // Catch: RemoteException -> L15
        return Arrays.equals(zzf(), r7);
    L15:
        e = move-exception;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
        goto L17
    }

    public final int hashCode() {
        return this.zza;
    }

    @Override // com.google.android.gms.common.internal.zzaa
    public final int zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.common.internal.zzaa
    public final IObjectWrapper zzd() {
        return ObjectWrapper.wrap(zzf());
    }

    abstract byte[] zzf();
}
