package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayv extends zzazs {
    private final long zzi;

    public zzayv(zzaye r8, String r9, String r10, zzatp r11, long r12, int r14, int r15) {
        super(r8, "Rx5KxmHu63h8QT7T4cYR2mu7F4LQnYkocG/Azb9HP8ZHyjUHnRxxCuB99BIp3kbl", "3fysZeGzwX+hqd2f4+qtlSho+oF+DeFl9kzKrTFOSWo=", r11, r14, 25);
        this.zzi = r12;
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        long r0 = ((Long) this.zzf.invoke(null, new Object[0])).longValue();
        zzatp r2 = this.zze;
        monitor-enter(r2);
        this.zze.zzv(r0);     // Catch: Throwable -> L9
        long r3 = this.zzi;     // Catch: Throwable -> L9
        if (r3 == 0) goto L7;
        this.zze.zzZ(r0 - r3);     // Catch: Throwable -> L9
        this.zze.zzab(this.zzi);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r2);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
