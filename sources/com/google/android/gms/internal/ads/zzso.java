package com.google.android.gms.internal.ads;

import android.os.Handler;
import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class zzso {
    public final int zza;

    @Nullable
    public final zzvo zzb;
    private final CopyOnWriteArrayList zzc;

    public zzso() {
        this(new CopyOnWriteArrayList(), 0, null);
    }

    private zzso(CopyOnWriteArrayList r1, int r2, @Nullable zzvo r3) {
        this.zzc = r1;
        this.zzb = r3;
    }

    @CheckResult
    public final zzso zza(int r3, @Nullable zzvo r4) {
        return new zzso(this.zzc, 0, r4);
    }

    public final void zzb(Handler r2, zzsp r3) {
        zzsn r0 = new zzsn(r2, r3);
        this.zzc.add(r0);
    }

    public final void zzc(zzsp r4) {
        Iterator r0 = this.zzc.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        zzsn r1 = (zzsn) r0.next();
        if (r1.zzb != r4) goto L4;
        this.zzc.remove(r1);
        goto L4
    }
}
