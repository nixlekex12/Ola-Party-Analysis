package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzewi implements zzexv {

    @Nullable
    private final Bundle zza;

    public zzewi(@Nullable Bundle r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r2) {
        Bundle r3 = (Bundle) r2;
        Bundle r0 = this.zza;
        if (r0 == null) goto L6;
        r3.putAll(r0);
        return;
    }
}
