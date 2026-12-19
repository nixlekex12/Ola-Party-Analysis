package com.google.android.play.core.splitinstall;

import com.google.android.play.core.splitinstall.internal.zzbz;
import com.google.android.play.core.splitinstall.internal.zzcb;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
final class zze implements zzp {
    private final zze zza;
    private final zzcb zzb;
    private final zzcb zzc;
    private final zzcb zzd;
    private final zzcb zze;
    private final zzcb zzf;
    private final zzcb zzg;
    private final zzcb zzh;
    private final zzcb zzi;
    private final zzcb zzj;
    private final zzcb zzk;
    private final zzcb zzl;

    /* synthetic */ zze(zzac r6, zzd r7) {
        this.zza = this;
        zzad r8 = new zzad(r6);
        this.zzb = r8;
        zzcb r0 = zzbz.zzc(new zzbd(r8));
        this.zzc = r0;
        zzcb r1 = zzbz.zzc(new zzag(r6));
        this.zzd = r1;
        zzcb r2 = zzbz.zzc(new zzt(r8));
        this.zze = r2;
        zzcb r3 = zzbz.zzc(new zzbf(r8));
        this.zzf = r3;
        zzcb r4 = zzbz.zzc(new zzab(r0, r1, r2, r3));
        this.zzg = r4;
        zzcb r5 = zzbz.zzc(new zzaf(r8));
        this.zzh = r5;
        zzae r9 = new zzae(r5);
        this.zzi = r9;
        zzcb r10 = zzbz.zzc(new com.google.android.play.core.splitinstall.testing.zzt(r8, r5, r2, r9));
        this.zzj = r10;
        zzcb r11 = zzbz.zzc(new zzm(r4, r10, r5));
        this.zzk = r11;
        this.zzl = zzbz.zzc(new zzah(r6, r11));
    }

    @Override // com.google.android.play.core.splitinstall.zzp
    public final SplitInstallManager zza() {
        return (SplitInstallManager) this.zzl.zza();
    }

    @Override // com.google.android.play.core.splitinstall.zzp
    public final File zzb() {
        return (File) this.zzh.zza();
    }
}
