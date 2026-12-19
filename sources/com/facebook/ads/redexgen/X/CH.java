package com.facebook.ads.redexgen.X;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CH {
    public static byte[] A03;
    public static String[] A04;
    public static final long[] A05 = null;
    public int A00;
    public int A01;
    public final byte[] A02;

    public static String A02(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A03, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A04;
        String r1 = r2[6];
        String r9 = r2[2];
        if (r1.charAt(12) != r9.charAt(12)) goto L6;
        A04[3] = "ZERhDI0eRTm5worZScrGBygyYS9gFskv";
        if (r7 >= r8) goto L14;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 77);
        String[] r10 = A04;
        String r11 = r10[4];
        String r12 = r10[7];
        if (r11.charAt(6) != r12.charAt(6)) goto L6;
        String[] r13 = A04;
        r13[6] = "5jMkCIwJgzdMCgzRGNs7rdJ4OYAUyBry";
        r13[2] = "xyMLmlHhB2f8Cz8kVUOrh9ZTHBCB3Rr0";
        r7 = r7 + 1;
        goto L3
    L14:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A03() {
        A03 = new byte[]{64, 97, 46, 120, 111, 98, 103, 106, 46, 120, 111, 124, 103, 96, 122, 46, 98, 107, 96, 105, 122, 102, 46, 99, 111, 125, 101, 46, 104, 97, 123, 96, 106};
    }

    static {
        A04 = new String[]{"jNGyeOKibO3rZ", "Gh5JKt6GRlqFQi5f7wncYkOvXKUgvq3H", "CofAGDTz318WCwUORyk9cSrFfeh2Hkrj", "9nnBa0OOqYKGA4mW7JXlquoRY2XdVC9l", "SGv5o9U73t5KHQiabCNHP6atzf1gi70l", "Pw4XIo5raqSVixY1hwfj9nDYbuGZRESR", "ADqcQvt0hpjLC586x1ggUJbhpZ3DSlma", "N1vQLbUqrUUUOY9UOZX86MfJnRzuBUgh"};
        A03();
        A05 = new long[]{128, 64, 32, 16, 8, 4, 2, 1};
    }

    public CH() {
        this.A02 = new byte[8];
    }

    public static int A00(int r7) {
        int r5 = 0;
    L3:
        long[] r1 = A05;
        int varIntLength = r1.length;
        if (r5 >= varIntLength) goto L12;
        if ((r1[r5] & ((long) r7)) != 0) goto L8;
        r5 = r5 + 1;
        goto L3
    L8:
        return r5 + 1;
    L12:
        return -1;
    }

    public static long A01(byte[] r11, int r12, boolean r13) {
        long r2 = ((long) r11[0]) & 255;
        if (r13 == false) goto L9;
        long r7 = A05[r12 - 1];
        String[] r4 = A04;
        if (r4[5].charAt(17) != r4[1].charAt(17)) goto L7;
        A04[0] = "UDmiDfZ1LL8gM";
        r2 = r2 & (r7 ^ (-1));
        goto L9
    L7:
        throw new RuntimeException();
    L9:
        int r5 = 1;
    L10:
        if (r5 >= r12) goto L16;
        long r3 = r2 << 8;
        byte r6 = r11[r5];
        if (A04[3].charAt(15) == 'N') goto L15;
        String[] r8 = A04;
        r8[6] = "cm8OQheSofC6CbyPg1WnuKrHLhcydwvw";
        r8[2] = "ayPMvBCy6e1LCFJPDiyGHhHMjUGacyfS";
        long varint = r6;
        r2 = r3 | (varint & 255);
        r5 = r5 + 1;
        goto L10
    L15:
        throw new RuntimeException();
    L16:
        return r2;
    }

    public final int A04() {
        return this.A00;
    }

    public final long A05(InterfaceC3219Bt r5, boolean r6, boolean r7, int r8) throws IOException, InterruptedException {
        if (this.A01 == 0) goto L5;
    L11:
        int r1 = this.A00;
        if (r1 <= r8) goto L15;
        this.A01 = 0;
        return -2;
    L15:
        if (r1 == 1) goto L17;
        r5.readFully(this.A02, 1, r1 - 1);
    L17:
        this.A01 = 0;
        return A01(this.A02, this.A00, r7);
    L5:
        if (r5.AEM(this.A02, 0, 1, r6) == true) goto L8;
        return -1;
    L8:
        int firstByte = this.A02[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r2 = A00(firstByte);
        this.A00 = r2;
        if (r2 == (-1)) goto L20;
        this.A01 = 1;
        goto L11
    L20:
        throw new IllegalStateException(A02(0, 33, 67));
    }

    public final void A06() {
        this.A01 = 0;
        this.A00 = 0;
    }
}
