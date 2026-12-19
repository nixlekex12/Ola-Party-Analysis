package com.facebook.ads.redexgen.X;

import android.view.View;
import android.view.animation.AlphaAnimation;
import com.facebook.ads.internal.api.BuildConfigApi;
import com.facebook.ads.internal.settings.AdInternalSettings;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.77, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass77 extends AbstractC3668Ub<RE> implements InterfaceC31047b {
    public static String[] A02;
    public C3780Yn A00;
    public boolean A01;

    static {
        A02 = new String[]{"iVby5wy6H7l4dzY0Hld0xs9tuHtnGk", "Nr0U5YnFPaRVMsCPPiWFbDdqiRS3TX59", "NmHEOi9mcJk9OQjZmIqLk3AYwOx5ICK3", "j6OxXppfxNxejmkkIb10P2S2ED13bfax", "YxA", "okdCTGqDBxOQkU", "XAA3rxsPdfTGxXL8JCFSxOB2RupP9g", "Mu"};
    }

    public AnonymousClass77(RE r2, C3780Yn r3) {
        super(r2);
        this.A00 = r3;
        this.A01 = false;
    }

    private void A00(int r5) {
        if (this.A01 == true) goto L5;
        this.A00.A0E().A3K(r5);
    L5:
        String[] r2 = A02;
        String r1 = r2[0];
        String r0 = r2[6];
        if (r1.length() != r0.length()) goto L8;
        A02[1] = "k6Oe58jhR2JQ133LIP7LsY5lW6eco9l5";
        this.A01 = true;
        return;
    L8:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.KT
    public final void A06() {
        RE r4 = A07();
        int r9 = 0;
        if (r4 != null) goto L6;
        A00(0);
        return;
    L6:
        View r3 = RE.A0C(r4);
        RD r2 = (RD) RE.A0I(r4).get();
        int r6 = 1;
        if (r3 != null) goto L17;
        boolean r1 = true;
    L9:
        if (r1 == true) goto L12;
        if (r2 == null) goto L12;
        RF r5 = RE.A0E(r3, RE.A03(r4), this.A00);
        if (r5.A04() == false) goto L38;
        RE.A05(r4);
    L22:
        if (RE.A04(r4) <= RE.A06(r4)) goto L37;
        boolean r10 = true;
    L25:
        if (RE.A0F(r4) != null) goto L27;
    L36:
        boolean wasViewable = false;
    L29:
        if (r10 == false) goto L31;
    L32:
        RE.A0G(r4, r5);
    L33:
        String r7 = String.valueOf(r5.A01());
        monitor-enter(r4);
    L75:
        th = move-exception;
        throw th;
    L40:
        if (RE.A0J(r4).containsKey(r7) == false) goto L42;
        r9 = ((Integer) RE.A0J(r4).get(r7)).intValue();     // Catch: Throwable -> L75
    L42:
        RE.A0J(r4).put(r7, Integer.valueOf(r9 + 1));     // Catch: Throwable -> L75
        monitor-exit(r4);     // Catch: Throwable -> L75
        if (r10 == false) goto L57;
        if (wasViewable == true) goto L57;
        this.A01 = true;
        RE.A0A(r4, System.currentTimeMillis());
        if (RE.A0P(r4) == false) goto L49;
        this.A00.A0E().A3L();
    L49:
        r2.A03();
        if (BuildConfigApi.isDebug() == false) goto L55;
        if (AdInternalSettings.isVisibleAnimation() == false) goto L55;
        AlphaAnimation r8 = new AlphaAnimation(1.0f, 0.0f);
        r8.setDuration(500);
        r3.startAnimation(r8);
    L55:
        if (RE.A0Q(r4) == true) goto L64;
        return;
    L64:
        if (RE.A0O(r4) == false) goto L66;
        return;
    L66:
        if (RE.A0D(r4) == null) goto L82;
        RE.A0B(r4).postDelayed(RE.A0D(r4), RE.A02(r4));
        return;
    L82:
        return;
    L57:
        if (r10 == true) goto L69;
        if (wasViewable == false) goto L69;
        this.A01 = true;
        if (RE.A0P(r4) == false) goto L62;
        this.A00.A0E().A2r(r5.A02());
    L62:
        r2.A00();
    L69:
        r2.A02();
        if (this.A01 == false) goto L72;
    L74:
        this.A01 = true;
        goto L64
    L72:
        if (RE.A0P(r4) == false) goto L74;
        this.A00.A0E().A3J(r5.A02());
        goto L74
    L31:
        if (r5.A04() == true) goto L33;
    L27:
        if (RE.A0F(r4).A04() == false) goto L36;
        wasViewable = true;
        goto L29
    L37:
        r10 = false;
        goto L25
    L38:
        RE.A07(r4, 0);
    L12:
        if (RE.A0P(r4) == false) goto L80;
        if (r1 == false) goto L16;
    L14:
        A00(r6);
        return;
    L16:
        r6 = 2;
        goto L14
    L80:
        return;
    L17:
        r1 = false;
        goto L9
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC31047b
    public final C3780Yn A5t() {
        return this.A00;
    }
}
