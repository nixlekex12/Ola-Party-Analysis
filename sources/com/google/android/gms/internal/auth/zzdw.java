package com.google.android.gms.internal.auth;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzdw implements Comparator {
    zzdw() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object r5, Object r6) {
        zzee r7 = (zzee) r5;
        zzee r8 = (zzee) r6;
        zzdv r0 = new zzdv(r7);
        zzdv r1 = new zzdv(r8);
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
