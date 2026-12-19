package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzgdz extends AbstractList implements RandomAccess, Serializable {
    final int[] zza;
    final int zzb;
    final int zzc;

    zzgdz(int[] r1, int r2, int r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(@CheckForNull Object r4) {
        if ((r4 instanceof Integer) == true) goto L5;
        return false;
    L5:
        if (zzgea.zza(this.zza, ((Integer) r4).intValue(), this.zzb, this.zzc) == (-1)) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(@CheckForNull Object r8) {
        if (r8 != this) goto L6;
        return true;
    L6:
        if ((r8 instanceof zzgdz) == false) goto L18;
        zzgdz r9 = (zzgdz) r8;
        int r1 = this.zzc;
        int r2 = this.zzb;
        int r3 = r1 - r2;
        if ((r9.zzc - r9.zzb) != r3) goto L16;
        int r4 = 0;
    L10:
        if (r4 >= r3) goto L15;
        if (this.zza[this.zzb + r4] != r9.zza[r9.zzb + r4]) goto L13;
        r4 = r4 + 1;
        goto L10
    L13:
        return false;
    L15:
        return true;
    L16:
        return false;
    L18:
        return super.equals(r8);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r3) {
        zzfyg.zza(r3, this.zzc - this.zzb, "index");
        return Integer.valueOf(this.zza[this.zzb + r3]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int r0 = this.zzb;
        int r1 = 1;
    L4:
        if (r0 >= this.zzc) goto L6;
        r1 = (r1 * 31) + this.zza[r0];
        r0 = r0 + 1;
        goto L4
    L6:
        return r1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(@CheckForNull Object r4) {
        if ((r4 instanceof Integer) == false) goto L8;
        int r5 = zzgea.zza(this.zza, ((Integer) r4).intValue(), this.zzb, this.zzc);
        if (r5 >= 0) goto L7;
        return -1;
    L7:
        return r5 - this.zzb;
    L8:
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(@CheckForNull Object r6) {
        if ((r6 instanceof Integer) == false) goto L14;
        int[] r0 = this.zza;
        int r7 = ((Integer) r6).intValue();
        int r2 = this.zzb;
        int r3 = this.zzc - 1;
    L5:
        if (r3 < r2) goto L10;
        if (r0[r3] == r7) goto L11;
        r3 = r3 - 1;
    L11:
        if (r3 < 0) goto L14;
        return r3 - this.zzb;
    L10:
        r3 = -1;
    L14:
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int r3, Object r4) {
        Integer r5 = (Integer) r4;
        zzfyg.zza(r3, this.zzc - this.zzb, "index");
        int[] r0 = this.zza;
        int r1 = this.zzb + r3;
        int r6 = r0[r1];
        r5.getClass();
        r0[r1] = r5.intValue();
        return Integer.valueOf(r6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzc - this.zzb;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int r3, int r4) {
        zzfyg.zzi(r3, r4, this.zzc - this.zzb);
        if (r3 == r4) goto L5;
        int[] r0 = this.zza;
        int r1 = this.zzb;
        int r5 = r4 + r1;
        return new zzgdz(r0, r1 + r3, r5);
    L5:
        return Collections.emptyList();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder r1 = new StringBuilder((this.zzc - this.zzb) * 5);
        r1.append('[');
        r1.append(this.zza[this.zzb]);
        int r0 = this.zzb;
    L3:
        r0 = r0 + 1;
        if (r0 >= this.zzc) goto L6;
        r1.append(", ");
        r1.append(this.zza[r0]);
        goto L3
    L6:
        r1.append(']');
        return r1.toString();
    }
}
