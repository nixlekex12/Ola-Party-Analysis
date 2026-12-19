package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes3.dex */
public final class zzerw implements zzexv {

    @Nullable
    @VisibleForTesting
    final String zza;

    @VisibleForTesting
    final int zzb;

    public zzerw(@Nullable String r1, int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzexv
    public final /* bridge */ /* synthetic */ void zzj(Object r3) {
        Bundle r4 = (Bundle) r3;
        if (TextUtils.isEmpty(this.zza) == false) goto L5;
        return;
    L5:
        if (this.zzb == (-1)) goto L10;
        Bundle r1 = zzfic.zza(r4, "pii");
        r4.putBundle("pii", r1);
        r1.putString("pvid", this.zza);
        r1.putInt("pvid_s", this.zzb);
        return;
    }
}
