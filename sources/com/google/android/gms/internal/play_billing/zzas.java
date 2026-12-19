package com.google.android.gms.internal.play_billing;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzas implements Comparator {
    zzas() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object r5, Object r6) {
        zzba r7 = (zzba) r5;
        zzba r8 = (zzba) r6;
        zzar r0 = new zzar(r7);
        zzar r1 = new zzar(r8);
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
