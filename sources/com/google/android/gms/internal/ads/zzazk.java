package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazk extends zzazs {
    private final StackTraceElement[] zzi;

    public zzazk(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13, StackTraceElement[] r14) {
        super(r8, "9douHjmTTjq3N4YYUdzzHaKyxIqsB5K92p8t26vKQB1HahpVak+32YHan4LmgLPE", "q6oLc2ULDKRAR1VDdX5lO9/kb0NHjx7PMACMr/7cZL8=", r11, r12, 45);
        this.zzi = r14;
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        StackTraceElement[] r0 = this.zzi;
        if (r0 == null) goto L19;
        zzaxv r1 = new zzaxv((String) this.zzf.invoke(null, new Object[]{r0}));
        zzatp r2 = this.zze;
        monitor-enter(r2);
        this.zze.zzL(r1.zza.longValue());     // Catch: Throwable -> L16
        if (r1.zzb.booleanValue() == false) goto L13;
        zzatp r3 = this.zze;     // Catch: Throwable -> L16
        if (r1.zzc.booleanValue() == false) goto L11;
        zzavc r4 = zzavc.zza;     // Catch: Throwable -> L16
    L12:
        r3.zzA(r4);     // Catch: Throwable -> L16
    L14:
        monitor-exit(r2);     // Catch: Throwable -> L16
        return;
    L11:
        r4 = zzavc.zzb;     // Catch: Throwable -> L16
        goto L12
    L13:
        this.zze.zzA(zzavc.zzc);     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        throw th;
    }
}
