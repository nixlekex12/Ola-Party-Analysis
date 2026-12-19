package com.bytedance.sdk.component.icD.pvs.icD;

import com.inmobi.commons.core.configs.AdConfig;
import java.net.IDN;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class Mxy {
    public static final Charset pvs = null;

    static {
        pvs = Charset.forName("UTF-8");
    }

    public static int icD(String r2, int r3, int r4) {
        int r5 = r4 - 1;
    L3:
        if (r5 < r3) goto L17;
        char r0 = r2.charAt(r5);
        if (r0 == '\t') goto L16;
        if (r0 == '\n') goto L16;
        if (r0 == '\f') goto L16;
        if (r0 == '\r') goto L16;
        if (r0 == ' ') goto L16;
        return r5 + 1;
    L16:
        r5 = r5 - 1;
        goto L3
    L17:
        return r3;
    }

    private static boolean icD(String r5) {
        int r1 = 0;
    L4:
        if (r1 >= r5.length()) goto L15;
        char r2 = r5.charAt(r1);
        if (r2 <= 31) goto L14;
        if (r2 >= 127) goto L14;
        if (" #%/:?@[\\]".indexOf(r2) != (-1)) goto L12;
        r1 = r1 + 1;
        goto L4
    L12:
        return true;
    L14:
        return true;
    L15:
        return false;
    }

    public static int pvs(char r2) {
        if (r2 >= '0') goto L5;
    L8:
        char r0 = 'a';
        if (r2 >= 'a') goto L11;
    L14:
        r0 = 'A';
        if (r2 >= 'A') goto L17;
        return -1;
    L17:
        if (r2 <= 'F') goto L13;
        return -1;
    L13:
        return (r2 - r0) + 10;
    L11:
        if (r2 > 'f') goto L14;
    L5:
        if (r2 > '9') goto L8;
        return r2 - '0';
    }

    public static int pvs(String r2, int r3, int r4) {
    L2:
        if (r3 >= r4) goto L15;
        char r0 = r2.charAt(r3);
        if (r0 == '\t') goto L14;
        if (r0 == '\n') goto L14;
        if (r0 == '\f') goto L14;
        if (r0 == '\r') goto L14;
        if (r0 == ' ') goto L14;
        return r3;
    L14:
        r3 = r3 + 1;
        goto L2
    L15:
        return r4;
    }

    public static int pvs(String r1, int r2, int r3, char r4) {
    L2:
        if (r2 >= r3) goto L7;
        if (r1.charAt(r2) == r4) goto L5;
        r2 = r2 + 1;
        goto L2
    L5:
        return r2;
    L7:
        return r3;
    }

    public static int pvs(String r2, int r3, int r4, String r5) {
    L2:
        if (r3 >= r4) goto L7;
        if (r5.indexOf(r2.charAt(r3)) != (-1)) goto L5;
        r3 = r3 + 1;
        goto L2
    L5:
        return r3;
    L7:
        return r4;
    }

    public static String pvs(String r3) {
        if (r3.contains(":") == true) goto L5;
        String r4 = IDN.toASCII(r3).toLowerCase(Locale.US);     // Catch: IllegalArgumentException -> L25
        if (r4.isEmpty() == false) goto L21;
        return null;
    L21:
        if (icD(r4) == false) goto L24;
        return null;
    L24:
        return r4;
    L25:
        return null;
    L5:
        if (r3.startsWith("[") == true) goto L7;
    L9:
        InetAddress r0 = vG(r3, 0, r3.length());
    L10:
        if (r0 != null) goto L12;
        return null;
    L12:
        byte[] r1 = r0.getAddress();
        if (r1.length != 16) goto L17;
        return pvs(r1);
    L17:
        throw new AssertionError("Invalid IPv6 address: '" + r3 + "'");
    L7:
        if (r3.endsWith("]") == false) goto L9;
        r0 = vG(r3, 1, r3.length() - 1);
        goto L10
    }

    private static String pvs(byte[] r8) {
        int r0 = 0;
        int r1 = -1;
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r2 >= r8.length) goto L18;
        int r4 = r2;
    L6:
        if (r4 >= 16) goto L12;
        if (r8[r4] != 0) goto L12;
        if (r8[r4 + 1] != 0) goto L12;
        r4 = r4 + 2;
    L12:
        int r5 = r4 - r2;
        if (r5 <= r3) goto L17;
        if (r5 < 4) goto L17;
        r1 = r2;
        r3 = r5;
    L17:
        r2 = r4 + 2;
        goto L4
    L18:
        pvs r6 = new pvs();
    L20:
        if (r0 >= r8.length) goto L30;
        if (r0 == r1) goto L23;
        if (r0 <= 0) goto L28;
        r6.icD(58);
    L28:
        r6.icD(((r8[r0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (r8[r0 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        r0 = r0 + 2;
        goto L20
    L23:
        r6.icD(58);
        r0 = r0 + r3;
        if (r0 != 16) goto L20;
        r6.icD(58);
        goto L20
    L30:
        return r6.vG();
    }

    public static void pvs(long r5, long r7, long r9) {
        if ((r7 | r9) < 0) goto L10;
        if (r7 > r5) goto L10;
        if ((r5 - r7) < r9) goto L10;
        return;
    L10:
        throw new ArrayIndexOutOfBoundsException();
    }

    private static boolean pvs(String r7, int r8, int r9, byte[] r10, int r11) {
        int r0 = r11;
    L4:
        if (r8 >= r9) goto L31;
        if (r0 == r10.length) goto L7;
        if (r0 != r11) goto L10;
    L13:
        int r2 = r8;
        int r3 = 0;
    L14:
        if (r2 >= r9) goto L27;
        char r4 = r7.charAt(r2);
        if (r4 < '0') goto L27;
        if (r4 > '9') goto L27;
        if (r3 != 0) goto L22;
        if (r8 == r2) goto L22;
        return false;
    L22:
        r3 = ((r3 * 10) + r4) - 48;
        if (r3 > 255) goto L24;
        r2 = r2 + 1;
        goto L14
    L24:
        return false;
    L27:
        if ((r2 - r8) == 0) goto L28;
        r10[r0] = (byte) r3;
        r0 = r0 + 1;
        r8 = r2;
        goto L4
    L28:
        return false;
    L10:
        if (r7.charAt(r8) != '.') goto L11;
        r8 = r8 + 1;
        goto L13
    L11:
        return false;
    L7:
        return false;
    L31:
        if (r0 == (r11 + 4)) goto L33;
        return false;
    L33:
        return true;
    }

    public static boolean pvs(byte[] r4, int r5, byte[] r6, int r7, int r8) {
        int r1 = 0;
    L3:
        if (r1 >= r8) goto L8;
        if (r4[r1 + r5] != r6[r1 + r7]) goto L6;
        r1 = r1 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    private static InetAddress vG(String r11, int r12, int r13) {
        byte[] r1 = new byte[16];
        int r4 = 0;
        int r5 = -1;
        int r6 = -1;
    L4:
        if (r12 >= r13) goto L41;
        if (r4 == 16) goto L6;
        int r8 = r12 + 2;
        if (r8 <= r13) goto L10;
    L17:
        if (r4 != 0) goto L19;
    L28:
        r6 = r12;
    L29:
        r12 = r6;
        int r9 = 0;
    L30:
        if (r12 >= r13) goto L34;
        int r10 = pvs(r11.charAt(r12));
        if (r10 == (-1)) goto L34;
        r9 = (r9 << 4) + r10;
        r12 = r12 + 1;
    L34:
        int r14 = r12 - r6;
        if (r14 == 0) goto L40;
        if (r14 > 4) goto L40;
        int r7 = r4 + 1;
        r1[r4] = (byte) ((r9 >>> 8) & 255);
        r4 = r7 + 1;
        r1[r7] = (byte) (r9 & 255);
    L40:
        return null;
    L19:
        if (r11.regionMatches(r12, ":", 0, 1) == false) goto L22;
        r12 = r12 + 1;
        goto L28
    L22:
        if (r11.regionMatches(r12, ".", 0, 1) == true) goto L24;
        return null;
    L24:
        if (pvs(r11, r6, r13, r1, r4 - 2) == true) goto L26;
        return null;
    L26:
        r4 = r4 + 2;
        goto L41
    L10:
        if (r11.regionMatches(r12, "::", 0, 2) == false) goto L17;
        if (r5 != (-1)) goto L12;
        r4 = r4 + 2;
        r5 = r4;
        if (r8 == r13) goto L41;
        r6 = r8;
        goto L29
    L12:
        return null;
    L6:
        return null;
    L41:
        if (r4 == 16) goto L49;
        if (r5 != (-1)) goto L44;
        return null;
    L44:
        int r15 = r4 - r5;
        System.arraycopy(r1, r5, r1, 16 - r15, r15);
        Arrays.fill(r1, r5, (16 - r4) + r5, (byte) 0);
    L49:
        return InetAddress.getByAddress(r1);
    L48:
        throw new AssertionError();
    }
}
