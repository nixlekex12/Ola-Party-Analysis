package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzftg {
    private static final HashMap zza = null;
    private final Context zzb;
    private final zzfth zzc;
    private final zzfre zzd;
    private final zzfqx zze;

    @Nullable
    private zzfsv zzf;
    private final Object zzg;

    static {
        zza = new HashMap();
    }

    public zzftg(@NonNull Context r2, @NonNull zzfth r3, @NonNull zzfre r4, @NonNull zzfqx r5) {
        this.zzg = new Object();
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
    }

    private final synchronized Class zzd(@NonNull zzfsw r7) throws zzftf {
        monitor-enter(this);
        String r0 = r7.zza().zzk();     // Catch: Throwable -> L29
        HashMap r1 = zza;     // Catch: Throwable -> L29
        Class r2 = (Class) r1.get(r0);     // Catch: Throwable -> L29
        if (r2 == null) goto L32;
        monitor-exit(this);
        return r2;
    L32:
    L26:
        e = move-exception;
        throw new zzftf(2026, e);     // Catch: Throwable -> L29
    L9:
        if (this.zze.zza(r7.zzc()) == false) goto L25;
        File r3 = r7.zzb();     // Catch: IllegalArgumentException -> L17 Throwable -> L19 ClassNotFoundException -> L21 Throwable -> L29
        if (r3.exists() == true) goto L13;
        r3.mkdirs();     // Catch: IllegalArgumentException -> L17 Throwable -> L19 ClassNotFoundException -> L21 Throwable -> L29
    L13:
        Class<?> r8 = new DexClassLoader(r7.zzc().getAbsolutePath(), r3.getAbsolutePath(), null, this.zzb.getClassLoader()).loadClass("com.google.ccc.abuse.droidguard.DroidGuard");     // Catch: IllegalArgumentException -> L17 Throwable -> L19 ClassNotFoundException -> L21 Throwable -> L29
        r1.put(r0, r8);     // Catch: Throwable -> L29
        monitor-exit(this);
        return r8;
    L19:
        e = move-exception;
        throw new zzftf(AdError.REMOTE_ADS_SERVICE_ERROR, e);     // Catch: Throwable -> L29
    L25:
        throw new zzftf(2026, "VM did not pass signature verification");     // Catch: GeneralSecurityException -> L26 Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final zzfrh zza() {
        Object r0 = this.zzg;
        monitor-enter(r0);
        zzfsv r1 = this.zzf;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Nullable
    public final zzfsw zzb() {
        Object r0 = this.zzg;
        monitor-enter(r0);
        zzfsv r1 = this.zzf;     // Catch: Throwable -> L12
        if (r1 == null) goto L9;
        zzfsw r2 = r1.zzf();     // Catch: Throwable -> L12
        monitor-exit(r0);     // Catch: Throwable -> L12
        return r2;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    public final boolean zzc(@NonNull zzfsw r13) {
        long r0 = System.currentTimeMillis();
    L34:
        e = move-exception;
        zzfre r3 = this.zzd;
        int r4 = e.zza();
        zzfre r5 = r3;
        Exception r14 = e;
    L36:
        r5.zzc(r4, System.currentTimeMillis() - r0, r14);
        return false;
    L32:
        e = move-exception;
        r4 = 4010;
        r5 = this.zzd;
        r14 = e;
        goto L36
    L42:
        zzfsv r6 = new zzfsv(zzd(r13).getDeclaredConstructor(new Class[]{Context.class, String.class, byte[].class, Object.class, Bundle.class, Integer.TYPE}).newInstance(new Object[]{this.zzb, "msa-r", r13.zze(), null, new Bundle(), 2}), r13, this.zzc, this.zzd);     // Catch: Exception -> L32 zzftf -> L34
        if (r6.zzh() == false) goto L28;
        int r15 = r6.zze();     // Catch: Exception -> L32 zzftf -> L34
        if (r15 != 0) goto L26;
        Object r16 = this.zzg;     // Catch: Exception -> L32 zzftf -> L34
        monitor-enter(r16);     // Catch: Exception -> L32 zzftf -> L34
        zzfsv r7 = this.zzf;     // Catch: Throwable -> L22
        if (r7 != null) goto L38;
    L18:
        this.zzf = r6;     // Catch: Throwable -> L22
        monitor-exit(r16);     // Catch: Throwable -> L22
        this.zzd.zzd(3000, System.currentTimeMillis() - r0);     // Catch: Exception -> L32 zzftf -> L34
        return true;
    L38:
        r7.zzg();     // Catch: zzftf -> L16 Throwable -> L22
    L16:
        e = move-exception;
        this.zzd.zzc(e.zza(), -1, e);     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        throw th;     // Catch: Exception -> L32 zzftf -> L34
    L26:
        throw new zzftf(4001, "ci: " + r15);     // Catch: Exception -> L32 zzftf -> L34
    L28:
        throw new zzftf(4000, "init failed");     // Catch: Exception -> L32 zzftf -> L34
    L29:
        e = move-exception;
        throw new zzftf(AdError.INTERNAL_ERROR_2004, e);     // Catch: Exception -> L32 zzftf -> L34
    }
}
