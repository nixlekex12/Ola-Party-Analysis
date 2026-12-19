package com.huawei.hms.framework.network.grs;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.network.grs.g.h;
import com.huawei.hms.framework.network.grs.g.i;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static final String i = "c";
    private static final ExecutorService j = null;
    private static AtomicInteger k;
    private GrsBaseInfo a;
    private Context b;
    private h c;
    private com.huawei.hms.framework.network.grs.e.a d;
    private com.huawei.hms.framework.network.grs.e.c e;
    private com.huawei.hms.framework.network.grs.e.c f;
    private com.huawei.hms.framework.network.grs.a g;
    private FutureTask<Boolean> h;

    class a implements Callable<Boolean> {
        final /* synthetic */ Context a;
        final /* synthetic */ GrsBaseInfo b;
        final /* synthetic */ c c;

        a(c r1, Context r2, GrsBaseInfo r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.concurrent.Callable
        public Boolean call() {
            c.a(this.c, new h());
            c.a(this.c, new com.huawei.hms.framework.network.grs.e.c(this.a, GrsApp.getInstance().getBrand("_") + "share_pre_grs_conf_"));
            c.b(this.c, new com.huawei.hms.framework.network.grs.e.c(this.a, GrsApp.getInstance().getBrand("_") + "share_pre_grs_services_"));
            c r0 = this.c;
            c.a(r0, new com.huawei.hms.framework.network.grs.e.a(c.b(r0), c.c(this.c), c.a(this.c)));
            c r1 = this.c;
            c.a(r1, new com.huawei.hms.framework.network.grs.a(c.e(r1), c.d(this.c), c.a(this.c), c.c(this.c)));
            if (c.c().incrementAndGet() > 2) goto L5;
        L6:
            new com.huawei.hms.framework.network.grs.f.b(this.a, this.b, true).a(this.b);
        L7:
            String r2 = new com.huawei.hms.framework.network.grs.g.k.c(this.b, this.a).c();
            Logger.v(c.d(), "scan serviceSet is:" + r2);
            String r3 = c.c(this.c).a("services", "");
            String r4 = i.a(r3, r2);
            if (TextUtils.isEmpty(r4) == true) goto L12;
            c.c(this.c).b("services", r4);
            Logger.i(c.d(), "postList is:" + StringUtils.anonymizeMessage(r4));
            Logger.i(c.d(), "currentServices:" + StringUtils.anonymizeMessage(r3));
            if (r4.equals(r3) == true) goto L12;
            c.a(this.c).a(c.e(this.c).getGrsParasKey(true, true, this.a));
            c.a(this.c).a(new com.huawei.hms.framework.network.grs.g.k.c(this.b, this.a), null, c.c(this.c));
        L12:
            c r5 = this.c;
            c.a(r5, c.b(r5).a());
            c.d(this.c).b(this.b, this.a);
            return Boolean.TRUE;
        L5:
            if (com.huawei.hms.framework.network.grs.f.b.a(this.a.getPackageName(), c.e(this.c)) != null) goto L7;
            goto L6
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Boolean call() {
            return call();
        }
    }

    static {
        j = ExecutorsUtils.newSingleThreadExecutor("GRS_GrsClient-Init");
        k = new AtomicInteger(0);
    }

    c(Context r5, GrsBaseInfo r6) {
        this.h = null;
        if (r5.getApplicationContext() == null) goto L6;
        r5 = r5.getApplicationContext();
    L6:
        this.b = r5;
        a(r6);
        GrsBaseInfo r7 = this.a;
        FutureTask<Boolean> r1 = new FutureTask(new a(this, this.b, r7));
        this.h = r1;
        j.execute(r1);
        Logger.i(i, "GrsClient Instance is init, GRS SDK version: %s, GrsBaseInfoParam: app_name=%s, reg_country=%s, ser_country=%s, issue_country=%s", new Object[]{com.huawei.hms.framework.network.grs.h.a.a(), r7.getAppName(), r6.getRegCountry(), r6.getSerCountry(), r6.getIssueCountry()});
    }

    c(GrsBaseInfo r2) {
        this.h = null;
        a(r2);
    }

    static /* synthetic */ com.huawei.hms.framework.network.grs.a a(c r0, com.huawei.hms.framework.network.grs.a r1) {
        r0.g = r1;
        return r1;
    }

    static /* synthetic */ com.huawei.hms.framework.network.grs.e.a a(c r0, com.huawei.hms.framework.network.grs.e.a r1) {
        r0.d = r1;
        return r1;
    }

    static /* synthetic */ com.huawei.hms.framework.network.grs.e.c a(c r0, com.huawei.hms.framework.network.grs.e.c r1) {
        r0.e = r1;
        return r1;
    }

    static /* synthetic */ h a(c r0) {
        return r0.c;
    }

    static /* synthetic */ h a(c r0, h r1) {
        r0.c = r1;
        return r1;
    }

    private void a(GrsBaseInfo r4) {
        this.a = r4.clone();     // Catch: CloneNotSupportedException -> L4
        return;
    L4:
        e = move-exception;
        Logger.w(i, "GrsClient catch CloneNotSupportedException", e);
        this.a = r4.copy();
    }

    static /* synthetic */ void a(c r0, Map r1) {
        r0.a(r1);
    }

    private void a(Map<String, ?> r7) {
        if (r7 != null) goto L4;
    L23:
        Logger.v(i, "sp's content is empty.");
        return;
    L4:
        if (r7.isEmpty() == true) goto L23;
        Iterator<String> r8 = r7.keySet().iterator();
    L8:
        if (r8.hasNext() == false) goto L22;
        String r0 = r8.next();
        if (r0.endsWith(CrashHianalyticsData.TIME) == false) goto L8;
        String r1 = this.e.a(r0, "");
        long r3 = 0;
        if (TextUtils.isEmpty(r1) == true) goto L20;
        if (r1.matches("\\d+") == false) goto L20;
        r3 = Long.parseLong(r1);     // Catch: NumberFormatException -> L17
    L17:
        e = move-exception;
        Logger.w(i, "convert expire time from String to Long catch NumberFormatException.", e);
    L20:
        if (a(r3) == true) goto L8;
        Logger.i(i, "init interface auto clear some invalid sp's data.");
        String r2 = r0.substring(0, r0.length() - 4);
        this.e.a(r2);
        this.e.a(r0);
        this.e.a(r2 + "ETag");
        goto L8
    }

    private boolean a(long r4) {
        if ((System.currentTimeMillis() - r4) > 604800000) goto L5;
        return true;
    L5:
        return false;
    }

    static /* synthetic */ com.huawei.hms.framework.network.grs.e.c b(c r0) {
        return r0.e;
    }

    static /* synthetic */ com.huawei.hms.framework.network.grs.e.c b(c r0, com.huawei.hms.framework.network.grs.e.c r1) {
        r0.f = r1;
        return r1;
    }

    static /* synthetic */ com.huawei.hms.framework.network.grs.e.c c(c r0) {
        return r0.f;
    }

    static /* synthetic */ AtomicInteger c() {
        return k;
    }

    static /* synthetic */ com.huawei.hms.framework.network.grs.e.a d(c r0) {
        return r0.d;
    }

    static /* synthetic */ String d() {
        return i;
    }

    static /* synthetic */ GrsBaseInfo e(c r0) {
        return r0.a;
    }

    private boolean e() {
        FutureTask<Boolean> r0 = this.h;
        if (r0 != null) goto L18;
        return false;
    L18:
    L22:
        return r0.get(8, TimeUnit.SECONDS).booleanValue();
    L11:
        e = e;
        String r2 = i;
        String r3 = "init compute task interrupted.";
    L15:
        Logger.w(r2, r3, e);
        return false;
    L16:
        Logger.i(i, "init compute task canceled.");
        return false;
    L13:
        e = e;
        r2 = i;
        r3 = "init compute task failed.";
    L10:
        Logger.w(i, "init compute task timed out");
        return false;
    L8:
        e = e;
        r2 = i;
        r3 = "init compute task occur unknown Exception";
        goto L15
    }

    String a(String r3, String r4) {
        if (this.a == null) goto L12;
        if (r3 == null) goto L12;
        if (r4 == null) goto L12;
        if (e() == true) goto L10;
        return null;
    L10:
        return this.g.a(r3, r4, this.b);
    L12:
        Logger.w(i, "invalid para!");
        return null;
    }

    Map<String, String> a(String r3) {
        if (this.a == null) goto L12;
        if (r3 == null) goto L12;
        if (e() == false) goto L11;
        return this.g.a(r3, this.b);
    L11:
        return new HashMap();
    L12:
        Logger.w(i, "invalid para!");
        return new HashMap();
    }

    void a() {
        if (e() == true) goto L5;
        return;
    L5:
        String r0 = this.a.getGrsParasKey(true, true, this.b);
        this.e.a(r0);
        this.e.a(r0 + CrashHianalyticsData.TIME);
        this.e.a(r0 + "ETag");
        this.c.a(r0);
    }

    void a(String r3, IQueryUrlsCallBack r4) {
        if (r4 != null) goto L6;
        Logger.w(i, "IQueryUrlsCallBack is must not null for process continue.");
        return;
    L6:
        if (this.a == null) goto L14;
        if (r3 == null) goto L14;
        if (e() == false) goto L12;
        this.g.a(r3, r4, this.b);
        return;
    L12:
        Logger.i(i, "grs init task has not completed.");
        r4.onCallBackFail(-7);
        return;
    L14:
        r4.onCallBackFail(-6);
    }

    void a(String r3, String r4, IQueryUrlCallBack r5) {
        if (r5 != null) goto L6;
        Logger.w(i, "IQueryUrlCallBack is must not null for process continue.");
        return;
    L6:
        if (this.a == null) goto L15;
        if (r3 == null) goto L15;
        if (r4 == null) goto L15;
        if (e() == false) goto L13;
        this.g.a(r3, r4, r5, this.b);
        return;
    L13:
        Logger.i(i, "grs init task has not completed.");
        r5.onCallBackFail(-7);
        return;
    L15:
        r5.onCallBackFail(-6);
    }

    boolean a(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L14:
        return false;
    L8:
        if (c.class != r4.getClass()) goto L14;
        if ((r4 instanceof c) == false) goto L14;
        return this.a.compare(((c) r4).a);
    }

    boolean b() {
        if (e() == true) goto L5;
        return false;
    L5:
        GrsBaseInfo r0 = this.a;
        if (r0 == null) goto L12;
        Context r2 = this.b;
        if (r2 == null) goto L12;
        this.d.a(r0, r2);
        return true;
    L12:
        return false;
    }
}
