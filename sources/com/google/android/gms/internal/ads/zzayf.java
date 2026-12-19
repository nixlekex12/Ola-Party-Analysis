package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayf {
    private long zza;
    private long zzb;
    private long zzc;
    private long zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;

    public zzayf() {
        this.zza = -1;
        this.zzb = -1;
        this.zzc = -1;
        this.zzd = -1;
        this.zze = -1;
        this.zzf = -1;
        this.zzg = -1;
        this.zzh = -1;
    }

    private static DisplayMetrics zzl(Context r1) {
        Display r2 = ((WindowManager) r1.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics r0 = new DisplayMetrics();
        r2.getRealMetrics(r0);     // Catch: NoSuchMethodError -> L5
    L6:
        return r0;
    L5:
        r2.getMetrics(r0);
        goto L6
    }

    private static boolean zzm(View r6) {
    L15:
        return false;
    L4:
        if (r6.getClass().getName().contains("DebugGestureViewWrapper") == false) goto L6;
        r6 = ((ViewGroup) r6).getChildAt(0);     // Catch: Throwable -> L15
    L6:
        Object r7 = r6.getClass().getMethod("getAdConfiguration", new Class[0]).invoke(r6, new Object[0]);     // Catch: Throwable -> L15
        int r1 = ((Integer) r7.getClass().getField("adType").get(r7)).intValue();     // Catch: Throwable -> L15
        String r8 = (String) r7.getClass().getMethod("adTypeToString", new Class[]{Integer.TYPE}).invoke(null, new Object[]{Integer.valueOf(r1)});     // Catch: Throwable -> L15
        if (r8.contains("INTERSTITIAL") == false) goto L9;
    L14:
        return true;
    L9:
        if (r8.contains("APP_OPEN") == true) goto L14;
        if (r8.contains("REWARDED") == true) goto L14;
        return false;
    }

    public final long zza() {
        return this.zzg;
    }

    public final long zzb() {
        return this.zze;
    }

    public final long zzc() {
        return this.zza;
    }

    public final long zzd() {
        return this.zzc;
    }

    public final long zze() {
        return this.zzh;
    }

    public final long zzf() {
        return this.zzf;
    }

    public final long zzg() {
        return this.zzb;
    }

    public final long zzh() {
        return this.zzd;
    }

    public final void zzi() {
        this.zzh = this.zzg;
        this.zzg = SystemClock.uptimeMillis();
    }

    public final void zzj() {
        this.zzb = this.zza;
        this.zza = SystemClock.uptimeMillis();
    }

    public final void zzk(Context r6, View r7) {
        this.zzd = this.zzc;
        this.zzc = SystemClock.uptimeMillis();
        long r0 = this.zze;
        if (r0 == (-1)) goto L5;
        this.zzf = r0;
    L5:
        DisplayMetrics r8 = zzl(r6);
        int r1 = r8.widthPixels * r8.heightPixels;
        if (r7 == null) goto L16;
        int r2 = Math.min(r7.getWidth(), r8.widthPixels) * Math.min(r7.getHeight(), r8.heightPixels);
        if ((r2 + r2) >= r1) goto L14;
        if (r2 != 0) goto L16;
        if (zzm(r7) == false) goto L16;
    L14:
        this.zze = this.zzc;
        return;
    L16:
        this.zze = -1;
    }
}
