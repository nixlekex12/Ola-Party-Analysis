package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class G8 {
    public static String[] A09;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public boolean A06;
    public final C3361Hz A07;
    public final int[] A08;

    static {
        A09 = new String[]{"Ae51WtdtbsQ7oHVSUK2kH2lkhYtCD", "qx7lDBYo1odo5Y55vJBjPuPd0SCIUsyA", "8Fm6CMM7j8ObWzEih", "Wlrw6QUG7RBgeIlzL5kKGv4h4BsSo73q", "KMN6ZJtdLdMqvcVUA0dmI7c1fz02SP9b", "8oEfNfnBPUmBxW5HI", "jCL3JtrXJCo63I6Hw50xrAvVkRQtnXEj", "6zRYHFDNSsaLRa7ASpeJIQcC6Xopjreo"};
    }

    public G8() {
        this.A07 = new C3361Hz();
        this.A08 = new int[256];
    }

    public static /* synthetic */ void A00(G8 r0, C3361Hz r1, int r2) {
        r0.A05(r1, r2);
    }

    public static /* synthetic */ void A01(G8 r0, C3361Hz r1, int r2) {
        r0.A03(r1, r2);
    }

    public static /* synthetic */ void A02(G8 r0, C3361Hz r1, int r2) {
        r0.A04(r1, r2);
    }

    private void A03(C3361Hz r7, int r8) {
        if (r8 >= 4) goto L5;
        return;
    L5:
        r7.A0Z(3);
        if ((r7.A0E() & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) == 0) goto L27;
        int position = 1;
    L8:
        int r3 = r8 - 4;
        if (position == 0) goto L21;
        String[] r2 = A09;
        if (r2[4].charAt(22) != r2[7].charAt(22)) goto L13;
        String[] r4 = A09;
        r4[2] = "m4TsyqBzkyxUuct48";
        r4[5] = "zfIYrv7wq9TBAE9Jz";
        if (r3 >= 7) goto L17;
        return;
    L17:
        int totalLength = r7.A0G();
        if (totalLength >= 4) goto L20;
        return;
    L20:
        this.A01 = r7.A0I();
        this.A00 = r7.A0I();
        this.A07.A0W(totalLength - 4);
        r3 = r3 - 7;
    L13:
        throw new RuntimeException();
    L21:
        int r5 = this.A07.A06();
        int position2 = this.A07.A07();
        if (r5 >= position2) goto L30;
        if (r3 <= 0) goto L31;
        int bytesToRead = Math.min(r3, position2 - r5);
        C3361Hz r6 = this.A07;
        String[] r9 = A09;
        String r1 = r9[4];
        String r10 = r9[7];
        int r11 = r1.charAt(22);
        int position3 = r10.charAt(22);
        if (r11 != position3) goto L13;
        A09[6] = "1YWr3OwQ0jPjYWbciqj9BosGRiIvHZyi";
        r7.A0c(r6.A00, r5, bytesToRead);
        this.A07.A0Y(r5 + bytesToRead);
        return;
    L31:
        return;
    L30:
        return;
    L27:
        position = 0;
        goto L8
    }

    private void A04(C3361Hz r2, int r3) {
        if (r3 >= 19) goto L5;
        return;
    L5:
        this.A05 = r2.A0I();
        this.A04 = r2.A0I();
        r2.A0Z(11);
        this.A02 = r2.A0I();
        this.A03 = r2.A0I();
    }

    private void A05(C3361Hz r18, int r19) {
        if ((r19 % 5) == 2) goto L5;
        return;
    L5:
        r18.A0Z(2);
        Arrays.fill(this.A08, 0);
        int r6 = r19 / 5;
        int index = 0;
    L6:
        if (index >= r6) goto L8;
        int r16 = r18.A0E();
        int a = r18.A0E();
        int r15 = r18.A0E();
        int r13 = r18.A0E();
        int entryCount = r15 - 128;
        int i = (int) (((double) a) + (((double) entryCount) * 1.402d));
        int g = (int) ((((double) a) - (((double) (r13 - 128)) * 0.34414d)) - (((double) (r15 - 128)) * 0.71414d));
        int entryCount2 = r18.A0E() << 24;
        this.A08[r16] = ((entryCount2 | (IF.A06(i, 0, 255) << 16)) | (IF.A06(g, 0, 255) << 8)) | IF.A06((int) (((double) a) + (((double) (r13 - 128)) * 1.772d)), 0, 255);
        index = index + 1;
        goto L6
    L8:
        this.A06 = true;
    }

    public final C3299Fn A06() {
        if (this.A05 != 0) goto L5;
        return null;
    L5:
        if (this.A04 != 0) goto L7;
        return null;
    L7:
        if (this.A01 != 0) goto L9;
        return null;
    L9:
        if (this.A00 != 0) goto L11;
        return null;
    L11:
        if (this.A07.A07() != 0) goto L13;
        return null;
    L13:
        if (this.A07.A06() != this.A07.A07()) goto L53;
        boolean r3 = this.A06;
        if (A09[6].charAt(24) == 'V') goto L40;
        A09[1] = "nq70zeHujM7cnH9A4IhpB5iOObfNW5He";
        if (r3 == false) goto L54;
        this.A07.A0Y(0);
        int[] r4 = new int[this.A01 * this.A00];
        int switchBits = 0;
    L22:
        if (switchBits >= r4.length) goto L37;
        int argbBitmapDataIndex = this.A07.A0E();
        if (argbBitmapDataIndex != 0) goto L25;
        int argbBitmapDataIndex2 = this.A07.A0E();
        if (argbBitmapDataIndex2 == 0) goto L22;
        if ((argbBitmapDataIndex2 & 64) != 0) goto L36;
        int r1 = argbBitmapDataIndex2 & 63;
    L32:
        if ((argbBitmapDataIndex2 & org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3) != 0) goto L35;
        int argbBitmapDataIndex3 = 0;
    L34:
        Arrays.fill(r4, switchBits, switchBits + r1, argbBitmapDataIndex3);
        switchBits = switchBits + r1;
        goto L22
    L35:
        argbBitmapDataIndex3 = this.A08[this.A07.A0E()];
        goto L34
    L36:
        r1 = ((argbBitmapDataIndex2 & 63) << 8) | this.A07.A0E();
        goto L32
    L25:
        int[] argbBitmapData = this.A08;
        r4[switchBits] = argbBitmapData[argbBitmapDataIndex];
        switchBits = switchBits + 1;
        goto L22
    L37:
        Bitmap r5 = Bitmap.createBitmap(r4, this.A01, this.A00, Bitmap.Config.ARGB_8888);
        float r6 = this.A02;
        int argbBitmapDataIndex4 = this.A05;
        float r7 = r6 / argbBitmapDataIndex4;
        float r8 = this.A03;
        int r2 = this.A04;
        return new C3299Fn(r5, r7, 0, r8 / r2, 0, this.A01 / argbBitmapDataIndex4, this.A00 / r2);
    L54:
        return null;
    L40:
        throw new RuntimeException();
    L53:
        return null;
    }

    public final void A07() {
        this.A05 = 0;
        this.A04 = 0;
        this.A02 = 0;
        this.A03 = 0;
        this.A01 = 0;
        this.A00 = 0;
        this.A07.A0W(0);
        this.A06 = false;
    }
}
