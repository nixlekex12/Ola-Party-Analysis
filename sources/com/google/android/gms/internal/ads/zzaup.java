package com.google.android.gms.internal.ads;

import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaup extends zzhbo implements zzhdf {
    private static final zzaup zza = null;
    private static volatile zzhdm zzb;
    private long zzA;
    private long zzB;
    private int zzc;
    private long zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private long zzh;
    private long zzi;
    private int zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private int zzn;
    private long zzo;
    private long zzp;
    private long zzu;
    private long zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        zzaup r0 = new zzaup();
        zza = r0;
        zzhbo.zzca(zzaup.class, r0);
    }

    private zzaup() {
        this.zzd = -1;
        this.zze = -1;
        this.zzf = -1;
        this.zzg = -1;
        this.zzh = -1;
        this.zzi = -1;
        this.zzj = 1000;
        this.zzk = -1;
        this.zzl = -1;
        this.zzm = -1;
        this.zzn = 1000;
        this.zzo = -1;
        this.zzp = -1;
        this.zzu = -1;
        this.zzv = -1;
        this.zzy = -1;
        this.zzz = -1;
        this.zzA = -1;
        this.zzB = -1;
    }

    public static zzauo zza() {
        return (zzauo) zza.zzaZ();
    }

    static /* synthetic */ zzaup zzc() {
        return zza;
    }

    static /* synthetic */ void zzd(zzaup r1, long r2) {
        r1.zzc |= 1;
        r1.zzd = r2;
    }

    static /* synthetic */ void zze(zzaup r1, long r2) {
        r1.zzc |= 2;
        r1.zze = r2;
    }

    static /* synthetic */ void zzf(zzaup r1, long r2) {
        r1.zzc |= 4;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzg(zzaup r1, long r2) {
        r1.zzc |= 8;
        r1.zzg = r2;
    }

    static /* synthetic */ void zzh(zzaup r2) {
        r2.zzc &= -9;
        r2.zzg = -1;
    }

    static /* synthetic */ void zzi(zzaup r1, long r2) {
        r1.zzc |= 16;
        r1.zzh = r2;
    }

    static /* synthetic */ void zzj(zzaup r1, long r2) {
        r1.zzc |= 32;
        r1.zzi = r2;
    }

    static /* synthetic */ void zzk(zzaup r0, zzavc r1) {
        r0.zzj = r1.zza();
        r0.zzc |= 64;
    }

    static /* synthetic */ void zzl(zzaup r1, long r2) {
        r1.zzc |= TJ.FLAG_FORCESSE3;
        r1.zzk = r2;
    }

    static /* synthetic */ void zzm(zzaup r1, long r2) {
        r1.zzc |= 256;
        r1.zzl = r2;
    }

    static /* synthetic */ void zzn(zzaup r1, long r2) {
        r1.zzc |= 512;
        r1.zzm = r2;
    }

    static /* synthetic */ void zzo(zzaup r0, zzavc r1) {
        r0.zzn = r1.zza();
        r0.zzc |= Segment.SHARE_MINIMUM;
    }

    static /* synthetic */ void zzp(zzaup r1, long r2) {
        r1.zzc |= 2048;
        r1.zzo = r2;
    }

    static /* synthetic */ void zzq(zzaup r1, long r2) {
        r1.zzc |= 4096;
        r1.zzp = r2;
    }

    static /* synthetic */ void zzr(zzaup r1, long r2) {
        r1.zzc |= Segment.SIZE;
        r1.zzu = r2;
    }

    static /* synthetic */ void zzs(zzaup r1, long r2) {
        r1.zzc |= 16384;
        r1.zzv = r2;
    }

    static /* synthetic */ void zzt(zzaup r2, long r3) {
        r2.zzc |= 32768;
        r2.zzw = r3;
    }

    static /* synthetic */ void zzu(zzaup r2, long r3) {
        r2.zzc |= 65536;
        r2.zzx = r3;
    }

    static /* synthetic */ void zzv(zzaup r2, long r3) {
        r2.zzc |= 131072;
        r2.zzy = r3;
    }

    static /* synthetic */ void zzw(zzaup r2, long r3) {
        r2.zzc |= 262144;
        r2.zzz = r3;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r2, Object r3, Object r4) {
        zzhbn r5 = zzhbn.zza;
        zzato r6 = null;
        switch(r2.ordinal()) {
            case 0: goto L29;
            case 1: goto L27;
            case 2: goto L25;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        zzhdm r7 = zzb;
        if (r7 == null) goto L9;
    L18:
        return r7;
    L9:
        monitor-enter(zzaup.class);
        r7 = zzb;     // Catch: Throwable -> L15
        if (r7 != null) goto L13;
        r7 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r7;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzaup.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L25:
        zzhbu r8 = zzavb.zza;
        return zzhbo.zzbR(zza, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007᠌\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000b᠌\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ\u0014", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", r8, "zzk", "zzl", "zzm", "zzn", r8, "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB"});
    L27:
        return null;
    L5:
        throw new UnsupportedOperationException();
    L20:
        return zza;
    L22:
        return new zzauo(r6);
    L24:
        return new zzaup();
    L29:
        return (byte) 1;
    }
}
