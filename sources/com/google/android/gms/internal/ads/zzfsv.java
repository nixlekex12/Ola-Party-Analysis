package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.util.Base64;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.ads.AdError;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzfsv implements zzfrh {
    private final Object zza;
    private final zzfsw zzb;
    private final zzfth zzc;
    private final zzfre zzd;

    zzfsv(@NonNull Object r1, @NonNull zzfsw r2, @NonNull zzfth r3, @NonNull zzfre r4) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
    }

    @Nullable
    private static String zzi(byte[] r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        zzavk r0 = zzavl.zza();
        r0.zzb(zzauz.zze);
        r0.zza(zzhac.zzv(r3, 0, r3.length));
        return Base64.encodeToString(((zzavl) r0.zzbn()).zzaV(), 11);
    }

    @Nullable
    private final synchronized byte[] zzj(Map r10, Map r11) {
        monitor-enter(this);
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L12
        byte[] r12 = (byte[]) this.zza.getClass().getDeclaredMethod("xss", new Class[]{Map.class, Map.class}).invoke(this.zza, new Object[]{null, r11});     // Catch: Exception -> L8 Throwable -> L12
        monitor-exit(this);
        return r12;
    L8:
        e = move-exception;
        this.zzd.zzc(2007, System.currentTimeMillis() - r0, e);     // Catch: Throwable -> L12
        return null;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzfrh
    @Nullable
    public final synchronized String zza(Context r3, String r4, String r5, View r6, Activity r7) {
        monitor-enter(this);
        Map r8 = this.zzc.zza();     // Catch: Throwable -> L6
        r8.put("f", "c");     // Catch: Throwable -> L6
        r8.put("ctx", r3);     // Catch: Throwable -> L6
        r8.put("cs", r5);     // Catch: Throwable -> L6
        r8.put("aid", null);     // Catch: Throwable -> L6
        r8.put("view", r6);     // Catch: Throwable -> L6
        r8.put("act", r7);     // Catch: Throwable -> L6
        String r9 = zzi(zzj(null, r8));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r9;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzfrh
    @Nullable
    public final synchronized String zzb(Context r3, String r4, View r5, Activity r6) {
        monitor-enter(this);
        Map r7 = this.zzc.zzc();     // Catch: Throwable -> L6
        r7.put("f", "v");     // Catch: Throwable -> L6
        r7.put("ctx", r3);     // Catch: Throwable -> L6
        r7.put("aid", null);     // Catch: Throwable -> L6
        r7.put("view", r5);     // Catch: Throwable -> L6
        r7.put("act", r6);     // Catch: Throwable -> L6
        String r8 = zzi(zzj(null, r7));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r8;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzfrh
    @Nullable
    public final synchronized String zzc(Context r3, String r4) {
        monitor-enter(this);
        Map r5 = this.zzc.zzb();     // Catch: Throwable -> L6
        r5.put("f", "q");     // Catch: Throwable -> L6
        r5.put("ctx", r3);     // Catch: Throwable -> L6
        r5.put("aid", null);     // Catch: Throwable -> L6
        String r6 = zzi(zzj(null, r5));     // Catch: Throwable -> L6
        monitor-exit(this);
        return r6;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.google.android.gms.internal.ads.zzfrh
    public final synchronized void zzd(String r8, MotionEvent r9) throws zzftf {
        monitor-enter(this);
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L6 Exception -> L8
        HashMap r10 = new HashMap();     // Catch: Throwable -> L6 Exception -> L8
        r10.put("t", new Throwable());     // Catch: Throwable -> L6 Exception -> L8
        r10.put("aid", null);     // Catch: Throwable -> L6 Exception -> L8
        r10.put("evt", r9);     // Catch: Throwable -> L6 Exception -> L8
        this.zza.getClass().getDeclaredMethod("he", new Class[]{Map.class}).invoke(this.zza, new Object[]{r10});     // Catch: Throwable -> L6 Exception -> L8
        this.zzd.zzd(3003, System.currentTimeMillis() - r0);     // Catch: Throwable -> L6 Exception -> L8
        monitor-exit(this);
        return;
    L8:
        e = move-exception;
        throw new zzftf(2005, e);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    public final synchronized int zze() throws zzftf {
        monitor-enter(this);
        int r0 = ((Integer) this.zza.getClass().getDeclaredMethod("lcs", new Class[0]).invoke(this.zza, new Object[0])).intValue();     // Catch: Throwable -> L6 Exception -> L8
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    L8:
        e = move-exception;
        throw new zzftf(AdError.INTERNAL_ERROR_2006, e);     // Catch: Throwable -> L6
    }

    final zzfsw zzf() {
        return this.zzb;
    }

    public final synchronized void zzg() throws zzftf {
        monitor-enter(this);
        long r0 = System.currentTimeMillis();     // Catch: Throwable -> L6 Exception -> L8
        this.zza.getClass().getDeclaredMethod("close", new Class[0]).invoke(this.zza, new Object[0]);     // Catch: Throwable -> L6 Exception -> L8
        this.zzd.zzd(AdError.MEDIATION_ERROR_CODE, System.currentTimeMillis() - r0);     // Catch: Throwable -> L6 Exception -> L8
        monitor-exit(this);
        return;
    L8:
        e = move-exception;
        throw new zzftf(AdError.INTERNAL_ERROR_2003, e);     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        throw th;
    }

    final synchronized boolean zzh() throws zzftf {
        monitor-enter(this);
        boolean r0 = ((Boolean) this.zza.getClass().getDeclaredMethod("init", new Class[0]).invoke(this.zza, new Object[0])).booleanValue();     // Catch: Throwable -> L6 Exception -> L8
        monitor-exit(this);
        return r0;
    L6:
        th = move-exception;
        throw th;
    L8:
        e = move-exception;
        throw new zzftf(AdError.INTERNAL_ERROR_CODE, e);     // Catch: Throwable -> L6
    }
}
