package org.jsoup.nodes;

import java.io.IOException;
import java.nio.charset.CharsetEncoder;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes12.dex */
public class Entities {
    private static final char[] a = null;
    private static final HashMap<String, String> b = null;
    private static final Document.OutputSettings c = null;

    static final enum CoreCharset extends Enum<CoreCharset> {
        private static final /* synthetic */ CoreCharset[] $VALUES = null;
        public static final CoreCharset ascii = null;
        public static final CoreCharset fallback = null;
        public static final CoreCharset utf = null;

        static {
            CoreCharset r0 = new CoreCharset("ascii", 0);
            ascii = r0;
            CoreCharset r1 = new CoreCharset("utf", 1);
            utf = r1;
            CoreCharset r3 = new CoreCharset("fallback", 2);
            fallback = r3;
            $VALUES = new CoreCharset[]{r0, r1, r3};
        }

        private CoreCharset(String r1, int r2) {
            super(r1, r2);
        }

        static CoreCharset byName(String r1) {
            if (r1.equals("US-ASCII") == false) goto L7;
            return ascii;
        L7:
            if (r1.startsWith("UTF-") == false) goto L11;
            return utf;
        L11:
            return fallback;
        }

        public static CoreCharset valueOf(String r1) {
            return (CoreCharset) Enum.valueOf(CoreCharset.class, r1);
        }

        public static CoreCharset[] values() {
            return (CoreCharset[]) $VALUES.clone();
        }
    }

    public static final enum EscapeMode extends Enum<EscapeMode> {
        private static final /* synthetic */ EscapeMode[] $VALUES = null;
        public static final EscapeMode base = null;
        public static final EscapeMode extended = null;
        public static final EscapeMode xhtml = null;
        private int[] codeKeys;
        private int[] codeVals;
        private String[] nameKeys;
        private String[] nameVals;

        static {
            EscapeMode r0 = new EscapeMode("xhtml", 0, g.a, 4);
            xhtml = r0;
            EscapeMode r1 = new EscapeMode("base", 1, g.b, 106);
            base = r1;
            EscapeMode r2 = new EscapeMode("extended", 2, g.c, 2125);
            extended = r2;
            $VALUES = new EscapeMode[]{r0, r1, r2};
        }

        private EscapeMode(String r1, int r2, String r3, int r4) {
            super(r1, r2);
            Entities.a(this, r3, r4);
        }

        static /* synthetic */ String[] access$100(EscapeMode r0) {
            return r0.nameKeys;
        }

        static /* synthetic */ String[] access$102(EscapeMode r0, String[] r1) {
            r0.nameKeys = r1;
            return r1;
        }

        static /* synthetic */ int[] access$200(EscapeMode r0) {
            return r0.codeVals;
        }

        static /* synthetic */ int[] access$202(EscapeMode r0, int[] r1) {
            r0.codeVals = r1;
            return r1;
        }

        static /* synthetic */ int[] access$300(EscapeMode r0) {
            return r0.codeKeys;
        }

        static /* synthetic */ int[] access$302(EscapeMode r0, int[] r1) {
            r0.codeKeys = r1;
            return r1;
        }

        static /* synthetic */ String[] access$400(EscapeMode r0) {
            return r0.nameVals;
        }

        static /* synthetic */ String[] access$402(EscapeMode r0, String[] r1) {
            r0.nameVals = r1;
            return r1;
        }

        private int size() {
            return this.nameKeys.length;
        }

        public static EscapeMode valueOf(String r1) {
            return (EscapeMode) Enum.valueOf(EscapeMode.class, r1);
        }

        public static EscapeMode[] values() {
            return (EscapeMode[]) $VALUES.clone();
        }

        int codepointForName(String r2) {
            int r3 = Arrays.binarySearch(this.nameKeys, r2);
            if (r3 >= 0) goto L7;
            return -1;
        L7:
            return this.codeVals[r3];
        }

        String nameForCodepoint(int r5) {
            int r0 = Arrays.binarySearch(this.codeKeys, r5);
            if (r0 < 0) goto L11;
            String[] r1 = this.nameVals;
            if (r0 >= (r1.length - 1)) goto L10;
            int r3 = r0 + 1;
            if (this.codeKeys[r3] != r5) goto L10;
            return r1[r3];
        L10:
            return r1[r0];
        L11:
            return "";
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[CoreCharset.values().length];
            a = r0;
            r0[CoreCharset.ascii.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[CoreCharset.utf.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    static {
        a = new char[]{',', ';'};
        b = new HashMap();
        c = new Document.OutputSettings();
    }

    static /* synthetic */ void a(EscapeMode r0, String r1, int r2) {
        h(r0, r1, r2);
    }

    private static void b(Appendable r2, EscapeMode r3, int r4) throws IOException {
        String r5 = r3.nameForCodepoint(r4);
        if ("".equals(r5) == true) goto L5;
        Appendable r6 = r2.append('&');
    L6:
        r6.append(r5).append(';');
        return;
    L5:
        r6 = r2.append("&#x");
        r5 = Integer.toHexString(r4);
        goto L6
    }

    private static boolean c(CoreCharset r2, char r3, CharsetEncoder r4) {
        int r5 = a.a[r2.ordinal()];
        if (r5 == 1) goto L10;
        if (r5 != 2) goto L7;
        return true;
    L7:
        return r4.canEncode(r3);
    L10:
        if (r3 < 128) goto L14;
        return false;
    L14:
        return true;
    }

    public static int d(String r3, int[] r4) {
        String r0 = b.get(r3);
        if (r0 == null) goto L6;
        r4[0] = r0.codePointAt(0);
        r4[1] = r0.codePointAt(1);
        return 2;
    L6:
        int r5 = EscapeMode.extended.codepointForName(r3);
        if (r5 == (-1)) goto L10;
        r4[0] = r5;
        return 1;
    L10:
        return 0;
    }

    static void e(Appendable r10, String r11, Document.OutputSettings r12, boolean r13, boolean r14, boolean r15) throws IOException {
        EscapeMode r0 = r12.g();
        CharsetEncoder r1 = r12.f();
        CoreCharset r16 = r12.d;
        int r2 = r11.length();
        int r4 = 0;
        boolean r5 = false;
        boolean r6 = false;
    L3:
        if (r4 >= r2) goto L49;
        int r7 = r11.codePointAt(r4);
        if (r14 == false) goto L15;
        if (org.jsoup.internal.b.i(r7) == false) goto L13;
        if (r15 == false) goto L10;
        if (r5 == true) goto L10;
    L48:
        r4 = r4 + Character.charCount(r7);
    L10:
        if (r6 == true) goto L48;
        r10.append(' ');
        r6 = true;
        goto L48
    L13:
        r5 = true;
        r6 = false;
    L15:
        if (r7 >= 65536) goto L45;
        char r8 = (char) r7;
        if (r8 != '\"') goto L19;
        if (r13 == false) goto L44;
        String r9 = "&quot;";
    L41:
        r10.append(r9);
    L44:
        r10.append(r8);
        goto L48
    L19:
        if (r8 != '&') goto L21;
        r9 = "&amp;";
        goto L41
    L21:
        if (r8 != '<') goto L23;
        if (r13 == true) goto L38;
    L39:
        r9 = "&lt;";
        goto L41
    L38:
        if (r0 != EscapeMode.xhtml) goto L44;
    L23:
        if (r8 != '>') goto L25;
        if (r13 == true) goto L44;
        r9 = "&gt;";
        goto L41
    L25:
        if (r8 == 160) goto L31;
        if (c(r16, r8, r1) == true) goto L44;
    L29:
        b(r10, r0, r7);
        goto L48
    L31:
        if (r0 == EscapeMode.xhtml) goto L33;
        r9 = "&nbsp;";
        goto L41
    L33:
        r9 = "&#xa0;";
        goto L41
    L45:
        r9 = new String(Character.toChars(r7));
        if (r1.canEncode(r9) == false) goto L29;
    }

    public static boolean f(String r1) {
        if (EscapeMode.base.codepointForName(r1) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean g(String r1) {
        if (EscapeMode.extended.codepointForName(r1) == (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    private static void h(EscapeMode r10, String r11, int r12) {
        EscapeMode.access$102(r10, new String[r12]);
        EscapeMode.access$202(r10, new int[r12]);
        EscapeMode.access$302(r10, new int[r12]);
        EscapeMode.access$402(r10, new String[r12]);
        org.jsoup.parser.a r0 = new org.jsoup.parser.a(r11);
        boolean r13 = false;
        int r1 = 0;
    L4:
        if (r0.t() == true) goto L13;
        String r2 = r0.m('=');
        r0.a();
        int r4 = Integer.parseInt(r0.o(a), 36);
        char r6 = r0.s();
        r0.a();
        if (r6 != ',') goto L8;
        int r7 = Integer.parseInt(r0.m(';'), 36);
        r0.a();
    L9:
        int r5 = Integer.parseInt(r0.m('&'), 36);
        r0.a();
        EscapeMode.access$100(r10)[r1] = r2;
        EscapeMode.access$200(r10)[r1] = r4;
        EscapeMode.access$300(r10)[r5] = r4;
        EscapeMode.access$400(r10)[r5] = r2;
        if (r7 == (-1)) goto L12;
        b.put(r2, new String(new int[]{r4, r7}, 0, 2));
    L12:
        r1 = r1 + 1;
        goto L4
    L8:
        r7 = -1;
        goto L9
    L13:
        if (r1 != r12) goto L15;
        r13 = true;
    L15:
        org.jsoup.helper.a.d(r13, "Unexpected count of entities loaded");
    }
}
