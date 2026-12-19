package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazj extends zzazs {
    private final boolean zzi;

    public zzazj(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13) {
        super(r8, "vvYcBqgI4aoC3GZZ7n1bdLp71k52s6EJLh0/nA6ME39LmvOZf3TBZ+H4xg1YfQXg", "6jGSPrUM0+2YrTO2vsTOKq3+XL/IfUFs5oxZaSEvsQg=", r11, r12, 61);
        this.zzi = r8.zzs();
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        long r0 = ((Long) this.zzf.invoke(null, new Object[]{this.zzb.zzb(), Boolean.valueOf(this.zzi)})).longValue();
        zzatp r2 = this.zze;
        monitor-enter(r2);
        this.zze.zzK(r0);     // Catch: Throwable -> L7
        monitor-exit(r2);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
