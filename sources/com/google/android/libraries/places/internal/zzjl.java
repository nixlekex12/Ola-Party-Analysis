package com.google.android.libraries.places.internal;

import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzjl implements Comparable, Serializable {
    final Comparable zza;

    zzjl(Comparable r1) {
        this.zza = r1;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(Object r1) {
        return zza((zzjl) r1);
    }

    public final boolean equals(@CheckForNull Object r3) {
        if ((r3 instanceof zzjl) == true) goto L11;
    L9:
        return false;
    L11:
        if (zza((zzjl) r3) != 0) goto L9;
        return true;
    }

    public abstract int hashCode();

    public int zza(zzjl r6) {
        if (r6 != zzjj.zzb()) goto L5;
    L15:
        return 1;
    L5:
        if (r6 != zzjh.zzb()) goto L7;
        return -1;
    L7:
        Comparable r0 = this.zza;
        Comparable r3 = r6.zza;
        int r4 = zzkc.zzc;
        int r1 = r0.compareTo(r3);
        if (r1 == 0) goto L10;
        return r1;
    L10:
        boolean r2 = this instanceof zzji;
        if (r2 != (r6 instanceof zzji)) goto L13;
        return 0;
    L13:
        if (r2 == true) goto L15;
        return -1;
    }

    abstract void zzc(StringBuilder r1);

    abstract void zzd(StringBuilder r1);

    abstract boolean zze(Comparable r1);
}
