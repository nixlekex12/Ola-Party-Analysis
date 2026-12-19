package com.google.android.gms.common;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.errorprone.annotations.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
class zzx {
    private static final zzx zze = null;
    final boolean zza;

    @Nullable
    final String zzb;

    @Nullable
    final Throwable zzc;
    final int zzd;

    static {
        zze = new zzx(true, 3, 1, null, null);
    }

    private zzx(boolean r1, int r2, int r3, @Nullable String r4, @Nullable Throwable r5) {
        this.zza = r1;
        this.zzd = r2;
        this.zzb = r4;
        this.zzc = r5;
    }

    /* synthetic */ zzx(boolean r1, int r2, int r3, String r4, Throwable r5, zzw r6) {
        this(false, 1, 5, null, null);
    }

    @Deprecated
    static zzx zzb() {
        return zze;
    }

    static zzx zzc(@NonNull String r7) {
        return new zzx(false, 1, 5, r7, null);
    }

    static zzx zzd(@NonNull String r7, @NonNull Throwable r8) {
        return new zzx(false, 1, 5, r7, r8);
    }

    static zzx zzf(int r7) {
        return new zzx(true, r7, 1, null, null);
    }

    static zzx zzg(int r7, int r8, @NonNull String r9, @Nullable Throwable r10) {
        return new zzx(false, r7, r8, r9, r10);
    }

    @Nullable
    String zza() {
        return this.zzb;
    }

    final void zze() {
        if (this.zza == false) goto L5;
        return;
    L5:
        if (Log.isLoggable("GoogleCertificatesRslt", 3) == false) goto L9;
        Throwable r0 = this.zzc;
        zza();
        return;
    }
}
