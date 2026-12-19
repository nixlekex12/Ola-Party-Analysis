package com.google.android.gms.ads.nonagon.signalgeneration;

import android.util.Pair;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzj extends LinkedHashMap {
    final /* synthetic */ zzk zza;

    zzj(zzk r1) {
        this.zza = r1;
    }

    @Override // java.util.LinkedHashMap
    protected final boolean removeEldestEntry(Map.Entry r6) {
        zzk r0 = this.zza;
        monitor-enter(r0);
        int r1 = size();     // Catch: Throwable -> L13
        zzk r2 = this.zza;     // Catch: Throwable -> L13
        boolean r4 = false;
        if (r1 > zzk.zza(r2)) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L13
        return false;
    L8:
        zzk.zzc(r2).add(new Pair((String) r6.getKey(), (String) ((Pair) r6.getValue()).second));     // Catch: Throwable -> L13
        if (size() <= zzk.zza(this.zza)) goto L11;
        r4 = true;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r4;
    L13:
        th = move-exception;
        throw th;
    }
}
