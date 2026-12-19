package com.bytedance.sdk.component.icD.pvs;

import com.inmobi.commons.core.configs.AdConfig;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yiw {
    private static final char[] Jd = null;
    private final String Mxy;
    private final String NB;
    private final String Wyp;
    final String icD;
    final String pvs;
    private final String sUS;
    private final List<String> so;
    final int vG;
    private final List<String> yiw;

    public static final class pvs {
        String Jd;
        int NB;
        String icD;
        String pvs;
        final List<String> sUS;
        String so;
        String vG;
        List<String> yiw;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.icD.pvs.yiw$pvs$pvs, reason: collision with other inner class name */
        static final enum EnumC0215pvs extends Enum<EnumC0215pvs> {
            public static final EnumC0215pvs Jd = null;
            public static final EnumC0215pvs NB = null;
            public static final EnumC0215pvs icD = null;
            public static final EnumC0215pvs pvs = null;
            private static final /* synthetic */ EnumC0215pvs[] sUS = null;
            public static final EnumC0215pvs vG = null;

            static {
                EnumC0215pvs r0 = new EnumC0215pvs("SUCCESS", 0);
                pvs = r0;
                EnumC0215pvs r1 = new EnumC0215pvs("MISSING_SCHEME", 1);
                icD = r1;
                EnumC0215pvs r3 = new EnumC0215pvs("UNSUPPORTED_SCHEME", 2);
                vG = r3;
                EnumC0215pvs r5 = new EnumC0215pvs("INVALID_PORT", 3);
                Jd = r5;
                EnumC0215pvs r7 = new EnumC0215pvs("INVALID_HOST", 4);
                NB = r7;
                sUS = new EnumC0215pvs[]{r0, r1, r3, r5, r7};
            }

            private EnumC0215pvs(String r1, int r2) {
                super(r1, r2);
            }

            public static EnumC0215pvs valueOf(String r1) {
                return (EnumC0215pvs) Enum.valueOf(EnumC0215pvs.class, r1);
            }

            public static EnumC0215pvs[] values() {
                return (EnumC0215pvs[]) sUS.clone();
            }
        }

        public pvs() {
            this.icD = "";
            this.vG = "";
            this.NB = -1;
            ArrayList r1 = new ArrayList();
            this.sUS = r1;
            r1.add("");
        }

        private static int Jd(String r2, int r3, int r4) {
        L2:
            if (r3 >= r4) goto L14;
            char r0 = r2.charAt(r3);
            if (r0 == ':') goto L13;
            if (r0 != '[') goto L12;
        L8:
            r3 = r3 + 1;
            if (r3 >= r4) goto L12;
            if (r2.charAt(r3) != ']') goto L8;
        L12:
            r3 = r3 + 1;
            goto L2
        L13:
            return r3;
        L14:
            return r4;
        }

        private static String NB(String r1, int r2, int r3) {
            return com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(yiw.pvs(r1, r2, r3, false));
        }

        private boolean NB(String r2) {
            if (r2.equals(".") == false) goto L5;
            return true;
        L5:
            if (r2.equalsIgnoreCase("%2e") == true) goto L11;
            return false;
        L11:
            return true;
        }

        private static int icD(String r7, int r8, int r9) {
            if ((r9 - r8) >= 2) goto L5;
            return -1;
        L5:
            char r0 = r7.charAt(r8);
            if (r0 < 'a') goto L8;
            if (r0 > 'z') goto L8;
        L11:
            r8 = r8 + 1;
            if (r8 >= r9) goto L31;
            char r1 = r7.charAt(r8);
            if (r1 < 'a') goto L16;
            if (r1 <= 'z') goto L11;
        L16:
            if (r1 < 'A') goto L19;
            if (r1 <= 'Z') goto L11;
        L19:
            if (r1 < '0') goto L23;
            if (r1 <= '9') goto L11;
        L23:
            if (r1 == '+') goto L11;
            if (r1 == '-') goto L11;
            if (r1 == '.') goto L11;
            if (r1 != ':') goto L31;
            return r8;
        L31:
            return -1;
        L8:
            if (r0 < 'A') goto L31;
            if (r0 <= 'Z') goto L11;
            goto L31
        }

        private pvs pvs(String r9, boolean r10) {
            int r3 = 0;
        L3:
            int r7 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r9, r3, r9.length(), "/\\");
            if (r7 >= r9.length()) goto L6;
            boolean r5 = true;
        L7:
            pvs(r9, r3, r7, r5, r10);
            r3 = r7 + 1;
            if (r3 <= r9.length()) goto L3;
            return this;
        L6:
            r5 = false;
            goto L7
        }

        private void pvs(String r11, int r12, int r13) {
            if (r12 != r13) goto L4;
            return;
        L4:
            char r0 = r11.charAt(r12);
            if (r0 != '/') goto L7;
        L10:
            this.sUS.clear();
            this.sUS.add("");
            r12 = r12 + 1;
        L12:
            int r6 = r12;
            if (r6 >= r13) goto L21;
            r12 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r11, r6, r13, "/\\");
            if (r12 >= r13) goto L17;
            boolean r1 = true;
        L18:
            pvs(r11, r6, r12, r1, true);
            if (r1 == false) goto L12;
            r12 = r12 + 1;
            goto L12
        L17:
            r1 = false;
            goto L18
        L21:
            return;
        L7:
            if (r0 == '\\') goto L10;
            List<String> r2 = this.sUS;
            r2.set(r2.size() - 1, "");
            goto L12
        }

        private void pvs(String r10, int r11, int r12, boolean r13, boolean r14) {
            String r15 = yiw.pvs(r10, r11, r12, " \"<>^`{}|/\\?#", r14, false, false, true, null);
            if (NB(r15) == false) goto L6;
            return;
        L6:
            if (sUS(r15) == false) goto L9;
            vG();
            return;
        L9:
            List<String> r16 = this.sUS;
            if (r16.get(r16.size() - 1).isEmpty() == false) goto L12;
            List<String> r17 = this.sUS;
            r17.set(r17.size() - 1, r15);
        L13:
            if (r13 == false) goto L16;
            this.sUS.add("");
            return;
        L16:
            return;
        L12:
            this.sUS.add(r15);
            goto L13
        }

        private static int sUS(String r10, int r11, int r12) {
            int r13 = Integer.parseInt(yiw.pvs(r10, r11, r12, "", false, false, false, true, null));     // Catch: NumberFormatException -> L9
            if (r13 <= 0) goto L8;
            if (r13 > 65535) goto L8;
            return r13;
        L8:
            return -1;
        }

        private boolean sUS(String r2) {
            if (r2.equals("..") == false) goto L5;
            return true;
        L5:
            if (r2.equalsIgnoreCase("%2e.") == false) goto L7;
            return true;
        L7:
            if (r2.equalsIgnoreCase(".%2e") == false) goto L9;
            return true;
        L9:
            if (r2.equalsIgnoreCase("%2e%2e") == true) goto L17;
            return false;
        L17:
            return true;
        }

        private static int vG(String r3, int r4, int r5) {
            int r0 = 0;
        L3:
            if (r4 >= r5) goto L9;
            char r1 = r3.charAt(r4);
            if (r1 == '\\') goto L8;
            if (r1 != '/') goto L9;
        L8:
            r0 = r0 + 1;
            r4 = r4 + 1;
        L9:
            return r0;
        }

        private void vG() {
            List<String> r0 = this.sUS;
            if (r0.remove(r0.size() - 1).isEmpty() == true) goto L5;
        L8:
            this.sUS.add("");
            return;
        L5:
            if (this.sUS.isEmpty() == true) goto L8;
            List<String> r1 = this.sUS;
            r1.set(r1.size() - 1, "");
        }

        public pvs Jd(String r7) {
            if (r7 == null) goto L4;
            List<String> r8 = yiw.icD(yiw.pvs(r7, " \"'<>#", true, false, true, true));
        L5:
            this.yiw = r8;
            return this;
        L4:
            r8 = null;
            goto L5
        }

        public pvs icD(String r3) {
            if (r3 == null) goto L10;
            String r0 = NB(r3, 0, r3.length());
            if (r0 == null) goto L8;
            this.Jd = r0;
            return this;
        L8:
            throw new IllegalArgumentException("unexpected host: ".concat(r3));
        L10:
            throw new NullPointerException("host == null");
        }

        public yiw icD() {
            if (this.pvs == null) goto L11;
            if (this.Jd == null) goto L9;
            return new yiw(this);
        L9:
            throw new IllegalStateException("host == null");
        L11:
            throw new IllegalStateException("scheme == null");
        }

        int pvs() {
            int r0 = this.NB;
            if (r0 == (-1)) goto L6;
            return r0;
        L6:
            return yiw.pvs(this.pvs);
        }

        EnumC0215pvs pvs(yiw r22, String r23) {
            int r9 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r23, 0, r23.length());
            int r11 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.icD(r23, r9, r23.length());
            if (icD(r23, r9, r11) != (-1)) goto L5;
            if (r22 == null) goto L75;
            this.pvs = r22.pvs;
        L14:
            int r2 = vG(r23, r9, r11);
            char r13 = '?';
            char r14 = '#';
            if (r2 >= 2) goto L25;
            if (r22 == null) goto L25;
            if (r22.pvs.equals(this.pvs) == false) goto L25;
            this.icD = r22.icD();
            this.vG = r22.vG();
            this.Jd = r22.icD;
            this.NB = r22.vG;
            this.sUS.clear();
            this.sUS.addAll(r22.Jd());
            if (r9 != r11) goto L23;
        L24:
            Jd(r22.NB());
        L63:
            int r1 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r23, r9, r11, "?#");
            pvs(r23, r9, r1);
            if (r1 < r11) goto L66;
        L68:
            if (r1 >= r11) goto L73;
            if (r23.charAt(r1) != '#') goto L73;
            this.so = yiw.pvs(r23, 1 + r1, r11, "", true, false, false, false, null);
        L73:
            return EnumC0215pvs.pvs;
        L66:
            if (r23.charAt(r1) != '?') goto L68;
            int r12 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r23, r1, r11, '#');
            this.yiw = yiw.icD(yiw.pvs(r23, r1 + 1, r12, " \"'<>#", true, false, true, true, null));
            r1 = r12;
            goto L68
        L23:
            if (r23.charAt(r9) != '#') goto L63;
        L25:
            int r3 = r9 + r2;
            boolean r16 = false;
            boolean r17 = false;
        L26:
            int r10 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r23, r3, r11, "@/\\?#");
            if (r10 == r11) goto L29;
            byte r4 = r23.charAt(r10);
        L30:
            if (r4 == (-1)) goto L51;
            if (r4 == r14) goto L51;
            if (r4 == 47) goto L51;
            if (r4 == 92) goto L51;
            if (r4 == r13) goto L51;
            if (r4 != 64) goto L26;
            if (r16 == true) goto L49;
            int r7 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r23, r3, r10, ':');
            int r15 = r10;
            String r5 = yiw.pvs(r23, r3, r7, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
            if (r17 == false) goto L45;
            r5 = this.icD + "%40" + r5;
        L45:
            this.icD = r5;
            if (r7 == r15) goto L48;
            this.vG = yiw.pvs(r23, r7 + 1, r15, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
            r16 = true;
        L48:
            r17 = true;
        L50:
            r3 = r15 + 1;
            r13 = '?';
            r14 = '#';
            goto L26
        L49:
            r15 = r10;
            this.vG += "%40" + yiw.pvs(r23, r3, r15, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
        L51:
            int r6 = Jd(r23, r3, r10);
            int r8 = r6 + 1;
            this.Jd = NB(r23, r3, r6);
            if (r8 >= r10) goto L57;
            int r18 = sUS(r23, r8, r10);
            this.NB = r18;
            if (r18 != (-1)) goto L59;
            return EnumC0215pvs.Jd;
        L59:
            if (this.Jd == null) goto L61;
            r9 = r10;
            goto L63
        L61:
            return EnumC0215pvs.NB;
        L57:
            this.NB = yiw.pvs(this.pvs);
            goto L59
        L29:
            r4 = -1;
            goto L30
        L75:
            return EnumC0215pvs.icD;
        L5:
            if (r23.regionMatches(true, r9, "https:", 0, 6) == false) goto L8;
            this.pvs = "https";
            r9 = r9 + 6;
            goto L14
        L8:
            if (r23.regionMatches(true, r9, "http:", 0, 5) == false) goto L11;
            this.pvs = "http";
            r9 = r9 + 5;
            goto L14
        L11:
            return EnumC0215pvs.vG;
        }

        public pvs pvs(String r3) {
            if (r3 == null) goto L13;
            String r0 = "http";
            if (r3.equalsIgnoreCase("http") == false) goto L6;
        L5:
            this.pvs = r0;
            return this;
        L6:
            r0 = "https";
            if (r3.equalsIgnoreCase("https") == true) goto L5;
            throw new IllegalArgumentException("unexpected scheme: ".concat(r3));
        L13:
            throw new NullPointerException("scheme == null");
        }

        public pvs pvs(String r8, String r9) {
            if (r8 == null) goto L13;
            if (this.yiw != null) goto L6;
            this.yiw = new ArrayList();
        L6:
            this.yiw.add(yiw.pvs(r8, " \"'<>#&=", true, false, true, true));
            List<String> r10 = this.yiw;
            if (r9 == null) goto L9;
            String r11 = yiw.pvs(r9, " \"'<>#&=", true, false, true, true);
        L10:
            r10.add(r11);
            return this;
        L9:
            r11 = null;
            goto L10
        L13:
            throw new NullPointerException("encodedName == null");
        }

        public String toString() {
            StringBuilder r0 = new StringBuilder();
            r0.append(this.pvs);
            r0.append("://");
            if (this.icD.isEmpty() == true) goto L5;
        L6:
            r0.append(this.icD);
            if (this.vG.isEmpty() == true) goto L9;
            r0.append(':');
            r0.append(this.vG);
        L9:
            r0.append('@');
        L11:
            if (this.Jd.indexOf(58) == (-1)) goto L13;
            r0.append('[');
            r0.append(this.Jd);
            r0.append(']');
        L14:
            int r1 = pvs();
            if (r1 == yiw.pvs(this.pvs)) goto L17;
            r0.append(':');
            r0.append(r1);
        L17:
            yiw.pvs(r0, this.sUS);
            if (this.yiw == null) goto L21;
            r0.append('?');
            yiw.icD(r0, this.yiw);
        L21:
            if (this.so == null) goto L24;
            r0.append('#');
            r0.append(this.so);
        L24:
            return r0.toString();
        L13:
            r0.append(this.Jd);
            goto L14
        L5:
            if (this.vG.isEmpty() == true) goto L11;
            goto L6
        }

        public pvs vG(String r2) {
            if (r2 == null) goto L6;
            return pvs(r2, true);
        L6:
            throw new NullPointerException("encodedPathSegments == null");
        }
    }

    static {
        Jd = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    }

    yiw(pvs r5) {
        this.pvs = r5.pvs;
        this.NB = pvs(r5.icD, false);
        this.sUS = pvs(r5.vG, false);
        this.icD = r5.Jd;
        this.vG = r5.pvs();
        this.yiw = pvs(r5.sUS, false);
        List<String> r0 = r5.yiw;
        String r2 = null;
        if (r0 == null) goto L5;
        List<String> r1 = pvs(r0, true);
    L6:
        this.so = r1;
        String r3 = r5.so;
        if (r3 == null) goto L9;
        r2 = pvs(r3, false);
    L9:
        this.Mxy = r2;
        this.Wyp = r5.toString();
        return;
    L5:
        r1 = null;
        goto L6
    }

    static List<String> icD(String r5) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 > r5.length()) goto L15;
        int r2 = r5.indexOf(38, r1);
        if (r2 != (-1)) goto L8;
        r2 = r5.length();
    L8:
        int r4 = r5.indexOf(61, r1);
        if (r4 == (-1)) goto L13;
        if (r4 > r2) goto L13;
        r0.add(r5.substring(r1, r4));
        String r3 = r5.substring(r4 + 1, r2);
    L14:
        r0.add(r3);
        r1 = r2 + 1;
    L13:
        r0.add(r5.substring(r1, r2));
        r3 = null;
        goto L14
    L15:
        return r0;
    }

    static void icD(StringBuilder r5, List<String> r6) {
        int r0 = r6.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L11;
        String r2 = r6.get(r1);
        String r3 = r6.get(r1 + 1);
        if (r1 <= 0) goto L7;
        r5.append('&');
    L7:
        r5.append(r2);
        if (r3 == null) goto L10;
        r5.append('=');
        r5.append(r3);
    L10:
        r1 = r1 + 2;
        goto L3
    }

    public static int pvs(String r1) {
        if (r1.equals("http") == false) goto L7;
        return 80;
    L7:
        if (r1.equals("https") == false) goto L10;
        return 443;
    L10:
        return -1;
    }

    static String pvs(String r11, int r12, int r13, String r14, boolean r15, boolean r16, boolean r17, boolean r18, Charset r19) {
        int r2 = r12;
    L3:
        if (r2 >= r13) goto L28;
        int r0 = r11.codePointAt(r2);
        if (r0 < 32) goto L25;
        if (r0 == 127) goto L25;
        if (r0 < 128) goto L12;
        if (r18 == true) goto L25;
    L12:
        if (r14.indexOf(r0) != (-1)) goto L25;
        if (r0 != 37) goto L20;
        if (r15 == false) goto L25;
        if (r16 == false) goto L20;
        if (pvs(r11, r2, r13) == false) goto L25;
    L20:
        if (r0 != 43) goto L23;
        if (r17 == true) goto L25;
    L23:
        r2 = r2 + Character.charCount(r0);
    L25:
        com.bytedance.sdk.component.icD.pvs.icD.pvs r10 = new com.bytedance.sdk.component.icD.pvs.icD.pvs();
        r10.pvs(r11, r12, r2);
        pvs(r10, r11, r2, r13, r14, r15, r16, r17, r18, r19);
        return r10.vG();
    L28:
        return r11.substring(r12, r13);
    }

    static String pvs(String r3, int r4, int r5, boolean r6) {
        int r0 = r4;
    L3:
        if (r0 >= r5) goto L14;
        char r1 = r3.charAt(r0);
        if (r1 == '%') goto L11;
        if (r1 != '+') goto L10;
        if (r6 == true) goto L11;
    L10:
        r0 = r0 + 1;
    L11:
        com.bytedance.sdk.component.icD.pvs.icD.pvs r2 = new com.bytedance.sdk.component.icD.pvs.icD.pvs();
        r2.pvs(r3, r4, r0);
        pvs(r2, r3, r0, r5, r6);
        return r2.vG();
    L14:
        return r3.substring(r4, r5);
    }

    static String pvs(String r9, String r10, boolean r11, boolean r12, boolean r13, boolean r14) {
        return pvs(r9, 0, r9.length(), r10, r11, r12, r13, r14, null);
    }

    static String pvs(String r2, boolean r3) {
        return pvs(r2, 0, r2.length(), r3);
    }

    private List<String> pvs(List<String> r5, boolean r6) {
        int r0 = r5.size();
        ArrayList r1 = new ArrayList(r0);
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L10;
        String r3 = r5.get(r2);
        if (r3 == null) goto L7;
        String r4 = pvs(r3, r6);
    L8:
        r1.add(r4);
        r2 = r2 + 1;
        goto L3
    L7:
        r4 = null;
        goto L8
    L10:
        return Collections.unmodifiableList(r1);
    }

    static void pvs(com.bytedance.sdk.component.icD.pvs.icD.pvs r6, String r7, int r8, int r9, String r10, boolean r11, boolean r12, boolean r13, boolean r14, Charset r15) {
        com.bytedance.sdk.component.icD.pvs.icD.pvs r0 = null;
    L3:
        if (r8 >= r9) goto L49;
        int r1 = r7.codePointAt(r8);
        if (r11 == false) goto L15;
        if (r1 == 9) goto L48;
        if (r1 == 10) goto L48;
        if (r1 == 12) goto L48;
        if (r1 != 13) goto L15;
    L48:
        r8 = r8 + Character.charCount(r1);
    L15:
        if (r1 != 43) goto L22;
        if (r13 == false) goto L22;
        if (r11 == false) goto L19;
        String r2 = "+";
    L20:
        r6.pvs(r2);
        goto L48
    L19:
        r2 = "%2B";
    L22:
        if (r1 >= 32) goto L24;
    L37:
        if (r0 != null) goto L39;
        r0 = new com.bytedance.sdk.component.icD.pvs.icD.pvs();
    L39:
        if (r15 != null) goto L41;
    L44:
        r0.pvs(r1);
    L46:
        if (r0.pvs() == true) goto L48;
        int r3 = r0.icD() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        r6.icD(37);
        char[] r4 = Jd;
        r6.icD(r4[(r3 >> 4) & 15]);
        r6.icD(r4[r3 & 15]);
        goto L46
    L41:
        if (r15.equals(com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs) == true) goto L44;
        r0.pvs(r7, r8, Character.charCount(r1) + r8, r15);
        goto L46
    L24:
        if (r1 == 127) goto L37;
        if (r1 < 128) goto L29;
        if (r14 == true) goto L37;
    L29:
        if (r10.indexOf(r1) != (-1)) goto L37;
        if (r1 != 37) goto L36;
        if (r11 == false) goto L37;
        if (r12 == false) goto L36;
        if (pvs(r7, r8, r9) == false) goto L37;
    L36:
        r6.pvs(r1);
        goto L48
    }

    static void pvs(com.bytedance.sdk.component.icD.pvs.icD.pvs r5, String r6, int r7, int r8, boolean r9) {
    L2:
        if (r7 >= r8) goto L17;
        int r0 = r6.codePointAt(r7);
        if (r0 != 37) goto L12;
        int r1 = r7 + 2;
        if (r1 >= r8) goto L12;
        int r2 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r6.charAt(r7 + 1));
        int r3 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r6.charAt(r1));
        if (r2 == (-1)) goto L15;
        if (r3 == (-1)) goto L15;
        r5.icD((r2 << 4) + r3);
        r7 = r1;
    L16:
        r7 = r7 + Character.charCount(r0);
    L15:
        r5.pvs(r0);
    L12:
        if (r0 != 43) goto L15;
        if (r9 == false) goto L15;
        r5.icD(32);
        goto L16
    }

    static void pvs(StringBuilder r3, List<String> r4) {
        int r0 = r4.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        r3.append('/');
        r3.append(r4.get(r1));
        r1 = r1 + 1;
        goto L3
    }

    static boolean pvs(String r2, int r3, int r4) {
        int r0 = r3 + 2;
        if (r0 < r4) goto L5;
        return false;
    L5:
        if (r2.charAt(r3) == '%') goto L7;
        return false;
    L7:
        if (com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r2.charAt(r3 + 1)) != (-1)) goto L9;
        return false;
    L9:
        if (com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r2.charAt(r0)) == (-1)) goto L15;
        return true;
    L15:
        return false;
    }

    public static yiw vG(String r3) {
        pvs r0 = new pvs();
        if (r0.pvs(null, r3) == pvs.EnumC0215pvs.pvs) goto L5;
        return null;
    L5:
        return r0.icD();
    }

    public List<String> Jd() {
        int r0 = this.Wyp.indexOf(47, this.pvs.length() + 3);
        String r1 = this.Wyp;
        int r2 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r1, r0, r1.length(), "?#");
        ArrayList r3 = new ArrayList();
    L3:
        if (r0 >= r2) goto L5;
        int r4 = r0 + 1;
        int r5 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(this.Wyp, r4, r2, '/');
        r3.add(this.Wyp.substring(r4, r5));
        r0 = r5;
        goto L3
    L5:
        return r3;
    }

    public String NB() {
        if (this.so != null) goto L6;
        return null;
    L6:
        int r0 = this.Wyp.indexOf(63) + 1;
        String r1 = this.Wyp;
        int r2 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r1, r0, r1.length(), '#');
        return this.Wyp.substring(r0, r2);
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof yiw) == true) goto L5;
        return false;
    L5:
        if (((yiw) r2).Wyp.equals(this.Wyp) == false) goto L10;
        return true;
    L10:
        return false;
    }

    public int hashCode() {
        return this.Wyp.hashCode();
    }

    public String icD() {
        if (this.NB.isEmpty() == false) goto L6;
        return "";
    L6:
        int r0 = this.pvs.length() + 3;
        String r1 = this.Wyp;
        int r2 = com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs(r1, r0, r1.length(), ":@");
        return this.Wyp.substring(r0, r2);
    }

    public URL pvs() {
        return new URL(this.Wyp);
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public String toString() {
        return this.Wyp;
    }

    public String vG() {
        if (this.sUS.isEmpty() == false) goto L6;
        return "";
    L6:
        int r0 = this.Wyp.indexOf(58, this.pvs.length() + 3) + 1;
        int r1 = this.Wyp.indexOf(64);
        return this.Wyp.substring(r0, r1);
    }
}
