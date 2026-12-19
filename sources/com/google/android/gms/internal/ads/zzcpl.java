package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcpl implements zzcot {
    private final zzfgs zza;

    public zzcpl(zzfgs r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzcot
    public final void zza(Map r3) {
        String r4 = (String) r3.get("render_in_browser");
        if (TextUtils.isEmpty(r4) == false) goto L10;
        return;
    L10:
        this.zza.zzb(Boolean.parseBoolean(r4));     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        throw new IllegalStateException("Invalid render_in_browser state", e);
    }
}
