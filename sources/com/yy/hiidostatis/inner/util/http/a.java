package com.yy.hiidostatis.inner.util.http;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.hiidostatis.api.HiidoSDK;
import java.io.IOException;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements f {
    protected static final com.yy.hiidostatis.inner.g j = null;
    protected int a;
    protected int b;
    protected Throwable c;
    protected String d;
    protected int e;
    protected b f;
    protected int g;
    protected String h;
    protected String i;

    static {
        j = new com.yy.hiidostatis.inner.g();
    }

    public a() {
        this.a = 2;
        this.b = 2;
    }

    private boolean f(String r2, String r3) throws IOException {
        this.g = -1;
        this.h = null;
        e.c r4 = e.e(r2, r3);
        this.g = r4.b;
        this.h = r4.c;
        return r4.a;
    }

    private String[] h() {
        List<String> r0 = com.yy.hiidostatis.defs.controller.f.a(j());
        String[] r1 = new String[r0.size()];
        int r2 = 0;
    L4:
        if (r2 >= r0.size()) goto L6;
        r1[r2] = r0.get(r2);
        r2 = r2 + 1;
        goto L4
    L6:
        return r1;
    }

    private boolean o(String r2, String r3) throws IOException {
        this.g = -1;
        this.h = null;
        e.c r4 = e.l(r2, r3);
        this.g = r4.b;
        this.h = r4.c;
        this.i = r4.e;
        return r4.a;
    }

    @Override // com.yy.hiidostatis.inner.util.http.f
    public void a(b r1) {
        this.f = r1;
    }

    @Override // com.yy.hiidostatis.inner.util.http.f
    public boolean b(String r3) {
        com.yy.hiidostatis.inner.util.log.c.a("to send content %s", new Object[]{r3});
        boolean r4 = q(r3);
        com.yy.hiidostatis.inner.g r0 = j;
        if (r4 == false) goto L5;
        r0.c();
    L6:
        return r4;
    L5:
        r0.b();
        goto L6
    }

    @Override // com.yy.hiidostatis.inner.util.http.f
    public int c() {
        return this.g;
    }

    protected String d(String r4) {
        return String.format(l(), new Object[]{r4});
    }

    protected boolean e(String r1, String r2) throws IOException {
        return f(r1, r2);
    }

    @NonNull
    protected final String[] g() {
        return h();
    }

    public int i() {
        return this.e;
    }

    protected final String j() {
        String r0 = this.d;
        if (HiidoSDK.f == true) goto L5;
    L7:
        String r1 = m();
        com.yy.hiidostatis.inner.util.log.c.a("return hiido server %s", new Object[]{r1});
        return r1;
    L5:
        if (TextUtils.isEmpty(r0) == true) goto L7;
        return r0;
    }

    @Override // com.yy.hiidostatis.inner.util.http.f
    public void k(String r1) {
        this.d = r1;
    }

    protected abstract String l();

    protected abstract String m();

    protected boolean n(String r1, String r2) throws IOException {
        return o(r1, r2);
    }

    protected abstract boolean p(String r1, String r2, int r3);

    protected boolean q(String r7) {
        b r0 = this.f;
        if (r0 == null) goto L16;
        if (r0.c() == true) goto L7;
    L14:
        this.f.d(null);
        goto L16
    L7:
        if (this.f.a() == null) goto L14;
        if (this.f.a().isEmpty() == true) goto L14;
        if (p(d(this.f.a()), r7, 0) == false) goto L14;
        this.f.b();
        return true;
    L16:
        if (p(j(), r7, this.a) == false) goto L18;
        return true;
    L18:
        String[] r1 = g();
        if (com.yy.hiidostatis.inner.util.log.c.p() == true) goto L21;
    L23:
        if (r1 != null) goto L25;
    L42:
        return false;
    L25:
        if (r1.length == 0) goto L42;
        int r3 = this.b;
    L28:
        int r4 = r3 - 1;
        if (r3 <= 0) goto L42;
        int r5 = new Random().nextInt(r1.length);
        String r6 = r1[r5];
        if (r6 == null) goto L41;
        if (r6.isEmpty() == true) goto L41;
        if (p(d(r1[r5]), r7, 0) == false) goto L41;
        b r8 = this.f;
        if (r8 == null) goto L40;
        r8.d(r1[r5]);
        this.f.b();
    L40:
        return true;
    L41:
        r3 = r4;
        goto L28
    L21:
        if (com.yy.hiidostatis.inner.util.log.c.t() == false) goto L23;
        com.yy.hiidostatis.inner.util.log.c.a("fallback IPs : %s", new Object[]{TextUtils.join(" ", r1)});
        goto L23
    }
}
