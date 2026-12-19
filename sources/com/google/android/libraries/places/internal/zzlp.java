package com.google.android.libraries.places.internal;

import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzlp {
    private static String zza = "com.google.android.libraries.places.internal.zzlu";
    private static String zzb = "com.google.common.flogger.backend.google.GooglePlatform";
    private static String zzc = "com.google.common.flogger.backend.system.DefaultPlatform";
    private static final String[] zzd = null;

    static {
        zzd = new String[]{"com.google.android.libraries.places.internal.zzlu", "com.google.common.flogger.backend.google.GooglePlatform", "com.google.common.flogger.backend.system.DefaultPlatform"};
    }

    public zzlp() {
    }

    public static int zza() {
        return zzmu.zza();
    }

    public static long zzb() {
        return zzln.zza().zzc();
    }

    public static zzky zzd(String r1) {
        return zzln.zza().zze(r1);
    }

    public static zzla zzf() {
        return zzi().zza();
    }

    public static zzlo zzg() {
        return zzln.zza().zzh();
    }

    public static zzmd zzi() {
        return zzln.zza().zzj();
    }

    public static zzmq zzk() {
        return zzi().zzc();
    }

    public static String zzl() {
        return zzln.zza().zzm();
    }

    public static boolean zzn(String r1, Level r2, boolean r3) {
        zzi().zzd(r1, r2, r3);
        return false;
    }

    static /* bridge */ /* synthetic */ String[] zzo() {
        return zzd;
    }

    protected long zzc() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    protected abstract zzky zze(String r1);

    protected abstract zzlo zzh();

    protected zzmd zzj() {
        return zzmd.zze();
    }

    protected abstract String zzm();
}
