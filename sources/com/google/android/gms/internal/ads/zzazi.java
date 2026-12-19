package com.google.android.gms.internal.ads;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazi extends zzazs {
    private List zzi;
    private final Context zzj;

    public zzazi(zzaye r8, String r9, String r10, zzatp r11, int r12, int r13, Context r14) {
        super(r8, "/W2ZEuHT/JiI5/Zhh6jV6ATrrvF8IBtmITl+4IJczntAr46Ow/LitCqqOR0RyWN9", "0yxvRSsGg+/BBPRqwe1F54W0T+vv1NRnE+jebtT36Vo=", r11, r12, 31);
        this.zzj = r14;
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        this.zze.zzad(-1);
        this.zze.zzY(-1);
        Context r0 = this.zzj;
        if (r0 != null) goto L6;
        r0 = this.zzb.zzb();
    L6:
        if (this.zzi != null) goto L8;
        this.zzi = (List) this.zzf.invoke(null, new Object[]{r0});
    L8:
        List r1 = this.zzi;
        if (r1 != null) goto L11;
        return;
    L11:
        if (r1.size() != 2) goto L23;
        zzatp r2 = this.zze;
        monitor-enter(r2);
        this.zze.zzad(((Long) this.zzi.get(0)).longValue());     // Catch: Throwable -> L17
        this.zze.zzY(((Long) this.zzi.get(1)).longValue());     // Catch: Throwable -> L17
        monitor-exit(r2);     // Catch: Throwable -> L17
        return;
    L17:
        th = move-exception;
        throw th;
    }
}
