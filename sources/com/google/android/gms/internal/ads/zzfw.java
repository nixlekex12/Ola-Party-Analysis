package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfw implements zzer {
    protected zzfw() {
    }

    @Override // com.google.android.gms.internal.ads.zzer
    public final long zza() {
        return SystemClock.elapsedRealtime();
    }

    @Override // com.google.android.gms.internal.ads.zzer
    public final zzfb zzb(Looper r3, @Nullable Handler.Callback r4) {
        return new zzfz(new Handler(r3, r4));
    }
}
