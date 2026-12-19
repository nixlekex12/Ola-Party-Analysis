package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhkg extends AbstractList {
    private static final zzhkh zzc = null;
    final List zza;
    final Iterator zzb;

    static {
        zzc = zzhkh.zzb(zzhkg.class);
    }

    public zzhkg(List r1, Iterator r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r3) {
        if (this.zza.size() <= r3) goto L7;
        return this.zza.get(r3);
    L7:
        if (this.zzb.hasNext() == false) goto L11;
        this.zza.add(this.zzb.next());
        return get(r3);
    L11:
        throw new NoSuchElementException();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new zzhkf(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        zzhkh r0 = zzc;
        r0.zza("potentially expensive size() call");
        r0.zza("blowup running");
    L4:
        if (this.zzb.hasNext() == false) goto L7;
        this.zza.add(this.zzb.next());
        goto L4
    L7:
        return this.zza.size();
    }
}
