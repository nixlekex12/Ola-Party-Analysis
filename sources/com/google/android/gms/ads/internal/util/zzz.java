package com.google.android.gms.ads.internal.util;

import android.annotation.TargetApi;
import android.content.Context;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import javax.annotation.ParametersAreNonnullByDefault;

/* JADX INFO: loaded from: classes2.dex */
@ParametersAreNonnullByDefault
@TargetApi(30)
public final class zzz extends zzy {
    public zzz() {
    }

    @Override // com.google.android.gms.ads.internal.util.zzab
    public final int zzm(Context r3) {
        zzbeg r0 = zzbep.zziF;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        return 0;
    L7:
        return super.zzm(r3);
    }
}
