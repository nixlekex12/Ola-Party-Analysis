package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgph {
    private static final zzgph zza = null;
    private final Map zzb;

    static {
        zza = new zzgph();
    }

    zzgph() {
        this.zzb = new HashMap();
    }

    public static zzgph zzb() {
        return zza;
    }

    public final synchronized zzghx zza(String r2) throws GeneralSecurityException {
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb.containsKey("AES128_GCM") == false) goto L9;
        zzghx r3 = (zzghx) this.zzb.get("AES128_GCM");     // Catch: Throwable -> L10
        monitor-exit(this);
        return r3;
    L9:
        throw new GeneralSecurityException("Name AES128_GCM does not exist");     // Catch: Throwable -> L10
    }

    public final synchronized void zzc(String r5, zzghx r6) throws GeneralSecurityException {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.zzb.containsKey(r5) == true) goto L6;
        this.zzb.put(r5, r6);     // Catch: Throwable -> L14
        monitor-exit(this);
        return;
    L6:
        if (((zzghx) this.zzb.get(r5)).equals(r6) == false) goto L10;
        monitor-exit(this);
        return;
    L10:
        throw new GeneralSecurityException("Parameters object with name " + r5 + " already exists (" + String.valueOf(this.zzb.get(r5)) + "), cannot insert " + String.valueOf(r6));     // Catch: Throwable -> L14
    }

    public final synchronized void zzd(Map r3) throws GeneralSecurityException {
        monitor-enter(this);
        Iterator r4 = r3.entrySet().iterator();     // Catch: Throwable -> L10
    L5:
        if (r4.hasNext() == false) goto L8;
        Map.Entry r0 = (Map.Entry) r4.next();     // Catch: Throwable -> L10
        zzc((String) r0.getKey(), (zzghx) r0.getValue());     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
