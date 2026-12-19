package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbei {
    public zzbei() {
    }

    @Nullable
    public static final SharedPreferences zza(Context r2) {
        return r2.getSharedPreferences("google_ads_flags", 0);
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzk("", e);
        return null;
    }
}
