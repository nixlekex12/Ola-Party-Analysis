package com.google.android.gms.internal.ads;

import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class zzazr {
    protected static final String zza = "zzazr";
    private final zzaye zzb;
    private final String zzc;
    private final String zzd;
    private volatile Method zze;
    private final Class[] zzf;
    private final CountDownLatch zzg;

    static {
    }

    public zzazr(zzaye r3, String r4, String r5, Class... r6) {
        this.zzg = new CountDownLatch(1);
        this.zzb = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zzf = r6;
        r3.zzk().submit(new zzazq(this));
    }

    static /* bridge */ /* synthetic */ void zzb(zzazr r3) {
        zzaye r0 = r3.zzb;     // Catch: Throwable -> L6 Throwable -> L11
        Class<?> r1 = r0.zzi().loadClass(r3.zzc(r0.zzu(), r3.zzc));     // Catch: Throwable -> L6 Throwable -> L11
        if (r1 == null) goto L9;
        r3.zze = r1.getMethod(r3.zzc(r3.zzb.zzu(), r3.zzd), r3.zzf);     // Catch: Throwable -> L6 Throwable -> L11
    L6:
        th = move-exception;
        r3.zzg.countDown();
        throw th;
    L9:
        r3.zzg.countDown();
    }

    private final String zzc(byte[] r2, String r3) throws zzaxi, UnsupportedEncodingException {
        return new String(this.zzb.zze().zzb(r2, r3), "UTF-8");
    }

    public final Method zza() {
        if (this.zze == null) goto L13;
        return this.zze;
    L13:
        if (this.zzg.await(2, TimeUnit.SECONDS) == true) goto L10;
        return null;
    L10:
        return this.zze;
    L15:
        return null;
    }
}
