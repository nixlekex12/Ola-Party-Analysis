package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class D2 {
    public static String[] A0I;
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public D1 A06;
    public D1 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public byte[] A0B;
    public final SparseArray<C3355Ht> A0C;
    public final SparseArray<C3356Hu> A0D;
    public final C4 A0E;
    public final I0 A0F;
    public final boolean A0G;
    public final boolean A0H;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final void A06(byte[] r23, int r24, int r25) {
        if (this.A08 == true) goto L5;
        return;
    L5:
        int r6 = r25 - r24;
        byte[] r8 = this.A0B;
        int r3 = r8.length;
        int r2 = this.A00;
        if (r3 >= (r2 + r6)) goto L12;
        int r7 = (r2 + r6) * 2;
        String[] r4 = A0I;
        String r5 = r4[0];
        String r1 = r4[1];
        if (r5.length() != r1.length()) goto L10;
        String[] r9 = A0I;
        r9[0] = "I85ez55UKF4vR6ktlfwpENhqyCssmG4";
        r9[1] = "5okjmZY1XRxLGurOWaApunPnJUdAZAM";
        this.A0B = Arrays.copyOf(r8, r7);
    L10:
        throw new RuntimeException();
    L12:
        System.arraycopy(r23, r24, this.A0B, this.A00, r6);
        int r10 = this.A00 + r6;
        this.A00 = r10;
        this.A0F.A08(this.A0B, 0, r10);
        if (this.A0F.A0B(8) == true) goto L15;
        return;
    L15:
        this.A0F.A06();
        int r11 = this.A0F.A05(2);
        this.A0F.A07(5);
        if (this.A0F.A09() == true) goto L18;
        return;
    L18:
        this.A0F.A04();
        if (this.A0F.A09() == true) goto L21;
        return;
    L21:
        int r12 = this.A0F.A04();
        if (this.A0H == true) goto L26;
        this.A08 = false;
        this.A07.A03(r12);
        return;
    L26:
        if (this.A0F.A09() == true) goto L28;
        return;
    L28:
        int r13 = this.A0F.A04();
        if (this.A0C.indexOfKey(r13) >= 0) goto L32;
        this.A08 = false;
        return;
    L32:
        C3355Ht r14 = this.A0C.get(r13);
        C3356Hu r15 = this.A0D.get(r14.A01);
        if (r15.A09 == false) goto L41;
        if (this.A0F.A0B(2) == true) goto L37;
        return;
    L37:
        I0 r16 = this.A0F;
        if (A0I[2].length() == 18) goto L10;
        A0I[2] = "BDS58Myee4yHYxTG8mu";
        r16.A07(2);
    L41:
        if (this.A0F.A0B(r15.A01) == true) goto L43;
        return;
    L43:
        boolean r17 = false;
        boolean r18 = false;
        boolean r19 = false;
        int r110 = this.A0F.A05(r15.A01);
        if (r15.A08 == true) goto L55;
        if (this.A0F.A0B(1) == true) goto L48;
        return;
    L48:
        r17 = this.A0F.A0A();
        if (r17 == false) goto L58;
        if (this.A0F.A0B(1) == true) goto L53;
        return;
    L53:
        r19 = this.A0F.A0A();
        r18 = true;
    L58:
        if (this.A01 != 5) goto L65;
        boolean r111 = true;
    L60:
        int r112 = 0;
        if (r111 == true) goto L63;
    L68:
        int r113 = 0;
        int r114 = 0;
        int r20 = 0;
        int r21 = 0;
        if (r15.A04 != 0) goto L81;
        if (this.A0F.A0B(r15.A03) == true) goto L73;
        return;
    L73:
        r113 = this.A0F.A05(r15.A03);
        if (r14.A02 == false) goto L94;
        if (r17 == true) goto L94;
        if (this.A0F.A09() == true) goto L79;
        return;
    L79:
        r114 = this.A0F.A03();
    L94:
        this.A07.A04(r15, r11, r12, r110, r13, r17, r18, r19, r111, r112, r113, r114, r20, r21);
        this.A08 = false;
        return;
    L81:
        if (r15.A04 != 1) goto L94;
        if (r15.A07 == true) goto L94;
        if (this.A0F.A09() == true) goto L87;
        return;
    L87:
        r20 = this.A0F.A03();
        if (r14.A02 == false) goto L94;
        if (r17 == true) goto L94;
        if (this.A0F.A09() == true) goto L93;
        return;
    L93:
        r21 = this.A0F.A03();
        goto L94
    L63:
        if (this.A0F.A09() == true) goto L67;
        return;
    L67:
        r112 = this.A0F.A04();
        goto L68
    L65:
        r111 = false;
        goto L60
    L55:
        if (A0I[5].length() == 7) goto L66;
        String[] r22 = A0I;
        r22[6] = "E8pM94a91AlwBow9";
        r22[4] = "HP5p1w370WRNIPZM";
        goto L58
    L66:
        A0I[5] = "F8tLSSZzAzz";
        goto L58
    }

    static {
        A0I = new String[]{"F0jWKjQTCy62z5RMZ8LXaJxAHVXVw03", "jefijzmMiLSAGWVfBYlCHQnNu7WiK65", "5NKy3uod9nHosUme2DvPYxtYVEy", "OBCuuRHFU9olC8zTnYpCIYDmocSOdWsL", "GchpYIdYbHeAJ5Ou", "h9yGOulo4c92iX", "0WO8HWLEfGPVrZyS", "YTVxkuYMC8IrkJuZM8HCcFhUbHlAsN8p"};
    }

    public D2(C4 r4, boolean r5, boolean r6) {
        this.A0E = r4;
        this.A0G = r5;
        this.A0H = r6;
        this.A0D = new SparseArray();
        this.A0C = new SparseArray();
        this.A06 = new D1(null);
        this.A07 = new D1(null);
        byte[] r2 = new byte[org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3];
        this.A0B = r2;
        this.A0F = new I0(r2, 0, 0);
        A01();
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
        int r5 = (int) (this.A02 - this.A04);
        this.A0E.AFS(this.A05, r4 ? 1 : 0, r5, r9, null);
    }

    public final void A01() {
        this.A08 = false;
        this.A09 = false;
        this.A07.A02();
    }

    public final void A02(long r7, int r9) {
        boolean r3 = false;
        if (this.A01 != 9) goto L5;
    L8:
        boolean r5 = this.A09;
        String[] r2 = A0I;
        String r1 = r2[0];
        String r0 = r2[1];
        if (r1.length() != r0.length()) goto L11;
        A0I[2] = "rg9RD6QhDdRr";
        if (r5 == false) goto L15;
        A00(r9 + ((int) (r7 - this.A02)));
    L15:
        this.A04 = this.A02;
        this.A05 = this.A03;
        this.A0A = false;
        this.A09 = true;
    L16:
        boolean r4 = this.A0A;
        int r6 = this.A01;
        if (r6 != 5) goto L19;
    L23:
        r3 = true;
    L24:
        this.A0A = r4 | r3;
        return;
    L19:
        if (this.A0G == false) goto L24;
        if (r6 != 1) goto L24;
        if (this.A07.A05() == false) goto L24;
    L11:
        throw new RuntimeException();
    L5:
        if (this.A0H == false) goto L16;
        if (D1.A01(this.A07, this.A06) == false) goto L16;
        goto L8
    }

    public final void A03(long r4, int r6, long r7) {
        this.A01 = r6;
        this.A03 = r7;
        this.A02 = r4;
        if (this.A0G == false) goto L6;
        if (r6 != 1) goto L6;
    L12:
        D1 r1 = this.A06;
        D1 newSliceHeader = this.A07;
        this.A06 = newSliceHeader;
        this.A07 = r1;
        r1.A02();
        this.A00 = 0;
        this.A08 = true;
        return;
    L6:
        if (this.A0H == true) goto L8;
        return;
    L8:
        if (r6 == 5) goto L12;
        if (r6 == 1) goto L12;
        if (r6 == 2) goto L12;
    }

    public final void A04(C3355Ht r3) {
        this.A0C.append(r3.A00, r3);
    }

    public final void A05(C3356Hu r3) {
        this.A0D.append(r3.A05, r3);
    }

    public final boolean A07() {
        return this.A0H;
    }
}
