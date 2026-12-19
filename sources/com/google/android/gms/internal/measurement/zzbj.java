package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzbj extends zzaw {
    public zzbj() {
    }

    @Override // com.google.android.gms.internal.measurement.zzaw
    public final zzap zza(String r5, zzg r6, List r7) {
        if (r5 == null) goto L15;
        if (r5.isEmpty() == true) goto L15;
        if (r6.zzh(r5) == false) goto L15;
        zzap r2 = r6.zzd(r5);
        if ((r2 instanceof zzai) == false) goto L13;
        return ((zzai) r2).zza(r6, r7);
    L13:
        throw new IllegalArgumentException(String.format("Function %s is not defined", new Object[]{r5}));
    L15:
        throw new IllegalArgumentException(String.format("Command not found: %s", new Object[]{r5}));
    }
}
