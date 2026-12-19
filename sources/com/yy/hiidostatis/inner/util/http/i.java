package com.yy.hiidostatis.inner.util.http;

import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.hiidostatis.api.HiidoSDK;
import com.yy.hiidostatis.inner.util.n;
import java.net.URI;
import java.util.Random;

/* JADX INFO: loaded from: classes5.dex */
public class i extends a {
    private static volatile String l;
    private static final String[] m = null;
    private String k;

    static {
        m = new String[0];
    }

    public i() {
    }

    private String r() {
        return l;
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
    protected boolean p(String r20, String r21, int r22) {
        int r13 = 1;
        com.yy.hiidostatis.inner.util.log.c.a("hiido service address is %s", new Object[]{r20});
        if (r20 != null) goto L5;
    L63:
        return false;
    L5:
        if (r20.isEmpty() == true) goto L63;
        Object r15 = null;
        this.c = null;
        this.k = null;
        String r7 = String.format("%s?%s", new Object[]{r20, "act=mbsdkdata&EC=$EC&appkey=$appkey&item=$item"}).replace("$appkey", n.l(r21, "appkey")).replace("$item", n.l(r21, "act"));     // Catch: Throwable -> L61
        this.k = new URI(r20).getHost();     // Catch: Throwable -> L61
        int r6 = r22;
    L79:
        if (i() > 0) goto L14;
        int r16 = r6;
        String r8 = r7;
    L19:
        String r0 = r8.replace("$EC", this.e + "");     // Catch: Throwable -> L45
        if (r22 == r16) goto L22;
        Object[] r3 = new Object[3];     // Catch: Throwable -> L45
        r3[0] = r21;     // Catch: Throwable -> L45
        r3[r13] = r0;     // Catch: Throwable -> L45
        r3[2] = Integer.valueOf(r22 - r16);     // Catch: Throwable -> L45
        com.yy.hiidostatis.inner.util.log.c.a("Try again to send %s with url %s, tried times %d.", r3);     // Catch: Throwable -> L45
    L22:
        this.e += r13;     // Catch: Throwable -> L45
        if (n(r0, r21) == false) goto L75;
        String r18 = r8;
        Object r9 = null;
        int r14 = 2;
        this.c = null;     // Catch: Throwable -> L43
        com.yy.hiidostatis.inner.util.log.a.G(null, null, this.k, r21);     // Catch: Throwable -> L43
        String r4 = this.i;     // Catch: Throwable -> L43
        if (r4 != null) goto L37;
    L40:
        String r5 = this.k;     // Catch: Throwable -> L43
    L41:
        com.yy.hiidostatis.inner.util.log.a.E(null, "Suc", r21, null, r5, null);     // Catch: Throwable -> L43
        com.yy.hiidostatis.inner.util.log.c.b(this, "Successfully sent %s to %s", new Object[]{r21, r0});     // Catch: Throwable -> L43
        return true;
    L37:
        if (r4.isEmpty() == true) goto L40;
        r5 = this.i;     // Catch: Throwable -> L43
    L43:
        th = th;
    L50:
        this.c = th;
        Object[] r10 = new Object[r14];
        r10[0] = n.l(r21, "guid");
        r10[1] = th;
        com.yy.hiidostatis.inner.util.log.c.c(i.class, "guid:%s. http statis exception %s", r10);
        String r11 = this.g + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + th + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + th.getCause();     // Catch: Throwable -> L55
        Object r17 = r9;
        com.yy.hiidostatis.inner.util.log.a.F(null, null, this.k, r21, r11, c() + "", Integer.valueOf(i()));     // Catch: Throwable -> L64
        com.yy.hiidostatis.inner.util.log.a.E(null, "Fail", r21, null, null, null);     // Catch: Throwable -> L64
    L57:
        r6 = r16 - 1;
        if (r16 <= 0) goto L59;
        r15 = r17;
        r7 = r18;
        r13 = 1;
        goto L79
    L59:
        return false;
    L56:
        com.yy.hiidostatis.inner.util.log.c.c(this, th.getMessage(), new Object[0]);
    L55:
        r17 = r9;
        goto L56
    L75:
        Object[] r12 = new Object[2];     // Catch: Throwable -> L30
        r12[0] = r21;     // Catch: Throwable -> L30
        r12[r13] = r0;     // Catch: Throwable -> L30
        com.yy.hiidostatis.inner.util.log.c.b(this, "Failed to send %s to %s.", r12);     // Catch: Throwable -> L30
        r18 = r8;
        r14 = 2;
        com.yy.hiidostatis.inner.util.log.a.F(null, null, this.k, r21, this.g + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + this.h + HiAnalyticsConstant.REPORT_VAL_SEPARATOR, String.valueOf(c()), Integer.valueOf(i()));     // Catch: Throwable -> L28
        com.yy.hiidostatis.inner.util.log.a.E(null, "Fail", r21, null, null, null);     // Catch: Throwable -> L28
        r17 = null;
    L28:
        th = th;
    L32:
        r9 = null;
    L30:
        th = th;
        r18 = r8;
        r14 = 2;
        goto L32
    L14:
        r16 = r6;
        r8 = r7;
        com.yy.hiidostatis.inner.util.log.a.E(null, "Retry", r21, null, null, null);     // Catch: Throwable -> L45
    L45:
        th = th;
        r18 = r8;
        r9 = null;
        r14 = 2;
    L48:
        th = th;
        r18 = r7;
        r9 = r15;
        r14 = 2;
        r16 = r6;
    L61:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "exception = %s", new Object[]{th});
        this.c = th;
        com.yy.hiidostatis.inner.util.log.a.F(null, null, this.k, r21, this.g + "|exception=" + th, String.valueOf(c()), null);
        goto L63
    }

    @Override // com.yy.hiidostatis.inner.util.http.a
    protected boolean q(String r8) {
        b r0 = this.f;
        if (r0 != null) goto L5;
    L11:
        String r1 = r();
        if (n.c(r1) == true) goto L21;
        String[] r2 = r1.split(",");
        com.yy.hiidostatis.inner.util.log.c.a("send ip first，fallback IPs : %s", new Object[]{TextUtils.join(" ", r2)});
        if (n.e(r2) == true) goto L21;
        int r3 = new Random().nextInt(r2.length);
        if (p(d(r2[r3]), r8, 1) == false) goto L21;
        b r9 = this.f;
        if (r9 == null) goto L20;
        r9.d(r2[r3]);
        this.f.b();
    L20:
        return true;
    L21:
        com.yy.hiidostatis.inner.util.log.c.a("sendSyncByTrying by old...", new Object[0]);
        if (p(j(), r8, 1) == false) goto L24;
        return true;
    L24:
        String[] r4 = g();
        com.yy.hiidostatis.inner.util.log.c.a("fallback IPs : %s", new Object[]{TextUtils.join(" ", r4)});
        if (r4 != null) goto L27;
    L47:
        return false;
    L27:
        if (r4.length == 0) goto L47;
        int r5 = 2;
    L30:
        int r6 = r5 - 1;
        if (r5 <= 0) goto L39;
        int r7 = new Random().nextInt(r4.length);
        if (p(d(r4[r7]), r8, 0) == true) goto L34;
        r5 = r6;
        goto L30
    L34:
        b r10 = this.f;
        if (r10 == null) goto L37;
        r10.d(r4[r7]);
        this.f.b();
    L37:
        return true;
    L39:
        String[] r11 = s();
        com.yy.hiidostatis.inner.util.log.c.a("other fallback IPs : %s", new Object[]{TextUtils.join(" ", r11)});
        if (n.e(r11) == true) goto L47;
        int r12 = new Random().nextInt(r11.length);
        if (p(d(r11[r12]), r8, 0) == false) goto L47;
        b r13 = this.f;
        if (r13 == null) goto L46;
        r13.d(r11[r12]);
        this.f.b();
    L46:
        return true;
    L5:
        if (r0.c() == true) goto L7;
    L10:
        this.f.d(null);
        goto L11
    L7:
        if (p(d(this.f.a()), r8, 0) == false) goto L10;
        this.f.b();
        return true;
    }

    protected String[] s() {
        if (HiidoSDK.f == false) goto L7;
        return new String[0];
    L7:
        if (n.c(this.d) == false) goto L10;
        return m;
    L10:
        return new String[0];
    }
}
