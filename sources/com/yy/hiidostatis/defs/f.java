package com.yy.hiidostatis.defs;

import android.content.Context;
import android.os.Process;
import com.huawei.hms.actions.SearchIntents;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.defs.monitor.ScreenMonitor;
import com.yy.hiidostatis.defs.monitor.TrafficMonitor;
import com.yy.hiidostatis.defs.obj.Act;
import com.yy.hiidostatis.defs.obj.DoStage;
import com.yy.hiidostatis.defs.obj.EventElementInfo;
import com.yy.hiidostatis.defs.obj.EventInfo;
import com.yy.hiidostatis.defs.obj.Property;
import com.yy.hiidostatis.inner.util.k;
import com.yy.hiidostatis.inner.util.n;
import com.yy.hiidostatis.message.h;
import com.yy.hiidostatis.provider.GlobalProvider;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class f implements c {
    private Context a;
    private final com.yy.hiidostatis.defs.listener.b b;
    private Long c;
    private com.yy.hiidostatis.provider.b d;
    private h e;

    public f(com.yy.hiidostatis.provider.b r2) {
        this.b = new com.yy.hiidostatis.defs.listener.b();
        this.c = null;
        this.d = r2;
        com.yy.hiidostatis.message.utils.a.h(r2.d());
        com.yy.hiidostatis.provider.a.a();
        com.yy.hiidostatis.message.log.a.q(r2.d());
        A();
    }

    private void A() {
        this.e = (h) GlobalProvider.instance.get(h.class, this.d);
        this.a = this.d.d();
    }

    private boolean I(String r3, StatisContent r4, boolean r5, boolean r6, boolean r7, h.a r8) {
        if (this.a != null) goto L5;
    L11:
        com.yy.hiidostatis.inner.util.log.c.c(f.class, "Input error! context is null || act is null || content is null ", new Object[0]);
        return false;
    L5:
        if (n.c(r3) == true) goto L11;
        if (n.e(new StatisContent[]{r4}) == true) goto L11;
        r4.v(r3);
        r4.x(r7);
        r4.z(r5);
        r4.A(r6);
        return this.e.a(r4, r8);
    }

    private boolean J(Act r8, StatisContent r9, boolean r10, boolean r11, boolean r12) {
        return K(r8, r9, r10, r11, r12, null);
    }

    private boolean K(Act r8, StatisContent r9, boolean r10, boolean r11, boolean r12, h.a r13) {
        com.yy.hiidostatis.defs.listener.d r0 = this.b.c(r8);
        StatisContent r1 = this.b.b(r8, r0);
        if (r1 == null) goto L5;
        r9.u(r1, false);
    L5:
        if (r12 == false) goto L7;
        StatisContent.Priority r14 = StatisContent.Priority.PRIORITY_HIGH;
    L8:
        r9.D(r14);
        return I(r8.toString(), r9, r10, r11, false, r13);
    L7:
        r14 = StatisContent.Priority.PRIORITY_NORMAL;
        goto L8
    }

    private String z(Throwable r8) {
        StringWriter r2 = new StringWriter();     // Catch: Throwable -> L10
        PrintWriter r3 = new PrintWriter(r2);     // Catch: Throwable -> L10
        r8.printStackTrace(r3);     // Catch: Throwable -> L10
        String r9 = r2.toString();     // Catch: Throwable -> L10
        if (r9.isEmpty() == true) goto L8;
        String[] r4 = r9.split("\n");     // Catch: Throwable -> L10
        if (r4.length <= 10) goto L8;
        r9 = e.a("\n", (CharSequence[]) Arrays.copyOfRange(r4, 0, 10));     // Catch: Throwable -> L10
    L8:
        r3.close();     // Catch: Throwable -> L10
        r2.close();     // Catch: Throwable -> L10
        return r9;
    L10:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(f.class, "SDK Get Crash Error Info Exception!" + th, new Object[0]);
        return "SDK Get Crash Error Info Exception!" + th;
    }

    public void B() {
        this.e.c(true);
    }

    public void C(String r9) {
        this.d.u(r9);
        StatisContent r3 = new StatisContent();
        r3.h("mdsr", r9);
        K(Act.MBSDK_APPSFLYER, r3, true, true, false, null);
    }

    public void D(long r11, StatisContent r13, com.yy.hiidostatis.defs.interf.d.a r14) {
        if (this.a != null) goto L7;
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "Input context is null", new Object[0]);
        if (r14 == null) goto L7;
        r14.a(false);
    L7:
        StatisContent r6 = new StatisContent();
        r6.g("uid", r11);
        r6.f("cpunum", com.yy.hiidostatis.inner.util.a.h());
        r6.h("cpu", com.yy.hiidostatis.inner.util.a.r());
        r6.g("memory", com.yy.hiidostatis.inner.util.a.F(this.a));
        r6.f("rot", com.yy.hiidostatis.inner.util.a.R() ? 1 : 0);
        if (r13 == null) goto L10;
        r6.u(r13, true);
    L10:
        boolean r12 = J(Act.MBSDK_SDKDEVICE, r6, true, true, false);
        if (r14 == null) goto L14;
        r14.a(r12);
        return;
    }

    public void E(long r7, String r9) {
        if (n.c(r9) == false) goto L6;
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "Input event is null ", new Object[0]);
        return;
    L6:
        StatisContent r2 = new StatisContent();
        r2.g("uid", r7);
        r2.h("event", r9);
        com.yy.hiidostatis.inner.util.log.c.b(this, "add mbsdkevent %s", new Object[]{r9});
        J(Act.MBSDK_EVENT, r2, true, true, false);
    }

    public void F(long r8) {
        StatisContent r2 = new StatisContent();
        r2.g("uid", r8);
        K(Act.MBSDK_LOGIN, r2, true, true, false, null);
    }

    public void G(long r8, String r10) {
        if (this.a != null) goto L5;
    L9:
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "Input context is null||token is null", new Object[0]);
        return;
    L5:
        if (n.c(r10) == true) goto L9;
        StatisContent r3 = new StatisContent();
        r3.g("uid", r8);
        r3.h("pushtoken", r10);
        J(Act.MBSDK_PUSH, r3, true, true, false);
    }

    public void H(long r9) {
        this.c = Long.valueOf(System.currentTimeMillis());
        StatisContent r3 = new StatisContent();
        r3.g("uid", r9);
        K(Act.MBSDK_RUN, r3, true, true, true, null);
    }

    public void L(String r4, StatisContent r5, boolean r6, boolean r7) {
        if (this.a != null) goto L5;
    L11:
        com.yy.hiidostatis.inner.util.log.c.c(f.class, "Input error! context is null || act is null || content is null ", new Object[0]);
        return;
    L5:
        if (n.c(r4) == true) goto L11;
        if (n.e(new StatisContent[]{r5}) == true) goto L11;
        r5.C(true);
        m(r4, r5, r6, r7);
    }

    public void M(String r7, String r8, int r9, String r10, String r11) {
        StatisContent r2 = new StatisContent();
        r2.h("scheme", r7);
        r2.h("host", r8);
        r2.f("port", r9);
        r2.h("path", r10);
        r2.h(SearchIntents.EXTRA_QUERY, r11);
        J(Act.MBSDK_URL_SCHEME, r2, true, true, false);
    }

    @Override // com.yy.hiidostatis.defs.c, com.yy.hiidostatis.defs.interf.d
    public String a() {
        return this.d.l();
    }

    @Override // com.yy.hiidostatis.defs.c, com.yy.hiidostatis.defs.interf.d
    public void b(long r7, String r9, StatisContent r10) {
        if (n.c(r9) == false) goto L6;
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "Input appa is null ", new Object[0]);
        return;
    L6:
        StatisContent r2 = new StatisContent();
        r2.g("uid", r7);
        r2.h("appa", r9);
        r2.u(r10, true);
        TrafficMonitor r11 = TrafficMonitor.instance;     // Catch: Throwable -> L17
        r2.g("alr", r11.getAlr());     // Catch: Throwable -> L17
        r2.g("als", r11.getAls());     // Catch: Throwable -> L17
        r2.g("apr", r11.getApr());     // Catch: Throwable -> L17
        r2.g("aps", r11.getAps());     // Catch: Throwable -> L17
        ScreenMonitor r8 = ScreenMonitor.instance;     // Catch: Throwable -> L17
        if (r8.getClick() >= 4) goto L10;
        int r12 = 0;
    L12:
        if (r8.getSlide() >= 3) goto L14;
        int r13 = 0;
    L15:
        r2.f("cht", r12 | r13);     // Catch: Throwable -> L17
        r2.f("pan", r8.getSlide());     // Catch: Throwable -> L17
        r2.f("tap", r8.getClick());     // Catch: Throwable -> L17
    L19:
        J(Act.MBSDK_LAUNCH, r2, true, true, true);
        return;
    L14:
        r13 = 1;
        goto L15
    L10:
        r12 = 2;
    L17:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.y(this, "reportLanuch exception=%s", new Object[]{th});
        goto L19
    }

    @Override // com.yy.hiidostatis.defs.c, com.yy.hiidostatis.defs.interf.d
    public void c(long r7, String r9) {
        if (n.c(r9) == false) goto L6;
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "Input page is null ", new Object[0]);
        return;
    L6:
        StatisContent r2 = new StatisContent();
        r2.g("uid", r7);
        r2.h("page", r9);
        J(Act.MBSDK_PAGE, r2, true, true, false);
    }

    @Override // com.yy.hiidostatis.defs.c, com.yy.hiidostatis.defs.interf.d
    public void d(String r2) {
        if (r2 != null) goto L4;
    L7:
        y();
        return;
    L4:
        if (r2.isEmpty() == true) goto L7;
        this.d.B(r2);
    }

    @Override // com.yy.hiidostatis.defs.c, com.yy.hiidostatis.defs.interf.d
    public Long e() {
        return this.c;
    }

    @Override // com.yy.hiidostatis.defs.c, com.yy.hiidostatis.defs.interf.d
    public void f(long r7, String r9, long r10) {
        if (n.c(r9) == false) goto L6;
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "Input page is null ", new Object[0]);
        return;
    L6:
        StatisContent r2 = new StatisContent();
        r2.g("uid", r7);
        r2.h("page", r9);
        r2.g("duration", r10);
        J(Act.MBSDK_PAGE_STATE, r2, true, true, true);
    }

    @Override // com.yy.hiidostatis.defs.c, com.yy.hiidostatis.defs.interf.d
    public void g(int r8, h.a r9) {
        StatisContent r2 = new StatisContent();
        r2.f("new", r8);
        K(Act.MBSDK_INSTALL, r2, true, true, true, r9);
    }

    @Override // com.yy.hiidostatis.defs.c, com.yy.hiidostatis.defs.interf.d
    public com.yy.hiidostatis.api.h h() {
        com.yy.hiidostatis.api.h r0 = new com.yy.hiidostatis.api.h();
        com.yy.hiidostatis.provider.b r1 = this.d;
        if (r1 == null) goto L5;
        r0.h(r1.n());
        r0.g(this.d.h());
        r0.f(this.d.c());
        r0.e(this.d.b());
    L5:
        return r0;
    }

    @Override // com.yy.hiidostatis.defs.c, com.yy.hiidostatis.defs.interf.d
    public void i(long r7, String r9) {
        if (this.a == null) goto L14;
        if (r9 == null) goto L14;
        if (r9.length() == 0) goto L14;
        r9 = com.yy.hiidostatis.inner.util.cipher.b.d(r9.getBytes("UTF-8"));     // Catch: Throwable -> L10
    L12:
        StatisContent r2 = new StatisContent();
        r2.g("uid", r7);
        r2.h("sdklist", r9);
        J(Act.MBSDK_SDKLIST, r2, true, true, false);
        return;
    L10:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(f.class, "encrypt exception %s", new Object[]{th});
    L14:
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "Input context is null || sdkList is null", new Object[0]);
    }

    @Override // com.yy.hiidostatis.defs.c, com.yy.hiidostatis.defs.interf.d
    public void j(long r7, Throwable r9) {
        if (this.a != null) goto L6;
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "Input context is null", new Object[0]);
        return;
    L6:
        StatisContent r2 = new StatisContent();
        r2.g("uid", r7);
        r2.h("crashmsg", z(r9));
        r2.f("rtyp", 1);
        r2.f("rot", com.yy.hiidostatis.inner.util.a.R() ? 1 : 0);
        r2.g("tram", com.yy.hiidostatis.inner.util.a.F(this.a));
        r2.g("trom", com.yy.hiidostatis.inner.util.a.D());
        r2.f("tsd", 0);
        r2.g("aram", com.yy.hiidostatis.inner.util.a.d(this.a));
        r2.g("arom", com.yy.hiidostatis.inner.util.a.c());
        r2.f("asd", 0);
        r2.h("ctyp", "1");
        r2.h("crashid", UUID.randomUUID().toString());
        if (this.c == null) goto L9;
        r2.g("ltime", (System.currentTimeMillis() - this.c.longValue()) / 1000);
    L9:
        r2.h("cpage", com.yy.hiidostatis.inner.util.c.b().d(this.a, "PREF_CPAGE", null));
        r2.h("cpkg", com.yy.hiidostatis.inner.util.a.w(this.a));
        r2.h("cthread", com.yy.hiidostatis.inner.util.h.a(this.a) + "#" + Process.myTid());
        J(Act.MBSDK_CRASH, r2, true, true, false);
    }

    @Override // com.yy.hiidostatis.defs.c
    public void k(String r1) {
    }

    @Override // com.yy.hiidostatis.defs.c, com.yy.hiidostatis.defs.interf.d
    public boolean l(long r2, StatisContent r4) {
        D(r2, r4, null);
        return true;
    }

    @Override // com.yy.hiidostatis.defs.c
    public void m(String r8, StatisContent r9, boolean r10, boolean r11) {
        I(r8, r9, r10, r10, r11, null);
    }

    @Override // com.yy.hiidostatis.defs.interf.d
    public void n(Context r2, com.yy.hiidostatis.api.h r3) {
        com.yy.hiidostatis.provider.b r4 = com.yy.hiidostatis.provider.c.a(r2, r3.b());
        r4.w(r3.c());
        r4.t(r3.a());
        r4.D(r3.d());
        this.d = r4;
        com.yy.hiidostatis.message.utils.a.h(r4.d());
        com.yy.hiidostatis.message.log.a.q(r4.d());
        A();
        B();
    }

    @Override // com.yy.hiidostatis.defs.c
    public void o(boolean r1) {
    }

    @Override // com.yy.hiidostatis.defs.c
    public void p(long r8, String r10, String r11) {
        if (this.a == null) goto L10;
        if (r11 == null) goto L10;
        if (r11.length() == 0) goto L10;
        StatisContent r3 = new StatisContent();
        r3.g("uid", r8);
        r3.h("type", r10);
        r3.h(RemoteMessageConst.Notification.CONTENT, r11);
        J(Act.MBSDK_REPORT, r3, true, true, false);
        return;
    L10:
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "Input context is null || content is null", new Object[0]);
    }

    @Override // com.yy.hiidostatis.defs.c
    public void q(long r7, String r9, String r10, String r11, String r12, String r13) {
        if (this.a != null) goto L6;
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "Input context is null!", new Object[0]);
        return;
    L6:
        StatisContent r2 = new StatisContent();
        r2.g("uid", r7);
        r2.h("actionid", r9);
        r2.h("type", r10);
        r2.h("failcode", r11);
        r2.h("failmsg", r12);
        r2.h("parm", r13);
        J(Act.MBSDK_FAILURE, r2, true, true, false);
    }

    @Override // com.yy.hiidostatis.defs.c
    public void r(int r1) {
    }

    @Override // com.yy.hiidostatis.defs.c
    public void s(long r7, String r9, String r10, long r11, String r13) {
        if (this.a != null) goto L6;
        com.yy.hiidostatis.inner.util.log.c.y(f.class, "Input context is null!", new Object[0]);
        return;
    L6:
        StatisContent r2 = new StatisContent();
        r2.g("uid", r7);
        r2.h("actionid", r9);
        r2.h("type", r10);
        r2.g("duration", r11);
        r2.h("parm", r13);
        J(Act.MBSDK_SUCCESS, r2, true, true, false);
    }

    @Override // com.yy.hiidostatis.defs.c
    public void t(long r8, DoStage r10) {
        StatisContent r2 = new StatisContent();
        r2.g("uid", r8);
        if (r10 == null) goto L5;
        r2.f("stage", r10.getValue());
    L5:
        K(Act.MBSDK_DO, r2, true, true, true, null);
    }

    @Override // com.yy.hiidostatis.defs.c
    public void u(long r8, String r10, String r11, Property r12) {
        if (n.c(r10) == false) goto L7;
        com.yy.hiidostatis.inner.util.log.c.c(this, "eid is not allow null.", new Object[0]);
        return;
    L7:
        if (r10.getBytes().length <= 256) goto L10;
        com.yy.hiidostatis.inner.util.log.c.y(this, "eid[%s] bytes[%d] must under %d bytes.", new Object[]{r10, Integer.valueOf(r10.getBytes().length), 256});
    L10:
        if (n.c(r11) == false) goto L12;
    L14:
        EventInfo r0 = new EventInfo();
        EventElementInfo r1 = new EventElementInfo(r10, 1);
        r1.addParam(r11);
        r1.setProperty(r12);
        r0.addElem(r1);
        E(r8, r0.getResult());
        return;
    L12:
        if (r11.getBytes().length <= 256) goto L14;
        com.yy.hiidostatis.inner.util.log.c.y(this, "label[%s] bytes[%d] must under %d bytes.", new Object[]{r11, Integer.valueOf(r11.getBytes().length), 256});
        goto L14
    }

    @Override // com.yy.hiidostatis.defs.c
    public void v(String r8, StatisContent r9, boolean r10, boolean r11, boolean r12) {
        I(r8, r9, r10, r10, r11, null);
    }

    public void w(com.yy.hiidostatis.defs.listener.d r2) {
        this.b.a(r2);
    }

    public void x() {
        this.d.B(null);
        this.c = null;
    }

    public void y() {
        this.d.B(com.yy.hiidostatis.inner.util.cipher.c.h(k.a()).substring(0, 20));     // Catch: Throwable -> L5
        return;
    L5:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "generateSession exception:%s", new Object[]{th});
    }
}
