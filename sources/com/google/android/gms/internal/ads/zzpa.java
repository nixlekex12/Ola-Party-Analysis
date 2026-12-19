package com.google.android.gms.internal.ads;

import android.os.Looper;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes3.dex */
public final class zzpa implements zzmx {
    private final zzer zza;
    private final zzcz zzb;
    private final zzdb zzc;
    private final zzoz zzd;
    private final SparseArray zze;
    private zzfh zzf;
    private zzct zzg;
    private zzfb zzh;
    private boolean zzi;

    public zzpa(zzer r4) {
        r4.getClass();
        this.zza = r4;
        this.zzf = new zzfh(zzgd.zzy(), r4, new zzob());
        zzcz r5 = new zzcz();
        this.zzb = r5;
        this.zzc = new zzdb();
        this.zzd = new zzoz(r5);
        this.zze = new SparseArray();
    }

    public static /* synthetic */ void zzV(zzpa r3) {
        final zzmy r0 = r3.zzT();
        r3.zzY(r0, 1028, new zznc(r0));
        r3.zzf.zze();
    }

    private final zzmy zzZ(@Nullable zzvo r4) {
        this.zzg.getClass();
        if (r4 != null) goto L5;
        zzdc r1 = null;
    L6:
        if (r4 == null) goto L11;
        if (r1 == null) goto L11;
        return zzU(r1, r1.zzn(r4.zza, this.zzb).zzd, r4);
    L11:
        int r5 = this.zzg.zzd();
        zzdc r2 = this.zzg.zzn();
        if (r5 < r2.zzc()) goto L15;
        r2 = zzdc.zza;
    L15:
        return zzU(r2, r5, null);
    L5:
        r1 = this.zzd.zza(r4);
        goto L6
    }

    private final zzmy zzaa(int r2, @Nullable zzvo r3) {
        zzct r0 = this.zzg;
        r0.getClass();
        if (r3 != null) goto L5;
        zzdc r4 = r0.zzn();
        if (r2 < r4.zzc()) goto L13;
        r4 = zzdc.zza;
    L13:
        return zzU(r4, r2, null);
    L5:
        if (this.zzd.zza(r3) == null) goto L8;
        return zzZ(r3);
    L8:
        return zzU(zzdc.zza, r2, r3);
    }

    private final zzmy zzab() {
        return zzZ(this.zzd.zzd());
    }

    private final zzmy zzac() {
        return zzZ(this.zzd.zze());
    }

    private final zzmy zzad(@Nullable zzcj r2) {
        if ((r2 instanceof zzjh) == false) goto L9;
        zzvo r3 = ((zzjh) r2).zzj;
        if (r3 == null) goto L9;
        return zzZ(r3);
    L9:
        return zzT();
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzA(final zzan r3, @Nullable final zziy r4) {
        final zzmy r0 = zzac();
        zzY(r0, 1009, new zzoo(r0, r3, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzB(final long r3) {
        final zzmy r0 = zzac();
        zzY(r0, 1010, new zzns(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzC(final Exception r3) {
        final zzmy r0 = zzac();
        zzY(r0, 1014, new zzow(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzD(final zzqp r3) {
        final zzmy r0 = zzac();
        zzY(r0, 1031, new zzol(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzE(final zzqp r3) {
        final zzmy r0 = zzac();
        zzY(r0, 1032, new zzov(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzF(final int r10, final long r11, final long r13) {
        final zzmy r7 = zzac();
        zzY(r7, 1011, new zzno(r7, r10, r11, r13));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzG(final int r3, final long r4) {
        final zzmy r0 = zzab();
        zzY(r0, 1018, new zzny(r0, r3, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzH(final Object r3, final long r4) {
        final zzmy r0 = zzac();
        zzY(r0, 26, new zzos(r0, r3, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzI(final Exception r3) {
        final zzmy r0 = zzac();
        zzY(r0, 1030, new zznn(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzJ(final String r10, final long r11, final long r13) {
        final zzmy r7 = zzac();
        zzY(r7, 1016, new zzou(r7, r10, r13, r11));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzK(final String r3) {
        final zzmy r0 = zzac();
        zzY(r0, 1019, new zznx(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzL(final zzix r3) {
        final zzmy r0 = zzab();
        zzY(r0, 1020, new zzok(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzM(final zzix r3) {
        final zzmy r0 = zzac();
        zzY(r0, 1015, new zzoq(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzN(final long r3, final int r5) {
        final zzmy r0 = zzab();
        zzY(r0, 1021, new zzoc(r0, r3, r5));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzO(final zzan r3, @Nullable final zziy r4) {
        final zzmy r0 = zzac();
        zzY(r0, 1017, new zzoj(r0, r3, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    @CallSuper
    public final void zzP() {
        zzfb r0 = this.zzh;
        zzeq.zzb(r0);
        r0.zzh(new zzor(this));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    @CallSuper
    public final void zzQ(zzna r2) {
        this.zzf.zzf(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    @CallSuper
    public final void zzR(final zzct r3, Looper r4) {
        boolean r1 = true;
        if (this.zzg != null) goto L5;
    L8:
        zzeq.zzf(r1);
        r3.getClass();
        this.zzg = r3;
        this.zzh = this.zza.zzb(r4, null);
        this.zzf = this.zzf.zza(r4, new zznq(this, r3));
        return;
    L5:
        if (zzoz.zzf(this.zzd).isEmpty() == true) goto L8;
        r1 = false;
        goto L8
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzS(List r3, @Nullable zzvo r4) {
        zzct r0 = this.zzg;
        r0.getClass();
        this.zzd.zzh(r3, r4, r0);
    }

    protected final zzmy zzT() {
        return zzZ(this.zzd.zzb());
    }

    @RequiresNonNull
    protected final zzmy zzU(zzdc r20, int r21, @Nullable zzvo r22) {
        boolean r2 = true;
        if (true != r20.zzo()) goto L5;
        zzvo r6 = null;
    L6:
        long r7 = this.zza.zza();
        if (r20.equals(this.zzg.zzn()) == true) goto L9;
    L11:
        r2 = false;
    L12:
        long r9 = 0;
        if (r6 != null) goto L15;
    L22:
        if (r2 == false) goto L25;
        r9 = this.zzg.zzj();
    L29:
        return new zzmy(r7, r20, r21, r6, r9, this.zzg.zzn(), this.zzg.zzd(), this.zzd.zzb(), this.zzg.zzk(), this.zzg.zzm());
    L25:
        if (r20.zzo() == true) goto L29;
        long r1 = r20.zze(r21, this.zzc, 0).zzn;
        r9 = zzgd.zzu(0);
        goto L29
    L15:
        if (r6.zzb() == false) goto L22;
        if (r2 == false) goto L29;
        if (this.zzg.zzb() != r6.zzb) goto L29;
        if (this.zzg.zzc() != r6.zzc) goto L29;
        r9 = this.zzg.zzk();
        goto L29
    L9:
        if (r21 != this.zzg.zzd()) goto L11;
    L5:
        r6 = r22;
        goto L6
    }

    final /* synthetic */ void zzW(zzct r3, zzna r4, zzah r5) {
        r4.zzi(r3, new zzmz(r5, this.zze));
    }

    @Override // com.google.android.gms.internal.ads.zzzt
    public final void zzX(final int r10, final long r11, final long r13) {
        final zzmy r0 = zzZ(this.zzd.zzc());
        zzY(r0, 1006, new zznl(r0, r10, r11, r13));
    }

    protected final void zzY(zzmy r2, int r3, zzfe r4) {
        this.zze.put(r3, r2);
        zzfh r5 = this.zzf;
        r5.zzd(r3, r4);
        r5.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zza(final zzcp r3) {
        final zzmy r0 = zzT();
        zzY(r0, 13, new zznh(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzae(int r1, @Nullable zzvo r2, final zzvk r3) {
        final zzmy r4 = zzaa(r1, r2);
        zzY(r4, 1004, new zzod(r4, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzaf(int r1, @Nullable zzvo r2, final zzvf r3, final zzvk r4) {
        final zzmy r5 = zzaa(r1, r2);
        zzY(r5, 1002, new zzoe(r5, r3, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzag(int r1, @Nullable zzvo r2, final zzvf r3, final zzvk r4) {
        final zzmy r5 = zzaa(r1, r2);
        zzY(r5, 1001, new zzoi(r5, r3, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzah(int r7, @Nullable zzvo r8, final zzvf r9, final zzvk r10, final IOException r11, final boolean r12) {
        final zzmy r13 = zzaa(r7, r8);
        zzY(r13, 1003, new zznp(r13, r9, r10, r11, r12));
    }

    @Override // com.google.android.gms.internal.ads.zzvy
    public final void zzai(int r1, @Nullable zzvo r2, final zzvf r3, final zzvk r4) {
        final zzmy r5 = zzaa(r1, r2);
        zzY(r5, 1000, new zzng(r5, r3, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzb(final boolean r3) {
        final zzmy r0 = zzT();
        zzY(r0, 3, new zzne(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzc(final boolean r3) {
        final zzmy r0 = zzT();
        zzY(r0, 7, new zznt(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzd(@Nullable final zzbu r3, final int r4) {
        final zzmy r0 = zzT();
        zzY(r0, 1, new zznj(r0, r3, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zze(final zzca r3) {
        final zzmy r0 = zzT();
        zzY(r0, 14, new zzox(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzf(final boolean r3, final int r4) {
        final zzmy r0 = zzT();
        zzY(r0, 5, new zzoa(r0, r3, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzg(final zzcl r3) {
        final zzmy r0 = zzT();
        zzY(r0, 12, new zznb(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzh(final int r3) {
        final zzmy r0 = zzT();
        zzY(r0, 4, new zzoh(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzi(final int r3) {
        final zzmy r0 = zzT();
        zzY(r0, 6, new zznw(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzj(final zzcj r3) {
        final zzmy r0 = zzad(r3);
        zzY(r0, 10, new zzof(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzk(@Nullable final zzcj r3) {
        final zzmy r0 = zzad(r3);
        zzY(r0, 10, new zznz(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzl(final boolean r3, final int r4) {
        final zzmy r0 = zzT();
        zzY(r0, -1, new zznr(r0, r3, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzm(final zzcs r4, final zzcs r5, final int r6) {
        if (r6 != 1) goto L5;
        this.zzi = false;
        r6 = 1;
    L5:
        zzoz r0 = this.zzd;
        zzct r1 = this.zzg;
        r1.getClass();
        r0.zzg(r1);
        final zzmy r2 = zzT();
        zzY(r2, 11, new zzop(r2, r6, r4, r5));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzn(final boolean r3) {
        final zzmy r0 = zzac();
        zzY(r0, 23, new zznk(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzo(final int r3, final int r4) {
        final zzmy r0 = zzac();
        zzY(r0, 24, new zzoy(r0, r3, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzp(zzdc r3, final int r4) {
        zzct r5 = this.zzg;
        r5.getClass();
        this.zzd.zzi(r5);
        final zzmy r6 = zzT();
        zzY(r6, 0, new zzni(r6, r4));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzq(final zzdp r3) {
        final zzmy r0 = zzT();
        zzY(r0, 2, new zznu(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzr(final zzdv r3) {
        final zzmy r0 = zzac();
        zzY(r0, 25, new zzom(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzcq
    public final void zzs(final float r3) {
        final zzmy r0 = zzac();
        zzY(r0, 22, new zznm(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    @CallSuper
    public final void zzt(zzna r2) {
        this.zzf.zzb(r2);
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzu() {
        if (this.zzi == true) goto L6;
        final zzmy r0 = zzT();
        this.zzi = true;
        zzY(r0, -1, new zzon(r0));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzv(final Exception r3) {
        final zzmy r0 = zzac();
        zzY(r0, 1029, new zzot(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzw(final String r10, final long r11, final long r13) {
        final zzmy r7 = zzac();
        zzY(r7, 1008, new zznv(r7, r10, r13, r11));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzx(final String r3) {
        final zzmy r0 = zzac();
        zzY(r0, 1012, new zznf(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzy(final zzix r3) {
        final zzmy r0 = zzab();
        zzY(r0, 1013, new zzog(r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzmx
    public final void zzz(final zzix r3) {
        final zzmy r0 = zzac();
        zzY(r0, 1007, new zznd(r0, r3));
    }
}
