package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: loaded from: classes2.dex */
@SafeParcelable.Class(creator = "AdSizeParcelCreator")
@SafeParcelable.Reserved({1})
public final class zzq extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzq> CREATOR = null;

    @SafeParcelable.Field(id = 2)
    public final String zza;

    @SafeParcelable.Field(id = 3)
    public final int zzb;

    @SafeParcelable.Field(id = 4)
    public final int zzc;

    @SafeParcelable.Field(id = 5)
    public final boolean zzd;

    @SafeParcelable.Field(id = 6)
    public final int zze;

    @SafeParcelable.Field(id = 7)
    public final int zzf;

    @SafeParcelable.Field(id = 8)
    public final zzq[] zzg;

    @SafeParcelable.Field(id = 9)
    public final boolean zzh;

    @SafeParcelable.Field(id = 10)
    public final boolean zzi;

    @SafeParcelable.Field(id = 11)
    public boolean zzj;

    @SafeParcelable.Field(id = 12)
    public boolean zzk;

    @SafeParcelable.Field(id = 13)
    public boolean zzl;

    @SafeParcelable.Field(id = 14)
    public boolean zzm;

    @SafeParcelable.Field(id = 15)
    public boolean zzn;

    @SafeParcelable.Field(id = 16)
    public boolean zzo;

    static {
        CREATOR = new zzr();
    }

    public zzq() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
    }

    public zzq(Context r3, AdSize r4) {
        this(r3, new AdSize[]{r4});
    }

    public zzq(Context r14, AdSize[] r15) {
        AdSize r1 = r15[0];
        boolean r2 = r1.isFluid();
        this.zzi = r2;
        this.zzm = com.google.android.gms.ads.zzb.zzf(r1);
        this.zzn = com.google.android.gms.ads.zzb.zzg(r1);
        boolean r3 = com.google.android.gms.ads.zzb.zzh(r1);
        this.zzo = r3;
        if (r2 == false) goto L7;
        AdSize r4 = AdSize.BANNER;
        this.zze = r4.getWidth();
        int r5 = r4.getHeight();
    L5:
        this.zzb = r5;
        if (this.zze != (-1)) goto L15;
        boolean r6 = true;
    L17:
        if (r5 != (-2)) goto L19;
        boolean r7 = true;
    L20:
        DisplayMetrics r8 = r14.getResources().getDisplayMetrics();
        if (r6 == false) goto L41;
        zzay.zzb();
        if (r14.getResources().getConfiguration().orientation != 2) goto L37;
        DisplayMetrics r9 = r14.getResources().getDisplayMetrics();
        if (((int) (r9.heightPixels / r9.density)) >= 600) goto L37;
        zzay.zzb();
        DisplayMetrics r10 = r14.getResources().getDisplayMetrics();
        WindowManager r11 = (WindowManager) r14.getSystemService("window");
        if (r11 == null) goto L37;
        Display r12 = r11.getDefaultDisplay();
        r12.getRealMetrics(r10);
        int r13 = r10.heightPixels;
        int r16 = r10.widthPixels;
        r12.getMetrics(r10);
        int r17 = r10.heightPixels;
        int r18 = r10.widthPixels;
        if (r17 != r13) goto L37;
        if (r18 != r16) goto L37;
        int r19 = r8.widthPixels;
        zzay.zzb();
        int r20 = r14.getResources().getIdentifier("navigation_bar_width", "dimen", "android");
        if (r20 <= 0) goto L35;
        int r21 = r14.getResources().getDimensionPixelSize(r20);
    L36:
        int r22 = r19 - r21;
    L38:
        this.zzf = r22;
        double r23 = r22 / r8.density;
        int r24 = (int) r23;
        if ((r23 - ((double) r24)) < 0.01d) goto L42;
        r24 = r24 + 1;
    L42:
        if (r7 == false) goto L44;
        int r25 = zzf(r8);
    L45:
        zzay.zzb();
        this.zzc = com.google.android.gms.ads.internal.util.client.zzf.zzq(r8, r25);
        if (r6 == true) goto L58;
        if (r7 == true) goto L58;
        if (this.zzn == false) goto L52;
    L57:
        String r26 = this.zze + "x" + this.zzb + "_as";
    L59:
        this.zza = r26;
        int r27 = r15.length;
        if (r27 <= 1) goto L65;
        this.zzg = new zzq[r27];
        int r28 = 0;
    L63:
        if (r28 >= r15.length) goto L66;
        this.zzg[r28] = new zzq(r14, r15[r28]);
        r28 = r28 + 1;
    L66:
        this.zzh = false;
        this.zzj = false;
        return;
    L65:
        this.zzg = null;
        goto L66
    L52:
        if (this.zzo == true) goto L57;
        if (r2 == false) goto L56;
        r26 = "320x50_mb";
        goto L59
    L56:
        r26 = r1.toString();
    L58:
        r26 = r24 + "x" + r25 + "_as";
        goto L59
    L44:
        r25 = this.zzb;
        goto L45
    L35:
        r21 = 0;
    L37:
        r22 = r8.widthPixels;
        goto L38
    L41:
        r24 = this.zze;
        zzay.zzb();
        this.zzf = com.google.android.gms.ads.internal.util.client.zzf.zzq(r8, this.zze);
        goto L42
    L19:
        r7 = false;
        goto L20
    L15:
        r6 = false;
        goto L17
    L7:
        if (this.zzn == false) goto L9;
        this.zze = r1.getWidth();
        r5 = com.google.android.gms.ads.zzb.zza(r1);
        goto L5
    L9:
        if (r3 == false) goto L11;
        this.zze = r1.getWidth();
        r5 = com.google.android.gms.ads.zzb.zzb(r1);
        goto L5
    L11:
        this.zze = r1.getWidth();
        r5 = r1.getHeight();
        goto L5
    }

    @SafeParcelable.Constructor
    zzq(@SafeParcelable.Param(id = 2) String r1, @SafeParcelable.Param(id = 3) int r2, @SafeParcelable.Param(id = 4) int r3, @SafeParcelable.Param(id = 5) boolean r4, @SafeParcelable.Param(id = 6) int r5, @SafeParcelable.Param(id = 7) int r6, @SafeParcelable.Param(id = 8) zzq[] r7, @SafeParcelable.Param(id = 9) boolean r8, @SafeParcelable.Param(id = 10) boolean r9, @SafeParcelable.Param(id = 11) boolean r10, @SafeParcelable.Param(id = 12) boolean r11, @SafeParcelable.Param(id = 13) boolean r12, @SafeParcelable.Param(id = 14) boolean r13, @SafeParcelable.Param(id = 15) boolean r14, @SafeParcelable.Param(id = 16) boolean r15) {
        this.zza = r1;
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        this.zze = r5;
        this.zzf = r6;
        this.zzg = r7;
        this.zzh = r8;
        this.zzi = r9;
        this.zzj = r10;
        this.zzk = r11;
        this.zzl = r12;
        this.zzm = r13;
        this.zzn = r14;
        this.zzo = r15;
    }

    public static int zza(DisplayMetrics r1) {
        return (int) (zzf(r1) * r1.density);
    }

    public static zzq zzb() {
        return new zzq("interstitial_mb", 0, 0, false, 0, 0, null, false, false, false, false, true, false, false, false);
    }

    public static zzq zzc() {
        return new zzq("320x50_mb", 0, 0, false, 0, 0, null, true, false, false, false, false, false, false, false);
    }

    public static zzq zzd() {
        return new zzq("reward_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
    }

    public static zzq zze() {
        return new zzq("invalid", 0, 0, false, 0, 0, null, false, false, false, true, false, false, false, false);
    }

    private static int zzf(DisplayMetrics r1) {
        int r2 = (int) (r1.heightPixels / r1.density);
        if (r2 > 400) goto L7;
        return 32;
    L7:
        if (r2 > 720) goto L10;
        return 50;
    L10:
        return 90;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r5, int r6) {
        String r0 = this.zza;
        int r1 = SafeParcelWriter.beginObjectHeader(r5);
        SafeParcelWriter.writeString(r5, 2, r0, false);
        SafeParcelWriter.writeInt(r5, 3, this.zzb);
        SafeParcelWriter.writeInt(r5, 4, this.zzc);
        SafeParcelWriter.writeBoolean(r5, 5, this.zzd);
        SafeParcelWriter.writeInt(r5, 6, this.zze);
        SafeParcelWriter.writeInt(r5, 7, this.zzf);
        SafeParcelWriter.writeTypedArray(r5, 8, this.zzg, r6, false);
        SafeParcelWriter.writeBoolean(r5, 9, this.zzh);
        SafeParcelWriter.writeBoolean(r5, 10, this.zzi);
        SafeParcelWriter.writeBoolean(r5, 11, this.zzj);
        SafeParcelWriter.writeBoolean(r5, 12, this.zzk);
        SafeParcelWriter.writeBoolean(r5, 13, this.zzl);
        SafeParcelWriter.writeBoolean(r5, 14, this.zzm);
        SafeParcelWriter.writeBoolean(r5, 15, this.zzn);
        SafeParcelWriter.writeBoolean(r5, 16, this.zzo);
        SafeParcelWriter.finishObjectHeader(r5, r1);
    }
}
