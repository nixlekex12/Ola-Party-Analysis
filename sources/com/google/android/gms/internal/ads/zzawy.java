package com.google.android.gms.internal.ads;

import android.os.ConditionVariable;
import androidx.annotation.VisibleForTesting;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

/* JADX INFO: loaded from: classes3.dex */
public final class zzawy {

    @VisibleForTesting
    protected static volatile zzftk zza;
    private static final ConditionVariable zzc = null;
    private static volatile Random zzd;

    @VisibleForTesting
    protected volatile Boolean zzb;
    private final zzaye zze;

    static {
        zzc = new ConditionVariable();
        zza = null;
        zzd = null;
    }

    public zzawy(zzaye r2) {
        this.zze = r2;
        r2.zzk().execute(new zzawx(this));
    }

    static /* bridge */ /* synthetic */ ConditionVariable zza() {
        return zzc;
    }

    static /* bridge */ /* synthetic */ zzaye zzb(zzawy r0) {
        return r0.zze;
    }

    public static final int zzd() {
        return ThreadLocalRandom.current().nextInt();
    L5:
        if (zzd != null) goto L17;
        monitor-enter(zzawy.class);
    L13:
        th = move-exception;
        throw th;
    L9:
        if (zzd != null) goto L11;
        zzd = new Random();     // Catch: Throwable -> L13
    L11:
    L17:
        return zzd.nextInt();
    }

    public final void zzc(int r3, int r4, long r5, String r7, Exception r8) {
        zzc.block();     // Catch: Exception -> L16
        if (this.zzb.booleanValue() == true) goto L5;
        return;
    L5:
        if (zza == null) goto L20;
        zzasx r0 = zzatd.zza();     // Catch: Exception -> L16
        r0.zza(this.zze.zza.getPackageName());     // Catch: Exception -> L16
        r0.zzf(r5);     // Catch: Exception -> L16
        if (r7 == null) goto L9;
        r0.zzb(r7);     // Catch: Exception -> L16
    L9:
        if (r8 == null) goto L11;
        StringWriter r6 = new StringWriter();     // Catch: Exception -> L16
        r8.printStackTrace(new PrintWriter(r6));     // Catch: Exception -> L16
        r0.zzg(r6.toString());     // Catch: Exception -> L16
        r0.zzd(r8.getClass().getName());     // Catch: Exception -> L16
    L11:
        zzftj r9 = zza.zza(((zzatd) r0.zzbn()).zzaV());     // Catch: Exception -> L16
        r9.zza(r3);     // Catch: Exception -> L16
        if (r4 == (-1)) goto L14;
        r9.zzb(r4);     // Catch: Exception -> L16
    L14:
        r9.zzc();     // Catch: Exception -> L16
        return;
    L20:
        return;
    }
}
