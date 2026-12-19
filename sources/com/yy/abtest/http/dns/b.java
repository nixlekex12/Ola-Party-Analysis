package com.yy.abtest.http.dns;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Dns;

/* JADX INFO: loaded from: classes5.dex */
public class b implements Dns {
    private static b a;

    static {
    }

    private b() {
    }

    public static b a() {
        if (a != null) goto L6;
        a = new b();
    L6:
        return a;
    }

    @Override // okhttp3.Dns
    public List<InetAddress> lookup(String r4) throws UnknownHostException {
        System.currentTimeMillis();
        List<String> r0 = a.c().a(r4);     // Catch: IllegalArgumentException -> L14
        if (r0 == null) goto L13;
        if (r0.size() <= 0) goto L13;
        ArrayList r5 = new ArrayList();     // Catch: IllegalArgumentException -> L14
        int r1 = 0;
    L9:
        if (r1 >= r0.size()) goto L11;
        r5.add(InetAddress.getByName(r0.get(r1)));     // Catch: IllegalArgumentException -> L14
        r1 = r1 + 1;     // Catch: IllegalArgumentException -> L14
        goto L9
    L11:
        return r5;
    L13:
        return Dns.SYSTEM.lookup(r4);
    L14:
        e = move-exception;
        throw new UnknownHostException(e.getMessage());
    }
}
