package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.CrashConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbgx {
    public static final zzbfv zza = null;
    public static final zzbfv zzb = null;
    public static final zzbfv zzc = null;

    static {
        zza = zzbfv.zzb("gads:ad_loader:timeout_ms", 60000);
        zzb = zzbfv.zzb("gads:rendering:timeout_ms", 60000);
        zzc = zzbfv.zzb("gads:resolve_future:default_timeout_ms", CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }
}
