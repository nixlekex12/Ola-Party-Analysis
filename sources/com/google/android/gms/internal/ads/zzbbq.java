package com.google.android.gms.internal.ads;

import android.util.Base64OutputStream;
import androidx.annotation.VisibleForTesting;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@VisibleForTesting
final class zzbbq {

    @VisibleForTesting
    ByteArrayOutputStream zza;

    @VisibleForTesting
    Base64OutputStream zzb;

    public zzbbq() {
        this.zza = new ByteArrayOutputStream(4096);
        this.zzb = new Base64OutputStream(this.zza, 10);
    }

    public final String toString() {
        this.zzb.close();     // Catch: IOException -> L5
    L20:
        this.zza.close();     // Catch: Throwable -> L10 IOException -> L12
        String r0 = this.zza.toString();     // Catch: Throwable -> L10 IOException -> L12
    L14:
        this.zza = null;
        this.zzb = null;
        return r0;
    L10:
        th = move-exception;
        this.zza = null;
        this.zzb = null;
        throw th;
    L12:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("HashManager: Unable to convert to Base64.", e);     // Catch: Throwable -> L10
        r0 = "";
    L5:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("HashManager: Unable to convert to Base64.", e);
        goto L20
    }
}
