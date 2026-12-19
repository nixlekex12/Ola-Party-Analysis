package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdsq {
    private final Map zza;

    zzdsq() {
        this.zza = new HashMap();
    }

    @Nullable
    public final synchronized zzdsp zza(String r2) {
        monitor-enter(this);
        zzdsp r3 = (zzdsp) this.zza.get(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return r3;
    L6:
        th = move-exception;
        throw th;
    }

    public final String zzb(String r1) {
        zzdsp r2 = zza(r1);
        if (r2 == null) goto L9;
        zzbtt r3 = r2.zzb;
        if (r3 != null) goto L8;
        return "";
    L8:
        return r3.toString();
    L9:
        return "";
    }

    final synchronized void zzc(String r7, @Nullable zzfim r8) {
        monitor-enter(this);
    L28:
        th = move-exception;
        throw th;
    L4:
        if (this.zza.containsKey(r7) == false) goto L8;
        monitor-exit(this);
        return;
    L8:
        zzbtt r1 = null;
        if (r8 != null) goto L39;
    L10:
        zzbtt r2 = null;
    L14:
        if (r8 == null) goto L18;
        r1 = r8.zzf();     // Catch: zzfhv -> L31 Throwable -> L28
    L18:
        boolean r4 = false;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzjr)).booleanValue() == true) goto L21;
    L20:
        r4 = true;
    L25:
        this.zza.put(r7, new zzdsp(r7, r2, r1, r4));     // Catch: Throwable -> L28
        monitor-exit(this);
        return;
    L21:
        if (r8 == null) goto L25;
        r8.zzC();     // Catch: zzfhv -> L32 Throwable -> L28
    L39:
        r2 = r8.zze();     // Catch: zzfhv -> L13 Throwable -> L28
        goto L14
    }

    final synchronized void zzd(String r4, zzbte r5) {
        monitor-enter(this);
    L13:
        th = move-exception;
        throw th;
    L4:
        if (this.zza.containsKey(r4) == false) goto L16;
        monitor-exit(this);
        return;
    L16:
        zzdsp r1 = new zzdsp(r4, r5.zzf(), r5.zzg(), true);     // Catch: Throwable -> L13
        this.zza.put(r4, r1);     // Catch: Throwable -> L13
        monitor-exit(this);
        return;
    }
}
