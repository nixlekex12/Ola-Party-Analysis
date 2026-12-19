package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzmb implements zzvy, zzsp {
    final /* synthetic */ zzmf zza;
    private final zzmd zzb;

    public zzmb(zzmf r1, zzmd r2) {
        this.zza = r1;
        this.zzb = r2;
    }

    @Nullable
    private final Pair zzf(int r8, @Nullable zzvo r9) {
        zzvo r10 = null;
        if (r9 == null) goto L16;
        zzmd r0 = this.zzb;
        int r1 = 0;
    L6:
        if (r1 >= r0.zzc.size()) goto L11;
        if (((zzvo) r0.zzc.get(r1)).zzd == r9.zzd) goto L9;
        r1 = r1 + 1;
        goto L6
    L9:
        zzvo r11 = r9.zza(Pair.create(r0.zzb, r9.zza));
    L12:
        if (r11 != null) goto L14;
        return null;
    L14:
        r10 = r11;
        goto L16
    L11:
        r11 = null;
    L16:
        return Pair.create(Integer.valueOf(this.zzb.zzd), r10);
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzae(int r2, @Nullable zzvo r3, final zzvk r4) {
        final Pair r5 = zzf(0, r3);
        if (r5 == null) goto L6;
        zzmf.zzd(this.zza).zzh(new zzlz(this, r5, r4));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzaf(int r2, @Nullable zzvo r3, final zzvf r4, final zzvk r5) {
        final Pair r6 = zzf(0, r3);
        if (r6 == null) goto L6;
        zzmf.zzd(this.zza).zzh(new zzlx(this, r6, r4, r5));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzag(int r2, @Nullable zzvo r3, final zzvf r4, final zzvk r5) {
        final Pair r6 = zzf(0, r3);
        if (r6 == null) goto L6;
        zzmf.zzd(this.zza).zzh(new zzma(this, r6, r4, r5));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzah(int r8, @Nullable zzvo r9, final zzvf r10, final zzvk r11, final IOException r12, final boolean r13) {
        final Pair r2 = zzf(0, r9);
        if (r2 == null) goto L6;
        zzmf.zzd(this.zza).zzh(new zzlw(this, r2, r10, r11, r12, r13));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzai(int r2, @Nullable zzvo r3, final zzvf r4, final zzvk r5) {
        final Pair r6 = zzf(0, r3);
        if (r6 == null) goto L6;
        zzmf.zzd(this.zza).zzh(new zzly(this, r6, r4, r5));
        return;
    }
}
