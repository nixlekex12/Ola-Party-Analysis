package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdhc extends zzdez implements zzban {
    private final Map zzb;
    private final Context zzc;
    private final zzfgt zzd;

    public zzdhc(Context r2, Set r3, zzfgt r4) {
        super(r3);
        this.zzb = new WeakHashMap(1);
        this.zzc = r2;
        this.zzd = r4;
    }

    public final synchronized void zza(View r4) {
        monitor-enter(this);
        zzbao r0 = (zzbao) this.zzb.get(r4);     // Catch: Throwable -> L16
        if (r0 != null) goto L7;
        zzbao r1 = new zzbao(this.zzc, r4);     // Catch: Throwable -> L16
        r1.zzc(this);     // Catch: Throwable -> L16
        this.zzb.put(r4, r1);     // Catch: Throwable -> L16
        r0 = r1;
    L7:
        if (this.zzd.zzY == false) goto L13;
        zzbeg r5 = zzbep.zzbp;     // Catch: Throwable -> L16
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r5)).booleanValue() == false) goto L13;
        zzbeg r6 = zzbep.zzbo;     // Catch: Throwable -> L16
        r0.zzg(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).longValue());     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L13:
        r0.zzf();     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L16:
        th = move-exception;
        throw th;
    }

    public final synchronized void zzb(View r2) {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb.containsKey(r2) == false) goto L8;
        ((zzbao) this.zzb.get(r2)).zze(this);     // Catch: Throwable -> L10
        this.zzb.remove(r2);     // Catch: Throwable -> L10
        monitor-exit(this);
        return;
    L8:
        monitor-exit(this);
    }

    @Override // com.google.android.gms.internal.ads.zzban
    public final synchronized void zzdp(final zzbam r2) {
        monitor-enter(this);
        zzq(new zzdhb(r2));     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
