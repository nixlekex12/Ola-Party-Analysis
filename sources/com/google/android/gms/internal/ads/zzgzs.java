package com.google.android.gms.internal.ads;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzgzs implements Comparator {
    zzgzs() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object r5, Object r6) {
        zzhac r7 = (zzhac) r5;
        zzhac r8 = (zzhac) r6;
        zzgzv r0 = r7.zzs();
        zzgzv r1 = r8.zzs();
    L4:
        if (r0.hasNext() == false) goto L11;
        if (r1.hasNext() == false) goto L11;
        int r2 = Integer.valueOf(r0.zza() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED).compareTo(Integer.valueOf(r1.zza() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        if (r2 == 0) goto L4;
        return r2;
    L11:
        return Integer.valueOf(r7.zzd()).compareTo(Integer.valueOf(r8.zzd()));
    }
}
