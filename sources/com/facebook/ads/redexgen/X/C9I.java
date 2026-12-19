package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9I, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9I extends QS {
    public int A00;
    public boolean A01;
    public final AbstractC31428s<C9H> A02;
    public final AbstractC31428s<AnonymousClass98> A03;
    public final AbstractC31428s<O8> A04;
    public final AbstractC31428s<AnonymousClass93> A05;
    public final AbstractC31428s<C3476Mr> A06;
    public final AbstractC31428s<C3464Mf> A07;
    public final AbstractC31428s<C3459Ma> A08;
    public final AbstractC31428s<MU> A09;
    public final AbstractC31428s<C3453Lu> A0A;
    public final SA A0B;
    public final NX A0C;
    public final MV A0D;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 20 out of bounds for length 20
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public C9I(C3780Yn r15, J2 r16, SA r17, List<C2P> r18, String r19) {
        super(r15, r16, r17, r18, r19, !r17.A0h(), new QR(r15, r17));
        MV r13 = new C9J(this);
        this.A0D = r13;
        S7 r12 = new S7(this);
        this.A07 = r12;
        S3 r11 = new S3(this);
        this.A03 = r11;
        RH r10 = new RH(this);
        this.A04 = r10;
        RA r9 = new RA(this);
        this.A05 = r9;
        C3566Qd r8 = new C3566Qd(this);
        this.A02 = r8;
        C3565Qc r7 = new C3565Qc(this);
        this.A06 = r7;
        C3563Qa r6 = new C3563Qa(this);
        this.A09 = r6;
        QV r5 = new QV(this);
        this.A0A = r5;
        S9 r4 = new S9(this);
        this.A08 = r4;
        NX r3 = new C9K(this);
        this.A0C = r3;
        this.A01 = false;
        this.A0B = r17;
        r17.getEventBus().A03(new AbstractC31428s[]{r13, r9, r12, r10, r11, r8, r7, r6, r5, r3, r4});
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 23 out of bounds for length 22
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public C9I(C3780Yn r15, J2 r16, SA r17, List<C2P> r18, String r19, Bundle r20, Map<String, String> r21) {
        super(r15, r16, r17, r18, r19, !r17.A0h(), r20, r21, new QR(r15, r17));
        MV r13 = new C9J(this);
        this.A0D = r13;
        S7 r12 = new S7(this);
        this.A07 = r12;
        S3 r11 = new S3(this);
        this.A03 = r11;
        RH r10 = new RH(this);
        this.A04 = r10;
        RA r9 = new RA(this);
        this.A05 = r9;
        C3566Qd r8 = new C3566Qd(this);
        this.A02 = r8;
        C3565Qc r7 = new C3565Qc(this);
        this.A06 = r7;
        C3563Qa r6 = new C3563Qa(this);
        this.A09 = r6;
        QV r5 = new QV(this);
        this.A0A = r5;
        S9 r4 = new S9(this);
        this.A08 = r4;
        this.A0C = new C9K(this);
        this.A01 = false;
        this.A0B = r17;
        r17.getEventBus().A03(new AbstractC31428s[]{r13, r9, r12, r10, r11, r8, r7, r6, r5, r4});
    }

    public C9I(C3780Yn r7, J2 r8, SA r9, String r10) {
        this(r7, r8, r9, new ArrayList(), r10);
    }

    public C9I(C3780Yn r9, J2 r10, SA r11, String r12, Bundle r13) {
        this(r9, r10, r11, new ArrayList(), r12, r13, null);
    }

    public C9I(C3780Yn r9, J2 r10, SA r11, String r12, Map<String, String> extraParams) {
        this(r9, r10, r11, new ArrayList(), r12, null, extraParams);
    }

    public static /* synthetic */ AbstractC31428s A00(C9I r0) {
        return r0.A0A;
    }

    public static /* synthetic */ AbstractC31428s A01(C9I r0) {
        return r0.A08;
    }

    public static /* synthetic */ AbstractC31428s A02(C9I r0) {
        return r0.A05;
    }

    public static /* synthetic */ AbstractC31428s A03(C9I r0) {
        return r0.A07;
    }

    public static /* synthetic */ AbstractC31428s A04(C9I r0) {
        return r0.A04;
    }

    public static /* synthetic */ AbstractC31428s A05(C9I r0) {
        return r0.A03;
    }

    public static /* synthetic */ AbstractC31428s A06(C9I r0) {
        return r0.A02;
    }

    public static /* synthetic */ AbstractC31428s A07(C9I r0) {
        return r0.A06;
    }

    public static /* synthetic */ AbstractC31428s A08(C9I r0) {
        return r0.A09;
    }

    public static /* synthetic */ SA A09(C9I r0) {
        return r0.A0B;
    }

    public static /* synthetic */ NX A0A(C9I r0) {
        return r0.A0C;
    }

    public static /* synthetic */ MV A0B(C9I r0) {
        return r0.A0D;
    }

    public static /* synthetic */ boolean A0C(C9I r0) {
        return r0.A01;
    }

    public static /* synthetic */ boolean A0D(C9I r0, boolean r1) {
        r0.A01 = r1;
        return r1;
    }

    public final void A0i() {
        S8 r1 = new S8(this);
        if (this.A0B.A0l() == false) goto L6;
        ExecutorC3441Li.A00(r1);
        return;
    L6:
        this.A0B.getStateHandler().post(r1);
    }
}
