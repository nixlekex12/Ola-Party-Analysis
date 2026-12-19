package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzesr implements zzexw {

    @Nullable
    private final zzfdr zza;

    zzesr(@Nullable zzfdr r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final int zza() {
        return 15;
    }

    @Override // com.google.android.gms.internal.ads.zzexw
    public final com.google.common.util.concurrent.m zzb() {
        zzfdr r0 = this.zza;
        zzexv r1 = null;
        if (r0 == null) goto L10;
        if (r0.zza() == null) goto L10;
        if (r0.zza().isEmpty() == true) goto L10;
        r1 = new zzesq(this);
    L10:
        return zzgft.zzh(r1);
    }

    final /* synthetic */ void zzc(Bundle r3) {
        r3.putString("key_schema", this.zza.zza());
    }
}
