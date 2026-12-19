package com.google.android.gms.measurement.internal;

import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes3.dex */
final class zzgd extends FutureTask implements Comparable {
    final boolean zza;
    final /* synthetic */ zzgf zzb;
    private final long zzc;
    private final String zzd;

    zzgd(zzgf r3, Runnable r4, boolean r5, String r6) {
        this.zzb = r3;
        super(r4, null);
        Preconditions.checkNotNull(r6);
        long r0 = zzgf.zzk().getAndIncrement();
        this.zzc = r0;
        this.zzd = r6;
        this.zza = r5;
        if (r0 != Long.MAX_VALUE) goto L6;
        r3.zzs.zzaz().zzd().zza("Tasks index overflow");
        return;
    }

    zzgd(zzgf r3, Callable r4, boolean r5, String r6) {
        this.zzb = r3;
        super(r4);
        Preconditions.checkNotNull("Task exception on worker thread");
        long r0 = zzgf.zzk().getAndIncrement();
        this.zzc = r0;
        this.zzd = "Task exception on worker thread";
        this.zza = r5;
        if (r0 != Long.MAX_VALUE) goto L6;
        r3.zzs.zzaz().zzd().zza("Tasks index overflow");
        return;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(@NonNull Object r7) {
        zzgd r8 = (zzgd) r7;
        boolean r0 = this.zza;
        if (r0 == r8.zza) goto L7;
        if (r0 == false) goto L15;
        return -1;
    L15:
        return 1;
    L7:
        long r1 = this.zzc;
        long r4 = r8.zzc;
        if (r1 >= r4) goto L10;
        return -1;
    L10:
        if (r1 > r4) goto L14;
        this.zzb.zzs.zzaz().zzh().zzb("Two tasks share the same index. index", Long.valueOf(this.zzc));
        return 0;
    L14:
        return 1;
    }

    @Override // java.util.concurrent.FutureTask
    protected final void setException(Throwable r3) {
        this.zzb.zzs.zzaz().zzd().zzb(this.zzd, r3);
        if ((r3 instanceof zzgb) == false) goto L7;
        Thread.UncaughtExceptionHandler r0 = Thread.getDefaultUncaughtExceptionHandler();
        if (r0 == null) goto L7;
        r0.uncaughtException(Thread.currentThread(), r3);
    L7:
        super.setException(r3);
    }
}
