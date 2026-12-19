package com.yy.hiidostatis.inner.util.http;

import com.yy.hiidostatis.inner.util.n;

/* JADX INFO: loaded from: classes5.dex */
public class j extends a {
    public j() {
    }

    @Override // com.yy.hiidostatis.inner.util.http.a
    protected String l() {
        return "http://%s/c.gif";
    }

    @Override // com.yy.hiidostatis.inner.util.http.a
    protected String m() {
        return String.format("http://%s/c.gif", new Object[]{a.j.a()});
    }

    @Override // com.yy.hiidostatis.inner.util.http.a
    protected boolean p(String r9, String r10, int r11) {
        com.yy.hiidostatis.inner.util.log.c.a("hiido service address is %s", new Object[]{r9});
        this.c = null;
        int r3 = r11;
    L23:
    L17:
        th = move-exception;
        this.c = th;
        com.yy.hiidostatis.inner.util.log.c.c(j.class, "guid:%s. http statis exception %s", new Object[]{n.l(r10, "guid"), th});
    L19:
        int r4 = r3 - 1;
        if (r3 <= 0) goto L21;
        r3 = r4;
        goto L23
    L21:
        return false;
    L5:
        if (i() > 0) goto L7;
    L10:
        if (r11 == r3) goto L12;
        com.yy.hiidostatis.inner.util.log.c.a("Try again to send %s with url %s, tried times %d.", new Object[]{r10, r9, Integer.valueOf(r11 - r3)});     // Catch: Throwable -> L17
    L12:
        this.e++;     // Catch: Throwable -> L17
        if (e(r9, r10) == true) goto L15;
        com.yy.hiidostatis.inner.util.log.c.b(this, "Failed to send %s to %s.", new Object[]{r10, r9});     // Catch: Throwable -> L17
        goto L19
    L15:
        this.c = null;     // Catch: Throwable -> L17
        com.yy.hiidostatis.inner.util.log.c.b(this, "Successfully sent %s to %s", new Object[]{r10, r9});     // Catch: Throwable -> L17
        return true;
    L7:
        if (com.yy.hiidostatis.inner.util.a.Q() == true) goto L10;
        com.yy.hiidostatis.inner.util.log.c.y(this, "isNetworkReach false.", new Object[0]);     // Catch: Throwable -> L17
        return false;
    }
}
