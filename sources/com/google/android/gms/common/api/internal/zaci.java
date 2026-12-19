package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zaci {
    public final RegisterListenerMethod zaa;
    public final UnregisterListenerMethod zab;
    public final Runnable zac;

    public zaci(@NonNull RegisterListenerMethod r1, @NonNull UnregisterListenerMethod r2, @NonNull Runnable r3) {
        this.zaa = r1;
        this.zab = r2;
        this.zac = r3;
    }
}
