package com.yy.mobile.http;

/* JADX INFO: loaded from: classes10.dex */
public class k implements a0 {
    private int a;
    private int b;
    private final int c;
    private final float d;

    public k() {
        this(2500, 1, 1.0f);
    }

    public k(int r1, int r2, float r3) {
        this.a = r1;
        this.c = r2;
        this.d = r3;
    }

    @Override // com.yy.mobile.http.a0
    public int a() {
        return this.b;
    }

    @Override // com.yy.mobile.http.a0
    public int b() {
        return this.a;
    }

    @Override // com.yy.mobile.http.a0
    public void c(Request r6, RequestError r7) throws RequestError {
        int r0 = this.b + 1;
        this.b = r0;
        int r2 = this.a;
        this.a = (int) (r2 + (r2 * this.d));
        com.yy.base.logger.m.l("DefaultRetryPolicy", "currentRetryCount:%d, MaxNumRetries:%d", new Object[]{Integer.valueOf(r0), Integer.valueOf(this.c)});
        if (d() == false) goto L6;
        com.yy.base.logger.m.o();
        r6.setUrl(com.yy.mobile.http.httpsparser.a.a(r6.getUrl()));
        com.yy.base.logger.m.o();
        return;
    L6:
        throw r7;
    }

    protected boolean d() {
        if (this.b > this.c) goto L5;
        return true;
    L5:
        return false;
    }
}
