package com.google.android.gms.internal.ads;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class zzhch implements Map.Entry {
    private final Map.Entry zza;

    /* synthetic */ zzhch(Map.Entry r1, zzhcg r2) {
        this.zza = r1;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((zzhcj) this.zza.getValue()) != null) goto L5;
        return null;
    L5:
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object r2) {
        if ((r2 instanceof zzhde) == false) goto L7;
        return ((zzhcj) this.zza.getValue()).zzc((zzhde) r2);
    L7:
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    public final zzhcj zza() {
        return (zzhcj) this.zza.getValue();
    }
}
