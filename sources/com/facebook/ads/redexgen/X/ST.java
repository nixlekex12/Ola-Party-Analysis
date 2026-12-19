package com.facebook.ads.redexgen.X;

import android.util.SparseBooleanArray;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ST extends AbstractC30344c<SN> {
    public static String[] A0H;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public MB A04;
    public MC A05;
    public String A06;
    public List<C3552Pp> A07;
    public boolean A08;
    public final SparseBooleanArray A09;
    public final AbstractC3883b5 A0A;
    public final C30856c A0B;
    public final C3780Yn A0C;
    public final J2 A0D;
    public final C3439Lg A0E;
    public final C3616Sb A0F;
    public final RE A0G;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public ST(C3780Yn r3, List<C3552Pp> r4, AbstractC3883b5 r5, J2 r6, C30856c r7, RE r8, C3439Lg r9, MC r10, String r11, int r12, int r13, int r14, int r15, C3616Sb r16, MB r17) {
        this.A09 = new SparseBooleanArray();
        this.A0C = r3;
        this.A0D = r6;
        this.A0B = r7;
        this.A0G = r8;
        this.A0E = r9;
        this.A05 = r10;
        this.A0A = r5;
        this.A07 = r4;
        this.A00 = r12;
        this.A03 = r15;
        this.A06 = r11;
        this.A01 = r14;
        this.A02 = r13;
        this.A0F = r16;
        this.A04 = r17;
    }

    static {
        A0H = new String[]{"U2dBX20JaeRgS8KUkn4U", "4wbYdEjd6EY1wYpAHERmBQ5UbLFk3rIE", "poCzv8x7tLJqIV5ZIWq", "9iyDRDGf0xWQ70I4mtfqA0IQycZfZ47C", "v2glKkwlOEfR0MfsI3TqmdNecXONmhZ3", "6XdF3RdtkhprEZiVEVCq65KOMzsBziM7", "2OiOSmaAlP7OTnmHwLOjTjXlL7jeDPuL", "nkMLdycTxYcJ5galJfvG8bjM9rVBse8i"};
    }

    private final SN A01(ViewGroup r13, int r14) {
        return new SN(AbstractC3534Ox.A00(new OO(this.A0C, this.A0D, this.A05, this.A0A, null, this.A0G, this.A0E).A0H(this.A04).A0K(), this.A03, this.A06, this.A0F), this.A09, this.A0G, this.A00, this.A01, this.A02, this.A07.size(), this.A0C, this.A0A.A0y());
    }

    private final void A02(SN r8, int r9) {
        r8.A0j(this.A07.get(r9), this.A0D, this.A0B, this.A0E, this.A06);
        if (this.A08 == true) goto L11;
        if (r9 != 0) goto L12;
        r8.AFr();
        String[] r2 = A0H;
        String r1 = r2[3];
        String r3 = r2[6];
        if (r1.charAt(29) == r3.charAt(29)) goto L10;
        A0H[1] = "f5MkbcX2dFxcVTBDK6f4VKhLC7wzzoeI";
        this.A08 = true;
        return;
    L10:
        throw new RuntimeException();
    L12:
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30344c
    public final /* bridge */ /* synthetic */ AnonymousClass56 A0C(ViewGroup r2, int r3) {
        return A01(r2, r3);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30344c
    public final /* bridge */ /* synthetic */ void A0D(AnonymousClass56 r1, int r2) {
        A02((SN) r1, r2);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC30344c
    public final int A0E() {
        return this.A07.size();
    }
}
