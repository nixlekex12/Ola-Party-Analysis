package com.yy.abtest.configmanager;

import android.os.SystemClock;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.abtest.StateCode;
import com.yy.abtest.http.e;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a implements com.yy.abtest.b {
    protected com.yy.abtest.core.a a;
    protected com.yy.abtest.utils.c b;
    protected Map<String, com.yy.abtest.config.a> c;
    private boolean d;
    private String e;

    /* JADX INFO: renamed from: com.yy.abtest.configmanager.a$a, reason: collision with other inner class name */
    class RunnableC0721a implements Runnable {
        final /* synthetic */ a a;

        RunnableC0721a(a r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            Long r0 = Long.valueOf(SystemClock.currentThreadTimeMillis());
            Map<String, com.yy.abtest.config.a> r1 = this.a.b.a();
            com.yy.abtest.utils.d.c("ConfigManagerBase " + a.c(this.a) + ", getAllExptConfig cost=" + (SystemClock.currentThreadTimeMillis() - r0.longValue()));
            a r2 = this.a;
            if (r2.c != null) goto L8;
            r2.c = r1;
            com.yy.abtest.utils.d.c("ConfigManagerBase, init configs size=" + r1.size());
            Iterator<Map.Entry<String, com.yy.abtest.config.a>> r3 = r1.entrySet().iterator();
        L6:
            if (r3.hasNext() == false) goto L8;
            Map.Entry<String, com.yy.abtest.config.a> r4 = r3.next();
            com.yy.abtest.utils.d.c(r4.getKey() + " groudValue:" + r4.getValue().b + " groudValue:" + r4.getValue().c.toString());
        L8:
            com.yy.abtest.utils.d.c("init " + a.c(this.a));
        }
    }

    class b implements Runnable {
        final /* synthetic */ Map a;
        final /* synthetic */ a b;

        b(a r1, Map r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.abtest.utils.d.c("saveConfigToDB " + a.c(this.b));
            Long r0 = Long.valueOf(SystemClock.currentThreadTimeMillis());
            Iterator r1 = this.a.entrySet().iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            Map.Entry r2 = (Map.Entry) r1.next();
            com.yy.abtest.utils.d.c(((String) r2.getKey()) + " groudValue:" + ((com.yy.abtest.config.a) r2.getValue()).b + " groudValue:" + ((com.yy.abtest.config.a) r2.getValue()).c.toString());
            goto L4
        L6:
            this.b.b.b(this.a);
            com.yy.abtest.utils.d.c("ConfigManagerBase " + a.c(this.b) + ", saveConfigToDB cost=" + (SystemClock.currentThreadTimeMillis() - r0.longValue()));
        }
    }

    class c implements com.yy.abtest.http.d {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        c(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.yy.abtest.http.d
        public String getUrl() {
            return this.a;
        }
    }

    class d implements com.yy.abtest.http.b {
        final /* synthetic */ a a;

        d(a r1) {
            this.a = r1;
        }

        @Override // com.yy.abtest.http.b
        public void a(e r3) {
            if (r3 != null) goto L4;
        L7:
            com.yy.abtest.utils.d.b("ConfigManagerBase onResponse fail");
            a r4 = this.a;
            com.yy.abtest.core.a r0 = r4.a;
            if (r0 == null) goto L12;
            r0.C(a.c(r4), StateCode.STATE4_SDK_ERROR.ordinal());
            return;
        L12:
            return;
        L4:
            if (r3.getBody().equals("") == true) goto L7;
            com.yy.abtest.utils.d.c("ConfigManagerBase onResponse: " + r3.getBody());
            this.a.g(r3.getBody());
        }

        @Override // com.yy.abtest.http.b
        public void onFail(String r3) {
            com.yy.abtest.utils.d.b("ConfigManagerBaseonFailure: " + r3);
            a r4 = this.a;
            com.yy.abtest.core.a r0 = r4.a;
            if (r0 == null) goto L6;
            r0.C(a.c(r4), StateCode.STATE3_HTTP_FAIL.ordinal());
            return;
        }
    }

    public a(com.yy.abtest.core.a r2, String r3) {
        this.e = r3;
        this.a = r2;
        this.b = new com.yy.abtest.utils.c(r2, r3);
    }

    static /* synthetic */ String c(a r0) {
        return r0.e;
    }

    @Override // com.yy.abtest.b
    public com.yy.abtest.config.a a(String r4) {
        monitor-enter(this);
        Map<String, com.yy.abtest.config.a> r0 = this.c;     // Catch: Throwable -> L11
        if (r0 == null) goto L8;
        com.yy.abtest.config.a r1 = r0.get(r4);     // Catch: Throwable -> L11
        if (r1 != null) goto L9;
        com.yy.abtest.utils.d.a("ConfigManagerBase config has no key " + r4);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
        return r1;
    L8:
        r1 = null;
    L11:
        th = move-exception;
        throw th;
    }

    public void d(String r3) {
        if (this.a.q() == null) goto L5;
        com.yy.abtest.http.c r0 = this.a.q();
    L6:
        if (r0 != null) goto L9;
        com.yy.abtest.utils.d.b("ConfigManagerBase get httpClient is null " + this.e);
        this.a.C(this.e, StateCode.STATE5_SDK_ERROR2.ordinal());
        return;
    L9:
        r0.a(new c(this, r3), new d(this));
        return;
    L5:
        r0 = com.yy.abtest.http.a.b();
        goto L6
    }

    protected String e(String r6, Map<String, String> r7) {
        if (r6 == null) goto L12;
        if (r7 == null) goto L12;
        Iterator<String> r0 = r7.keySet().iterator();
    L6:
        if (r0.hasNext() == false) goto L12;
        String r1 = r0.next();
        if (r6.indexOf("?") != (-1)) goto L10;
        String r8 = r6 + "?";
    L11:
        r6 = r8 + r1 + ContainerUtils.KEY_VALUE_DELIMITER + URLEncoder.encode(r7.get(r1));
        goto L6
    L10:
        r8 = r6 + ContainerUtils.FIELD_DELIMITER;
    L12:
        return r6;
    }

    public void f(String r3) {
        com.yy.abtest.core.a r0 = this.a;
        if (r0 == null) goto L6;
        r0.C(r3, StateCode.NORMAL.ordinal());
        return;
    }

    protected abstract void g(String r1);

    protected void h(Map<String, com.yy.abtest.config.a> r3) {
        com.yy.abtest.utils.b.c().a(new b(this, r3));
    }

    @Override // com.yy.abtest.b
    public synchronized void init() {
        monitor-enter(this);
        com.yy.abtest.utils.d.c("ConfigManagerBase, init " + this.e);     // Catch: Throwable -> L8
        if (this.d == true) goto L6;
        com.yy.abtest.utils.b.c().a(new RunnableC0721a(this));     // Catch: Throwable -> L8
        this.d = true;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        throw th;
    }
}
