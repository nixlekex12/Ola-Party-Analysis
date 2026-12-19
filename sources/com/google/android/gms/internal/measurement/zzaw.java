package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzaw {
    final List zza;

    protected zzaw() {
        this.zza = new ArrayList();
    }

    public abstract zzap zza(String r1, zzg r2, List r3);

    final zzap zzb(String r3) {
        if (this.zza.contains(zzh.zze(r3)) == false) goto L7;
        throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(r3)));
    L7:
        throw new IllegalArgumentException("Command not supported");
    }
}
