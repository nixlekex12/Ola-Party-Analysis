package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzayz extends zzazs {
    private final Map zzi;
    private final View zzj;
    private final Context zzk;

    public zzayz(zzaye r9, String r10, String r11, zzatp r12, int r13, int r14, Map r15, View r16, Context r17) {
        super(r9, "SKSJAjN3UKeguXyEasCGg04d/yJuUN8XZYgactMp4rfMtHcIJcD0mydl5RKvI49M", "lnMUlT0qopStslq/RfZHkyvg0xAUTVuMPsMot4SEaYA=", r12, r13, 85);
        this.zzi = r15;
        this.zzj = r16;
        this.zzk = r17;
    }

    private final long zzc(int r3) {
        Map r0 = this.zzi;
        Integer r4 = Integer.valueOf(r3);
        if (r0.containsKey(r4) == true) goto L5;
        return Long.MIN_VALUE;
    L5:
        return ((Long) this.zzi.get(r4)).longValue();
    }

    @Override // com.google.android.gms.internal.ads.zzazs
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        long[] r1 = {zzc(1), zzc(2)};
        Context r3 = this.zzk;
        if (r3 != null) goto L5;
        r3 = this.zzb.zzb();
    L5:
        long[] r2 = (long[]) this.zzf.invoke(null, new Object[]{r1, r3, this.zzj});
        long r4 = r2[0];
        this.zzi.put(1, Long.valueOf(r2[1]));
        long r5 = r2[2];
        this.zzi.put(2, Long.valueOf(r2[3]));
        zzatp r0 = this.zze;
        monitor-enter(r0);
        this.zze.zzx(r4);     // Catch: Throwable -> L10
        this.zze.zzw(r5);     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
