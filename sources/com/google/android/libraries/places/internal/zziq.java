package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
final class zziq extends zzit {
    final /* synthetic */ zzit zza;

    zziq(zzit r1, zzit r2) {
        this.zza = r1;
        super(r2, null);
    }

    @Override // com.google.android.libraries.places.internal.zzit
    public final Appendable zza(Appendable r3, Iterator r4) throws IOException {
        zziy.zzc(r4, "parts");
    L4:
        if (r4.hasNext() == false) goto L10;
        Object r0 = r4.next();
        if (r0 == null) goto L4;
        r3.append(zzit.zzf(r0));
    L10:
        if (r4.hasNext() == false) goto L14;
        Object r1 = r4.next();
        if (r1 == null) goto L10;
        r3.append(zzit.zzd(this.zza));
        r3.append(zzit.zzf(r1));
        goto L10
    L14:
        return r3;
    }
}
