package com.google.android.libraries.places.internal;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzmo extends AbstractMap {
    private static final Comparator zza = null;
    private final Object[] zzb;
    private final int[] zzc;
    private final Set zzd;
    private Integer zze;
    private String zzf;

    static {
        zza = new zzml();
    }

    zzmo(List r6) {
        this.zzd = new zzmn(this, -1);
        this.zze = null;
        this.zzf = null;
        Iterator r1 = r6.iterator();
        if (r1.hasNext() == true) goto L15;
        int r2 = r6.size();
        Object[] r3 = new Object[r2];
        int[] r4 = new int[1];
        Iterator r7 = r6.iterator();
        if (r7.hasNext() == true) goto L13;
        r4[0] = 0;
        if (r2 > 16) goto L9;
    L11:
        this.zzb = r3;
        this.zzc = r4;
        return;
    L9:
        if ((r2 * 9) <= 0) goto L11;
        r3 = Arrays.copyOf(r3, 0);
        goto L11
    L13:
        zzmk.zza((zzmk) r7.next());
        throw null;
    L15:
        zzmk.zza((zzmk) r1.next());
        throw null;
    }

    static /* bridge */ /* synthetic */ Comparator zza() {
        return zza;
    }

    static /* bridge */ /* synthetic */ int[] zzb(zzmo r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ Object[] zzc(zzmo r0) {
        return r0.zzb;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return this.zzd;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        if (this.zze != null) goto L6;
        this.zze = Integer.valueOf(super.hashCode());
    L6:
        return this.zze.intValue();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        if (this.zzf != null) goto L6;
        this.zzf = super.toString();
    L6:
        return this.zzf;
    }
}
