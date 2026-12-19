package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcpr implements zzcot {
    private final zzdya zza;

    zzcpr(zzdya r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcot
    public final void zza(Map r3) {
        String r4 = (String) r3.get("test_mode_enabled");
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        this.zza.zzo(r4.equals("true"));
    }
}
