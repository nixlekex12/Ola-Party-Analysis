package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcvx {
    private final zzeam zza;
    private final zzfho zzb;
    private final zzflt zzc;
    private final zzcor zzd;
    private final zzelm zze;
    private final zzdeq zzf;

    @Nullable
    private zzfhf zzg;
    private final zzebu zzh;
    private final zzcyp zzi;
    private final Executor zzj;
    private final zzebe zzk;
    private final zzehq zzl;
    private final zzeck zzm;
    private final zzecr zzn;

    zzcvx(zzeam r1, zzfho r2, zzflt r3, zzcor r4, zzelm r5, zzdeq r6, @Nullable zzfhf r7, zzebu r8, zzcyp r9, Executor r10, zzebe r11, zzehq r12, zzeck r13, zzecr r14) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
        this.zzk = r11;
        this.zzl = r12;
        this.zzm = r13;
        this.zzn = r14;
    }

    static /* bridge */ /* synthetic */ zzdeq zzb(zzcvx r0) {
        return r0.zzf;
    }

    public final com.google.android.gms.ads.internal.client.zze zza(Throwable r2) {
        return zzfiq.zzb(r2, this.zzl);
    }

    public final zzdeq zzc() {
        return this.zzf;
    }

    final /* synthetic */ zzfhf zzd(zzfhf r2) throws Exception {
        this.zzd.zza(r2);
        return r2;
    }

    public final com.google.common.util.concurrent.m zze(final zzfjj r4) {
        zzcyp r0 = this.zzi;
        zzfky r5 = this.zzc.zzb(zzfln.zzx, r0.zzc()).zzf(new zzcvt(this, r4)).zza();
        zzgft.zzr(r5, new zzcvv(this), this.zzj);
        return r5;
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzf(zzfjj r1, zzbxu r2) throws Exception {
        r2.zzi = r1;
        return this.zzh.zza(r2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ com.google.common.util.concurrent.m zzg(com.google.common.util.concurrent.m r2, com.google.common.util.concurrent.m r3, com.google.common.util.concurrent.m r4) throws Exception {
        zzbxu r5 = (zzbxu) r2.get();
        JSONObject r6 = (JSONObject) r3.get();
        zzbxx r7 = (zzbxx) r4.get();
        return this.zzn.zzc(r5, r6, r7);
    }

    public final com.google.common.util.concurrent.m zzh(zzbxu r4) {
        zzebu r0 = this.zzh;
        zzfky r5 = this.zzc.zzb(zzfln.zzy, r0.zzg(r4)).zza();
        zzgft.zzr(r5, new zzcvw(this), this.zzj);
        return r5;
    }

    public final com.google.common.util.concurrent.m zzi(com.google.common.util.concurrent.m r4) {
        zzflk r5 = this.zzc.zzb(zzfln.zzd, r4).zze(new zzcvo(this)).zzf(this.zze);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfD)).booleanValue() == true) goto L6;
        r5 = r5.zzi(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfF)).intValue(), TimeUnit.SECONDS);
    L6:
        return r5.zza();
    }

    public final com.google.common.util.concurrent.m zzj() {
        com.google.android.gms.ads.internal.client.zzl r0 = this.zzb.zzd;
        if (r0.zzx == null) goto L5;
    L9:
        zzflt r1 = this.zzc;
        zzeam r2 = this.zza;
        zzfln r3 = zzfln.zzA;
        return zzfld.zzc(r2.zza(), r3, r1).zza();
    L5:
        if (r0.zzs != null) goto L9;
        return zzk(this.zzi.zzc());
    }

    public final com.google.common.util.concurrent.m zzk(final com.google.common.util.concurrent.m r7) {
        zzfhf r0 = this.zzg;
        if (r0 == null) goto L7;
        zzflt r8 = this.zzc;
        zzflk r9 = zzfld.zzc(zzgft.zzh(r0), zzfln.zzc, r8);
    L6:
        return r9.zza();
    L7:
        com.google.android.gms.ads.internal.zzu.zzc().zzj();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzlB)).booleanValue() == true) goto L10;
    L12:
        zzflk r10 = this.zzc.zzb(zzfln.zzc, r7);
        final zzebe r1 = this.zzk;
        Objects.requireNonNull(r1);
        r9 = r10.zzf(new zzcvu(r1));
        goto L6
    L10:
        if (((Boolean) zzbgq.zzc.zze()).booleanValue() == true) goto L12;
        final zzeck r2 = this.zzm;
        Objects.requireNonNull(r2);
        final com.google.common.util.concurrent.m r3 = zzgft.zzn(r7, new zzcvp(r2), this.zzj);
        zzflk r4 = this.zzc.zzb(zzfln.zzg, r3);
        final zzebu r5 = this.zzh;
        Objects.requireNonNull(r5);
        final zzfky r6 = r4.zzf(new zzcvq(r5)).zza();
        r9 = this.zzc.zza(zzfln.zzc, new com.google.common.util.concurrent.m[]{r7, r3, r6}).zza(new zzcvr(this, r7, r3, r6)).zzf(new zzcvs());
        goto L6
    }

    public final void zzl(zzfhf r1) {
        this.zzg = r1;
    }
}
