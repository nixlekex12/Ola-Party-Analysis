package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ea, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3262Ea extends ZW {
    public static String[] A00;

    static {
        A00 = new String[]{"ebBTtcDfrXbt7XUNv2xXXzukgR", "AfSrg72OINfokWlk8lEehE43rER54C5K", "DLWRAT6zkYb5ZQ4lVerhsjeXnJdmq546", "HcA6UXt4lgXnqoCqWVxSHZRcl", "xLJGdEWbtHtgosfXVcR1IwW", "KlZdBiYd7CYsgOQcQxjIKqODuE8wujbn", "gwTEk6Fa0GjLNEZ2sqovA8E7SRT86ppt", "mobLesdsIst7Z6gfBQK3QOgi9WAmLStS"};
    }

    public C3262Ea(C5V r2) {
        super(r2, null);
    }

    public /* synthetic */ C3262Ea(C5V r1, C5R r2) {
        this(r1);
    }

    @Override // com.facebook.ads.redexgen.X.ZW, com.facebook.ads.redexgen.X.MC
    public final void A43(String r5) {
        if (this.A00.get() != null) goto L5;
        return;
    L5:
        C5V r3 = this.A00.get();
        if (A00[1].charAt(12) != 'k') goto L8;
        A00[0] = "wcnlDkVPCotGmNFV8gEH10X6";
        C5V.A0E(r3, r5);
        String r2 = QP.A08.A02();
        String rewardedVideoError = QP.A09.A02();
        if (r5.equals(r2) == false) goto L14;
        this.A00.get().finish(11);
        return;
    L14:
        if (r5.equals(rewardedVideoError) == false) goto L17;
        this.A00.get().finish(12);
        return;
    L17:
        return;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.ZW, com.facebook.ads.redexgen.X.MC
    public final void A44(String r1, C31408q r2) {
        super.A44(r1, r2);
    }
}
