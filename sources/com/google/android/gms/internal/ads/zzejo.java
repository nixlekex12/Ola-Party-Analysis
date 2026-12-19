package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzejo implements zzehl {
    private final Context zza;
    private final zzdsd zzb;
    private final zzdjh zzc;
    private final zzfho zzd;
    private final Executor zze;
    private final VersionInfoParcel zzf;
    private final zzbls zzg;
    private final boolean zzh;
    private final zzegk zzi;

    public zzejo(Context r1, VersionInfoParcel r2, zzfho r3, Executor r4, zzdjh r5, zzdsd r6, zzbls r7, zzegk r8) {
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
        com.google.common.util.concurrent.m r6 = zzgft.zzn(zzgft.zzh(null), new zzejl(this, r5, r4, r0), this.zze);
        r6.addListener(new zzejm(r0), this.zze);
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
    final /* synthetic */ com.google.common.util.concurrent.m zzc(final zzfgt r19, zzfhf r20, zzdsh r21, Object r22) throws Exception {
        final zzchd r12 = this.zzb.zza(this.zzd.zze, r19, r20.zzb.zzb);
        r12.zzac(r19.zzX);
        r21.zza(this.zza, (View) r12);
        zzccn r13 = new zzccn();
        zzcvf r14 = new zzcvf(r20, r19, null);
        zzfho r7 = this.zzd;
        boolean r8 = this.zzh;
        final zzdih r1 = this.zzc.zze(r14, new zzdik(new zzejn(this.zza, this.zzf, r13, r19, r12, r7, r8, this.zzg, this.zzi), r12));
        r13.zzc(r1);
        r1.zzc().zzo(new zzejj(r12), zzcci.zzf);
        String r3 = r19.zzt.zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zza(zzbep.zzfc)).booleanValue() == true) goto L5;
    L7:
        zzdsc r4 = r1.zzi();
        if (this.zzh == false) goto L10;
        zzbls r15 = this.zzg;
    L11:
        r4.zzi(r12, true, r15);
        r1.zzi();
        return zzgft.zzm(zzdsc.zzj(r12, r19.zzt.zzb, r3), new zzejk(this, r12, r19, r1), this.zze);
    L10:
        r15 = null;
        goto L11
    L5:
        if (r1.zzl().zze(true) == false) goto L7;
        r3 = zzcio.zzb(r3, new String[]{zzcio.zza(r19)});
        goto L7
    }
}
