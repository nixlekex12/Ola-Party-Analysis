package org.chromium.net.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicLong;
import org.chromium.net.e0;

/* JADX INFO: loaded from: classes10.dex */
public final class n extends e0 {
    private final List<String> a;
    private final int b;
    private final String c;
    private final boolean d;
    private final String e;
    private final String f;
    private final AtomicLong g;
    private final a h;
    private String i;

    public static final class a extends e0.a {
        private final List<Map.Entry<String, String>> a;
        private Map<String, List<String>> b;

        a(List<Map.Entry<String, String>> r1) {
            this.a = r1;
        }

        public List<Map.Entry<String, String>> a() {
            return this.a;
        }

        public Map<String, List<String>> b() {
            Map<String, List<String>> r0 = this.b;
            if (r0 == null) goto L5;
            return r0;
        L5:
            TreeMap r1 = new TreeMap(String.CASE_INSENSITIVE_ORDER);
            Iterator<Map.Entry<String, String>> r2 = this.a.iterator();
        L7:
            if (r2.hasNext() == false) goto L12;
            Map.Entry<String, String> r3 = r2.next();
            ArrayList r4 = new ArrayList();
            if (r1.containsKey(r3.getKey()) == false) goto L11;
            r4.addAll((Collection) r1.get(r3.getKey()));
        L11:
            r4.add(r3.getValue());
            r1.put(r3.getKey(), Collections.unmodifiableList(r4));
            goto L7
        L12:
            Map<String, List<String>> r5 = Collections.unmodifiableMap(r1);
            this.b = r5;
            return r5;
        }
    }

    public n(List<String> r12, int r13, String r14, List<Map.Entry<String, String>> r15, boolean r16, String r17, String r18, long r19) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, null);
    }

    public n(List<String> r1, int r2, String r3, List<Map.Entry<String, String>> r4, boolean r5, String r6, String r7, long r8, String r10) {
        this.a = Collections.unmodifiableList(r1);
        this.b = r2;
        this.c = r3;
        this.h = new a(Collections.unmodifiableList(r4));
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = new AtomicLong(r8);
        this.i = r10;
    }

    @Override // org.chromium.net.e0
    public Map<String, List<String>> a() {
        return this.h.b();
    }

    @Override // org.chromium.net.e0
    public List<Map.Entry<String, String>> b() {
        return this.h.a();
    }

    @Override // org.chromium.net.e0
    public int c() {
        return this.b;
    }

    @Override // org.chromium.net.e0
    public String d() {
        return this.c;
    }

    @Override // org.chromium.net.e0
    public String e() {
        return this.e;
    }

    @Override // org.chromium.net.e0
    public long f() {
        return this.g.get();
    }

    @Override // org.chromium.net.e0
    public String g() {
        return this.i;
    }

    @Override // org.chromium.net.e0
    public boolean h() {
        return this.d;
    }

    public String i() {
        return this.f;
    }

    public String j() {
        List<String> r0 = this.a;
        return r0.get(r0.size() - 1);
    }

    public List<String> k() {
        return this.a;
    }

    public void l(long r2) {
        this.g.set(r2);
    }

    public void m(String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.equals("") == true) goto L9;
        this.i = r2;
        return;
    }

    public String toString() {
        return String.format(Locale.ROOT, "UrlResponseInfo@[%s][%s]: urlChain = %s, httpStatus = %d %s, headers = %s, wasCached = %b, negotiatedProtocol = %s, proxyServer= %s, receivedByteCount = %d", new Object[]{Integer.toHexString(System.identityHashCode(this)), j(), k().toString(), Integer.valueOf(c()), d(), b().toString(), Boolean.valueOf(h()), e(), i(), Long.valueOf(f())});
    }
}
