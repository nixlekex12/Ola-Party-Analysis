package com.google.android.libraries.places.internal;

import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzzf extends zzafz implements zzahi {
    private static final zzzf zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;
    private zzyt zzj;
    private zzym zzk;
    private zzyh zzl;
    private zzacn zzm;
    private zzyo zzn;
    private zzyr zzo;
    private zzacp zzp;
    private zzacx zzq;
    private zzact zzr;
    private int zzs;

    static {
        zzzf r0 = new zzzf();
        zzb = r0;
        zzafz.zzI(zzzf.class, r0);
    }

    private zzzf() {
    }

    public static zzza zza() {
        return (zzza) zzb.zzw();
    }

    static /* synthetic */ zzzf zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzzf r1, int r2) {
        r1.zzd |= 4;
        r1.zzg = r2;
    }

    static /* synthetic */ void zze(zzzf r0, zzyt r1) {
        r1.getClass();
        r0.zzj = r1;
        r0.zzd |= 32;
    }

    static /* synthetic */ void zzf(zzzf r0, zzyh r1) {
        r1.getClass();
        r0.zzl = r1;
        r0.zzd |= TJ.FLAG_FORCESSE3;
    }

    static /* synthetic */ void zzg(zzzf r0, zzyo r1) {
        r1.getClass();
        r0.zzn = r1;
        r0.zzd |= 512;
    }

    static /* synthetic */ void zzh(zzzf r0, int r1) {
        r0.zze = r1 - 1;
        r0.zzd |= 1;
    }

    static /* synthetic */ void zzi(zzzf r0, int r1) {
        r0.zzf = r1 - 1;
        r0.zzd |= 2;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzya r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zzb;
    L14:
        return new zzza(r10);
    L16:
        return new zzzf();
    L18:
        return zzafz.zzF(zzb, "\u0001\u000f\u0000\u0001\u0001\u000f\u000f\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003င\u0002\u0004ဌ\u0003\u0005ဌ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000eဉ\r\u000fဌ\u000e", new Object[]{"zzd", "zze", zzzc.zza, "zzf", zzze.zza, "zzg", "zzh", zzzb.zza, "zzi", zzyz.zza, "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", zzzd.zza});
    L20:
        return (byte) 1;
    }
}
