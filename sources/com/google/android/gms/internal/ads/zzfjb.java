package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes3.dex */
final class zzfjb {
    private final LinkedList zza;
    private final int zzb;
    private final int zzc;
    private final zzfka zzd;

    public zzfjb(int r2, int r3) {
        this.zza = new LinkedList();
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = new zzfka();
    }

    private final void zzi() {
    L3:
        if (this.zza.isEmpty() == true) goto L7;
        if ((com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis() - ((zzfjl) this.zza.getFirst()).zzd) < this.zzc) goto L10;
        this.zzd.zzg();
        this.zza.remove();
        goto L3
    L10:
        return;
    }

    public final int zza() {
        return this.zzd.zza();
    }

    public final int zzb() {
        zzi();
        return this.zza.size();
    }

    public final long zzc() {
        return this.zzd.zzb();
    }

    public final long zzd() {
        return this.zzd.zzc();
    }

    @Nullable
    public final zzfjl zze() {
        this.zzd.zzf();
        zzi();
        if (this.zza.isEmpty() == false) goto L6;
        return null;
    L6:
        zzfjl r0 = (zzfjl) this.zza.remove();
        if (r0 == null) goto L9;
        this.zzd.zzh();
    L9:
        return r0;
    }

    public final zzfjz zzf() {
        return this.zzd.zzd();
    }

    public final String zzg() {
        return this.zzd.zze();
    }

    public final boolean zzh(zzfjl r3) {
        this.zzd.zzf();
        zzi();
        if (this.zza.size() != this.zzb) goto L6;
        return false;
    L6:
        this.zza.add(r3);
        return true;
    }
}
