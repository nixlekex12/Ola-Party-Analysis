package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazc extends zzazs {
    private final zzaxw zzi;

    public zzazc(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13, zzaxw r14) {
        super(r8, "QcEEfK1PwFv2Eb+NZQ+4kWKAUUVvycYqoBzmAjBexJV/sKEjaFlajeD5MAZYWXy5", "361aY1ErIwpwsXwpamiiDSCpkl/IcdBM93dd8sW9a/Y=", r11, r12, 94);
        this.zzi = r14;
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        int r0 = ((Integer) this.zzf.invoke(null, new Object[]{this.zzi.zza()})).intValue();
        zzatp r1 = this.zze;
        monitor-enter(r1);
        this.zze.zzD(zzauh.zzb(r0));     // Catch: Throwable -> L7
        monitor-exit(r1);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }
}
