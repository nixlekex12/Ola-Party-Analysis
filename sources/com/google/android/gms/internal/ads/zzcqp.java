package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcqp implements zzczl, zzdaz, zzdaf, com.google.android.gms.ads.internal.client.zza, zzdab, zzdgz {
    private final Context zza;
    private final Executor zzb;
    private final Executor zzc;
    private final ScheduledExecutorService zzd;
    private final zzfhf zze;
    private final zzfgt zzf;
    private final zzfoa zzg;
    private final zzfia zzh;
    private final zzaxd zzi;
    private final zzbfs zzj;
    private final zzfmn zzk;
    private final WeakReference zzl;
    private final WeakReference zzm;

    @Nullable
    private final zzcyn zzn;
    private boolean zzo;
    private final AtomicBoolean zzp;
    private final zzbfu zzq;

    zzcqp(Context r4, Executor r5, Executor r6, ScheduledExecutorService r7, zzfhf r8, zzfgt r9, zzfoa r10, zzfia r11, @Nullable View r12, @Nullable zzchd r13, zzaxd r14, zzbfs r15, zzbfu r16, zzfmn r17, @Nullable zzcyn r18) {
        this.zzp = new AtomicBoolean();
        this.zza = r4;
        this.zzb = r5;
        this.zzc = r6;
        this.zzd = r7;
        this.zze = r8;
        this.zzf = r9;
        this.zzg = r10;
        this.zzh = r11;
        this.zzi = r14;
        this.zzl = new WeakReference(r12);
        this.zzm = new WeakReference(r13);
        this.zzj = r15;
        this.zzq = r16;
        this.zzk = r17;
        this.zzn = r18;
    }

    static /* bridge */ /* synthetic */ Context zzg(zzcqp r0) {
        return r0.zza;
    }

    static /* bridge */ /* synthetic */ zzfgt zzh(zzcqp r0) {
        return r0.zzf;
    }

    static /* bridge */ /* synthetic */ zzfhf zzi(zzcqp r0) {
        return r0.zze;
    }

    static /* bridge */ /* synthetic */ zzfia zzj(zzcqp r0) {
        return r0.zzh;
    }

    static /* bridge */ /* synthetic */ zzfoa zzk(zzcqp r0) {
        return r0.zzg;
    }

    static /* bridge */ /* synthetic */ List zzl(zzcqp r0) {
        return r0.zzu();
    }

    public static /* synthetic */ void zzm(zzcqp r0) {
        r0.zzv();
    }

    private final List zzu() {
        zzbeg r0 = zzbep.zzls;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L15;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzB(this.zza) == false) goto L15;
        com.google.android.gms.ads.internal.zzu.zzp();
        Integer r1 = com.google.android.gms.ads.internal.util.zzt.zzs(this.zza);
        if (r1 == null) goto L15;
        Integer r2 = Integer.valueOf(Math.min(r1.intValue(), 20));
        ArrayList r3 = new ArrayList();
        Iterator r4 = this.zzf.zzd.iterator();
    L11:
        if (r4.hasNext() == false) goto L13;
        r3.add(Uri.parse((String) r4.next()).buildUpon().appendQueryParameter("dspct", Integer.toString(r2.intValue())).toString());
        goto L11
    L13:
        return r3;
    L15:
        return this.zzf.zzd;
    }

    private final void zzv() {
        List r0 = this.zzf.zzd;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isEmpty() == false) goto L8;
        return;
    L8:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzdx)).booleanValue() == false) goto L10;
        zzaxd r1 = this.zzi;
        String r6 = r1.zzc().zzh(this.zza, (View) this.zzl.get(), null);
    L12:
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzao)).booleanValue() == false) goto L16;
        if (this.zze.zzb.zzb.zzg == false) goto L16;
    L17:
        this.zzh.zza(this.zzg.zzd(this.zze, this.zzf, false, r6, null, zzu()));
        return;
    L16:
        if (((Boolean) zzbgj.zzh.zze()).booleanValue() == false) goto L17;
        if (((Boolean) zzbgj.zzg.zze()).booleanValue() == false) goto L28;
        int r2 = this.zzf.zzb;
        if (r2 != 1) goto L24;
    L27:
        zzchd r3 = (zzchd) this.zzm.get();
        goto L28
    L24:
        if (r2 == 2) goto L27;
        if (r2 == 5) goto L27;
    L28:
        zzgft.zzr((zzgfk) zzgft.zzo(zzgfk.zzu(zzgft.zzh(null)), ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzaW)).longValue(), TimeUnit.MILLISECONDS, this.zzd), new zzcqo(this, r6), this.zzb);
        return;
    L10:
        r6 = null;
        goto L12
    }

    private final void zzw(final int r4, final int r5) {
        if (r4 <= 0) goto L13;
        View r0 = (View) this.zzl.get();
        if (r0 != null) goto L7;
    L11:
        this.zzd.schedule(new zzcqm(this, r4, r5), r5, TimeUnit.MILLISECONDS);
        return;
    L7:
        if (r0.getHeight() == 0) goto L11;
        if (r0.getWidth() == 0) goto L11;
    L13:
        zzv();
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        zzbeg r0 = zzbep.zzao;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        if (this.zze.zzb.zzb.zzg == false) goto L8;
    L11:
        zzfia r1 = this.zzh;
        zzfoa r2 = this.zzg;
        zzfhf r3 = this.zze;
        zzfgt r4 = this.zzf;
        Context r5 = this.zza;
        List r6 = r2.zzc(r3, r4, r4.zzc);
        int r7 = 1;
        if (true != com.google.android.gms.ads.internal.zzu.zzo().zzA(r5)) goto L15;
        r7 = 2;
    L15:
        r1.zzc(r6, r7);
        return;
    L8:
        if (((Boolean) zzbgj.zzd.zze()).booleanValue() == false) goto L11;
        zzgft.zzr(zzgft.zze(zzgfk.zzu(this.zzj.zza()), Throwable.class, new zzcqj(), zzcci.zzf), new zzcqn(this), this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zza() {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzc() {
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzds(zzbyh r3, String r4, String r5) {
        zzfoa r6 = this.zzg;
        zzfgt r7 = this.zzf;
        List r0 = r7.zzi;
        this.zzh.zza(r6.zze(r7, r0, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zze() {
        zzfoa r0 = this.zzg;
        zzfhf r1 = this.zze;
        zzfgt r2 = this.zzf;
        List r3 = r2.zzj;
        this.zzh.zza(r0.zzc(r1, r2, r3));
    }

    @Override // com.google.android.gms.internal.ads.zzczl
    public final void zzf() {
        zzfoa r0 = this.zzg;
        zzfhf r1 = this.zze;
        zzfgt r2 = this.zzf;
        List r3 = r2.zzh;
        this.zzh.zza(r0.zzc(r1, r2, r3));
    }

    final /* synthetic */ void zzn() {
        Runnable r0 = new zzcql(this);
        this.zzb.execute(r0);
    }

    final /* synthetic */ void zzo(int r1, int r2) {
        zzw(r1 - 1, r2);
    }

    final /* synthetic */ void zzp(final int r2, final int r3) {
        Runnable r0 = new zzcqk(this, r2, r3);
        this.zzb.execute(r0);
    }

    @Override // com.google.android.gms.internal.ads.zzdab
    public final void zzq(com.google.android.gms.ads.internal.client.zze r5) {
        zzbeg r0 = zzbep.zzbw;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L6;
        List r6 = zzfoa.zzf(2, r5.zza, this.zzf.zzp);
        this.zzh.zza(this.zzg.zzc(this.zze, this.zzf, r6));
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzdaf
    public final void zzr() {
        if (this.zzp.compareAndSet(false, true) == true) goto L5;
        return;
    L5:
        zzbeg r0 = zzbep.zzdG;
        int r1 = ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).intValue();
        if (r1 <= 0) goto L9;
        zzbeg r2 = zzbep.zzdH;
        zzw(r1, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).intValue());
        return;
    L9:
        zzbeg r3 = zzbep.zzdF;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r3)).booleanValue() == false) goto L13;
        this.zzc.execute(new zzcqi(this));
        return;
    L13:
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzdaz
    public final synchronized void zzs() {
        monitor-enter(this);
    L16:
        th = move-exception;
        throw th;
    L4:
        if (this.zzo == false) goto L7;
        ArrayList r7 = new ArrayList(zzu());     // Catch: Throwable -> L16
        r7.addAll(this.zzf.zzg);     // Catch: Throwable -> L16
        zzfia r0 = this.zzh;     // Catch: Throwable -> L16
        List r1 = this.zzg.zzd(this.zze, this.zzf, true, null, null, r7);     // Catch: Throwable -> L16
    L6:
        r0.zza(r1);     // Catch: Throwable -> L16
        this.zzo = true;     // Catch: Throwable -> L16
        monitor-exit(this);
        return;
    L7:
        zzfia r2 = this.zzh;     // Catch: Throwable -> L16
        zzfoa r3 = this.zzg;     // Catch: Throwable -> L16
        zzfhf r4 = this.zze;     // Catch: Throwable -> L16
        zzfgt r5 = this.zzf;     // Catch: Throwable -> L16
        r2.zza(r3.zzc(r4, r5, r5.zzn));     // Catch: Throwable -> L16
        zzbeg r6 = zzbep.zzdC;     // Catch: Throwable -> L16
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r6)).booleanValue() == false) goto L12;
        zzcyn r8 = this.zzn;     // Catch: Throwable -> L16
        if (r8 == null) goto L12;
        List r9 = zzfoa.zzh(zzfoa.zzg(r8.zzb().zzn, r8.zza().zzg()), this.zzn.zza().zza());     // Catch: Throwable -> L16
        zzfia r10 = this.zzh;     // Catch: Throwable -> L16
        zzfoa r11 = this.zzg;     // Catch: Throwable -> L16
        zzcyn r12 = this.zzn;     // Catch: Throwable -> L16
        r10.zza(r11.zzc(r12.zzc(), r12.zzb(), r9));     // Catch: Throwable -> L16
    L12:
        r0 = this.zzh;     // Catch: Throwable -> L16
        zzfoa r13 = this.zzg;     // Catch: Throwable -> L16
        zzfhf r14 = this.zze;     // Catch: Throwable -> L16
        zzfgt r15 = this.zzf;     // Catch: Throwable -> L16
        r1 = r13.zzc(r14, r15, r15.zzg);     // Catch: Throwable -> L16
        goto L6
    }

    @Override // com.google.android.gms.internal.ads.zzdgz
    public final void zzt() {
        zzfoa r0 = this.zzg;
        zzfhf r1 = this.zze;
        zzfgt r2 = this.zzf;
        List r3 = r2.zzav;
        this.zzh.zza(r0.zzc(r1, r2, r3));
    }
}
