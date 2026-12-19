package com.facebook.ads.redexgen.X;

import android.graphics.Rect;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class VX {
    public static String[] A02;
    public final Rect A00;
    public final Rect A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private boolean A01(C3964ca<C3374Io, C3379It> r4, InterfaceC3954cP r5) {
        float r1 = -1.0f;
        r1 = r5.A8M(r4);     // Catch: IllegalStateException -> L27
    L5:
        if (r1 <= 0.0f) goto L10;
        if (A00(r4) == false) goto L10;
        return true;
    L10:
        if (r4.A02.A00().getGlobalVisibleRect(this.A01) == true) goto L12;
    L16:
        r5.A8L(this.A00);
        r5.A78(r4, this.A01);
        if ((this.A00.bottom - this.A00.top) > 0) goto L19;
    L26:
        boolean r0 = false;
    L21:
        if (r0 == true) goto L23;
    L25:
        return false;
    L23:
        if (A00(r4) == false) goto L25;
        return true;
    L19:
        if ((this.A01.bottom - this.A00.top) <= 0) goto L26;
        r0 = true;
        goto L21
    L12:
        if ((this.A01.bottom - this.A01.top) <= 0) goto L16;
        if (A00(r4) == false) goto L16;
        return true;
    }

    static {
        A02 = new String[]{"AMQNzlG2eGPOJo74lPpddO6twtMEce", "8uZuLGh3CZSzV4eSaK74M9a8aAW81o1g", "CYs8BZmCr6kO5jRRUq4laItl384RlovT", "PO4hUmmCpilEicL1R3sLdD9hI0Kiey5Z", "WmgRsP13YsLJamj9MMjVCco3tjnpIVCq", "0ErvOAeoLZJf3MJzf6jF5Cw5BrHPqp", "S0kgbIpbc64QMPj8XCJtTK8zDrzNpUnW", "MO6xPizLQkqntlkNHRrNVg7dZ2stU5UP"};
    }

    public VX() {
        this.A00 = new Rect();
        this.A01 = new Rect();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ca != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public static boolean A00(C3964ca<C3374Io, C3379It> r3) {
        if (r3.A02.A05() == false) goto L7;
        return r3.A03.A07();
    L7:
        if (r3.A02.A06() == true) goto L10;
        return true;
    L10:
        C3379It r4 = r3.A03;
        String[] r2 = A02;
        String r1 = r2[3];
        String r5 = r2[2];
        if (r1.charAt(7) != r5.charAt(7)) goto L13;
        String[] r6 = A02;
        r6[3] = "8O0EOVeCMdEJdeSbYPFIeNjJXhTUSITs";
        r6[2] = "Km62DwbCV8Ma1ecjtuIU72b1y8KakI9d";
        return r4.A06();
    L13:
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ca != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    public final void A02(C3964ca<C3374Io, C3379It> r4, InterfaceC3954cP r5) {
        if (r4.A03.A04() == false) goto L8;
        if (A01(r4, r5) == false) goto L8;
        r4.A03.A01();
        r4.A02.A02().AA0(r4.A02.A03(), r4.A02.A04());
    L8:
        if (r4.A03.A05() == true) goto L10;
        return;
    L10:
        if (C3369Ih.A1J(r4.A02.A01()) == false) goto L14;
        r4.A03.A02();
        r4.A02.A02().A9i(r4.A02.A03(), r4.A02.A04());
        return;
    }
}
