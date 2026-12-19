package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayu extends zzazs {
    private static volatile Long zzi;
    private static final Object zzj = null;

    static {
        zzj = new Object();
    }

    public zzayu(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13) {
        super(r8, "KvkOAolI09ZSAixqGUOtipMDBdKXVlslzVnQOpfDZOEJW+xbFKrK173Gu3h1RVkI", "SkMlFTLt8H3eQLYvgf87g2pXBfp4xPpxL3RMs974XSU=", r11, r12, 44);
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        if (zzi != null) goto L14;
        Object r0 = zzj;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (zzi != null) goto L9;
        zzi = (Long) this.zzf.invoke(null, new Object[0]);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L14:
        zzatp r1 = this.zze;
        monitor-enter(r1);
        this.zze.zzp(zzi.longValue());     // Catch: Throwable -> L19
        monitor-exit(r1);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    }
}
