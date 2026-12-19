package com.facebook.ads.redexgen.X;

import android.util.SparseArray;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class X5 implements DB {
    public static byte[] A02;
    public static String[] A03;
    public final int A00;
    public final List<Format> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    private D7 A00(DA r17) {
        if (A03(32) == true) goto L5;
        C3361Hz r7 = new C3361Hz(r17.A03);
        List<Format> r5 = this.A01;
    L8:
        if (r7.A04() <= 0) goto L23;
        int r1 = r7.A0E();
        int r0 = r7.A0E();
        int r6 = r7.A06() + r0;
        if (r1 != 134) goto L21;
        r5 = new ArrayList();
        int r4 = r7.A0E() & 31;
        int r3 = 0;
    L12:
        if (r3 >= r4) goto L21;
        String r13 = r7.A0S(3);
        int r8 = r7.A0E();
        if ((r8 & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) == 0) goto L20;
        boolean r2 = true;
    L16:
        if (r2 == false) goto L19;
        String r9 = A01(19, 19, 101);
        int r14 = r8 & 63;
    L18:
        r5.add(Format.A08(null, r9, null, -1, 0, r13, r14, null));
        r7.A0Z(2);
        r3 = r3 + 1;
        goto L12
    L19:
        r9 = A01(0, 19, 66);
        r14 = 1;
        goto L18
    L20:
        r2 = false;
    L21:
        r7.A0Y(r6);
        goto L8
    L23:
        return new D7(r5);
    L5:
        return new D7(this.A01);
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A02, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 51);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A02 = new byte[]{16, 1, 1, 29, 24, 18, 16, 5, 24, 30, 31, 94, 18, 20, 16, 92, 71, 65, 73, 55, 38, 38, 58, Utf8.REPLACEMENT_BYTE, 53, 55, 34, Utf8.REPLACEMENT_BYTE, 57, 56, 121, 53, 51, 55, 123, 97, 102, 110};
    }

    static {
        A03 = new String[]{"W3zpeZwD9Fi1kBaR", "uMdULlbYt84VxY86rM0TiEJbhaqKcXZ1", "Usin4k2UYlEJmIUoIPMyl4MixoDpG9ii", "hBZpg4XSGRsBFeFqV0aqL6EoVOREEldE", "UimonN4w5kzXtUMO8SJw69s6gFNeuD2Z", "uuKAqm4Yer5CcRyJ", "zRTcmdaM3Tn4RRVoPrSr5tVrwuK6PMWw", "taTU185R1PVUiY2ntZzDAqagtcVNoAEE"};
        A02();
    }

    public X5() {
        this(0);
    }

    public X5(int r2) {
        this(r2, Collections.emptyList());
    }

    public X5(int r5, List<Format> r6) {
        this.A00 = r5;
        if (A03(32) == false) goto L5;
    L7:
        this.A01 = r6;
        return;
    L5:
        if (r6.isEmpty() == false) goto L7;
        r6 = Collections.singletonList(Format.A00(null, A01(0, 19, 66), 0, null));
        goto L7
    }

    private boolean A03(int r2) {
        if ((this.A00 & r2) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.DB
    public final SparseArray<DD> A4d() {
        return new SparseArray();
    }

    @Override // com.facebook.ads.redexgen.X.DB
    public final DD A4j(int r6, DA r7) {
        switch(r6) {
            case 2: goto L42;
            case 3: goto L40;
            case 4: goto L40;
            case 15: goto L36;
            case 17: goto L27;
            case 21: goto L26;
            case 27: goto L17;
            case 36: goto L16;
            case 89: goto L14;
            case 129: goto L12;
            case 130: goto L10;
            case 134: goto L6;
            case 135: goto L12;
            case 138: goto L10;
            default: goto L4;
        };
    L4:
        return null;
    L17:
        boolean r4 = A03(4);
        String[] r2 = A03;
        String r1 = r2[7];
        String r3 = r2[1];
        if (r1.charAt(13) != r3.charAt(13)) goto L20;
        String[] r5 = A03;
        r5[2] = "MnHqmUaQQZIE89AoLzdx0BMakHNAXRZh";
        r5[6] = "UBVzW5fdc0gZ9W3oa8if0wBLwl14wyCB";
        if (r4 == false) goto L44;
        return null;
    L44:
        return new C3737Ww(new X1(A00(r7), A03(1), A03(8)));
    L20:
        throw new RuntimeException();
    L27:
        boolean r8 = A03(2);
        String[] r9 = A03;
        String r10 = r9[4];
        String r11 = r9[3];
        if (r10.charAt(2) == r11.charAt(2)) goto L34;
        String[] r12 = A03;
        r12[2] = "Zsc3HcoanD4hgKlowrimr1mcCeCJ4aqm";
        r12[6] = "fbfbpCk06enibsJo0cAFVF7ae3oKLvDz";
        if (r8 == false) goto L45;
        return null;
    L45:
        return new C3737Ww(new C3739Wy(r7.A01));
    L34:
        throw new RuntimeException();
    L6:
        if (A03(16) == false) goto L43;
        return null;
    L43:
        return new C3734Wt(new C3733Ws());
    L10:
        return new C3737Ww(new X4(r7.A01));
    L12:
        return new C3737Ww(new X9(r7.A01));
    L14:
        return new C3737Ww(new X3(r7.A02));
    L16:
        return new C3737Ww(new X0(A00(r7)));
    L26:
        return new C3737Ww(new C3740Wz());
    L36:
        if (A03(2) == false) goto L46;
        return null;
    L46:
        return new C3737Ww(new X6(false, r7.A01));
    L40:
        return new C3737Ww(new C3738Wx(r7.A01));
    L42:
        return new C3737Ww(new X2());
    }
}
