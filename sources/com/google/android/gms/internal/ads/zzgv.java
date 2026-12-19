package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzgv implements zzhb {
    private final boolean zza;
    private final ArrayList zzb;
    private int zzc;

    @Nullable
    private zzhh zzd;

    protected zzgv(boolean r2) {
        this.zza = r2;
        this.zzb = new ArrayList(1);
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public /* synthetic */ Map zze() {
        return Collections.emptyMap();
    }

    @Override // com.google.android.gms.internal.ads.zzhb
    public final void zzf(zzie r2) {
        r2.getClass();
        if (this.zzb.contains(r2) == true) goto L6;
        this.zzb.add(r2);
        this.zzc++;
        return;
    }

    protected final void zzg(int r5) {
        zzhh r0 = this.zzd;
        int r1 = zzgd.zza;
        int r2 = 0;
    L4:
        if (r2 >= this.zzc) goto L6;
        ((zzie) this.zzb.get(r2)).zza(this, r0, this.zza, r5);
        r2 = r2 + 1;
        goto L4
    }

    protected final void zzh() {
        zzhh r0 = this.zzd;
        int r1 = zzgd.zza;
        int r2 = 0;
    L4:
        if (r2 >= this.zzc) goto L6;
        ((zzie) this.zzb.get(r2)).zzb(this, r0, this.zza);
        r2 = r2 + 1;
        goto L4
    L6:
        this.zzd = null;
    }

    protected final void zzi(zzhh r4) {
        int r0 = 0;
    L4:
        if (r0 >= this.zzc) goto L6;
        ((zzie) this.zzb.get(r0)).zzc(this, r4, this.zza);
        r0 = r0 + 1;
        goto L4
    }

    protected final void zzj(zzhh r4) {
        this.zzd = r4;
        int r0 = 0;
    L4:
        if (r0 >= this.zzc) goto L6;
        ((zzie) this.zzb.get(r0)).zzd(this, r4, this.zza);
        r0 = r0 + 1;
        goto L4
    }
}
