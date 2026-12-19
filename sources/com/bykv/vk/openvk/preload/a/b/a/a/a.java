package com.bykv.vk.openvk.preload.a.b.a.a;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    private static final TimeZone a = null;

    static {
        a = TimeZone.getTimeZone("UTC");
    }

    private static int a(String r2, int r3) {
    L3:
        if (r3 >= r2.length()) goto L12;
        char r0 = r2.charAt(r3);
        if (r0 < '0') goto L10;
        if (r0 > '9') goto L10;
        r3 = r3 + 1;
    L10:
        return r3;
    L12:
        return r2.length();
    }

    private static int a(String r5, int r6, int r7) throws NumberFormatException {
        if (r6 < 0) goto L23;
        if (r7 > r5.length()) goto L23;
        if (r6 > r7) goto L23;
        if (r6 >= r7) goto L13;
        int r0 = r6 + 1;
        int r3 = Character.digit(r5.charAt(r6), 10);
        if (r3 < 0) goto L12;
        int r4 = -r3;
    L14:
        if (r0 >= r7) goto L21;
        int r8 = r0 + 1;
        int r1 = Character.digit(r5.charAt(r0), 10);
        if (r1 < 0) goto L19;
        r4 = (r4 * 10) - r1;
        r0 = r8;
        goto L14
    L19:
        throw new NumberFormatException("Invalid number: " + r5.substring(r6, r7));
    L21:
        return -r4;
    L12:
        throw new NumberFormatException("Invalid number: " + r5.substring(r6, r7));
    L13:
        r0 = r6;
        r4 = 0;
    L23:
        throw new NumberFormatException(r5);
    }

    public static Date a(String r17, ParsePosition r18) throws ParseException {
        int r0 = r18.getIndex();     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r3 = r0 + 4;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r1 = a(r17, r0, r3);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        if (a(r17, r3, '-') == false) goto L6;
        r3 = r3 + 1;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
    L6:
        int r5 = r3 + 2;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r4 = a(r17, r3, r5);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        if (a(r17, r5, '-') == false) goto L9;
        r5 = r5 + 1;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
    L9:
        int r6 = r5 + 2;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r7 = a(r17, r5, r6);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        boolean r8 = a(r17, r6, 'T');     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        if (r8 == true) goto L16;
        if (r17.length() > r6) goto L16;
        GregorianCalendar r9 = new GregorianCalendar(r1, r4 - 1, r7);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        r18.setIndex(r6);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        return r9.getTime();
    L16:
        if (r8 == false) goto L45;
        int r10 = r6 + 1;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r11 = r10 + 2;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r12 = a(r17, r10, r11);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        if (a(r17, r11, ':') == false) goto L20;
        r11 = r11 + 1;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
    L20:
        int r14 = r11 + 2;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r13 = a(r17, r11, r14);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        if (a(r17, r14, ':') == false) goto L24;
        r14 = r14 + 1;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
    L24:
        if (r17.length() <= r14) goto L44;
        char r15 = r17.charAt(r14);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        if (r15 == 'Z') goto L44;
        if (r15 == '+') goto L44;
        if (r15 == '-') goto L44;
        int r16 = r14 + 2;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r19 = a(r17, r14, r16);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        if (r19 <= 59) goto L35;
        if (r19 >= 63) goto L35;
        r19 = 59;
    L35:
        if (a(r17, r16, '.') == false) goto L43;
        int r110 = r16 + 1;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r111 = a(r17, r110 + 1);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r112 = Math.min(r111, r110 + 3);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r113 = a(r17, r110, r112);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r114 = r112 - r110;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        if (r114 == 1) goto L41;
        if (r114 != 2) goto L42;
        r113 = r113 * 10;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
    L42:
        int r115 = r13;
        int r116 = r113;
        int r20 = r12;
        r6 = r111;
    L48:
        if (r17.length() <= r6) goto L78;
        char r117 = r17.charAt(r6);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        if (r117 != 'Z') goto L52;
        TimeZone r21 = a;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        int r22 = r6 + 1;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
    L75:
        GregorianCalendar r23 = new GregorianCalendar(r21);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        r23.setLenient(false);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        r23.set(1, r1);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        r23.set(2, r4 - 1);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        r23.set(5, r7);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        r23.set(11, r20);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        r23.set(12, r115);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        r23.set(13, r19);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        r23.set(14, r116);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        r18.setIndex(r22);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        return r23.getTime();
    L52:
        if (r117 == '+') goto L57;
        if (r117 == '-') goto L57;
        throw new IndexOutOfBoundsException("Invalid time zone indicator '" + r117 + "'");     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
    L57:
        String r24 = r17.substring(r6);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        if (r24.length() >= 5) goto L61;
        r24 = r24 + "00";     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
    L61:
        r22 = r6 + r24.length();     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        if ("+0000".equals(r24) == false) goto L64;
    L74:
        r21 = a;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        goto L75
    L64:
        if ("+00:00".equals(r24) == true) goto L74;
        String r25 = "GMT".concat(r24);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        TimeZone r26 = TimeZone.getTimeZone(r25);     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        String r118 = r26.getID();     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        if (r118.equals(r25) == false) goto L69;
    L73:
        r21 = r26;
        goto L75
    L69:
        if (r118.replace(":", "").equals(r25) == true) goto L73;
        throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + r25 + " given, resolves to " + r26.getID());     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
    L78:
        throw new IllegalArgumentException("No time zone indicator");     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
    L41:
        r113 = r113 * 100;     // Catch: Throwable -> L79 NumberFormatException -> L81 IndexOutOfBoundsException -> L83
        goto L42
    L43:
        r115 = r13;
        r20 = r12;
        r6 = r16;
        r116 = 0;
    L44:
        r115 = r13;
        r116 = 0;
        r20 = r12;
        r6 = r14;
    L46:
        r19 = 0;
        goto L48
    L45:
        r20 = 0;
        r115 = 0;
        r116 = 0;
    L79:
        e = move-exception;
        if (r17 != null) goto L86;
        String r2 = null;
    L87:
        String r27 = e.getMessage();
        if (r27 != null) goto L90;
    L91:
        r27 = "(" + e.getClass().getName() + ")";
    L92:
        ParseException r28 = new ParseException("Failed to parse date [" + r2 + "]: " + r27, r18.getIndex());
        r28.initCause(e);
        throw r28;
    L90:
        if (r27.isEmpty() == false) goto L92;
    L86:
        r2 = "\"" + r17 + '\"';
        goto L87
    }

    private static boolean a(String r1, int r2, char r3) {
        if (r2 < r1.length()) goto L5;
        return false;
    L5:
        if (r1.charAt(r2) != r3) goto L10;
        return true;
    L10:
        return false;
    }
}
