package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class zzebu {
    private final zzgge zza;
    private final zzeay zzb;
    private final zzhkj zzc;
    private final zzfmq zzd;
    private final Context zze;
    private final VersionInfoParcel zzf;

    public zzebu(zzgge r1, zzeay r2, zzhkj r3, zzfmq r4, Context r5, VersionInfoParcel r6) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
    }

    private final com.google.common.util.concurrent.m zzh(final zzbxu r4, zzebt r5, final zzebt r6, final zzgfa r7) {
        String r0 = r4.zzd;
        com.google.android.gms.ads.internal.zzu.zzp();
        if (com.google.android.gms.ads.internal.util.zzt.zzC(r0) == false) goto L5;
        com.google.common.util.concurrent.m r8 = zzgft.zzg(new zzebh(1));
    L7:
        return zzgft.zzf(zzgft.zzn(zzgft.zzn(zzgfk.zzu(r8), new zzebq(), this.zza), r7, this.zza), zzebh.class, new zzebr(this, r6, r4, r7), this.zza);
    L5:
        r8 = zzgft.zzf(r5.zza(r4), ExecutionException.class, new zzebs(), this.zza);
        goto L7
    }

    public final com.google.common.util.concurrent.m zza(final zzbxu r4) {
        zzgfa r0 = new zzebn(r4);
        final zzeay r1 = this.zzb;
        Objects.requireNonNull(r1);
        return zzh(r4, new zzebo(r1), new zzebp(this), r0);
    }

    public final com.google.common.util.concurrent.m zzb(JSONObject r5) {
        zzbpx r0 = com.google.android.gms.ads.internal.zzu.zzf().zza(this.zze, this.zzf, this.zzd).zza("AFMA_getAdDictionary", zzbqe.zza, new zzebj());
        return zzgft.zzn(zzgfk.zzu(zzgft.zzh(r5)), r0, this.zza);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzc(zzebt r1, zzbxu r2, zzgfa r3, zzebh r4) throws Exception {
        zzgge r5 = this.zza;
        return zzgft.zzn(r1.zza(r2), r3, r5);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzd(zzbxu r3) {
        return ((zzedq) this.zzc.zzb()).zzb(r3, Binder.getCallingUid());
    }

    final /* synthetic */ com.google.common.util.concurrent.m zze(zzbxu r2) {
        return this.zzb.zzd(r2.zzh);
    }

    final /* synthetic */ com.google.common.util.concurrent.m zzf(zzbxu r2) {
        return ((zzedq) this.zzc.zzb()).zzi(r2.zzh);
    }

    public final com.google.common.util.concurrent.m zzg(zzbxu r4) {
        zzgfa r0 = new zzebk();
        return zzh(r4, new zzebl(this), new zzebm(this), r0);
    }
}
