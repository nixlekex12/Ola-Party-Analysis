package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
final class zzaba implements zzacm, zzaas {
    final /* synthetic */ zzabc zza;
    private final Context zzb;
    private final int zzc;
    private final ArrayList zzd;
    private zzds zze;

    @Nullable
    private zzan zzf;
    private long zzg;
    private boolean zzh;
    private long zzi;
    private boolean zzj;
    private long zzk;
    private zzack zzl;
    private Executor zzm;

    public zzaba(zzabc r1, Context r2) {
        this.zza = r1;
        this.zzb = r2;
        boolean r3 = zzgd.zzL(r2);
        int r4 = 1;
        if (true == r3) goto L5;
        r4 = 5;
    L5:
        this.zzc = r4;
        this.zzd = new ArrayList();
        this.zzi = -9223372036854775807L;
        this.zzl = zzack.zzb;
        this.zzm = zzabc.zze();
    }

    private final void zzm() {
        if (this.zzf != null) goto L5;
        return;
    L5:
        new ArrayList().addAll(this.zzd);
        zzan r0 = this.zzf;
        r0.getClass();
        zzeq.zzb(null);
        int r2 = r0.zzt;
        int r3 = r0.zzs;
        zzao r5 = new zzao(zzabc.zza(r0.zzz), r3, r2);
        r5.zza(r0.zzw);
        r5.zzb();
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzaas
    public final void zza(zzabc r3) {
        final zzack r4 = this.zzl;
        this.zzm.execute(new zzaaz(this, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzaas
    public final void zzb(zzabc r3) {
        final zzack r4 = this.zzl;
        this.zzm.execute(new zzaay(this, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzaas
    public final void zzc(zzabc r3, final zzdv r4) {
        final zzack r5 = this.zzl;
        this.zzm.execute(new zzaax(this, r5, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final long zzd(long r3, boolean r5) {
        zzeq.zzf(false);
        long r4 = this.zzk;
        if (r4 != (-9223372036854775807L)) goto L5;
    L8:
        zzeq.zzb(null);
        throw null;
    L5:
        if (zzabc.zzt(this.zza, r4) == true) goto L7;
        return -9223372036854775807L;
    L7:
        zzm();
        this.zzk = -9223372036854775807L;
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final void zze() {
        this.zzj = false;
        this.zzi = -9223372036854775807L;
        zzabc.zzg(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final void zzf(zzan r2, zzer r3) throws zzacl {
        this.zze = zzabc.zzb(this.zza, r2, r3);
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final void zzg(int r6, zzan r7) {
        boolean r8 = false;
        zzeq.zzf(false);
        int r0 = zzgd.zza;
        this.zzf = r7;
        if (this.zzj == true) goto L7;
        zzm();
        this.zzj = true;
        this.zzk = -9223372036854775807L;
        return;
    L7:
        if (this.zzi == (-9223372036854775807L)) goto L9;
        r8 = true;
    L9:
        zzeq.zzf(r8);
        this.zzk = this.zzi;
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final void zzh(long r2, long r4) throws zzacl {
        zzeq.zzf(false);
        this.zza.zzo(r2, r4);     // Catch: zzjh -> L5
        return;
    L5:
        e = move-exception;
        zzan r5 = this.zzf;
        if (r5 != null) goto L10;
        r5 = new zzal().zzad();
    L10:
        throw new zzacl(e, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final void zzi(zzack r1, Executor r2) {
        this.zzl = r1;
        this.zzm = r2;
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final void zzj(long r4) {
        if (this.zzg == r4) goto L5;
        boolean r0 = true;
    L6:
        this.zzh = r0;
        this.zzg = r4;
        return;
    L5:
        r0 = false;
        goto L6
    }

    public final void zzk(List r2) {
        this.zzd.clear();
        this.zzd.addAll(r2);
        zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzacm
    public final boolean zzl() {
        return zzgd.zzL(this.zzb);
    }
}
