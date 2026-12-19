package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zzfyq implements Iterable {
    final /* synthetic */ CharSequence zza;
    final /* synthetic */ zzfyt zzb;

    zzfyq(zzfyt r1, CharSequence r2) {
        this.zza = r2;
        this.zzb = r1;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return zzfyt.zze(this.zzb, this.zza);
    }

    public final String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append('[');
        zzfxv.zzb(r0, this, ", ");
        r0.append(']');
        return r0.toString();
    }
}
