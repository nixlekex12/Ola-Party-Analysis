package org.jsoup.parser;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* JADX INFO: loaded from: classes12.dex */
public class g {
    private String a;
    private int b;

    public g(String r1) {
        org.jsoup.helper.a.i(r1);
        this.a = r1;
    }

    private int r() {
        return this.a.length() - this.b;
    }

    public static String s(String r6) {
        StringBuilder r0 = org.jsoup.internal.b.b();
        char[] r7 = r6.toCharArray();
        int r1 = r7.length;
        int r2 = 0;
        char r3 = 0;
    L3:
        if (r2 >= r1) goto L11;
        char r4 = r7[r2];
        if (r4 != '\\') goto L8;
        if (r3 == 0) goto L9;
        if (r3 == '\\') goto L8;
    L9:
        r2 = r2 + 1;
        r3 = r4;
    L8:
        r0.append(r4);
        goto L9
    L11:
        return org.jsoup.internal.b.m(r0);
    }

    public String a(char r10, char r11) {
        char r0 = 0;
        boolean r2 = false;
        boolean r3 = false;
        int r4 = 0;
        int r5 = -1;
        int r6 = -1;
    L4:
        if (j() == true) goto L34;
        char r7 = c();
        if (r0 == 0) goto L11;
        if (r0 != '\\') goto L11;
    L29:
        if (r4 <= 0) goto L32;
        if (r0 == 0) goto L32;
        r6 = this.b;
    L32:
        r0 = r7;
    L33:
        if (r4 > 0) goto L4;
    L11:
        if (r7 != '\'') goto L16;
        if (r7 == r10) goto L16;
        if (r2 == true) goto L16;
        r3 = !r3;
    L20:
        if (r3 == true) goto L33;
        if (r2 == true) goto L33;
        if (r7 != r10) goto L27;
        r4 = r4 + 1;
        if (r5 != (-1)) goto L29;
        r5 = this.b;
        goto L29
    L27:
        if (r7 != r11) goto L29;
        r4 = r4 - 1;
    L16:
        if (r7 != '\"') goto L20;
        if (r7 == r10) goto L20;
        if (r3 == true) goto L20;
        r2 = !r2;
    L34:
        if (r6 < 0) goto L36;
        String r12 = this.a.substring(r5, r6);
    L37:
        if (r4 <= 0) goto L39;
        org.jsoup.helper.a.a("Did not find balanced marker at '" + r12 + "'");
    L39:
        return r12;
    L36:
        r12 = "";
        goto L37
    }

    public String b(String r2) {
        String r0 = g(r2);
        k(r2);
        return r0;
    }

    public char c() {
        String r0 = this.a;
        int r1 = this.b;
        this.b = r1 + 1;
        return r0.charAt(r1);
    }

    public void d(String r2) {
        if (l(r2) == false) goto L11;
        int r3 = r2.length();
        if (r3 > r()) goto L9;
        this.b += r3;
        return;
    L9:
        throw new IllegalStateException("Queue not long enough to consume sequence");
    L11:
        throw new IllegalStateException("Queue did not match expected sequence");
    }

    public String e() {
        int r0 = this.b;
    L4:
        if (j() == true) goto L11;
        if (p() == true) goto L9;
        if (m(new char[]{'-', '_'}) == false) goto L11;
    L9:
        this.b++;
    L11:
        return this.a.substring(r0, this.b);
    }

    public String f() {
        int r0 = this.b;
    L4:
        if (j() == true) goto L11;
        if (p() == true) goto L9;
        if (n(new String[]{"*|", HiAnalyticsConstant.REPORT_VAL_SEPARATOR, "_", "-"}) == false) goto L11;
    L9:
        this.b++;
    L11:
        return this.a.substring(r0, this.b);
    }

    public String g(String r3) {
        int r4 = this.a.indexOf(r3, this.b);
        if (r4 == (-1)) goto L7;
        String r5 = this.a.substring(this.b, r4);
        this.b += r5.length();
        return r5;
    L7:
        return q();
    }

    public String h(String... r3) {
        int r0 = this.b;
    L4:
        if (j() == true) goto L9;
        if (n(r3) == true) goto L9;
        this.b++;
    L9:
        return this.a.substring(r0, this.b);
    }

    public boolean i() {
        boolean r1 = false;
    L4:
        if (o() == false) goto L6;
        this.b++;
        r1 = true;
        goto L4
    L6:
        return r1;
    }

    public boolean j() {
        if (r() != 0) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean k(String r2) {
        if (l(r2) == false) goto L6;
        this.b += r2.length();
        return true;
    L6:
        return false;
    }

    public boolean l(String r7) {
        return this.a.regionMatches(true, this.b, r7, 0, r7.length());
    }

    public boolean m(char... r7) {
        if (j() == false) goto L5;
        return false;
    L5:
        int r0 = r7.length;
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L12;
        char r3 = r7[r2];
        if (this.a.charAt(this.b) == r3) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    public boolean n(String... r5) {
        int r0 = r5.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (l(r5[r2]) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public boolean o() {
        if (j() == false) goto L5;
    L7:
        return false;
    L5:
        if (org.jsoup.internal.b.i(this.a.charAt(this.b)) == false) goto L7;
        return true;
    }

    public boolean p() {
        if (j() == false) goto L5;
    L7:
        return false;
    L5:
        if (Character.isLetterOrDigit(this.a.charAt(this.b)) == false) goto L7;
        return true;
    }

    public String q() {
        String r0 = this.a;
        String r1 = r0.substring(this.b, r0.length());
        this.b = this.a.length();
        return r1;
    }

    public String toString() {
        return this.a.substring(this.b);
    }
}
