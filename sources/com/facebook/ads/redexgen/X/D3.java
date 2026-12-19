package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class D3 {
    public static String[] A0D;
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final C4 A0C;

    static {
        A0D = new String[]{"l0mEWa9ddmOWtLNaP3Ecwy6mLHD8UZzg", "VNe96EWaki8yaza3W8GwHPPKa5bxe5tO", "kmpa3GxYxfo0cf1rhuvwNk5Qrb09HabI", "3sCg2iJ29nRFYuhJ2lcUotI7GRJn6pCh", "XWLZFeRzwTnh2BC9TcYHYW69tvufAeZE", "SYdDROIE4gUmdNh4g7xzRZbmvYLgdVRD", "81JQxwgiV49o5YJunDWqlnSFkCvUozpt", "BnyGWHqAIvsDVpphtdYgIF4MDirarxKL"};
    }

    public D3(C4 r1) {
        this.A0C = r1;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void A00(int r9) {
        boolean r4 = this.A0A;
        int r5 = (int) (this.A01 - this.A03);
        this.A0C.AFS(this.A04, r4 ? 1 : 0, r5, r9, null);
    }

    public final void A01() {
        this.A07 = false;
        this.A06 = false;
        this.A05 = false;
        this.A09 = false;
        this.A0B = false;
    }

    public final void A02(long r3, int r5) {
        if (this.A0B == false) goto L9;
        if (this.A06 == false) goto L9;
        this.A0A = this.A08;
        this.A0B = false;
        return;
    L9:
        if (this.A05 == true) goto L13;
        if (this.A06 == true) goto L13;
        return;
    L13:
        if (this.A09 == false) goto L15;
        A00(r5 + ((int) (r3 - this.A01)));
    L15:
        this.A03 = this.A01;
        this.A04 = this.A02;
        this.A09 = true;
        this.A0A = this.A08;
    }

    public final void A03(long r7, int r9, int r10, long r11) {
        boolean r3 = false;
        this.A06 = false;
        this.A05 = false;
        this.A02 = r11;
        this.A00 = 0;
        this.A01 = r7;
        if (r10 < 32) goto L17;
        if (this.A0B == true) goto L12;
        boolean r5 = this.A09;
        if (A0D[0].charAt(27) == 'I') goto L32;
        A0D[0] = "GPqbNVd0KmzIn8HN4fJcjlRtDRWTnntY";
        if (r5 == false) goto L12;
        A00(r9);
        this.A09 = false;
        goto L12
    L32:
        throw new RuntimeException();
    L12:
        if (r10 > 34) goto L17;
        boolean r6 = this.A0B;
        if (A0D[0].charAt(27) == 'I') goto L30;
        A0D[0] = "R2DrglDmm00IZ4lcqpbVOyN2qQAQtCsT";
        this.A05 = !r6;
        this.A0B = true;
        goto L17
    L30:
        throw new RuntimeException();
    L17:
        if (r10 >= 16) goto L19;
    L28:
        boolean r0 = false;
    L21:
        this.A08 = r0;
        if (r0 == false) goto L24;
    L25:
        r3 = true;
    L26:
        this.A07 = r3;
        return;
    L24:
        if (r10 > 9) goto L26;
    L19:
        if (r10 > 21) goto L28;
        r0 = true;
        goto L21
    }

    public final void A04(byte[] r6, int r7, int r8) {
        if (this.A07 == false) goto L20;
        int r3 = this.A00;
        int r4 = (r7 + 2) - r3;
        String[] r2 = A0D;
        String r1 = r2[1];
        String r5 = r2[5];
        if (r1.charAt(18) == r5.charAt(18)) goto L19;
        String[] r9 = A0D;
        r9[1] = "cpcrPWEOO8MA3KXYn8qEkHLDMe8DBK4E";
        r9[5] = "pATXmdvV1oW6zIeHBCJgs6zY3L0W3Kgl";
        if (r4 >= r8) goto L17;
        int headerOffset = r6[r4];
        if ((headerOffset & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) == 0) goto L16;
        boolean r0 = true;
    L11:
        this.A06 = r0;
        String[] r10 = A0D;
        String r11 = r10[7];
        String r12 = r10[6];
        int r13 = r11.charAt(30);
        int headerOffset2 = r12.charAt(30);
        if (r13 == headerOffset2) goto L15;
        A0D[2] = "v11A3OgFTS0Ad6G9jNFN3q5DAJDiI5ZW";
        this.A07 = false;
        return;
    L15:
        String[] r14 = A0D;
        r14[7] = "OBH0KjA8v9aSSxK5wO8V3n95O2rRmiSd";
        r14[6] = "STELshWQ5K1o99AkGFf5hhAcCQunI3bN";
        this.A07 = false;
        return;
    L16:
        r0 = false;
        goto L11
    L17:
        this.A00 = r3 + (r8 - r7);
        return;
    L19:
        throw new RuntimeException();
    }
}
