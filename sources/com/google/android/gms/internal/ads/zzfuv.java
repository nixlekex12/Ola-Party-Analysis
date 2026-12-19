package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.CallSuper;

/* JADX INFO: loaded from: classes3.dex */
public class zzfuv extends Handler {
    private final Looper zza;

    public zzfuv() {
        this.zza = Looper.getMainLooper();
    }

    public zzfuv(Looper r1) {
        super(r1);
        this.zza = Looper.getMainLooper();
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message r1) {
        zza(r1);
    }

    @CallSuper
    protected void zza(Message r1) {
        super.dispatchMessage(r1);
    }
}
