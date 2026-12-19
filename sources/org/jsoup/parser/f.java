package org.jsoup.parser;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class f implements Cloneable {
    private static final Map<String, f> k = null;
    private static final String[] l = null;
    private static final String[] m = null;
    private static final String[] n = null;
    private static final String[] o = null;
    private static final String[] p = null;
    private static final String[] q = null;
    private static final String[] r = null;
    private String a;
    private String b;
    private boolean c;
    private boolean d;
    private boolean f;
    private boolean g;
    private boolean h;
    private boolean i;
    private boolean j;

    static {
        k = new HashMap();
        String[] r0 = {"html", "head", "body", "frameset", "script", "noscript", "style", "meta", "link", "title", "frame", "noframes", "section", "nav", "aside", "hgroup", "header", "footer", "p", "h1", "h2", "h3", "h4", "h5", "h6", "ul", "ol", "pre", "div", "blockquote", "hr", "address", "figure", "figcaption", "form", "fieldset", "ins", "del", "dl", "dt", "dd", "li", "table", "caption", "thead", "tfoot", "tbody", "colgroup", "col", "tr", "th", "td", "video", "audio", "canvas", "details", "menu", "plaintext", "template", "article", "main", "svg", "math", "center"};
        l = r0;
        m = new String[]{"object", "base", "font", "tt", "i", "b", "u", "big", "small", "em", "strong", "dfn", "code", "samp", "kbd", "var", "cite", "abbr", CrashHianalyticsData.TIME, "acronym", "mark", "ruby", "rt", "rp", "a", "img", "br", "wbr", "map", "q", "sub", "sup", "bdo", "iframe", "embed", "span", "input", "select", "textarea", "label", "button", "optgroup", "option", "legend", "datalist", "keygen", "output", "progress", "meter", "area", RemoteMessageConst.MessageBody.PARAM, "source", "track", "summary", "command", "device", "area", "basefont", "bgsound", "menuitem", RemoteMessageConst.MessageBody.PARAM, "source", "track", RemoteMessageConst.DATA, "bdi", "s"};
        n = new String[]{"meta", "link", "base", "frame", "img", "br", "wbr", "embed", "hr", "input", "keygen", "col", "command", "device", "area", "basefont", "bgsound", "menuitem", RemoteMessageConst.MessageBody.PARAM, "source", "track"};
        o = new String[]{"title", "a", "p", "h1", "h2", "h3", "h4", "h5", "h6", "pre", "address", "li", "th", "td", "script", "style", "ins", "del", "s"};
        p = new String[]{"pre", "plaintext", "title", "textarea"};
        q = new String[]{"button", "fieldset", "input", "keygen", "object", "output", "select", "textarea"};
        r = new String[]{"input", "keygen", "object", "select", "textarea"};
        int r1 = r0.length;
        int r2 = 0;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L5;
        n(new f(r0[r3]));
        r3 = r3 + 1;
        goto L3
    L5:
        String[] r4 = m;
        int r5 = r4.length;
        int r6 = 0;
    L6:
        if (r6 >= r5) goto L8;
        f r7 = new f(r4[r6]);
        r7.c = false;
        r7.d = false;
        n(r7);
        r6 = r6 + 1;
        goto L6
    L8:
        String[] r8 = n;
        int r9 = r8.length;
        int r10 = 0;
    L10:
        if (r10 >= r9) goto L12;
        String r11 = r8[r10];
        f r12 = k.get(r11);
        org.jsoup.helper.a.i(r12);
        r12.f = true;
        r10 = r10 + 1;
        goto L10
    L12:
        String[] r13 = o;
        int r14 = r13.length;
        int r15 = 0;
    L13:
        if (r15 >= r14) goto L15;
        String r16 = r13[r15];
        f r17 = k.get(r16);
        org.jsoup.helper.a.i(r17);
        r17.d = false;
        r15 = r15 + 1;
        goto L13
    L15:
        String[] r18 = p;
        int r19 = r18.length;
        int r20 = 0;
    L16:
        if (r20 >= r19) goto L18;
        String r21 = r18[r20];
        f r22 = k.get(r21);
        org.jsoup.helper.a.i(r22);
        r22.h = true;
        r20 = r20 + 1;
        goto L16
    L18:
        String[] r23 = q;
        int r24 = r23.length;
        int r25 = 0;
    L19:
        if (r25 >= r24) goto L21;
        String r26 = r23[r25];
        f r27 = k.get(r26);
        org.jsoup.helper.a.i(r27);
        r27.i = true;
        r25 = r25 + 1;
        goto L19
    L21:
        String[] r28 = r;
        int r29 = r28.length;
    L22:
        if (r2 >= r29) goto L24;
        String r30 = r28[r2];
        f r31 = k.get(r30);
        org.jsoup.helper.a.i(r31);
        r31.j = true;
        r2 = r2 + 1;
        goto L22
    }

    private f(String r2) {
        this.c = true;
        this.d = true;
        this.a = r2;
        this.b = org.jsoup.internal.a.a(r2);
    }

    private static void n(f r2) {
        k.put(r2.a, r2);
    }

    public static f p(String r1) {
        return q(r1, d.d);
    }

    public static f q(String r2, d r3) {
        org.jsoup.helper.a.i(r2);
        Map<String, f> r0 = k;
        f r1 = r0.get(r2);
        if (r1 != null) goto L14;
        String r4 = r3.c(r2);
        org.jsoup.helper.a.g(r4);
        String r5 = org.jsoup.internal.a.a(r4);
        f r6 = r0.get(r5);
        if (r6 != null) goto L8;
        f r7 = new f(r4);
        r7.c = false;
        return r7;
    L8:
        if (r3.e() == false) goto L13;
        if (r4.equals(r5) == true) goto L13;
        f r8 = r6.b();
        r8.a = r4;
        return r8;
    L13:
        return r6;
    L14:
        return r1;
    }

    protected f b() {
        return (f) super.clone();
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public boolean c() {
        return this.d;
    }

    protected /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return b();
    }

    public String e() {
        return this.a;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof f) == true) goto L8;
        return false;
    L8:
        f r6 = (f) r5;
        if (this.a.equals(r6.a) == true) goto L12;
        return false;
    L12:
        if (this.f == r6.f) goto L15;
        return false;
    L15:
        if (this.d == r6.d) goto L18;
        return false;
    L18:
        if (this.c == r6.c) goto L21;
        return false;
    L21:
        if (this.h == r6.h) goto L24;
        return false;
    L24:
        if (this.g == r6.g) goto L27;
        return false;
    L27:
        if (this.i == r6.i) goto L30;
        return false;
    L30:
        if (this.j == r6.j) goto L34;
        return false;
    L34:
        return true;
    }

    public boolean f() {
        return this.c;
    }

    public boolean g() {
        return this.f;
    }

    public boolean h() {
        return this.i;
    }

    public int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.i ? 1 : 0)) * 31) + (this.j ? 1 : 0);
    }

    public boolean i() {
        return !this.c;
    }

    public boolean j() {
        return k.containsKey(this.a);
    }

    public boolean k() {
        if (this.f == false) goto L5;
    L8:
        return true;
    L5:
        if (this.g == true) goto L8;
        return false;
    }

    public String l() {
        return this.b;
    }

    public boolean m() {
        return this.h;
    }

    f o() {
        this.g = true;
        return this;
    }

    public String toString() {
        return this.a;
    }
}
