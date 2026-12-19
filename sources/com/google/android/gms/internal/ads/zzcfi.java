package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcfi implements Iterable {
    private final List zza;

    public zzcfi() {
        this.zza = new ArrayList();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.zza.iterator();
    }

    @Nullable
    final zzcfh zza(zzcee r4) {
        Iterator r0 = iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        zzcfh r1 = (zzcfh) r0.next();
        if (r1.zza != r4) goto L4;
        return r1;
    L8:
        return null;
    }

    public final void zzb(zzcfh r2) {
        this.zza.add(r2);
    }

    public final void zzc(zzcfh r2) {
        this.zza.remove(r2);
    }

    public final boolean zzd(zzcee r5) {
        ArrayList r0 = new ArrayList();
        Iterator r1 = iterator();
    L4:
        if (r1.hasNext() == false) goto L9;
        zzcfh r2 = (zzcfh) r1.next();
        if (r2.zza != r5) goto L4;
        r0.add(r2);
        goto L4
    L9:
        if (r0.isEmpty() == false) goto L12;
        return false;
    L12:
        Iterator r6 = r0.iterator();
    L14:
        if (r6.hasNext() == false) goto L16;
        ((zzcfh) r6.next()).zzb.zzf();
        goto L14
    L16:
        return true;
    }
}
