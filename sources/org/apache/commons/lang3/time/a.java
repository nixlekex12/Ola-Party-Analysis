package org.apache.commons.lang3.time;

import java.text.DateFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes10.dex */
abstract class a<F extends Format> {
    private static final ConcurrentMap<C2818a, String> b = null;
    private final ConcurrentMap<C2818a, F> a;

    /* JADX INFO: renamed from: org.apache.commons.lang3.time.a$a, reason: collision with other inner class name */
    private static class C2818a {
        private final Object[] a;
        private int b;

        public C2818a(Object... r1) {
            this.a = r1;
        }

        public boolean equals(Object r2) {
            return Arrays.equals(this.a, ((C2818a) r2).a);
        }

        public int hashCode() {
            if (this.b != 0) goto L12;
            Object[] r0 = this.a;
            int r1 = r0.length;
            int r2 = 0;
            int r3 = 0;
        L5:
            if (r2 >= r1) goto L10;
            Object r4 = r0[r2];
            if (r4 == null) goto L9;
            r3 = (r3 * 7) + r4.hashCode();
        L9:
            r2 = r2 + 1;
            goto L5
        L10:
            this.b = r3;
        L12:
            return this.b;
        }
    }

    static {
        b = new ConcurrentHashMap(7);
    }

    a() {
        this.a = new ConcurrentHashMap(7);
    }

    private F d(Integer r1, Integer r2, TimeZone r3, Locale r4) {
        if (r4 != null) goto L5;
        r4 = Locale.getDefault();
    L5:
        return (F) f(g(r1, r2, r4), r3, r4);
    }

    static String g(Integer r3, Integer r4, Locale r5) {
        C2818a r0 = new C2818a(new Object[]{r3, r4, r5});
        ConcurrentMap<C2818a, String> r1 = b;
        String r2 = r1.get(r0);
        if (r2 == null) goto L16;
        return r2;
    L16:
        if (r3 != null) goto L6;
        DateFormat r6 = DateFormat.getTimeInstance(r4.intValue(), r5);     // Catch: ClassCastException -> L13
    L9:
        String r7 = ((SimpleDateFormat) r6).toPattern();     // Catch: ClassCastException -> L13
        String r8 = r1.putIfAbsent(r0, r7);     // Catch: ClassCastException -> L13
        if (r8 == null) goto L19;
        return r8;
    L19:
        return r7;
    L6:
        if (r4 != null) goto L8;
        r6 = DateFormat.getDateInstance(r3.intValue(), r5);     // Catch: ClassCastException -> L13
        goto L9
    L8:
        r6 = DateFormat.getDateTimeInstance(r3.intValue(), r4.intValue(), r5);     // Catch: ClassCastException -> L13
    L14:
        throw new IllegalArgumentException("No date time pattern for locale: " + r5);
    }

    protected abstract F a(String r1, TimeZone r2, Locale r3);

    F b(int r2, TimeZone r3, Locale r4) {
        return (F) d(Integer.valueOf(r2), null, r3, r4);
    }

    F c(int r1, int r2, TimeZone r3, Locale r4) {
        return (F) d(Integer.valueOf(r1), Integer.valueOf(r2), r3, r4);
    }

    public F e() {
        return (F) c(3, 3, TimeZone.getDefault(), Locale.getDefault());
    }

    public F f(String r4, TimeZone r5, Locale r6) {
        if (r4 == null) goto L14;
        if (r5 != null) goto L5;
        r5 = TimeZone.getDefault();
    L5:
        if (r6 != null) goto L7;
        r6 = Locale.getDefault();
    L7:
        C2818a r0 = new C2818a(new Object[]{r4, r5, r6});
        F r1 = this.a.get(r0);
        if (r1 != null) goto L15;
        F r2 = (F) a(r4, r5, r6);
        F r7 = this.a.putIfAbsent(r0, r2);
        if (r7 != null) goto L12;
        return r2;
    L12:
        return r7;
    L15:
        return r1;
    L14:
        throw new NullPointerException("pattern must not be null");
    }

    F h(int r2, TimeZone r3, Locale r4) {
        return (F) d(null, Integer.valueOf(r2), r3, r4);
    }
}
