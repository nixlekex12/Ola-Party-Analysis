package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeuu implements zzexv {

    @Nullable
    private final Integer zza;

    public zzeuu(@Nullable Integer r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Integer r0 = this.zza;
        Bundle r4 = (Bundle) r3;
        if (r0 == null) goto L6;
        r4.putInt("dspct", Math.min(r0.intValue(), 20));
        return;
    }
}
