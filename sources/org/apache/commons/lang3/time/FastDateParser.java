package org.apache.commons.lang3.time;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.text.DateFormatSymbols;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.SortedMap;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes10.dex */
public class FastDateParser implements Serializable {
    private static final g ABBREVIATED_YEAR_STRATEGY = null;
    private static final g DAY_OF_MONTH_STRATEGY = null;
    private static final g DAY_OF_WEEK_IN_MONTH_STRATEGY = null;
    private static final g DAY_OF_YEAR_STRATEGY = null;
    private static final g HOUR_OF_DAY_STRATEGY = null;
    private static final g HOUR_STRATEGY = null;
    static final Locale JAPANESE_IMPERIAL = null;
    private static final g LITERAL_YEAR_STRATEGY = null;
    private static final g MILLISECOND_STRATEGY = null;
    private static final g MINUTE_STRATEGY = null;
    private static final g MODULO_HOUR_OF_DAY_STRATEGY = null;
    private static final g MODULO_HOUR_STRATEGY = null;
    private static final g NUMBER_MONTH_STRATEGY = null;
    private static final g SECOND_STRATEGY = null;
    private static final g WEEK_OF_MONTH_STRATEGY = null;
    private static final g WEEK_OF_YEAR_STRATEGY = null;
    private static final ConcurrentMap<Locale, g>[] caches = null;
    private static final Pattern formatPattern = null;
    private static final long serialVersionUID = 2;
    private final int century;
    private transient String currentFormatField;
    private final Locale locale;
    private transient g nextStrategy;
    private transient Pattern parsePattern;
    private final String pattern;
    private final int startYear;
    private transient g[] strategies;
    private final TimeZone timeZone;

    static class a extends f {
        a(int r1) {
            super(r1);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.f, org.apache.commons.lang3.time.FastDateParser.g
        void c(FastDateParser r2, Calendar r3, String r4) {
            int r5 = Integer.parseInt(r4);
            if (r5 >= 100) goto L5;
            r5 = FastDateParser.access$300(r2, r5);
        L5:
            r3.set(1, r5);
        }
    }

    static class b extends f {
        b(int r1) {
            super(r1);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.f
        int d(int r1) {
            return r1 - 1;
        }
    }

    static class c extends f {
        c(int r1) {
            super(r1);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.f
        int d(int r1) {
            return r1 % 24;
        }
    }

    static class d extends f {
        d(int r1) {
            super(r1);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.f
        int d(int r1) {
            return r1 % 12;
        }
    }

    private static class e extends g {
        private final String a;

        e(String r2) {
            super(null);
            this.a = r2;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.g
        boolean a(FastDateParser r2, StringBuilder r3) {
            FastDateParser.access$100(r3, this.a, true);
            return false;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.g
        boolean b() {
            char r0 = this.a.charAt(0);
            if (r0 != '\'') goto L6;
            r0 = this.a.charAt(1);
        L6:
            return Character.isDigit(r0);
        }
    }

    private static class f extends g {
        private final int a;

        f(int r2) {
            super(null);
            this.a = r2;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.g
        boolean a(FastDateParser r2, StringBuilder r3) {
            if (r2.isNextNumber() == false) goto L5;
            r3.append("(\\p{Nd}{");
            r3.append(r2.getFieldWidth());
            String r4 = "}+)";
        L6:
            r3.append(r4);
            return true;
        L5:
            r4 = "(\\p{Nd}++)";
            goto L6
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.g
        boolean b() {
            return true;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.g
        void c(FastDateParser r1, Calendar r2, String r3) {
            r2.set(this.a, d(Integer.parseInt(r3)));
        }

        int d(int r1) {
            return r1;
        }
    }

    private static abstract class g {
        private g() {
        }

        /* synthetic */ g(a r1) {
            this();
        }

        abstract boolean a(FastDateParser r1, StringBuilder r2);

        boolean b() {
            return false;
        }

        void c(FastDateParser r1, Calendar r2, String r3) {
        }
    }

    private static class h extends g {
        private final int a;
        private final Map<String, Integer> b;

        h(int r2, Calendar r3, Locale r4) {
            super(null);
            this.a = r2;
            this.b = FastDateParser.access$200(r2, r3, r4);
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.g
        boolean a(FastDateParser r3, StringBuilder r4) {
            r4.append('(');
            Iterator<String> r5 = this.b.keySet().iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            FastDateParser.access$100(r4, r5.next(), false).append('|');
            goto L4
        L6:
            r4.setCharAt(r4.length() - 1, ')');
            return true;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.g
        void c(FastDateParser r1, Calendar r2, String r3) {
            Integer r4 = this.b.get(r3);
            if (r4 != null) goto L10;
            StringBuilder r5 = new StringBuilder(r3);
            r5.append(" not in (");
            Iterator<String> r6 = this.b.keySet().iterator();
        L6:
            if (r6.hasNext() == false) goto L8;
            r5.append(r6.next());
            r5.append(' ');
            goto L6
        L8:
            r5.setCharAt(r5.length() - 1, ')');
            throw new IllegalArgumentException(r5.toString());
        L10:
            r2.set(this.a, r4.intValue());
        }
    }

    private static class i extends g {
        private final String a;
        private final SortedMap<String, TimeZone> b;

        i(Locale r9) {
            super(null);
            this.b = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            String[][] r10 = DateFormatSymbols.getInstance(r9).getZoneStrings();
            int r0 = r10.length;
            int r2 = 0;
        L4:
            if (r2 >= r0) goto L23;
            String[] r4 = r10[r2];
            if (r4[0].startsWith("GMT") == true) goto L22;
            TimeZone r5 = TimeZone.getTimeZone(r4[0]);
            if (this.b.containsKey(r4[1]) == true) goto L12;
            this.b.put(r4[1], r5);
        L12:
            if (this.b.containsKey(r4[2]) == true) goto L15;
            this.b.put(r4[2], r5);
        L15:
            if (r5.useDaylightTime() == false) goto L22;
            if (this.b.containsKey(r4[3]) == true) goto L20;
            this.b.put(r4[3], r5);
        L20:
            if (this.b.containsKey(r4[4]) == true) goto L22;
            this.b.put(r4[4], r5);
        L22:
            r2 = r2 + 1;
            goto L4
        L23:
            StringBuilder r11 = new StringBuilder();
            r11.append("(GMT[+\\-]\\d{0,1}\\d{2}|[+\\-]\\d{2}:?\\d{2}|");
            Iterator<String> r1 = this.b.keySet().iterator();
        L25:
            if (r1.hasNext() == false) goto L27;
            FastDateParser.access$100(r11, r1.next(), false).append('|');
            goto L25
        L27:
            r11.setCharAt(r11.length() - 1, ')');
            this.a = r11.toString();
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.g
        boolean a(FastDateParser r1, StringBuilder r2) {
            r2.append(this.a);
            return true;
        }

        @Override // org.apache.commons.lang3.time.FastDateParser.g
        void c(FastDateParser r4, Calendar r5, String r6) {
            if (r6.charAt(0) != '+') goto L5;
        L15:
            TimeZone r7 = TimeZone.getTimeZone("GMT" + r6);
        L16:
            r5.setTimeZone(r7);
            return;
        L5:
            if (r6.charAt(0) == '-') goto L15;
            if (r6.startsWith("GMT") == false) goto L10;
            r7 = TimeZone.getTimeZone(r6);
            goto L16
        L10:
            r7 = this.b.get(r6);
            if (r7 != null) goto L16;
            throw new IllegalArgumentException(r6 + " is not a supported timezone name");
        }
    }

    static {
        JAPANESE_IMPERIAL = new Locale("ja", "JP", "JP");
        formatPattern = Pattern.compile("D+|E+|F+|G+|H+|K+|M+|S+|W+|Z+|a+|d+|h+|k+|m+|s+|w+|y+|z+|''|'[^']++(''[^']*+)*+'|[^'A-Za-z]++");
        caches = new ConcurrentMap[17];
        ABBREVIATED_YEAR_STRATEGY = new a(1);
        NUMBER_MONTH_STRATEGY = new b(2);
        LITERAL_YEAR_STRATEGY = new f(1);
        WEEK_OF_YEAR_STRATEGY = new f(3);
        WEEK_OF_MONTH_STRATEGY = new f(4);
        DAY_OF_YEAR_STRATEGY = new f(6);
        DAY_OF_MONTH_STRATEGY = new f(5);
        DAY_OF_WEEK_IN_MONTH_STRATEGY = new f(8);
        HOUR_OF_DAY_STRATEGY = new f(11);
        MODULO_HOUR_OF_DAY_STRATEGY = new c(11);
        MODULO_HOUR_STRATEGY = new d(10);
        HOUR_STRATEGY = new f(10);
        MINUTE_STRATEGY = new f(12);
        SECOND_STRATEGY = new f(13);
        MILLISECOND_STRATEGY = new f(14);
    }

    protected FastDateParser(String r2, TimeZone r3, Locale r4) {
        this(r2, r3, r4, null);
    }

    protected FastDateParser(String r1, TimeZone r2, Locale r3, Date r4) {
        this.pattern = r1;
        this.timeZone = r2;
        this.locale = r3;
        Calendar r5 = Calendar.getInstance(r2, r3);
        if (r4 == null) goto L6;
        r5.setTime(r4);
        int r6 = r5.get(1);
    L9:
        int r7 = (r6 / 100) * 100;
        this.century = r7;
        this.startYear = r6 - r7;
        init(r5);
        return;
    L6:
        if (r3.equals(JAPANESE_IMPERIAL) == false) goto L8;
        r6 = 0;
        goto L9
    L8:
        r5.setTime(new Date());
        r6 = r5.get(1) - 80;
        goto L9
    }

    static /* synthetic */ StringBuilder access$100(StringBuilder r0, String r1, boolean r2) {
        return escapeRegex(r0, r1, r2);
    }

    static /* synthetic */ Map access$200(int r0, Calendar r1, Locale r2) {
        return getDisplayNames(r0, r1, r2);
    }

    static /* synthetic */ int access$300(FastDateParser r0, int r1) {
        return r0.adjustYear(r1);
    }

    private int adjustYear(int r3) {
        int r0 = this.century + r3;
        if (r3 < this.startYear) goto L6;
        return r0;
    L6:
        return r0 + 100;
    }

    private static StringBuilder escapeRegex(StringBuilder r3, String r4, boolean r5) {
        r3.append("\\Q");
        int r0 = 0;
    L4:
        if (r0 >= r4.length()) goto L22;
        char r1 = r4.charAt(r0);
        if (r1 != '\'') goto L8;
        if (r5 == false) goto L21;
        r0 = r0 + 1;
        if (r0 == r4.length()) goto L19;
        r1 = r4.charAt(r0);
        goto L21
    L19:
        return r3;
    L21:
        r3.append(r1);
        r0 = r0 + 1;
        goto L4
    L8:
        if (r1 != '\\') goto L21;
        r0 = r0 + 1;
        if (r0 == r4.length()) goto L21;
        r3.append(r1);
        r1 = r4.charAt(r0);
        if (r1 != 'E') goto L21;
        r3.append("E\\\\E\\");
        r1 = 'Q';
        goto L21
    L22:
        r3.append("\\E");
        return r3;
    }

    private static ConcurrentMap<Locale, g> getCache(int r3) {
        ConcurrentMap<Locale, g>[] r0 = caches;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (r0[r3] != null) goto L7;
        r0[r3] = new ConcurrentHashMap(3);     // Catch: Throwable -> L10
    L7:
        ConcurrentMap<Locale, g> r4 = r0[r3];     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r4;
    }

    private static Map<String, Integer> getDisplayNames(int r1, Calendar r2, Locale r3) {
        return r2.getDisplayNames(r1, 0, r3);
    }

    private g getLocaleSpecificStrategy(int r4, Calendar r5) {
        ConcurrentMap<Locale, g> r0 = getCache(r4);
        g r1 = r0.get(this.locale);
        if (r1 == null) goto L5;
    L11:
        return r1;
    L5:
        if (r4 != 15) goto L7;
        r1 = new i(this.locale);
    L8:
        g r6 = r0.putIfAbsent(this.locale, r1);
        if (r6 == null) goto L11;
        return r6;
    L7:
        r1 = new h(r4, r5, this.locale);
        goto L8
    }

    private g getStrategy(String r5, Calendar r6) {
        char r1 = r5.charAt(0);
        if (r1 == 'y') goto L52;
        if (r1 == 'z') goto L50;
        switch(r1) {
            case 39: goto L45;
            case 75: goto L43;
            case 77: goto L38;
            case 83: goto L36;
            case 87: goto L34;
            case 90: goto L50;
            case 97: goto L32;
            case 100: goto L31;
            case 104: goto L29;
            case 107: goto L27;
            case 109: goto L25;
            case 115: goto L23;
            case 119: goto L21;
            default: goto L7;
        };
    L7:
        switch(r1) {
            case 68: goto L19;
            case 69: goto L15;
            case 70: goto L14;
            case 71: goto L12;
            case 72: goto L10;
            default: goto L49;
        };
    L15:
        int r7 = 7;
    L17:
        return getLocaleSpecificStrategy(r7, r6);
    L10:
        return MODULO_HOUR_OF_DAY_STRATEGY;
    L12:
        return getLocaleSpecificStrategy(0, r6);
    L14:
        return DAY_OF_WEEK_IN_MONTH_STRATEGY;
    L19:
        return DAY_OF_YEAR_STRATEGY;
    L49:
        return new e(r5);
    L32:
        r7 = 9;
        goto L17
    L21:
        return WEEK_OF_YEAR_STRATEGY;
    L23:
        return SECOND_STRATEGY;
    L25:
        return MINUTE_STRATEGY;
    L27:
        return HOUR_OF_DAY_STRATEGY;
    L29:
        return MODULO_HOUR_STRATEGY;
    L31:
        return DAY_OF_MONTH_STRATEGY;
    L34:
        return WEEK_OF_MONTH_STRATEGY;
    L36:
        return MILLISECOND_STRATEGY;
    L38:
        if (r5.length() < 3) goto L41;
        return getLocaleSpecificStrategy(2, r6);
    L41:
        return NUMBER_MONTH_STRATEGY;
    L43:
        return HOUR_STRATEGY;
    L45:
        if (r5.length() <= 2) goto L49;
        return new e(r5.substring(1, r5.length() - 1));
    L50:
        r7 = 15;
        goto L17
    L52:
        if (r5.length() <= 2) goto L55;
        return LITERAL_YEAR_STRATEGY;
    L55:
        return ABBREVIATED_YEAR_STRATEGY;
    }

    private void init(Calendar r7) {
        StringBuilder r0 = new StringBuilder();
        ArrayList r1 = new ArrayList();
        Matcher r2 = formatPattern.matcher(this.pattern);
        if (r2.lookingAt() == false) goto L21;
        String r3 = r2.group();
        this.currentFormatField = r3;
        g r4 = getStrategy(r3, r7);
    L5:
        r2.region(r2.end(), r2.regionEnd());
        if (r2.lookingAt() == false) goto L7;
        String r5 = r2.group();
        this.nextStrategy = getStrategy(r5, r7);
        if (r4.a(this, r0) == false) goto L19;
        r1.add(r4);
    L19:
        this.currentFormatField = r5;
        r4 = this.nextStrategy;
        goto L5
    L7:
        this.nextStrategy = null;
        if (r2.regionStart() != r2.regionEnd()) goto L15;
        if (r4.a(this, r0) == false) goto L12;
        r1.add(r4);
    L12:
        this.currentFormatField = null;
        this.strategies = (g[]) r1.toArray(new g[r1.size()]);
        this.parsePattern = Pattern.compile(r0.toString());
        return;
    L15:
        throw new IllegalArgumentException("Failed to parse \"" + this.pattern + "\" ; gave up at index " + r2.regionStart());
    L21:
        throw new IllegalArgumentException("Illegal pattern character '" + this.pattern.charAt(r2.regionStart()) + "'");
    }

    private void readObject(ObjectInputStream r2) throws IOException, ClassNotFoundException {
        r2.defaultReadObject();
        init(Calendar.getInstance(this.timeZone, this.locale));
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof FastDateParser) == true) goto L5;
        return false;
    L5:
        FastDateParser r5 = (FastDateParser) r4;
        if (this.pattern.equals(r5.pattern) == true) goto L8;
        return false;
    L8:
        if (this.timeZone.equals(r5.timeZone) == true) goto L10;
        return false;
    L10:
        if (this.locale.equals(r5.locale) == false) goto L15;
        return true;
    L15:
        return false;
    }

    int getFieldWidth() {
        return this.currentFormatField.length();
    }

    public Locale getLocale() {
        return this.locale;
    }

    Pattern getParsePattern() {
        return this.parsePattern;
    }

    public String getPattern() {
        return this.pattern;
    }

    public TimeZone getTimeZone() {
        return this.timeZone;
    }

    public int hashCode() {
        return this.pattern.hashCode() + ((this.timeZone.hashCode() + (this.locale.hashCode() * 13)) * 13);
    }

    boolean isNextNumber() {
        g r0 = this.nextStrategy;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.b() == false) goto L7;
        return true;
    }

    public Date parse(String r7) throws ParseException {
        Date r0 = parse(r7, new ParsePosition(0));
        if (r0 == null) goto L5;
        return r0;
    L5:
        if (this.locale.equals(JAPANESE_IMPERIAL) == false) goto L9;
        throw new ParseException("(The " + this.locale + " locale does not support dates before 1868 AD)\nUnparseable date: \"" + r7 + "\" does not match " + this.parsePattern.pattern(), 0);
    L9:
        throw new ParseException("Unparseable date: \"" + r7 + "\" does not match " + this.parsePattern.pattern(), 0);
    }

    public Date parse(String r6, ParsePosition r7) {
        int r0 = r7.getIndex();
        Matcher r8 = this.parsePattern.matcher(r6.substring(r0));
        if (r8.lookingAt() == true) goto L6;
        return null;
    L6:
        Calendar r1 = Calendar.getInstance(this.timeZone, this.locale);
        r1.clear();
        int r2 = 0;
    L7:
        g[] r3 = this.strategies;
        if (r2 >= r3.length) goto L10;
        int r4 = r2 + 1;
        r3[r2].c(this, r1, r8.group(r4));
        r2 = r4;
        goto L7
    L10:
        r7.setIndex(r0 + r8.end());
        return r1.getTime();
    }

    public Object parseObject(String r1) throws ParseException {
        return parse(r1);
    }

    public Object parseObject(String r1, ParsePosition r2) {
        return parse(r1, r2);
    }

    public String toString() {
        return "FastDateParser[" + this.pattern + "," + this.locale + "," + this.timeZone.getID() + "]";
    }
}
