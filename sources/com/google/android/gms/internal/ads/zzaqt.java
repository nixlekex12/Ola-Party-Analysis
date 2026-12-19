package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzaqt implements Executor {
    final /* synthetic */ Handler zza;

    zzaqt(zzaqv r1, Handler r2) {
        this.zza = r2;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable r2) {
        this.zza.post(r2);
    }
}
