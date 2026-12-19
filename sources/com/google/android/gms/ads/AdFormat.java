package com.google.android.gms.ads;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final enum AdFormat extends Enum<AdFormat> {

    @NonNull
    public static final AdFormat APP_OPEN_AD = null;

    @NonNull
    public static final AdFormat BANNER = null;

    @NonNull
    public static final AdFormat INTERSTITIAL = null;

    @NonNull
    public static final AdFormat NATIVE = null;

    @NonNull
    public static final AdFormat REWARDED = null;

    @NonNull
    public static final AdFormat REWARDED_INTERSTITIAL = null;
    private static final /* synthetic */ AdFormat[] zza = null;
    private final int zzb;

    static {
        AdFormat r0 = new AdFormat("BANNER", 0, 0);
        BANNER = r0;
        AdFormat r1 = new AdFormat("INTERSTITIAL", 1, 1);
        INTERSTITIAL = r1;
        AdFormat r3 = new AdFormat("REWARDED", 2, 2);
        REWARDED = r3;
        AdFormat r5 = new AdFormat("REWARDED_INTERSTITIAL", 3, 3);
        REWARDED_INTERSTITIAL = r5;
        AdFormat r7 = new AdFormat("NATIVE", 4, 4);
        NATIVE = r7;
        AdFormat r9 = new AdFormat("APP_OPEN_AD", 5, 6);
        APP_OPEN_AD = r9;
        zza = new AdFormat[]{r0, r1, r3, r5, r7, r9};
    }

    private AdFormat(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzb = r3;
    }

    @NonNull
    public static AdFormat valueOf(@NonNull String r1) {
        return (AdFormat) Enum.valueOf(AdFormat.class, r1);
    }

    @NonNull
    public static AdFormat[] values() {
        return (AdFormat[]) zza.clone();
    }

    public int getValue() {
        return this.zzb;
    }
}
