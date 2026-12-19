package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazd extends zzazs {
    private final zzaxh zzi;
    private final long zzj;
    private final long zzk;

    public zzazd(zzaye r9, String r10, String r11, zzatp r12, int r13, int r14, zzaxh r15, long r16, long r18) {
        super(r9, "gAg/p/cQzJRjYz9LhE8cRk72DVV1Cpozf/TbzvACqLcTgM3sRjMEb3DCmwYhMmhP", "avDZD6/xoSbFYvWCy23XLncB75oD5DxKdrTKFY2O0hY=", r12, r13, 11);
        this.zzi = r15;
        this.zzj = r16;
        this.zzk = r18;
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        zzaxh r0 = this.zzi;
        if (r0 == null) goto L17;
        zzaxf r1 = new zzaxf((String) this.zzf.invoke(null, new Object[]{r0.zzb(), Long.valueOf(this.zzj), Long.valueOf(this.zzk)}));
        zzatp r2 = this.zze;
        monitor-enter(r2);
        this.zze.zzE(r1.zza.longValue());     // Catch: Throwable -> L14
        if (r1.zzb.longValue() < 0) goto L10;
        this.zze.zzW(r1.zzb.longValue());     // Catch: Throwable -> L14
    L10:
        if (r1.zzc.longValue() < 0) goto L12;
        this.zze.zzg(r1.zzc.longValue());     // Catch: Throwable -> L14
    L12:
        monitor-exit(r2);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }
}
