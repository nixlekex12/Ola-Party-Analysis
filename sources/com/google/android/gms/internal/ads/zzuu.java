package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzuu implements zzvy, zzsp {
    final /* synthetic */ zzuw zza;
    private final Object zzb;
    private zzvx zzc;
    private zzso zzd;

    public zzuu(zzuw r3, Object r4) {
        this.zza = r3;
        this.zzc = r3.zze(null);
        this.zzd = r3.zzc(null);
        this.zzb = r4;
    }

    private final zzvk zzf(zzvk r13, @Nullable zzvo r14) {
        zzuw r0 = this.zza;
        Object r1 = this.zzb;
        long r8 = r13.zzc;
        r0.zzx(r1, r8, r14);
        zzuw r2 = this.zza;
        Object r3 = this.zzb;
        long r10 = r13.zzd;
        r2.zzx(r3, r10, r14);
        if (r8 != r13.zzc) goto L8;
        if (r10 != r13.zzd) goto L8;
        return r13;
    L8:
        return new zzvk(1, r13.zza, r13.zzb, 0, null, r8, r10);
    }

    private final boolean zzg(int r3, @Nullable zzvo r4) {
        if (r4 == null) goto L8;
        zzvo r5 = this.zza.zzy(this.zzb, r4);
        if (r5 != null) goto L9;
        return false;
    L9:
        this.zza.zzw(this.zzb, 0);
        zzvx r0 = this.zzc;
        int r1 = r0.zza;
        if (zzgd.zzG(r0.zzb, r5) == true) goto L12;
        this.zzc = this.zza.zzf(0, r5);
    L12:
        zzso r2 = this.zzd;
        int r6 = r2.zza;
        if (zzgd.zzG(r2.zzb, r5) == true) goto L17;
        this.zzd = this.zza.zzd(0, r5);
        return true;
    L17:
        return true;
    L8:
        r5 = null;
        goto L9
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzae(int r1, @Nullable zzvo r2, zzvk r3) {
        if (zzg(0, r2) == false) goto L6;
        this.zzc.zzc(zzf(r3, r2));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzaf(int r1, @Nullable zzvo r2, zzvf r3, zzvk r4) {
        if (zzg(0, r2) == false) goto L6;
        this.zzc.zzd(r3, zzf(r4, r2));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzag(int r1, @Nullable zzvo r2, zzvf r3, zzvk r4) {
        if (zzg(0, r2) == false) goto L6;
        this.zzc.zze(r3, zzf(r4, r2));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzah(int r1, @Nullable zzvo r2, zzvf r3, zzvk r4, IOException r5, boolean r6) {
        if (zzg(0, r2) == false) goto L6;
        this.zzc.zzf(r3, zzf(r4, r2), r5, r6);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzai(int r1, @Nullable zzvo r2, zzvf r3, zzvk r4) {
        if (zzg(0, r2) == false) goto L6;
        this.zzc.zzg(r3, zzf(r4, r2));
        return;
    }
}
