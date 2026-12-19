package com.google.android.gms.ads.internal.client;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfd extends zzdc {

    @Nullable
    private final OnAdMetadataChangedListener zza;

    public zzfd(@Nullable OnAdMetadataChangedListener r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.internal.client.zzdd
    public final void zze() throws RemoteException {
        OnAdMetadataChangedListener r0 = this.zza;
        if (r0 == null) goto L6;
        r0.onAdMetadataChanged();
        return;
    }
}
