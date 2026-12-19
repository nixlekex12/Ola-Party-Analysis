package com.yy.abtest.http.dns;

import android.content.Context;
import android.util.Log;
import com.yy.abtest.utils.d;
import com.yy.gslbsdk.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private static a c;
    private c a;
    private DnsType b;

    /* JADX INFO: renamed from: com.yy.abtest.http.dns.a$a, reason: collision with other inner class name */
    static /* synthetic */ class C0725a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[DnsType.values().length];
            a = r0;
            r0[DnsType.SYNC.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            a[DnsType.ASYNC.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    static {
    }

    private a() {
        this.b = DnsType.ASYNC;
    }

    public static a c() {
        if (c != null) goto L15;
        monitor-enter(a.class);
    L11:
        th = move-exception;
        throw th;
    L7:
        if (c != null) goto L9;
        c = new a();     // Catch: Throwable -> L11
    L9:
        monitor-exit(a.class);     // Catch: Throwable -> L11
    L15:
        return c;
    }

    public List<String> a(String r6) {
        if (this.a == null) goto L28;
    L23:
        e = move-exception;
        d.b(e.getMessage());
        return null;
    L5:
        if (C0725a.a[this.b.ordinal()] != 1) goto L8;
        this.a.c(r6);     // Catch: Exception -> L23
    L8:
        com.yy.gslbsdk.b r0 = this.a.f(r6, true);     // Catch: Exception -> L23
        if (r0 == null) goto L17;
        String[] r2 = r0.d;     // Catch: Exception -> L23
        if (r2 == null) goto L17;
        if (r2.length <= 0) goto L17;
        ArrayList r3 = new ArrayList();     // Catch: Exception -> L23
        Collections.addAll(r3, r0.d);     // Catch: Exception -> L23
        d.c("hostname:" + r6 + " mDataSource:" + r0.c + " mErrorCode:" + r0.b + " res.IPList:" + Arrays.asList(r0.d));     // Catch: Exception -> L23
        return r3;
    L17:
        StringBuilder r4 = new StringBuilder();     // Catch: Exception -> L23
        r4.append("getIpsByHost error.hostname:");     // Catch: Exception -> L23
        r4.append(r6);     // Catch: Exception -> L23
        r4.append(" mErrorCode:");     // Catch: Exception -> L23
        if (r0 == null) goto L20;
        Object r7 = Integer.valueOf(r0.b);     // Catch: Exception -> L23
    L21:
        r4.append(r7);     // Catch: Exception -> L23
        d.c(r4.toString());     // Catch: Exception -> L23
        return null;
    L20:
        r7 = "null";
        goto L21
    L28:
        return null;
    }

    public void b(Context r4) {
        this.a = c.i(r4, "abtest-gslb-key", null, "");     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        Log.w("GslbDns", e.getMessage());
    }
}
