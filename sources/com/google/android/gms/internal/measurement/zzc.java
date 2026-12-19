package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzc {
    final zzf zza;
    zzg zzb;
    final zzab zzc;
    private final zzz zzd;

    public zzc() {
        zzf r0 = new zzf();
        this.zza = r0;
        this.zzb = r0.zzb.zza();
        this.zzc = new zzab();
        this.zzd = new zzz();
        Callable r1 = new zza(this);
        r0.zzd.zza("internal.registerCallback", r1);
        Callable r2 = new zzb(this);
        r0.zzd.zza("internal.eventLogger", r2);
    }

    public final zzab zza() {
        return this.zzc;
    }

    final /* synthetic */ zzai zzb() throws Exception {
        return new zzv(this.zzd);
    }

    public final void zzc(zzgs r8) throws zzd {
        this.zzb = this.zza.zzb.zza();     // Catch: Throwable -> L29
        if ((this.zza.zza(this.zzb, (zzgx[]) r8.zzc().toArray(new zzgx[0])) instanceof zzag) == true) goto L28;
        Iterator r9 = r8.zza().zzd().iterator();     // Catch: Throwable -> L29
    L6:
        if (r9.hasNext() == false) goto L26;
        zzgq r0 = (zzgq) r9.next();     // Catch: Throwable -> L29
        List r1 = r0.zzc();     // Catch: Throwable -> L29
        String r2 = r0.zzb();     // Catch: Throwable -> L29
        Iterator r3 = r1.iterator();     // Catch: Throwable -> L29
    L9:
        if (r3.hasNext() == false) goto L6;
        zzgx r4 = (zzgx) r3.next();     // Catch: Throwable -> L29
        zzap r5 = this.zza.zza(this.zzb, new zzgx[]{r4});     // Catch: Throwable -> L29
        if ((r5 instanceof zzam) == false) goto L25;
        zzg r6 = this.zzb;     // Catch: Throwable -> L29
        if (r6.zzh(r2) == true) goto L15;
        zzai r7 = null;
    L18:
        if (r7 == null) goto L21;
        r7.zza(this.zzb, Collections.singletonList(r5));     // Catch: Throwable -> L29
        goto L9
    L21:
        throw new IllegalStateException("Rule function is undefined: ".concat(String.valueOf(r2)));     // Catch: Throwable -> L29
    L15:
        zzap r10 = r6.zzd(r2);     // Catch: Throwable -> L29
        if ((r10 instanceof zzai) == false) goto L23;
        r7 = (zzai) r10;     // Catch: Throwable -> L29
        goto L18
    L23:
        throw new IllegalStateException("Invalid function name: ".concat(String.valueOf(r2)));     // Catch: Throwable -> L29
    L25:
        throw new IllegalArgumentException("Invalid rule definition");     // Catch: Throwable -> L29
    L26:
        return;
    L28:
        throw new IllegalStateException("Program loading failed");     // Catch: Throwable -> L29
    L29:
        th = move-exception;
        throw new zzd(th);
    }

    public final void zzd(String r2, Callable r3) {
        this.zza.zzd.zza(r2, r3);
    }

    public final boolean zze(zzaa r4) throws zzd {
        this.zzc.zzd(r4);     // Catch: Throwable -> L11
        this.zza.zzc.zzg("runtime.counter", new zzah(Double.valueOf(0.0d)));     // Catch: Throwable -> L11
        this.zzd.zzb(this.zzb.zza(), this.zzc);     // Catch: Throwable -> L11
        if (zzg() == true) goto L9;
        if (zzf() == true) goto L16;
        return false;
    L16:
        return true;
    L9:
        return true;
    L11:
        th = move-exception;
        throw new zzd(th);
    }

    public final boolean zzf() {
        if (this.zzc.zzc().isEmpty() == true) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzg() {
        zzab r0 = this.zzc;
        if (r0.zzb().equals(r0.zza()) == true) goto L6;
        return true;
    L6:
        return false;
    }
}
