package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfe extends zzkc implements zzlk {
    private static final zzfe zza = null;
    private int zze;
    private long zzf;
    private String zzg;
    private int zzh;
    private zzkj zzi;
    private zzkj zzj;
    private zzkj zzk;
    private String zzl;
    private boolean zzm;
    private zzkj zzn;
    private zzkj zzo;
    private String zzp;

    static {
        zzfe r0 = new zzfe();
        zza = r0;
        zzkc.zzbM(zzfe.class, r0);
    }

    private zzfe() {
        this.zzg = "";
        this.zzi = zzkc.zzbG();
        this.zzj = zzkc.zzbG();
        this.zzk = zzkc.zzbG();
        this.zzl = "";
        this.zzn = zzkc.zzbG();
        this.zzo = zzkc.zzbG();
        this.zzp = "";
    }

    public static zzfd zze() {
        return (zzfd) zza.zzbA();
    }

    static /* synthetic */ zzfe zzf() {
        return zza;
    }

    public static zzfe zzg() {
        return zza;
    }

    static /* synthetic */ void zzo(zzfe r2, int r3, zzfc r4) {
        r4.getClass();
        zzkj r0 = r2.zzj;
        if (r0.zzc() == true) goto L5;
        r2.zzj = zzkc.zzbH(r0);
    L5:
        r2.zzj.set(r3, r4);
    }

    static /* synthetic */ void zzp(zzfe r1) {
        r1.zzk = zzkc.zzbG();
    }

    public final int zza() {
        return this.zzn.size();
    }

    public final int zzb() {
        return this.zzj.size();
    }

    public final long zzc() {
        return this.zzf;
    }

    public final zzfc zzd(int r2) {
        return (zzfc) this.zzj.get(r2);
    }

    public final String zzh() {
        return this.zzg;
    }

    public final String zzi() {
        return this.zzp;
    }

    public final List zzj() {
        return this.zzk;
    }

    public final List zzk() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.measurement.zzkc
    protected final Object zzl(int r6, Object r7, Object r8) {
        int r9 = r6 - 1;
        if (r9 == 0) goto L20;
        if (r9 == 2) goto L18;
        if (r9 == 3) goto L16;
        zzey r10 = null;
        if (r9 == 4) goto L14;
        if (r9 == 5) goto L12;
        return null;
    L12:
        return zza;
    L14:
        return new zzfd(r10);
    L16:
        return new zzfe();
    L18:
        return zzkc.zzbL(zza, "\u0001\u000b\u0000\u0001\u0001\u000b\u000b\u0000\u0005\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003င\u0002\u0004\u001b\u0005\u001b\u0006\u001b\u0007ဈ\u0003\bဇ\u0004\t\u001b\n\u001b\u000bဈ\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", zzfi.class, "zzj", zzfc.class, "zzk", zzeh.class, "zzl", "zzm", "zzn", zzgs.class, "zzo", zzfa.class, "zzp"});
    L20:
        return (byte) 1;
    }

    public final List zzm() {
        return this.zzn;
    }

    public final List zzn() {
        return this.zzi;
    }

    public final boolean zzq() {
        return this.zzm;
    }

    public final boolean zzr() {
        if ((this.zze & 2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean zzs() {
        if ((this.zze & 1) == 0) goto L5;
        return true;
    L5:
        return false;
    }
}
