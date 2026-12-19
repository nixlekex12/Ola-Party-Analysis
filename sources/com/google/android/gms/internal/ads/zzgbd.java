package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.common.ContainerUtils;

/* JADX INFO: loaded from: classes3.dex */
final class zzgbd {
    private final Object zza;
    private final Object zzb;
    private final Object zzc;

    zzgbd(Object r1, Object r2, Object r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    final IllegalArgumentException zza() {
        Object r0 = this.zzc;
        Object r1 = this.zzb;
        Object r2 = this.zza;
        return new IllegalArgumentException("Multiple entries with same key: " + String.valueOf(r2) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(r1) + " and " + String.valueOf(r2) + ContainerUtils.KEY_VALUE_DELIMITER + String.valueOf(r0));
    }
}
