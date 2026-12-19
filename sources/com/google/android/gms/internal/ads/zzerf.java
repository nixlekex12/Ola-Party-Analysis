package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public final class zzerf implements zzexv {
    private final Bundle zza;

    @VisibleForTesting
    zzerf(Bundle r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Bundle r4 = (Bundle) r3;
        if (this.zza.isEmpty() == true) goto L6;
        r4.putBundle("installed_adapter_data", this.zza);
        return;
    }
}
