package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.inmobi.commons.core.configs.AdConfig;

/* JADX INFO: loaded from: classes3.dex */
@ShowFirstParty
public final class zzfrm {
    public static zzaus zza(Context r1, String r2, String r3) {
        return new zzfrl(r1, r2, r3).zzb(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);
    }
}
