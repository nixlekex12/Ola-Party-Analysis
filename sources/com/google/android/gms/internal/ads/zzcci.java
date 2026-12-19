package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.ClientLibraryUtils;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcci {
    public static final zzgge zza = null;
    public static final zzgge zzb = null;
    public static final zzgge zzc = null;
    public static final ScheduledExecutorService zzd = null;
    public static final zzgge zze = null;
    public static final zzgge zzf = null;

    static {
        if (ClientLibraryUtils.isPackageSide() == false) goto L5;
        zzfuu.zza();
        Executor r0 = Executors.unconfigurableExecutorService(com.yy.base.taskexecutor.hook.a.c(new zzcce("Default"), "\u200bcom.google.android.gms.internal.ads.zzcci", "com.google.android.gms.internal.ads.zzcci#<clinit>"));
    L15:
        zzccg r2 = null;
        zza = new zzcch(r0, r2);
        if (ClientLibraryUtils.isPackageSide() == false) goto L18;
        ExecutorService r1 = zzfuu.zza().zzc(5, new zzcce("Loader"), 1);
    L19:
        zzb = new zzcch(r1, r2);
        if (ClientLibraryUtils.isPackageSide() == false) goto L22;
        ExecutorService r3 = zzfuu.zza().zzb(new zzcce("Activeview"), 1);
    L23:
        zzc = new zzcch(r3, r2);
        zzd = new zzccd(3, new zzcce("Schedule"));
        zze = new zzcch(new zzccf(), r2);
        zzf = new zzcch(zzggk.zzb(), r2);
        return;
    L22:
        com.yy.base.taskexecutor.hook.g r4 = new com.yy.base.taskexecutor.hook.g(1, 1, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcce("Activeview"), "\u200bcom.google.android.gms.internal.ads.zzcci", "com.google.android.gms.internal.ads.zzcci#<clinit>");
        r4.allowCoreThreadTimeOut(true);
        r3 = r4;
        goto L23
    L18:
        com.yy.base.taskexecutor.hook.g r5 = new com.yy.base.taskexecutor.hook.g(5, 5, 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcce("Loader"), "\u200bcom.google.android.gms.internal.ads.zzcci", "com.google.android.gms.internal.ads.zzcci#<clinit>");
        r5.allowCoreThreadTimeOut(true);
        r1 = r5;
        goto L19
    L5:
        zzbeg r6 = zzbep.zzlm;
        if (com.google.android.gms.ads.internal.client.zzba.zzc().zzb(r6) != null) goto L8;
    L14:
        r0 = new com.yy.base.taskexecutor.hook.g(2, Integer.MAX_VALUE, 10, TimeUnit.SECONDS, new SynchronousQueue(), new zzcce("Default"), "\u200bcom.google.android.gms.internal.ads.zzcci", "com.google.android.gms.internal.ads.zzcci#<clinit>");
        goto L15
    L8:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzb(r6)).booleanValue() == false) goto L14;
        zzbeg r7 = zzbep.zzln;
        if (com.google.android.gms.ads.internal.client.zzba.zzc().zzb(r7) == null) goto L14;
        zzbeg r8 = zzbep.zzlo;
        if (com.google.android.gms.ads.internal.client.zzba.zzc().zzb(r8) == null) goto L14;
        com.yy.base.taskexecutor.hook.g r9 = new com.yy.base.taskexecutor.hook.g(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzb(r7)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzb(r7)).intValue(), 10, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcce("Default"), "\u200bcom.google.android.gms.internal.ads.zzcci", "com.google.android.gms.internal.ads.zzcci#<clinit>");
        r9.allowCoreThreadTimeOut(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzb(r8)).booleanValue());
        r0 = r9;
        goto L15
    }
}
