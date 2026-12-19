package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
final class zzgcc extends zzgcg {
    final /* synthetic */ Comparator zza;

    zzgcc(Comparator r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgcg
    final Map zza() {
        return new TreeMap(this.zza);
    }
}
