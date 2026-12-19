package com.applovin.exoplayer2.ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import com.applovin.impl.a1;
import com.applovin.impl.cb;
import com.applovin.impl.la;
import com.applovin.impl.ui;
import com.applovin.impl.yp;
import com.applovin.impl.zn;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
abstract class f {
    private static final Pattern a = null;

    static /* synthetic */ class a {
    }

    public static class b {
        public final String a;
        public final Map b;

        private b(String r1, Map r2) {
            this.a = r1;
            this.b = r2;
        }

        /* synthetic */ b(String r1, Map r2, a r3) {
            this(r1, r2);
        }
    }

    private static final class c {
        private static final Comparator e = null;
        private static final Comparator f = null;
        public final int a;
        public final int b;
        public final String c;
        public final String d;

        static {
            e = new o();
            f = new p();
        }

        private c(int r1, int r2, String r3, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        /* synthetic */ c(int r1, int r2, String r3, String r4, a r5) {
            this(r1, r2, r3, r4);
        }

        private static /* synthetic */ int a(c r2, c r3) {
            int r0 = Integer.compare(r3.b, r2.b);
            if (r0 == 0) goto L5;
            return r0;
        L5:
            int r1 = r2.c.compareTo(r3.c);
            if (r1 == 0) goto L9;
            return r1;
        L9:
            return r2.d.compareTo(r3.d);
        }

        static /* synthetic */ Comparator a() {
            return f;
        }

        private static /* synthetic */ int b(c r2, c r3) {
            int r0 = Integer.compare(r3.a, r2.a);
            if (r0 == 0) goto L5;
            return r0;
        L5:
            int r1 = r3.c.compareTo(r2.c);
            if (r1 == 0) goto L9;
            return r1;
        L9:
            return r3.d.compareTo(r2.d);
        }

        static /* synthetic */ Comparator b() {
            return e;
        }

        public static /* synthetic */ int c(c r0, c r1) {
            return b(r0, r1);
        }

        public static /* synthetic */ int d(c r0, c r1) {
            return a(r0, r1);
        }
    }

    private static final class d {
        private final List a;
        private final List b;

        public d() {
            this.a = new ArrayList();
            this.b = new ArrayList();
        }

        static /* synthetic */ List a(d r0) {
            return r0.b;
        }

        static /* synthetic */ List b(d r0) {
            return r0.a;
        }
    }

    static {
        a = Pattern.compile("(&#13;)?&#10;");
    }

    private static SparseArray a(Spanned r13, float r14) {
        SparseArray r0 = new SparseArray();
        int r3 = 0;
        Object[] r1 = r13.getSpans(0, r13.length(), Object.class);
        int r2 = r1.length;
    L3:
        if (r3 >= r2) goto L8;
        Object r4 = r1[r3];
        String r8 = a(r4, r14);
        String r9 = a(r4);
        int r11 = r13.getSpanStart(r4);
        int r5 = r13.getSpanEnd(r4);
        if (r8 == null) goto L7;
        a1.a(r9);
        c r12 = new c(r11, r5, r8, r9, null);
        d.b(a(r0, r11)).add(r12);
        d.a(a(r0, r5)).add(r12);
    L7:
        r3 = r3 + 1;
        goto L3
    L8:
        return r0;
    }

    public static b a(CharSequence r8, float r9) {
        a r0 = null;
        if (r8 != null) goto L7;
        return new b("", cb.h(), r0);
    L7:
        if ((r8 instanceof Spanned) == false) goto L9;
        Spanned r10 = (Spanned) r8;
        HashSet r1 = new HashSet();
        int r4 = 0;
        BackgroundColorSpan[] r2 = (BackgroundColorSpan[]) r10.getSpans(0, r10.length(), BackgroundColorSpan.class);
        int r3 = r2.length;
        int r5 = 0;
    L11:
        if (r5 >= r3) goto L13;
        r1.add(Integer.valueOf(r2[r5].getBackgroundColor()));
        r5 = r5 + 1;
        goto L11
    L13:
        HashMap r6 = new HashMap();
        Iterator r7 = r1.iterator();
    L15:
        if (r7.hasNext() == false) goto L17;
        int r11 = ((Integer) r7.next()).intValue();
        r6.put(com.applovin.exoplayer2.ui.c.a("bg_" + r11), yp.a("background-color:%s;", new Object[]{com.applovin.exoplayer2.ui.c.a(r11)}));
        goto L15
    L17:
        SparseArray r12 = a(r10, r9);
        StringBuilder r13 = new StringBuilder(r10.length());
        int r14 = 0;
    L19:
        if (r4 >= r12.size()) goto L29;
        int r15 = r12.keyAt(r4);
        r13.append(a(r10.subSequence(r14, r15)));
        d r16 = (d) r12.get(r15);
        Collections.sort(d.a(r16), c.a());
        Iterator r17 = d.a(r16).iterator();
    L22:
        if (r17.hasNext() == false) goto L24;
        r13.append(((c) r17.next()).d);
        goto L22
    L24:
        Collections.sort(d.b(r16), c.b());
        Iterator r18 = d.b(r16).iterator();
    L26:
        if (r18.hasNext() == false) goto L28;
        r13.append(((c) r18.next()).c);
        goto L26
    L28:
        r4 = r4 + 1;
        r14 = r15;
        goto L19
    L29:
        r13.append(a(r10.subSequence(r14, r10.length())));
        return new b(r13.toString(), r6, r0);
    L9:
        return new b(a(r8), cb.h(), r0);
    }

    private static d a(SparseArray r1, int r2) {
        d r0 = (d) r1.get(r2);
        if (r0 != null) goto L6;
        d r3 = new d();
        r1.put(r2, r3);
        return r3;
    L6:
        return r0;
    }

    private static String a(int r1) {
        if (r1 == 2) goto L6;
        return "over right";
    L6:
        return "under left";
    }

    private static String a(int r3, int r4) {
        StringBuilder r0 = new StringBuilder();
        if (r4 == 1) goto L7;
        if (r4 != 2) goto L9;
        String r5 = "open ";
    L8:
        r0.append(r5);
    L9:
        if (r3 == 0) goto L18;
        if (r3 == 1) goto L17;
        if (r3 != 2) goto L13;
        String r6 = "dot";
    L19:
        r0.append(r6);
        return r0.toString();
    L13:
        if (r3 == 3) goto L15;
        r6 = "unset";
        goto L19
    L15:
        r6 = "sesame";
        goto L19
    L17:
        r6 = "circle";
        goto L19
    L18:
        r6 = "none";
        goto L19
    L7:
        r5 = "filled ";
        goto L8
    }

    private static String a(CharSequence r1) {
        String r2 = Html.escapeHtml(r1);
        return a.matcher(r2).replaceAll("<br>");
    }

    private static String a(Object r3) {
        if ((r3 instanceof StrikethroughSpan) == false) goto L5;
    L48:
        return "</span>";
    L5:
        if ((r3 instanceof ForegroundColorSpan) == true) goto L48;
        if ((r3 instanceof BackgroundColorSpan) == true) goto L48;
        if ((r3 instanceof la) == true) goto L48;
        if ((r3 instanceof AbsoluteSizeSpan) == true) goto L48;
        if ((r3 instanceof RelativeSizeSpan) == true) goto L48;
        if ((r3 instanceof zn) == true) goto L48;
        if ((r3 instanceof TypefaceSpan) == false) goto L25;
        if (((TypefaceSpan) r3).getFamily() == null) goto L23;
        return "</span>";
    L23:
        return null;
    L25:
        if ((r3 instanceof StyleSpan) == false) goto L40;
        int r4 = ((StyleSpan) r3).getStyle();
        if (r4 != 1) goto L29;
        return "</b>";
    L29:
        if (r4 != 2) goto L31;
        return "</i>";
    L31:
        if (r4 != 3) goto L47;
        return "</i></b>";
    L47:
        return null;
    L40:
        if ((r3 instanceof ui) == false) goto L44;
        return "<rt>" + a(((ui) r3).a) + "</rt></ruby>";
    L44:
        if ((r3 instanceof UnderlineSpan) == false) goto L47;
        return "</u>";
    }

    private static String a(Object r4, float r5) {
        if ((r4 instanceof StrikethroughSpan) == false) goto L7;
        return "<span style='text-decoration:line-through;'>";
    L7:
        if ((r4 instanceof ForegroundColorSpan) == false) goto L11;
        return yp.a("<span style='color:%s;'>", new Object[]{com.applovin.exoplayer2.ui.c.a(((ForegroundColorSpan) r4).getForegroundColor())});
    L11:
        if ((r4 instanceof BackgroundColorSpan) == false) goto L15;
        return yp.a("<span class='bg_%s'>", new Object[]{Integer.valueOf(((BackgroundColorSpan) r4).getBackgroundColor())});
    L15:
        if ((r4 instanceof la) == false) goto L19;
        return "<span style='text-combine-upright:all;'>";
    L19:
        if ((r4 instanceof AbsoluteSizeSpan) == false) goto L27;
        AbsoluteSizeSpan r6 = (AbsoluteSizeSpan) r4;
        boolean r0 = r6.getDip();
        float r7 = r6.getSize();
        if (r0 == true) goto L25;
        r7 = r7 / r5;
    L25:
        return yp.a("<span style='font-size:%.2fpx;'>", new Object[]{Float.valueOf(r7)});
    L27:
        if ((r4 instanceof RelativeSizeSpan) == false) goto L31;
        return yp.a("<span style='font-size:%.2f%%;'>", new Object[]{Float.valueOf(((RelativeSizeSpan) r4).getSizeChange() * 100.0f)});
    L31:
        if ((r4 instanceof TypefaceSpan) == false) goto L37;
        String r8 = ((TypefaceSpan) r4).getFamily();
        if (r8 != null) goto L35;
        return null;
    L35:
        return yp.a("<span style='font-family:\"%s\";'>", new Object[]{r8});
    L37:
        if ((r4 instanceof StyleSpan) == false) goto L51;
        int r9 = ((StyleSpan) r4).getStyle();
        if (r9 == 1) goto L48;
        if (r9 != 2) goto L42;
        return "<i>";
    L42:
        if (r9 == 3) goto L44;
        return null;
    L44:
        return "<b><i>";
    L48:
        return "<b>";
    L51:
        if ((r4 instanceof ui) == false) goto L64;
        int r10 = ((ui) r4).b;
        if (r10 == (-1)) goto L61;
        if (r10 == 1) goto L59;
        if (r10 == 2) goto L57;
        return null;
    L57:
        return "<ruby style='ruby-position:under;'>";
    L59:
        return "<ruby style='ruby-position:over;'>";
    L61:
        return "<ruby style='ruby-position:unset;'>";
    L64:
        if ((r4 instanceof UnderlineSpan) == false) goto L68;
        return "<u>";
    L68:
        if ((r4 instanceof zn) == false) goto L71;
        zn r11 = (zn) r4;
        return yp.a("<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>", new Object[]{a(r11.a, r11.b), a(r11.c)});
    L71:
        return null;
    }
}
