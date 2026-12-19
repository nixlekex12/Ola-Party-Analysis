package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
final class zzib implements zzlo {
    final /* synthetic */ zzin zza;

    zzib(zzin r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.measurement.internal.zzlo
    public final void zza(String r3, String r4, Bundle r5) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        this.zza.zzG("auto", "_err", r5, r3);
        return;
    L6:
        this.zza.zzE("auto", "_err", r5);
    }
}
