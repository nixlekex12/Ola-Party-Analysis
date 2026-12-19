package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes3.dex */
public final class zzhki {
    public static final zzhki zza = null;
    public static final zzhki zzb = null;
    public static final zzhki zzc = null;
    public static final zzhki zzd = null;
    public final double zze;
    public final double zzf;
    public final double zzg;
    public final double zzh;
    public final double zzi;
    public final double zzj;
    public final double zzk;
    public final double zzl;
    public final double zzm;

    static {
        zza = new zzhki(1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
        zzb = new zzhki(0.0d, 1.0d, -1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
        zzc = new zzhki(-1.0d, 0.0d, 0.0d, -1.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
        zzd = new zzhki(0.0d, -1.0d, 1.0d, 0.0d, 0.0d, 0.0d, 1.0d, 0.0d, 0.0d);
    }

    public zzhki(double r4, double r6, double r8, double r10, double r12, double r14, double r16, double r18, double r20) {
        this.zze = r12;
        this.zzf = r14;
        this.zzg = r16;
        this.zzh = r4;
        this.zzi = r6;
        this.zzj = r8;
        this.zzk = r10;
        this.zzl = r18;
        this.zzm = r20;
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L38:
        return false;
    L8:
        if (zzhki.class != r7.getClass()) goto L38;
        zzhki r8 = (zzhki) r7;
        if (Double.compare(r8.zzh, this.zzh) == 0) goto L14;
        return false;
    L14:
        if (Double.compare(r8.zzi, this.zzi) == 0) goto L17;
        return false;
    L17:
        if (Double.compare(r8.zzj, this.zzj) == 0) goto L20;
        return false;
    L20:
        if (Double.compare(r8.zzk, this.zzk) == 0) goto L23;
        return false;
    L23:
        if (Double.compare(r8.zzl, this.zzl) == 0) goto L26;
        return false;
    L26:
        if (Double.compare(r8.zzm, this.zzm) == 0) goto L29;
        return false;
    L29:
        if (Double.compare(r8.zze, this.zze) == 0) goto L32;
        return false;
    L32:
        if (Double.compare(r8.zzf, this.zzf) == 0) goto L35;
        return false;
    L35:
        if (Double.compare(r8.zzg, this.zzg) == 0) goto L37;
        return false;
    L37:
        return true;
    }

    public final int hashCode() {
        long r1 = Double.doubleToLongBits(this.zze);
        long r2 = r1 ^ (r1 >>> 32);
        long r4 = Double.doubleToLongBits(this.zzf);
        long r5 = r4 ^ (r4 >>> 32);
        long r6 = Double.doubleToLongBits(this.zzg);
        long r7 = r6 ^ (r6 >>> 32);
        long r8 = Double.doubleToLongBits(this.zzh);
        long r9 = r8 ^ (r8 >>> 32);
        long r10 = Double.doubleToLongBits(this.zzi);
        long r11 = r10 ^ (r10 >>> 32);
        long r12 = Double.doubleToLongBits(this.zzj);
        long r13 = r12 ^ (r12 >>> 32);
        long r14 = Double.doubleToLongBits(this.zzk);
        long r15 = r14 ^ (r14 >>> 32);
        long r16 = Double.doubleToLongBits(this.zzl);
        long r17 = r16 ^ (r16 >>> 32);
        long r18 = Double.doubleToLongBits(this.zzm);
        return (((((((((((((((((int) r2) * 31) + ((int) r5)) * 31) + ((int) r7)) * 31) + ((int) r9)) * 31) + ((int) r11)) * 31) + ((int) r13)) * 31) + ((int) r15)) * 31) + ((int) r17)) * 31) + ((int) (r18 ^ (r18 >>> 32)));
    }

    public final String toString() {
        if (equals(zza) == false) goto L7;
        return "Rotate 0°";
    L7:
        if (equals(zzb) == false) goto L11;
        return "Rotate 90°";
    L11:
        if (equals(zzc) == false) goto L15;
        return "Rotate 180°";
    L15:
        if (equals(zzd) == false) goto L18;
        return "Rotate 270°";
    L18:
        double r1 = this.zze;
        double r3 = this.zzf;
        double r5 = this.zzg;
        double r7 = this.zzh;
        double r9 = this.zzi;
        double r11 = this.zzj;
        double r13 = this.zzk;
        double r14 = this.zzl;
        double r15 = this.zzm;
        StringBuilder r0 = new StringBuilder(260);
        r0.append("Matrix{u=");
        r0.append(r1);
        r0.append(", v=");
        r0.append(r3);
        r0.append(", w=");
        r0.append(r5);
        r0.append(", a=");
        r0.append(r7);
        r0.append(", b=");
        r0.append(r9);
        r0.append(", c=");
        r0.append(r11);
        r0.append(", d=");
        r0.append(r13);
        r0.append(", tx=");
        r0.append(r14);
        r0.append(", ty=");
        r0.append(r15);
        r0.append("}");
        return r0.toString();
    }
}
