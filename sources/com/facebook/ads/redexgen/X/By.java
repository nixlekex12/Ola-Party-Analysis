package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class By {
    public static byte[] A07;
    public static String[] A08;
    public static final int[] A09 = null;
    public static final int[] A0A = null;
    public static final int[] A0B = null;
    public static final int[] A0C = null;
    public static final int[] A0D = null;
    public static final int[] A0E = null;
    public static final String[] A0F = null;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public String A06;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A07, r4, r4 + r5);
        int r7 = 0;
    L4:
        if (r7 >= r3.length) goto L11;
        int r8 = r3[r7] - r6;
        String[] r2 = A08;
        if (r2[6].charAt(26) == r2[2].charAt(26)) goto L9;
        String[] r9 = A08;
        r9[6] = "mZfo4fIlXHQscYR0BkWPKUfaL8c0bByk";
        r9[2] = "AkiufmiMzZJvhyS77AiglOXb5e3YRP2V";
        r3[r7] = (byte) (r8 - 94);
        r7 = r7 + 1;
        goto L4
    L9:
        throw new RuntimeException();
    L11:
        return new String(r3);
    }

    public static void A02() {
        A07 = new byte[]{-64, -44, -61, -56, -50, -114, -52, -49, -60, -58, 29, 49, 32, 37, 43, -21, 41, 44, 33, 35, -23, 8, -19, 50, 70, 53, 58, 64, 0, 62, 65, 54, 56, -2, 29, 3};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 16 out of bounds for length 16
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A04(int r14, By r15) {
        if ((r14 & (-2097152)) == (-2097152)) goto L5;
        return false;
    L5:
        int r7 = (r14 >>> 19) & 3;
        if (r7 != 1) goto L8;
        return false;
    L8:
        int r4 = (r14 >>> 17) & 3;
        if (r4 != 0) goto L11;
        return false;
    L11:
        int r5 = (r14 >>> 12) & 15;
        if (r5 == 0) goto L14;
        if (r5 == 15) goto L14;
        int r1 = (r14 >>> 10) & 3;
        if (r1 != 3) goto L18;
        return false;
    L18:
        int r10 = A0E[r1];
        if (r7 != 2) goto L46;
        r10 = r10 / 2;
    L21:
        int r6 = (r14 >>> 9) & 1;
        if (r4 != 3) goto L33;
        if (r7 != 3) goto L32;
        int r8 = A09[r5 - 1];
    L25:
        int r9 = (((r8 * 12000) / r10) + r6) * 4;
        int r13 = 384;
    L26:
        String r11 = A0F[3 - r4];
        if (((r14 >> 6) & 3) != 3) goto L31;
        int r12 = 1;
    L29:
        r15.A03(r7, r11, r9, r10, r12, r8 * 1000, r13);
        return true;
    L31:
        r12 = 2;
        goto L29
    L32:
        r8 = A0D[r5 - 1];
        goto L25
    L33:
        int r16 = 144000;
        if (r7 != 3) goto L39;
        if (r4 != 2) goto L38;
        r8 = A0A[r5 - 1];
    L37:
        r13 = 1152;
        r9 = ((144000 * r8) / r10) + r6;
        goto L26
    L38:
        r8 = A0B[r5 - 1];
        goto L37
    L39:
        r8 = A0C[r5 - 1];
        if (r4 != 1) goto L45;
        r13 = 576;
    L42:
        if (r4 != 1) goto L44;
        r16 = 72000;
    L44:
        r9 = ((r16 * r8) / r10) + r6;
        goto L26
    L45:
        r13 = 1152;
        goto L42
    L46:
        if (r7 != 0) goto L21;
        r10 = r10 / 4;
    L14:
        return false;
    }

    static {
        A08 = new String[]{"FJwhSbR0Dqb1wEJXVBdpfUEyE2PwmXT5", "QXyUQtNV4ztNvs", "u680PItdmSCtrwUArgQMKOt5dGhFKyFy", "M6QX6bpZXsa0EpVfLqUIYL0ok3oIyD", "4ddrBoC1HSiu89JLzfXMV59B74qIm2xJ", "MUUz2dKYtP7sZF6Tuk5kEGRgHEx452fJ", "i1sqGOju2LE8Q92QQNgFTaNu0rUo1z4f", "5HWyWxmgcaxBLo1LpD3PpaOIjtbRMHJC"};
        A02();
        A0F = new String[]{A01(10, 13, 94), A01(23, 13, 115), A01(0, 10, 1)};
        A0E = new int[]{44100, 48000, 32000};
        A09 = new int[]{32, 64, 96, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 160, 192, 224, 256, 288, 320, 352, 384, 416, 448};
        A0D = new int[]{32, 48, 56, 64, 80, 96, 112, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 144, 160, 176, 192, 224, 256};
        A0A = new int[]{32, 48, 56, 64, 80, 96, 112, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 160, 192, 224, 256, 320, 384};
        A0B = new int[]{32, 40, 48, 56, 64, 80, 96, 112, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 160, 192, 224, 256, 320};
        A0C = new int[]{8, 16, 24, 32, 40, 48, 56, 64, 80, 96, 112, org.libjpegturbo.turbojpeg.TJ.FLAG_FORCESSE3, 144, 160};
    }

    public By() {
    }

    public static int A00(int r10) {
        if ((r10 & (-2097152)) == (-2097152)) goto L5;
        return -1;
    L5:
        int r7 = (r10 >>> 19) & 3;
        if (r7 != 1) goto L8;
        return -1;
    L8:
        int layer = (r10 >>> 17) & 3;
        if (layer != 0) goto L11;
        return -1;
    L11:
        int padding = (r10 >>> 12) & 15;
        if (padding == 0) goto L14;
        if (padding == 15) goto L14;
        int r1 = (r10 >>> 10) & 3;
        if (r1 != 3) goto L18;
        return -1;
    L18:
        int r3 = A0E[r1];
        if (r7 != 2) goto L30;
        r3 = r3 / 2;
    L21:
        int r11 = (r10 >>> 9) & 1;
        String[] r2 = A08;
        String r4 = r2[5];
        String r5 = r2[4];
        int r6 = r4.charAt(20);
        int version = r5.charAt(20);
        if (r6 == version) goto L46;
        A08[0] = "wCPzQVRdLc9fuoZbbzdyTQMs65DUcW8k";
        if (layer != 3) goto L32;
        if (r7 != 3) goto L29;
        int version2 = padding - 1;
        int version3 = A09[version2];
    L28:
        return (((version3 * 12000) / r3) + r11) * 4;
    L29:
        int version4 = padding - 1;
        version3 = A0D[version4];
        goto L28
    L32:
        if (r7 != 3) goto L40;
        if (layer != 2) goto L39;
        int version5 = padding - 1;
        int r8 = A0A[version5];
    L35:
        int version6 = 144000;
        if (r7 != 3) goto L41;
        int version7 = 144000 * r8;
        return (version7 / r3) + r11;
    L41:
        if (layer != 1) goto L44;
        version6 = 72000;
    L44:
        return ((version6 * r8) / r3) + r11;
    L39:
        int version8 = padding - 1;
        r8 = A0B[version8];
        goto L35
    L40:
        int version9 = padding - 1;
        r8 = A0C[version9];
        goto L35
    L46:
        throw new RuntimeException();
    L30:
        if (r7 != 0) goto L21;
        r3 = r3 / 4;
    L14:
        return -1;
    }

    private void A03(int r1, String r2, int r3, int r4, int r5, int r6, int r7) {
        this.A05 = r1;
        this.A06 = r2;
        this.A02 = r3;
        this.A03 = r4;
        this.A01 = r5;
        this.A00 = r6;
        this.A04 = r7;
    }
}
