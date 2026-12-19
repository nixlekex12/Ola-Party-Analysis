package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzfzu extends zzfzs implements List {
    final /* synthetic */ zzfzv zzf;

    zzfzu(zzfzv r1, Object r2, @CheckForNull List r3, zzfzs r4) {
        this.zzf = r1;
        super(r1, r2, r3, r4);
    }

    @Override // java.util.List
    public final void add(int r3, Object r4) {
        zzb();
        boolean r0 = this.zzb.isEmpty();
        ((List) this.zzb).add(r3, r4);
        zzfzv r5 = this.zzf;
        zzfzv.zzn(r5, zzfzv.zzd(r5) + 1);
        if (r0 == false) goto L6;
        zza();
        return;
    }

    @Override // java.util.List
    public final boolean addAll(int r4, Collection r5) {
        if (r5.isEmpty() == false) goto L6;
        return false;
    L6:
        int r0 = size();
        boolean r6 = ((List) this.zzb).addAll(r4, r5);
        if (r6 == false) goto L12;
        int r7 = this.zzb.size();
        zzfzv r1 = this.zzf;
        int r2 = zzfzv.zzd(r1);
        zzfzv.zzn(r1, r2 + (r7 - r0));
        if (r0 != 0) goto L13;
        zza();
        return true;
    L13:
        return r6;
    L12:
        return r6;
    }

    @Override // java.util.List
    public final Object get(int r2) {
        zzb();
        return ((List) this.zzb).get(r2);
    }

    @Override // java.util.List
    public final int indexOf(@CheckForNull Object r2) {
        zzb();
        return ((List) this.zzb).indexOf(r2);
    }

    @Override // java.util.List
    public final int lastIndexOf(@CheckForNull Object r2) {
        zzb();
        return ((List) this.zzb).lastIndexOf(r2);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        zzb();
        return new zzfzt(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int r2) {
        zzb();
        return new zzfzt(this, r2);
    }

    @Override // java.util.List
    public final Object remove(int r3) {
        zzb();
        Object r4 = ((List) this.zzb).remove(r3);
        zzfzv r0 = this.zzf;
        zzfzv.zzn(r0, zzfzv.zzd(r0) - 1);
        zzc();
        return r4;
    }

    @Override // java.util.List
    public final Object set(int r2, Object r3) {
        zzb();
        return ((List) this.zzb).set(r2, r3);
    }

    @Override // java.util.List
    public final List subList(int r3, int r4) {
        zzb();
        List r5 = ((List) this.zzb).subList(r3, r4);
        zzfzs r6 = this.zzc;
        if (r6 != null) goto L5;
        r6 = this;
    L5:
        Object r0 = this.zza;
        return this.zzf.zzh(r0, r5, r6);
    }
}
