package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class zzekh implements zzehr {
    private final Context zza;
    private final zzdkd zzb;
    private final Executor zzc;

    public zzekh(Context r1, zzdkd r2, Executor r3) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
    }

    private static final boolean zzc(zzfhf r0, int r1) {
        return r0.zza.zza.zzg.contains(Integer.toString(r1));
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final /* bridge */ /* synthetic */ Object zza(zzfhf r8, zzfgt r9, zzeho r10) throws zzfhv, zzelj {
        zzbrq r0 = ((zzfim) r10.zzb).zzD();
        zzbrr r1 = ((zzfim) r10.zzb).zzE();
        zzbru r2 = ((zzfim) r10.zzb).zzd();
        if (r2 != null) goto L5;
    L7:
        if (r0 != null) goto L9;
    L11:
        if (r0 != null) goto L13;
    L15:
        if (r1 != null) goto L17;
    L19:
        if (r1 == null) goto L30;
        if (zzc(r8, 1) == false) goto L30;
        zzdlt r4 = zzdlt.zzah(r1);
    L23:
        zzfho r5 = r8.zza.zza;
        String r6 = Integer.toString(r4.zzc());
        if (r5.zzg.contains(r6) == false) goto L28;
        zzdlv r11 = this.zzb.zze(new zzcvf(r8, r9, r10.zza), new zzdmf(r4), new zzdnw(r1, r0, r2));
        ((zzejh) r10.zzc).zzc(r11.zzk());
        r11.zzd().zzo(new zzcpt((zzfim) r10.zzb), this.zzc);
        return r11.zza();
    L28:
        throw new zzelj(1, "No corresponding native ad listener");
    L30:
        throw new zzelj(1, "No native ad mappers");
    L17:
        if (zzc(r8, 6) == false) goto L19;
        r4 = zzdlt.zzaj(r1);
        goto L23
    L13:
        if (zzc(r8, 2) == false) goto L15;
        r4 = zzdlt.zzag(r0);
        goto L23
    L9:
        if (zzc(r8, 6) == false) goto L11;
        r4 = zzdlt.zzai(r0);
        goto L23
    L5:
        if (zzc(r8, 6) == false) goto L7;
        r4 = zzdlt.zzt(r2);
        goto L23
    }

    @Override // com.google.android.gms.internal.ads.zzehr
    public final void zzb(zzfhf r10, zzfgt r11, zzeho r12) throws zzfhv {
        zzfim r1 = (zzfim) r12.zzb;
        zzfho r0 = r10.zza.zza;
        String r4 = r11.zzw.toString();
        String r5 = com.google.android.gms.ads.internal.util.zzbw.zzm(r11.zzt);
        zzbrl r6 = (zzbrl) r12.zzc;
        zzfho r13 = r10.zza.zza;
        zzbhk r7 = r13.zzi;
        r1.zzp(this.zza, r0.zzd, r4, r5, r6, r7, r13.zzg);
    }
}
