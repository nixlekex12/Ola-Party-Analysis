package com.google.android.gms.ads.internal.client;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdInspectorError;
import com.google.android.gms.ads.OnAdInspectorClosedListener;

/* JADX INFO: loaded from: classes2.dex */
final class zzeg extends zzcz {
    private zzeg() {
        throw null;
    }

    /* synthetic */ zzeg(zzef r1) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzda
    public final void zze(@Nullable zze r5) {
        OnAdInspectorClosedListener r0 = zzej.zzb(zzej.zzf());
        if (r0 == null) goto L9;
        if (r5 != null) goto L6;
        AdInspectorError r6 = null;
    L7:
        r0.onAdInspectorClosed(r6);
        return;
    L6:
        r6 = new AdInspectorError(r5.zza, r5.zzb, r5.zzc);
        goto L7
    }
}
