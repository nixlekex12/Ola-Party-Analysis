package com.facebook.ads.redexgen.X;

import com.inmobi.commons.core.configs.AdConfig;
import java.nio.charset.Charset;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3361Hz {
    public static byte[] A03;
    public static String[] A04;
    public byte[] A00;
    public int A01;
    public int A02;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        byte r8 = r3[r7];
        String[] r2 = A04;
        if (r2[6].length() == r2[4].length()) goto L9;
        String[] r9 = A04;
        r9[5] = "EdmI6fYX5kJGCYPfpqvG1yUufp2PCRFX";
        r9[3] = "bDUsxAC2PGUD72vhZpZ7z8M6PcC6y0P6";
        r3[r7] = (byte) ((r8 - r6) - 116);
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A01() {
        A03 = new byte[]{50, 87, 95, 74, 85, 82, 77, 9, 62, 61, 47, 22, 33, 9, 92, 78, 90, 94, 78, 87, 76, 78, 9, 76, 88, 87, 93, 82, 87, 94, 74, 93, 82, 88, 87, 9, 75, 98, 93, 78, 35, 9, 41, 78, 86, 65, 76, 73, 68, 0, 53, 52, 38, 13, 24, 0, 83, 69, 81, 85, 69, 78, 67, 69, 0, 70, 73, 82, 83, 84, 0, 66, 89, 84, 69, 26, 0, -35, -8, -7, -87, -21, -14, -3, -87, -9, -8, -3, -87, 3, -18, -5, -8, -61, -87, -32, -33, -47, -72, -61};
    }

    static {
        A04 = new String[]{"oSbtVRwphkTFlAHrFUFfvlQVewHH9uZD", "ke9406sA8vEe4ogcratlCLLRCygX4Y6v", "LkVrMYKeL4j", "rD3J2lWEcQES1OY4rXh7UnGCqOy7njew", "qJRaOB7ViewD6", "qa5huEKLFbsop1eqm4Yriado9DIEiYjV", "GSl3McmMnOZYTOuxGBg0tC3pnH", "ySC3qX4TjccxO5mLdOZ"};
        A01();
    }

    public C3361Hz() {
    }

    public C3361Hz(int r2) {
        this.A00 = new byte[r2];
        this.A01 = r2;
    }

    public C3361Hz(byte[] r2) {
        this.A00 = r2;
        this.A01 = r2.length;
    }

    public C3361Hz(byte[] r1, int r2) {
        this.A00 = r1;
        this.A01 = r2;
    }

    public final char A02() {
        byte[] r3 = this.A00;
        int r2 = this.A02;
        int r1 = (r3[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        return (char) ((r3[r2 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r1);
    }

    public final double A03() {
        return Double.longBitsToDouble(A0L());
    }

    public final int A04() {
        return this.A01 - this.A02;
    }

    public final int A05() {
        byte[] r0 = this.A00;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.length;
    }

    public final int A06() {
        return this.A02;
    }

    public final int A07() {
        return this.A01;
    }

    public final int A08() {
        byte[] r4 = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        int r3 = (r4[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24;
        int r2 = r1 + 1;
        this.A02 = r2;
        int r5 = r3 | ((r4[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        int r6 = r2 + 1;
        this.A02 = r6;
        int r7 = r5 | ((r4[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        this.A02 = r6 + 1;
        return (r4[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r7;
    }

    public final int A09() {
        byte[] r4 = this.A00;
        int r0 = this.A02;
        int r3 = r0 + 1;
        this.A02 = r3;
        int r2 = ((r4[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) >> 8;
        int r1 = r3 + 1;
        this.A02 = r1;
        int r5 = r2 | ((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        this.A02 = r1 + 1;
        return (r4[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r5;
    }

    public final int A0A() {
        byte[] r4 = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        int r3 = r4[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r2 = r1 + 1;
        this.A02 = r2;
        int r5 = r3 | ((r4[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        int r6 = r2 + 1;
        this.A02 = r6;
        int r7 = r5 | ((r4[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
        this.A02 = r6 + 1;
        return ((r4[r6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | r7;
    }

    public final int A0B() {
        int r4 = A0A();
        if (r4 < 0) goto L6;
        return r4;
    L6:
        throw new IllegalStateException(A00(77, 18, 21) + r4);
    }

    public final int A0C() {
        byte[] r3 = this.A00;
        int r0 = this.A02;
        int r2 = r0 + 1;
        this.A02 = r2;
        int r1 = r3[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        this.A02 = r2 + 1;
        return ((r3[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | r1;
    }

    public final int A0D() {
        int b2 = A0E();
        int b1 = A0E();
        int b4 = A0E();
        int b3 = A0E();
        int b5 = (b2 << 21) | (b1 << 14);
        int b6 = b4 << 7;
        return (b5 | b6) | b3;
    }

    public final int A0E() {
        byte[] r2 = this.A00;
        int r1 = this.A02;
        this.A02 = r1 + 1;
        return r2[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final int A0F() {
        byte[] r4 = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        int r3 = (r4[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        int r2 = r1 + 1;
        this.A02 = r2;
        int r5 = (r4[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r3;
        int result = r2 + 2;
        this.A02 = result;
        return r5;
    }

    public final int A0G() {
        byte[] r4 = this.A00;
        int r0 = this.A02;
        int r3 = r0 + 1;
        this.A02 = r3;
        int r2 = (r4[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16;
        int r1 = r3 + 1;
        this.A02 = r1;
        int r5 = r2 | ((r4[r3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
        this.A02 = r1 + 1;
        return (r4[r1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r5;
    }

    public final int A0H() {
        int r4 = A08();
        if (r4 < 0) goto L6;
        return r4;
    L6:
        throw new IllegalStateException(A00(77, 18, 21) + r4);
    }

    public final int A0I() {
        byte[] r3 = this.A00;
        int r0 = this.A02;
        int r2 = r0 + 1;
        this.A02 = r2;
        int r1 = (r3[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.A02 = r2 + 1;
        return (r3[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r1;
    }

    public final long A0J() {
        byte[] r7 = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        long r3 = ((long) r7[r0]) & 255;
        int r6 = r1 + 1;
        this.A02 = r6;
        long r4 = r3 | ((((long) r7[r1]) & 255) << 8);
        int r5 = r6 + 1;
        this.A02 = r5;
        long r8 = r4 | ((((long) r7[r6]) & 255) << 16);
        int r9 = r5 + 1;
        this.A02 = r9;
        long r10 = r8 | ((((long) r7[r5]) & 255) << 24);
        int r11 = r9 + 1;
        this.A02 = r11;
        long r12 = r10 | ((((long) r7[r9]) & 255) << 32);
        int r13 = r11 + 1;
        this.A02 = r13;
        long r14 = r12 | ((((long) r7[r11]) & 255) << 40);
        int r15 = r13 + 1;
        this.A02 = r15;
        long r16 = r14 | ((((long) r7[r13]) & 255) << 48);
        this.A02 = r15 + 1;
        return ((((long) r7[r15]) & 255) << 56) | r16;
    }

    public final long A0K() {
        byte[] r7 = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        long r3 = ((long) r7[r0]) & 255;
        int r6 = r1 + 1;
        this.A02 = r6;
        long r4 = r3 | ((((long) r7[r1]) & 255) << 8);
        int r5 = r6 + 1;
        this.A02 = r5;
        long r8 = r4 | ((((long) r7[r6]) & 255) << 16);
        this.A02 = r5 + 1;
        return ((((long) r7[r5]) & 255) << 24) | r8;
    }

    public final long A0L() {
        byte[] r7 = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        long r2 = (((long) r7[r0]) & 255) << 56;
        int r6 = r1 + 1;
        this.A02 = r6;
        long r3 = r2 | ((((long) r7[r1]) & 255) << 48);
        int r4 = r6 + 1;
        this.A02 = r4;
        long r5 = r3 | ((((long) r7[r6]) & 255) << 40);
        int r8 = r4 + 1;
        this.A02 = r8;
        long r9 = r5 | ((((long) r7[r4]) & 255) << 32);
        int r10 = r8 + 1;
        this.A02 = r10;
        long r11 = r9 | ((((long) r7[r8]) & 255) << 24);
        int r12 = r10 + 1;
        this.A02 = r12;
        long r13 = r11 | ((((long) r7[r10]) & 255) << 16);
        int r14 = r12 + 1;
        this.A02 = r14;
        long r15 = r13 | ((((long) r7[r12]) & 255) << 8);
        this.A02 = r14 + 1;
        return (((long) r7[r14]) & 255) | r15;
    }

    public final long A0M() {
        byte[] r7 = this.A00;
        int r0 = this.A02;
        int r1 = r0 + 1;
        this.A02 = r1;
        long r2 = (((long) r7[r0]) & 255) << 24;
        int r6 = r1 + 1;
        this.A02 = r6;
        long r3 = r2 | ((((long) r7[r1]) & 255) << 16);
        int r4 = r6 + 1;
        this.A02 = r4;
        long r5 = r3 | ((((long) r7[r6]) & 255) << 8);
        this.A02 = r4 + 1;
        return (((long) r7[r4]) & 255) | r5;
    }

    public final long A0N() {
        long r2 = A0L();
        if (r2 < 0) goto L6;
        return r2;
    L6:
        throw new IllegalStateException(A00(77, 18, 21) + r2);
    }

    public final long A0O() {
        int r5 = 0;
        byte[] r1 = this.A00;
        int length = this.A02;
        long r3 = r1[length];
        int r9 = 7;
    L4:
        if (r9 < 0) goto L9;
        int length2 = 1 << r9;
        long value = length2;
        if ((value & r3) == 0) goto L7;
        r9 = r9 - 1;
        goto L4
    L7:
        if (r9 >= 6) goto L20;
        int length3 = 1 << r9;
        r3 = r3 & ((long) (length3 - 1));
        r5 = 7 - r9;
        goto L9
    L20:
        if (r9 != 7) goto L9;
        r5 = 1;
    L9:
        if (r5 == 0) goto L28;
        int r7 = 1;
    L11:
        if (r7 >= r5) goto L25;
        byte[] r10 = this.A00;
        int r8 = this.A02;
        if (A04[2].length() != 11) goto L15;
        A04[2] = "bgE5KGMxqsO";
        byte r2 = r10[r8 + r7];
        if ((r2 & 192) != 128) goto L24;
        int length4 = r2 & Utf8.REPLACEMENT_BYTE;
        r3 = (r3 << 6) | ((long) length4);
        r7 = r7 + 1;
        goto L11
    L24:
        throw new NumberFormatException(A00(0, 42, 117) + r3);
    L15:
        throw new RuntimeException();
    L25:
        int length5 = this.A02;
        this.A02 = length5 + r5;
        return r3;
    L28:
        throw new NumberFormatException(A00(42, 35, 108) + r3);
    }

    public final String A0P() {
        if (A04() != 0) goto L6;
        return null;
    L6:
        int r3 = this.A02;
    L7:
        int lineLimit = this.A01;
        if (r3 >= lineLimit) goto L12;
        int lineLimit2 = this.A00[r3];
        if (IF.A0d(lineLimit2) == true) goto L12;
        r3 = r3 + 1;
    L12:
        int r5 = this.A02;
        int lineLimit3 = r3 - r5;
        if (lineLimit3 < 3) goto L21;
        byte[] r2 = this.A00;
        if (r2[r5] != (-17)) goto L21;
        int lineLimit4 = r5 + 1;
        if (r2[lineLimit4] != (-69)) goto L21;
        int lineLimit5 = r5 + 2;
        if (r2[lineLimit5] != (-65)) goto L21;
        this.A02 = r5 + 3;
    L21:
        byte[] r4 = this.A00;
        int r1 = this.A02;
        int lineLimit6 = r3 - r1;
        String r6 = IF.A0R(r4, r1, lineLimit6);
        this.A02 = r3;
        int r7 = this.A01;
        if (r3 != r7) goto L24;
        return r6;
    L24:
        byte[] r8 = this.A00;
        if (r8[r3] != 13) goto L29;
        int lineLimit7 = r3 + 1;
        this.A02 = lineLimit7;
        if (lineLimit7 != r7) goto L29;
        return r6;
    L29:
        int r9 = this.A02;
        String line = A04[0];
        if (line.charAt(27) == 'i') goto L39;
        A04[7] = "dK52fOK8jWv7xyi3a3n";
        if (r8[r9] != 10) goto L36;
        int r10 = r9 + 1;
        String line2 = A04[0];
        if (line2.charAt(27) == 'i') goto L37;
        String[] r11 = A04;
        r11[5] = "CzkRNJa9FDUHAtzqy7ViO0FrfGLEXvBM";
        r11[3] = "L6K2rBVJE7KS5cY2UbZwATPHMS3LrQAX";
        this.A02 = r10;
        goto L36
    L37:
        A04[0] = "fuXjTapUFN2iKU6xFo1uSk4UrCSPBhbp";
        this.A02 = r10;
    L36:
        return r6;
    L39:
        throw new RuntimeException();
    }

    public final String A0Q() {
        if (A04() != 0) goto L6;
        return null;
    L6:
        int r3 = this.A02;
    L7:
        int stringLimit = this.A01;
        if (r3 >= stringLimit) goto L12;
        int stringLimit2 = this.A00[r3];
        if (stringLimit2 == 0) goto L12;
        r3 = r3 + 1;
    L12:
        byte[] r2 = this.A00;
        int r1 = this.A02;
        int stringLimit3 = r3 - r1;
        String string = IF.A0R(r2, r1, stringLimit3);
        this.A02 = r3;
        int stringLimit4 = this.A01;
        if (r3 >= stringLimit4) goto L15;
        int stringLimit5 = r3 + 1;
        this.A02 = stringLimit5;
    L15:
        return string;
    }

    public final String A0R(int r5) {
        if (r5 == 0) goto L4;
        int r3 = r5;
        int lastIndex = this.A02;
        int stringLength = lastIndex + r5;
        int r1 = stringLength - 1;
        int stringLength2 = this.A01;
        if (r1 >= stringLength2) goto L10;
        int stringLength3 = this.A00[r1];
        if (stringLength3 != 0) goto L10;
        r3 = r3 - 1;
    L10:
        String r4 = IF.A0R(this.A00, lastIndex, r3);
        String[] r2 = A04;
        String r6 = r2[6];
        String r0 = r2[4];
        int r7 = r6.length();
        int stringLength4 = r0.length();
        if (r7 == stringLength4) goto L15;
        String[] r8 = A04;
        r8[6] = "dyM2aynMSNvMWhKjh5bvH5o1wH";
        r8[4] = "u6o51QVZzHu50";
        int stringLength5 = this.A02;
        this.A02 = stringLength5 + r5;
        return r4;
    L15:
        throw new RuntimeException();
    L4:
        return A00(0, 0, 25);
    }

    public final String A0S(int r4) {
        return A0T(r4, Charset.forName(A00(95, 5, 23)));
    }

    public final String A0T(int r4, Charset r5) {
        String r1 = new String(this.A00, this.A02, r4, r5);
        this.A02 += r4;
        return r1;
    }

    public final short A0U() {
        byte[] r3 = this.A00;
        int r0 = this.A02;
        int r2 = r0 + 1;
        this.A02 = r2;
        int r1 = (r3[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8;
        this.A02 = r2 + 1;
        return (short) ((r3[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | r1);
    }

    public final void A0V() {
        this.A02 = 0;
        this.A01 = 0;
    }

    public final void A0W(int r2) {
        if (A05() >= r2) goto L7;
        byte[] r0 = new byte[r2];
    L5:
        A0b(r0, r2);
        return;
    L7:
        r0 = this.A00;
        goto L5
    }

    public final void A0X(int r2) {
        if (r2 >= 0) goto L4;
    L8:
        boolean r0 = false;
    L6:
        AbstractC3336Ha.A03(r0);
        this.A01 = r2;
        return;
    L4:
        if (r2 > this.A00.length) goto L8;
        r0 = true;
        goto L6
    }

    public final void A0Y(int r2) {
        if (r2 >= 0) goto L4;
    L8:
        boolean r0 = false;
    L6:
        AbstractC3336Ha.A03(r0);
        this.A02 = r2;
        return;
    L4:
        if (r2 > this.A01) goto L8;
        r0 = true;
        goto L6
    }

    public final void A0Z(int r2) {
        A0Y(this.A02 + r2);
    }

    public final void A0a(C3360Hy r3, int r4) {
        A0c(r3.A00, 0, r4);
        r3.A07(0);
    }

    public final void A0b(byte[] r2, int r3) {
        this.A00 = r2;
        this.A01 = r3;
        this.A02 = 0;
    }

    public final void A0c(byte[] r3, int r4, int r5) {
        System.arraycopy(this.A00, this.A02, r3, r4, r5);
        this.A02 += r5;
    }
}
