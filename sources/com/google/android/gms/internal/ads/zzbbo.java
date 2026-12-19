package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes3.dex */
@ParametersAreNonnullByDefault
public abstract class zzbbo {

    @Nullable
    private static MessageDigest zzb;
    protected final Object zza;

    static {
    }

    public zzbbo() {
        this.zza = new Object();
    }

    @Nullable
    protected final MessageDigest zza() {
        Object r0 = this.zza;
        monitor-enter(r0);
        MessageDigest r1 = zzb;     // Catch: Throwable -> L16
        if (r1 == null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r1;
    L8:
        int r2 = 0;
    L10:
        if (r2 >= 2) goto L13;
        zzb = MessageDigest.getInstance("MD5");     // Catch: NoSuchAlgorithmException -> L19 Throwable -> L16
    L12:
        r2 = r2 + 1;
        goto L10
    L13:
        MessageDigest r3 = zzb;     // Catch: Throwable -> L16
        monitor-exit(r0);     // Catch: Throwable -> L16
        return r3;
    L16:
        th = move-exception;
        throw th;
    }

    abstract byte[] zzb(String r1);
}
