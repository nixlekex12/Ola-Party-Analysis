package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaqv {
    private final Executor zza;

    public zzaqv(Handler r2) {
        this.zza = new zzaqt(this, r2);
    }

    public final void zza(zzare r3, zzarn r4) {
        r3.zzm("post-error");
        zzaqu r0 = new zzaqu(r3, zzark.zza(r4), null);
        ((zzaqt) this.zza).zza.post(r0);
    }

    public final void zzb(zzare r2, zzark r3, Runnable r4) {
        r2.zzq();
        r2.zzm("post-response");
        zzaqu r0 = new zzaqu(r2, r3, r4);
        ((zzaqt) this.zza).zza.post(r0);
    }
}
