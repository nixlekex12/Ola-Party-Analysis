package com.google.android.gms.internal.ads;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfkt implements zzhkp {
    private final zzhlg zza;

    public zzfkt(zzhlg r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzhlg
    public final /* bridge */ /* synthetic */ Object zzb() {
        ThreadFactory r0 = (ThreadFactory) this.zza.zzb();
        zzfuu.zza();
        ScheduledExecutorService r1 = Executors.unconfigurableScheduledExecutorService(com.yy.base.taskexecutor.hook.a.g(1, r0, "\u200bcom.google.android.gms.internal.ads.zzfkt", "com.google.android.gms.internal.ads.zzfkt#zzb"));
        zzhkx.zzb(r1);
        return r1;
    }
}
