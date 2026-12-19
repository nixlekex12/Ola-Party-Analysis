package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import java.util.Arrays;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzami {
    private final zzfu zza;
    private final int[] zzb;
    private boolean zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    public zzami() {
        this.zza = new zzfu();
        this.zzb = new int[256];
    }

    static /* bridge */ /* synthetic */ void zzb(zzami r3, zzfu r4, int r5) {
        if (r5 < 4) goto L21;
        r4.zzL(3);
        int r6 = r5 - 4;
        if ((r4.zzm() & TJ.FLAG_FORCESSE3) != 0) goto L8;
    L12:
        zzfu r0 = r3.zza;
        int r1 = r0.zzd();
        int r2 = r0.zze();
        if (r1 >= r2) goto L19;
        if (r6 <= 0) goto L20;
        int r7 = Math.min(r6, r2 - r1);
        r4.zzG(r0.zzM(), r1, r7);
        r3.zza.zzK(r1 + r7);
        return;
    L20:
        return;
    L19:
        return;
    L8:
        if (r6 < 7) goto L17;
        int r8 = r4.zzo();
        if (r8 < 4) goto L18;
        r3.zzh = r4.zzq();
        r3.zzi = r4.zzq();
        r3.zza.zzH(r8 - 4);
        r6 = r6 - 7;
        goto L12
    L18:
        return;
    L17:
        return;
    }

    static /* bridge */ /* synthetic */ void zzc(zzami r1, zzfu r2, int r3) {
        if (r3 >= 19) goto L5;
        return;
    L5:
        r1.zzd = r2.zzq();
        r1.zze = r2.zzq();
        r2.zzL(11);
        r1.zzf = r2.zzq();
        r1.zzg = r2.zzq();
    }

    static /* bridge */ /* synthetic */ void zzd(zzami r20, zzfu r21, int r22) {
        if ((r22 % 5) == 2) goto L5;
        return;
    L5:
        r21.zzL(2);
        int r3 = 0;
        Arrays.fill(r20.zzb, 0);
        int r2 = r22 / 5;
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L8;
        int r5 = r21.zzm();
        int r6 = r21.zzm();
        int r7 = r21.zzm();
        int r8 = r21.zzm();
        int r9 = r21.zzm();
        double r10 = r6;
        int[] r11 = r20.zzb;
        double r12 = r7 - 128;
        int r13 = Math.max(r3, Math.min((int) ((1.402d * r12) + r10), 255)) << 16;
        double r14 = r8 - 128;
        r11[r5] = Math.max(0, Math.min((int) (r10 + (r14 * 1.772d)), 255)) | (((r9 << 24) | r13) | (Math.max(0, Math.min((int) ((r10 - (0.34414d * r14)) - (r12 * 0.71414d)), 255)) << 8));
        r4 = r4 + 1;
        r3 = 0;
        goto L6
    L8:
        r20.zzc = true;
    }

    @Nullable
    public final zzei zza() {
        if (this.zzd != 0) goto L5;
        return null;
    L5:
        if (this.zze != 0) goto L7;
        return null;
    L7:
        if (this.zzh != 0) goto L9;
        return null;
    L9:
        if (this.zzi == 0) goto L45;
        zzfu r0 = this.zza;
        if (r0.zze() != 0) goto L13;
        return null;
    L13:
        if (r0.zzd() == r0.zze()) goto L15;
        return null;
    L15:
        if (this.zzc == false) goto L48;
        r0.zzK(0);
        int r1 = this.zzh * this.zzi;
        int[] r2 = new int[r1];
        int r3 = 0;
    L18:
        if (r3 >= r1) goto L33;
        int r4 = this.zza.zzm();
        if (r4 != 0) goto L21;
        int r5 = this.zza.zzm();
        if (r5 == 0) goto L18;
        int r6 = r5 & 63;
        if ((r5 & 64) == 0) goto L29;
        r6 = (r6 << 8) | this.zza.zzm();
    L29:
        if ((r5 & TJ.FLAG_FORCESSE3) != 0) goto L31;
        int r7 = 0;
    L32:
        int r8 = r6 + r3;
        Arrays.fill(r2, r3, r8, r7);
    L22:
        r3 = r8;
        goto L18
    L31:
        r7 = this.zzb[this.zza.zzm()];
        goto L32
    L21:
        r8 = r3 + 1;
        r2[r3] = this.zzb[r4];
        goto L22
    L33:
        Bitmap r9 = Bitmap.createBitmap(r2, this.zzh, this.zzi, Bitmap.Config.ARGB_8888);
        zzeg r10 = new zzeg();
        r10.zzc(r9);
        r10.zzh(this.zzf / this.zzd);
        r10.zzi(0);
        r10.zze(this.zzg / this.zze, 0);
        r10.zzf(0);
        r10.zzk(this.zzh / this.zzd);
        r10.zzd(this.zzi / this.zze);
        return r10.zzp();
    L48:
        return null;
    L45:
        return null;
    }

    public final void zze() {
        this.zzd = 0;
        this.zze = 0;
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = 0;
        this.zzi = 0;
        this.zza.zzH(0);
        this.zzc = false;
    }
}
