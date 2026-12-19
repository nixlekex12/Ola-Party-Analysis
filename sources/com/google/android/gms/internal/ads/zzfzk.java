package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzfzk implements Iterator {

    @CheckForNull
    Map.Entry zza;
    final /* synthetic */ Iterator zzb;
    final /* synthetic */ zzfzl zzc;

    zzfzk(zzfzl r1, Iterator r2) {
        this.zzb = r2;
        this.zzc = r1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Map.Entry r0 = (Map.Entry) this.zzb.next();
        this.zza = r0;
        return r0.getKey();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.zza == null) goto L5;
        boolean r0 = true;
    L6:
        zzfyg.zzk(r0, "no calls to next() since the last call to remove()");
        Collection r1 = (Collection) this.zza.getValue();
        this.zzb.remove();
        zzfzv r2 = this.zzc.zza;
        zzfzv.zzn(r2, zzfzv.zzd(r2) - r1.size());
        r1.clear();
        this.zza = null;
        return;
    L5:
        r0 = false;
        goto L6
    }
}
