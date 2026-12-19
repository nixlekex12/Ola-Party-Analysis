package com.google.android.gms.ads.internal.util;

import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzce implements SharedPreferences.OnSharedPreferenceChangeListener {
    final /* synthetic */ zzcf zza;
    private final String zzb;

    public zzce(zzcf r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences r5, String r6) {
        zzcf r7 = this.zza;
        monitor-enter(r7);
        Iterator r0 = zzcf.zza(this.zza).iterator();     // Catch: Throwable -> L14
    L6:
        if (r0.hasNext() == false) goto L12;
        zzcd r1 = (zzcd) r0.next();     // Catch: Throwable -> L14
        String r2 = this.zzb;     // Catch: Throwable -> L14
        Map r3 = r1.zza;     // Catch: Throwable -> L14
        if (r3.containsKey(r2) == false) goto L6;
        if (((Set) r3.get(r2)).contains(r6) == false) goto L6;
        com.google.android.gms.ads.internal.zzu.zzo().zzi().zzJ(false);     // Catch: Throwable -> L14
        goto L6
    L12:
        monitor-exit(r7);     // Catch: Throwable -> L14
        return;
    L14:
        th = move-exception;
        throw th;
    }
}
