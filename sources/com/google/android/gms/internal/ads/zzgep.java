package com.google.android.gms.internal.ads;

import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzgep extends zzgfj implements Runnable {
    public static final /* synthetic */ int zzc = 0;

    @CheckForNull
    com.google.common.util.concurrent.m zza;

    @CheckForNull
    Object zzb;

    zzgep(com.google.common.util.concurrent.m r1, Object r2) {
        r1.getClass();
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.common.util.concurrent.m r0 = this.zza;
        Object r1 = this.zzb;
        boolean r2 = isCancelled();
        boolean r3 = true;
        if (r0 != null) goto L5;
        boolean r5 = true;
    L6:
        boolean r4 = r2 | r5;
        if (r1 == null) goto L11;
        r3 = false;
    L11:
        if ((r4 | r3) == false) goto L13;
        return;
    L13:
        this.zza = null;
        if (r0.isCancelled() == false) goto L43;
        zzs(r0);
        return;
    L43:
        Object r6 = zze(r1, zzgft.zzp(r0));     // Catch: Throwable -> L21
        this.zzb = null;
        zzf(r6);
        return;
    L21:
        th = move-exception;
        zzggl.zza(th);     // Catch: Throwable -> L25
        zzd(th);     // Catch: Throwable -> L25
        this.zzb = null;
        return;
    L25:
        th = move-exception;
        this.zzb = null;
        throw th;
    L28:
        e = move-exception;
        zzd(e);
        return;
    L37:
        cancel(false);
        return;
    L34:
        e = move-exception;
        zzd(e.getCause());
        return;
    L31:
        e = move-exception;
        zzd(e);
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    @CheckForNull
    protected final String zza() {
        com.google.common.util.concurrent.m r0 = this.zza;
        Object r1 = this.zzb;
        String r2 = super.zza();
        if (r0 == null) goto L5;
        String r3 = "inputFuture=[" + r0.toString() + "], ";
    L6:
        if (r1 != null) goto L8;
        if (r2 != null) goto L11;
        return null;
    L11:
        return r3.concat(r2);
    L8:
        return r3 + "function=[" + r1.toString() + "]";
    L5:
        r3 = "";
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    protected final void zzb() {
        zzr(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    abstract Object zze(Object r1, Object r2) throws Exception;

    abstract void zzf(Object r1);
}
