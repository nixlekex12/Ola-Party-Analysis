package com.google.android.gms.ads.internal.util;

import android.content.Context;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzc extends zzb {
    private final Context zza;

    zzc(Context r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.ads.internal.util.zzb
    public final void zza() {
        boolean r0 = AdvertisingIdClient.getIsAdIdFakeForDebugLogging(this.zza);     // Catch: Throwable -> L4 GooglePlayServicesNotAvailableException -> L6 IllegalStateException -> L8 IOException -> L10
    L12:
        com.google.android.gms.ads.internal.util.client.zzl.zzj(r0);
        com.google.android.gms.ads.internal.util.client.zzm.zzj("Update ad debug logging enablement as " + r0);
        return;
    L4:
        e = move-exception;
        com.google.android.gms.ads.internal.util.client.zzm.zzh("Fail to get isAdIdFakeForDebugLogging", e);
        r0 = false;
        goto L12
    }
}
