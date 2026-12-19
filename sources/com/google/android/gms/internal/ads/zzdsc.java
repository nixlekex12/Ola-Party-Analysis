package com.google.android.gms.internal.ads;

import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdsc {
    private final zzczj zza;
    private final zzdhg zzb;
    private final zzdas zzc;
    private final zzdbf zzd;
    private final zzdbr zze;
    private final zzdef zzf;
    private final Executor zzg;
    private final zzdhc zzh;
    private final zzcra zzi;
    private final com.google.android.gms.ads.internal.zzb zzj;
    private final zzcaf zzk;
    private final zzaxd zzl;
    private final zzddw zzm;
    private final zzefz zzn;
    private final zzfoe zzo;
    private final zzdvc zzp;
    private final zzcqd zzq;
    private final zzdsi zzr;

    public zzdsc(zzczj r3, zzdas r4, zzdbf r5, zzdbr r6, zzdef r7, Executor r8, zzdhc r9, zzcra r10, com.google.android.gms.ads.internal.zzb r11, @Nullable zzcaf r12, zzaxd r13, zzddw r14, zzefz r15, zzfoe r16, zzdvc r17, zzdhg r18, zzcqd r19, zzdsi r20) {
        this.zza = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zze = r6;
        this.zzf = r7;
        this.zzg = r8;
        this.zzh = r9;
        this.zzi = r10;
        this.zzj = r11;
        this.zzk = r12;
        this.zzl = r13;
        this.zzm = r14;
        this.zzn = r15;
        this.zzo = r16;
        this.zzp = r17;
        this.zzb = r18;
        this.zzq = r19;
        this.zzr = r20;
    }

    static /* bridge */ /* synthetic */ zzdas zza(zzdsc r0) {
        return r0.zzc;
    }

    static /* bridge */ /* synthetic */ zzddw zzb(zzdsc r0) {
        return r0.zzm;
    }

    public static final com.google.common.util.concurrent.m zzj(zzchd r3, String r4, String r5) {
        final zzccn r0 = new zzccn();
        r3.zzN().zzB(new zzdrt(r0));
        r3.zzae(r4, r5, null);
        return r0;
    }

    final /* synthetic */ void zzc() {
        this.zza.onAdClicked();
    }

    final /* synthetic */ void zzd(String r2, String r3) {
        this.zzf.zzb(r2, r3);
    }

    final /* synthetic */ void zze() {
        this.zzc.zzb();
    }

    final /* synthetic */ void zzf(View r1) {
        this.zzj.zza();
    }

    final /* synthetic */ void zzg(zzchd r1, zzchd r2, Map r3) {
        this.zzi.zzh(r1);
    }

    final /* synthetic */ boolean zzh(View r3, MotionEvent r4) {
        zzbeg r0 = zzbep.zzka;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L8;
        if (r4 == null) goto L8;
        if (r4.getAction() != 0) goto L8;
        this.zzr.zzb(r4);
    L8:
        this.zzj.zza();
        if (r3 == null) goto L13;
        r3.performClick();
        return false;
    L13:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zzi(final zzchd r23, boolean r24, zzbls r25) {
        zzciv r2 = r23.zzN();
        com.google.android.gms.ads.internal.client.zza r4 = new zzdru(this);
        zzbkh r5 = new zzdrv(this);
        com.google.android.gms.ads.internal.overlay.zzaa r6 = new zzdrw(this);
        zzdsb r7 = new zzdsb(this);
        zzcaf r12 = this.zzk;
        zzefz r13 = this.zzn;
        zzfoe r14 = this.zzo;
        zzdbf r8 = this.zzd;
        zzdvc r15 = this.zzp;
        r2.zzR(r4, r8, this.zze, r5, r6, r24, r25, this.zzj, r7, r12, r13, r14, r15, null, this.zzb, null, null, null, this.zzq);
        r23.setOnTouchListener(new zzdrx(this));
        r23.setOnClickListener(new zzdry(this));
        zzbeg r1 = zzbep.zzcD;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r1)).booleanValue() == false) goto L7;
        zzawz r3 = this.zzl.zzc();
        if (r3 == null) goto L7;
        r3.zzo((View) r23);
    L7:
        this.zzh.zzo(r23, this.zzg);
        this.zzh.zzo(new zzdrz(r23), this.zzg);
        this.zzh.zza((View) r23);
        r23.zzag("/trackActiveViewUnit", new zzdsa(this, r23));
        this.zzi.zzi(r23);
    }
}
