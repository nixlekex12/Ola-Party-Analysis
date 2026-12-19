package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzedq extends zzbxc {
    private final Context zza;
    private final zzgge zzb;
    private final zzeei zzc;
    private final zzcoq zzd;
    private final ArrayDeque zze;
    private final zzfmq zzf;
    private final zzbyd zzg;
    private final zzeef zzh;

    public zzedq(Context r1, zzgge r2, zzbyd r3, zzcoq r4, zzeei r5, ArrayDeque r6, zzeef r7, zzfmq r8) {
        zzbep.zza(r1);
        this.zza = r1;
        this.zzb = r2;
        this.zzg = r3;
        this.zzc = r5;
        this.zzd = r4;
        this.zze = r6;
        this.zzh = r7;
        this.zzf = r8;
    }

    @Nullable
    private final synchronized zzedn zzk(String r4) {
        monitor-enter(this);
        Iterator r0 = this.zze.iterator();     // Catch: Throwable -> L14
    L5:
        if (r0.hasNext() == false) goto L12;
        zzedn r1 = (zzedn) r0.next();     // Catch: Throwable -> L14
        if (r1.zzc.equals(r4) == false) goto L5;
        r0.remove();     // Catch: Throwable -> L14
        monitor-exit(this);
        return r1;
    L12:
        monitor-exit(this);
        return null;
    L14:
        th = move-exception;
        throw th;
    }

    private static com.google.common.util.concurrent.m zzl(com.google.common.util.concurrent.m r3, zzflt r4, zzbqh r5, zzfmn r6, zzfmc r7) {
        zzbpx r8 = r5.zza("AFMA_getAdDictionary", zzbqe.zza, new zzedi());
        zzfmm.zze(r3, r7);
        zzfky r9 = r4.zzb(zzfln.zzg, r3).zzf(r8).zza();
        zzfmm.zzd(r9, r6, r7);
        return r9;
    }

    private static com.google.common.util.concurrent.m zzm(final zzbxu r2, zzflt r3, final zzeyv r4) {
        zzgfa r0 = new zzedc(r4, r2);
        zzfkw r5 = new zzedd();
        return r3.zzb(zzfln.zze, zzgft.zzh(r2.zza)).zzf(r0).zze(r5).zza();
    }

    private final synchronized void zzn(zzedn r2) {
        monitor-enter(this);
        zzo();     // Catch: Throwable -> L6
        this.zze.addLast(r2);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    private final synchronized void zzo() {
        monitor-enter(this);
        int r0 = ((Long) zzbgr.zzc.zze()).intValue();     // Catch: Throwable -> L10
    L5:
        if (this.zze.size() < r0) goto L8;
        this.zze.removeFirst();     // Catch: Throwable -> L10
        goto L5
    L8:
        monitor-exit(this);
        return;
    L10:
        th = move-exception;
        throw th;
    }

    private final void zzp(com.google.common.util.concurrent.m r3, zzbxn r4, zzbxu r5) {
        zzgft.zzr(zzgft.zzn(r3, new zzedj(this), zzcci.zza), new zzedm(this, r4, r5), zzcci.zzf);
    }

    public final com.google.common.util.concurrent.m zzb(final zzbxu r9, int r10) {
        if (((Boolean) zzbgr.zza.zze()).booleanValue() == false) goto L5;
        zzfjj r0 = r9.zzi;
        if (r0 != null) goto L11;
        return zzgft.zzg(new Exception("Pool configuration missing from request."));
    L11:
        if (r0.zzc == 0) goto L18;
        if (r0.zzd == 0) goto L18;
        zzbqh r1 = com.google.android.gms.ads.internal.zzu.zzf().zzb(this.zza, VersionInfoParcel.forPackage(), this.zzf);
        zzeyv r11 = this.zzd.zzr(r9, r10);
        zzflt r2 = r11.zzc();
        final com.google.common.util.concurrent.m r5 = zzm(r9, r2, r11);
        zzfmn r12 = r11.zzd();
        final zzfmc r7 = zzfmb.zza(this.zza, zzfmu.zzp);
        final com.google.common.util.concurrent.m r4 = zzl(r5, r2, r1, r12, r7);
        return r2.zza(zzfln.zzz, new com.google.common.util.concurrent.m[]{r5, r4}).zza(new zzedg(this, r4, r5, r9, r7)).zza();
    L18:
        return zzgft.zzg(new Exception("Caching is disabled."));
    L5:
        return zzgft.zzg(new Exception("Split request is disabled."));
    }

    public final com.google.common.util.concurrent.m zzc(final zzbxu r14, int r15) {
        zzbqh r0 = com.google.android.gms.ads.internal.zzu.zzf().zzb(this.zza, VersionInfoParcel.forPackage(), this.zzf);
        zzeyv r1 = this.zzd.zzr(r14, r15);
        zzbpx r2 = r0.zza("google.afma.response.normalize", zzedp.zza, zzbqe.zzb);
        zzedn r4 = null;
        if (((Boolean) zzbgr.zza.zze()).booleanValue() == true) goto L10;
        String r3 = r14.zzj;
        if (r3 != null) goto L7;
    L13:
        if (r4 != null) goto L15;
        zzfmc r5 = zzfmb.zza(this.zza, zzfmu.zzp);
    L16:
        zzfmn r6 = r1.zzd();
        r6.zze(r14.zza.getStringArrayList("ad_types"));
        zzeeh r7 = new zzeeh(r14.zzg, r6, r5);
        zzeee r10 = new zzeee(this.zza, r14.zzb.afmaVersion, this.zzg, r15);
        zzflt r16 = r1.zzc();
        zzfmc r8 = zzfmb.zza(this.zza, zzfmu.zzs);
        if (r4 != null) goto L19;
        final com.google.common.util.concurrent.m r9 = zzm(r14, r16, r1);
        final com.google.common.util.concurrent.m r11 = zzl(r9, r16, r0, r6, r5);
        zzfmc r12 = zzfmb.zza(this.zza, zzfmu.zzq);
        final zzfky r13 = r16.zza(zzfln.zzi, new com.google.common.util.concurrent.m[]{r11, r9}).zza(new zzede(r11, r14, r9)).zze(r7).zze(new zzfmi(r12)).zze(r10).zza();
        zzfmm.zzb(r13, r6, r12);
        zzfmm.zze(r13, r8);
        zzflk r17 = r16.zza(zzfln.zzk, new com.google.common.util.concurrent.m[]{r9, r11, r13}).zza(new zzedf(r14, r13, r9, r11));
    L20:
        zzfky r18 = r17.zzf(r2).zza();
        zzfmm.zzb(r18, r6, r8);
        return r18;
    L19:
        zzeeg r19 = new zzeeg(r4.zzb, r4.zza);
        zzfmc r20 = zzfmb.zza(this.zza, zzfmu.zzq);
        final zzfky r110 = r16.zzb(zzfln.zzi, zzgft.zzh(r19)).zze(r7).zze(new zzfmi(r20)).zze(r10).zza();
        zzfmm.zzb(r110, r6, r20);
        final com.google.common.util.concurrent.m r21 = zzgft.zzh(r4);
        zzfmm.zze(r110, r8);
        r17 = r16.zza(zzfln.zzk, new com.google.common.util.concurrent.m[]{r110, r21}).zza(new zzedb(r110, r21));
        goto L20
    L15:
        r5 = r4.zze;
        goto L16
    L7:
        if (r3.isEmpty() == true) goto L13;
        String r22 = "Request contained a PoolKey but split request is disabled.";
    L9:
        com.google.android.gms.ads.internal.util.zze.zza(r22);
        goto L13
    L10:
        r4 = zzk(r14.zzh);
        if (r4 != null) goto L13;
        r22 = "Request contained a PoolKey but no matching parameters were found.";
        goto L9
    }

    public final com.google.common.util.concurrent.m zzd(final zzbxu r7, int r8) {
        zzbqh r0 = com.google.android.gms.ads.internal.zzu.zzf().zzb(this.zza, VersionInfoParcel.forPackage(), this.zzf);
        if (((Boolean) zzbgw.zza.zze()).booleanValue() == false) goto L5;
        zzeyv r9 = this.zzd.zzr(r7, r8);
        final zzexz r1 = r9.zza();
        zzbpx r2 = r0.zza("google.afma.request.getSignals", zzbqe.zza, zzbqe.zzb);
        zzfmc r3 = zzfmb.zza(this.zza, zzfmu.zzN);
        zzfky r4 = r9.zzc().zzb(zzfln.zzl, zzgft.zzh(r7.zza)).zze(new zzfmi(r3)).zzf(new zzedk(r1, r7)).zzb(zzfln.zzm).zzf(r2).zza();
        zzfmn r10 = r9.zzd();
        r10.zze(r7.zza.getStringArrayList("ad_types"));
        r10.zzg(r7.zza.getBundle("extras"));
        zzfmm.zzc(r4, r10, r3);
        if (((Boolean) zzbgk.zzg.zze()).booleanValue() == false) goto L9;
        zzeei r11 = this.zzc;
        Objects.requireNonNull(r11);
        r4.addListener(new zzedh(r11), this.zzb);
    L9:
        return r4;
    L5:
        return zzgft.zzg(new Exception("Signal collection disabled."));
    }

    @Override // com.google.android.gms.internal.ads.zzbxd
    public final void zze(zzbxu r2, zzbxn r3) {
        zzp(zzb(r2, Binder.getCallingUid()), r3, r2);
    }

    @Override // com.google.android.gms.internal.ads.zzbxd
    public final void zzf(zzbxu r5, zzbxn r6) {
        zzbeg r0 = zzbep.zzcd;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        Bundle r1 = r5.zzm;
        if (r1 == null) goto L7;
        r1.putLong(zzdul.zze.zza(), com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis());
    L7:
        zzp(zzd(r5, Binder.getCallingUid()), r6, r5);
    }

    @Override // com.google.android.gms.internal.ads.zzbxd
    public final void zzg(zzbxu r5, zzbxn r6) {
        zzbeg r0 = zzbep.zzcd;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r0)).booleanValue() == false) goto L7;
        Bundle r1 = r5.zzm;
        if (r1 == null) goto L7;
        r1.putLong(zzdul.zze.zza(), com.google.android.gms.ads.internal.zzu.zzB().currentTimeMillis());
    L7:
        com.google.common.util.concurrent.m r2 = zzc(r5, Binder.getCallingUid());
        zzp(r2, r6, r5);
        if (((Boolean) zzbgk.zze.zze()).booleanValue() == false) goto L11;
        zzeei r7 = this.zzc;
        Objects.requireNonNull(r7);
        r2.addListener(new zzedh(r7), this.zzb);
        return;
    }

    @Override // com.google.android.gms.internal.ads.zzbxd
    public final void zzh(String r2, zzbxn r3) {
        zzp(zzi(r2), r3, null);
    }

    public final com.google.common.util.concurrent.m zzi(String r3) {
        if (((Boolean) zzbgr.zza.zze()).booleanValue() == false) goto L5;
        zzedl r0 = new zzedl(this);
        if (zzk(r3) != null) goto L11;
        return zzgft.zzg(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(r3))));
    L11:
        return zzgft.zzh(r0);
    L5:
        return zzgft.zzg(new Exception("Split request is disabled."));
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ InputStream zzj(com.google.common.util.concurrent.m r8, com.google.common.util.concurrent.m r9, zzbxu r10, zzfmc r11) throws Exception {
        String r0 = ((zzbxx) r8.get()).zze();
        JSONObject r3 = (JSONObject) r9.get();
        String r4 = r10.zzh;
        zzn(new zzedn((zzbxx) r8.get(), r3, r4, r0, r11));
        return new ByteArrayInputStream(r0.getBytes(zzfxs.zzc));
    }
}
