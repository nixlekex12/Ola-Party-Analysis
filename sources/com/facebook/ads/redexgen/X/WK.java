package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Arrays;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class WK implements InterfaceC3302Fq {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A01;
        String r1 = r2[3];
        String r9 = r2[6];
        if (r1.charAt(9) == r9.charAt(9)) goto L13;
        String[] r10 = A01;
        r10[7] = "";
        r10[1] = "4dyVwnIREhtUy8kbUvz4COx2efs";
        if (r7 >= r8) goto L11;
        int r11 = (r3[r7] ^ r6) ^ 91;
        String[] r12 = A01;
        String r13 = r12[3];
        String r14 = r12[6];
        if (r13.charAt(9) == r14.charAt(9)) goto L13;
        String[] r15 = A01;
        r15[2] = "YKvNYNoIe7sickVZlze0IU3YAzLP0yRC";
        r15[0] = "QfLwrAzJ9MWwcUOLXpFOoivgYgfoEA7m";
        r3[r7] = (byte) r11;
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L13:
        throw new RuntimeException();
    }

    public static void A01() {
        byte[] r3 = {74, 127, 127, 110, 102, 123, 127, 110, 111, 43, 127, 100, 43, 104, 121, 110, 106, 127, 110, 43, 111, 110, 104, 100, 111, 110, 121, 43, 109, 100, 121, 43, 126, 101, 120, 126, 123, 123, 100, 121, 127, 110, 111, 43, 109, 100, 121, 102, 106, 127, 77, 92, 92, 64, 69, 79, 77, 88, 69, 67, 66, 3, 79, 73, 77, 1, 26, 28, 20, 15, 30, 30, 2, 7, 13, 15, 26, 7, 1, 0, 65, 13, 11, 15, 67, 89, 94, 86, 89, 72, 72, 84, 81, 91, 89, 76, 81, 87, 86, 23, 92, 78, 90, 75, 77, 90, 75, 20, 5, 5, 25, 28, 22, 20, 1, 28, 26, 27, 90, 5, 18, 6, 56, 41, 41, 53, 48, 58, 56, 45, 48, 54, 55, 118, 45, 45, 52, 53, 114, 33, 52, 53, 86, 71, 71, 91, 94, 84, 86, 67, 94, 88, 89, 24, 79, 26, 90, 71, 3, 26, 84, 82, 86, 26, 1, 7, 15, 107, 122, 122, 102, 99, 105, 107, 126, 99, 101, 100, 37, 114, 39, 103, 122, 62, 39, 124, 126, 126, 119, 102, 102, 122, 127, 117, 119, 98, 127, 121, 120, 57, 110, 59, 103, 99, 127, 117, 125, 98, 127, 123, 115, 59, 98, 110, 37, 113, 49, 32, 32, 60, 57, 51, 49, 36, 57, Utf8.REPLACEMENT_BYTE, 62, 127, 40, 125, 35, 37, 50, 34, 57, 32, 26, 11, 22, 26, 65, 24, 26, 26, 110, 127, 98, 110, 53, 98, 55, 105, 105, 123};
        String[] r2 = A01;
        String r1 = r2[7];
        String r0 = r2[1];
        if (r1.length() == r0.length()) goto L7;
        String[] r4 = A01;
        r4[7] = "";
        r4[1] = "2GwQ5PhYbi899tQyrHJTlEvTlhB";
        A00 = r3;
        return;
    L7:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"WhhTtmL3IE0OcmfXWkhGt3DJMBKWOPru", "IevVaXk7JqzzQUabSVzCZHFLz34", "JQeKeaIRvnKict07eDImxsw0zmpeeDwJ", "rs4XVQZ55s40EhV5j5mU6ZQA9Y9rRaIz", "SJPDpX1Ek2cYyhaXJ8Sq3wDJ6OH3a64q", "ZrPZtqAmah23MQGa5C4AxOobVPmeO1Q6", "YNQWbrIx5dPz4M9Oia0FZFMQh4yL9BRJ", ""};
        A01();
    }

    public WK() {
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3302Fq
    public final WL A4Z(Format r6) {
        String r3 = r6.A0O;
        switch(r3.hashCode()) {
            case -1351681404: goto L45;
            case -1248334819: goto L42;
            case -1026075066: goto L39;
            case -1004728940: goto L26;
            case 691401887: goto L24;
            case 822864842: goto L21;
            case 930165504: goto L18;
            case 1566015601: goto L15;
            case 1566016562: goto L12;
            case 1668750253: goto L9;
            case 1693976202: goto L31;
            default: goto L4;
        };
    L4:
        byte r0 = -1;
    L5:
        switch(r0) {
            case 0: goto L66;
            case 1: goto L64;
            case 2: goto L62;
            case 3: goto L60;
            case 4: goto L58;
            case 5: goto L55;
            case 6: goto L54;
            case 7: goto L54;
            case 8: goto L51;
            case 9: goto L49;
            case 10: goto L48;
            default: goto L7;
        };
    L49:
        final List<byte[]> r1 = r6.A0P;
        return new C30434l(r1);
    L51:
        final int r2 = r6.A03;
        return new AnonymousClass52(r2);
    L55:
        final List<byte[]> r4 = r6.A0P;
        return new AnonymousClass46(r4);
    L7:
        throw new IllegalArgumentException(A00(0, 50, 80));
    L48:
        return new C30394h();
    L54:
        return new C5A(r6.A0O, r6.A03);
    L58:
        return new C4Q();
    L60:
        return new AnonymousClass47();
    L62:
        return new AnonymousClass45();
    L64:
        return new C30384g(r6.A0P);
    L66:
        return new AnonymousClass44();
    L26:
        String[] r5 = A01;
        String r7 = r5[7];
        String r8 = r5[1];
        if (r7.length() == r8.length()) goto L34;
        String[] r9 = A01;
        r9[2] = "KXlpriTpraKFcv57lT18lTeyRhtKtNSZ";
        r9[0] = "BNYOrjLD5iRKcrXVa2sdELjis64G4Od1";
        if (r3.equals(A00(236, 8, 53)) == false) goto L4;
        r0 = 0;
    L34:
        throw new RuntimeException();
    L31:
        String[] r10 = A01;
        String r11 = r10[4];
        String r12 = r10[5];
        if (r11.charAt(2) != r12.charAt(2)) goto L34;
        String[] r13 = A01;
        r13[3] = "iCK0DOAOAum2L2g39hl8m3YBdeVER5re";
        r13[6] = "HqF3vvc9y3ihxVKIIHQ9Z97D0VQRHqvW";
        if (r3.equals(A00(122, 20, 2)) == false) goto L4;
        r0 = 3;
        goto L5
    L9:
        if (r3.equals(A00(216, 20, 11)) == false) goto L4;
        r0 = 4;
        goto L5
    L12:
        if (r3.equals(A00(69, 19, 53)) == false) goto L4;
        r0 = 8;
        goto L5
    L15:
        if (r3.equals(A00(50, 19, 119)) == false) goto L4;
        r0 = 6;
        goto L5
    L18:
        if (r3.equals(A00(142, 25, 108)) == false) goto L4;
        r0 = 7;
        goto L5
    L21:
        if (r3.equals(A00(244, 10, 65)) == false) goto L4;
        r0 = 1;
        goto L5
    L24:
        if (r3.equals(A00(188, 28, 77)) == false) goto L4;
        r0 = 5;
        goto L5
    L39:
        if (r3.equals(A00(167, 21, 81)) == false) goto L4;
        r0 = 2;
        goto L5
    L42:
        if (r3.equals(A00(107, 15, 46)) == false) goto L4;
        r0 = 10;
        goto L5
    L45:
        if (r3.equals(A00(88, 19, 99)) == false) goto L4;
        r0 = 9;
        goto L5
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3302Fq
    public final boolean AGf(Format r6) {
        String r3 = r6.A0O;
        String mimeType = A00(236, 8, 53);
        if (mimeType.equals(r3) == true) goto L28;
        String mimeType2 = A00(244, 10, 65);
        if (mimeType2.equals(r3) == true) goto L28;
        String mimeType3 = A00(122, 20, 2);
        if (mimeType3.equals(r3) == true) goto L28;
        String[] r2 = A01;
        String r1 = r2[4];
        String r4 = r2[5];
        if (r1.charAt(2) != r4.charAt(2)) goto L11;
        String[] r5 = A01;
        r5[2] = "loep2I6zPFVtcRcjqtJxRjX9IyStAKeo";
        r5[0] = "undYhYHmNoLvcT1DYiuXgnR63VlRVc3K";
        String mimeType4 = A00(167, 21, 81);
        if (mimeType4.equals(r3) == true) goto L28;
        String mimeType5 = A00(216, 20, 11);
        if (mimeType5.equals(r3) == true) goto L28;
        String mimeType6 = A00(188, 28, 77);
        if (mimeType6.equals(r3) == true) goto L28;
        String mimeType7 = A00(50, 19, 119);
        if (mimeType7.equals(r3) == true) goto L28;
        String mimeType8 = A00(142, 25, 108);
        if (mimeType8.equals(r3) == true) goto L28;
        String mimeType9 = A00(69, 19, 53);
        if (mimeType9.equals(r3) == true) goto L28;
        String mimeType10 = A00(88, 19, 99);
        if (mimeType10.equals(r3) == true) goto L28;
        String mimeType11 = A00(107, 15, 46);
        if (mimeType11.equals(r3) == true) goto L28;
        return false;
    L11:
        throw new RuntimeException();
    L28:
        return true;
    }
}
