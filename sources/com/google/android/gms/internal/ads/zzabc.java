package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public final class zzabc implements zzacn, zzdt, zzabv {
    private static final Executor zza = null;
    private final Context zzb;
    private final zzaba zzc;
    private final zzcu zzd;
    private final CopyOnWriteArraySet zze;
    private zzer zzf;
    private zzabq zzg;
    private zzabw zzh;
    private zzan zzi;
    private zzabn zzj;
    private zzfb zzk;
    private zzcv zzl;

    @Nullable
    private Pair zzm;
    private int zzn;
    private int zzo;
    private float zzp;

    static {
        zza = new zzaao();
    }

    /* synthetic */ zzabc(zzaar r2, zzabb r3) {
        Context r4 = zzaar.zza(r2);
        this.zzb = r4;
        zzaba r0 = new zzaba(this, r4);
        this.zzc = r0;
        zzcu r5 = zzaar.zzb(r2);
        zzeq.zzb(r5);
        this.zzd = r5;
        CopyOnWriteArraySet r6 = new CopyOnWriteArraySet();
        this.zze = r6;
        this.zzo = 0;
        this.zzp = 1.0f;
        r6.add(r0);
    }

    static /* bridge */ /* synthetic */ zzt zza(zzt r0) {
        return zzu(r0);
    }

    static /* bridge */ /* synthetic */ zzds zzb(zzabc r11, zzan r12, zzer r13) {
        boolean r1 = true;
        if (r11.zzo != 0) goto L5;
        boolean r0 = true;
    L6:
        zzeq.zzf(r0);
        if (r11.zzh != null) goto L9;
    L11:
        r1 = false;
    L12:
        zzeq.zzf(r1);
        r11.zzf = r13;
        Looper r2 = Looper.myLooper();
        zzeq.zzb(r2);
        r11.zzk = r13.zzb(r2, null);
        zzt r14 = zzu(r12.zzz);
        if (r14.zzf == 7) goto L15;
    L17:
        zzt r4 = r14;
        zzcu r3 = r11.zzd;     // Catch: zzdq -> L22
        Context r5 = r11.zzb;     // Catch: zzdq -> L22
        zzw r6 = zzw.zza;     // Catch: zzdq -> L22
        final zzfb r15 = r11.zzk;     // Catch: zzdq -> L22
        Objects.requireNonNull(r15);     // Catch: zzdq -> L22
        r11.zzl = r3.zza(r5, r4, r6, r11, new zzaap(r15), zzgbc.zzm(), 0);     // Catch: zzdq -> L22
        Pair r16 = r11.zzm;     // Catch: zzdq -> L22
        if (r16 == null) goto L27;
        Surface r17 = (Surface) r16.first;     // Catch: zzdq -> L22
        zzfv r18 = (zzfv) r16.second;     // Catch: zzdq -> L22
        r18.zzb();     // Catch: zzdq -> L22
        r18.zza();     // Catch: zzdq -> L22
        throw null;     // Catch: zzdq -> L22
    L27:
        throw null;     // Catch: zzdq -> L22
    L22:
        e = move-exception;
        throw new zzacl(e, r12);
    L15:
        if (zzgd.zza >= 34) goto L17;
        zzr r19 = r14.zzc();
        r19.zzd(6);
        r14 = r19.zzg();
        goto L17
    L9:
        if (r11.zzg == null) goto L11;
    L5:
        r0 = false;
        goto L6
    }

    static /* bridge */ /* synthetic */ Executor zze() {
        return zza;
    }

    public static /* synthetic */ void zzf(zzabc r1) {
        int r0 = r1.zzn - 1;
        r1.zzn = r0;
        if (r0 <= 0) goto L5;
        return;
    L5:
        if (r0 < 0) goto L9;
        zzabw r2 = r1.zzh;
        zzeq.zzb(r2);
        r2.zza();
        return;
    L9:
        throw new IllegalStateException(String.valueOf(r0));
    }

    static /* bridge */ /* synthetic */ void zzg(final zzabc r2) {
        if (r2.zzv() == true) goto L5;
        return;
    L5:
        r2.zzn++;
        zzabw r0 = r2.zzh;
        zzeq.zzb(r0);
        r0.zza();
        zzfb r1 = r2.zzk;
        zzeq.zzb(r1);
        r1.zzh(new zzaaq(r2));
    }

    static /* bridge */ /* synthetic */ void zzh(zzabc r0, long r1, long r3) {
        zzabw r2 = r0.zzh;
        zzeq.zzb(r2);
        r2.zzb(r1, r3);
    }

    static /* bridge */ /* synthetic */ void zzi(zzabc r0, float r1) {
        r0.zzp = r1;
        zzabw r2 = r0.zzh;
        if (r2 == null) goto L6;
        r2.zzd(r1);
        return;
    }

    static /* synthetic */ void zzj(zzabc r0, zzabn r1) {
        r0.zzj = r1;
    }

    static /* bridge */ /* synthetic */ boolean zzt(zzabc r1, long r2) {
        if (r1.zzn != 0) goto L8;
        zzabw r3 = r1.zzh;
        zzeq.zzb(r3);
        if (r3.zze(r2) == false) goto L10;
        return true;
    L10:
        return false;
    L8:
        return false;
    }

    private static zzt zzu(@Nullable zzt r1) {
        if (r1 == null) goto L8;
        if (r1.zzf() == false) goto L8;
        return r1;
    L8:
        return zzt.zza;
    }

    private final boolean zzv() {
        if (this.zzo != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzacn
    @Nullable
    public final zzabq zzc() {
        return this.zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzacn
    public final zzacm zzd() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzacn
    public final void zzk() {
        zzfv r0 = zzfv.zza;
        r0.zzb();
        r0.zza();
        this.zzm = null;
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final void zzl() {
        Iterator r0 = this.zze.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((zzaas) r0.next()).zzb(this);
        goto L4
    L6:
        zzeq.zzb(null);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final void zzm(zzdv r3) {
        zzal r0 = new zzal();
        r0.zzac(r3.zzc);
        r0.zzI(r3.zzd);
        r0.zzX("video/raw");
        this.zzi = r0.zzad();
        Iterator r1 = this.zze.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((zzaas) r1.next()).zzc(this, r3);
        goto L4
    }

    @Override // com.google.android.gms.internal.ads.zzacn
    public final void zzn() {
        if (this.zzo != 2) goto L5;
        return;
    L5:
        zzfb r0 = this.zzk;
        if (r0 == null) goto L8;
        r0.zze(null);
    L8:
        this.zzm = null;
        this.zzo = 2;
    }

    public final void zzo(long r2, long r4) throws zzjh {
        if (this.zzn != 0) goto L6;
        zzabw r0 = this.zzh;
        zzeq.zzb(r0);
        r0.zzc(r2, r4);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzabv
    public final void zzp(long r8, long r10, long r12, boolean r14) {
        if (r14 == false) goto L10;
        if (this.zzm == null) goto L10;
        Iterator r9 = this.zze.iterator();
    L7:
        if (r9.hasNext() == false) goto L10;
        ((zzaas) r9.next()).zza(this);
    L10:
        if (this.zzj == null) goto L15;
        zzan r11 = this.zzi;
        if (r11 != null) goto L14;
        r11 = new zzal().zzad();
    L14:
        zzan r5 = r11;
        zzeq.zzb(this.zzf);
        this.zzj.zza(r10 - r12, System.nanoTime(), r5, null);
    L15:
        zzeq.zzb(null);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzacn
    public final void zzq(Surface r2, zzfv r3) {
        Pair r0 = this.zzm;
        if (r0 != null) goto L5;
    L9:
        this.zzm = Pair.create(r2, r3);
        r3.zzb();
        r3.zza();
        return;
    L5:
        if (((Surface) r0.first).equals(r2) == false) goto L9;
        if (((zzfv) this.zzm.second).equals(r3) == false) goto L9;
    }

    @Override // com.google.android.gms.internal.ads.zzacn
    public final void zzr(List r2) {
        this.zzc.zzk(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzacn
    public final void zzs(zzabq r2) {
        zzeq.zzf(!zzv());
        this.zzg = r2;
        zzabw r0 = new zzabw(this, r2);
        this.zzh = r0;
        r0.zzd(this.zzp);
    }
}
