package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
final class zzhn extends zzgas {
    private final Map zza;

    public zzhn(Map r1) {
        this.zza = r1;
    }

    @Override // com.google.android.gms.internal.ads.zzgas, java.util.Map
    public final boolean containsKey(@Nullable Object r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (super.containsKey(r1) == false) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgas, java.util.Map
    public final boolean containsValue(@Nullable Object r1) {
        return super.zzd(r1);
    }

    @Override // com.google.android.gms.internal.ads.zzgas, java.util.Map
    public final Set entrySet() {
        return zzgde.zzc(this.zza.entrySet(), new zzhl());
    }

    @Override // com.google.android.gms.internal.ads.zzgas, java.util.Map
    public final boolean equals(@Nullable Object r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        if (super.zze(r1) == false) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgas, java.util.Map
    @Nullable
    public final /* synthetic */ Object get(@Nullable Object r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return (List) this.zza.get(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzgas, java.util.Map
    public final int hashCode() {
        return super.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzgas, java.util.Map
    public final boolean isEmpty() {
        if (this.zza.isEmpty() == false) goto L5;
    L10:
        return true;
    L5:
        if (super.size() == 1) goto L7;
        return false;
    L7:
        if (super.containsKey(null) == true) goto L10;
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzgas, java.util.Map
    public final Set keySet() {
        return zzgde.zzc(this.zza.keySet(), new zzhm());
    }

    @Override // com.google.android.gms.internal.ads.zzgas, java.util.Map
    public final int size() {
        return super.size() - (super.containsKey(null) ? 1 : 0);
    }

    @Override // com.google.android.gms.internal.ads.zzgas, com.google.android.gms.internal.ads.zzgat
    protected final /* synthetic */ Object zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgas
    protected final Map zzb() {
        return this.zza;
    }
}
