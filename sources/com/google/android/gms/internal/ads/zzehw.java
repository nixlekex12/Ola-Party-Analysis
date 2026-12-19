package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzehw implements zzehl {
    private final zzcrt zza;
    private final Context zzb;
    private final zzdsd zzc;
    private final zzfho zzd;
    private final Executor zze;
    private final VersionInfoParcel zzf;
    private final zzbls zzg;
    private final boolean zzh;
    private final zzegk zzi;

    public zzehw(zzcrt r1, Context r2, Executor r3, zzdsd r4, zzfho r5, VersionInfoParcel r6, zzbls r7, zzegk r8) {
        this.zzb = r2;
        this.zza = r1;
        this.zze = r3;
        this.zzc = r4;
        this.zzd = r5;
        this.zzf = r6;
        this.zzg = r7;
        zzbeg r9 = zzbep.zziT;
        this.zzh = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(r9)).booleanValue();
        this.zzi = r8;
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final com.google.common.util.concurrent.m zza(final zzfhf r4, final zzfgt r5) {
        final zzdsh r0 = new zzdsh();
        com.google.common.util.concurrent.m r6 = zzgft.zzn(zzgft.zzh(null), new zzehs(this, r5, r4, r0), this.zze);
        r6.addListener(new zzeht(r0), this.zze);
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
    final /* synthetic */ com.google.common.util.concurrent.m zzc(final zzfgt r18, zzfhf r19, zzdsh r20, Object r21) throws Exception {
        final zzchd r11 = this.zzc.zza(this.zzd.zze, r18, r19.zzb.zzb);
        r11.zzac(r18.zzX);
        r20.zza(this.zzb, (View) r11);
        zzccn r12 = new zzccn();
        final zzcrq r1 = this.zza.zza(new zzcvf(r19, r18, null), new zzdik(new zzehy(this.zzf, r12, r18, r11, this.zzd, this.zzh, this.zzg, this.zzi), r11), new zzcrr(r18.zzab));
        zzdsc r2 = r1.zzh();
        if (this.zzh == false) goto L5;
        zzbls r14 = this.zzg;
    L6:
        r2.zzi(r11, false, r14);
        r12.zzc(r1);
        r1.zzc().zzo(new zzehu(r11), zzcci.zzf);
        String r3 = r18.zzt.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfc)).booleanValue() == true) goto L9;
    L11:
        r1.zzh();
        return zzgft.zzm(zzdsc.zzj(r11, r18.zzt.zzb, r3), new zzehv(this, r11, r18, r1), this.zze);
    L9:
        if (r1.zzi().zze(true) == false) goto L11;
        r3 = zzcio.zzb(r3, new String[]{zzcio.zza(r18)});
        goto L11
    L5:
        r14 = null;
        goto L6
    }
}
