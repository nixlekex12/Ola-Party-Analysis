package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzuw extends zzuo {
    private final HashMap zza;

    @Nullable
    private Handler zzb;

    @Nullable
    private zzie zzc;

    protected zzuw() {
        this.zza = new HashMap();
    }

    protected abstract void zzA(Object r1, zzvq r2, zzdc r3);

    protected final void zzB(final Object r5, zzvq r6) {
        zzeq.zzd(!this.zza.containsKey(r5));
        zzvp r0 = new zzut(this, r5);
        zzuu r1 = new zzuu(this, r5);
        this.zza.put(r5, new zzuv(r6, r0, r1));
        Handler r7 = this.zzb;
        r7.getClass();
        r6.zzh(r7, r1);
        Handler r8 = this.zzb;
        r8.getClass();
        r6.zzg(r8, r1);
        r6.zzm(r0, this.zzc, zzb());
        if (zzu() == true) goto L6;
        r6.zzi(r0);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzuo
    @CallSuper
    protected final void zzj() {
        Iterator r0 = this.zza.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        zzuv r1 = (zzuv) r0.next();
        r1.zza.zzi(r1.zzb);
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzuo
    @CallSuper
    protected final void zzl() {
        Iterator r0 = this.zza.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        zzuv r1 = (zzuv) r0.next();
        r1.zza.zzk(r1.zzb);
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzuo
    @CallSuper
    protected void zzn(@Nullable zzie r1) {
        this.zzc = r1;
        this.zzb = zzgd.zzx(null);
    }

    @Override // com.google.android.gms.internal.ads.zzuo
    @CallSuper
    protected void zzq() {
        Iterator r0 = this.zza.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        zzuv r1 = (zzuv) r0.next();
        r1.zza.zzp(r1.zzb);
        r1.zza.zzs(r1.zzc);
        r1.zza.zzr(r1.zzc);
        goto L4
    L6:
        this.zza.clear();
    }

    protected int zzw(Object r1, int r2) {
        return 0;
    }

    protected long zzx(Object r1, long r2, @Nullable zzvo r4) {
        return r2;
    }

    @Nullable
    protected zzvo zzy(Object r1, zzvo r2) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    @CallSuper
    public void zzz() throws IOException {
        Iterator r0 = this.zza.values().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((zzuv) r0.next()).zza.zzz();
        goto L4
    }
}
