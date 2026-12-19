package com.yy.hago.cronet;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes5.dex */
public final class i {
    private final String[] a;

    public static final class a {
        final List<String> a;

        public a() {
            this.a = new ArrayList(20);
        }

        public a a(String r1, String r2) {
            i.a(r1);
            i.b(r2, r1);
            return b(r1, r2);
        }

        a b(String r2, String r3) {
            this.a.add(r2);
            this.a.add(r3.trim());
            return this;
        }

        public i c() {
            return new i(this);
        }

        public a d(String r3) {
            int r0 = 0;
        L4:
            if (r0 >= this.a.size()) goto L9;
            if (r3.equalsIgnoreCase(this.a.get(r0)) == false) goto L8;
            this.a.remove(r0);
            this.a.remove(r0);
            r0 = r0 - 2;
        L8:
            r0 = r0 + 2;
            goto L4
        L9:
            return this;
        }
    }

    i(a r2) {
        List<String> r3 = r2.a;
        this.a = (String[]) r3.toArray(new String[r3.size()]);
    }

    static void a(String r5) {
        if (r5 == null) goto L18;
        if (r5.isEmpty() == true) goto L16;
        int r0 = r5.length();
        int r2 = 0;
    L6:
        if (r2 >= r0) goto L14;
        char r3 = r5.charAt(r2);
        if (r3 <= ' ') goto L13;
        if (r3 >= 127) goto L13;
        r2 = r2 + 1;
    L13:
        throw new IllegalArgumentException(t.c("Unexpected char %#04x at %d in header name: %s", new Object[]{Integer.valueOf(r3), Integer.valueOf(r2), r5}));
    L14:
        return;
    L16:
        throw new IllegalArgumentException("name is empty");
    L18:
        throw new NullPointerException("name == null");
    }

    static void b(String r5, String r6) {
        if (r5 == null) goto L16;
        int r0 = r5.length();
        int r2 = 0;
    L4:
        if (r2 >= r0) goto L14;
        char r3 = r5.charAt(r2);
        if (r3 > 31) goto L10;
        if (r3 == '\t') goto L10;
    L13:
        throw new IllegalArgumentException(t.c("Unexpected char %#04x at %d in %s value: %s", new Object[]{Integer.valueOf(r3), Integer.valueOf(r2), r6, r5}));
    L10:
        if (r3 >= 127) goto L13;
        r2 = r2 + 1;
        goto L4
    L14:
        return;
    L16:
        throw new NullPointerException("value for name " + r6 + " == null");
    }

    private static String d(String[] r2, String r3) {
        int r0 = r2.length - 2;
    L3:
        if (r0 < 0) goto L9;
        if (r3.equalsIgnoreCase(r2[r0]) == true) goto L7;
        r0 = r0 - 2;
        goto L3
    L7:
        return r2[r0 + 1];
    L9:
        return null;
    }

    @Nullable
    public String c(String r2) {
        return d(this.a, r2);
    }

    public String e(int r2) {
        return this.a[r2 * 2];
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof i) == true) goto L5;
    L7:
        return false;
    L5:
        if (Arrays.equals(((i) r2).a, this.a) == false) goto L7;
        return true;
    }

    public a f() {
        a r0 = new a();
        Collections.addAll(r0.a, this.a);
        return r0;
    }

    public int g() {
        return this.a.length / 2;
    }

    public Map<String, List<String>> h() {
        TreeMap r0 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        int r1 = g();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        String r3 = e(r2).toLowerCase(Locale.US);
        List r4 = (List) r0.get(r3);
        if (r4 != null) goto L7;
        r4 = new ArrayList(2);
        r0.put(r3, r4);
    L7:
        r4.add(i(r2));
        r2 = r2 + 1;
        goto L3
    L8:
        return r0;
    }

    public int hashCode() {
        return Arrays.hashCode(this.a);
    }

    public String i(int r2) {
        return this.a[(r2 * 2) + 1];
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        int r1 = g();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L6;
        r0.append(e(r2));
        r0.append(": ");
        r0.append(i(r2));
        r0.append("\n");
        r2 = r2 + 1;
        goto L3
    L6:
        return r0.toString();
    }
}
