package org.apache.commons.lang3.text;

import java.text.Format;
import java.text.MessageFormat;
import java.text.ParsePosition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.e;

/* JADX INFO: loaded from: classes10.dex */
public class ExtendedMessageFormat extends MessageFormat {
    private static final long serialVersionUID = -2362048321261811743L;
    private final Map<String, ? extends a> registry;
    private String toPattern;

    public ExtendedMessageFormat(String r2) {
        this(r2, Locale.getDefault());
    }

    public ExtendedMessageFormat(String r2, Locale r3) {
        this(r2, r3, null);
    }

    public ExtendedMessageFormat(String r2, Locale r3, Map<String, ? extends a> r4) {
        super("");
        setLocale(r3);
        this.registry = r4;
        applyPattern(r2);
    }

    public ExtendedMessageFormat(String r2, Map<String, ? extends a> r3) {
        this(r2, Locale.getDefault(), r3);
    }

    private StringBuilder appendQuotedString(String r9, ParsePosition r10, StringBuilder r11, boolean r12) {
        int r0 = r10.getIndex();
        char[] r1 = r9.toCharArray();
        if (r12 == true) goto L5;
    L11:
        int r4 = r10.getIndex();
        int r5 = r0;
    L13:
        if (r4 >= r9.length()) goto L26;
        if (r12 == true) goto L16;
    L18:
        char r6 = r1[r10.getIndex()];
        next(r10);
        if (r6 != '\'') goto L20;
        if (r11 == null) goto L32;
        r11.append(r1, r5, r10.getIndex() - r5);
        return r11;
    L32:
        return null;
    L20:
        r4 = r4 + 1;
        goto L13
    L16:
        if (r9.substring(r4).startsWith("''") == false) goto L18;
        r11.append(r1, r5, r10.getIndex() - r5);
        r11.append('\'');
        r10.setIndex(r4 + 2);
        r5 = r10.getIndex();
        goto L20
    L26:
        throw new IllegalArgumentException("Unterminated quoted string at position " + r0);
    L5:
        if (r1[r0] != '\'') goto L11;
        next(r10);
        if (r11 == null) goto L31;
        r11.append('\'');
        return r11;
    L31:
        return null;
    }

    private boolean containsElements(Collection<?> r3) {
        if (r3 != null) goto L5;
    L14:
        return false;
    L5:
        if (r3.isEmpty() == true) goto L14;
        Iterator<?> r4 = r3.iterator();
    L9:
        if (r4.hasNext() == false) goto L14;
        if (r4.next() == null) goto L9;
        return true;
    }

    private Format getFormat(String r4) {
        if (this.registry == null) goto L12;
        int r0 = r4.indexOf(44);
        if (r0 <= 0) goto L7;
        String r2 = r4.substring(0, r0).trim();
        String r1 = r4.substring(r0 + 1).trim();
        r4 = r2;
    L8:
        a r3 = this.registry.get(r4);
        if (r3 == null) goto L12;
        return r3.a(r4, r1, getLocale());
    L7:
        r1 = null;
    L12:
        return null;
    }

    private void getQuotedString(String r2, ParsePosition r3, boolean r4) {
        appendQuotedString(r2, r3, null, r4);
    }

    private String insertFormats(String r8, ArrayList<String> r9) {
        if (containsElements(r9) == true) goto L5;
        return r8;
    L5:
        StringBuilder r0 = new StringBuilder(r8.length() * 2);
        ParsePosition r1 = new ParsePosition(0);
        int r3 = -1;
        int r4 = 0;
    L7:
        if (r1.getIndex() >= r8.length()) goto L24;
        char r5 = r8.charAt(r1.getIndex());
        if (r5 != '\'') goto L11;
        appendQuotedString(r8, r1, r0, false);
        goto L7
    L11:
        if (r5 != '{') goto L13;
        r4 = r4 + 1;
        r0.append('{');
        r0.append(readArgumentIndex(r8, next(r1)));
        if (r4 != 1) goto L7;
        r3 = r3 + 1;
        String r6 = r9.get(r3);
        if (r6 == null) goto L7;
        r0.append(',');
        r0.append(r6);
        goto L7
    L13:
        if (r5 != '}') goto L16;
        r4 = r4 - 1;
    L16:
        r0.append(r5);
        next(r1);
        goto L7
    L24:
        return r0.toString();
    }

    private ParsePosition next(ParsePosition r2) {
        r2.setIndex(r2.getIndex() + 1);
        return r2;
    }

    private String parseFormatDescription(String r6, ParsePosition r7) {
        int r0 = r7.getIndex();
        seekNonWs(r6, r7);
        int r1 = r7.getIndex();
        int r2 = 1;
    L4:
        if (r7.getIndex() >= r6.length()) goto L20;
        char r3 = r6.charAt(r7.getIndex());
        if (r3 != '\'') goto L8;
        getQuotedString(r6, r7, false);
    L18:
        next(r7);
        goto L4
    L8:
        if (r3 != '{') goto L10;
        r2 = r2 + 1;
        goto L18
    L10:
        if (r3 != '}') goto L18;
        r2 = r2 - 1;
        if (r2 != 0) goto L18;
        return r6.substring(r1, r7.getIndex());
    L20:
        throw new IllegalArgumentException("Unterminated format element at position " + r0);
    }

    private int readArgumentIndex(String r8, ParsePosition r9) {
        int r0 = r9.getIndex();
        seekNonWs(r8, r9);
        StringBuilder r1 = new StringBuilder();
        boolean r2 = false;
    L3:
        if (r2 == true) goto L20;
        if (r9.getIndex() >= r8.length()) goto L20;
        char r3 = r8.charAt(r9.getIndex());
        if (Character.isWhitespace(r3) == false) goto L12;
        seekNonWs(r8, r9);
        r3 = r8.charAt(r9.getIndex());
        if (r3 == ',') goto L12;
        if (r3 == '}') goto L12;
        r2 = true;
    L19:
        next(r9);
    L12:
        if (r3 == ',') goto L15;
        if (r3 == '}') goto L15;
    L18:
        boolean r4 = !Character.isDigit(r3);
        r1.append(r3);
        r2 = r4;
    L15:
        if (r1.length() <= 0) goto L18;
        return Integer.parseInt(r1.toString());
    L20:
        if (r2 == false) goto L24;
        throw new IllegalArgumentException("Invalid format argument index at position " + r0 + ": " + r8.substring(r0, r9.getIndex()));
    L24:
        throw new IllegalArgumentException("Unterminated format element at position " + r0);
    }

    private void seekNonWs(String r4, ParsePosition r5) {
        char[] r0 = r4.toCharArray();
    L3:
        int r1 = b.f().c(r0, r5.getIndex());
        r5.setIndex(r5.getIndex() + r1);
        if (r1 <= 0) goto L7;
        if (r5.getIndex() < r4.length()) goto L3;
        return;
    }

    @Override // java.text.MessageFormat
    public final void applyPattern(String r14) {
        if (this.registry != null) goto L6;
        super.applyPattern(r14);
        this.toPattern = super.toPattern();
        return;
    L6:
        ArrayList r0 = new ArrayList();
        ArrayList<String> r1 = new ArrayList();
        StringBuilder r2 = new StringBuilder(r14.length());
        int r4 = 0;
        ParsePosition r3 = new ParsePosition(0);
        char[] r5 = r14.toCharArray();
        int r6 = 0;
    L8:
        if (r3.getIndex() >= r14.length()) goto L38;
        char r7 = r5[r3.getIndex()];
        boolean r9 = true;
        if (r7 != '\'') goto L12;
        appendQuotedString(r14, r3, r2, true);
        goto L8
    L12:
        if (r7 != '{') goto L34;
        r6 = r6 + 1;
        seekNonWs(r14, r3);
        int r8 = r3.getIndex();
        int r10 = readArgumentIndex(r14, next(r3));
        r2.append('{');
        r2.append(r10);
        seekNonWs(r14, r3);
        String r11 = null;
        if (r5[r3.getIndex()] != ',') goto L19;
        String r12 = parseFormatDescription(r14, next(r3));
        Format r13 = getFormat(r12);
        if (r13 != null) goto L20;
        r2.append(',');
        r2.append(r12);
    L20:
        r0.add(r13);
        if (r13 == null) goto L24;
        r11 = r12;
    L24:
        r1.add(r11);
        if (r0.size() != r6) goto L27;
        boolean r15 = true;
    L28:
        e.a(r15);
        if (r1.size() == r6) goto L32;
        r9 = false;
    L32:
        e.a(r9);
        if (r5[r3.getIndex()] == '}') goto L34;
        throw new IllegalArgumentException("Unreadable format element at position " + r8);
    L27:
        r15 = false;
        goto L28
    L19:
        r12 = null;
        r13 = null;
    L34:
        r2.append(r5[r3.getIndex()]);
        next(r3);
        goto L8
    L38:
        super.applyPattern(r2.toString());
        this.toPattern = insertFormats(super.toPattern(), r1);
        if (containsElements(r0) == false) goto L59;
        Format[] r16 = getFormats();
        Iterator r17 = r0.iterator();
    L42:
        if (r17.hasNext() == false) goto L47;
        Format r18 = (Format) r17.next();
        if (r18 == null) goto L46;
        r16[r4] = r18;
    L46:
        r4 = r4 + 1;
        goto L42
    L47:
        super.setFormats(r16);
        return;
    }

    @Override // java.text.MessageFormat
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if (super.equals(r5) == true) goto L12;
        return false;
    L12:
        if (ObjectUtils.g(getClass(), r5.getClass()) == false) goto L14;
        return false;
    L14:
        ExtendedMessageFormat r6 = (ExtendedMessageFormat) r5;
        if (ObjectUtils.g(this.toPattern, r6.toPattern) == false) goto L18;
        return false;
    L18:
        if (ObjectUtils.g(this.registry, r6.registry) == false) goto L20;
        return false;
    L20:
        return true;
    }

    @Override // java.text.MessageFormat
    public int hashCode() {
        return (((super.hashCode() * 31) + ObjectUtils.c(this.registry)) * 31) + ObjectUtils.c(this.toPattern);
    }

    @Override // java.text.MessageFormat
    public void setFormat(int r1, Format r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public void setFormatByArgumentIndex(int r1, Format r2) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public void setFormats(Format[] r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public void setFormatsByArgumentIndex(Format[] r1) {
        throw new UnsupportedOperationException();
    }

    @Override // java.text.MessageFormat
    public String toPattern() {
        return this.toPattern;
    }
}
