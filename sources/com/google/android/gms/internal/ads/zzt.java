package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Arrays;
import java.util.Locale;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: loaded from: classes3.dex */
public final class zzt {
    public static final zzt zza = null;
    public static final zzt zzb = null;

    @Deprecated
    public static final zzn zzc = null;
    private static final String zzj = null;
    private static final String zzk = null;
    private static final String zzl = null;
    private static final String zzm = null;
    private static final String zzn = null;
    private static final String zzo = null;
    public final int zzd;
    public final int zze;
    public final int zzf;

    @Nullable
    public final byte[] zzg;
    public final int zzh;
    public final int zzi;
    private int zzp;

    static {
        zzr r0 = new zzr();
        r0.zzc(1);
        r0.zzb(2);
        r0.zzd(3);
        zza = r0.zzg();
        zzr r1 = new zzr();
        r1.zzc(1);
        r1.zzb(1);
        r1.zzd(2);
        zzb = r1.zzg();
        zzj = Integer.toString(0, 36);
        zzk = Integer.toString(1, 36);
        zzl = Integer.toString(2, 36);
        zzm = Integer.toString(3, 36);
        zzn = Integer.toString(4, 36);
        zzo = Integer.toString(5, 36);
        zzc = new zzp();
    }

    /* synthetic */ zzt(int r1, int r2, int r3, byte[] r4, int r5, int r6, zzs r7) {
        this.zzd = r1;
        this.zze = r2;
        this.zzf = r3;
        this.zzg = r4;
        this.zzh = r5;
        this.zzi = r6;
    }

    @Pure
    public static int zza(int r2) {
        if (r2 != 1) goto L5;
        return 1;
    L5:
        if (r2 != 9) goto L7;
        return 6;
    L7:
        if (r2 != 4) goto L9;
        return 2;
    L9:
        if (r2 == 5) goto L19;
        if (r2 != 6) goto L12;
        return 2;
    L12:
        if (r2 == 7) goto L21;
        return -1;
    L21:
        return 2;
    L19:
        return 2;
    }

    @Pure
    public static int zzb(int r3) {
        if (r3 != 1) goto L5;
        return 3;
    L5:
        if (r3 != 4) goto L7;
        return 10;
    L7:
        if (r3 != 13) goto L9;
        return 2;
    L9:
        if (r3 != 16) goto L11;
        return 6;
    L11:
        if (r3 == 18) goto L16;
        if (r3 == 6) goto L24;
        if (r3 == 7) goto L25;
        return -1;
    L25:
        return 3;
    L24:
        return 3;
    L16:
        return 7;
    }

    @EnsuresNonNullIf
    public static boolean zzg(@Nullable zzt r5) {
        if (r5 != null) goto L5;
        return true;
    L5:
        int r1 = r5.zzd;
        if (r1 == (-1)) goto L9;
        if (r1 == 1) goto L9;
        if (r1 == 2) goto L9;
    L13:
        return false;
    L9:
        int r2 = r5.zze;
        if (r2 == (-1)) goto L14;
        if (r2 != 2) goto L13;
    L14:
        int r3 = r5.zzf;
        if (r3 == (-1)) goto L19;
        if (r3 != 3) goto L13;
    L19:
        if (r5.zzg != null) goto L13;
        int r4 = r5.zzi;
        if (r4 == (-1)) goto L23;
        if (r4 != 8) goto L13;
    L23:
        int r6 = r5.zzh;
        if (r6 == (-1)) goto L28;
        if (r6 != 8) goto L13;
        return true;
    L28:
        return true;
    }

    private static String zzh(int r2) {
        if (r2 != (-1)) goto L5;
        return "Unset color range";
    L5:
        if (r2 != 1) goto L7;
        return "Full range";
    L7:
        if (r2 != 2) goto L9;
        return "Limited range";
    L9:
        return "Undefined color range " + r2;
    }

    private static String zzi(int r2) {
        if (r2 != (-1)) goto L5;
        return "Unset color space";
    L5:
        if (r2 != 6) goto L7;
        return "BT2020";
    L7:
        if (r2 != 1) goto L9;
        return "BT709";
    L9:
        if (r2 != 2) goto L11;
        return "BT601";
    L11:
        return "Undefined color space " + r2;
    }

    private static String zzj(int r2) {
        if (r2 != (-1)) goto L5;
        return "Unset color transfer";
    L5:
        if (r2 != 10) goto L7;
        return "Gamma 2.2";
    L7:
        if (r2 != 1) goto L9;
        return "Linear";
    L9:
        if (r2 != 2) goto L11;
        return "sRGB";
    L11:
        if (r2 != 3) goto L13;
        return "SDR SMPTE 170M";
    L13:
        if (r2 != 6) goto L15;
        return "ST2084 PQ";
    L15:
        if (r2 != 7) goto L17;
        return "HLG";
    L17:
        return "Undefined color transfer " + r2;
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L23:
        return false;
    L8:
        if (zzt.class != r5.getClass()) goto L23;
        zzt r6 = (zzt) r5;
        if (this.zzd != r6.zzd) goto L23;
        if (this.zze != r6.zze) goto L23;
        if (this.zzf != r6.zzf) goto L23;
        if (Arrays.equals(this.zzg, r6.zzg) == false) goto L23;
        if (this.zzh != r6.zzh) goto L23;
        if (this.zzi != r6.zzi) goto L23;
        return true;
    }

    public final int hashCode() {
        int r0 = this.zzp;
        if (r0 != 0) goto L6;
        int r1 = (((this.zzd + 527) * 31) + this.zze) * 31;
        int r2 = this.zzf;
        int r3 = ((((((r1 + r2) * 31) + Arrays.hashCode(this.zzg)) * 31) + this.zzh) * 31) + this.zzi;
        this.zzp = r3;
        return r3;
    L6:
        return r0;
    }

    public final String toString() {
        int r0 = this.zzh;
        int r1 = this.zzf;
        int r2 = this.zze;
        String r3 = zzi(this.zzd);
        String r4 = zzh(r2);
        String r5 = zzj(r1);
        String r6 = "NA";
        if (r0 == (-1)) goto L5;
        String r7 = r0 + "bit Luma";
    L6:
        int r8 = this.zzi;
        if (r8 == (-1)) goto L10;
        r6 = r8 + "bit Chroma";
    L10:
        if (this.zzg == null) goto L12;
        boolean r9 = true;
    L14:
        return "ColorInfo(" + r3 + ", " + r4 + ", " + r5 + ", " + r9 + ", " + r7 + ", " + r6 + ")";
    L12:
        r9 = false;
        goto L14
    L5:
        r7 = "NA";
        goto L6
    }

    public final zzr zzc() {
        return new zzr(this, null);
    }

    public final String zzd() {
        if (zzf() == false) goto L5;
        String r0 = String.format(Locale.US, "%s/%s/%s", new Object[]{zzi(this.zzd), zzh(this.zze), zzj(this.zzf)});
    L7:
        if (zze() == false) goto L9;
        String r1 = this.zzh + "/" + this.zzi;
    L11:
        return r0 + "/" + r1;
    L9:
        r1 = "NA/NA";
        goto L11
    L5:
        r0 = "NA/NA/NA";
        goto L7
    }

    public final boolean zze() {
        if (this.zzh != (-1)) goto L5;
        return false;
    L5:
        if (this.zzi == (-1)) goto L10;
        return true;
    L10:
        return false;
    }

    public final boolean zzf() {
        if (this.zzd != (-1)) goto L5;
        return false;
    L5:
        if (this.zze != (-1)) goto L7;
        return false;
    L7:
        if (this.zzf == (-1)) goto L13;
        return true;
    L13:
        return false;
    }
}
