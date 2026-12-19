package com.xiaomi.push;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class am extends ag {
    ag a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ak f98a;
    final /* synthetic */ ag b;

    am(ak r1, String r2, ag r3) {
        this.f98a = r1;
        this.b = r3;
        super(r2);
        this.a = r3;
        this.f84b = this.f84b;
        if (r3 == null) goto L6;
        this.f = r3.f;
        return;
    }

    @Override // com.xiaomi.push.ag
    public synchronized ArrayList<String> a(boolean r6) {
        monitor-enter(this);
        ArrayList<String> r7 = new ArrayList();     // Catch: Throwable -> L23
        ag r0 = this.a;     // Catch: Throwable -> L23
        if (r0 == null) goto L6;
        r7.addAll(r0.a(true));     // Catch: Throwable -> L23
    L6:
        Map<String, ag> r1 = ak.b;     // Catch: Throwable -> L23
        monitor-enter(r1);     // Catch: Throwable -> L23
        ag r2 = r1.get(this.f84b);     // Catch: Throwable -> L20
        if (r2 == null) goto L17;
        Iterator<String> r3 = r2.a(true).iterator();     // Catch: Throwable -> L20
    L12:
        if (r3.hasNext() == false) goto L16;
        String r4 = r3.next();     // Catch: Throwable -> L20
        if (r7.indexOf(r4) != (-1)) goto L12;
        r7.add(r4);     // Catch: Throwable -> L20
        goto L12
    L16:
        r7.remove(this.f84b);     // Catch: Throwable -> L20
        r7.add(this.f84b);     // Catch: Throwable -> L20
    L17:
        monitor-exit(r1);     // Catch: Throwable -> L20
        monitor-exit(this);
        return r7;
    L20:
        th = move-exception;
        throw th;     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    @Override // com.xiaomi.push.ag
    public synchronized void a(String r2, af r3) {
        monitor-enter(this);
        ag r0 = this.a;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.a(r2, r3);     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    @Override // com.xiaomi.push.ag
    public boolean b() {
        return false;
    }
}
