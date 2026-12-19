package com.google.android.gms.internal.common;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import com.google.errorprone.annotations.InlineMe;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;
import org.jspecify.nullness.NullMarked;

/* JADX INFO: loaded from: classes3.dex */
@NullMarked
public abstract class zzag extends zzac implements List, RandomAccess {
    private static final zzak zza = null;

    static {
        zza = new zzae(zzai.zza, 0);
    }

    zzag() {
    }

    static zzag zzi(Object[] r1, int r2) {
        if (r2 != 0) goto L6;
        return zzai.zza;
    L6:
        return new zzai(r1, r2);
    }

    public static zzag zzj(Iterable r3) {
        r3.getClass();
        if ((r3 instanceof Collection) == true) goto L13;
        Iterator r4 = r3.iterator();
        if (r4.hasNext() == false) goto L14;
        Object r0 = r4.next();
        if (r4.hasNext() == false) goto L15;
        zzad r1 = new zzad(4);
        r1.zzb(r0);
        r1.zzc(r4);
        r1.zzc = true;
        return zzi(r1.zza, r1.zzb);
    L15:
        return zzm(r0);
    L14:
        return zzai.zza;
    L13:
        return zzk((Collection) r3);
    }

    public static zzag zzk(Collection r1) {
        if ((r1 instanceof zzac) == false) goto L8;
        zzag r2 = ((zzac) r1).zzd();
        if (r2.zzf() == false) goto L10;
        Object[] r3 = r2.toArray();
        return zzi(r3, r3.length);
    L10:
        return r2;
    L8:
        Object[] r4 = r1.toArray();
        int r0 = r4.length;
        zzah.zza(r4, r0);
        return zzi(r4, r0);
    }

    public static zzag zzl() {
        return zzai.zza;
    }

    public static zzag zzm(Object r3) {
        Object[] r1 = {r3};
        zzah.zza(r1, 1);
        return zzi(r1, 1);
    }

    public static zzag zzn(Object r3, Object r4) {
        Object[] r1 = {r3, r4};
        zzah.zza(r1, 2);
        return zzi(r1, 2);
    }

    @Override // java.util.List
    @DoNotCall
    @Deprecated
    public final void add(int r1, Object r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final boolean addAll(int r1, Collection r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(@CheckForNull Object r1) {
        if (indexOf(r1) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // java.util.Collection, java.util.List
    public final boolean equals(@CheckForNull Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if ((r7 instanceof List) == true) goto L8;
    L7:
        return false;
    L8:
        List r8 = (List) r7;
        int r2 = size();
        if (r2 != r8.size()) goto L7;
        if ((r8 instanceof RandomAccess) == false) goto L19;
        int r3 = 0;
    L14:
        if (r3 >= r2) goto L39;
        if (zzr.zza(get(r3), r8.get(r3)) == false) goto L7;
        r3 = r3 + 1;
        goto L14
    L39:
        return true;
    L19:
        Iterator r4 = iterator();
        Iterator r9 = r8.iterator();
    L21:
        if (r4.hasNext() == false) goto L29;
        if (r9.hasNext() == false) goto L7;
        if (zzr.zza(r4.next(), r9.next()) == true) goto L21;
    L29:
        if (r9.hasNext() == true) goto L7;
        return true;
    }

    @Override // java.util.Collection, java.util.List
    public final int hashCode() {
        int r0 = size();
        int r1 = 1;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r1 = (r1 * 31) + get(r2).hashCode();
        r2 = r2 + 1;
        goto L3
    L5:
        return r1;
    }

    @Override // java.util.List
    public final int indexOf(@CheckForNull Object r5) {
        if (r5 != null) goto L5;
        return -1;
    L5:
        int r1 = size();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L14;
        if (r5.equals(get(r2)) == true) goto L11;
        r2 = r2 + 1;
        goto L6
    L11:
        return r2;
    L14:
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzac, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return zzo(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(@CheckForNull Object r4) {
        if (r4 != null) goto L5;
        return -1;
    L5:
        int r1 = size() - 1;
    L6:
        if (r1 < 0) goto L14;
        if (r4.equals(get(r1)) == true) goto L11;
        r1 = r1 - 1;
        goto L6
    L11:
        return r1;
    L14:
        return -1;
    }

    @Override // java.util.List
    public final /* synthetic */ ListIterator listIterator() {
        return zzo(0);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int r1) {
        return zzo(r1);
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final Object remove(int r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    @CanIgnoreReturnValue
    @DoNotCall
    @Deprecated
    public final Object set(int r1, Object r2) {
        throw new UnsupportedOperationException();
    }

    public /* bridge */ /* synthetic */ List subList(int r1, int r2) {
        return zzh(r1, r2);
    }

    @Override // com.google.android.gms.internal.common.zzac
    int zza(Object[] r3, int r4) {
        int r5 = size();
        int r0 = 0;
    L3:
        if (r0 >= r5) goto L5;
        r3[r0] = get(r0);
        r0 = r0 + 1;
        goto L3
    L5:
        return r5;
    }

    @Override // com.google.android.gms.internal.common.zzac
    @InlineMe
    @Deprecated
    public final zzag zzd() {
        return this;
    }

    @Override // com.google.android.gms.internal.common.zzac
    public final zzaj zze() {
        return zzo(0);
    }

    public zzag zzh(int r2, int r3) {
        zzs.zzc(r2, r3, size());
        int r4 = r3 - r2;
        if (r4 != size()) goto L5;
        return this;
    L5:
        if (r4 != 0) goto L9;
        return zzai.zza;
    L9:
        return new zzaf(this, r2, r4);
    }

    public final zzak zzo(int r3) {
        zzs.zzb(r3, size(), "index");
        if (isEmpty() == false) goto L7;
        return zza;
    L7:
        return new zzae(this, r3);
    }
}
