package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
class zzfzj implements Iterator {
    final Iterator zza;

    @CheckForNull
    Object zzb;

    @CheckForNull
    Collection zzc;
    Iterator zzd;
    final /* synthetic */ zzfzv zze;

    zzfzj(zzfzv r1) {
        this.zze = r1;
        this.zza = zzfzv.zzi(r1).entrySet().iterator();
        this.zzb = null;
        this.zzc = null;
        this.zzd = zzgbk.zza;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.zza.hasNext() == false) goto L5;
        return true;
    L5:
        if (this.zzd.hasNext() == true) goto L11;
        return false;
    L11:
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.zzd.hasNext() == true) goto L6;
        Map.Entry r0 = (Map.Entry) this.zza.next();
        this.zzb = r0.getKey();
        Collection r1 = (Collection) r0.getValue();
        this.zzc = r1;
        this.zzd = r1.iterator();
    L6:
        return this.zzd.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zzd.remove();
        Collection r0 = this.zzc;
        Objects.requireNonNull(r0);
        if (r0.isEmpty() == false) goto L5;
        this.zza.remove();
    L5:
        zzfzv r1 = this.zze;
        zzfzv.zzn(r1, zzfzv.zzd(r1) - 1);
    }
}
