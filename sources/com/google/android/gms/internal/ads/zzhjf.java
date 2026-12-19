package com.google.android.gms.internal.ads;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes3.dex */
public final enum zzhjf extends Enum implements zzhbs {
    public static final zzhjf zza = null;
    public static final zzhjf zzb = null;
    public static final zzhjf zzc = null;
    public static final zzhjf zzd = null;
    public static final zzhjf zze = null;
    public static final zzhjf zzf = null;
    public static final zzhjf zzg = null;
    private static final zzhbt zzh = null;
    private static final /* synthetic */ zzhjf[] zzi = null;
    private final int zzj;

    static {
        zzhjf r0 = new zzhjf(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
        zza = r0;
        zzhjf r1 = new zzhjf("PHISHING_INTERSTITIAL", 1, 1);
        zzb = r1;
        zzhjf r3 = new zzhjf("CLIENT_SIDE_PHISHING_INTERSTITIAL", 2, 2);
        zzc = r3;
        zzhjf r5 = new zzhjf("MALWARE_INTERSTITIAL", 3, 3);
        zzd = r5;
        zzhjf r7 = new zzhjf("UWS_INTERSTITIAL", 4, 4);
        zze = r7;
        zzhjf r9 = new zzhjf("BILLING_INTERSTITIAL", 5, 5);
        zzf = r9;
        zzhjf r11 = new zzhjf("BINARY_MALWARE_DOWNLOAD_WARNING", 6, 6);
        zzg = r11;
        zzi = new zzhjf[]{r0, r1, r3, r5, r7, r9, r11};
        zzh = new zzhjd();
    }

    private zzhjf(String r1, int r2, int r3) {
        super(r1, r2);
        this.zzj = r3;
    }

    public static zzhjf[] values() {
        return (zzhjf[]) zzi.clone();
    }

    public static zzhjf zzb(int r0) {
        switch(r0) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L3;
        };
    L3:
        return null;
    L6:
        return zzg;
    L8:
        return zzf;
    L10:
        return zze;
    L12:
        return zzd;
    L14:
        return zzc;
    L16:
        return zzb;
    L18:
        return zza;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzj);
    }

    @Override // com.google.android.gms.internal.ads.zzhbs
    public final int zza() {
        return this.zzj;
    }
}
