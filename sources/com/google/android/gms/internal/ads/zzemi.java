package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzemi implements zzehl {
    private final Context zza;
    private final zzdsd zzb;
    private final zzdrm zzc;
    private final zzfho zzd;
    private final Executor zze;
    private final VersionInfoParcel zzf;
    private final zzbls zzg;
    private final boolean zzh;
    private final zzegk zzi;

    public zzemi(Context r1, VersionInfoParcel r2, zzfho r3, Executor r4, zzdrm r5, zzdsd r6, zzbls r7, zzegk r8) {
        this.zza = r1;
        this.zzd = r3;
        this.zzc = r5;
        this.zze = r4;
        this.zzf = r2;
        this.zzb = r6;
        this.zzg = r7;
        zzbeg r9 = zzbep.zziT;
        this.zzh = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).booleanValue();
        this.zzi = r8;
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final com.google.common.util.concurrent.m zza(final zzfhf r4, final zzfgt r5) {
        final zzdsh r0 = new zzdsh();
        com.google.common.util.concurrent.m r6 = zzgft.zzn(zzgft.zzh(null), new zzemb(this, r5, r4, r0), this.zze);
        r6.addListener(new zzemc(r0), this.zze);
        return r6;
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final boolean zzb(zzfhf r1, zzfgt r2) {
        zzfgy r3 = r2.zzt;
        if (r3 != null) goto L5;
        return false;
    L5:
        if (r3.zza == null) goto L10;
        return true;
    L10:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final /* synthetic */ com.google.common.util.concurrent.m zzc(final zzfgt r20, zzfhf r21, zzdsh r22, Object r23) throws Exception {
        final zzchd r13 = this.zzb.zza(this.zzd.zze, r20, r21.zzb.zzb);
        r13.zzac(r20.zzX);
        r22.zza(this.zza, (View) r13);
        zzccn r14 = new zzccn();
        final zzdri r1 = this.zzc.zze(new zzcvf(r21, r20, null), new zzdrj(new zzemh(this.zza, this.zzb, this.zzd, this.zzf, r20, r14, r13, this.zzg, this.zzh, this.zzi), r13));
        r14.zzc(r1);
        zzbmh.zzb(r13, r1.zzg());
        r1.zzc().zzo(new zzemd(r13), zzcci.zzf);
        zzdsc r2 = r1.zzl();
        if (this.zzh == false) goto L5;
        zzbls r11 = this.zzg;
    L6:
        r2.zzi(r13, true, r11);
        String r4 = r20.zzt.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfc)).booleanValue() == true) goto L9;
    L11:
        r1.zzl();
        return zzgft.zzm(zzdsc.zzj(r13, r20.zzt.zzb, r4), new zzeme(this, r13, r20, r1), this.zze);
    L9:
        if (r1.zzm().zze(true) == false) goto L11;
        r4 = zzcio.zzb(r4, new String[]{zzcio.zza(r20)});
        goto L11
    L5:
        r11 = null;
        goto L6
    }
}
