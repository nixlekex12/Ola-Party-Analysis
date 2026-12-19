package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final enum zzgfh extends Enum implements Executor {
    public static final zzgfh zza = null;
    private static final /* synthetic */ zzgfh[] zzb = null;

    static {
        zzgfh r0 = new zzgfh("INSTANCE", 0);
        zza = r0;
        zzb = new zzgfh[]{r0};
    }

    private zzgfh(String r1, int r2) {
        super("INSTANCE", 0);
    }

    public static zzgfh[] values() {
        return (zzgfh[]) zzb.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r1) {
        r1.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
