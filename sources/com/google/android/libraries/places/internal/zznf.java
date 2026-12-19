package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zznf extends zzafz implements zzahi {
    private static final zznf zzb = null;
    private zzbo zzA;
    private zzbi zzB;
    private byte zzC;
    private int zzd;
    private int zze;
    private zzaam zzf;
    private zzph zzg;
    private zzadh zzh;
    private zzxj zzi;
    private zzsr zzj;
    private zzqc zzk;
    private zzpb zzl;
    private zzoh zzm;
    private zzpw zzn;
    private zzur zzo;
    private zzvh zzp;
    private zzvk zzq;
    private zznr zzr;
    private zzqy zzs;
    private zzc zzt;
    private zzam zzu;
    private zzau zzv;
    private zzce zzw;
    private zzax zzx;
    private zzbe zzy;
    private zzad zzz;

    static {
        zznf r0 = new zznf();
        zzb = r0;
        zzafz.zzI(zznf.class, r0);
    }

    private zznf() {
        this.zzC = 2;
        this.zze = 1;
    }

    public static zznd zza() {
        return (zznd) zzb.zzw();
    }

    static /* synthetic */ zznf zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zznf r0, zzaam r1) {
        r1.getClass();
        r0.zzf = r1;
        r0.zzd |= 2;
    }

    static /* synthetic */ void zze(zznf r1, int r2) {
        r1.zze = 1;
        r1.zzd = 1 | r1.zzd;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L23;
        byte r10 = 1;
        if (r9 == 2) goto L21;
        if (r9 == 3) goto L19;
        zznc r3 = null;
        if (r9 == 4) goto L17;
        if (r9 == 5) goto L15;
        if (r7 != null) goto L12;
        r10 = 0;
    L12:
        this.zzC = r10;
        return null;
    L15:
        return zzb;
    L17:
        return new zznd(r3);
    L19:
        return new zznf();
    L21:
        return zzafz.zzF(zzb, "\u0001\u0018\u0000\u0001\u0001\u0019\u0018\u0000\u0000\u0002\u0001ဌ\u0000\u0002ᐉ\u0001\u0003ᐉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000fဉ\r\u0010ဉ\u000e\u0011ဉ\u000f\u0012ဉ\u0010\u0013ဉ\u0011\u0014ဉ\u0012\u0015ဉ\u0013\u0016ဉ\u0014\u0017ဉ\u0015\u0018ဉ\u0016\u0019ဉ\u0017", new Object[]{"zzd", "zze", zzne.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB"});
    L23:
        return Byte.valueOf(this.zzC);
    }
}
