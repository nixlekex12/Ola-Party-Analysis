package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzfzh implements Iterator {
    final Iterator zza;

    @CheckForNull
    Collection zzb;
    final /* synthetic */ zzfzi zzc;

    zzfzh(zzfzi r1) {
        this.zzc = r1;
        this.zza = r1.zza.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry r0 = (Map.Entry) this.zza.next();
        this.zzb = (Collection) r0.getValue();
        return this.zzc.zza(r0);
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.zzb == null) goto L5;
        boolean r0 = true;
    L6:
        zzfyg.zzk(r0, "no calls to next() since the last call to remove()");
        this.zza.remove();
        zzfzv r1 = this.zzc.zzb;
        zzfzv.zzn(r1, zzfzv.zzd(r1) - this.zzb.size());
        this.zzb.clear();
        this.zzb = null;
        return;
    L5:
        r0 = false;
        goto L6
    }
}
