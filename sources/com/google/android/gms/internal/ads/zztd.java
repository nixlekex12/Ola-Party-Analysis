package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes3.dex */
final class zztd extends Handler {
    final /* synthetic */ zztf zza;

    zztd(zztf r1, Looper r2) {
        this.zza = r1;
        super(r2);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message r2) {
        zztf.zza(this.zza, r2);
    }
}
