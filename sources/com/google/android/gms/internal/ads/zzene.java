package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzene implements zzehl {
    private final Context zza;
    private final zzctg zzb;

    @Nullable
    private final zzbfk zzc;
    private final zzgge zzd;
    private final zzflt zze;

    public zzene(Context r1, zzctg r2, zzflt r3, zzgge r4, @Nullable zzbfk r5) {
        this.zza = r1;
        this.zzb = r2;
        this.zze = r3;
        this.zzd = r4;
        this.zzc = r5;
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final com.google.common.util.concurrent.m zza(zzfhf r8, zzfgt r9) {
        zzenc r6 = new zzenc(this, new View(this.zza), null, new zzena(), (zzfgu) r9.zzv.get(0));
        zzcvf r0 = new zzcvf(r8, r9, null);
        zzcsg r10 = this.zzb.zza(r0, r6);
        zzend r1 = r10.zzl();
        zzfgy r11 = r9.zzt;
        final zzbff r2 = new zzbff(r1, r11.zzb, r11.zza);
        zzfln r12 = zzfln.zzt;
        zzfkx r3 = new zzenb(this, r2);
        zzflt r4 = this.zze;
        return zzfld.zzd(r3, this.zzd, r12, r4).zzb(zzfln.zzu).zzd(zzgft.zzh(r10.zza())).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzehl
    public final boolean zzb(zzfhf r1, zzfgt r2) {
        if (this.zzc == null) goto L10;
        zzfgy r3 = r2.zzt;
        if (r3 != null) goto L7;
        return false;
    L7:
        if (r3.zza == null) goto L13;
        return true;
    L13:
        return false;
    L10:
        return false;
    }

    final /* synthetic */ void zzc(zzbff r2) throws Exception {
        this.zzc.zze(r2);
    }
}
