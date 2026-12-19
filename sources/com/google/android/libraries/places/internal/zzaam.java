package com.google.android.libraries.places.internal;

import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaam extends zzafz implements zzahi {
    private static final zzaam zzb = null;
    private zzada zzA;
    private boolean zzB;
    private String zzC;
    private zzzf zzD;
    private boolean zzE;
    private String zzF;
    private int zzG;
    private String zzH;
    private String zzI;
    private int zzJ;
    private String zzK;
    private byte zzL;
    private int zzd;
    private int zze;
    private int zzf;
    private zznm zzg;
    private zzqq zzh;
    private int zzi;
    private float zzj;
    private zzagh zzk;
    private zzaby zzl;
    private zzagh zzm;
    private zzzi zzn;
    private zzzp zzo;
    private zzabq zzp;
    private zzaba zzq;
    private zzabj zzr;
    private zzabf zzs;
    private zzabv zzt;
    private zzaab zzu;
    private zzaao zzv;
    private zzabl zzw;
    private zzaae zzx;
    private zzzs zzy;
    private zzyv zzz;

    static {
        zzaam r0 = new zzaam();
        zzb = r0;
        zzafz.zzI(zzaam.class, r0);
    }

    private zzaam() {
        this.zzL = 2;
        this.zzf = 1;
        this.zzk = zzafz.zzB();
        this.zzm = zzafz.zzB();
        this.zzC = "";
        this.zzF = "";
        this.zzH = "";
        this.zzI = "";
        this.zzK = "";
    }

    public static zzaah zza() {
        return (zzaah) zzb.zzw();
    }

    static /* synthetic */ zzaam zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzaam r0, zzaby r1) {
        r1.getClass();
        r0.zzl = r1;
        r0.zzd |= 64;
    }

    static /* synthetic */ void zze(zzaam r0, zzabq r1) {
        r1.getClass();
        r0.zzp = r1;
        r0.zzd |= 512;
    }

    static /* synthetic */ void zzf(zzaam r0, zzaba r1) {
        r1.getClass();
        r0.zzq = r1;
        r0.zzd |= Segment.SHARE_MINIMUM;
    }

    static /* synthetic */ void zzg(zzaam r0, zznm r1) {
        r1.getClass();
        r0.zzg = r1;
        r0.zzd |= 4;
    }

    static /* synthetic */ void zzh(zzaam r0, zzaab r1) {
        r1.getClass();
        r0.zzu = r1;
        r0.zzd |= 16384;
    }

    static /* synthetic */ void zzi(zzaam r1, zzzf r2) {
        r2.getClass();
        r1.zzD = r2;
        r1.zzd |= 8388608;
    }

    static /* synthetic */ void zzj(zzaam r1, boolean r2) {
        r1.zzd |= 16777216;
        r1.zzE = true;
    }

    static /* synthetic */ void zzk(zzaam r2, String r3) {
        r3.getClass();
        r2.zzd |= 33554432;
        r2.zzF = r3;
    }

    static /* synthetic */ void zzl(zzaam r1, String r2) {
        r1.zzd |= 134217728;
        r1.zzH = "3.1.0";
    }

    static /* synthetic */ void zzm(zzaam r2, String r3) {
        r3.getClass();
        r2.zzd |= 1073741824;
        r2.zzK = r3;
    }

    static /* synthetic */ void zzn(zzaam r0, int r1) {
        r0.zzf = r1;
        r0.zzd |= 2;
    }

    static /* synthetic */ void zzo(zzaam r1, int r2) {
        r1.zzJ = r2 - 1;
        r1.zzd |= 536870912;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L23;
        byte r10 = 1;
        if (r9 == 2) goto L21;
        if (r9 == 3) goto L19;
        zzya r3 = null;
        if (r9 == 4) goto L17;
        if (r9 == 5) goto L15;
        if (r7 != null) goto L12;
        r10 = 0;
    L12:
        this.zzL = r10;
        return null;
    L15:
        return zzb;
    L17:
        return new zzaah(r3);
    L19:
        return new zzaam();
    L21:
        return zzafz.zzF(zzb, "\u0001!\u0000\u0001\u0001!!\u0000\u0002\u0003\u0001ဌ\u0001\u0002ဉ\u0002\u0003ᐉ\u0003\u0004\u001b\u0005ᐉ\u0006\u0006\u001b\u0007ဉ\u0007\bᐉ\b\tဌ\u0004\nခ\u0005\u000bဇ\u0015\fဉ\t\rဈ\u0016\u000eဉ\n\u000fဉ\u000b\u0010ဉ\f\u0011ဉ\r\u0012ဉ\u000e\u0013ဉ\u000f\u0014ဉ\u0010\u0015ဉ\u0011\u0016ဉ\u0012\u0017ဉ\u0013\u0018ဉ\u0017\u0019င\u0000\u001aဉ\u0014\u001bဇ\u0018\u001cဈ\u0019\u001dဌ\u001a\u001eဈ\u001b\u001fဈ\u001c ဌ\u001d!ဈ\u001e", new Object[]{"zzd", "zzf", zzaaj.zza, "zzg", "zzh", "zzk", zzade.class, "zzl", "zzm", zzzi.class, "zzn", "zzo", "zzi", zzaai.zza, "zzj", "zzB", "zzp", "zzC", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzD", "zze", "zzA", "zzE", "zzF", "zzG", zzaak.zza, "zzH", "zzI", "zzJ", zzaal.zza, "zzK"});
    L23:
        return Byte.valueOf(this.zzL);
    }
}
