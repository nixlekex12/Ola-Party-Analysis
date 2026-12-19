package org.jsoup.select;

import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes12.dex */
public class f {
    private static final String[] d = null;
    private static final String[] e = null;
    private static final Pattern f = null;
    private static final Pattern g = null;
    private org.jsoup.parser.g a;
    private String b;
    private List<c> c;

    static {
        d = new String[]{",", ">", "+", "~", " "};
        e = new String[]{ContainerUtils.KEY_VALUE_DELIMITER, "!=", "^=", "$=", "*=", "~="};
        f = Pattern.compile("(([+-])?(\\d+)?)n(\\s*([+-])?\\s*\\d+)?", 2);
        g = Pattern.compile("([+-])?(\\d+)");
    }

    private f(String r2) {
        this.c = new ArrayList();
        org.jsoup.helper.a.g(r2);
        String r3 = r2.trim();
        this.b = r3;
        this.a = new org.jsoup.parser.g(r3);
    }

    private void a() {
        this.c.add(new c.a());
    }

    private void b() {
        org.jsoup.parser.g r0 = new org.jsoup.parser.g(this.a.a('[', ']'));
        String r1 = r0.h(e);
        org.jsoup.helper.a.g(r1);
        r0.i();
        if (r0.j() == false) goto L10;
        if (r1.startsWith("^") == false) goto L7;
        List<c> r2 = this.c;
        c r3 = new c.d(r1.substring(1));
    L8:
        r2.add(r3);
        return;
    L7:
        r2 = this.c;
        r3 = new c.b(r1);
        goto L8
    L10:
        if (r0.k(ContainerUtils.KEY_VALUE_DELIMITER) == false) goto L14;
        List<c> r4 = this.c;
        c r5 = new c.e(r1, r0.q());
    L12:
        r4.add(r5);
        return;
    L14:
        if (r0.k("!=") == false) goto L17;
        r4 = this.c;
        r5 = new c.i(r1, r0.q());
        goto L12
    L17:
        if (r0.k("^=") == false) goto L20;
        r4 = this.c;
        r5 = new c.j(r1, r0.q());
        goto L12
    L20:
        if (r0.k("$=") == false) goto L23;
        r4 = this.c;
        r5 = new c.g(r1, r0.q());
        goto L12
    L23:
        if (r0.k("*=") == false) goto L26;
        r4 = this.c;
        r5 = new c.f(r1, r0.q());
        goto L12
    L26:
        if (r0.k("~=") == false) goto L30;
        r4 = this.c;
        r5 = new c.h(r1, Pattern.compile(r0.q()));
        goto L12
    L30:
        throw new Selector.SelectorParseException("Could not parse attribute query '%s': unexpected token at '%s'", new Object[]{this.b, r0.q()});
    }

    private void c() {
        String r0 = this.a.e();
        org.jsoup.helper.a.g(r0);
        this.c.add(new c.k(r0.trim()));
    }

    private void d() {
        String r0 = this.a.e();
        org.jsoup.helper.a.g(r0);
        this.c.add(new c.p(r0));
    }

    private void e() {
        String r0 = org.jsoup.internal.a.b(this.a.f());
        org.jsoup.helper.a.g(r0);
        if (r0.startsWith("*|") == false) goto L6;
        this.c.add(new b.C2829b(new c[]{new c.j0(r0), new c.k0(r0.replace("*|", ":"))}));
        return;
    L6:
        if (r0.contains(HiAnalyticsConstant.REPORT_VAL_SEPARATOR) == false) goto L8;
        r0 = r0.replace(HiAnalyticsConstant.REPORT_VAL_SEPARATOR, ":");
    L8:
        this.c.add(new c.j0(r0));
    }

    private void f(char r11) {
        this.a.i();
        c r0 = t(h());
        if (this.c.size() != 1) goto L8;
        c r1 = this.c.get(0);
        if ((r1 instanceof b.C2829b) == false) goto L9;
        if (r11 == ',') goto L9;
        boolean r6 = true;
        c r5 = r1;
        r1 = ((b.C2829b) r1).c();
    L10:
        this.c.clear();
        if (r11 != '>') goto L14;
        c r12 = new b.a(new c[]{r0, new g.b(r1)});
    L27:
        if (r6 == false) goto L29;
        ((b.C2829b) r5).b(r12);
        c r7 = r5;
    L30:
        this.c.add(r7);
        return;
    L29:
        r7 = r12;
        goto L30
    L14:
        if (r11 != ' ') goto L17;
        r12 = new b.a(new c[]{r0, new g.e(r1)});
        goto L27
    L17:
        if (r11 != '+') goto L20;
        r12 = new b.a(new c[]{r0, new g.c(r1)});
        goto L27
    L20:
        if (r11 != '~') goto L22;
        r12 = new b.a(new c[]{r0, new g.f(r1)});
        goto L27
    L22:
        if (r11 != ',') goto L33;
        if ((r1 instanceof b.C2829b) == false) goto L26;
        b.C2829b r2 = (b.C2829b) r1;
        r2.e(r0);
        r12 = r2;
        goto L27
    L26:
        b.C2829b r13 = new b.C2829b();
        r13.e(r1);
        r13.e(r0);
        r12 = r13;
        goto L27
    L33:
        throw new Selector.SelectorParseException("Unknown combinator: " + r11, new Object[0]);
    L9:
        r5 = r1;
        r6 = false;
        goto L10
    L8:
        r1 = new b.a(this.c);
        goto L9
    }

    private int g() {
        String r0 = this.a.b(")").trim();
        org.jsoup.helper.a.d(org.jsoup.internal.b.h(r0), "Index must be numeric");
        return Integer.parseInt(r0);
    }

    private String h() {
        StringBuilder r0 = org.jsoup.internal.b.b();
    L4:
        if (this.a.j() == true) goto L17;
        if (this.a.l("(") == true) goto L7;
        if (this.a.l("[") == true) goto L11;
        if (this.a.n(d) == true) goto L17;
        r0.append(this.a.c());
        goto L4
    L11:
        r0.append("[");
        r0.append(this.a.a('[', ']'));
        String r1 = "]";
    L8:
        r0.append(r1);
        goto L4
    L7:
        r0.append("(");
        r0.append(this.a.a('(', ')'));
        r1 = ")";
    L17:
        return org.jsoup.internal.b.m(r0);
    }

    private void i(boolean r4) {
        org.jsoup.parser.g r0 = this.a;
        if (r4 == false) goto L5;
        String r1 = ":containsOwn";
    L6:
        r0.d(r1);
        String r2 = org.jsoup.parser.g.s(this.a.a('(', ')'));
        org.jsoup.helper.a.h(r2, ":contains(text) query must not be empty");
        if (r4 == false) goto L9;
        List<c> r5 = this.c;
        c r3 = new c.m(r2);
    L10:
        r5.add(r3);
        return;
    L9:
        r5 = this.c;
        r3 = new c.n(r2);
        goto L10
    L5:
        r1 = ":contains";
        goto L6
    }

    private void j() {
        this.a.d(":containsData");
        String r0 = org.jsoup.parser.g.s(this.a.a('(', ')'));
        org.jsoup.helper.a.h(r0, ":containsData(text) query must not be empty");
        this.c.add(new c.l(r0));
    }

    private void k(boolean r9, boolean r10) {
        String r0 = org.jsoup.internal.a.b(this.a.b(")"));
        Matcher r1 = f.matcher(r0);
        Matcher r2 = g.matcher(r0);
        int r4 = 2;
        int r5 = 0;
        if ("odd".equals(r0) == false) goto L6;
        r5 = 1;
    L21:
        if (r10 == false) goto L25;
        if (r9 == false) goto L24;
        List<c> r11 = this.c;
        c r12 = new c.b0(r4, r5);
    L28:
        r11.add(r12);
        return;
    L24:
        r11 = this.c;
        r12 = new c.c0(r4, r5);
        goto L28
    L25:
        if (r9 == false) goto L27;
        r11 = this.c;
        r12 = new c.a0(r4, r5);
        goto L28
    L27:
        r11 = this.c;
        r12 = new c.z(r4, r5);
        goto L28
    L6:
        if ("even".equals(r0) == true) goto L21;
        if (r1.matches() == false) goto L19;
        if (r1.group(3) == null) goto L13;
        int r3 = Integer.parseInt(r1.group(1).replaceFirst("^\\+", ""));
    L15:
        if (r1.group(4) == null) goto L17;
        r5 = Integer.parseInt(r1.group(4).replaceFirst("^\\+", ""));
    L17:
        r4 = r3;
        goto L21
    L13:
        r3 = 1;
        goto L15
    L19:
        if (r2.matches() == false) goto L31;
        r5 = Integer.parseInt(r2.group().replaceFirst("^\\+", ""));
        r4 = 0;
        goto L21
    L31:
        throw new Selector.SelectorParseException("Could not parse nth-index '%s': unexpected format", new Object[]{r0});
    }

    private void l() {
        if (this.a.k("#") == false) goto L6;
        d();
        return;
    L6:
        if (this.a.k(".") == false) goto L9;
        c();
        return;
    L9:
        if (this.a.p() == false) goto L11;
    L91:
        e();
        return;
    L11:
        if (this.a.l("*|") == true) goto L91;
        if (this.a.l("[") == false) goto L17;
        b();
        return;
    L17:
        if (this.a.k("*") == false) goto L20;
        a();
        return;
    L20:
        if (this.a.k(":lt(") == false) goto L23;
        p();
        return;
    L23:
        if (this.a.k(":gt(") == false) goto L26;
        o();
        return;
    L26:
        if (this.a.k(":eq(") == false) goto L29;
        n();
        return;
    L29:
        if (this.a.l(":has(") == false) goto L32;
        m();
        return;
    L32:
        if (this.a.l(":contains(") == false) goto L35;
        i(false);
        return;
    L35:
        if (this.a.l(":containsOwn(") == false) goto L38;
        i(true);
        return;
    L38:
        if (this.a.l(":containsData(") == false) goto L41;
        j();
        return;
    L41:
        if (this.a.l(":matches(") == false) goto L44;
        q(false);
        return;
    L44:
        if (this.a.l(":matchesOwn(") == false) goto L47;
        q(true);
        return;
    L47:
        if (this.a.l(":not(") == false) goto L50;
        r();
        return;
    L50:
        if (this.a.k(":nth-child(") == false) goto L53;
        k(false, false);
        return;
    L53:
        if (this.a.k(":nth-last-child(") == false) goto L56;
        k(true, false);
        return;
    L56:
        if (this.a.k(":nth-of-type(") == false) goto L59;
        k(false, true);
        return;
    L59:
        if (this.a.k(":nth-last-of-type(") == false) goto L62;
        k(true, true);
        return;
    L62:
        if (this.a.k(":first-child") == false) goto L66;
        List<c> r0 = this.c;
        c r1 = new c.v();
    L64:
        r0.add(r1);
        return;
    L66:
        if (this.a.k(":last-child") == false) goto L69;
        r0 = this.c;
        r1 = new c.x();
        goto L64
    L69:
        if (this.a.k(":first-of-type") == false) goto L72;
        r0 = this.c;
        r1 = new c.w();
        goto L64
    L72:
        if (this.a.k(":last-of-type") == false) goto L75;
        r0 = this.c;
        r1 = new c.y();
        goto L64
    L75:
        if (this.a.k(":only-child") == false) goto L78;
        r0 = this.c;
        r1 = new c.d0();
        goto L64
    L78:
        if (this.a.k(":only-of-type") == false) goto L81;
        r0 = this.c;
        r1 = new c.e0();
        goto L64
    L81:
        if (this.a.k(":empty") == false) goto L84;
        r0 = this.c;
        r1 = new c.u();
        goto L64
    L84:
        if (this.a.k(":root") == false) goto L87;
        r0 = this.c;
        r1 = new c.f0();
        goto L64
    L87:
        if (this.a.k(":matchText") == false) goto L90;
        r0 = this.c;
        r1 = new c.g0();
        goto L64
    L90:
        throw new Selector.SelectorParseException("Could not parse query '%s': unexpected token at '%s'", new Object[]{this.b, this.a.q()});
    }

    private void m() {
        this.a.d(":has");
        String r0 = this.a.a('(', ')');
        org.jsoup.helper.a.h(r0, ":has(el) subselect must not be empty");
        this.c.add(new g.a(t(r0)));
    }

    private void n() {
        this.c.add(new c.q(g()));
    }

    private void o() {
        this.c.add(new c.s(g()));
    }

    private void p() {
        this.c.add(new c.t(g()));
    }

    private void q(boolean r4) {
        org.jsoup.parser.g r0 = this.a;
        if (r4 == false) goto L5;
        String r1 = ":matchesOwn";
    L6:
        r0.d(r1);
        String r2 = this.a.a('(', ')');
        org.jsoup.helper.a.h(r2, ":matches(regex) query must not be empty");
        if (r4 == false) goto L9;
        List<c> r5 = this.c;
        c r3 = new c.i0(Pattern.compile(r2));
    L10:
        r5.add(r3);
        return;
    L9:
        r5 = this.c;
        r3 = new c.h0(Pattern.compile(r2));
        goto L10
    L5:
        r1 = ":matches";
        goto L6
    }

    private void r() {
        this.a.d(":not");
        String r0 = this.a.a('(', ')');
        org.jsoup.helper.a.h(r0, ":not(selector) subselect must not be empty");
        this.c.add(new g.d(t(r0)));
    }

    public static c t(String r2) {
        return new f(r2).s();
    L4:
        e = move-exception;
        throw new Selector.SelectorParseException(e.getMessage(), new Object[0]);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003c -> B:5:0x0019). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0041 -> B:6:0x001f). Please report as a decompilation issue!!! */
    c s() {
        this.a.i();
        if (this.a.n(d) == false) goto L7;
        this.c.add(new g.C2831g());
    L5:
        char r0 = this.a.c();
    L6:
        f(r0);
    L9:
        if (this.a.j() == true) goto L16;
        boolean r1 = this.a.i();
        if (this.a.n(d) == true) goto L5;
        if (r1 == true) goto L14;
    L7:
        l();
        goto L9
    L14:
        r0 = ' ';
        goto L6
    L16:
        if (this.c.size() != 1) goto L20;
        return this.c.get(0);
    L20:
        return new b.a(this.c);
    L21:
        l();
        goto L9
    }
}
