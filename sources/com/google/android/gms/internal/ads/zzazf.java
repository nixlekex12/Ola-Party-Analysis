package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazf extends zzazs {
    private static volatile String zzi;
    private static final Object zzj = null;

    static {
        zzj = new Object();
    }

    public zzazf(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13) {
        super(r8, "+pOuZc4XP/KXmz3ZcR0Th/zrptiqFMKeADXdr6ffDtBODTAlpCvFIUU/DK0sXoAh", "l4qa5EABhdRHJHltXD4U8dy0wNZl4oyoZ9TbFONnMI4=", r11, r12, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        this.zze.zzG("E");
        if (zzi != null) goto L14;
        Object r0 = zzj;
        monitor-enter(r0);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (zzi != null) goto L9;
        zzi = (String) this.zzf.invoke(null, new Object[0]);     // Catch: Throwable -> L11
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
    L14:
        zzatp r1 = this.zze;
        monitor-enter(r1);
        this.zze.zzG(zzi);     // Catch: Throwable -> L19
        monitor-exit(r1);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        throw th;
    }
}
