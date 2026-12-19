package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class zzwf extends zzuw {
    private static final zzbu zza = null;
    private final zzvq[] zzb;
    private final zzdc[] zzc;
    private final ArrayList zzd;
    private final Map zze;
    private final zzgca zzf;
    private int zzg;
    private long[][] zzh;

    @Nullable
    private zzwe zzi;
    private final zzuz zzj;

    static {
        zzaw r0 = new zzaw();
        r0.zza("MergingMediaSource");
        zza = r0.zzc();
    }

    public zzwf(boolean r1, boolean r2, zzuz r3, zzvq... r4) {
        this.zzb = r4;
        this.zzj = r3;
        this.zzd = new ArrayList(Arrays.asList(r4));
        this.zzg = -1;
        this.zzc = new zzdc[r4.length];
        this.zzh = new long[0][];
        this.zze = new HashMap();
        this.zzf = zzgci.zzb(8).zzb(2).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    protected final /* bridge */ /* synthetic */ void zzA(Object r6, zzvq r7, zzdc r8) {
        if (this.zzi == null) goto L6;
        return;
    L6:
        if (this.zzg != (-1)) goto L8;
        int r0 = r8.zzb();
        this.zzg = r0;
    L14:
        if (this.zzh.length != 0) goto L16;
        this.zzh = (long[][]) Array.newInstance(Long.TYPE, new int[]{r0, this.zzc.length});
    L16:
        this.zzd.remove(r7);
        this.zzc[((Integer) r6).intValue()] = r8;
        if (this.zzd.isEmpty() == false) goto L20;
        zzo(this.zzc[0]);
        return;
    L20:
        return;
    L8:
        int r1 = r8.zzb();
        int r2 = this.zzg;
        if (r1 == r2) goto L12;
        this.zzi = new zzwe(0);
        return;
    L12:
        r0 = r2;
        goto L14
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final void zzG(zzvm r4) {
        zzwd r5 = (zzwd) r4;
        int r0 = 0;
    L3:
        zzvq[] r1 = this.zzb;
        if (r0 >= r1.length) goto L6;
        r1[r0].zzG(r5.zzn(r0));
        r0 = r0 + 1;
        goto L3
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final zzvm zzI(zzvo r10, zzzv r11, long r12) {
        zzdc[] r0 = this.zzc;
        int r1 = this.zzb.length;
        zzvm[] r2 = new zzvm[r1];
        int r3 = 0;
        int r4 = r0[0].zza(r10.zza);
    L3:
        if (r3 >= r1) goto L6;
        zzvo r5 = r10.zza(this.zzc[r3].zzf(r4));
        r2[r3] = this.zzb[r3].zzI(r5, r11, r12 - this.zzh[r4][r3]);
        r3 = r3 + 1;
        goto L3
    L6:
        return new zzwd(this.zzj, this.zzh[r4], r2);
    }

    @Override // com.google.android.gms.internal.ads.zzvq
    public final zzbu zzJ() {
        zzvq[] r0 = this.zzb;
        if (r0.length <= 0) goto L6;
        return r0[0].zzJ();
    L6:
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzuw, com.google.android.gms.internal.ads.zzuo
    protected final void zzn(@Nullable zzie r3) {
        super.zzn(r3);
        int r4 = 0;
    L3:
        zzvq[] r0 = this.zzb;
        if (r4 >= r0.length) goto L6;
        zzB(Integer.valueOf(r4), r0[r4]);
        r4 = r4 + 1;
        goto L3
    }

    @Override // com.google.android.gms.internal.ads.zzuw, com.google.android.gms.internal.ads.zzuo
    protected final void zzq() {
        super.zzq();
        Arrays.fill(this.zzc, null);
        this.zzg = -1;
        this.zzi = null;
        this.zzd.clear();
        Collections.addAll(this.zzd, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzuo, com.google.android.gms.internal.ads.zzvq
    public final void zzt(zzbu r3) {
        this.zzb[0].zzt(r3);
    }

    @Override // com.google.android.gms.internal.ads.zzuw
    @Nullable
    protected final /* bridge */ /* synthetic */ zzvo zzy(Object r1, zzvo r2) {
        if (((Integer) r1).intValue() != 0) goto L5;
        return r2;
    L5:
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzuw, com.google.android.gms.internal.ads.zzvq
    public final void zzz() throws IOException {
        zzwe r0 = this.zzi;
        if (r0 != null) goto L6;
        super.zzz();
        return;
    L6:
        throw r0;
    }
}
