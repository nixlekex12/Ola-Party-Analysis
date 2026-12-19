package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzhci implements Iterator {
    private final Iterator zza;

    public zzhci(Iterator r1) {
        this.zza = r1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry r0 = (Map.Entry) this.zza.next();
        if ((r0.getValue() instanceof zzhcj) == true) goto L5;
        return r0;
    L5:
        return new zzhch(r0, null);
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.zza.remove();
    }
}
