package com.google.android.gms.internal.ads;

import java.util.concurrent.ExecutionException;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzgef extends zzgfj implements Runnable {

    @CheckForNull
    com.google.common.util.concurrent.m zza;

    @CheckForNull
    Class zzb;

    @CheckForNull
    Object zzc;

    zzgef(com.google.common.util.concurrent.m r1, Class r2, Object r3) {
        r1.getClass();
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        com.google.common.util.concurrent.m r0 = this.zza;
        Class r1 = this.zzb;
        Object r2 = this.zzc;
        boolean r3 = true;
        if (r0 != 0) goto L5;
        boolean r5 = true;
    L6:
        if (r1 != null) goto L8;
        boolean r6 = true;
    L9:
        boolean r7 = r5 | r6;
        if (r2 == null) goto L14;
        r3 = false;
    L14:
        if ((r3 | r7) == false) goto L16;
        return;
    L16:
        if (isCancelled() == true) goto L57;
        this.zza = null;
    L28:
        e = move-exception;
        Throwable r8 = e.getCause();
        if (r8 != null) goto L32;
        r8 = new NullPointerException("Future type " + String.valueOf(r0.getClass()) + " threw " + String.valueOf(e.getClass()) + " without a cause");
    L32:
        th = r8;
    L27:
        Object r9 = null;
    L33:
        if (th != null) goto L37;
        zzc(r9);
        return;
    L37:
        if (r1.isInstance(th) == true) goto L50;
        zzs(r0);
        return;
    L50:
        Object r4 = zze(r2, th);     // Catch: Throwable -> L41
        this.zzb = null;
        this.zzc = null;
        zzf(r4);
        return;
    L41:
        th = move-exception;
        zzggl.zza(th);     // Catch: Throwable -> L45
        zzd(th);     // Catch: Throwable -> L45
        this.zzb = null;
        this.zzc = null;
        return;
    L45:
        th = move-exception;
        this.zzb = null;
        this.zzc = null;
        throw th;
    L26:
        th = th;
        goto L27
    L20:
        if ((r0 instanceof zzggw) == false) goto L22;
        th = ((zzggw) r0).zzl();     // Catch: Throwable -> L26 ExecutionException -> L28
    L23:
        if (th != null) goto L27;
        r9 = zzgft.zzp(r0);     // Catch: Throwable -> L26 ExecutionException -> L28
    L22:
        th = null;
        goto L23
    L57:
        return;
    L8:
        r6 = false;
        goto L9
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    @CheckForNull
    protected final String zza() {
        com.google.common.util.concurrent.m r0 = this.zza;
        Class r1 = this.zzb;
        Object r2 = this.zzc;
        String r3 = super.zza();
        if (r0 == null) goto L5;
        String r4 = "inputFuture=[" + r0.toString() + "], ";
    L6:
        if (r1 == null) goto L11;
        if (r2 == null) goto L11;
        return r4 + "exceptionType=[" + r1.toString() + "], fallback=[" + r2.toString() + "]";
    L11:
        if (r3 != null) goto L13;
        return null;
    L13:
        return r4.concat(r3);
    L5:
        r4 = "";
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    protected final void zzb() {
        zzr(this.zza);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    abstract Object zze(Object r1, Throwable r2) throws Exception;

    abstract void zzf(Object r1);
}
