package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.gms.ads.rewarded.RewardItem;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbzk implements RewardItem {
    private final zzbyx zza;

    public zzbzk(zzbyx r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    public final int getAmount() {
        zzbyx r0 = this.zza;
        if (r0 != null) goto L9;
    L8:
        return 0;
    L9:
        return r0.zze();
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not forward getAmount to RewardItem", e);
        goto L8
    }

    @Override // com.google.android.gms.ads.rewarded.RewardItem
    @Nullable
    public final String getType() {
        zzbyx r0 = this.zza;
        if (r0 != null) goto L9;
    L8:
        return null;
    L9:
        return r0.zzf();
    L6:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("Could not forward getType to RewardItem", e);
        goto L8
    }
}
