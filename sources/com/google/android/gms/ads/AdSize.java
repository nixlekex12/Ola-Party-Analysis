package com.google.android.gms.ads;

import android.content.Context;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzq;
import com.google.android.gms.ads.internal.util.client.zzm;

/* JADX INFO: loaded from: classes2.dex */
public final class AdSize {

    @NonNull
    public static final AdSize BANNER = null;

    @NonNull
    public static final AdSize FLUID = null;

    @NonNull
    public static final AdSize FULL_BANNER = null;

    @NonNull
    public static final AdSize INVALID = null;

    @NonNull
    public static final AdSize LARGE_BANNER = null;

    @NonNull
    public static final AdSize LEADERBOARD = null;

    @NonNull
    public static final AdSize MEDIUM_RECTANGLE = null;

    @NonNull
    public static final AdSize SEARCH = null;

    @NonNull
    @Deprecated
    public static final AdSize SMART_BANNER = null;

    @NonNull
    public static final AdSize WIDE_SKYSCRAPER = null;

    @NonNull
    public static final AdSize zza = null;
    private final int zzb;
    private final int zzc;
    private final String zzd;
    private boolean zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private int zzi;

    static {
        BANNER = new AdSize(320, 50, "320x50_mb");
        FULL_BANNER = new AdSize(468, 60, "468x60_as");
        LARGE_BANNER = new AdSize(320, 100, "320x100_as");
        LEADERBOARD = new AdSize(728, 90, "728x90_as");
        MEDIUM_RECTANGLE = new AdSize(300, 250, "300x250_as");
        WIDE_SKYSCRAPER = new AdSize(160, 600, "160x600_as");
        SMART_BANNER = new AdSize(-1, -2, "smart_banner");
        FLUID = new AdSize(-3, -4, "fluid");
        INVALID = new AdSize(0, 0, "invalid");
        zza = new AdSize(50, 50, "50x50_mb");
        SEARCH = new AdSize(-3, 0, "search_v2");
    }

    public AdSize(int r4, int r5) {
        if (r4 != (-1)) goto L5;
        String r0 = "FULL";
    L7:
        if (r5 != (-2)) goto L9;
        String r1 = "AUTO";
    L10:
        this(r4, r5, r0 + "x" + r1 + "_as");
        return;
    L9:
        r1 = String.valueOf(r5);
        goto L10
    L5:
        r0 = String.valueOf(r4);
        goto L7
    }

    AdSize(int r2, int r3, String r4) {
        if (r2 < 0) goto L5;
    L11:
        if (r3 < 0) goto L13;
    L19:
        this.zzb = r2;
        this.zzc = r3;
        this.zzd = r4;
        return;
    L13:
        if (r3 == (-2)) goto L19;
        if (r3 == (-4)) goto L19;
        throw new IllegalArgumentException("Invalid height for AdSize: " + r3);
    L5:
        if (r2 == (-1)) goto L11;
        if (r2 == (-3)) goto L11;
        throw new IllegalArgumentException("Invalid width for AdSize: " + r2);
    }

    @NonNull
    public static AdSize getCurrentOrientationAnchoredAdaptiveBannerAdSize(@NonNull Context r2, int r3) {
        AdSize r4 = com.google.android.gms.ads.internal.util.client.zzf.zzd(r2, r3, 50, 0);
        r4.zze = true;
        return r4;
    }

    @NonNull
    public static AdSize getCurrentOrientationInlineAdaptiveBannerAdSize(@NonNull Context r2, int r3) {
        int r4 = com.google.android.gms.ads.internal.util.client.zzf.zza(r2, 0);
        if (r4 == (-1)) goto L5;
        AdSize r1 = new AdSize(r3, 0);
        r1.zzg = r4;
        r1.zzf = true;
        return r1;
    L5:
        return INVALID;
    }

    @NonNull
    public static AdSize getCurrentOrientationInterscrollerAdSize(@NonNull Context r1, int r2) {
        return zzj(r2, com.google.android.gms.ads.internal.util.client.zzf.zza(r1, 0));
    }

    @NonNull
    public static AdSize getInlineAdaptiveBannerAdSize(int r2, int r3) {
        AdSize r0 = new AdSize(r2, 0);
        r0.zzg = r3;
        r0.zzf = true;
        if (r3 >= 32) goto L5;
        zzm.zzj("The maximum height set for the inline adaptive ad size was " + r3 + " dp, which is below the minimum recommended value of 32 dp.");
    L5:
        return r0;
    }

    @NonNull
    public static AdSize getLandscapeAnchoredAdaptiveBannerAdSize(@NonNull Context r2, int r3) {
        AdSize r4 = com.google.android.gms.ads.internal.util.client.zzf.zzd(r2, r3, 50, 2);
        r4.zze = true;
        return r4;
    }

    @NonNull
    public static AdSize getLandscapeInlineAdaptiveBannerAdSize(@NonNull Context r2, int r3) {
        int r4 = com.google.android.gms.ads.internal.util.client.zzf.zza(r2, 2);
        AdSize r0 = new AdSize(r3, 0);
        if (r4 == (-1)) goto L5;
        r0.zzg = r4;
        r0.zzf = true;
        return r0;
    L5:
        return INVALID;
    }

    @NonNull
    public static AdSize getLandscapeInterscrollerAdSize(@NonNull Context r1, int r2) {
        return zzj(r2, com.google.android.gms.ads.internal.util.client.zzf.zza(r1, 2));
    }

    @NonNull
    public static AdSize getPortraitAnchoredAdaptiveBannerAdSize(@NonNull Context r2, int r3) {
        AdSize r4 = com.google.android.gms.ads.internal.util.client.zzf.zzd(r2, r3, 50, 1);
        r4.zze = true;
        return r4;
    }

    @NonNull
    public static AdSize getPortraitInlineAdaptiveBannerAdSize(@NonNull Context r3, int r4) {
        int r5 = com.google.android.gms.ads.internal.util.client.zzf.zza(r3, 1);
        AdSize r1 = new AdSize(r4, 0);
        if (r5 == (-1)) goto L5;
        r1.zzg = r5;
        r1.zzf = true;
        return r1;
    L5:
        return INVALID;
    }

    @NonNull
    public static AdSize getPortraitInterscrollerAdSize(@NonNull Context r1, int r2) {
        return zzj(r2, com.google.android.gms.ads.internal.util.client.zzf.zza(r1, 1));
    }

    private static AdSize zzj(int r2, int r3) {
        if (r3 == (-1)) goto L5;
        AdSize r0 = new AdSize(r2, 0);
        r0.zzi = r3;
        r0.zzh = true;
        return r0;
    L5:
        return INVALID;
    }

    public boolean equals(@Nullable Object r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5 != this) goto L9;
        return true;
    L9:
        if ((r5 instanceof AdSize) == true) goto L11;
        return false;
    L11:
        AdSize r6 = (AdSize) r5;
        if (this.zzb == r6.zzb) goto L14;
    L18:
        return false;
    L14:
        if (this.zzc != r6.zzc) goto L18;
        if (this.zzd.equals(r6.zzd) == false) goto L18;
        return true;
    }

    public int getHeight() {
        return this.zzc;
    }

    public int getHeightInPixels(@NonNull Context r3) {
        int r0 = this.zzc;
        if (r0 != (-4)) goto L5;
        return -1;
    L5:
        if (r0 != (-3)) goto L7;
        return -1;
    L7:
        if (r0 == (-2)) goto L11;
        zzay.zzb();
        return com.google.android.gms.ads.internal.util.client.zzf.zzy(r3, r0);
    L11:
        return zzq.zza(r3.getResources().getDisplayMetrics());
    }

    public int getWidth() {
        return this.zzb;
    }

    public int getWidthInPixels(@NonNull Context r4) {
        int r0 = this.zzb;
        if (r0 == (-3)) goto L9;
        if (r0 == (-1)) goto L7;
        zzay.zzb();
        return com.google.android.gms.ads.internal.util.client.zzf.zzy(r4, r0);
    L7:
        DisplayMetrics r5 = r4.getResources().getDisplayMetrics();
        Parcelable.Creator<zzq> r1 = zzq.CREATOR;
        return r5.widthPixels;
    L9:
        return -1;
    }

    public int hashCode() {
        return this.zzd.hashCode();
    }

    public boolean isAutoHeight() {
        if (this.zzc != (-2)) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean isFluid() {
        if (this.zzb == (-3)) goto L5;
        return false;
    L5:
        if (this.zzc != (-4)) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean isFullWidth() {
        if (this.zzb != (-1)) goto L6;
        return true;
    L6:
        return false;
    }

    @NonNull
    public String toString() {
        return this.zzd;
    }

    final int zza() {
        return this.zzi;
    }

    final int zzb() {
        return this.zzg;
    }

    final void zzc(int r1) {
        this.zzg = r1;
    }

    final void zzd(int r1) {
        this.zzi = r1;
    }

    final void zze(boolean r1) {
        this.zzf = true;
    }

    final void zzf(boolean r1) {
        this.zzh = true;
    }

    final boolean zzg() {
        return this.zze;
    }

    final boolean zzh() {
        return this.zzf;
    }

    final boolean zzi() {
        return this.zzh;
    }
}
