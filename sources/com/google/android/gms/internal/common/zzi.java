package com.google.android.gms.internal.common;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
public class zzi extends Handler {
    private final Looper zza;

    public zzi() {
        this.zza = Looper.getMainLooper();
    }

    public zzi(Looper r1) {
        super(r1);
        this.zza = Looper.getMainLooper();
    }

    public zzi(Looper r1, Handler.Callback r2) {
        super(r1, r2);
        this.zza = Looper.getMainLooper();
    }
}
