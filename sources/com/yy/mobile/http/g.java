package com.yy.mobile.http;

import com.facebook.ads.AdError;
import java.lang.ref.SoftReference;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes10.dex */
class g {
    private static final String[] a = null;
    private static final Date b = null;
    public static final TimeZone c = null;

    static final class a {
        private static final ThreadLocal<SoftReference<Map<String, SimpleDateFormat>>> a = null;

        /* JADX INFO: renamed from: com.yy.mobile.http.g$a$a, reason: collision with other inner class name */
        class C2675a extends ThreadLocal<SoftReference<Map<String, SimpleDateFormat>>> {
            C2675a() {
            }

            protected SoftReference<Map<String, SimpleDateFormat>> a() {
                return new SoftReference(new HashMap());
            }

            @Override // java.lang.ThreadLocal
            protected /* bridge */ /* synthetic */ SoftReference<Map<String, SimpleDateFormat>> initialValue() {
                return a();
            }
        }

        static {
            a = new C2675a();
        }

        public static SimpleDateFormat a(String r3) {
            ThreadLocal<SoftReference<Map<String, SimpleDateFormat>>> r0 = a;
            Map<String, SimpleDateFormat> r1 = r0.get().get();
            if (r1 != null) goto L5;
            r1 = new HashMap();
            r0.set(new SoftReference(r1));
        L5:
            SimpleDateFormat r2 = r1.get(r3);
            if (r2 != null) goto L9;
            SimpleDateFormat r4 = new SimpleDateFormat(r3, Locale.US);
            r4.setTimeZone(TimeZone.getTimeZone("GMT"));
            r1.put(r3, r4);
            return r4;
        L9:
            return r2;
        }
    }

    static {
        a = new String[]{"EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE, dd MMM yyyy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy"};
        TimeZone r0 = TimeZone.getTimeZone("GMT");
        c = r0;
        Calendar r8 = Calendar.getInstance();
        r8.setTimeZone(r0);
        r8.set(AdError.SERVER_ERROR_CODE, 0, 1, 0, 0, 0);
        r8.set(14, 0);
        b = r8.getTime();
    }

    public static String a(Date r1) {
        return b(r1, "EEE, dd MMM yyyy HH:mm:ss zzz");
    }

    public static String b(Date r0, String r1) {
        if (r0 == null) goto L9;
        if (r1 == null) goto L7;
        return a.a(r1).format(r0);
    L7:
        throw new IllegalArgumentException("pattern is null");
    L9:
        throw new IllegalArgumentException("date is null");
    }

    public static Date c(String r1) throws DateParseException {
        return e(r1, null, null);
    }

    public static Date d(String r1, String[] r2) throws DateParseException {
        return e(r1, r2, null);
    }

    public static Date e(String r3, String[] r4, Date r5) throws DateParseException {
        if (r3 == null) goto L23;
        if (r4 != null) goto L5;
        r4 = a;
    L5:
        if (r5 != null) goto L8;
        r5 = b;
    L8:
        if (r3.length() > 1) goto L10;
    L14:
        int r0 = r4.length;
        int r1 = 0;
    L15:
        if (r1 >= r0) goto L21;
        SimpleDateFormat r2 = a.a(r4[r1]);
        r2.set2DigitYearStart(r5);
        return r2.parse(r3);
    L19:
        r1 = r1 + 1;
        goto L15
    L21:
        throw new DateParseException("Unable to parse the date " + r3);
    L10:
        if (r3.startsWith("'") == false) goto L14;
        if (r3.endsWith("'") == false) goto L14;
        r3 = r3.substring(1, r3.length() - 1);
        goto L14
    L23:
        throw new IllegalArgumentException("dateValue is null");
    }
}
