package com.yy.mobile.http;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public interface c {

    public static class a {
        public byte[] a;
        public String b;
        public long c;
        public long d;
        public long e;
        public Map<String, String> f;

        public a() {
            this.f = Collections.emptyMap();
        }

        public boolean a() {
            if (this.d >= System.currentTimeMillis()) goto L5;
            return true;
        L5:
            return false;
        }

        public boolean b() {
            if (this.e >= System.currentTimeMillis()) goto L5;
            return true;
        L5:
            return false;
        }

        public String toString() {
            return "Entry{data length=" + this.a.length + ", etag='" + this.b + "', serverDate=" + this.c + ", ttl=" + this.d + ", softTtl=" + this.e + ", responseHeaders=" + this.f + '}';
        }
    }

    void a(String r1, a r2);

    a get(String r1);
}
