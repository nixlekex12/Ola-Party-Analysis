package com.yy.base.guid;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class b implements c {
    protected volatile String a;

    class a implements Runnable {
        final /* synthetic */ b a;

        a(b r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (p1.E(this.a.a) == true) goto L8;
            b r0 = this.a;
            if (r0.c(r0.a) == true) goto L8;
            b r1 = this.a;
            r1.f(r1.a);
            return;
        L8:
            b r2 = this.a;
            r2.a = r2.b();
            b r3 = this.a;
            r3.e(r3.a);
        }
    }

    public b() {
        this.a = "";
    }

    @Override // com.yy.base.guid.c
    public String a() {
    L9:
        th = move-exception;
        m.c("GUID_LOG", "getGuid error:", th, new Object[0]);
        this.a = "";
    L12:
        if (this.a != null) goto L15;
        this.a = "";
    L15:
        return this.a;
    L4:
        if (this.a != null) goto L6;
    L7:
        this.a = d();     // Catch: Throwable -> L9
        goto L12
    L6:
        if (this.a.length() >= 1) goto L12;
        goto L7
    }

    protected String b() {
        String r0 = UUID.randomUUID().toString();
        if (m.o() == true) goto L5;
        m.o();
    L5:
        return r0;
    }

    protected boolean c(String r2) {
        return r2.matches("[A-Za-z0-9\\-]{36}");
    }

    protected String d() {
        String r0 = d1.o("guidnew");
        if (m.o() == true) goto L5;
        m.o();
    L5:
        return r0;
    }

    protected void e(String r1) {
        f(r1);
    }

    protected void f(String r2) {
        if (m.o() == true) goto L5;
        m.o();
    L5:
        d1.y("guidnew", r2);
    }

    @Override // com.yy.base.guid.c
    public void init() {
        m.l("GUID_LOG", "init", new Object[0]);
        this.a = d();
        if (p1.E(this.a) == false) goto L6;
        u.q(new a(this));
    L6:
        if (m.o() == true) goto L9;
        m.l("GuidImpl", "%s", new Object[]{this.a});
        return;
    }
}
