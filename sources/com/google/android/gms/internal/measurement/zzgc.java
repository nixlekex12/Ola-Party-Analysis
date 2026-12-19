package com.google.android.gms.internal.measurement;

import java.util.List;
import okio.Segment;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzgc extends zzkc implements zzlk {
    public static final /* synthetic */ int zza = 0;
    private static final zzgc zze = null;
    private boolean zzA;
    private String zzB;
    private long zzC;
    private int zzD;
    private String zzE;
    private String zzF;
    private boolean zzG;
    private zzkj zzH;
    private String zzI;
    private int zzJ;
    private int zzK;
    private int zzL;
    private String zzM;
    private long zzN;
    private long zzO;
    private String zzP;
    private String zzQ;
    private int zzR;
    private String zzS;
    private zzgf zzT;
    private zzkh zzU;
    private long zzV;
    private long zzW;
    private String zzX;
    private String zzY;
    private int zzZ;
    private boolean zzaa;
    private String zzab;
    private boolean zzac;
    private zzfy zzad;
    private String zzae;
    private zzkj zzaf;
    private String zzag;
    private int zzf;
    private int zzg;
    private int zzh;
    private zzkj zzi;
    private zzkj zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private String zzp;
    private String zzq;
    private String zzr;
    private String zzs;
    private int zzt;
    private String zzu;
    private String zzv;
    private String zzw;
    private long zzx;
    private long zzy;
    private String zzz;

    static {
        zzgc r0 = new zzgc();
        zze = r0;
        zzkc.zzbM(zzgc.class, r0);
    }

    private zzgc() {
        this.zzi = zzkc.zzbG();
        this.zzj = zzkc.zzbG();
        this.zzp = "";
        this.zzq = "";
        this.zzr = "";
        this.zzs = "";
        this.zzu = "";
        this.zzv = "";
        this.zzw = "";
        this.zzz = "";
        this.zzB = "";
        this.zzE = "";
        this.zzF = "";
        this.zzH = zzkc.zzbG();
        this.zzI = "";
        this.zzM = "";
        this.zzP = "";
        this.zzQ = "";
        this.zzS = "";
        this.zzU = zzkc.zzbD();
        this.zzX = "";
        this.zzY = "";
        this.zzab = "";
        this.zzae = "";
        this.zzaf = zzkc.zzbG();
        this.zzag = "";
    }

    static /* synthetic */ void zzQ(zzgc r2, long r3) {
        r2.zzf |= 1073741824;
        r2.zzO = r3;
    }

    static /* synthetic */ void zzR(zzgc r2) {
        r2.zzf &= Integer.MAX_VALUE;
        r2.zzP = zze.zzP;
    }

    static /* synthetic */ void zzS(zzgc r1, int r2) {
        r1.zzg |= 2;
        r1.zzR = r2;
    }

    static /* synthetic */ void zzT(zzgc r0, int r1, zzfs r2) {
        r2.getClass();
        r0.zzbO();
        r0.zzi.set(r1, r2);
    }

    static /* synthetic */ void zzU(zzgc r1, String r2) {
        r2.getClass();
        r1.zzg |= 4;
        r1.zzS = r2;
    }

    static /* synthetic */ void zzV(zzgc r0, zzgf r1) {
        r1.getClass();
        r0.zzT = r1;
        r0.zzg |= 8;
    }

    static /* synthetic */ void zzW(zzgc r2, Iterable r3) {
        zzkh r0 = r2.zzU;
        if (r0.zzc() == true) goto L9;
        int r1 = r0.size();
        if (r1 != 0) goto L7;
        int r4 = 10;
    L8:
        r2.zzU = r0.zzg(r4);
        goto L9
    L7:
        r4 = r1 + r1;
    L9:
        zzil.zzbw(r3, r2.zzU);
    }

    static /* synthetic */ void zzX(zzgc r0, zzfs r1) {
        r1.getClass();
        r0.zzbO();
        r0.zzi.add(r1);
    }

    static /* synthetic */ void zzY(zzgc r1, long r2) {
        r1.zzg |= 16;
        r1.zzV = r2;
    }

    static /* synthetic */ void zzZ(zzgc r1, long r2) {
        r1.zzg |= 32;
        r1.zzW = r2;
    }

    static /* synthetic */ void zzaA(zzgc r1, String r2) {
        r2.getClass();
        r1.zzf |= 2048;
        r1.zzu = r2;
    }

    static /* synthetic */ void zzaB(zzgc r1, String r2) {
        r2.getClass();
        r1.zzf |= 4096;
        r1.zzv = r2;
    }

    static /* synthetic */ void zzaC(zzgc r1, String r2) {
        r2.getClass();
        r1.zzf |= Segment.SIZE;
        r1.zzw = r2;
    }

    static /* synthetic */ void zzaD(zzgc r1, long r2) {
        r1.zzf |= 16384;
        r1.zzx = r2;
    }

    static /* synthetic */ void zzaE(zzgc r0, long r1) {
        r0.zzf |= 32768;
        r0.zzy = 61000;
    }

    static /* synthetic */ void zzaF(zzgc r2, String r3) {
        r3.getClass();
        r2.zzf |= 65536;
        r2.zzz = r3;
    }

    static /* synthetic */ void zzaG(zzgc r2) {
        r2.zzf &= -65537;
        r2.zzz = zze.zzz;
    }

    static /* synthetic */ void zzaH(zzgc r2, boolean r3) {
        r2.zzf |= 131072;
        r2.zzA = r3;
    }

    static /* synthetic */ void zzaI(zzgc r2) {
        r2.zzf &= -131073;
        r2.zzA = false;
    }

    static /* synthetic */ void zzaJ(zzgc r2, String r3) {
        r3.getClass();
        r2.zzf |= 262144;
        r2.zzB = r3;
    }

    static /* synthetic */ void zzaK(zzgc r2) {
        r2.zzf &= -262145;
        r2.zzB = zze.zzB;
    }

    static /* synthetic */ void zzaL(zzgc r2, long r3) {
        r2.zzf |= 524288;
        r2.zzC = r3;
    }

    static /* synthetic */ void zzaM(zzgc r2, int r3) {
        r2.zzf |= 1048576;
        r2.zzD = r3;
    }

    static /* synthetic */ void zzaN(zzgc r2, String r3) {
        r2.zzf |= 2097152;
        r2.zzE = r3;
    }

    static /* synthetic */ void zzaO(zzgc r2) {
        r2.zzf &= -2097153;
        r2.zzE = zze.zzE;
    }

    static /* synthetic */ void zzaP(zzgc r2, String r3) {
        r3.getClass();
        r2.zzf |= 4194304;
        r2.zzF = r3;
    }

    static /* synthetic */ void zzaQ(zzgc r2, boolean r3) {
        r2.zzf |= 8388608;
        r2.zzG = r3;
    }

    static /* synthetic */ void zzaR(zzgc r2, Iterable r3) {
        zzkj r0 = r2.zzH;
        if (r0.zzc() == true) goto L5;
        r2.zzH = zzkc.zzbH(r0);
    L5:
        zzil.zzbw(r3, r2.zzH);
    }

    static /* synthetic */ void zzaS(zzgc r1) {
        r1.zzH = zzkc.zzbG();
    }

    static /* synthetic */ void zzaT(zzgc r2, String r3) {
        r3.getClass();
        r2.zzf |= 16777216;
        r2.zzI = r3;
    }

    static /* synthetic */ void zzaU(zzgc r2, int r3) {
        r2.zzf |= 33554432;
        r2.zzJ = r3;
    }

    static /* synthetic */ void zzaV(zzgc r1, int r2) {
        r1.zzf |= 1;
        r1.zzh = 1;
    }

    static /* synthetic */ void zzaW(zzgc r2) {
        r2.zzf &= -268435457;
        r2.zzM = zze.zzM;
    }

    static /* synthetic */ void zzaX(zzgc r2, long r3) {
        r2.zzf |= 536870912;
        r2.zzN = r3;
    }

    static /* synthetic */ void zzaa(zzgc r1, String r2) {
        r1.zzg |= TJ.FLAG_FORCESSE3;
        r1.zzY = r2;
    }

    static /* synthetic */ void zzab(zzgc r0, Iterable r1) {
        r0.zzbO();
        zzil.zzbw(r1, r0.zzi);
    }

    static /* synthetic */ void zzac(zzgc r1, String r2) {
        r2.getClass();
        r1.zzg |= Segment.SIZE;
        r1.zzae = r2;
    }

    static /* synthetic */ void zzad(zzgc r1) {
        r1.zzg &= -8193;
        r1.zzae = zze.zzae;
    }

    static /* synthetic */ void zzae(zzgc r2, Iterable r3) {
        zzkj r0 = r2.zzaf;
        if (r0.zzc() == true) goto L5;
        r2.zzaf = zzkc.zzbH(r0);
    L5:
        zzil.zzbw(r3, r2.zzaf);
    }

    static /* synthetic */ void zzaf(zzgc r1) {
        r1.zzi = zzkc.zzbG();
    }

    static /* synthetic */ void zzag(zzgc r1, String r2) {
        r2.getClass();
        r1.zzg |= 16384;
        r1.zzag = r2;
    }

    static /* synthetic */ void zzah(zzgc r0, int r1) {
        r0.zzbO();
        r0.zzi.remove(r1);
    }

    static /* synthetic */ void zzai(zzgc r0, int r1, zzgl r2) {
        r2.getClass();
        r0.zzbP();
        r0.zzj.set(r1, r2);
    }

    static /* synthetic */ void zzaj(zzgc r0, zzgl r1) {
        r1.getClass();
        r0.zzbP();
        r0.zzj.add(r1);
    }

    static /* synthetic */ void zzak(zzgc r0, Iterable r1) {
        r0.zzbP();
        zzil.zzbw(r1, r0.zzj);
    }

    static /* synthetic */ void zzal(zzgc r0, int r1) {
        r0.zzbP();
        r0.zzj.remove(r1);
    }

    static /* synthetic */ void zzam(zzgc r1, long r2) {
        r1.zzf |= 2;
        r1.zzk = r2;
    }

    static /* synthetic */ void zzan(zzgc r1, long r2) {
        r1.zzf |= 4;
        r1.zzl = r2;
    }

    static /* synthetic */ void zzao(zzgc r1, long r2) {
        r1.zzf |= 8;
        r1.zzm = r2;
    }

    static /* synthetic */ void zzap(zzgc r1, long r2) {
        r1.zzf |= 16;
        r1.zzn = r2;
    }

    static /* synthetic */ void zzaq(zzgc r2) {
        r2.zzf &= -17;
        r2.zzn = 0;
    }

    static /* synthetic */ void zzar(zzgc r1, long r2) {
        r1.zzf |= 32;
        r1.zzo = r2;
    }

    static /* synthetic */ void zzas(zzgc r2) {
        r2.zzf &= -33;
        r2.zzo = 0;
    }

    static /* synthetic */ void zzat(zzgc r0, String r1) {
        r0.zzf |= 64;
        r0.zzp = "android";
    }

    static /* synthetic */ void zzau(zzgc r1, String r2) {
        r2.getClass();
        r1.zzf |= TJ.FLAG_FORCESSE3;
        r1.zzq = r2;
    }

    static /* synthetic */ void zzav(zzgc r1) {
        r1.zzf &= -129;
        r1.zzq = zze.zzq;
    }

    static /* synthetic */ void zzaw(zzgc r1, String r2) {
        r2.getClass();
        r1.zzf |= 256;
        r1.zzr = r2;
    }

    static /* synthetic */ void zzax(zzgc r1) {
        r1.zzf &= -257;
        r1.zzr = zze.zzr;
    }

    static /* synthetic */ void zzay(zzgc r1, String r2) {
        r2.getClass();
        r1.zzf |= 512;
        r1.zzs = r2;
    }

    static /* synthetic */ void zzaz(zzgc r1, int r2) {
        r1.zzf |= Segment.SHARE_MINIMUM;
        r1.zzt = r2;
    }

    private final void zzbO() {
        zzkj r0 = this.zzi;
        if (r0.zzc() == true) goto L6;
        this.zzi = zzkc.zzbH(r0);
        return;
    }

    private final void zzbP() {
        zzkj r0 = this.zzj;
        if (r0.zzc() == true) goto L6;
        this.zzj = zzkc.zzbH(r0);
        return;
    }

    public static zzgb zzu() {
        return (zzgb) zze.zzbA();
    }

    static /* synthetic */ zzgc zzv() {
        return zze;
    }

    public final String zzA() {
        return this.zzu;
    }

    public final String zzB() {
        return this.zzw;
    }

    public final String zzC() {
        return this.zzY;
    }

    public final String zzD() {
        return this.zzr;
    }

    public final String zzE() {
        return this.zzP;
    }

    public final String zzF() {
        return this.zzI;
    }

    public final String zzG() {
        return this.zzF;
    }

    public final String zzH() {
        return this.zzE;
    }

    public final String zzI() {
        return this.zzq;
    }

    public final String zzJ() {
        return this.zzp;
    }

    public final String zzK() {
        return this.zzz;
    }

    public final String zzL() {
        return this.zzae;
    }

    public final String zzM() {
        return this.zzs;
    }

    public final List zzN() {
        return this.zzH;
    }

    public final List zzO() {
        return this.zzi;
    }

    public final List zzP() {
        return this.zzj;
    }

    public final int zza() {
        return this.zzJ;
    }

    public final boolean zzaY() {
        return this.zzA;
    }

    public final boolean zzaZ() {
        return this.zzG;
    }

    public final int zzb() {
        return this.zzD;
    }

    public final boolean zzba() {
        if ((this.zzf & 1073741824) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbb() {
        if ((this.zzf & 33554432) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbc() {
        if ((this.zzf & 1048576) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbd() {
        if ((this.zzf & 536870912) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbe() {
        if ((this.zzg & TJ.FLAG_FORCESSE3) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbf() {
        if ((this.zzf & 524288) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbg() {
        if ((this.zzg & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbh() {
        if ((this.zzf & 8) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbi() {
        if ((this.zzf & 16384) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbj() {
        if ((this.zzf & 131072) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbk() {
        if ((this.zzf & 32) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbl() {
        if ((this.zzf & 16) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbm() {
        if ((this.zzf & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public final boolean zzbn() {
        if ((this.zzg & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbo() {
        if ((this.zzf & 8388608) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbp() {
        if ((this.zzg & Segment.SIZE) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbq() {
        if ((this.zzf & 4) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbr() {
        if ((this.zzf & Segment.SHARE_MINIMUM) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbs() {
        if ((this.zzf & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzbt() {
        if ((this.zzf & 32768) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final int zzc() {
        return this.zzi.size();
    }

    public final int zzd() {
        return this.zzh;
    }

    public final int zze() {
        return this.zzR;
    }

    public final int zzf() {
        return this.zzt;
    }

    public final int zzg() {
        return this.zzj.size();
    }

    public final long zzh() {
        return this.zzO;
    }

    public final long zzi() {
        return this.zzN;
    }

    public final long zzj() {
        return this.zzC;
    }

    public final long zzk() {
        return this.zzV;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzfj r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zze;
    L14:
        return new zzgb(r10);
    L16:
        return new zzgc();
    L18:
        return zzkc.zzbL(zze, "\u00014\u0000\u0002\u0001A4\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5ဌ(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.", new Object[]{"zzf", "zzg", "zzh", "zzi", zzfs.class, "zzj", zzgl.class, "zzk", "zzl", "zzm", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB", "zzC", "zzD", "zzE", "zzF", "zzn", "zzG", "zzH", zzfo.class, "zzI", "zzJ", "zzK", "zzL", "zzM", "zzN", "zzO", "zzP", "zzQ", "zzR", "zzS", "zzT", "zzU", "zzV", "zzW", "zzX", "zzY", "zzZ", zzfk.zza, "zzaa", "zzab", "zzac", "zzad", "zzae", "zzaf", "zzag"});
    L20:
        return (byte) 1;
    }

    public final long zzm() {
        return this.zzm;
    }

    public final long zzn() {
        return this.zzx;
    }

    public final long zzo() {
        return this.zzo;
    }

    public final long zzp() {
        return this.zzn;
    }

    public final long zzq() {
        return this.zzl;
    }

    public final long zzr() {
        return this.zzk;
    }

    public final long zzs() {
        return this.zzy;
    }

    public final zzfs zzt(int r2) {
        return (zzfs) this.zzi.get(r2);
    }

    public final zzgl zzw(int r2) {
        return (zzgl) this.zzj.get(r2);
    }

    public final String zzx() {
        return this.zzS;
    }

    public final String zzy() {
        return this.zzv;
    }

    public final String zzz() {
        return this.zzB;
    }
}
