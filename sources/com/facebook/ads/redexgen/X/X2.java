package com.facebook.ads.redexgen.X;

import android.util.Pair;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X2 implements InterfaceC3244Cy {
    public static byte[] A0D;
    public static final double[] A0E = null;
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public C4 A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final Cz A0B;
    public final boolean[] A0C;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static Pair<Format, Long> A00(Cz r20, String r21) {
        byte[] r8 = Arrays.copyOf(r20.A02, r20.A00);
        int r4 = r8[4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r3 = r8[5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r14 = (r4 << 4) | (r3 >> 4);
        int r15 = ((r3 & 15) << 8) | (r8[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        float r2 = 1.0f;
        switch(((r8[7] & 240) >> 4)) {
            case 2: goto L16;
            case 3: goto L15;
            case 4: goto L14;
            default: goto L4;
        };
    L4:
        Format r5 = Format.A03(r21, A01(0, 11, 121), null, -1, -1, r14, r15, -1.0f, Collections.singletonList(r8), -1, r2, null);
        long r6 = 0;
        int r7 = (r8[7] & 15) - 1;
        if (r7 < 0) goto L13;
        double[] r9 = A0E;
        if (r7 >= r9.length) goto L13;
        double r10 = r9[r7];
        int r11 = r20.A01;
        int r1 = (r8[r11 + 9] & 96) >> 5;
        int r12 = r8[r11 + 9] & 31;
        if (r1 == r12) goto L11;
        r10 = r10 * ((((double) r1) + 1.0d) / ((double) (r12 + 1)));
    L11:
        r6 = (long) (1000000.0d / r10);
    L13:
        return Pair.create(r5, Long.valueOf(r6));
    L14:
        r2 = (r15 * 121) / (r14 * 100);
        goto L4
    L15:
        r2 = (r15 * 16) / (r14 * 9);
        goto L4
    L16:
        r2 = (r15 * 4) / (r14 * 3);
        goto L4
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A0D, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 8);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A0D = new byte[]{7, 24, 21, 20, 30, 94, 28, 1, 20, 22, 67};
    }

    static {
        A02();
        A0E = new double[]{23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    }

    public X2() {
        this.A0C = new boolean[4];
        this.A0B = new Cz(org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3);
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
    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4R(C3361Hz r22) {
        int r9 = r22.A06();
        int r6 = r22.A07();
        byte[] r11 = r22.A00;
        this.A04 += (long) r22.A04();
        this.A05.AFR(r22, r22.A04());
    L3:
        int r5 = AbstractC3357Hv.A04(r11, r9, r6, this.A0C);
        if (r5 == r6) goto L6;
        int r4 = r22.A00[r5 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        boolean r10 = false;
        if (this.A07 == true) goto L19;
        int r1 = r5 - r9;
        if (r1 <= 0) goto L14;
        this.A0B.A01(r11, r9, r5);
    L14:
        if (r1 >= 0) goto L46;
        int r2 = -r1;
    L17:
        if (this.A0B.A02(r4, r2) == false) goto L19;
        Pair<Format, Long> r3 = A00(this.A0B, this.A06);
        this.A05.A5n((Format) r3.first);
        this.A00 = ((Long) r3.second).longValue();
        this.A07 = true;
        goto L19
    L46:
        r2 = 0;
    L19:
        if (r4 != 0) goto L21;
    L22:
        int r12 = r6 - r5;
        if (this.A0A == true) goto L25;
    L29:
        boolean r13 = this.A0A;
        if (r13 == true) goto L32;
    L33:
        this.A02 = this.A04 - ((long) r12);
        long r7 = this.A01;
        if (r7 == (-9223372036854775807L)) goto L40;
    L35:
        this.A03 = r7;
        this.A09 = false;
        this.A01 = -9223372036854775807L;
        this.A0A = true;
    L36:
        if (r4 != 0) goto L38;
        r10 = true;
    L38:
        this.A08 = r10;
    L39:
        r9 = r5 + 3;
        goto L3
    L40:
        if (r13 == false) goto L42;
        r7 = this.A03 + this.A00;
        goto L35
    L42:
        r7 = 0;
        goto L35
    L32:
        if (this.A08 == false) goto L36;
    L25:
        if (this.A08 == false) goto L29;
        if (this.A07 == false) goto L29;
        boolean r14 = this.A09;
        this.A05.AFS(this.A03, r14 ? 1 : 0, ((int) (this.A04 - this.A02)) - r12, r12, null);
        goto L29
    L21:
        if (r4 == 179) goto L22;
        if (r4 != 184) goto L39;
        this.A09 = true;
        goto L39
    L6:
        if (this.A07 == true) goto L51;
        this.A0B.A01(r11, r9, r6);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void A4p(InterfaceC3220Bu r3, DC r4) {
        r4.A05();
        this.A06 = r4.A04();
        this.A05 = r3.AGi(r4.A03(), 2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADs() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void ADt(long r1, boolean r3) {
        this.A01 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3244Cy
    public final void AFg() {
        AbstractC3357Hv.A0B(this.A0C);
        this.A0B.A00();
        this.A04 = 0;
        this.A0A = false;
    }
}
