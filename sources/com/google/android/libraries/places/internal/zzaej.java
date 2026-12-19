package com.google.android.libraries.places.internal;

/* JADX INFO: loaded from: classes3.dex */
public final class zzaej extends zzafz implements zzahi {
    private static final zzaej zzb = null;
    private int zzd;
    private int zze;
    private zzadn zzf;
    private zzadn zzg;
    private zzagh zzh;
    private int zzi;
    private int zzj;
    private int zzk;
    private int zzl;
    private int zzm;
    private zzadn zzn;
    private zzadq zzo;
    private zzadw zzp;
    private int zzq;
    private int zzr;
    private zzadt zzs;
    private byte zzt;

    static {
        zzaej r0 = new zzaej();
        zzb = r0;
        zzafz.zzI(zzaej.class, r0);
    }

    private zzaej() {
        this.zzt = 2;
        this.zzh = zzafz.zzB();
    }

    static /* synthetic */ zzaej zza() {
        return zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzafz
    protected final Object zzb(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L23;
        byte r10 = 1;
        if (r9 == 2) goto L21;
        if (r9 == 3) goto L19;
        zzaeh r3 = null;
        if (r9 == 4) goto L17;
        if (r9 == 5) goto L15;
        if (r7 != null) goto L12;
        r10 = 0;
    L12:
        this.zzt = r10;
        return null;
    L15:
        return zzb;
    L17:
        return new zzaei(r3);
    L19:
        return new zzaej();
    L21:
        return zzafz.zzF(zzb, "\u0001\u000f\u0000\u0001\u0002\u0010\u000f\u0000\u0001\u0001\u0002ᔄ\u0000\u0003ဉ\u0001\u0004ဉ\u0002\u0005\u001b\u0006င\u0003\u0007င\u0004\bင\u0005\tင\u0006\nင\u0007\u000bဉ\b\fဉ\t\rဉ\n\u000eင\u000b\u000fင\f\u0010ဉ\r", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", zzaeg.class, "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs"});
    L23:
        return Byte.valueOf(this.zzt);
    }
}
