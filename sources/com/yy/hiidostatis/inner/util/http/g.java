package com.yy.hiidostatis.inner.util.http;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiidostatis.inner.util.n;
import java.net.URI;

/* JADX INFO: loaded from: classes5.dex */
public class g extends a {
    private String k;

    public g() {
    }

    @Override // com.yy.hiidostatis.inner.util.http.a
    protected String l() {
        return "https://%s/n.gif";
    }

    @Override // com.yy.hiidostatis.inner.util.http.a
    protected String m() {
        return String.format("https://%s/n.gif", new Object[]{a.j.a()});
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    @Override // com.yy.hiidostatis.inner.util.http.a
    protected boolean p(String r19, String r20, int r21) {
        int r13 = 1;
        com.yy.hiidostatis.inner.util.log.c.a("hiido service address is %s", new Object[]{r19});
        Object r15 = null;
        this.c = null;
        this.k = null;
        String r7 = String.format("%s?%s", new Object[]{r19, "act=mmetric&EC=$EC&appkey=$appkey&item=$item"}).replace("$appkey", n.l(r20, "appkey")).replace("$item", n.l(r20, "act"));     // Catch: Throwable -> L52
        this.k = new URI(r19).getHost();     // Catch: Throwable -> L52
        int r6 = r21;
    L57:
        if (i() > 0) goto L9;
        int r16 = r6;
        String r8 = r7;
    L14:
        String r0 = r8.replace("$EC", this.e + "");     // Catch: Throwable -> L33
        if (r21 == r16) goto L17;
        Object[] r3 = new Object[3];     // Catch: Throwable -> L33
        r3[0] = r20;     // Catch: Throwable -> L33
        r3[r13] = r0;     // Catch: Throwable -> L33
        r3[2] = Integer.valueOf(r21 - r16);     // Catch: Throwable -> L33
        com.yy.hiidostatis.inner.util.log.c.a("Try again to send %s with url %s, tried times %d.", r3);     // Catch: Throwable -> L33
    L17:
        this.e += r13;     // Catch: Throwable -> L33
        if (n(r0, r20) == false) goto L69;
        String r17 = r8;
        Object r9 = null;
        int r14 = 2;
        this.c = null;     // Catch: Throwable -> L31
        com.yy.hiidostatis.inner.util.log.a.G(null, null, this.k, r20);     // Catch: Throwable -> L31
        com.yy.hiidostatis.inner.util.log.a.E(null, "Suc", r20, null, this.k, null);     // Catch: Throwable -> L31
        com.yy.hiidostatis.inner.util.log.c.b(this, "Successfully sent %s to %s", new Object[]{r20, r0});     // Catch: Throwable -> L31
        return true;
    L31:
        th = th;
    L38:
        this.c = th;
        Object[] r4 = new Object[r14];
        r4[0] = n.l(r20, "guid");
        r4[1] = th;
        com.yy.hiidostatis.inner.util.log.c.c(g.class, "guid:%s. http statis exception %s", r4);
        String r10 = this.g + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + th + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + th.getCause();     // Catch: Throwable -> L45
        Object r18 = r9;
        com.yy.hiidostatis.inner.util.log.a.F(null, null, this.k, r20, r10, c() + "", Integer.valueOf(i()));     // Catch: Throwable -> L43
        com.yy.hiidostatis.inner.util.log.a.E(null, "Fail", r20, null, null, null);     // Catch: Throwable -> L43
    L48:
        r6 = r16 - 1;
        if (r16 <= 0) goto L50;
        r15 = r18;
        r7 = r17;
        r13 = 1;
        goto L57
    L50:
        return false;
    L43:
        th = th;
    L47:
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
    L45:
        th = th;
        r18 = r9;
        goto L47
    L69:
        Object[] r5 = new Object[2];     // Catch: Throwable -> L25
        r5[0] = r20;     // Catch: Throwable -> L25
        r5[r13] = r0;     // Catch: Throwable -> L25
        com.yy.hiidostatis.inner.util.log.c.b(this, "Failed to send %s to %s.", r5);     // Catch: Throwable -> L25
        r17 = r8;
        r14 = 2;
        com.yy.hiidostatis.inner.util.log.a.F(null, null, this.k, r20, this.g + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + this.h + HiAnalyticsConstant.REPORT_VAL_SEPARATOR, String.valueOf(c()), Integer.valueOf(i()));     // Catch: Throwable -> L23
        com.yy.hiidostatis.inner.util.log.a.E(null, "Fail", r20, null, null, null);     // Catch: Throwable -> L23
        r18 = null;
    L23:
        th = th;
    L27:
        r9 = null;
    L25:
        th = th;
        r17 = r8;
        r14 = 2;
        goto L27
    L9:
        r16 = r6;
        r8 = r7;
        com.yy.hiidostatis.inner.util.log.a.E(null, "Retry", r20, null, null, null);     // Catch: Throwable -> L33
    L33:
        th = th;
        r17 = r8;
        r9 = null;
        r14 = 2;
    L36:
        th = th;
        r17 = r7;
        r9 = r15;
        r14 = 2;
        r16 = r6;
    L52:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "exception = %s", new Object[]{th});
        this.c = th;
        com.yy.hiidostatis.inner.util.log.a.F(null, null, this.k, r20, this.g + "|exception=" + th, String.valueOf(c()), null);
        return false;
    }
}
