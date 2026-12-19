package com.bumptech.glide.load.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j implements h {
    private final Map<String, List<i>> c;
    private volatile Map<String, String> d;

    public static final class a {
        private static final String d = null;
        private static final Map<String, List<i>> e = null;
        private boolean a;
        private Map<String, List<i>> b;
        private boolean c;

        static {
            String r0 = b();
            d = r0;
            HashMap r1 = new HashMap(2);
            if (TextUtils.isEmpty(r0) == true) goto L5;
            r1.put("User-Agent", Collections.singletonList(new b(r0)));
        L5:
            e = Collections.unmodifiableMap(r1);
        }

        public a() {
            this.a = true;
            this.b = e;
            this.c = true;
        }

        @VisibleForTesting
        static String b() {
            String r0 = System.getProperty("http.agent");
            if (TextUtils.isEmpty(r0) == false) goto L5;
            return r0;
        L5:
            int r1 = r0.length();
            StringBuilder r2 = new StringBuilder(r0.length());
            int r3 = 0;
        L6:
            if (r3 >= r1) goto L17;
            char r4 = r0.charAt(r3);
            if (r4 > 31) goto L12;
            if (r4 == '\t') goto L12;
        L14:
            r4 = '?';
        L15:
            r2.append(r4);
            r3 = r3 + 1;
        L12:
            if (r4 >= 127) goto L14;
        L17:
            return r2.toString();
        }

        public j a() {
            this.a = true;
            return new j(this.b);
        }
    }

    static final class b implements i {

        @NonNull
        private final String a;

        b(@NonNull String r1) {
            this.a = r1;
        }

        @Override // com.bumptech.glide.load.model.i
        public String a() {
            return this.a;
        }

        public boolean equals(Object r2) {
            if ((r2 instanceof b) == true) goto L5;
            return false;
        L5:
            return this.a.equals(((b) r2).a);
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        public String toString() {
            return "StringHeaderFactory{value='" + this.a + "'}";
        }
    }

    j(Map<String, List<i>> r1) {
        this.c = Collections.unmodifiableMap(r1);
    }

    @NonNull
    private String a(@NonNull List<i> r6) {
        StringBuilder r0 = new StringBuilder();
        int r1 = r6.size();
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L11;
        String r3 = r6.get(r2).a();
        if (TextUtils.isEmpty(r3) == true) goto L9;
        r0.append(r3);
        if (r2 == (r6.size() - 1)) goto L9;
        r0.append(',');
    L9:
        r2 = r2 + 1;
        goto L3
    L11:
        return r0.toString();
    }

    private Map<String, String> b() {
        HashMap r0 = new HashMap();
        Iterator<Map.Entry<String, List<i>>> r1 = this.c.entrySet().iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Map.Entry<String, List<i>> r2 = r1.next();
        String r3 = a(r2.getValue());
        if (TextUtils.isEmpty(r3) == true) goto L4;
        r0.put(r2.getKey(), r3);
        goto L4
    L8:
        return r0;
    }

    public boolean equals(Object r2) {
        if ((r2 instanceof j) == true) goto L5;
        return false;
    L5:
        return this.c.equals(((j) r2).c);
    }

    @Override // com.bumptech.glide.load.model.h
    public Map<String, String> getHeaders() {
        if (this.d != null) goto L14;
        monitor-enter(this);
    L10:
        th = move-exception;
        throw th;
    L6:
        if (this.d != null) goto L8;
        this.d = Collections.unmodifiableMap(b());     // Catch: Throwable -> L10
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
    L14:
        return this.d;
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "LazyHeaders{headers=" + this.c + '}';
    }
}
