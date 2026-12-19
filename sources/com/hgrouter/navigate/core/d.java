package com.hgrouter.navigate.core;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class d extends com.hgrouter.navigate.core.a {
    private final Context c;
    private c d;

    protected class a implements e {
        private final h a;
        final /* synthetic */ d b;

        public a(d r1, h r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.hgrouter.navigate.core.e
        public void onComplete(int r7) {
            if (r7 != 200) goto L5;
            this.a.m("com.hgrouter.navigate.core.result", Integer.valueOf(r7));
            d.j(this.b, this.a);
            com.yy.base.a.l("RootUriHandler", "<--- success, result code = %s", new Object[]{Integer.valueOf(r7)});
            return;
        L5:
            if (r7 == 301) goto L7;
            this.a.m("com.hgrouter.navigate.core.result", Integer.valueOf(r7));
            d.i(this.b, this.a, r7);
            com.yy.base.a.l("RootUriHandler", "<--- error, result code = %s", new Object[]{Integer.valueOf(r7)});
            return;
        L7:
            com.yy.base.a.l("RootUriHandler", "<--- redirect, result code = %s", new Object[]{Integer.valueOf(r7)});
            this.b.p(this.a);
        }

        @Override // com.hgrouter.navigate.core.e
        public void z() {
            onComplete(404);
        }
    }

    public d(Context r1) {
        this.c = r1.getApplicationContext();
    }

    static /* bridge */ /* synthetic */ void i(d r0, h r1, int r2) {
        r0.m(r1, r2);
    }

    static /* bridge */ /* synthetic */ void j(d r0, h r1) {
        r0.n(r1);
    }

    private void m(@NonNull h r2, int r3) {
        c r0 = this.d;
        if (r0 == null) goto L5;
        r0.b(r2, r3);
    L5:
        c r1 = r2.g();
        if (r1 == null) goto L9;
        r1.b(r2, r3);
        return;
    }

    private void n(@NonNull h r2) {
        c r0 = this.d;
        if (r0 == null) goto L5;
        r0.a(r2);
    L5:
        c r1 = r2.g();
        if (r1 == null) goto L9;
        r1.a(r2);
        return;
    }

    public d k(@NonNull f r1, int r2) {
        return (d) super.g(r1, r2);
    }

    public void l() {
    }

    public void o(c r1) {
        this.d = r1;
    }

    public void p(@NonNull h r6) {
        if (r6 != null) goto L7;
        com.yy.base.a.f("RootUriHandler", "UriRequest为空");
        r6 = new h(this.c, Uri.EMPTY).p("UriRequest为空");
    L5:
        m(r6, 400);
        return;
    L7:
        if (r6.b() != null) goto L10;
        com.yy.base.a.f("RootUriHandler", "UriRequest.Context为空");
        r6 = new h(this.c, r6.i(), r6.e()).p("UriRequest.Context为空");
        goto L5
    L10:
        if (r6.k() == false) goto L13;
        com.yy.base.a.c("RootUriHandler", "跳转链接为空", new Object[0]);
        r6.p("跳转链接为空");
        goto L5
    L13:
        if (com.yy.base.a.c == false) goto L15;
        com.yy.base.a.l("RootUriHandler", "", new Object[0]);
        com.yy.base.a.l("RootUriHandler", "---> receive request: %s", new Object[]{r6.r()});
    L15:
        c(r6, new a(this, r6));
    }
}
