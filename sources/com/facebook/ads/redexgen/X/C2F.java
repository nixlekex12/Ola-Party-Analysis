package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdExperienceType;
import com.facebook.ads.RewardData;
import com.facebook.ads.RewardedVideoAdListener;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2F, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2F {
    public static String[] A0E;
    public int A00;
    public long A01;
    public AdExperienceType A02;
    public RewardData A03;
    public RewardedVideoAdListener A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;
    public com.facebook.ads.Ad A09;
    public WeakReference<com.facebook.ads.Ad> A0A;
    public final C3780Yn A0B;
    public final C8Z A0C;
    public final String A0D;

    static {
        A0E = new String[]{"pQFQWrff5apwgeDCfICDjWO2FINXUEGY", "Zrlf7mbphLj9aknW7PcFFQ", "n3KJlhWP5Ju2JP4ez23sn5JFnk3TGtqs", "LKe9A2", "QZ6oU5eByjCJaazPOJhmSAWWHc", "bIzEhjdis4s2Gtu6NLj44xIWpvJeHb48", "cSwbeF06gtlZkK5ZI0p5Ev", "223A19fPLhE6SS6l"};
    }

    public C2F(C3780Yn r3, String r4, com.facebook.ads.Ad r5, C8Z r6) {
        this.A00 = -1;
        this.A0B = r3;
        this.A0D = r4;
        this.A09 = r5;
        this.A0A = new WeakReference(r5);
        this.A0C = r6;
        this.A01 = -1;
        r3.A0M(this);
    }

    public final com.facebook.ads.Ad A00() {
        com.facebook.ads.Ad r0 = this.A09;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return this.A0A.get();
    }

    public final RewardedVideoAdListener A01() {
        return this.A04;
    }

    public final C3780Yn A02() {
        return this.A0B;
    }

    public final void A03(com.facebook.ads.Ad r5) {
        if (r5 != null) goto L10;
        C3780Yn r3 = this.A0B;
        String[] r2 = A0E;
        String r1 = r2[1];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L9;
        A0E[4] = "e0pPDU8i87wGcMU5DIxBijYJQd";
        if (C3369Ih.A0p(r3) == true) goto L10;
        return;
    L9:
        throw new RuntimeException();
    L10:
        this.A09 = r5;
    }
}
