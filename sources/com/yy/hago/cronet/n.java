package com.yy.hago.cronet;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class n {
    final URL a;
    final String b;
    final i c;

    @Nullable
    final o d;
    final Map<Class<?>, Object> e;
    final Object f;
    final boolean g;
    final int h;
    final int i;
    final boolean j;

    public static class a {

        @Nullable
        URL a;
        String b;
        i.a c;

        @Nullable
        o d;
        int e;
        int f;
        Object g;
        boolean h;
        boolean i;
        Map<Class<?>, Object> j;

        public a() {
            this.e = -1;
            this.f = -1;
            this.i = true;
            this.j = Collections.emptyMap();
            this.b = "GET";
            this.c = new i.a();
        }

        private boolean g(String r2) {
            if (r2.equals("GET") == false) goto L5;
        L7:
            return false;
        L5:
            if (r2.equals("HEAD") == true) goto L7;
            return true;
        }

        private boolean i(String r2) {
            if (r2.equals("POST") == false) goto L5;
        L14:
            return true;
        L5:
            if (r2.equals("PUT") == true) goto L14;
            if (r2.equals("PATCH") == true) goto L14;
            if (r2.equals("PROPPATCH") == true) goto L14;
            if (r2.equals("REPORT") == true) goto L14;
            return false;
        }

        public n a() {
            if (this.a == null) goto L7;
            return new n(this);
        L7:
            throw new IllegalStateException("url == null");
        }

        public a b(int r1) {
            this.e = r1;
            return this;
        }

        public a c(boolean r1) {
            this.h = r1;
            return this;
        }

        public a d(boolean r1) {
            this.i = r1;
            return this;
        }

        public a e(i r1) {
            this.c = r1.f();
            return this;
        }

        public a f(@Nullable String r3, @Nullable o r4) {
            if (TextUtils.isEmpty(r3) == true) goto L20;
            if (r4 != null) goto L7;
        L11:
            if (r4 == null) goto L13;
        L17:
            this.b = r3;
            this.d = r4;
            return this;
        L13:
            if (i(r3) == false) goto L17;
            throw new IllegalArgumentException("method " + r3 + " must have a request body.");
        L7:
            if (g(r3) == true) goto L11;
            throw new IllegalArgumentException("method " + r3 + " must not have a request body.");
        L20:
            throw new IllegalArgumentException("method is null or empty");
        }

        public a h(int r1) {
            this.f = r1;
            return this;
        }

        public <T> a j(Class<? super T> r2, @Nullable T r3) {
            if (r2 == null) goto L11;
            if (r3 != null) goto L6;
            this.j.remove(r2);
        L9:
            return this;
        L6:
            if (this.j.isEmpty() == false) goto L8;
            this.j = new LinkedHashMap();
        L8:
            this.j.put(r2, r2.cast(r3));
            goto L9
        L11:
            throw new NullPointerException("type == null");
        }

        public a k(@Nullable Object r2) {
            return j(Object.class, r2);
        }

        public a l(String r2) throws MalformedURLException {
            if (r2 == null) goto L6;
            return m(new URL(r2));
        L6:
            throw new NullPointerException("url == null");
        }

        public a m(URL r2) {
            if (r2 == null) goto L6;
            this.a = r2;
            return this;
        L6:
            throw new NullPointerException("url == null");
        }
    }

    n(a r2) {
        this.a = r2.a;
        this.b = r2.b;
        this.c = r2.c.c();
        this.d = r2.d;
        this.f = r2.g;
        this.g = r2.h;
        this.e = t.d(r2.j);
        this.h = r2.e;
        this.i = r2.f;
        this.j = r2.i;
    }

    @Nullable
    public o a() {
        return this.d;
    }

    @Nullable
    public String b(String r2) {
        return this.c.c(r2);
    }

    public i c() {
        return this.c;
    }

    public boolean d() {
        return this.j;
    }

    public String e() {
        return this.b;
    }

    @Nullable
    public Object f() {
        return g(Object.class);
    }

    @Nullable
    public <T> T g(Class<? extends T> r2) {
        return r2.cast(this.e.get(r2));
    }

    public URL h() {
        return this.a;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("Request{url=");
        r0.append(this.a);
        r0.append(", method='");
        r0.append(this.b);
        r0.append('\'');
        r0.append(", headers=");
        r0.append(this.c);
        r0.append(", tags=");
        r0.append(this.e);
        r0.append(", tag=");
        r0.append(this.f);
        r0.append(", enableCache=");
        r0.append(this.g);
        r0.append(", connectTimeout=");
        r0.append(this.h);
        r0.append(", readTimeout=");
        r0.append(this.i);
        r0.append(", followRedirects=");
        r0.append(this.j);
        r0.append(", body=");
        if (this.d != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        r0.append('}');
        return r0.toString();
    L5:
        r1 = "exist";
        goto L6
    }
}
