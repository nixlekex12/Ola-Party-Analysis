package com.yy.hiidostatis.defs.controller;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import okhttp3.Dns;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    @NonNull
    private static com.yy.hiidostatis.api.dns.a a;

    static class a implements com.yy.hiidostatis.api.dns.a {
        a() {
        }

        @Override // com.yy.hiidostatis.api.dns.a
        @NonNull
        public List<String> lookup(@NonNull String r3) {
            List<InetAddress> r4 = Dns.SYSTEM.lookup(r3);     // Catch: UnknownHostException -> L8
            ArrayList r0 = new ArrayList(r4.size());     // Catch: UnknownHostException -> L8
            Iterator<InetAddress> r5 = r4.iterator();     // Catch: UnknownHostException -> L8
        L4:
            if (r5.hasNext() == false) goto L7;
            r0.add(r5.next().getHostAddress());     // Catch: UnknownHostException -> L8
        L7:
            return r0;
        L9:
            return Collections.emptyList();
        }
    }

    static {
        a = new a();
    }

    public static synchronized List<String> a(@NonNull String r4) {
        monitor-enter(f.class);
        List<String> r5 = a.lookup(r4);     // Catch: Throwable -> L7 Exception -> L9
        monitor-exit(f.class);
        return r5;
    L9:
        e = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("DnsManager", "lookup exception: " + e, new Object[0]);     // Catch: Throwable -> L7
        return Collections.emptyList();
    L7:
        th = move-exception;
        throw th;
    }

    public static synchronized void b(@Nullable com.yy.hiidostatis.api.dns.a r1) {
        monitor-enter(f.class);
        if (r1 != null) goto L13;
        monitor-exit(f.class);
        return;
    L13:
        a = r1;     // Catch: Throwable -> L10
        monitor-exit(f.class);
        return;
    L10:
        th = move-exception;
        throw th;
    }
}
