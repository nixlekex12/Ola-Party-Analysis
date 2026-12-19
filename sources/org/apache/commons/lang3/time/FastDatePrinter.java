package org.apache.commons.lang3.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.text.FieldPosition;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes10.dex */
public class FastDatePrinter implements Serializable {
    private static final ConcurrentMap<g, String> cTimeZoneDisplayCache = null;
    private static final long serialVersionUID = 1;
    private final Locale mLocale;
    private transient int mMaxLengthEstimate;
    private final String mPattern;
    private transient d[] mRules;
    private final TimeZone mTimeZone;

    private static class a implements d {
        private final char a;

        a(char r1) {
            this.a = r1;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            return 1;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r1, Calendar r2) {
            r1.append(this.a);
        }
    }

    private interface b extends d {
        void a(StringBuffer r1, int r2);
    }

    private static class c implements b {
        private final int a;
        private final int b;

        c(int r2, int r3) {
            if (r3 < 3) goto L7;
            this.a = r2;
            this.b = r3;
            return;
        L7:
            throw new IllegalArgumentException();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.b
        public final void a(StringBuffer r7, int r8) {
            if (r8 >= 100) goto L10;
            int r2 = this.b;
        L5:
            r2 = r2 - 1;
            if (r2 < 2) goto L8;
            r7.append('0');
            goto L5
        L8:
            r7.append((char) ((r8 / 10) + 48));
            r7.append((char) ((r8 % 10) + 48));
            return;
        L10:
            if (r8 >= 1000) goto L12;
            int r3 = 3;
        L16:
            int r4 = this.b;
        L17:
            r4 = r4 - 1;
            if (r4 < r3) goto L20;
            r7.append('0');
            goto L17
        L20:
            r7.append(Integer.toString(r8));
            return;
        L12:
            if (r8 <= (-1)) goto L14;
            boolean r5 = true;
        L15:
            org.apache.commons.lang3.e.b(r5, "Negative values should not be possible", r8);
            r3 = Integer.toString(r8).length();
            goto L16
        L14:
            r5 = false;
            goto L15
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            return 4;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r2, Calendar r3) {
            a(r2, r3.get(this.a));
        }
    }

    private interface d {
        int b();

        void c(StringBuffer r1, Calendar r2);
    }

    private static class e implements d {
        private final String a;

        e(String r1) {
            this.a = r1;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            return this.a.length();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r1, Calendar r2) {
            r1.append(this.a);
        }
    }

    private static class f implements d {
        private final int a;
        private final String[] b;

        f(int r1, String[] r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            int r0 = this.b.length;
            int r1 = 0;
        L3:
            r0 = r0 - 1;
            if (r0 < 0) goto L8;
            int r2 = this.b[r0].length();
            if (r2 <= r1) goto L3;
            r1 = r2;
            goto L3
        L8:
            return r1;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r3, Calendar r4) {
            r3.append(this.b[r4.get(this.a)]);
        }
    }

    private static class g {
        private final TimeZone a;
        private final int b;
        private final Locale c;

        g(TimeZone r1, boolean r2, int r3, Locale r4) {
            this.a = r1;
            if (r2 == false) goto L5;
            this.b = Integer.MIN_VALUE | r3;
        L6:
            this.c = r4;
            return;
        L5:
            this.b = r3;
            goto L6
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof g) == false) goto L16;
            g r6 = (g) r5;
            if (this.a.equals(r6.a) == true) goto L10;
        L14:
            return false;
        L10:
            if (this.b != r6.b) goto L14;
            if (this.c.equals(r6.c) == false) goto L14;
            return true;
        L16:
            return false;
        }

        public int hashCode() {
            return (((this.b * 31) + this.c.hashCode()) * 31) + this.a.hashCode();
        }
    }

    private static class h implements d {
        private final Locale a;
        private final int b;
        private final String c;
        private final String d;

        h(TimeZone r2, Locale r3, int r4) {
            this.a = r3;
            this.b = r4;
            this.c = FastDatePrinter.getTimeZoneDisplay(r2, false, r4, r3);
            this.d = FastDatePrinter.getTimeZoneDisplay(r2, true, r4, r3);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            return Math.max(this.c.length(), this.d.length());
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r4, Calendar r5) {
            TimeZone r0 = r5.getTimeZone();
            if (r0.useDaylightTime() == true) goto L5;
        L7:
            boolean r6 = false;
        L8:
            r4.append(FastDatePrinter.getTimeZoneDisplay(r0, r6, this.b, this.a));
            return;
        L5:
            if (r5.get(16) == 0) goto L7;
            r6 = true;
            goto L8
        }
    }

    private static class i implements d {
        static final i b = null;
        static final i c = null;
        final boolean a;

        static {
            b = new i(true);
            c = new i(false);
        }

        i(boolean r1) {
            this.a = r1;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            return 5;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r3, Calendar r4) {
            int r0 = r4.get(15) + r4.get(16);
            if (r0 >= 0) goto L5;
            r3.append('-');
            r0 = -r0;
        L6:
            int r5 = r0 / 3600000;
            r3.append((char) ((r5 / 10) + 48));
            r3.append((char) ((r5 % 10) + 48));
            if (this.a == false) goto L9;
            r3.append(':');
        L9:
            int r1 = (r0 / 60000) - (r5 * 60);
            r3.append((char) ((r1 / 10) + 48));
            r3.append((char) ((r1 % 10) + 48));
            return;
        L5:
            r3.append('+');
            goto L6
        }
    }

    private static class j implements b {
        private final b a;

        j(b r1) {
            this.a = r1;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.b
        public void a(StringBuffer r2, int r3) {
            this.a.a(r2, r3);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            return this.a.b();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r3, Calendar r4) {
            int r1 = r4.get(10);
            if (r1 != 0) goto L5;
            r1 = r4.getLeastMaximum(10) + 1;
        L5:
            this.a.a(r3, r1);
        }
    }

    private static class k implements b {
        private final b a;

        k(b r1) {
            this.a = r1;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.b
        public void a(StringBuffer r2, int r3) {
            this.a.a(r2, r3);
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            return this.a.b();
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r3, Calendar r4) {
            int r1 = r4.get(11);
            if (r1 != 0) goto L5;
            r1 = r4.getMaximum(11) + 1;
        L5:
            this.a.a(r3, r1);
        }
    }

    private static class l implements b {
        static final l a = null;

        static {
            a = new l();
        }

        l() {
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.b
        public final void a(StringBuffer r2, int r3) {
            r2.append((char) ((r3 / 10) + 48));
            r2.append((char) ((r3 % 10) + 48));
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r2, Calendar r3) {
            a(r2, r3.get(2) + 1);
        }
    }

    private static class m implements b {
        private final int a;

        m(int r1) {
            this.a = r1;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.b
        public final void a(StringBuffer r2, int r3) {
            if (r3 >= 100) goto L5;
            r2.append((char) ((r3 / 10) + 48));
            r2.append((char) ((r3 % 10) + 48));
            return;
        L5:
            r2.append(Integer.toString(r3));
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r2, Calendar r3) {
            a(r2, r3.get(this.a));
        }
    }

    private static class n implements b {
        static final n a = null;

        static {
            a = new n();
        }

        n() {
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.b
        public final void a(StringBuffer r2, int r3) {
            r2.append((char) ((r3 / 10) + 48));
            r2.append((char) ((r3 % 10) + 48));
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r2, Calendar r3) {
            a(r2, r3.get(1) % 100);
        }
    }

    private static class o implements b {
        static final o a = null;

        static {
            a = new o();
        }

        o() {
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.b
        public final void a(StringBuffer r3, int r4) {
            if (r4 < 10) goto L6;
            r3.append((char) ((r4 / 10) + 48));
            r4 = r4 % 10;
        L6:
            r3.append((char) (r4 + 48));
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            return 2;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r2, Calendar r3) {
            a(r2, r3.get(2) + 1);
        }
    }

    private static class p implements b {
        private final int a;

        p(int r1) {
            this.a = r1;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.b
        public final void a(StringBuffer r3, int r4) {
            if (r4 >= 10) goto L6;
        L4:
            r3.append((char) (r4 + 48));
            return;
        L6:
            if (r4 >= 100) goto L8;
            r3.append((char) ((r4 / 10) + 48));
            r4 = r4 % 10;
            goto L4
        L8:
            r3.append(Integer.toString(r4));
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public int b() {
            return 4;
        }

        @Override // org.apache.commons.lang3.time.FastDatePrinter.d
        public void c(StringBuffer r2, Calendar r3) {
            a(r2, r3.get(this.a));
        }
    }

    static {
        cTimeZoneDisplayCache = new ConcurrentHashMap(7);
    }

    protected FastDatePrinter(String r1, TimeZone r2, Locale r3) {
        this.mPattern = r1;
        this.mTimeZone = r2;
        this.mLocale = r3;
        init();
    }

    private String applyRulesToString(Calendar r3) {
        return applyRules(r3, new StringBuffer(this.mMaxLengthEstimate)).toString();
    }

    static String getTimeZoneDisplay(TimeZone r3, boolean r4, int r5, Locale r6) {
        g r0 = new g(r3, r4, r5, r6);
        ConcurrentMap<g, String> r1 = cTimeZoneDisplayCache;
        String r2 = r1.get(r0);
        if (r2 != null) goto L8;
        String r7 = r3.getDisplayName(r4, r5, r6);
        String r8 = r1.putIfAbsent(r0, r7);
        if (r8 != null) goto L7;
        return r7;
    L7:
        return r8;
    L8:
        return r2;
    }

    private void init() {
        List<d> r0 = parsePattern();
        d[] r1 = (d[]) r0.toArray(new d[r0.size()]);
        this.mRules = r1;
        int r2 = r1.length;
        int r3 = 0;
    L3:
        r2 = r2 - 1;
        if (r2 < 0) goto L6;
        r3 = r3 + this.mRules[r2].b();
        goto L3
    L6:
        this.mMaxLengthEstimate = r3;
    }

    private GregorianCalendar newCalendar() {
        return new GregorianCalendar(this.mTimeZone, this.mLocale);
    }

    private void readObject(ObjectInputStream r1) throws IOException, ClassNotFoundException {
        r1.defaultReadObject();
        init();
    }

    protected StringBuffer applyRules(Calendar r5, StringBuffer r6) {
        d[] r0 = this.mRules;
        int r1 = r0.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0[r2].c(r6, r5);
        r2 = r2 + 1;
        goto L3
    L5:
        return r6;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof FastDatePrinter) == true) goto L5;
        return false;
    L5:
        FastDatePrinter r5 = (FastDatePrinter) r4;
        if (this.mPattern.equals(r5.mPattern) == true) goto L8;
        return false;
    L8:
        if (this.mTimeZone.equals(r5.mTimeZone) == true) goto L10;
        return false;
    L10:
        if (this.mLocale.equals(r5.mLocale) == false) goto L15;
        return true;
    L15:
        return false;
    }

    public String format(long r2) {
        GregorianCalendar r0 = newCalendar();
        r0.setTimeInMillis(r2);
        return applyRulesToString(r0);
    }

    public String format(Calendar r3) {
        return format(r3, new StringBuffer(this.mMaxLengthEstimate)).toString();
    }

    public String format(Date r2) {
        GregorianCalendar r0 = newCalendar();
        r0.setTime(r2);
        return applyRulesToString(r0);
    }

    public StringBuffer format(long r2, StringBuffer r4) {
        return format(new Date(r2), r4);
    }

    public StringBuffer format(Object r3, StringBuffer r4, FieldPosition r5) {
        if ((r3 instanceof Date) == false) goto L7;
        return format((Date) r3, r4);
    L7:
        if ((r3 instanceof Calendar) == false) goto L11;
        return format((Calendar) r3, r4);
    L11:
        if ((r3 instanceof Long) == true) goto L13;
        StringBuilder r6 = new StringBuilder();
        r6.append("Unknown class: ");
        if (r3 != null) goto L17;
        String r7 = "<null>";
    L18:
        r6.append(r7);
        throw new IllegalArgumentException(r6.toString());
    L17:
        r7 = r3.getClass().getName();
        goto L18
    L13:
        return format(((Long) r3).longValue(), r4);
    }

    public StringBuffer format(Calendar r1, StringBuffer r2) {
        return applyRules(r1, r2);
    }

    public StringBuffer format(Date r2, StringBuffer r3) {
        GregorianCalendar r0 = newCalendar();
        r0.setTime(r2);
        return applyRules(r0, r3);
    }

    public Locale getLocale() {
        return this.mLocale;
    }

    public int getMaxLengthEstimate() {
        return this.mMaxLengthEstimate;
    }

    public String getPattern() {
        return this.mPattern;
    }

    public TimeZone getTimeZone() {
        return this.mTimeZone;
    }

    public int hashCode() {
        return this.mPattern.hashCode() + ((this.mTimeZone.hashCode() + (this.mLocale.hashCode() * 13)) * 13);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3, types: [org.apache.commons.lang3.time.FastDatePrinter$b] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r9v40 */
    /* JADX WARN: Type inference failed for: r9v41, types: [org.apache.commons.lang3.time.FastDatePrinter$h] */
    /* JADX WARN: Type inference failed for: r9v5 */
    protected List<d> parsePattern() {
        DateFormatSymbols r1 = new DateFormatSymbols(this.mLocale);
        ArrayList r2 = new ArrayList();
        String[] r3 = r1.getEras();
        String[] r4 = r1.getMonths();
        String[] r5 = r1.getShortMonths();
        String[] r6 = r1.getWeekdays();
        String[] r7 = r1.getShortWeekdays();
        String[] r8 = r1.getAmPmStrings();
        int r9 = this.mPattern.length();
        int[] r10 = new int[1];
        int r11 = 0;
        int r12 = 0;
    L3:
        if (r12 >= r9) goto L66;
        r10[r11] = r12;
        String r13 = parseToken(this.mPattern, r10);
        int r14 = r10[r11];
        int r15 = r13.length();
        if (r15 == 0) goto L66;
        char r16 = r13.charAt(r11);
        if (r16 == 'y') goto L58;
        if (r16 == 'z') goto L54;
        int r17 = 11;
        switch(r16) {
            case 39: goto L49;
            case 75: goto L48;
            case 77: goto L40;
            case 83: goto L39;
            case 87: goto L38;
            case 90: goto L35;
            case 97: goto L33;
            case 100: goto L32;
            case 104: goto L31;
            case 107: goto L30;
            case 109: goto L29;
            case 115: goto L28;
            case 119: goto L27;
            default: goto L13;
        };
    L13:
        switch(r16) {
            case 68: goto L23;
            case 69: goto L19;
            case 70: goto L17;
            case 71: goto L16;
            case 72: goto L24;
            default: goto L15;
        };
    L16:
        d r18 = new f(0, r3);
    L25:
        ?? r19 = r18;
    L65:
        r2.add(r19);
        r12 = r14 + 1;
        r11 = 0;
        goto L3
    L17:
        r17 = 8;
        goto L24
    L23:
        r17 = 6;
    L24:
        r18 = selectNumberRule(r17, r15);
        goto L25
    L19:
        if (r15 >= 4) goto L21;
        String[] r110 = r7;
    L22:
        r18 = new f(7, r110);
        goto L25
    L21:
        r110 = r6;
        goto L22
    L15:
        throw new IllegalArgumentException("Illegal pattern component: " + r13);
    L27:
        r17 = 3;
        goto L24
    L28:
        r17 = 13;
        goto L24
    L29:
        r17 = 12;
        goto L24
    L30:
        r19 = new k(selectNumberRule(11, r15));
        goto L65
    L31:
        r18 = new j(selectNumberRule(10, r15));
        goto L25
    L32:
        r17 = 5;
        goto L24
    L33:
        r18 = new f(9, r8);
        goto L25
    L38:
        r18 = selectNumberRule(4, r15);
        goto L25
    L39:
        r17 = 14;
        goto L24
    L40:
        if (r15 < 4) goto L43;
        r18 = new f(2, r4);
        goto L25
    L43:
        if (r15 != 3) goto L45;
        r18 = new f(2, r5);
        goto L25
    L45:
        if (r15 != 2) goto L47;
        r18 = l.a;
        goto L25
    L47:
        r18 = o.a;
        goto L25
    L48:
        r17 = 10;
        goto L24
    L49:
        String r111 = r13.substring(1);
        if (r111.length() != 1) goto L52;
        r18 = new a(r111.charAt(0));
        goto L25
    L52:
        r18 = new e(r111);
        goto L25
    L35:
        if (r15 != 1) goto L37;
        r18 = i.c;
        goto L25
    L37:
        r18 = i.b;
        goto L25
    L54:
        if (r15 < 4) goto L56;
        r18 = new h(this.mTimeZone, this.mLocale, 1);
        goto L25
    L56:
        ?? r20 = new h(this.mTimeZone, this.mLocale, 0);
    L60:
        r19 = r20;
        goto L65
    L58:
        if (r15 != 2) goto L62;
        r20 = n.a;
        goto L60
    L62:
        if (r15 >= 4) goto L64;
        r15 = 4;
    L64:
        r19 = selectNumberRule(1, r15);
    L66:
        return r2;
    }

    protected String parseToken(String r14, int[] r15) {
        StringBuilder r0 = new StringBuilder();
        int r2 = r15[0];
        int r3 = r14.length();
        char r4 = r14.charAt(r2);
        if (r4 < 'A') goto L6;
        if (r4 > 'Z') goto L6;
    L8:
        r0.append(r4);
    L9:
        int r5 = r2 + 1;
        if (r5 >= r3) goto L32;
        if (r14.charAt(r5) != r4) goto L32;
        r0.append(r4);
        r2 = r5;
    L32:
        r15[0] = r2;
        return r0.toString();
    L6:
        if (r4 < 'a') goto L14;
        if (r4 <= 'z') goto L8;
    L14:
        r0.append('\'');
        boolean r9 = false;
    L15:
        if (r2 >= r3) goto L32;
        char r10 = r14.charAt(r2);
        if (r10 != '\'') goto L24;
        int r11 = r2 + 1;
        if (r11 < r3) goto L21;
    L23:
        r9 = !r9;
    L31:
        r2 = r2 + 1;
        goto L15
    L21:
        if (r14.charAt(r11) != '\'') goto L23;
        r0.append(r10);
        r2 = r11;
        goto L31
    L24:
        if (r9 == true) goto L30;
        if (r10 < 'A') goto L27;
        if (r10 > 'Z') goto L27;
    L29:
        r2 = r2 - 1;
    L27:
        if (r10 < 'a') goto L30;
        if (r10 <= 'z') goto L29;
    L30:
        r0.append(r10);
        goto L31
    }

    protected b selectNumberRule(int r2, int r3) {
        if (r3 == 1) goto L11;
        if (r3 == 2) goto L9;
        return new c(r2, r3);
    L9:
        return new m(r2);
    L11:
        return new p(r2);
    }

    public String toString() {
        return "FastDatePrinter[" + this.mPattern + "," + this.mLocale + "," + this.mTimeZone.getID() + "]";
    }
}
