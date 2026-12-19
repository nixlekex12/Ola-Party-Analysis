package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhby extends AbstractList {
    private final List zza;
    private final zzhbx zzb;

    public zzhby(List r1, zzhbx r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int r3) {
        List r0 = this.zza;
        return this.zzb.zzb(r0.get(r3));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }
}
