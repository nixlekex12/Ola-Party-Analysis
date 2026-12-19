package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.zzaf;
import com.google.android.gms.common.internal.zzag;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.errorprone.annotations.CheckReturnValue;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
@CheckReturnValue
final class zzn {
    static final zzl zza = null;
    static final zzl zzb = null;
    static final zzl zzc = null;
    static final zzl zzd = null;
    private static volatile zzag zze;
    private static final Object zzf = null;
    private static Context zzg;

    static {
        zza = new zzf(zzj.zze("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008ae\bsù/\u008eQí"));
        zzb = new zzg(zzj.zze("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²\u00ad×árÊkì"));
        zzc = new zzh(zzj.zze("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008d0"));
        zzd = new zzi(zzj.zze("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"));
        zzf = new Object();
    }

    static zzx zza(String r1, zzj r2, boolean r3, boolean r4) {
        StrictMode.ThreadPolicy r0 = StrictMode.allowThreadDiskReads();
        zzx r5 = zzh(r1, r2, r3, r4);     // Catch: Throwable -> L6
        StrictMode.setThreadPolicy(r0);
        return r5;
    L6:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);
        throw th;
    }

    static zzx zzb(String r0, boolean r1, boolean r2, boolean r3) {
        return zzi(r0, r1, false, false, true);
    }

    static zzx zzc(String r0, boolean r1, boolean r2, boolean r3) {
        return zzi(r0, r1, false, false, false);
    }

    static /* synthetic */ String zzd(boolean r4, String r5, zzj r6) throws Exception {
        if (r4 == false) goto L5;
    L7:
        boolean r2 = false;
    L8:
        if (true == r2) goto L10;
        String r3 = "not allowed";
    L11:
        MessageDigest r0 = AndroidUtilsLight.zza("SHA-256");
        Preconditions.checkNotNull(r0);
        return String.format("%s: pkg=%s, sha256=%s, atk=%s, ver=%s", new Object[]{r3, r5, Hex.bytesToStringLowercase(r0.digest(r6.zzf())), Boolean.valueOf(r4), "12451000.false"});
    L10:
        r3 = "debug cert rejected";
        goto L11
    L5:
        if (zzh(r5, r6, true, false).zza == false) goto L7;
        r2 = true;
        goto L8
    }

    static synchronized void zze(Context r2) {
        monitor-enter(zzn.class);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (zzg != null) goto L12;
        if (r2 == null) goto L10;
        zzg = r2.getApplicationContext();     // Catch: Throwable -> L15
        monitor-exit(zzn.class);
        return;
    L10:
        monitor-exit(zzn.class);
        return;
    L12:
        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");     // Catch: Throwable -> L15
        monitor-exit(zzn.class);
    }

    static boolean zzf() {
        StrictMode.ThreadPolicy r0 = StrictMode.allowThreadDiskReads();
        zzj();     // Catch: Throwable -> L5 Throwable -> L7 DynamiteModule.LoadingException -> L9
        boolean r1 = zze.zzg();     // Catch: Throwable -> L5 Throwable -> L7 DynamiteModule.LoadingException -> L9
    L12:
        StrictMode.setThreadPolicy(r0);
        return r1;
    L5:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);
        throw th;
    L7:
        e = move-exception;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);     // Catch: Throwable -> L5
        r1 = false;
        goto L12
    }

    static boolean zzg() {
        StrictMode.ThreadPolicy r0 = StrictMode.allowThreadDiskReads();
        zzj();     // Catch: Throwable -> L5 Throwable -> L7 DynamiteModule.LoadingException -> L9
        boolean r1 = zze.zzi();     // Catch: Throwable -> L5 Throwable -> L7 DynamiteModule.LoadingException -> L9
    L12:
        StrictMode.setThreadPolicy(r0);
        return r1;
    L5:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);
        throw th;
    L7:
        e = move-exception;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);     // Catch: Throwable -> L5
        r1 = false;
        goto L12
    }

    private static zzx zzh(final String r4, final zzj r5, final boolean r6, boolean r7) {
        zzj();     // Catch: DynamiteModule.LoadingException -> L14
        Preconditions.checkNotNull(zzg);
        zzs r2 = new zzs(r4, r5, r6, r7);
        if (zze.zzh(r2, ObjectWrapper.wrap(zzg.getPackageManager())) == false) goto L10;
        return zzx.zzb();
    L10:
        return new zzv(new zze(r6, r4, r5), null);
    L11:
        e = move-exception;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
        return zzx.zzd("module call", e);
    L14:
        e = move-exception;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
        return zzx.zzd("module init: ".concat(String.valueOf(e.getMessage())), e);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.IBinder, com.google.android.gms.dynamic.IObjectWrapper] */
    private static zzx zzi(String r9, boolean r10, boolean r11, boolean r12, boolean r13) {
        StrictMode.ThreadPolicy r0 = StrictMode.allowThreadDiskReads();
        Preconditions.checkNotNull(zzg);     // Catch: Throwable -> L28
        zzj();     // Catch: DynamiteModule.LoadingException -> L23 Throwable -> L28
        zzo r1 = new zzo(r9, r10, false, ObjectWrapper.wrap(zzg), false, true);     // Catch: Throwable -> L28
        if (r13 == false) goto L8;
        zzq r14 = zze.zze(r1);     // Catch: RemoteException -> L20 Throwable -> L28
    L9:
        if (r14.zzb() == false) goto L12;
        zzx r15 = zzx.zzf(r14.zzc());     // Catch: Throwable -> L28
    L26:
        StrictMode.setThreadPolicy(r0);
        return r15;
    L12:
        String r16 = r14.zza();     // Catch: Throwable -> L28
        if (r14.zzd() != 4) goto L15;
        PackageManager.NameNotFoundException r17 = new PackageManager.NameNotFoundException();     // Catch: Throwable -> L28
    L17:
        if (r16 != null) goto L19;
        r16 = "error checking package certificate";
    L19:
        r15 = zzx.zzg(r14.zzc(), r14.zzd(), r16, r17);     // Catch: Throwable -> L28
        goto L26
    L15:
        r17 = null;
        goto L17
    L8:
        r14 = zze.zzf(r1);     // Catch: RemoteException -> L20 Throwable -> L28
    L20:
        e = e;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);     // Catch: Throwable -> L28
        String r18 = "module call";
    L22:
        r15 = zzx.zzd(r18, e);     // Catch: Throwable -> L28
        goto L26
    L23:
        e = e;
        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);     // Catch: Throwable -> L28
        r18 = "module init: ".concat(String.valueOf(e.getMessage()));     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        StrictMode.setThreadPolicy(r0);
        throw th;
    }

    private static void zzj() throws DynamiteModule.LoadingException {
        if (zze == null) goto L5;
        return;
    L5:
        Preconditions.checkNotNull(zzg);
        Object r0 = zzf;
        monitor-enter(r0);
    L12:
        th = move-exception;
        throw th;
    L8:
        if (zze != null) goto L10;
        zze = zzaf.zzb(DynamiteModule.load(zzg, DynamiteModule.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING, "com.google.android.gms.googlecertificates").instantiate("com.google.android.gms.common.GoogleCertificatesImpl"));     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
    }
}
