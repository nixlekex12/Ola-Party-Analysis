package com.google.android.gms.stats;

import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.Strings;
import com.google.android.gms.common.util.WorkSourceUtil;
import com.google.android.gms.internal.stats.zzh;
import com.google.android.gms.internal.stats.zzi;
import com.yy.base.taskexecutor.hook.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
@ThreadSafe
@KeepForSdk
public class WakeLock {
    private static final long zzb = 0;
    private static volatile ScheduledExecutorService zzc;
    private static final Object zzd = null;
    private static volatile zzd zze;

    @GuardedBy
    com.google.android.gms.internal.stats.zzb zza;
    private final Object zzf;

    @GuardedBy
    private final PowerManager.WakeLock zzg;

    @GuardedBy
    private int zzh;

    @GuardedBy
    private Future<?> zzi;

    @GuardedBy
    private long zzj;

    @GuardedBy
    private final Set<zze> zzk;

    @GuardedBy
    private boolean zzl;

    @GuardedBy
    private int zzm;
    private Clock zzn;
    private WorkSource zzo;
    private final String zzp;
    private final String zzq;
    private final Context zzr;

    @GuardedBy
    private final Map<String, zzc> zzs;
    private AtomicInteger zzt;
    private final ScheduledExecutorService zzu;

    static {
        zzb = TimeUnit.DAYS.toMillis(366);
        zzc = null;
        zzd = new Object();
        zze = new zzb();
    }

    @KeepForSdk
    public WakeLock(@NonNull Context r7, int r8, @NonNull String r9) {
        String r0 = r7.getPackageName();
        this.zzf = new Object();
        this.zzh = 0;
        this.zzk = new HashSet();
        this.zzl = true;
        this.zzn = DefaultClock.getInstance();
        this.zzs = new HashMap();
        this.zzt = new AtomicInteger(0);
        Preconditions.checkNotNull(r7, "WakeLock: context must not be null");
        Preconditions.checkNotEmpty(r9, "WakeLock: wakeLockName must not be empty");
        this.zzr = r7.getApplicationContext();
        this.zzq = r9;
        this.zza = null;
        if ("com.google.android.gms".equals(r7.getPackageName()) == true) goto L9;
        String r3 = String.valueOf(r9);
        if (r3.length() == 0) goto L7;
        String r4 = "*gcore*:".concat(r3);
    L8:
        this.zzp = r4;
    L10:
        PowerManager r5 = (PowerManager) r7.getSystemService("power");
        if (r5 == null) goto L34;
        PowerManager.WakeLock r10 = r5.newWakeLock(r8, r9);
        this.zzg = r10;
        if (WorkSourceUtil.hasWorkSourcePermission(r7) == true) goto L15;
    L20:
        ScheduledExecutorService r11 = zzc;
        if (r11 != null) goto L32;
        Object r12 = zzd;
        monitor-enter(r12);
        r11 = zzc;     // Catch: Throwable -> L29
        if (r11 != null) goto L27;
        zzh.zza();     // Catch: Throwable -> L29
        r11 = Executors.unconfigurableScheduledExecutorService(a.f(1, "\u200bcom.google.android.gms.stats.WakeLock", "com.google.android.gms.stats.WakeLock#<init>"));     // Catch: Throwable -> L29
        zzc = r11;     // Catch: Throwable -> L29
    L27:
        monitor-exit(r12);     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw th;
    L32:
        this.zzu = r11;
        return;
    L15:
        if (Strings.isEmptyOrWhitespace(r0) == false) goto L17;
        r0 = r7.getPackageName();
    L17:
        WorkSource r13 = WorkSourceUtil.fromPackage(r7, r0);
        this.zzo = r13;
        if (r13 == null) goto L20;
        zze(r10, r13);
        goto L20
    L34:
        StringBuilder r14 = new StringBuilder(29);
        r14.append("expected a non-null reference", 0, 29);
        throw new zzi(r14.toString());
    L7:
        r4 = new String("*gcore*:");
        goto L8
    L9:
        this.zzp = r9;
        goto L10
    }

    public static /* synthetic */ void zza(@NonNull WakeLock r4) {
        Object r0 = r4.zzf;
        monitor-enter(r0);
    L15:
        th = move-exception;
        throw th;
    L5:
        if (r4.isHeld() == true) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L8:
        Log.e("WakeLock", String.valueOf(r4.zzp).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));     // Catch: Throwable -> L15
        r4.zzc();     // Catch: Throwable -> L15
        if (r4.isHeld() == true) goto L12;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L12:
        r4.zzh = 1;     // Catch: Throwable -> L15
        r4.zzd(0);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
    }

    @GuardedBy
    private final String zzb(String r2) {
        if (this.zzl == false) goto L5;
        TextUtils.isEmpty(null);
    L5:
        return null;
    }

    @GuardedBy
    private final void zzc() {
        if (this.zzk.isEmpty() == false) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList(this.zzk);
        this.zzk.clear();
        if (r0.size() > 0) goto L8;
        return;
    L8:
        zze r1 = (zze) r0.get(0);
        throw null;
    }

    private final void zzd(int r6) {
        Object r7 = this.zzf;
        monitor-enter(r7);
    L47:
        th = move-exception;
        throw th;
    L5:
        if (isHeld() == true) goto L9;
        monitor-exit(r7);     // Catch: Throwable -> L47
        return;
    L9:
        if (this.zzl == false) goto L15;
        int r0 = this.zzh - 1;     // Catch: Throwable -> L47
        this.zzh = r0;     // Catch: Throwable -> L47
        if (r0 <= 0) goto L16;
        monitor-exit(r7);     // Catch: Throwable -> L47
        return;
    L16:
        zzc();     // Catch: Throwable -> L47
        Iterator<zzc> r1 = this.zzs.values().iterator();     // Catch: Throwable -> L47
    L18:
        if (r1.hasNext() == false) goto L20;
        r1.next().zza = 0;     // Catch: Throwable -> L47
        goto L18
    L20:
        this.zzs.clear();     // Catch: Throwable -> L47
        Future<?> r2 = this.zzi;     // Catch: Throwable -> L47
        if (r2 == null) goto L23;
        r2.cancel(false);     // Catch: Throwable -> L47
        this.zzi = null;     // Catch: Throwable -> L47
        this.zzj = 0;     // Catch: Throwable -> L47
    L23:
        this.zzm = 0;     // Catch: Throwable -> L47
        if (this.zzg.isHeld() == true) goto L52;
        Log.e("WakeLock", String.valueOf(this.zzp).concat(" should be held!"));     // Catch: Throwable -> L47
    L45:
        monitor-exit(r7);     // Catch: Throwable -> L47
        return;
    L52:
        this.zzg.release();     // Catch: Throwable -> L30 RuntimeException -> L32
    L27:
        if (this.zza == null) goto L45;
    L28:
        this.zza = null;     // Catch: Throwable -> L47
    L32:
        e = move-exception;
        if (e.getClass().equals(RuntimeException.class) == false) goto L39;
        Log.e("WakeLock", String.valueOf(this.zzp).concat(" failed to release!"), e);     // Catch: Throwable -> L30
        if (this.zza == null) goto L45;
    L39:
        throw e;     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        if (this.zza == null) goto L43;
        this.zza = null;     // Catch: Throwable -> L47
    L43:
        throw th;     // Catch: Throwable -> L47
    L15:
        this.zzh = 0;     // Catch: Throwable -> L47
        goto L16
    }

    private static void zze(PowerManager.WakeLock r0, WorkSource r1) {
        r0.setWorkSource(r1);     // Catch: Throwable -> L4 IllegalArgumentException -> L6
        return;
    L4:
        e = move-exception;
        Log.wtf("WakeLock", e.toString());
    }

    @KeepForSdk
    public void acquire(long r10) {
        this.zzt.incrementAndGet();
        long r2 = Long.MAX_VALUE;
        long r0 = Math.max(Math.min(Long.MAX_VALUE, zzb), 1);
        if (r10 <= 0) goto L5;
        r0 = Math.min(r10, r0);
    L5:
        Object r11 = this.zzf;
        monitor-enter(r11);
    L24:
        th = move-exception;
        throw th;
    L8:
        if (isHeld() == true) goto L10;
        this.zza = com.google.android.gms.internal.stats.zzb.zza(false, null);     // Catch: Throwable -> L24
        this.zzg.acquire();     // Catch: Throwable -> L24
        this.zzn.elapsedRealtime();     // Catch: Throwable -> L24
    L10:
        this.zzh++;     // Catch: Throwable -> L24
        this.zzm++;     // Catch: Throwable -> L24
        zzb(null);     // Catch: Throwable -> L24
        zzc r12 = this.zzs.get(null);     // Catch: Throwable -> L24
        if (r12 != null) goto L13;
        r12 = new zzc(null);     // Catch: Throwable -> L24
        this.zzs.put(null, r12);     // Catch: Throwable -> L24
    L13:
        r12.zza++;     // Catch: Throwable -> L24
        long r5 = this.zzn.elapsedRealtime();     // Catch: Throwable -> L24
        if ((Long.MAX_VALUE - r5) <= r0) goto L17;
        r2 = r5 + r0;     // Catch: Throwable -> L24
    L17:
        if (r2 <= this.zzj) goto L22;
        this.zzj = r2;     // Catch: Throwable -> L24
        Future<?> r13 = this.zzi;     // Catch: Throwable -> L24
        if (r13 == null) goto L21;
        r13.cancel(false);     // Catch: Throwable -> L24
    L21:
        this.zzi = this.zzu.schedule(new zza(this), r0, TimeUnit.MILLISECONDS);     // Catch: Throwable -> L24
    L22:
        monitor-exit(r11);     // Catch: Throwable -> L24
    }

    @KeepForSdk
    public boolean isHeld() {
        Object r0 = this.zzf;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.zzh <= 0) goto L7;
        boolean r1 = true;
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L7:
        r1 = false;
        goto L8
    }

    @KeepForSdk
    public void release() {
        if (this.zzt.decrementAndGet() >= 0) goto L5;
        Log.e("WakeLock", String.valueOf(this.zzp).concat(" release without a matched acquire!"));
    L5:
        Object r0 = this.zzf;
        monitor-enter(r0);
        zzb(null);     // Catch: Throwable -> L19
        if (this.zzs.containsKey(null) == false) goto L15;
        zzc r2 = this.zzs.get(null);     // Catch: Throwable -> L19
        if (r2 == null) goto L16;
        int r3 = r2.zza - 1;     // Catch: Throwable -> L19
        r2.zza = r3;     // Catch: Throwable -> L19
        if (r3 != 0) goto L16;
        this.zzs.remove(null);     // Catch: Throwable -> L19
    L16:
        zzd(0);     // Catch: Throwable -> L19
        monitor-exit(r0);     // Catch: Throwable -> L19
        return;
    L15:
        Log.w("WakeLock", String.valueOf(this.zzp).concat(" counter does not exist"));     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;
    }

    @KeepForSdk
    public void setReferenceCounted(boolean r2) {
        Object r0 = this.zzf;
        monitor-enter(r0);
        this.zzl = r2;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
