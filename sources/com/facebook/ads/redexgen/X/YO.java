package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.bridge.fbsdk.FBLoginASID;
import com.facebook.ads.internal.bridge.gms.AdvertisingId;
import com.facebook.ads.internal.settings.AdInternalSettings;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class YO implements C7k {
    public static byte[] A01;
    public static String[] A02;
    public final C31087f A00;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L11;
        r6[r7] = (byte) ((r6[r7] - r5) - 16);
        String[] r2 = A02;
        if (r2[2].length() == r2[4].length()) goto L9;
        String[] r8 = A02;
        r8[0] = "3cPMFplOUK5Ssg4O5bRCUJRCJG4m75Bq";
        r8[6] = "bSCrfJrMY4RCrVdm5HRU5l61ngvuX2qf";
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-81, -36, -46, -32, -35, -41, -46};
    }

    static {
        A02 = new String[]{"5s7Vvh0NyBhQSPw27iRWGG1DtqQsP1Sv", "FrTyZebbkrmGpsa0d1dFSR1fbKrcWzi5", "vbBgTS8gp4295EX74czAq4g", "ai", "WolquZ0AL0Qdfn", "cakCtq0fnE5al5DYRrCiV1B2lu7xESbR", "HXQXhYUpdji2Kg3a54R03lC9IEJsCvaM", "NPxj8bqKiKcB9Z0ZqCVSMRQGt9eaxHA1"};
        A01();
    }

    public YO(C31087f r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.C7k
    public final String A6E() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.C7k
    public final String A73() {
        return K9.A02(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.C7k
    public final String A74() {
        return FBLoginASID.getFBLoginASID();
    }

    @Override // com.facebook.ads.redexgen.X.C7k
    public final String A7P() {
        return AdInternalSettings.getMediationService();
    }

    @Override // com.facebook.ads.redexgen.X.C7k
    public final String A7V() {
        return null;
    }

    @Override // com.facebook.ads.redexgen.X.C7k
    public final InterfaceC31117j A7p() {
        AdvertisingId r1 = AdvertisingId.getAdvertisingIdInfoDirectly(this.A00);
        if (r1 != null) goto L7;
        return null;
    L7:
        return new YP(this, r1);
    }

    @Override // com.facebook.ads.redexgen.X.C7k
    public final String A8F() {
        return AdInternalSettings.getUrlPrefix();
    }

    @Override // com.facebook.ads.redexgen.X.C7k
    public final String A8H() {
        return A00(0, 7, 94);
    }

    @Override // com.facebook.ads.redexgen.X.C7k
    public final String A8I() {
        return BuildConfigApi.getVersionName(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.C7k
    public final boolean A8z() {
        return BuildConfigApi.isDebug();
    }
}
