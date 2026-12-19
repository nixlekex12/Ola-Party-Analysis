package com.yy.appbase.unifyconfig.config.opt.net.prevent;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.g;
import com.yy.base.utils.p1;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a extends com.yy.appbase.unifyconfig.config.a {
    private static NetPreventDuplicateConfigData a;

    /* JADX INFO: renamed from: com.yy.appbase.unifyconfig.config.opt.net.prevent.a$a, reason: collision with other inner class name */
    class RunnableC0788a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ a b;

        RunnableC0788a(a r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a(this.b, this.a);
        }
    }

    public a() {
    }

    static /* synthetic */ void a(a r0, String r1) {
        r0.parseConfigInner(r1);
    }

    public static int b(int r3) {
        NetPreventDuplicateConfigData r0 = a;
        if (r0 != null) goto L6;
        return 0;
    L6:
        if (r3 != 1) goto L10;
        return r0.httpCacheEffectiveTime;
    L10:
        if (r3 == 2) goto L12;
        return 0;
    L12:
        return r0.protoCacheEffectiveTime;
    }

    public static NetPreventDuplicateConfigItem c(int r9, String r10, String r11, String r12) {
        if (r9 != 1) goto L11;
        NetPreventDuplicateConfigData r13 = a;
        if (r13 == null) goto L19;
        List<NetPreventDuplicateConfigItem> r14 = r13.httpItems;
        if (r14 == null) goto L19;
        if (r14.size() <= 0) goto L19;
        List<NetPreventDuplicateConfigItem> r15 = a.httpItems;
    L20:
        if (r15 == null) goto L57;
        Iterator<NetPreventDuplicateConfigItem> r16 = r15.iterator();
        String r3 = null;
    L23:
        if (r16.hasNext() == false) goto L57;
        NetPreventDuplicateConfigItem r4 = r16.next();
        boolean r6 = false;
        if (p1.E(r10) == false) goto L27;
    L30:
        boolean r5 = true;
    L31:
        if (r5 == false) goto L33;
    L35:
        if (r5 == true) goto L42;
        if (p1.G(r4.uri) == false) goto L42;
        if (r3 != null) goto L40;
        r3 = r10.split("\\?", 2)[0];
    L40:
        r5 = r3.endsWith(r4.uri);
    L42:
        if (p1.E(r11) == false) goto L44;
    L47:
        boolean r7 = true;
    L49:
        if (p1.E(r12) == false) goto L51;
    L52:
        r6 = true;
    L53:
        if (r5 == false) goto L23;
        if (r7 == false) goto L23;
        if (r6 == false) goto L23;
        return r4;
    L51:
        if (p1.k(r4.methodName, r12) == false) goto L53;
    L44:
        if (p1.k(r4.serviceName, r11) == true) goto L47;
        r7 = false;
        goto L49
    L33:
        if (p1.G(r4.uri) == false) goto L35;
        r5 = r10.endsWith(r4.uri);
        goto L35
    L27:
        if (p1.k(r4.uri, r10) == true) goto L30;
        r5 = false;
    L57:
        return null;
    L19:
        r15 = null;
        goto L20
    L11:
        if (r9 != 2) goto L19;
        NetPreventDuplicateConfigData r17 = a;
        if (r17 == null) goto L19;
        List<NetPreventDuplicateConfigItem> r18 = r17.protoItems;
        if (r18 == null) goto L19;
        if (r18.size() <= 0) goto L19;
        r15 = a.protoItems;
        goto L20
    }

    public static boolean d(int r3) {
        NetPreventDuplicateConfigData r0 = a;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r3 != 1) goto L10;
        return r0.httpSwtichOn;
    L10:
        if (r3 == 2) goto L12;
        return false;
    L12:
        return r0.protoSwtichOn;
    }

    public static boolean e() {
        NetPreventDuplicateConfigData r0 = a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.statCalculationTime;
    }

    public static boolean f() {
        NetPreventDuplicateConfigData r0 = a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.statRequestStatus;
    }

    public static boolean g() {
        NetPreventDuplicateConfigData r0 = a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.statSwitchOn;
    }

    private void parseConfigInner(String r6) {
        a = (NetPreventDuplicateConfigData) com.yy.base.utils.json.a.j(r6, NetPreventDuplicateConfigData.class);     // Catch: Exception -> L11
        if (g.e() == false) goto L6;
        m.l("NetPreventDuplicateConfig", "parse config: %s", new Object[]{r6});     // Catch: Exception -> L11
    L7:
        NetPreventDuplicateConfigData r7 = a;     // Catch: Exception -> L11
        if (r7 == null) goto L20;
        m.l("NetPreventDuplicateConfig", "http switch:%b, time:%d; proto switch:%b, time:%d", new Object[]{Boolean.valueOf(r7.httpSwtichOn), Integer.valueOf(a.httpCacheEffectiveTime), Boolean.valueOf(a.httpSwtichOn), Integer.valueOf(a.protoCacheEffectiveTime)});     // Catch: Exception -> L11
        return;
    L20:
        return;
    L6:
        m.l("NetPreventDuplicateConfig", "parse config: %d", new Object[]{Integer.valueOf(r6.length())});     // Catch: Exception -> L11
    L11:
        e = move-exception;
        if (g.e() == true) goto L17;
        m.c("NetPreventDuplicateConfig", "parse config error: %s", e, new Object[0]);
        return;
    L17:
        throw new RuntimeException(e);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.NET_PREVENTDUPLICATE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r4) {
        if (p1.E(r4) == false) goto L7;
        m.d("NetPreventDuplicateConfig", "config is empty!", new Object[0]);
        return;
    L7:
        if (u.O() == false) goto L9;
        u.r(new RunnableC0788a(this, r4), 0);
        return;
    L9:
        parseConfigInner(r4);
    }
}
