package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.widget.model.AutocompleteActivityMode;

/* JADX INFO: loaded from: classes3.dex */
public final class zzii implements zzih {
    private final zzgr zza;
    private final zzgv zzb;

    public zzii(zzgv r1, zzgr r2) {
        this.zzb = r1;
        this.zza = r2;
    }

    @Override // com.google.android.libraries.places.internal.zzih
    public final void zza(zzig r6) {
        zzzy r0 = zzaab.zza();
        r0.zzg(r6.zzz());
        r0.zzd(r6.zzx());
        r0.zze(r6.zzy());
        r0.zzj(r6.zzd());
        r0.zzc(r6.zzb());
        r0.zzb(r6.zza());
        r0.zzk(r6.zze());
        r0.zzh(r6.zzk().length());
        r0.zzl(r6.zzg());
        r0.zzf(r6.zzc());
        r0.zzi(r6.zzA());
        r0.zza(r6.zzf());
        if (r6.zzi() != zzhh.zza) goto L6;
        r0.zzn(2);
    L10:
        if (r6.zzj() != AutocompleteActivityMode.FULLSCREEN) goto L13;
        r0.zzm(2);
    L15:
        zzaab r7 = (zzaab) r0.zzq();
        zzaah r1 = zzgw.zzb(this.zza);
        r1.zzl(10);
        r1.zzc(r7);
        zznf r8 = zzgw.zza((zzaam) r1.zzq());
        this.zzb.zza(r8);
        return;
    L13:
        if (r6.zzj() != AutocompleteActivityMode.OVERLAY) goto L15;
        r0.zzm(1);
        goto L15
    L6:
        if (r6.zzi() != zzhh.zzb) goto L8;
        r0.zzn(3);
        goto L10
    L8:
        r0.zzn(1);
        goto L10
    }
}
