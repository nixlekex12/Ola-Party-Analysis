package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class I0 {
    public static String[] A04;
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    static {
        A04 = new String[]{"BtHKr", "GAfuq", "1TcIbYyYGpE6Ekv4glvvfZz9bC", "q9fmd3d0ImW5Daxca", "ooOXUvpeMSptobOLnq6qd7gNdq", "VwsWXVZM3brBJlmy9", "pSziVAe", "zUHU2CyO73eexnRwL2LOOWJW4Jr0bcWv"};
    }

    public I0(byte[] r1, int r2, int r3) {
        A08(r1, r2, r3);
    }

    private int A00() {
        int r2 = 0;
    L4:
        if (A0A() == true) goto L6;
        r2 = r2 + 1;
        goto L4
    L6:
        int r1 = (1 << r2) - 1;
        if (r2 <= 0) goto L11;
        int leadingZeros = A05(r2);
    L10:
        return r1 + leadingZeros;
    L11:
        leadingZeros = 0;
        goto L10
    }

    private void A01() {
        int r4 = this.A02;
        if (r4 < 0) goto L14;
        int r3 = this.A01;
        if (A04[1].length() == 29) goto L16;
        String[] r2 = A04;
        r2[6] = "f06qvbC";
        r2[0] = "HuIz9";
        if (r4 < r3) goto L11;
        if (r4 != r3) goto L14;
        if (this.A00 != 0) goto L14;
    L11:
        boolean r0 = true;
    L12:
        AbstractC3336Ha.A04(r0);
        return;
    L16:
        throw new RuntimeException();
    L14:
        r0 = false;
        goto L12
    }

    private boolean A02(int r6) {
        if (2 <= r6) goto L5;
    L18:
        return false;
    L5:
        if (r6 >= this.A01) goto L18;
        byte[] r3 = this.A03;
        byte r4 = r3[r6];
        String[] r2 = A04;
        if (r2[6].length() == r2[0].length()) goto L20;
        String[] r5 = A04;
        r5[5] = "Jod3dkhqFQ8qWj2s5";
        r5[3] = "0zxF2BZpdiUX5xaGz";
        if (r4 != 3) goto L18;
        if (r3[r6 - 2] != 0) goto L18;
        byte r7 = r3[r6 - 1];
        String[] r8 = A04;
        if (r8[6].length() == r8[0].length()) goto L20;
        String[] r9 = A04;
        r9[6] = "lQKXp2Z";
        r9[0] = "Kosug";
        if (r7 != 0) goto L18;
        return true;
    L20:
        throw new RuntimeException();
    }

    public final int A03() {
        int r2 = A00();
        int codeNum = r2 % 2;
        if (codeNum != 0) goto L7;
        int r1 = -1;
    L5:
        int codeNum2 = r2 + 1;
        return r1 * (codeNum2 / 2);
    L7:
        r1 = 1;
        goto L5
    }

    public final int A04() {
        return A00();
    }

    public final int A05(int r10) {
        int r8 = 0;
        int returnValue = this.A00;
        this.A00 = returnValue + r10;
    L3:
        int r5 = this.A00;
        int r7 = 2;
        if (r5 <= 8) goto L9;
        int r2 = r5 - 8;
        this.A00 = r2;
        byte[] r0 = this.A03;
        int r1 = this.A02;
        int returnValue2 = r0[r1];
        r8 = r8 | ((returnValue2 & 255) << r2);
        int returnValue3 = r1 + 1;
        if (A02(returnValue3) == true) goto L7;
        r7 = 1;
    L7:
        this.A02 = r1 + r7;
        goto L3
    L9:
        byte[] r3 = this.A03;
        int r4 = this.A02;
        int returnValue4 = r3[r4];
        int r6 = returnValue4 & 255;
        String[] r9 = A04;
        String r11 = r9[5];
        String r12 = r9[3];
        int r13 = r11.length();
        int returnValue5 = r12.length();
        if (r13 != returnValue5) goto L12;
        A04[7] = "CI85ryy9UuGcWp4q0bXmx78DrLL4QG6i";
        int returnValue6 = 8 - r5;
        int r14 = r8 | (r6 >> returnValue6);
        int returnValue7 = (-1) >>> (32 - r10);
        int r15 = r14 & returnValue7;
        if (r5 != 8) goto L18;
        this.A00 = 0;
        int returnValue8 = r4 + 1;
        if (A02(returnValue8) == false) goto L20;
    L17:
        this.A02 = r4 + r7;
        goto L18
    L20:
        r7 = 1;
    L18:
        A01();
        return r15;
    L12:
        throw new RuntimeException();
    }

    public final void A06() {
        int r2 = 1;
        int r1 = this.A00 + 1;
        this.A00 = r1;
        if (r1 != 8) goto L8;
        this.A00 = 0;
        int r3 = this.A02;
        if (A02(r3 + 1) == false) goto L7;
        r2 = 2;
    L7:
        this.A02 = r3 + r2;
    L8:
        A01();
    }

    public final void A07(int r7) {
        int r3 = this.A02;
        int oldByteOffset = r7 / 8;
        int numBytes = this.A02 + oldByteOffset;
        this.A02 = numBytes;
        int r4 = this.A00 + (r7 - (oldByteOffset * 8));
        this.A00 = r4;
        if (r4 <= 7) goto L9;
        int r5 = numBytes + 1;
        String[] r2 = A04;
        if (r2[2].length() != r2[4].length()) goto L7;
        String[] r6 = A04;
        r6[2] = "WKnUhbHg5PXpVOXLjQbslPOixC";
        r6[4] = "5elOCNAU3UTje1WUqtoqjArHkZ";
        this.A02 = r5;
        this.A00 = r4 - 8;
        goto L9
    L7:
        throw new RuntimeException();
    L9:
        int numBytes2 = r3 + 1;
    L11:
        if (numBytes2 > this.A02) goto L16;
        if (A02(numBytes2) == false) goto L15;
        this.A02++;
        numBytes2 = numBytes2 + 2;
    L15:
        numBytes2 = numBytes2 + 1;
        goto L11
    L16:
        A01();
    }

    public final void A08(byte[] r2, int r3, int r4) {
        this.A03 = r2;
        this.A02 = r3;
        this.A01 = r4;
        this.A00 = 0;
        A01();
    }

    public final boolean A09() {
        int r6 = this.A02;
        int r5 = this.A00;
        int r4 = 0;
    L3:
        int initialBitOffset = this.A02;
        int initialByteOffset = this.A01;
        if (initialBitOffset >= initialByteOffset) goto L8;
        if (A0A() == true) goto L8;
        r4 = r4 + 1;
    L8:
        int r3 = this.A02;
        int initialByteOffset2 = this.A01;
        if (r3 != initialByteOffset2) goto L17;
        int initialByteOffset3 = 1;
    L11:
        this.A02 = r6;
        this.A00 = r5;
        if (initialByteOffset3 != 0) goto L20;
        int initialByteOffset4 = r4 * 2;
        if (A0B(initialByteOffset4 + 1) == false) goto L21;
        return true;
    L21:
        return false;
    L20:
        return false;
    L17:
        initialByteOffset3 = 0;
        goto L11
    }

    public final boolean A0A() {
        if ((this.A03[this.A02] & (org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3 >> this.A00)) == 0) goto L7;
        boolean returnValue = true;
    L5:
        A06();
        return returnValue;
    L7:
        returnValue = false;
        goto L5
    }

    public final boolean A0B(int r6) {
        int numBytes = this.A02;
        int oldByteOffset = r6 / 8;
        int i = this.A02 + oldByteOffset;
        int newBitOffset = (this.A00 + r6) - (oldByteOffset * 8);
        if (newBitOffset <= 7) goto L5;
        i = i + 1;
        newBitOffset = newBitOffset - 8;
    L5:
        int newByteOffset = numBytes + 1;
    L7:
        if (newByteOffset > i) goto L14;
        if (i >= this.A01) goto L14;
        if (A02(newByteOffset) == false) goto L13;
        i = i + 1;
        newByteOffset = newByteOffset + 2;
    L13:
        newByteOffset = newByteOffset + 1;
    L14:
        int oldByteOffset2 = this.A01;
        if (i < oldByteOffset2) goto L18;
        if (i != oldByteOffset2) goto L19;
        if (newBitOffset != 0) goto L19;
        return true;
    L19:
        return false;
    L18:
        return true;
    }
}
