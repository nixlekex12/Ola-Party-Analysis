package com.google.android.libraries.places.internal;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Comparator;

/* JADX INFO: loaded from: classes3.dex */
final class zzaew implements Comparator {
    zzaew() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object r5, Object r6) {
        zzafe r7 = (zzafe) r5;
        zzafe r8 = (zzafe) r6;
        zzaev r0 = new zzaev(r7);
        zzaev r1 = new zzaev(r8);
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
