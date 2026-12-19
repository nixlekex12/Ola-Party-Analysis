package com.facebook.ads.redexgen.X;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class CG {
    public static String[] A02;
    public int A00;
    public final C3361Hz A01;

    static {
        A02 = new String[]{"ESBDEf5TGpIlPNlaK", "CFy8tTB", "6qe0qu0ibVEcKGfh7EvVwRhtqHBuEa1w", "V1Y5IBnxryXU9mIwJ4bJ5ToLD3C0Yk13", "4NTFTO6GqkeHPDwUARd0ySppWOd6l1dR", "CrEf7MIuMgaulYPqfRythdBqg4S56GJr", "vnXboZq45YJMaiP9ml0KXw1b9fE53h1M", "mdidS6i6KL2UNszMr3NEyBGV7VKvKKkC"};
    }

    public CG() {
        this.A01 = new C3361Hz(8);
    }

    private long A00(InterfaceC3219Bt r6) throws IOException, InterruptedException {
        r6.ADv(this.A01.A00, 0, 1);
        int r4 = this.A01.A00[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r4 != 0) goto L6;
        return Long.MIN_VALUE;
    L6:
        int mask = org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3;
        int length = 0;
    L7:
        int value = r4 & mask;
        if (value != 0) goto L10;
        mask = mask >> 1;
        length = length + 1;
        goto L7
    L10:
        int value2 = mask ^ (-1);
        int r5 = r4 & value2;
        r6.ADv(this.A01.A00, 1, length);
        int i = 0;
    L11:
        if (i >= length) goto L13;
        int value3 = i + 1;
        r5 = (r5 << 8) + (this.A01.A00[value3] & 255);
        i = i + 1;
        goto L11
    L13:
        int mask2 = this.A00;
        int value4 = length + 1;
        this.A00 = mask2 + value4;
        return r5;
    }

    public final boolean A01(InterfaceC3219Bt r21) throws IOException, InterruptedException {
        long r18 = r21.A7I();
        long r1 = 1024;
        if (r18 != (-1)) goto L5;
    L6:
        int r3 = (int) r1;
        r21.ADv(this.A01.A00, 0, 4);
        long tag = this.A01.A0M();
        this.A00 = 4;
    L8:
        if (tag == 440786851) goto L16;
        int bytesToSearch = this.A00 + 1;
        this.A00 = bytesToSearch;
        String[] r2 = A02;
        if (r2[0].length() == r2[1].length()) goto L35;
        String[] r4 = A02;
        r4[3] = "l1PkIDTfiQThV6hLB2tjOKdQnzuVnbjV";
        r4[7] = "5y1xvAdDSVehJ56urXHmNFO2pNzfP9GT";
        if (bytesToSearch == r3) goto L13;
        r21.ADv(this.A01.A00, 0, 1);
        tag = ((tag << 8) & (-256)) | ((long) (this.A01.A00[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        goto L8
    L13:
        return false;
    L35:
        throw new RuntimeException();
    L16:
        long r16 = A00(r21);
        long r5 = this.A00;
        if (r16 != Long.MIN_VALUE) goto L19;
    L22:
        return false;
    L19:
        if (r18 == (-1)) goto L23;
        if ((r5 + r16) >= r18) goto L22;
    L23:
        int r6 = this.A00;
        if (r6 >= (r5 + r16)) goto L48;
        long r0 = A00(r21);
        if (A02[2].charAt(30) == 'F') goto L46;
        A02[4] = "KE3nQOOCyGcxuS2VNFQSv9Xwlad9oCTx";
        if (r0 == Long.MIN_VALUE) goto L29;
        long r7 = A00(r21);
        if (r7 < 0) goto L38;
        if (A02[5].charAt(8) != 'M') goto L35;
        A02[4] = "oAhGCMJduqwag2F3qzvWFprzvodLwUMc";
        if (r7 > 2147483647L) goto L38;
        if (r7 == 0) goto L23;
        int r8 = (int) r7;
        String[] r9 = A02;
        if (r9[0].length() != r9[1].length()) goto L43;
        A02[4] = "dJss32nVjAcsiV2OBHnTjFQq6mdmK3qb";
        r21.A3W(r8);
        this.A00 += r8;
        goto L23
    L43:
        String[] r10 = A02;
        r10[3] = "DpgTASio69ZqWxB525eChTWXhoKF6GpR";
        r10[7] = "IdVdUYmR5RRrY4br74pFew5qFgYpPWK6";
        r21.A3W(r8);
        this.A00 += r8;
    L38:
        return false;
    L29:
        return false;
    L46:
        throw new RuntimeException();
    L48:
        if (r6 != (r5 + r16)) goto L68;
        return true;
    L68:
        return false;
    L5:
        if (r18 > 1024) goto L6;
        r1 = r18;
        goto L6
    }
}
