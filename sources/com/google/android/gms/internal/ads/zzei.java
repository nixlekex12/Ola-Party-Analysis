package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class zzei {
    private static final String zzA = null;
    private static final String zzB = null;
    private static final String zzC = null;
    private static final String zzD = null;
    private static final String zzE = null;
    private static final String zzF = null;
    private static final String zzG = null;
    private static final String zzH = null;
    private static final String zzI = null;
    private static final String zzJ = null;

    @Deprecated
    public static final zzei zza = null;

    @Deprecated
    public static final zzn zzb = null;
    private static final String zzr = null;
    private static final String zzs = null;
    private static final String zzt = null;
    private static final String zzu = null;
    private static final String zzv = null;
    private static final String zzw = null;
    private static final String zzx = null;
    private static final String zzy = null;
    private static final String zzz = null;

    @Nullable
    public final CharSequence zzc;

    @Nullable
    public final Layout.Alignment zzd;

    @Nullable
    public final Layout.Alignment zze;

    @Nullable
    public final Bitmap zzf;
    public final float zzg;
    public final int zzh;
    public final int zzi;
    public final float zzj;
    public final int zzk;
    public final float zzl;
    public final float zzm;
    public final int zzn;
    public final float zzo;
    public final int zzp;
    public final float zzq;

    static {
        zzeg r0 = new zzeg();
        r0.zzl("");
        zza = r0.zzp();
        zzr = Integer.toString(0, 36);
        zzs = Integer.toString(17, 36);
        zzt = Integer.toString(1, 36);
        zzu = Integer.toString(2, 36);
        zzv = Integer.toString(3, 36);
        zzw = Integer.toString(18, 36);
        zzx = Integer.toString(4, 36);
        zzy = Integer.toString(5, 36);
        zzz = Integer.toString(6, 36);
        zzA = Integer.toString(7, 36);
        zzB = Integer.toString(8, 36);
        zzC = Integer.toString(9, 36);
        zzD = Integer.toString(10, 36);
        zzE = Integer.toString(11, 36);
        zzF = Integer.toString(12, 36);
        zzG = Integer.toString(13, 36);
        zzH = Integer.toString(14, 36);
        zzI = Integer.toString(15, 36);
        zzJ = Integer.toString(16, 36);
        zzb = new zzee();
    }

    /* synthetic */ zzei(CharSequence r5, Layout.Alignment r6, Layout.Alignment r7, Bitmap r8, float r9, int r10, int r11, float r12, int r13, int r14, float r15, float r16, float r17, boolean r18, int r19, int r20, float r21, zzeh r22) {
        if (r5 != null) goto L5;
        r8.getClass();
    L10:
        if ((r5 instanceof Spanned) == false) goto L13;
        CharSequence r1 = SpannedString.valueOf(r5);
    L12:
        this.zzc = r1;
        this.zzd = r6;
        this.zze = r7;
        this.zzf = r8;
        this.zzg = r9;
        this.zzh = r10;
        this.zzi = r11;
        this.zzj = r12;
        this.zzk = r13;
        this.zzl = r16;
        this.zzm = r17;
        this.zzn = r14;
        this.zzo = r15;
        this.zzp = r20;
        this.zzq = r21;
        return;
    L13:
        if (r5 == null) goto L15;
        r1 = r5.toString();
        goto L12
    L15:
        r1 = null;
        goto L12
    L5:
        if (r8 != null) goto L7;
        boolean r3 = true;
    L8:
        zzeq.zzd(r3);
        goto L10
    L7:
        r3 = false;
        goto L8
    }

    public final boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L49:
        return false;
    L8:
        if (zzei.class != r5.getClass()) goto L49;
        zzei r6 = (zzei) r5;
        if (TextUtils.equals(this.zzc, r6.zzc) == false) goto L49;
        if (this.zzd != r6.zzd) goto L49;
        if (this.zze != r6.zze) goto L49;
        Bitmap r2 = this.zzf;
        if (r2 == null) goto L19;
        Bitmap r3 = r6.zzf;
        if (r3 == null) goto L49;
        if (r2.sameAs(r3) == false) goto L49;
    L27:
        if (this.zzg != r6.zzg) goto L49;
        if (this.zzh != r6.zzh) goto L49;
        if (this.zzi != r6.zzi) goto L49;
        if (this.zzj != r6.zzj) goto L49;
        if (this.zzk != r6.zzk) goto L49;
        if (this.zzl != r6.zzl) goto L49;
        if (this.zzm != r6.zzm) goto L49;
        if (this.zzn != r6.zzn) goto L49;
        if (this.zzo != r6.zzo) goto L49;
        if (this.zzp != r6.zzp) goto L49;
        if (this.zzq != r6.zzq) goto L49;
        return true;
    L19:
        if (r6.zzf != null) goto L49;
        goto L49
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zzc, this.zzd, this.zze, this.zzf, Float.valueOf(this.zzg), Integer.valueOf(this.zzh), Integer.valueOf(this.zzi), Float.valueOf(this.zzj), Integer.valueOf(this.zzk), Float.valueOf(this.zzl), Float.valueOf(this.zzm), Boolean.FALSE, -16777216, Integer.valueOf(this.zzn), Float.valueOf(this.zzo), Integer.valueOf(this.zzp), Float.valueOf(this.zzq)});
    }

    public final Bundle zza() {
        Bundle r0 = new Bundle();
        CharSequence r1 = this.zzc;
        if (r1 == null) goto L9;
        r0.putCharSequence(zzr, r1);
        CharSequence r2 = this.zzc;
        if ((r2 instanceof Spanned) == false) goto L9;
        ArrayList<? extends Parcelable> r3 = zzel.zza((Spanned) r2);
        if (r3.isEmpty() == true) goto L9;
        r0.putParcelableArrayList(zzs, r3);
    L9:
        Layout.Alignment r4 = this.zzd;
        r0.putSerializable(zzt, r4);
        Layout.Alignment r5 = this.zze;
        r0.putSerializable(zzu, r5);
        float r6 = this.zzg;
        r0.putFloat(zzx, r6);
        int r7 = this.zzh;
        r0.putInt(zzy, r7);
        int r8 = this.zzi;
        r0.putInt(zzz, r8);
        float r9 = this.zzj;
        r0.putFloat(zzA, r9);
        int r10 = this.zzk;
        r0.putInt(zzB, r10);
        int r11 = this.zzn;
        r0.putInt(zzC, r11);
        float r12 = this.zzo;
        r0.putFloat(zzD, r12);
        float r13 = this.zzl;
        r0.putFloat(zzE, r13);
        float r14 = this.zzm;
        r0.putFloat(zzF, r14);
        r0.putBoolean(zzH, false);
        r0.putInt(zzG, -16777216);
        int r15 = this.zzp;
        r0.putInt(zzI, r15);
        float r16 = this.zzq;
        r0.putFloat(zzJ, r16);
        if (this.zzf == null) goto L12;
        ByteArrayOutputStream r17 = new ByteArrayOutputStream();
        zzeq.zzf(this.zzf.compress(Bitmap.CompressFormat.PNG, 0, r17));
        r0.putByteArray(zzw, r17.toByteArray());
    L12:
        return r0;
    }

    public final zzeg zzb() {
        return new zzeg(this, null);
    }
}
