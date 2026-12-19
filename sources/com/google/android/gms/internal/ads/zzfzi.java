package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzfzi extends zzgby {
    final transient Map zza;
    final /* synthetic */ zzfzv zzb;

    zzfzi(zzfzv r1, Map r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        zzfzv r0 = this.zzb;
        if (this.zza != zzfzv.zzi(r0)) goto L6;
        r0.zzp();
        return;
    L6:
        zzgbm.zzb(new zzfzh(this));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(@CheckForNull Object r2) {
        Map r0 = this.zza;
        r0.getClass();
        return r0.containsKey(r2);
    L5:
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(@CheckForNull Object r2) {
        if (this != r2) goto L4;
        return true;
    L4:
        if (this.zza.equals(r2) == true) goto L10;
        return false;
    L10:
        return true;
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final /* bridge */ /* synthetic */ Object get(@CheckForNull Object r3) {
        Collection r0 = (Collection) zzgbz.zza(this.zza, r3);
        if (r0 != null) goto L7;
        return null;
    L7:
        return this.zzb.zzc(r3, r0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        return this.zza.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzgby, java.util.AbstractMap, java.util.Map
    public Set keySet() {
        return this.zzb.zzt();
    }

    @Override // java.util.AbstractMap, java.util.Map
    @CheckForNull
    public final /* bridge */ /* synthetic */ Object remove(@CheckForNull Object r5) {
        Collection r6 = (Collection) this.zza.remove(r5);
        if (r6 != null) goto L6;
        return null;
    L6:
        Collection r0 = this.zzb.zza();
        r0.addAll(r6);
        zzfzv r1 = this.zzb;
        zzfzv.zzn(r1, zzfzv.zzd(r1) - r6.size());
        r6.clear();
        return r0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.zza.size();
    }

    @Override // java.util.AbstractMap
    public final String toString() {
        return this.zza.toString();
    }

    final Map.Entry zza(Map.Entry r3) {
        Object r0 = r3.getKey();
        Collection r4 = (Collection) r3.getValue();
        return new zzgay(r0, this.zzb.zzc(r0, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzgby
    protected final Set zzb() {
        return new zzfzg(this);
    }
}
