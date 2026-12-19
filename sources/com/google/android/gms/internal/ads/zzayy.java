package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayy extends zzazs {
    private final zzayf zzi;

    public zzayy(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13, zzayf r14) {
        super(r8, "ZdMwT5n8r4APV4u4GhQlb1VCwOIVHkTm7kF7LnArEpyZnsv+C3G3q6fVFgtTcqcc", "O+vmm8flr2e7ZrTWUx/T8ClWwcEwLlJlfjM8sMGjZbg=", r11, r12, 85);
        this.zzi = r14;
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        long[] r0 = (long[]) this.zzf.invoke(null, new Object[]{Long.valueOf(this.zzi.zzd()), Long.valueOf(this.zzi.zzh()), Long.valueOf(this.zzi.zzb()), Long.valueOf(this.zzi.zzf())});
        zzatp r1 = this.zze;
        monitor-enter(r1);
        this.zze.zzx(r0[0]);     // Catch: Throwable -> L7
        this.zze.zzw(r0[1]);     // Catch: Throwable -> L7
        monitor-exit(r1);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
