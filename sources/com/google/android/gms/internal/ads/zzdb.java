package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zzdb {
    private static final String zzA = null;
    private static final String zzB = null;
    private static final String zzC = null;
    private static final String zzD = null;
    private static final String zzE = null;
    private static final String zzF = null;
    public static final Object zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final Object zzr = null;
    private static final zzbu zzs = null;
    private static final String zzt = null;
    private static final String zzu = null;
    private static final String zzv = null;
    private static final String zzw = null;
    private static final String zzx = null;
    private static final String zzy = null;
    private static final String zzz = null;
    public Object zzc;

    @Nullable
    @Deprecated
    public Object zzd;
    public zzbu zze;
    public long zzf;
    public long zzg;
    public long zzh;
    public boolean zzi;
    public boolean zzj;

    @Deprecated
    public boolean zzk;

    @Nullable
    public zzbk zzl;
    public boolean zzm;
    public long zzn;
    public long zzo;
    public int zzp;
    public int zzq;

    static {
        zza = new Object();
        zzr = new Object();
        zzaw r0 = new zzaw();
        r0.zza("androidx.media3.common.Timeline");
        r0.zzb(Uri.EMPTY);
        zzs = r0.zzc();
        zzt = Integer.toString(1, 36);
        zzu = Integer.toString(2, 36);
        zzv = Integer.toString(3, 36);
        zzw = Integer.toString(4, 36);
        zzx = Integer.toString(5, 36);
        zzy = Integer.toString(6, 36);
        zzz = Integer.toString(7, 36);
        zzA = Integer.toString(8, 36);
        zzB = Integer.toString(9, 36);
        zzC = Integer.toString(10, 36);
        zzD = Integer.toString(11, 36);
        zzE = Integer.toString(12, 36);
        zzF = Integer.toString(13, 36);
        zzb = new zzda();
    }

    public zzdb() {
        this.zzc = zza;
        this.zze = zzs;
    }

    public final boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L37:
        return false;
    L8:
        if (zzdb.class.equals(r8.getClass()) == false) goto L37;
        zzdb r9 = (zzdb) r8;
        if (zzgd.zzG(this.zzc, r9.zzc) == false) goto L37;
        if (zzgd.zzG(this.zze, r9.zze) == false) goto L37;
        if (zzgd.zzG(null, null) == false) goto L37;
        if (zzgd.zzG(this.zzl, r9.zzl) == false) goto L37;
        if (this.zzf != r9.zzf) goto L37;
        if (this.zzg != r9.zzg) goto L37;
        if (this.zzh != r9.zzh) goto L37;
        if (this.zzi != r9.zzi) goto L37;
        if (this.zzj != r9.zzj) goto L37;
        if (this.zzm != r9.zzm) goto L37;
        if (this.zzo != r9.zzo) goto L37;
        if (this.zzp != r9.zzp) goto L37;
        if (this.zzq != r9.zzq) goto L37;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzc.hashCode() + 217;
        int r1 = r0 * 31;
        int r2 = r1 + this.zze.hashCode();
        zzbk r3 = this.zzl;
        if (r3 != null) goto L5;
        int r4 = 0;
    L6:
        int r5 = ((r2 * 961) + r4) * 31;
        long r6 = this.zzf;
        int r7 = (r5 + ((int) (r6 ^ (r6 >>> 32)))) * 31;
        long r8 = this.zzg;
        int r9 = (r7 + ((int) (r8 ^ (r8 >>> 32)))) * 31;
        long r10 = this.zzh;
        int r11 = ((((((r9 + ((int) (r10 ^ (r10 >>> 32)))) * 31) + (this.zzi ? 1 : 0)) * 31) + (this.zzj ? 1 : 0)) * 31) + (this.zzm ? 1 : 0);
        long r12 = this.zzo;
        return ((((((r11 * 961) + ((int) (r12 ^ (r12 >>> 32)))) * 31) + this.zzp) * 31) + this.zzq) * 31;
    L5:
        r4 = r3.hashCode();
        goto L6
    }

    public final zzdb zza(Object r6, @Nullable zzbu r7, @Nullable Object r8, long r9, long r11, long r13, boolean r15, boolean r16, @Nullable zzbk r17, long r18, long r20, int r22, int r23, long r24) {
        this.zzc = r6;
        if (r7 != null) goto L5;
        zzbu r2 = zzs;
    L6:
        this.zze = r2;
        this.zzd = null;
        this.zzf = -9223372036854775807L;
        this.zzg = -9223372036854775807L;
        this.zzh = -9223372036854775807L;
        this.zzi = r15;
        this.zzj = r16;
        if (r17 == null) goto L9;
        boolean r3 = true;
    L10:
        this.zzk = r3;
        this.zzl = r17;
        this.zzn = 0;
        this.zzo = r20;
        this.zzp = 0;
        this.zzq = 0;
        this.zzm = false;
        return this;
    L9:
        r3 = false;
        goto L10
    L5:
        r2 = r7;
        goto L6
    }

    public final boolean zzb() {
        boolean r0 = this.zzk;
        if (this.zzl != null) goto L5;
        boolean r1 = false;
    L6:
        if (r0 != r1) goto L8;
        boolean r2 = true;
    L9:
        zzeq.zzf(r2);
        if (this.zzl == null) goto L12;
        return true;
    L12:
        return false;
    L8:
        r2 = false;
        goto L9
    L5:
        r1 = true;
        goto L6
    }
}
