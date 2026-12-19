package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzgfd extends zzges {

    @CheckForNull
    private List zza;

    zzgfd(zzgax r3, boolean r4) {
        super(r3, r4, true);
        if (r3.isEmpty() == false) goto L5;
        List r5 = Collections.emptyList();
    L6:
        int r0 = 0;
    L8:
        if (r0 >= r3.size()) goto L10;
        r5.add(null);
        r0 = r0 + 1;
        goto L8
    L10:
        this.zza = r5;
        return;
    L5:
        r5 = zzgbs.zza(r3.size());
        goto L6
    }

    abstract Object zzG(List r1);

    @Override // com.google.android.gms.internal.ads.zzges
    final void zzf(int r3, Object r4) {
        List r0 = this.zza;
        if (r0 == null) goto L6;
        r0.set(r3, new zzgfc(r4));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzges
    final void zzu() {
        List r0 = this.zza;
        if (r0 == null) goto L6;
        zzc(zzG(r0));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzges
    final void zzy(int r1) {
        super.zzy(r1);
        this.zza = null;
    }
}
