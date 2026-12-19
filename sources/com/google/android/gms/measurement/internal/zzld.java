package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
final class zzld implements zzlo {
    final /* synthetic */ zzli zza;

    zzld(zzli r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.measurement.internal.zzlo
    public final void zza(String r3, String r4, Bundle r5) {
        if (TextUtils.isEmpty(r3) == false) goto L8;
        zzli r6 = this.zza;
        if (zzli.zzp(r6) == null) goto L10;
        zzli.zzp(r6).zzaz().zzd().zzb("AppId not known when logging event", "_err");
        return;
    L10:
        return;
    L8:
        this.zza.zzaA().zzp(new zzlc(this, r3, "_err", r5));
    }
}
