package com.yy.hiidostatis.message.module.sessionreport;

import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.message.h;
import com.yy.hiidostatis.message.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes5.dex */
public class f implements i {
    private com.yy.hiidostatis.provider.b a;
    private h b;
    private Map<String, a> c;

    private class a {
        private final i.b a;
        private final i.a b;
        private Map<String, i.c> c;
        private final String d;
        private final String e;
        final /* synthetic */ f f;

        a(f r1, String r2, String r3, i.b r4, i.a r5) {
            this.f = r1;
            this.c = new HashMap();
            this.e = r2;
            this.d = r3;
            this.a = r4;
            this.b = r5;
        }

        static /* synthetic */ void a(a r0, String r1) {
            r0.d(r1);
        }

        static /* synthetic */ Map b(a r0) {
            return r0.c;
        }

        private synchronized void d(String r3) {
            monitor-enter(this);
            i.c r0 = this.c.get(r3);     // Catch: Throwable -> L15
            if (r0 != null) goto L7;
            monitor-exit(this);
            return;
        L7:
            f(r3, r0);     // Catch: Throwable -> L15
            i.a r1 = this.b;     // Catch: Throwable -> L15
            if (r1 == null) goto L13;
            i.c r2 = r1.e(r3, r0);     // Catch: Throwable -> L15
            if (r2 != null) goto L12;
            this.c.remove(r3);     // Catch: Throwable -> L15
            goto L13
        L12:
            this.c.put(r3, r2);     // Catch: Throwable -> L15
        L13:
            monitor-exit(this);
            return;
        L15:
            th = move-exception;
            throw th;
        }

        private void f(String r3, i.c r4) {
            List<StatisContent> r5 = r4.a(this.d, r3);
            if (r5 != null) goto L5;
            return;
        L5:
            if (r5.isEmpty() == true) goto L12;
            Iterator<StatisContent> r6 = r5.iterator();
        L8:
            if (r6.hasNext() == false) goto L13;
            StatisContent r7 = r6.next();
            r7.h("session", this.e);
            f.f(this.f).b(r7);
            goto L8
        L13:
            return;
        }

        public void c() {
            if (com.yy.hiidostatis.message.utils.b.b(this.c) == true) goto L16;
            Iterator<Map.Entry<String, i.c>> r0 = this.c.entrySet().iterator();     // Catch: Exception -> L9
        L6:
            if (r0.hasNext() == false) goto L17;
            Map.Entry<String, i.c> r1 = r0.next();     // Catch: Exception -> L9
            f(r1.getKey(), r1.getValue());     // Catch: Exception -> L9
            goto L6
        L17:
            return;
        L9:
            e = move-exception;
            e.printStackTrace();
            return;
        }

        synchronized boolean e(String r3, Object r4) {
            monitor-enter(this);
            i.c r0 = this.c.get(r3);     // Catch: Throwable -> L7 Exception -> L9
            i.c r5 = this.a.a(r0, r3, r4);     // Catch: Throwable -> L7 Exception -> L9
            this.c.put(r3, r5);     // Catch: Throwable -> L7 Exception -> L9
        L5:
            monitor-exit(this);
            return true;
        L9:
            e = move-exception;
            e.printStackTrace();     // Catch: Throwable -> L7
            return false;
        L7:
            th = move-exception;
            throw th;
        }
    }

    public f(com.yy.hiidostatis.provider.b r2, h r3) {
        this.c = new ConcurrentHashMap();
        this.a = r2;
        this.b = r3;
    }

    static /* synthetic */ h f(f r0) {
        return r0.b;
    }

    @Override // com.yy.hiidostatis.message.i
    public void a(String r8, String r9, i.b r10, i.a r11) {
        a r6 = new a(this, r8, r9, r10, r11);
        this.c.put(r8, r6);
    }

    @Override // com.yy.hiidostatis.message.i
    public void b(String r2) {
        a r3 = this.c.remove(r2);
        if (r3 != null) goto L5;
        return;
    L5:
        r3.c();
    }

    @Override // com.yy.hiidostatis.message.i
    public boolean c(String r2, String r3) {
        a r4 = this.c.get(r2);
        if (r4 != null) goto L6;
        return false;
    L6:
        a.a(r4, r3);
        return true;
    }

    @Override // com.yy.hiidostatis.message.i
    public boolean d(String r4, Set<String> r5) {
        a r6 = this.c.get(r4);
        if (r6 != null) goto L6;
        return false;
    L6:
        Iterator r0 = new ArrayList(a.b(r6).entrySet()).iterator();
    L8:
        if (r0.hasNext() == false) goto L15;
        Map.Entry r1 = (Map.Entry) r0.next();
        if (r5 == null) goto L14;
        if (r5.contains(r1.getKey()) == true) goto L8;
    L14:
        a.a(r6, (String) r1.getKey());
        goto L8
    L15:
        return true;
    }

    @Override // com.yy.hiidostatis.message.i
    public boolean e(String r2, String r3, Object r4) {
        a r5 = this.c.get(r2);
        if (r5 != null) goto L5;
        return false;
    L5:
        return r5.e(r3, r4);
    }
}
