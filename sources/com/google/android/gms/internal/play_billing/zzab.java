package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzab extends zzu {
    final /* synthetic */ zzac zza;

    zzab(zzac r1) {
        this.zza = r1;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int r3) {
        zzm.zza(r3, zzac.zzi(this.zza), "index");
        zzac r0 = this.zza;
        int r4 = r3 + r3;
        Object r1 = zzac.zzj(r0)[r4];
        r1.getClass();
        Object r5 = zzac.zzj(r0)[r4 + 1];
        r5.getClass();
        return new AbstractMap.SimpleImmutableEntry(r1, r5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return zzac.zzi(this.zza);
    }

    @Override // com.google.android.gms.internal.play_billing.zzr
    public final boolean zzf() {
        return true;
    }
}
