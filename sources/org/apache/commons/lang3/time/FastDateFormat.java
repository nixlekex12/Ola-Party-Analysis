package org.apache.commons.lang3.time;

import java.text.FieldPosition;
import java.text.Format;
import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes10.dex */
public class FastDateFormat extends Format {
    private static final org.apache.commons.lang3.time.a<FastDateFormat> cache = null;
    private static final long serialVersionUID = 2;
    private final FastDateParser parser;
    private final FastDatePrinter printer;

    static class a extends org.apache.commons.lang3.time.a<FastDateFormat> {
        a() {
        }

        @Override // org.apache.commons.lang3.time.a
        protected /* bridge */ /* synthetic */ Format a(String r1, TimeZone r2, Locale r3) {
            return i(r1, r2, r3);
        }

        protected FastDateFormat i(String r2, TimeZone r3, Locale r4) {
            return new FastDateFormat(r2, r3, r4);
        }
    }

    static {
        cache = new a();
    }

    protected FastDateFormat(String r2, TimeZone r3, Locale r4) {
        this(r2, r3, r4, null);
    }

    protected FastDateFormat(String r2, TimeZone r3, Locale r4, Date r5) {
        this.printer = new FastDatePrinter(r2, r3, r4);
        this.parser = new FastDateParser(r2, r3, r4, r5);
    }

    public static FastDateFormat getDateInstance(int r2) {
        return (FastDateFormat) cache.b(r2, null, null);
    }

    public static FastDateFormat getDateInstance(int r2, Locale r3) {
        return (FastDateFormat) cache.b(r2, null, r3);
    }

    public static FastDateFormat getDateInstance(int r2, TimeZone r3) {
        return (FastDateFormat) cache.b(r2, r3, null);
    }

    public static FastDateFormat getDateInstance(int r1, TimeZone r2, Locale r3) {
        return (FastDateFormat) cache.b(r1, r2, r3);
    }

    public static FastDateFormat getDateTimeInstance(int r2, int r3) {
        return (FastDateFormat) cache.c(r2, r3, null, null);
    }

    public static FastDateFormat getDateTimeInstance(int r2, int r3, Locale r4) {
        return (FastDateFormat) cache.c(r2, r3, null, r4);
    }

    public static FastDateFormat getDateTimeInstance(int r1, int r2, TimeZone r3) {
        return getDateTimeInstance(r1, r2, r3, null);
    }

    public static FastDateFormat getDateTimeInstance(int r1, int r2, TimeZone r3, Locale r4) {
        return (FastDateFormat) cache.c(r1, r2, r3, r4);
    }

    public static FastDateFormat getInstance() {
        return (FastDateFormat) cache.e();
    }

    public static FastDateFormat getInstance(String r2) {
        return (FastDateFormat) cache.f(r2, null, null);
    }

    public static FastDateFormat getInstance(String r2, Locale r3) {
        return (FastDateFormat) cache.f(r2, null, r3);
    }

    public static FastDateFormat getInstance(String r2, TimeZone r3) {
        return (FastDateFormat) cache.f(r2, r3, null);
    }

    public static FastDateFormat getInstance(String r1, TimeZone r2, Locale r3) {
        return (FastDateFormat) cache.f(r1, r2, r3);
    }

    public static FastDateFormat getTimeInstance(int r2) {
        return (FastDateFormat) cache.h(r2, null, null);
    }

    public static FastDateFormat getTimeInstance(int r2, Locale r3) {
        return (FastDateFormat) cache.h(r2, null, r3);
    }

    public static FastDateFormat getTimeInstance(int r2, TimeZone r3) {
        return (FastDateFormat) cache.h(r2, r3, null);
    }

    public static FastDateFormat getTimeInstance(int r1, TimeZone r2, Locale r3) {
        return (FastDateFormat) cache.h(r1, r2, r3);
    }

    protected StringBuffer applyRules(Calendar r2, StringBuffer r3) {
        return this.printer.applyRules(r2, r3);
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof FastDateFormat) == true) goto L7;
        return false;
    L7:
        return this.printer.equals(((FastDateFormat) r2).printer);
    }

    public String format(long r2) {
        return this.printer.format(r2);
    }

    public String format(Calendar r2) {
        return this.printer.format(r2);
    }

    public String format(Date r2) {
        return this.printer.format(r2);
    }

    public StringBuffer format(long r2, StringBuffer r4) {
        return this.printer.format(r2, r4);
    }

    @Override // java.text.Format
    public StringBuffer format(Object r2, StringBuffer r3, FieldPosition r4) {
        return this.printer.format(r2, r3, r4);
    }

    public StringBuffer format(Calendar r2, StringBuffer r3) {
        return this.printer.format(r2, r3);
    }

    public StringBuffer format(Date r2, StringBuffer r3) {
        return this.printer.format(r2, r3);
    }

    public Locale getLocale() {
        return this.printer.getLocale();
    }

    public int getMaxLengthEstimate() {
        return this.printer.getMaxLengthEstimate();
    }

    public String getPattern() {
        return this.printer.getPattern();
    }

    public TimeZone getTimeZone() {
        return this.printer.getTimeZone();
    }

    public int hashCode() {
        return this.printer.hashCode();
    }

    public Date parse(String r2) throws ParseException {
        return this.parser.parse(r2);
    }

    public Date parse(String r2, ParsePosition r3) {
        return this.parser.parse(r2, r3);
    }

    @Override // java.text.Format
    public Object parseObject(String r2, ParsePosition r3) {
        return this.parser.parseObject(r2, r3);
    }

    public String toString() {
        return "FastDateFormat[" + this.printer.getPattern() + "," + this.printer.getLocale() + "," + this.printer.getTimeZone().getID() + "]";
    }
}
