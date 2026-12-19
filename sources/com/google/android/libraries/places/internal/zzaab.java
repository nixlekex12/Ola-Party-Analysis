package com.google.android.libraries.places.internal;

import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaab extends zzafz implements zzahi {
    private static final zzaab zzb = null;
    private int zzd;
    private int zze;
    private int zzf;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private int zzn;
    private int zzo;
    private int zzp;
    private boolean zzq;
    private int zzr;
    private int zzs;
    private int zzt;

    static {
        zzaab r0 = new zzaab();
        zzb = r0;
        zzafz.zzI(zzaab.class, r0);
    }

    private zzaab() {
        this.zzf = 1;
    }

    public static zzzy zza() {
        return (zzzy) zzb.zzw();
    }

    static /* synthetic */ zzaab zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzaab r1, boolean r2) {
        r1.zzd |= 4;
        r1.zzg = r2;
    }

    static /* synthetic */ void zze(zzaab r1, boolean r2) {
        r1.zzd |= 8;
        r1.zzh = r2;
    }

    static /* synthetic */ void zzf(zzaab r1, boolean r2) {
        r1.zzd |= 16;
        r1.zzi = r2;
    }

    static /* synthetic */ void zzg(zzaab r1, int r2) {
        r1.zzd |= 32;
        r1.zzj = r2;
    }

    static /* synthetic */ void zzh(zzaab r1, int r2) {
        r1.zzd |= 64;
        r1.zzk = r2;
    }

    static /* synthetic */ void zzi(zzaab r1, int r2) {
        r1.zzd |= TJ.FLAG_FORCESSE3;
        r1.zzl = r2;
    }

    static /* synthetic */ void zzj(zzaab r1, int r2) {
        r1.zzd |= 256;
        r1.zzm = r2;
    }

    static /* synthetic */ void zzk(zzaab r1, int r2) {
        r1.zzd |= 512;
        r1.zzn = r2;
    }

    static /* synthetic */ void zzl(zzaab r1, int r2) {
        r1.zzd |= Segment.SHARE_MINIMUM;
        r1.zzo = r2;
    }

    static /* synthetic */ void zzm(zzaab r1, int r2) {
        r1.zzd |= 2048;
        r1.zzp = r2;
    }

    static /* synthetic */ void zzn(zzaab r1, boolean r2) {
        r1.zzd |= 4096;
        r1.zzq = r2;
    }

    static /* synthetic */ void zzo(zzaab r1, int r2) {
        r1.zzd |= Segment.SIZE;
        r1.zzr = r2;
    }

    static /* synthetic */ void zzp(zzaab r0, int r1) {
        r0.zze = r1 - 1;
        r0.zzd |= 1;
    }

    static /* synthetic */ void zzq(zzaab r0, int r1) {
        r0.zzf = r1;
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
        return new zzzy(r10);
    L16:
        return new zzaab();
    L18:
        return zzafz.zzF(zzb, "\u0001\u0010\u0000\u0001\u0001\u0011\u0010\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဌ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဋ\u0005\u0007ဋ\u0006\bဋ\u0007\nဋ\t\u000bဋ\n\fဋ\u000b\rဇ\f\u000eဋ\r\u000fဋ\b\u0010ဋ\u000e\u0011ဌ\u000f", new Object[]{"zzd", "zze", zzaaa.zza, "zzf", zzzx.zza, "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzn", "zzo", "zzp", "zzq", "zzr", "zzm", "zzs", "zzt", zzzz.zza});
    L20:
        return (byte) 1;
    }
}
