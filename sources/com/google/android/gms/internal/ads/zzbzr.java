package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.rewarded.RewardItem;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbzr extends zzbyw {
    private final String zza;
    private final int zzb;

    public zzbzr(@Nullable RewardItem r2) {
        if (r2 == null) goto L4;
        String r0 = r2.getType();
    L5:
        if (r2 == null) goto L7;
        int r3 = r2.getAmount();
    L8:
        this(r0, r3);
        return;
    L7:
        r3 = 1;
        goto L8
    L4:
        r0 = "";
        goto L5
    }

    public zzbzr(String r1, int r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzbyx
    public final int zze() throws RemoteException {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbyx
    public final String zzf() throws RemoteException {
        return this.zza;
    }
}
