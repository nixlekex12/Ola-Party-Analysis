package com.google.android.libraries.places.internal;

import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaby extends zzafz implements zzahi {
    private static final zzaby zzb = null;
    private int zzd;
    private int zze;
    private String zzf;
    private String zzg;
    private zzzk zzh;
    private zzach zzi;
    private zzaav zzj;
    private zzzu zzk;
    private zzaat zzl;
    private zzzw zzm;
    private zzaar zzn;
    private zzacj zzo;
    private zzacj zzp;
    private zzaax zzq;
    private zzaag zzr;
    private zzaca zzs;
    private zzacc zzt;
    private zzabn zzu;
    private zzabd zzv;
    private zzace zzw;
    private byte zzx;

    static {
        zzaby r0 = new zzaby();
        zzb = r0;
        zzafz.zzI(zzaby.class, r0);
    }

    private zzaby() {
        this.zzx = 2;
        this.zzf = "";
        this.zzg = "";
    }

    public static zzabw zza() {
        return (zzabw) zzb.zzw();
    }

    static /* synthetic */ zzaby zzc() {
        return zzb;
    }

    static /* synthetic */ void zzd(zzaby r1, String r2) {
        r2.getClass();
        r1.zzd |= 2;
        r1.zzf = r2;
    }

    static /* synthetic */ void zze(zzaby r1, String r2) {
        r2.getClass();
        r1.zzd |= 4;
        r1.zzg = r2;
    }

    static /* synthetic */ void zzf(zzaby r0, zzaat r1) {
        r1.getClass();
        r0.zzl = r1;
        r0.zzd |= TJ.FLAG_FORCESSE3;
    }

    static /* synthetic */ void zzg(zzaby r0, zzzw r1) {
        r1.getClass();
        r0.zzm = r1;
        r0.zzd |= 256;
    }

    static /* synthetic */ void zzh(zzaby r0, int r1) {
        r0.zze = r1 - 1;
        r0.zzd |= 1;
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
        this.zzx = r10;
        return null;
    L15:
        return zzb;
    L17:
        return new zzabw(r3);
    L19:
        return new zzaby();
    L21:
        return zzafz.zzF(zzb, "\u0001\u0013\u0000\u0001\u0001\u0013\u0013\u0000\u0000\u0004\u0001ဌ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဉ\u0003\u0005ᐉ\u0004\u0006ᐉ\u0005\u0007ᐉ\u0006\bဉ\u0007\tᐉ\b\nဉ\t\u000bဉ\u000b\fဉ\n\rဉ\f\u000eဉ\r\u000fဉ\u000e\u0010ဉ\u000f\u0011ဉ\u0010\u0012ဉ\u0011\u0013ဉ\u0012", new Object[]{"zzd", "zze", zzabx.zza, "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzp", "zzo", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw"});
    L23:
        return Byte.valueOf(this.zzx);
    }
}
