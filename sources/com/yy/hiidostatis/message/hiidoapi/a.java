package com.yy.hiidostatis.message.hiidoapi;

import android.content.Context;
import android.net.wifi.WifiInfo;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiidostatis.defs.d;
import com.yy.hiidostatis.defs.obj.Act;
import com.yy.hiidostatis.inner.e;
import com.yy.hiidostatis.inner.util.hdid.g;
import com.yy.hiidostatis.inner.util.l;
import com.yy.hiidostatis.message.c;
import com.yy.hiidostatis.message.f;
import com.yy.hiidostatis.message.h;
import com.yy.hiidostatis.message.k;
import com.yy.hiidostatis.provider.GlobalProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class a implements h {
    private volatile boolean a;
    private volatile boolean b;
    private volatile boolean c;
    private com.yy.hiidostatis.provider.b d;
    private f e;
    private ConcurrentLinkedQueue<StatisContent> f;
    private ConcurrentHashMap<Integer, h.a> g;
    private k h;
    private AtomicInteger i;
    private c j;

    /* JADX INFO: renamed from: com.yy.hiidostatis.message.hiidoapi.a$a, reason: collision with other inner class name */
    class RunnableC1020a implements Runnable {
        final /* synthetic */ a a;

        RunnableC1020a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.d(this.a).commit();     // Catch: Exception -> L4
        L44:
            ArrayList r1 = new ArrayList(a.e(this.a).size() + 10);     // Catch: Throwable -> L41
            ArrayList r2 = new ArrayList();     // Catch: Throwable -> L41
            ArrayList r3 = null;
            StringBuilder r4 = new StringBuilder();     // Catch: Throwable -> L41
            StringBuilder r5 = new StringBuilder();     // Catch: Throwable -> L41
            boolean r6 = false;
        L9:
            if (a.e(this.a).isEmpty() == true) goto L24;
            StatisContent r7 = (StatisContent) a.e(this.a).poll();     // Catch: Throwable -> L41
            if (a.f(this.a).containsKey(Integer.valueOf(r7.q())) == false) goto L16;
            if (r3 != null) goto L14;
            r3 = new ArrayList();     // Catch: Throwable -> L41
        L14:
            r3.add(a.f(this.a).remove(Integer.valueOf(r7.q())));     // Catch: Throwable -> L41
        L16:
            if (r7.p() != StatisContent.Priority.PRIORITY_HIGH) goto L18;
            r6 = true;
        L18:
            a.g(this.a, r7);     // Catch: Throwable -> L41
            if (r7.t() == true) goto L21;
            r1.add(r7);     // Catch: Throwable -> L41
            r5.append(r7.o());     // Catch: Throwable -> L41
            r5.append(",");     // Catch: Throwable -> L41
            goto L9
        L21:
            r2.add(r7);     // Catch: Throwable -> L41
            r4.append(r7.o());     // Catch: Throwable -> L41
            r4.append(",");     // Catch: Throwable -> L41
            goto L9
        L24:
            if (r1.isEmpty() == true) goto L26;
            int r8 = a.h(this.a).a(r1);     // Catch: Throwable -> L41
            com.yy.hiidostatis.message.log.a.s(r5.toString());     // Catch: Throwable -> L41
        L28:
            if (r2.isEmpty() == true) goto L30;
            r8 = a.h(this.a).b(r2);     // Catch: Throwable -> L41
            com.yy.hiidostatis.message.log.a.s(r4.toString());     // Catch: Throwable -> L41
        L30:
            a.i(this.a, r3);     // Catch: Throwable -> L41
            com.yy.hiidostatis.inner.util.log.c.m(this, "save count:" + a.j(this.a).addAndGet(r1.size()), new Object[0]);     // Catch: Throwable -> L41
            if (r6 == false) goto L33;
        L38:
            a.l(this.a).execute();     // Catch: Throwable -> L41
            goto L39
        L33:
            if (r8 >= a.k(this.a).f()) goto L38;
            if (com.yy.hiidostatis.provider.c.c() == null) goto L39;
            if (com.yy.hiidostatis.provider.c.c().j() != 0) goto L39;
        L26:
            r8 = 0;
        L39:
            a.m(this.a, false);
            return;
        L4:
            e = move-exception;
            e.printStackTrace();
            goto L44
        }
    }

    class b implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ a b;

        b(a r1, List r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator r0 = this.a.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((h.a) r0.next()).a(true);
            goto L4
        L6:
            this.a.clear();
        }
    }

    public a(com.yy.hiidostatis.provider.b r2, c r3) {
        this.f = new ConcurrentLinkedQueue();
        this.g = new ConcurrentHashMap();
        this.i = new AtomicInteger();
        this.d = r2;
        this.j = r3;
    }

    static /* synthetic */ c d(a r0) {
        return r0.j;
    }

    static /* synthetic */ ConcurrentLinkedQueue e(a r0) {
        return r0.f;
    }

    static /* synthetic */ ConcurrentHashMap f(a r0) {
        return r0.g;
    }

    static /* synthetic */ void g(a r0, StatisContent r1) {
        r0.p(r1);
    }

    static /* synthetic */ f h(a r0) {
        return r0.e;
    }

    static /* synthetic */ void i(a r0, List r1) {
        r0.o(r1);
    }

    static /* synthetic */ AtomicInteger j(a r0) {
        return r0.i;
    }

    static /* synthetic */ com.yy.hiidostatis.provider.b k(a r0) {
        return r0.d;
    }

    static /* synthetic */ k l(a r0) {
        return r0.h;
    }

    static /* synthetic */ boolean m(a r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    private void o(List<h.a> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        l.d().a(new b(this, r3));
    }

    private void p(StatisContent r4) {
        q(r4);
        if (r4.r() == true) goto L7;
        if (r4.s() == true) goto L7;
    L13:
        if (this.d.m() == null) goto L15;
        r4.g("uid", this.d.m().a());
    L15:
        r4.h("act", r4.l());
        r4.h("app", this.d.b());
        r4.h("appkey", this.d.c());
        r4.h(RemoteMessageConst.FROM, this.d.h());
        r4.h("ver", this.d.n());
        r4.h("sessionid", this.d.l());
        r4.g("hd_autoid", r4.m());
        r4.f("hd_crepid", this.j.b());
        if (this.d.e() == null) goto L18;
        r4.h("mdsr", this.d.e());
    L18:
        r4.h("timezone", com.yy.hiidostatis.inner.util.a.C());
        if (this.d.o() == false) goto L22;
        r4.h("gaid", g.c(this.d.d()));
        return;
    L22:
        return;
    L7:
        if (r4.r() == false) goto L10;
        com.yy.hiidostatis.inner.implementation.b.b(this.d.d(), r4, r4.l(), "3.7.9-duowan");
    L10:
        if (r4.s() == false) goto L13;
        com.yy.hiidostatis.inner.implementation.b.c(this.d.d(), r4);
        goto L13
    }

    private void q(StatisContent r13) {
        String r1 = r13.l();     // Catch: Throwable -> L41
        Context r2 = this.d.d();     // Catch: Throwable -> L41
        if (r1.equals(Act.MBSDK_INSTALL.toString()) == false) goto L7;
        r13.h("htype", com.yy.hiidostatis.inner.util.hdid.f.f(r2));     // Catch: Throwable -> L41
        r13.f("hfrom", com.yy.hiidostatis.inner.util.hdid.f.c(r2));     // Catch: Throwable -> L41
        r13.g("htime", com.yy.hiidostatis.inner.util.hdid.f.a(r2));     // Catch: Throwable -> L41
        r13.h("sdpm", com.yy.hiidostatis.inner.util.hdid.f.e(r2));     // Catch: Throwable -> L41
    L42:
        return;
    L7:
        int r8 = 1;
        if (r1.equals(Act.MBSDK_RUN.toString()) == false) goto L18;
        if (com.yy.hiidostatis.inner.util.a.R() == true) goto L13;
        r8 = 0;
    L13:
        r13.f("root", r8);     // Catch: Throwable -> L41
        WifiInfo r0 = com.yy.hiidostatis.inner.util.a.N(r2);     // Catch: Throwable -> L41
        if (r0 == null) goto L42;
        r13.h("bssid", r0.getBSSID());     // Catch: Throwable -> L41
        r13.h("ssid", r0.getSSID());     // Catch: Throwable -> L41
        r13.f("rssi", r0.getRssi());     // Catch: Throwable -> L41
        goto L42
    L18:
        if (r1.equals(Act.MBSDK_DO.toString()) == false) goto L25;
        r13.h("htype", com.yy.hiidostatis.inner.util.hdid.f.f(r2));     // Catch: Throwable -> L41
        r13.f("hfrom", com.yy.hiidostatis.inner.util.hdid.f.c(r2));     // Catch: Throwable -> L41
        r13.g("htime", com.yy.hiidostatis.inner.util.hdid.f.a(r2));     // Catch: Throwable -> L41
        r13.h("sdpm", com.yy.hiidostatis.inner.util.hdid.f.e(r2));     // Catch: Throwable -> L41
        r13.h("srvtm", e.d(r2, com.yy.hiidostatis.pref.a.l(this.d.c())).g());     // Catch: Throwable -> L22
    L22:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "get srvtm error,%s", new Object[]{th});     // Catch: Throwable -> L41
        goto L42
    L25:
        if (r1.equals(Act.MBSDK_EVENT.toString()) == false) goto L31;
        r13.h("srvtm", e.d(r2, com.yy.hiidostatis.pref.a.l(this.d.c())).g());     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c(this, "get srvtm error,%s", new Object[]{th});     // Catch: Throwable -> L41
        goto L42
    L31:
        if (r1.equals(Act.MBSDK_APPLIST.toString()) == false) goto L42;
        String r3 = r13.b("applist");     // Catch: Throwable -> L41
        if (r3 == null) goto L42;
        if (r3.isEmpty() == true) goto L42;
        String r4 = com.yy.hiidostatis.inner.util.cipher.c.h(r13.b("act") + r13.b(CrashHianalyticsData.TIME) + "HiidoData").toLowerCase().substring(0, 8);     // Catch: Throwable -> L39
        com.yy.hiidostatis.inner.util.log.c.x(d.class, "des key is %s", new Object[]{r4});     // Catch: Throwable -> L39
        r13.h("applist", com.yy.hiidostatis.inner.util.cipher.c.f(r3, r4));     // Catch: Throwable -> L39
    L39:
        r13.h("applist", "");     // Catch: Throwable -> L41
    }

    @Override // com.yy.hiidostatis.message.h
    public boolean a(StatisContent r4, h.a r5) {
        com.yy.hiidostatis.message.log.a.j(this.d.c(), r4);
        if (this.b == false) goto L7;
    L4:
        com.yy.hiidostatis.message.log.a.l(r4.l(), r4.o());
        return false;
    L7:
        if (this.f.size() <= 3000) goto L9;
        com.yy.hiidostatis.inner.util.log.c.c(this, "cache out size", new Object[0]);
        goto L4
    L9:
        StatisContent r6 = r4.j();
        r6.w(this.j.c(r6.l()));
        if (r5 == null) goto L12;
        this.g.put(Integer.valueOf(r6.q()), r5);
    L12:
        this.f.add(r6);
        n();
        return true;
    }

    @Override // com.yy.hiidostatis.message.h
    public boolean b(StatisContent r2) {
        return a(r2, null);
    }

    @Override // com.yy.hiidostatis.message.h
    public void c(boolean r4) {
        if (r4 == false) goto L5;
        GlobalProvider r5 = GlobalProvider.instance;
        this.e = (f) r5.get(f.class, this.d);
        this.h = (k) r5.get("SEND_MODULE_TASK", this.d);
        this.a = true;
        this.b = false;
        return;
    L5:
        this.b = true;
    }

    public void n() {
        if (this.c == false) goto L5;
        return;
    L5:
        if (this.a == false) goto L10;
        this.c = true;
        l.d().a(new RunnableC1020a(this));
        return;
    }
}
