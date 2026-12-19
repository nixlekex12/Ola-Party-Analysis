package com.google.android.gms.internal.ads;

import java.util.List;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhjh extends zzhbo implements zzhdf {
    private static final zzhjh zza = null;
    private static volatile zzhdm zzb;
    private zzhca zzA;
    private zzhca zzB;
    private zzhjb zzC;
    private zzhca zzD;
    private zzhgt zzE;
    private String zzF;
    private zzhgj zzG;
    private zzhca zzH;
    private zzhhs zzI;
    private int zzJ;
    private zzhca zzK;
    private zzhca zzL;
    private long zzM;
    private zzhjg zzN;
    private zzhhz zzO;
    private byte zzP;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf;
    private String zzg;
    private String zzh;
    private zzhgp zzi;
    private zzhca zzj;
    private zzhca zzk;
    private String zzl;
    private zzhij zzm;
    private boolean zzn;
    private zzhca zzo;
    private String zzp;
    private boolean zzu;
    private boolean zzv;
    private zzhac zzw;
    private zzhit zzx;
    private boolean zzy;
    private String zzz;

    static {
        zzhjh r0 = new zzhjh();
        zza = r0;
        zzhbo.zzca(zzhjh.class, r0);
    }

    private zzhjh() {
        this.zzP = 2;
        this.zzf = "";
        this.zzg = "";
        this.zzh = "";
        this.zzj = zzhbo.zzbK();
        this.zzk = zzhbo.zzbK();
        this.zzl = "";
        this.zzo = zzhbo.zzbK();
        this.zzp = "";
        this.zzw = zzhac.zzb;
        this.zzz = "";
        this.zzA = zzhbo.zzbK();
        this.zzB = zzhbo.zzbK();
        this.zzD = zzhbo.zzbK();
        this.zzF = "";
        this.zzH = zzhbo.zzbK();
        this.zzK = zzhbo.zzbK();
        this.zzL = zzhbo.zzbK();
    }

    public static zzhgn zzc() {
        return (zzhgn) zza.zzaZ();
    }

    static /* synthetic */ zzhjh zze() {
        return zza;
    }

    static /* synthetic */ void zzi(zzhjh r0, zzhim r1) {
        r0.zzd = r1.zza();
        r0.zzc |= 1;
    }

    static /* synthetic */ void zzj(zzhjh r1, String r2) {
        r2.getClass();
        r1.zzc |= 4;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzk(zzhjh r1, String r2) {
        r2.getClass();
        r1.zzc |= 8;
        r1.zzg = r2;
    }

    static /* synthetic */ void zzl(zzhjh r0, zzhgp r1) {
        r1.getClass();
        r0.zzi = r1;
        r0.zzc |= 32;
    }

    static /* synthetic */ void zzm(zzhjh r2, zzhir r3) {
        r3.getClass();
        zzhca r0 = r2.zzj;
        if (r0.zzc() == true) goto L5;
        r2.zzj = zzhbo.zzbL(r0);
    L5:
        r2.zzj.add(r3);
    }

    static /* synthetic */ void zzn(zzhjh r1, String r2) {
        r1.zzc |= 64;
        r1.zzl = r2;
    }

    static /* synthetic */ void zzo(zzhjh r1) {
        r1.zzc &= -65;
        r1.zzl = zza.zzl;
    }

    static /* synthetic */ void zzp(zzhjh r0, zzhij r1) {
        r1.getClass();
        r0.zzm = r1;
        r0.zzc |= TJ.FLAG_FORCESSE3;
    }

    static /* synthetic */ void zzq(zzhjh r0, zzhit r1) {
        r1.getClass();
        r0.zzx = r1;
        r0.zzc |= Segment.SIZE;
    }

    static /* synthetic */ void zzr(zzhjh r2, Iterable r3) {
        zzhca r0 = r2.zzA;
        if (r0.zzc() == true) goto L5;
        r2.zzA = zzhbo.zzbL(r0);
    L5:
        zzgzi.zzaQ(r3, r2.zzA);
    }

    static /* synthetic */ void zzs(zzhjh r2, Iterable r3) {
        zzhca r0 = r2.zzB;
        if (r0.zzc() == true) goto L5;
        r2.zzB = zzhbo.zzbL(r0);
    L5:
        zzgzi.zzaQ(r3, r2.zzB);
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r3, Object r4, Object r5) {
        zzhbn r6 = zzhbn.zza;
        zzhfr r7 = null;
        byte r0 = 1;
        switch(r3.ordinal()) {
            case 0: goto L32;
            case 1: goto L27;
            case 2: goto L26;
            case 3: goto L24;
            case 4: goto L22;
            case 5: goto L20;
            case 6: goto L6;
            default: goto L5;
        };
    L6:
        zzhdm r8 = zzb;
        if (r8 == null) goto L9;
    L18:
        return r8;
    L9:
        monitor-enter(zzhjh.class);
        r8 = zzb;     // Catch: Throwable -> L15
        if (r8 != null) goto L13;
        r8 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r8;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzhjh.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L27:
        if (r4 != null) goto L29;
        r0 = 0;
    L29:
        this.zzP = r0;
        return null;
    L5:
        throw new UnsupportedOperationException();
    L20:
        return zza;
    L22:
        return new zzhgn(r7);
    L24:
        return new zzhjh();
    L26:
        return zzhbo.zzbR(zza, "\u0001\"\u0000\u0001\u0001\"\"\u0000\t\u0001\u0001ဈ\u0002\u0002ဈ\u0003\u0003ဈ\u0004\u0004Л\u0005ဇ\b\u0006\u001a\u0007ဈ\t\bဇ\n\tဇ\u000b\n᠌\u0000\u000b᠌\u0001\fဉ\u0005\rဈ\u0006\u000eဉ\u0007\u000fည\f\u0010\u001b\u0011ဉ\r\u0012ဇ\u000e\u0013ဈ\u000f\u0014\u001a\u0015\u001a\u0016ဉ\u0010\u0017\u001b\u0018ဉ\u0011\u0019ဈ\u0012\u001aဉ\u0013\u001b\u001b\u001cဉ\u0014\u001d᠌\u0015\u001e\u001b\u001f\u001b ဂ\u0016!ဉ\u0017\"ဉ\u0018", new Object[]{"zzc", "zzf", "zzg", "zzh", "zzj", zzhir.class, "zzn", "zzo", "zzp", "zzu", "zzv", "zzd", zzhil.zza, "zze", zzhgl.zza, "zzi", "zzl", "zzm", "zzw", "zzk", zzhjl.class, "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", zzhjv.class, "zzE", "zzF", "zzG", "zzH", zzhhb.class, "zzI", "zzJ", zzhiy.zza, "zzK", zzhhx.class, "zzL", zzhie.class, "zzM", "zzN", "zzO"});
    L32:
        return Byte.valueOf(this.zzP);
    }

    public final String zzf() {
        return this.zzl;
    }

    public final String zzg() {
        return this.zzf;
    }

    public final List zzh() {
        return this.zzj;
    }
}
