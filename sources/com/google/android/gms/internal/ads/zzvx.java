package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzvx {
    public final int zza;

    @Nullable
    public final zzvo zzb;
    private final CopyOnWriteArrayList zzc;

    public zzvx() {
        this(new CopyOnWriteArrayList(), 0, null);
    }

    private zzvx(CopyOnWriteArrayList r1, int r2, @Nullable zzvo r3) {
        this.zzc = r1;
        this.zzb = r3;
    }

    @CheckResult
    public final zzvx zza(int r3, @Nullable zzvo r4) {
        return new zzvx(this.zzc, 0, r4);
    }

    public final void zzb(Handler r2, zzvy r3) {
        zzvw r0 = new zzvw(r2, r3);
        this.zzc.add(r0);
    }

    public final void zzc(final zzvk r5) {
        Iterator r0 = this.zzc.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        zzvw r1 = (zzvw) r0.next();
        final zzvy r2 = r1.zzb;
        zzgd.zzO(r1.zza, new zzvr(this, r2, r5));
        goto L4
    }

    public final void zzd(final zzvf r5, final zzvk r6) {
        Iterator r0 = this.zzc.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        zzvw r1 = (zzvw) r0.next();
        final zzvy r2 = r1.zzb;
        zzgd.zzO(r1.zza, new zzvv(this, r2, r5, r6));
        goto L4
    }

    public final void zze(final zzvf r5, final zzvk r6) {
        Iterator r0 = this.zzc.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        zzvw r1 = (zzvw) r0.next();
        final zzvy r2 = r1.zzb;
        zzgd.zzO(r1.zza, new zzvt(this, r2, r5, r6));
        goto L4
    }

    public final void zzf(final zzvf r11, final zzvk r12, final IOException r13, final boolean r14) {
        Iterator r0 = this.zzc.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        zzvw r1 = (zzvw) r0.next();
        final zzvy r4 = r1.zzb;
        zzgd.zzO(r1.zza, new zzvu(this, r4, r11, r12, r13, r14));
        goto L4
    }

    public final void zzg(final zzvf r5, final zzvk r6) {
        Iterator r0 = this.zzc.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        zzvw r1 = (zzvw) r0.next();
        final zzvy r2 = r1.zzb;
        zzgd.zzO(r1.zza, new zzvs(this, r2, r5, r6));
        goto L4
    }

    public final void zzh(zzvy r4) {
        Iterator r0 = this.zzc.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        zzvw r1 = (zzvw) r0.next();
        if (r1.zzb != r4) goto L4;
        this.zzc.remove(r1);
        goto L4
    }
}
