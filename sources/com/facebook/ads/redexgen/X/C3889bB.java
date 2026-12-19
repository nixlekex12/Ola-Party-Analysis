package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bB, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3889bB extends AbstractC29460r {
    public static String[] A05;
    public static final String A06 = null;
    public C3891bD A00;
    public boolean A01;
    public final C3780Yn A02;
    public final J2 A03;
    public final NY A04;

    static {
        A05 = new String[]{"RwkPFHsv9wotgH8PCqYhpIij5lIi", "drIC7gYxypHASOm9CvVJaHIQeep0", "f0dvIXyq27iv5zRXvkJTu2cqkG", "fzusVvXWPget8SSdASQ7tAMFHi8p37he", "Ar6p", "jDkSEm6Ik6fEWWn08WKTicIvFe3Dtksc", "J7vaKr0jTjoObEFZmlhET1S0K8S4ujA7", "2rimL2d5m8eNJCurq2ysJBza56R6EvG7"};
        A06 = C3889bB.class.getSimpleName();
    }

    public C3889bB(C3780Yn r1, J2 r2, NY r3, RE r4, AbstractC29470s r5) {
        super(r1, r5, r4);
        this.A03 = r2;
        this.A04 = r3;
        this.A02 = r1;
    }

    public static /* synthetic */ C3891bD A01(C3889bB r0) {
        return r0.A00;
    }

    public static /* synthetic */ C3780Yn A02(C3889bB r0) {
        return r0.A02;
    }

    public static /* synthetic */ NY A03(C3889bB r0) {
        return r0.A04;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC29460r
    public final void A06(Map<String, String> r6) {
        C3891bD r0 = this.A00;
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r0.A6T()) == true) goto L13;
        this.A02.A0E().A2k();
        C2O.A00(this.A00.A05());
        J2 r4 = this.A03;
        String r3 = this.A00.A6T();
        String[] r2 = A05;
        String r1 = r2[7];
        String r5 = r2[6];
        if (r1.charAt(31) != r5.charAt(31)) goto L9;
        String[] r7 = A05;
        r7[0] = "Tkg0tGhzpCvpbpNuTPjRHtf4b45H";
        r7[1] = "dBPpzaB1YNfwJk5banXGE19c57tB";
        r4.A9g(r3, r6);
        return;
    L9:
        throw new RuntimeException();
    }

    public final synchronized void A07() {
        monitor-enter(this);
    L15:
        th = move-exception;
        throw th;
    L4:
        if (this.A01 == true) goto L13;
        C3891bD r1 = this.A00;     // Catch: Throwable -> L15
        if (r1 == null) goto L13;
        this.A01 = true;     // Catch: Throwable -> L15
        if (TextUtils.isEmpty(r1.A03()) == true) goto L11;
        ExecutorC3441Li.A00(new C3890bC(this));     // Catch: Throwable -> L15
    L11:
        monitor-exit(this);
        return;
    L13:
        monitor-exit(this);
    }

    public final void A08(C3891bD r1) {
        this.A00 = r1;
    }
}
