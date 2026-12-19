package com.yy.base.logger.memorycachelog;

import android.annotation.SuppressLint;
import android.util.Log;
import com.yy.base.logger.c;
import com.yy.base.logger.m;
import com.yy.base.logger.p;
import com.yy.hago.xlog.i;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"LogUsage"})
public class a implements c {
    public a() {
    }

    private String b(String r2, Throwable r3, Object... r4) {
        if (r4 != null) goto L4;
    L7:
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        if (r3 != null) goto L11;
        return r2;
    L11:
        return r2 + " Exception occurs at " + Log.getStackTraceString(r3);
    L4:
        if (r4.length == 0) goto L7;
        r2 = p.b(r2, r4);
        goto L7
    }

    @Override // com.yy.base.logger.c
    public void a(Object r3, String r4, Object... r5) {
        if (m.n() == false) goto L5;
        Log.e(tag(r3), b(r4, null, r5));
    L5:
        b.a(b.c().m(true).n(tag(r3)).j(r4).i(r5).k(i.e));
    }

    @Override // com.yy.base.logger.c
    public void c(Object r3, String r4, Object... r5) {
        b.a(b.c().m(true).n(tag(r3)).j(r4).i(r5).k(i.b));
        m.n();
    }

    @Override // com.yy.base.logger.c
    public void d(Object r3, String r4, Object... r5) {
        if (m.n() == false) goto L5;
        Log.w(tag(r3), b(r4, null, r5));
    L5:
        b.a(b.c().m(true).n(tag(r3)).j(r4).i(r5).k(i.d));
    }

    @Override // com.yy.base.logger.c
    public void f(Object r3, String r4, Object... r5) {
        if (m.n() == false) goto L5;
        Log.i(tag(r3), b(r4, null, r5));
    L5:
        b.a(b.c().m(true).n(tag(r3)).j(r4).i(r5).k(i.c));
    }

    @Override // com.yy.base.logger.c
    public void g() {
        b.b(false);
    }

    @Override // com.yy.base.logger.c
    public void h(Object r3, Throwable r4) {
        if (m.n() == false) goto L5;
        Log.e(tag(r3), "", r4);
    L5:
        b.a(b.c().m(true).n(tag(r3)).k(i.e).o(r4));
    }

    @Override // com.yy.base.logger.c
    public void i(Object r3, String r4) {
        if (m.n() == false) goto L5;
        Log.e(tag(r3), r4);
    L5:
        b.a(b.c().m(true).n(tag(r3)).l(r4).k(i.e));
    }

    @Override // com.yy.base.logger.c
    public void j(Object r3, String r4, Throwable r5, Object... r6) {
        if (m.n() == false) goto L5;
        Log.e(tag(r3), b(r4, null, r6), r5);
    L5:
        b.a(b.c().m(true).n(tag(r3)).j(r4).i(r6).k(i.e).o(r5));
    }

    @Override // com.yy.base.logger.c
    public /* synthetic */ String tag(Object r1) {
        return com.yy.base.logger.b.b(this, r1);
    }
}
