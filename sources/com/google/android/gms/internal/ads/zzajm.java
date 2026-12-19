package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzajm extends zzajo {
    public final long zza;
    public final List zzb;
    public final List zzc;

    public zzajm(int r1, long r2) {
        super(r1);
        this.zza = r2;
        this.zzb = new ArrayList();
        this.zzc = new ArrayList();
    }

    @Override // com.google.android.gms.internal.ads.zzajo
    public final String toString() {
        List r0 = this.zzb;
        return zzajo.zzf(this.zzd) + " leaves: " + Arrays.toString(r0.toArray()) + " containers: " + Arrays.toString(this.zzc.toArray());
    }

    @Nullable
    public final zzajm zza(int r5) {
        int r0 = this.zzc.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        zzajm r2 = (zzajm) this.zzc.get(r1);
        if (r2.zzd == r5) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L8:
        return null;
    }

    @Nullable
    public final zzajn zzb(int r5) {
        int r0 = this.zzb.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        zzajn r2 = (zzajn) this.zzb.get(r1);
        if (r2.zzd == r5) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return r2;
    L8:
        return null;
    }

    public final void zzc(zzajm r2) {
        this.zzc.add(r2);
    }

    public final void zzd(zzajn r2) {
        this.zzb.add(r2);
    }
}
