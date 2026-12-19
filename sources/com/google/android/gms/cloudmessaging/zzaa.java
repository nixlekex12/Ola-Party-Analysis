package com.google.android.gms.cloudmessaging;

import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes2.dex */
final class zzaa extends com.google.android.gms.internal.cloudmessaging.zzf {
    final /* synthetic */ Rpc zza;

    zzaa(Rpc r1, Looper r2) {
        this.zza = r1;
        super(r2);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r2) {
        Rpc.zzc(this.zza, r2);
    }
}
