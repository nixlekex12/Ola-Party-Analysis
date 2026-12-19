package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzeim implements zzehl {
    private final zzctg zza;
    private final Context zzb;
    private final zzdsd zzc;
    private final zzfho zzd;
    private final Executor zze;
    private final zzfxu zzf;

    public zzeim(zzctg r1, Context r2, Executor r3, zzdsd r4, zzfho r5, zzfxu r6) {
        this.zzb = r2;
        this.zza = r1;
        this.zze = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zzf = r6;
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final com.google.common.util.concurrent.m zza(final zzfhf r3, final zzfgt r4) {
        return zzgft.zzn(zzgft.zzh(null), new zzeil(this, r3, r4), this.zze);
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
    final /* synthetic */ com.google.common.util.concurrent.m zzc(zzfhf r7, zzfgt r8, Object r9) throws Exception {
        com.google.android.gms.ads.internal.client.zzq r10 = zzfhu.zza(this.zzb, r8.zzv);
        final zzchd r0 = this.zzc.zza(r10, r8, r7.zzb.zzb);
        r0.zzac(r8.zzX);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzhU)).booleanValue() == true) goto L5;
    L7:
        View r1 = new zzdsg(this.zzb, (View) r0, (com.google.android.gms.ads.internal.util.zzau) this.zzf.apply(r8));
    L8:
        final zzcsg r11 = this.zza.zza(new zzcvf(r7, r8, null), new zzcsm(r1, r0, new zzeig(r0), zzfhu.zzb(r10)));
        r11.zzh().zzi(r0, false, null);
        zzdad r12 = r11.zzc();
        zzdaf r2 = new zzeih(r0);
        zzgge r3 = zzcci.zzf;
        r12.zzo(r2, r3);
        String r13 = r8.zzt.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfc)).booleanValue() == true) goto L11;
    L13:
        r11.zzh();
        com.google.common.util.concurrent.m r14 = zzdsc.zzj(r0, r8.zzt.zzb, r13);
        if (r8.zzN == false) goto L16;
        r14.addListener(new zzeii(r0), this.zze);
    L16:
        r14.addListener(new zzeij(this, r0), this.zze);
        return zzgft.zzm(r14, new zzeik(r11), r3);
    L11:
        if (r11.zzi().zze(true) == false) goto L13;
        r13 = zzcio.zzb(r13, new String[]{zzcio.zza(r8)});
        goto L13
    L5:
        if (r8.zzah == false) goto L7;
        r1 = zzcub.zza(this.zzb, (View) r0, r8);
        goto L8
    }

    final /* synthetic */ void zzd(zzchd r3) {
        r3.zzab();
        zzcif r0 = r3.zzq();
        com.google.android.gms.ads.internal.client.zzfk r1 = this.zzd.zza;
        if (r1 == null) goto L6;
        if (r0 == null) goto L6;
        r0.zzs(r1);
    L6:
        zzbeg r2 = zzbep.zzbj;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r2)).booleanValue() == true) goto L9;
        return;
    L9:
        if (r3.isAttachedToWindow() == true) goto L13;
        r3.onPause();
        r3.zzav(true);
        return;
    }
}
