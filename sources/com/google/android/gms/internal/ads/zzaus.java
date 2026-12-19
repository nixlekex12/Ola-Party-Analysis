package com.google.android.gms.internal.ads;

import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaus extends zzhbo implements zzhdf {
    private static final zzaus zza = null;
    private static volatile zzhdm zzb;
    private long zzA;
    private long zzB;
    private long zzC;
    private long zzD;
    private long zzE;
    private String zzF;
    private String zzG;
    private String zzH;
    private long zzI;
    private long zzJ;
    private long zzK;
    private String zzL;
    private long zzM;
    private long zzN;
    private long zzO;
    private zzauu zzP;
    private long zzQ;
    private long zzR;
    private long zzS;
    private long zzT;
    private long zzU;
    private long zzV;
    private String zzW;
    private String zzX;
    private long zzY;
    private int zzZ;
    private int zzaA;
    private String zzaB;
    private zzhca zzaC;
    private int zzaD;
    private zzhca zzaE;
    private zzaun zzaF;
    private String zzaG;
    private long zzaH;
    private long zzaI;
    private long zzaJ;
    private long zzaK;
    private long zzaL;
    private long zzaM;
    private String zzaN;
    private zzauc zzaO;
    private zzaue zzaP;
    private long zzaQ;
    private long zzaR;
    private int zzaS;
    private long zzaT;
    private String zzaU;
    private int zzaV;
    private boolean zzaW;
    private String zzaX;
    private long zzaY;
    private zzavh zzaZ;
    private int zzaa;
    private long zzab;
    private long zzac;
    private long zzad;
    private long zzae;
    private long zzaf;
    private int zzag;
    private zzaup zzah;
    private zzhca zzai;
    private zzaur zzaj;
    private long zzak;
    private long zzal;
    private long zzam;
    private long zzan;
    private long zzao;
    private long zzap;
    private long zzaq;
    private long zzar;
    private String zzas;
    private long zzat;
    private int zzau;
    private int zzav;
    private int zzaw;
    private zzavj zzax;
    private long zzay;
    private int zzaz;
    private long zzba;
    private String zzbb;
    private int zzc;
    private int zzd;
    private int zze;
    private String zzf;
    private String zzg;
    private long zzh;
    private long zzi;
    private long zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private long zzp;
    private long zzu;
    private String zzv;
    private long zzw;
    private long zzx;
    private long zzy;
    private long zzz;

    static {
        zzaus r0 = new zzaus();
        zza = r0;
        zzhbo.zzca(zzaus.class, r0);
    }

    private zzaus() {
        this.zzf = "";
        this.zzg = "";
        this.zzv = "";
        this.zzF = "";
        this.zzG = "D";
        this.zzH = "";
        this.zzL = "";
        this.zzN = -1;
        this.zzO = -1;
        this.zzQ = -1;
        this.zzR = -1;
        this.zzS = -1;
        this.zzT = -1;
        this.zzU = -1;
        this.zzV = -1;
        this.zzW = "D";
        this.zzX = "D";
        this.zzY = -1;
        this.zzZ = 1000;
        this.zzaa = 1000;
        this.zzab = -1;
        this.zzac = -1;
        this.zzad = -1;
        this.zzae = -1;
        this.zzaf = -1;
        this.zzag = 1000;
        this.zzai = zzhbo.zzbK();
        this.zzak = -1;
        this.zzal = -1;
        this.zzam = -1;
        this.zzan = -1;
        this.zzao = -1;
        this.zzap = -1;
        this.zzaq = -1;
        this.zzar = -1;
        this.zzas = "D";
        this.zzat = -1;
        this.zzay = -1;
        this.zzaz = 1000;
        this.zzaA = 1000;
        this.zzaB = "D";
        this.zzaC = zzhbo.zzbK();
        this.zzaD = 1000;
        this.zzaE = zzhbo.zzbK();
        this.zzaG = "";
        this.zzaH = -1;
        this.zzaI = -1;
        this.zzaJ = -1;
        this.zzaK = -1;
        this.zzaM = -1;
        this.zzaN = "";
        this.zzaQ = -1;
        this.zzaR = -1;
        this.zzaU = "";
        this.zzaV = 2;
        this.zzaX = "";
        this.zzba = -1;
        this.zzbb = "";
    }

    static /* synthetic */ void zzA(zzaus r2, long r3) {
        r2.zzc |= 67108864;
        r2.zzJ = r3;
    }

    static /* synthetic */ void zzB(zzaus r2, long r3) {
        r2.zzc |= 134217728;
        r2.zzK = r3;
    }

    static /* synthetic */ void zzC(zzaus r2, String r3) {
        r3.getClass();
        r2.zzc |= 268435456;
        r2.zzL = r3;
    }

    static /* synthetic */ void zzD(zzaus r2, long r3) {
        r2.zzc |= 536870912;
        r2.zzM = r3;
    }

    static /* synthetic */ void zzE(zzaus r2, long r3) {
        r2.zzc |= 1073741824;
        r2.zzN = r3;
    }

    static /* synthetic */ void zzF(zzaus r2, long r3) {
        r2.zzc |= Integer.MIN_VALUE;
        r2.zzO = r3;
    }

    static /* synthetic */ void zzG(zzaus r1, long r2) {
        r1.zzd |= 2;
        r1.zzQ = r2;
    }

    static /* synthetic */ void zzH(zzaus r1, long r2) {
        r1.zzd |= 4;
        r1.zzR = r2;
    }

    static /* synthetic */ void zzI(zzaus r1, long r2) {
        r1.zzd |= 8;
        r1.zzS = r2;
    }

    static /* synthetic */ void zzJ(zzaus r1, long r2) {
        r1.zzd |= 16;
        r1.zzT = r2;
    }

    static /* synthetic */ void zzK(zzaus r1, long r2) {
        r1.zzd |= 32;
        r1.zzU = r2;
    }

    static /* synthetic */ void zzL(zzaus r1, long r2) {
        r1.zzd |= 64;
        r1.zzV = r2;
    }

    static /* synthetic */ void zzM(zzaus r1, String r2) {
        r2.getClass();
        r1.zzd |= TJ.FLAG_FORCESSE3;
        r1.zzW = r2;
    }

    static /* synthetic */ void zzN(zzaus r1, String r2) {
        r2.getClass();
        r1.zzd |= 256;
        r1.zzX = r2;
    }

    static /* synthetic */ void zzO(zzaus r0, zzavc r1) {
        r0.zzZ = r1.zza();
        r0.zzd |= Segment.SHARE_MINIMUM;
    }

    static /* synthetic */ void zzP(zzaus r0, zzavc r1) {
        r0.zzaa = r1.zza();
        r0.zzd |= 2048;
    }

    static /* synthetic */ void zzQ(zzaus r1, long r2) {
        r1.zzd |= 4096;
        r1.zzab = r2;
    }

    static /* synthetic */ void zzR(zzaus r1, long r2) {
        r1.zzd |= Segment.SIZE;
        r1.zzac = r2;
    }

    static /* synthetic */ void zzS(zzaus r1, long r2) {
        r1.zzd |= 16384;
        r1.zzad = r2;
    }

    static /* synthetic */ void zzT(zzaus r1, zzavc r2) {
        r1.zzag = r2.zza();
        r1.zzd |= 131072;
    }

    static /* synthetic */ void zzU(zzaus r1, zzaup r2) {
        r2.getClass();
        r1.zzah = r2;
        r1.zzd |= 262144;
    }

    static /* synthetic */ void zzV(zzaus r2, zzaup r3) {
        r3.getClass();
        zzhca r0 = r2.zzai;
        if (r0.zzc() == true) goto L5;
        r2.zzai = zzhbo.zzbL(r0);
    L5:
        r2.zzai.add(r3);
    }

    static /* synthetic */ void zzW(zzaus r1) {
        r1.zzai = zzhbo.zzbK();
    }

    static /* synthetic */ void zzX(zzaus r1, zzaur r2) {
        r2.getClass();
        r1.zzaj = r2;
        r1.zzd |= 524288;
    }

    static /* synthetic */ void zzY(zzaus r2, long r3) {
        r2.zzd |= 2097152;
        r2.zzal = r3;
    }

    static /* synthetic */ void zzZ(zzaus r2, long r3) {
        r2.zzd |= 4194304;
        r2.zzam = r3;
    }

    public static zzatp zza() {
        return (zzatp) zza.zzaZ();
    }

    static /* synthetic */ void zzaa(zzaus r2, long r3) {
        r2.zzd |= 8388608;
        r2.zzan = r3;
    }

    static /* synthetic */ void zzab(zzaus r2, long r3) {
        r2.zzd |= 67108864;
        r2.zzaq = r3;
    }

    static /* synthetic */ void zzac(zzaus r2, long r3) {
        r2.zzd |= 134217728;
        r2.zzar = r3;
    }

    static /* synthetic */ void zzad(zzaus r2, String r3) {
        r3.getClass();
        r2.zzd |= 268435456;
        r2.zzas = r3;
    }

    static /* synthetic */ void zzae(zzaus r0, zzavc r1) {
        r0.zzaz = r1.zza();
        r0.zze |= 8;
    }

    static /* synthetic */ void zzaf(zzaus r0, zzavc r1) {
        r0.zzaA = r1.zza();
        r0.zze |= 16;
    }

    static /* synthetic */ void zzag(zzaus r1, long r2) {
        r1.zze |= 512;
        r1.zzaH = r2;
    }

    static /* synthetic */ void zzah(zzaus r1, long r2) {
        r1.zze |= Segment.SHARE_MINIMUM;
        r1.zzaI = r2;
    }

    static /* synthetic */ void zzai(zzaus r1, long r2) {
        r1.zze |= 2048;
        r1.zzaJ = r2;
    }

    static /* synthetic */ void zzaj(zzaus r1, long r2) {
        r1.zze |= 4096;
        r1.zzaK = r2;
    }

    static /* synthetic */ void zzak(zzaus r2, String r3) {
        r3.getClass();
        r2.zze |= 32768;
        r2.zzaN = r3;
    }

    static /* synthetic */ void zzal(zzaus r1, zzauh r2) {
        r1.zzaS = r2.zza();
        r1.zze |= 1048576;
    }

    static /* synthetic */ void zzam(zzaus r2, String r3) {
        r3.getClass();
        r2.zze |= 4194304;
        r2.zzaU = r3;
    }

    static /* synthetic */ void zzan(zzaus r1, zzatx r2) {
        r1.zzaV = r2.zza();
        r1.zze |= 8388608;
    }

    static /* synthetic */ void zzao(zzaus r2, boolean r3) {
        r2.zze |= 16777216;
        r2.zzaW = r3;
    }

    static /* synthetic */ void zzap(zzaus r2, long r3) {
        r2.zze |= 67108864;
        r2.zzaY = r3;
    }

    static /* synthetic */ zzaus zzd() {
        return zza;
    }

    public static zzaus zze() {
        return zza;
    }

    public static zzaus zzf(byte[] r1, zzhay r2) throws zzhcd {
        return (zzaus) zzhbo.zzbx(zza, r1, r2);
    }

    static /* synthetic */ void zzj(zzaus r1, String r2) {
        r2.getClass();
        r1.zzc |= 1;
        r1.zzf = r2;
    }

    static /* synthetic */ void zzk(zzaus r1, String r2) {
        r2.getClass();
        r1.zzc |= 2;
        r1.zzg = r2;
    }

    static /* synthetic */ void zzl(zzaus r1, long r2) {
        r1.zzc |= 4;
        r1.zzh = r2;
    }

    static /* synthetic */ void zzm(zzaus r1, long r2) {
        r1.zzc |= 16;
        r1.zzj = r2;
    }

    static /* synthetic */ void zzn(zzaus r1, long r2) {
        r1.zzc |= 32;
        r1.zzk = r2;
    }

    static /* synthetic */ void zzo(zzaus r1, long r2) {
        r1.zzc |= Segment.SHARE_MINIMUM;
        r1.zzp = r2;
    }

    static /* synthetic */ void zzp(zzaus r1, long r2) {
        r1.zzc |= 2048;
        r1.zzu = r2;
    }

    static /* synthetic */ void zzq(zzaus r1, long r2) {
        r1.zzc |= Segment.SIZE;
        r1.zzw = r2;
    }

    static /* synthetic */ void zzr(zzaus r1, long r2) {
        r1.zzc |= 16384;
        r1.zzx = r2;
    }

    static /* synthetic */ void zzs(zzaus r2, long r3) {
        r2.zzc |= 32768;
        r2.zzy = r3;
    }

    static /* synthetic */ void zzt(zzaus r2, long r3) {
        r2.zzc |= 65536;
        r2.zzz = r3;
    }

    static /* synthetic */ void zzu(zzaus r2, long r3) {
        r2.zzc |= 524288;
        r2.zzC = r3;
    }

    static /* synthetic */ void zzv(zzaus r2, long r3) {
        r2.zzc |= 1048576;
        r2.zzD = r3;
    }

    static /* synthetic */ void zzw(zzaus r2, long r3) {
        r2.zzc |= 2097152;
        r2.zzE = r3;
    }

    static /* synthetic */ void zzx(zzaus r2, String r3) {
        r3.getClass();
        r2.zzc |= 4194304;
        r2.zzF = r3;
    }

    static /* synthetic */ void zzy(zzaus r2, String r3) {
        r3.getClass();
        r2.zzc |= 16777216;
        r2.zzH = r3;
    }

    static /* synthetic */ void zzz(zzaus r2, long r3) {
        r2.zzc |= 33554432;
        r2.zzI = r3;
    }

    public final boolean zzaq() {
        return this.zzaW;
    }

    public final boolean zzar() {
        if ((this.zzc & 4194304) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzas() {
        if ((this.zze & 134217728) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final zzatx zzc() {
        zzatx r0 = zzatx.zzb(this.zzaV);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzatx.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhbo
    protected final Object zzde(zzhbn r4, Object r5, Object r6) {
        zzhbn r7 = zzhbn.zza;
        zzato r8 = null;
        switch(r4.ordinal()) {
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
        zzhdm r9 = zzb;
        if (r9 == null) goto L9;
    L18:
        return r9;
    L9:
        monitor-enter(zzaus.class);
        r9 = zzb;     // Catch: Throwable -> L15
        if (r9 != null) goto L13;
        r9 = new zzhbj(zza);     // Catch: Throwable -> L15
        zzb = r9;     // Catch: Throwable -> L15
    L13:
        monitor-exit(zzaus.class);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        throw th;
    L25:
        zzhbu r10 = zzavb.zza;
        return zzhbo.zzbR(zza, "\u0001a\u0000\u0003\u0001Įa\u0000\u0003\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000bဂ\n\fဂ\u000b\rဈ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂU\u0016ဂ\u0014\u0017ဂ\u0015\u0018ဈV\u0019ဂZ\u001a᠌W\u001bဈ\u0016\u001cဇX\u001dဈ\u0018\u001eဈY\u001fဂ\u0019 ဂ\u001a!ဂ\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဂ\u001f&ဉ 'ဂ!(ဂ\")ဂ#*ဂ$+\u001b,ဂ%-ဂ&.ဈ'/ဈ(0᠌*1᠌+2ဉ23ဂ,4ဂ-5ဂ.6ဂ/7ဂ08᠌19ဉ3:ဂ4;ဂ5<ဂ6=ဂ7>ဂ:?ဂ;@ဂ=A᠌>B᠌?Cဈ<D᠌@EဉAFဂBGဂ8Hဂ9I᠌CJဂ)Kဈ\u0017L᠌DMဈEN\u001bO᠌FP\u001bQဉGRဈHSဂITဂJUဂKVဂLWဂMXဂNYဈOZဉP[ဉQ\\ဂR]ဂS^᠌TÉဉ[ĭဂ\\Įဈ]", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzaT", "zzD", "zzE", "zzaU", "zzaY", "zzaV", zzatw.zza, "zzF", "zzaW", "zzH", "zzaX", "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzai", zzaup.class, "zzU", "zzV", "zzW", "zzX", "zzZ", r10, "zzaa", r10, "zzah", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag", r10, "zzaj", "zzak", "zzal", "zzam", "zzan", "zzaq", "zzar", "zzat", "zzau", zzauy.zza, "zzav", zzave.zza, "zzas", "zzaw", zzatr.zza, "zzax", "zzay", "zzao", "zzap", "zzaz", r10, "zzY", "zzG", "zzaA", r10, "zzaB", "zzaC", zzaul.class, "zzaD", r10, "zzaE", zzatu.class, "zzaF", "zzaG", "zzaH", "zzaI", "zzaJ", "zzaK", "zzaL", "zzaM", "zzaN", "zzaO", "zzaP", "zzaQ", "zzaR", "zzaS", zzaug.zza, "zzaZ", "zzba", "zzbb"});
    L27:
        return null;
    L5:
        throw new UnsupportedOperationException();
    L20:
        return zza;
    L22:
        return new zzatp(r8);
    L24:
        return new zzaus();
    L29:
        return (byte) 1;
    }

    public final zzavh zzg() {
        zzavh r0 = this.zzaZ;
        if (r0 == null) goto L5;
        return r0;
    L5:
        return zzavh.zzd();
    }

    public final String zzh() {
        return this.zzaU;
    }

    public final String zzi() {
        return this.zzF;
    }
}
