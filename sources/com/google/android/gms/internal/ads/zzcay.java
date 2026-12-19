package com.google.android.gms.internal.ads;

import android.content.SharedPreferences;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzcay implements SharedPreferences.OnSharedPreferenceChangeListener {
    final /* synthetic */ zzcaz zza;
    private final String zzb;

    public zzcay(zzcaz r1, String r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences r6, String r7) {
        zzcaz r0 = this.zza;
        monitor-enter(r0);
        Iterator r1 = zzcaz.zza(this.zza).iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        zzcax r2 = (zzcax) r1.next();     // Catch: Throwable -> L10
        String r3 = this.zzb;     // Catch: Throwable -> L10
        r2.zza.zzb(r2.zzb, r6, r3, r7);     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
