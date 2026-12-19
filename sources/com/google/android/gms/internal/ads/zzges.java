package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzges extends zzgey {
    private static final zzggd zza = null;

    @CheckForNull
    private zzgax zzb;
    private final boolean zzc;
    private final boolean zzf;

    static {
        zza = new zzggd(zzges.class);
    }

    zzges(zzgax r2, boolean r3, boolean r4) {
        super(r2.size());
        this.zzb = r2;
        this.zzc = r3;
        this.zzf = r4;
    }

    private final void zzG(int r1, Future r2) {
        zzf(r1, zzgft.zzp(r2));     // Catch: Throwable -> L4 ExecutionException -> L7
        return;
    L7:
        e = move-exception;
        zzI(e.getCause());
        return;
    L4:
        th = move-exception;
        zzI(th);
    }

    private final void zzH(@CheckForNull zzgax r5) {
        int r0 = zzA();
        int r1 = 0;
        if (r0 < 0) goto L5;
        boolean r2 = true;
    L6:
        zzfyg.zzk(r2, "Less than 0 remaining futures");
        if (r0 != 0) goto L21;
        if (r5 == null) goto L16;
        zzgdi r6 = r5.zze();
    L11:
        if (r6.hasNext() == false) goto L16;
        Future r3 = (Future) r6.next();
        if (r3.isCancelled() == true) goto L15;
        zzG(r1, r3);
    L15:
        r1 = r1 + 1;
    L16:
        zzF();
        zzu();
        zzy(2);
        return;
    L21:
        return;
    L5:
        r2 = false;
        goto L6
    }

    private final void zzI(Throwable r2) {
        r2.getClass();
        if (this.zzc == false) goto L12;
        if (zzd(r2) == true) goto L12;
        if (zzK(zzC(), r2) == false) goto L12;
        zzJ(r2);
        return;
    L12:
        if ((r2 instanceof Error) == false) goto L15;
        zzJ(r2);
        return;
    }

    private static void zzJ(Throwable r7) {
        if (true == (r7 instanceof Error)) goto L5;
        String r0 = "Got more than one input Future failure. Logging failures after the first";
    L6:
        String r5 = r0;
        zza.zza().logp(Level.SEVERE, "com.google.common.util.concurrent.AggregateFuture", "log", r5, r7);
        return;
    L5:
        r0 = "Input Future failed with Error";
        goto L6
    }

    private static boolean zzK(Set r1, Throwable r2) {
    L2:
        if (r2 == null) goto L8;
        if (r1.add(r2) == false) goto L5;
        r2 = r2.getCause();
        goto L2
    L5:
        return false;
    L8:
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    @CheckForNull
    protected final String zza() {
        zzgax r0 = this.zzb;
        if (r0 == null) goto L7;
        return "futures=".concat(r0.toString());
    L7:
        return super.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzgeh
    protected final void zzb() {
        zzgax r0 = this.zzb;
        boolean r1 = true;
        zzy(1);
        boolean r2 = isCancelled();
        if (r0 != null) goto L7;
        r1 = false;
    L7:
        if ((r1 & r2) == false) goto L12;
        boolean r3 = zzt();
        zzgdi r4 = r0.zze();
    L10:
        if (r4.hasNext() == false) goto L14;
        ((Future) r4.next()).cancel(r3);
        goto L10
    L14:
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzgey
    final void zze(Set r3) {
        r3.getClass();
        if (isCancelled() == true) goto L6;
        Throwable r0 = zzl();
        Objects.requireNonNull(r0);
        zzK(r3, r0);
        return;
    }

    abstract void zzf(int r1, Object r2);

    abstract void zzu();

    final void zzv() {
        Objects.requireNonNull(this.zzb);
        if (this.zzb.isEmpty() == false) goto L7;
        zzu();
        return;
    L7:
        if (this.zzc == false) goto L13;
        zzgdi r0 = this.zzb.zze();
        final int r1 = 0;
    L10:
        if (r0.hasNext() == false) goto L20;
        final com.google.common.util.concurrent.m r2 = (com.google.common.util.concurrent.m) r0.next();
        int r3 = r1 + 1;
        r2.addListener(new zzgeq(this, r2, r1), zzgfh.zza);
        r1 = r3;
        goto L10
    L20:
        return;
    L13:
        if (this.zzf == false) goto L15;
        final zzgax r4 = this.zzb;
    L16:
        Runnable r5 = new zzger(this, r4);
        zzgdi r6 = this.zzb.zze();
    L18:
        if (r6.hasNext() == false) goto L23;
        ((com.google.common.util.concurrent.m) r6.next()).addListener(r5, zzgfh.zza);
        goto L18
    L23:
        return;
    L15:
        r4 = null;
        goto L16
    }

    final /* synthetic */ void zzw(com.google.common.util.concurrent.m r3, int r4) {
    L9:
        th = move-exception;
        zzH(null);
        throw th;
    L4:
        if (r3.isCancelled() == false) goto L6;
        this.zzb = null;     // Catch: Throwable -> L9
        cancel(false);     // Catch: Throwable -> L9
    L7:
        zzH(null);
        return;
    L6:
        zzG(r4, r3);     // Catch: Throwable -> L9
        goto L7
    }

    final /* synthetic */ void zzx(zzgax r1) {
        zzH(r1);
    }

    void zzy(int r1) {
        this.zzb = null;
    }
}
