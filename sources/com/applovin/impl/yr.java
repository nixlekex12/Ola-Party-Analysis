package com.applovin.impl;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public abstract class yr {
    public static final Pattern a = null;
    private static final Pattern b = null;
    private static final Map c = null;
    private static final Map d = null;

    static /* synthetic */ class a {
    }

    private static class b {
        private static final Comparator c = null;
        private final c a;
        private final int b;

        static {
            c = new gb0();
        }

        private b(c r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        /* synthetic */ b(c r1, int r2, a r3) {
            this(r1, r2);
        }

        private static /* synthetic */ int a(b r0, b r1) {
            return Integer.compare(r0.a.b, r1.a.b);
        }

        static /* synthetic */ c a(b r0) {
            return r0.a;
        }

        static /* synthetic */ Comparator a() {
            return c;
        }

        static /* synthetic */ int b(b r0) {
            return r0.b;
        }

        public static /* synthetic */ int b(b r0, b r1) {
            return a(r0, r1);
        }
    }

    private static final class c {
        public final String a;
        public final int b;
        public final String c;
        public final Set d;

        private c(String r1, int r2, String r3, Set r4) {
            this.b = r2;
            this.a = r1;
            this.c = r3;
            this.d = r4;
        }

        public static c a() {
            return new c("", 0, "", Collections.emptySet());
        }

        public static c a(String r5, int r6) {
            String r7 = r5.trim();
            int r1 = 1;
            a1.a(!r7.isEmpty());
            int r0 = r7.indexOf(" ");
            if (r0 != (-1)) goto L5;
            String r2 = "";
        L6:
            String[] r8 = yp.a(r7, "\\.");
            String r3 = r8[0];
            HashSet r4 = new HashSet();
        L8:
            if (r1 >= r8.length) goto L11;
            r4.add(r8[r1]);
            r1 = r1 + 1;
            goto L8
        L11:
            return new c(r3, r6, r2, r4);
        L5:
            String r9 = r7.substring(r0).trim();
            r7 = r7.substring(0, r0);
            r2 = r9;
            goto L6
        }
    }

    private static final class d implements Comparable {
        public final int a;
        public final wr b;

        public d(int r1, wr r2) {
            this.a = r1;
            this.b = r2;
        }

        public int a(d r2) {
            return Integer.compare(this.a, r2.a);
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object r1) {
            return a((d) r1);
        }
    }

    private static final class e {
        public long a;
        public long b;
        public CharSequence c;
        public int d;
        public float e;
        public int f;
        public int g;
        public float h;
        public int i;
        public float j;
        public int k;

        public e() {
            this.a = 0;
            this.b = 0;
            this.d = 2;
            this.e = -3.4028235E38f;
            this.f = 1;
            this.g = 0;
            this.h = -3.4028235E38f;
            this.i = Integer.MIN_VALUE;
            this.j = 1.0f;
            this.k = Integer.MIN_VALUE;
        }

        private static float a(float r4, int r5) {
            if (r4 == (-3.4028235E38f)) goto L10;
            if (r5 != 0) goto L10;
            if (r4 >= 0.0f) goto L8;
        L9:
            return 1.0f;
        L8:
            if (r4 > 1.0f) goto L9;
        L10:
            if (r4 == (-3.4028235E38f)) goto L12;
            return r4;
        L12:
            if (r5 != 0) goto L14;
            return 1.0f;
        L14:
            return -3.4028235E38f;
        }

        private static float a(int r2, float r3) {
            if (r2 == 0) goto L18;
            if (r2 == 1) goto L12;
            if (r2 != 2) goto L10;
            return r3;
        L10:
            throw new IllegalStateException(String.valueOf(r2));
        L12:
            if (r3 > 0.5f) goto L16;
            return r3 * 2.0f;
        L16:
            return (1.0f - r3) * 2.0f;
        L18:
            return 1.0f - r3;
        }

        private static Layout.Alignment a(int r2) {
            if (r2 == 1) goto L19;
            if (r2 == 2) goto L17;
            if (r2 == 3) goto L15;
            if (r2 == 4) goto L19;
            if (r2 == 5) goto L15;
            kc.d("WebvttCueParser", "Unknown textAlignment: " + r2);
            return null;
        L15:
            return Layout.Alignment.ALIGN_OPPOSITE;
        L17:
            return Layout.Alignment.ALIGN_CENTER;
        L19:
            return Layout.Alignment.ALIGN_NORMAL;
        }

        private static float b(int r1) {
            if (r1 != 4) goto L5;
            return 0.0f;
        L5:
            if (r1 == 5) goto L8;
            return 0.5f;
        L8:
            return 1.0f;
        }

        private static int c(int r2) {
            if (r2 != 1) goto L5;
            return 0;
        L5:
            if (r2 != 3) goto L7;
            return 2;
        L7:
            if (r2 != 4) goto L9;
            return 0;
        L9:
            if (r2 == 5) goto L15;
            return 1;
        L15:
            return 2;
        }

        public xr a() {
            return new xr(b().a(), this.a, this.b);
        }

        public z4.b b() {
            float r0 = this.h;
            if (r0 != (-3.4028235E38f)) goto L6;
            r0 = b(this.d);
        L6:
            int r1 = this.i;
            if (r1 != Integer.MIN_VALUE) goto L10;
            r1 = c(this.d);
        L10:
            z4.b r2 = new z4.b().b(a(this.d)).a(a(this.e, this.f), this.f).a(this.g).b(r0).b(r1).d(Math.min(this.j, a(r1, r0))).c(this.k);
            CharSequence r3 = this.c;
            if (r3 == null) goto L13;
            r2.a(r3);
        L13:
            return r2;
        }
    }

    static {
        a = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
        b = Pattern.compile("(\\S+?):(\\S+)");
        HashMap r0 = new HashMap();
        r0.put("white", Integer.valueOf(Color.rgb(255, 255, 255)));
        r0.put("lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        r0.put("cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        r0.put("red", Integer.valueOf(Color.rgb(255, 0, 0)));
        r0.put("yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        r0.put("magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        r0.put("blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        r0.put("black", Integer.valueOf(Color.rgb(0, 0, 0)));
        c = Collections.unmodifiableMap(r0);
        HashMap r1 = new HashMap();
        r1.put("bg_white", Integer.valueOf(Color.rgb(255, 255, 255)));
        r1.put("bg_lime", Integer.valueOf(Color.rgb(0, 255, 0)));
        r1.put("bg_cyan", Integer.valueOf(Color.rgb(0, 255, 255)));
        r1.put("bg_red", Integer.valueOf(Color.rgb(255, 0, 0)));
        r1.put("bg_yellow", Integer.valueOf(Color.rgb(255, 255, 0)));
        r1.put("bg_magenta", Integer.valueOf(Color.rgb(255, 0, 255)));
        r1.put("bg_blue", Integer.valueOf(Color.rgb(0, 0, 255)));
        r1.put("bg_black", Integer.valueOf(Color.rgb(0, 0, 0)));
        d = Collections.unmodifiableMap(r1);
    }

    private static int a(int r1, int r2, int r3) {
        if (r1 == (-1)) goto L5;
        return r1;
    L5:
        if (r2 == (-1)) goto L7;
        return r2;
    L7:
        if (r3 == (-1)) goto L10;
        return r3;
    L10:
        throw new IllegalArgumentException();
    }

    private static int a(String r1, int r2) {
        int r3 = r1.indexOf(62, r2);
        if (r3 != (-1)) goto L6;
        return r1.length();
    L6:
        return r3 + 1;
    }

    static SpannedString a(String r11, String r12, List r13) {
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        ArrayDeque r1 = new ArrayDeque();
        ArrayList r2 = new ArrayList();
        int r4 = 0;
    L4:
        if (r4 >= r12.length()) goto L59;
        char r5 = r12.charAt(r4);
        if (r5 != '&') goto L8;
        r4 = r4 + 1;
        int r6 = r12.indexOf(59, r4);
        int r7 = r12.indexOf(32, r4);
        if (r6 != (-1)) goto L49;
        r6 = r7;
    L52:
        if (r6 != (-1)) goto L53;
        r0.append(r5);
        goto L4
    L53:
        a(r12.substring(r4, r6), r0);
        if (r6 != r7) goto L56;
        r0.append(" ");
    L56:
        r4 = r6 + 1;
        goto L4
    L49:
        if (r7 == (-1)) goto L52;
        r6 = Math.min(r6, r7);
        goto L52
    L8:
        if (r5 != '<') goto L9;
        int r8 = r4 + 1;
        if (r8 < r12.length()) goto L13;
    L12:
        r4 = r8;
        goto L4
    L13:
        int r9 = 1;
        if (r12.charAt(r8) != '/') goto L16;
        boolean r10 = true;
    L17:
        r8 = a(r12, r8);
        int r14 = r8 - 2;
        if (r12.charAt(r14) != '/') goto L20;
        boolean r15 = true;
    L21:
        if (r10 == false) goto L23;
        r9 = 2;
    L23:
        int r16 = r4 + r9;
        if (r15 == true) goto L27;
        r14 = r8 - 1;
    L27:
        String r17 = r12.substring(r16, r14);
        if (r17.trim().isEmpty() == true) goto L12;
        String r18 = a(r17);
        if (b(r18) == false) goto L12;
        if (r10 == true) goto L35;
        if (r15 == true) goto L12;
        r1.push(c.a(r17, r0.length()));
    L35:
        if (r1.isEmpty() == true) goto L12;
        c r19 = (c) r1.pop();
        a(r11, r19, r2, r0, r13);
        if (r1.isEmpty() == true) goto L40;
        r2.add(new b(r19, r0.length(), null));
    L42:
        if (r19.a.equals(r18) == false) goto L35;
    L40:
        r2.clear();
        goto L42
    L20:
        r15 = false;
        goto L21
    L16:
        r10 = false;
        goto L17
    L9:
        r0.append(r5);
        r4 = r4 + 1;
    L59:
        if (r1.isEmpty() == true) goto L61;
        a(r11, (c) r1.pop(), r2, r0, r13);
        goto L59
    L61:
        a(r11, c.a(), Collections.emptyList(), r0, r13);
        return SpannedString.valueOf(r0);
    }

    public static xr a(yg r5, List r6) {
        String r0 = r5.l();
        if (r0 != null) goto L5;
        return null;
    L5:
        Pattern r2 = a;
        Matcher r3 = r2.matcher(r0);
        if (r3.matches() == true) goto L8;
        String r4 = r5.l();
        if (r4 != null) goto L12;
        return null;
    L12:
        Matcher r7 = r2.matcher(r4);
        if (r7.matches() == true) goto L15;
        return null;
    L15:
        return a(r0.trim(), r7, r5, r6);
    L8:
        return a(null, r3, r5, r6);
    }

    private static xr a(String r3, Matcher r4, yg r5, List r6) {
        e r0 = new e();
        r0.a = as.b((String) a1.a(r4.group(1)));     // Catch: NumberFormatException -> L13
        r0.b = as.b((String) a1.a(r4.group(2)));     // Catch: NumberFormatException -> L13
        a((String) a1.a(r4.group(3)), r0);
        StringBuilder r7 = new StringBuilder();
    L5:
        String r1 = r5.l();
        if (TextUtils.isEmpty(r1) == true) goto L11;
        if (r7.length() <= 0) goto L10;
        r7.append("\n");
    L10:
        r7.append(r1.trim());
        goto L5
    L11:
        r0.c = a(r3, r7.toString(), r6);
        return r0.a();
    L13:
        kc.d("WebvttCueParser", "Skipping cue with bad header: " + r4.group());
        return null;
    }

    static z4 a(CharSequence r1) {
        e r0 = new e();
        r0.c = r1;
        return r0.b().a();
    }

    private static String a(String r1) {
        String r2 = r1.trim();
        a1.a(!r2.isEmpty());
        return yp.b(r2, "[ \\.]")[0];
    }

    private static List a(List r6, String r7, c r8) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r6.size()) goto L9;
        wr r2 = (wr) r6.get(r1);
        int r3 = r2.a(r7, r8.a, r8.d, r8.c);
        if (r3 <= 0) goto L8;
        r0.add(new d(r3, r2));
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        Collections.sort(r0);
        return r0;
    }

    private static void a(SpannableStringBuilder r4, wr r5, int r6, int r7) {
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.h() == (-1)) goto L8;
        mk.a(r4, new StyleSpan(r5.h()), r6, r7, 33);
    L8:
        if (r5.k() == false) goto L11;
        r4.setSpan(new StrikethroughSpan(), r6, r7, 33);
    L11:
        if (r5.l() == false) goto L14;
        r4.setSpan(new UnderlineSpan(), r6, r7, 33);
    L14:
        if (r5.j() == false) goto L17;
        mk.a(r4, new ForegroundColorSpan(r5.c()), r6, r7, 33);
    L17:
        if (r5.i() == false) goto L20;
        mk.a(r4, new BackgroundColorSpan(r5.a()), r6, r7, 33);
    L20:
        if (r5.d() == null) goto L22;
        mk.a(r4, new TypefaceSpan(r5.d()), r6, r7, 33);
    L22:
        int r0 = r5.f();
        if (r0 != 1) goto L25;
        Object r1 = new AbsoluteSizeSpan((int) r5.e(), true);
    L32:
        mk.a(r4, r1, r6, r7, 33);
    L34:
        if (r5.b() == false) goto L37;
        r4.setSpan(new la(), r6, r7, 33);
        return;
    L37:
        return;
    L25:
        if (r0 != 2) goto L27;
        r1 = new RelativeSizeSpan(r5.e());
        goto L32
    L27:
        if (r0 != 3) goto L34;
        r1 = new RelativeSizeSpan(r5.e() / 100.0f);
        goto L32
    }

    private static void a(SpannableStringBuilder r8, String r9, c r10, List r11, List r12) {
        int r0 = b(r12, r9, r10);
        ArrayList r1 = new ArrayList(r11.size());
        r1.addAll(r11);
        Collections.sort(r1, b.a());
        int r13 = r10.b;
        int r14 = 0;
        int r2 = 0;
    L4:
        if (r14 >= r1.size()) goto L10;
        if ("rt".equals(b.a((b) r1.get(r14)).a) == false) goto L9;
        b r3 = (b) r1.get(r14);
        int r4 = a(b(r12, r9, b.a(r3)), r0, 1);
        int r5 = b.a(r3).b - r2;
        int r6 = b.b(r3) - r2;
        CharSequence r7 = r8.subSequence(r5, r6);
        r8.delete(r5, r6);
        r8.setSpan(new ui(r7.toString(), r4), r13, r5, 33);
        r2 = r2 + r7.length();
        r13 = r5;
    L9:
        r14 = r14 + 1;
        goto L4
    }

    private static void a(SpannableStringBuilder r4, Set r5, int r6, int r7) {
        Iterator r8 = r5.iterator();
    L4:
        if (r8.hasNext() == false) goto L12;
        String r0 = (String) r8.next();
        Map r1 = c;
        if (r1.containsKey(r0) == true) goto L7;
        Map r2 = d;
        if (r2.containsKey(r0) == false) goto L4;
        Object r3 = new BackgroundColorSpan(((Integer) r2.get(r0)).intValue());
    L8:
        r4.setSpan(r3, r6, r7, 33);
        goto L4
    L7:
        r3 = new ForegroundColorSpan(((Integer) r1.get(r0)).intValue());
        goto L8
    }

    private static void a(String r2, SpannableStringBuilder r3) {
        r2.hashCode();
        byte r1 = -1;
        switch(r2.hashCode()) {
            case 3309: goto L18;
            case 3464: goto L14;
            case 96708: goto L10;
            case 3374865: goto L6;
            default: goto L21;
        };
    L21:
        switch(r1) {
            case 0: goto L26;
            case 1: goto L25;
            case 2: goto L24;
            case 3: goto L23;
            default: goto L22;
        };
    L22:
        kc.d("WebvttCueParser", "ignoring unsupported entity: '&" + r2 + ";'");
        return;
    L23:
        char r4 = ' ';
    L27:
        r3.append(r4);
        return;
    L24:
        r4 = '&';
        goto L27
    L25:
        r4 = '<';
        goto L27
    L26:
        r4 = '>';
        goto L27
    L6:
        if (r2.equals("nbsp") == false) goto L21;
        r1 = 3;
        goto L21
    L10:
        if (r2.equals("amp") == false) goto L21;
        r1 = 2;
        goto L21
    L14:
        if (r2.equals("lt") == false) goto L21;
        r1 = 1;
        goto L21
    L18:
        if (r2.equals("gt") == false) goto L21;
        r1 = 0;
        goto L21
    }

    private static void a(String r8, c r9, List r10, SpannableStringBuilder r11, List r12) {
        int r0 = r9.b;
        int r1 = r11.length();
        String r2 = r9.a;
        r2.hashCode();
        int r5 = 0;
        byte r7 = -1;
        switch(r2.hashCode()) {
            case 0: goto L34;
            case 98: goto L30;
            case 99: goto L26;
            case 105: goto L22;
            case 117: goto L18;
            case 118: goto L14;
            case 3314158: goto L10;
            case 3511770: goto L6;
            default: goto L38;
        };
    L6:
        if (r2.equals("ruby") == false) goto L38;
        r7 = 7;
        goto L38
    L10:
        if (r2.equals("lang") == false) goto L38;
        r7 = 6;
        goto L38
    L14:
        if (r2.equals("v") == false) goto L38;
        r7 = 5;
        goto L38
    L18:
        if (r2.equals("u") == false) goto L38;
        r7 = 4;
        goto L38
    L22:
        if (r2.equals("i") == false) goto L38;
        r7 = 3;
        goto L38
    L26:
        if (r2.equals("c") == false) goto L38;
        r7 = 2;
        goto L38
    L30:
        if (r2.equals("b") == false) goto L38;
        r7 = 1;
        goto L38
    L34:
        if (r2.equals("") == false) goto L38;
        r7 = 0;
    L38:
        switch(r7) {
            case 0: goto L46;
            case 1: goto L44;
            case 2: goto L43;
            case 3: goto L42;
            case 4: goto L41;
            case 5: goto L46;
            case 6: goto L46;
            case 7: goto L40;
            default: goto L39;
        };
    L39:
        return;
    L40:
        a(r11, r8, r9, r10, r12);
        goto L46
    L41:
        Object r13 = new UnderlineSpan();
    L45:
        r11.setSpan(r13, r0, r1, 33);
        goto L46
    L42:
        r13 = new StyleSpan(2);
        goto L45
    L43:
        a(r11, r9.d, r0, r1);
        goto L46
    L44:
        r13 = new StyleSpan(1);
    L46:
        List r14 = a(r12, r8, r9);
    L48:
        if (r5 >= r14.size()) goto L50;
        a(r11, ((d) r14.get(r5)).b, r0, r1);
        r5 = r5 + 1;
        goto L48
    }

    private static void a(String r5, e r6) {
        Matcher r7 = b.matcher(r5);
    L4:
        if (r7.find() == false) goto L24;
        String r1 = (String) a1.a(r7.group(1));
        String r2 = (String) a1.a(r7.group(2));
        if ("line".equals(r1) == true) goto L8;
        if ("align".equals(r1) == true) goto L11;
        if ("position".equals(r1) == true) goto L14;
        if ("size".equals(r1) == true) goto L17;
        if ("vertical".equals(r1) == true) goto L20;
        kc.d("WebvttCueParser", "Unknown cue setting " + r1 + ":" + r2);     // Catch: NumberFormatException -> L23
        goto L4
    L20:
        r6.k = g(r2);     // Catch: NumberFormatException -> L23
        goto L4
    L17:
        r6.j = as.a(r2);     // Catch: NumberFormatException -> L23
        goto L4
    L14:
        c(r2, r6);     // Catch: NumberFormatException -> L23
        goto L4
    L11:
        r6.d = f(r2);     // Catch: NumberFormatException -> L23
        goto L4
    L8:
        b(r2, r6);     // Catch: NumberFormatException -> L23
    L23:
        kc.d("WebvttCueParser", "Skipping bad cue setting: " + r7.group());
        goto L4
    }

    private static int b(List r2, String r3, c r4) {
        List r5 = a(r2, r3, r4);
        int r6 = 0;
    L4:
        if (r6 >= r5.size()) goto L10;
        wr r7 = ((d) r5.get(r6)).b;
        if (r7.g() != (-1)) goto L8;
        r6 = r6 + 1;
        goto L4
    L8:
        return r7.g();
    L10:
        return -1;
    }

    private static void b(String r3, e r4) {
        int r0 = r3.indexOf(44);
        if (r0 == (-1)) goto L6;
        r4.g = d(r3.substring(r0 + 1));
        r3 = r3.substring(0, r0);
    L6:
        if (r3.endsWith("%") == false) goto L8;
        r4.e = as.a(r3);
        r4.f = 0;
        return;
    L8:
        r4.e = Integer.parseInt(r3);
        r4.f = 1;
    }

    private static boolean b(String r4) {
        r4.hashCode();
        byte r3 = -1;
        switch(r4.hashCode()) {
            case 98: goto L34;
            case 99: goto L30;
            case 105: goto L26;
            case 117: goto L22;
            case 118: goto L18;
            case 3650: goto L14;
            case 3314158: goto L10;
            case 3511770: goto L6;
            default: goto L37;
        };
    L37:
        switch(r3) {
            case 0: goto L39;
            case 1: goto L39;
            case 2: goto L39;
            case 3: goto L39;
            case 4: goto L39;
            case 5: goto L39;
            case 6: goto L39;
            case 7: goto L39;
            default: goto L38;
        };
    L38:
        return false;
    L39:
        return true;
    L6:
        if (r4.equals("ruby") == false) goto L37;
        r3 = 7;
        goto L37
    L10:
        if (r4.equals("lang") == false) goto L37;
        r3 = 6;
        goto L37
    L14:
        if (r4.equals("rt") == false) goto L37;
        r3 = 5;
        goto L37
    L18:
        if (r4.equals("v") == false) goto L37;
        r3 = 4;
        goto L37
    L22:
        if (r4.equals("u") == false) goto L37;
        r3 = 3;
        goto L37
    L26:
        if (r4.equals("i") == false) goto L37;
        r3 = 2;
        goto L37
    L30:
        if (r4.equals("c") == false) goto L37;
        r3 = 1;
        goto L37
    L34:
        if (r4.equals("b") == false) goto L37;
        r3 = 0;
        goto L37
    }

    static z4.b c(String r1) {
        e r0 = new e();
        a(r1, r0);
        return r0.b();
    }

    private static void c(String r2, e r3) {
        int r0 = r2.indexOf(44);
        if (r0 == (-1)) goto L5;
        r3.i = e(r2.substring(r0 + 1));
        r2 = r2.substring(0, r0);
    L5:
        r3.h = as.a(r2);
    }

    private static int d(String r5) {
        r5.hashCode();
        byte r4 = -1;
        switch(r5.hashCode()) {
            case -1364013995: goto L18;
            case -1074341483: goto L14;
            case 100571: goto L10;
            case 109757538: goto L6;
            default: goto L21;
        };
    L21:
        switch(r4) {
            case 0: goto L26;
            case 1: goto L26;
            case 2: goto L25;
            case 3: goto L24;
            default: goto L22;
        };
    L22:
        kc.d("WebvttCueParser", "Invalid anchor value: " + r5);
        return Integer.MIN_VALUE;
    L24:
        return 0;
    L25:
        return 2;
    L26:
        return 1;
    L6:
        if (r5.equals("start") == false) goto L21;
        r4 = 3;
        goto L21
    L10:
        if (r5.equals("end") == false) goto L21;
        r4 = 2;
        goto L21
    L14:
        if (r5.equals("middle") == false) goto L21;
        r4 = 1;
        goto L21
    L18:
        if (r5.equals("center") == false) goto L21;
        r4 = 0;
        goto L21
    }

    private static int e(String r5) {
        r5.hashCode();
        byte r4 = -1;
        switch(r5.hashCode()) {
            case -1842484672: goto L26;
            case -1364013995: goto L22;
            case -1276788989: goto L18;
            case -1074341483: goto L14;
            case 100571: goto L10;
            case 109757538: goto L6;
            default: goto L29;
        };
    L29:
        switch(r4) {
            case 0: goto L34;
            case 1: goto L33;
            case 2: goto L32;
            case 3: goto L33;
            case 4: goto L32;
            case 5: goto L34;
            default: goto L30;
        };
    L30:
        kc.d("WebvttCueParser", "Invalid anchor value: " + r5);
        return Integer.MIN_VALUE;
    L32:
        return 2;
    L33:
        return 1;
    L34:
        return 0;
    L6:
        if (r5.equals("start") == false) goto L29;
        r4 = 5;
        goto L29
    L10:
        if (r5.equals("end") == false) goto L29;
        r4 = 4;
        goto L29
    L14:
        if (r5.equals("middle") == false) goto L29;
        r4 = 3;
        goto L29
    L18:
        if (r5.equals("line-right") == false) goto L29;
        r4 = 2;
        goto L29
    L22:
        if (r5.equals("center") == false) goto L29;
        r4 = 1;
        goto L29
    L26:
        if (r5.equals("line-left") == false) goto L29;
        r4 = 0;
        goto L29
    }

    private static int f(String r7) {
        r7.hashCode();
        byte r6 = -1;
        switch(r7.hashCode()) {
            case -1364013995: goto L26;
            case -1074341483: goto L22;
            case 100571: goto L18;
            case 3317767: goto L14;
            case 108511772: goto L10;
            case 109757538: goto L6;
            default: goto L29;
        };
    L29:
        switch(r6) {
            case 0: goto L36;
            case 1: goto L36;
            case 2: goto L35;
            case 3: goto L34;
            case 4: goto L33;
            case 5: goto L32;
            default: goto L30;
        };
    L30:
        kc.d("WebvttCueParser", "Invalid alignment value: " + r7);
        return 2;
    L32:
        return 1;
    L33:
        return 5;
    L34:
        return 4;
    L35:
        return 3;
    L36:
        return 2;
    L6:
        if (r7.equals("start") == false) goto L29;
        r6 = 5;
        goto L29
    L10:
        if (r7.equals("right") == false) goto L29;
        r6 = 4;
        goto L29
    L14:
        if (r7.equals("left") == false) goto L29;
        r6 = 3;
        goto L29
    L18:
        if (r7.equals("end") == false) goto L29;
        r6 = 2;
        goto L29
    L22:
        if (r7.equals("middle") == false) goto L29;
        r6 = 1;
        goto L29
    L26:
        if (r7.equals("center") == false) goto L29;
        r6 = 0;
        goto L29
    }

    private static int g(String r2) {
        r2.hashCode();
        if (r2.equals("lr") == false) goto L5;
        return 2;
    L5:
        if (r2.equals("rl") == true) goto L8;
        kc.d("WebvttCueParser", "Invalid 'vertical' value: " + r2);
        return Integer.MIN_VALUE;
    L8:
        return 1;
    }
}
