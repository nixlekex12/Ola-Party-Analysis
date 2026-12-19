package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class BackupHostConfig extends a {
    private static boolean a;
    private static Map<String, String> b;
    private static Map<String, String> c;
    private static volatile boolean d;
    private static volatile List<String> e;
    private static volatile List<String> f;
    public static Map<String, String> g;
    public static Map<String, String> h;
    public static volatile boolean i;
    public static volatile boolean j;
    public static volatile boolean k;
    private static volatile List<String> l;
    private static volatile List<String> m;
    private static volatile Map<String, String> n;
    private static String o;
    private static volatile boolean p;

    @DontProguardClass
    public static class HagoLiteBackupHostConfigData {
        public List<String> cdnSuffixList;
        public List<HostPair> exactData;
        public List<HostPair> fuzzyData;
        public boolean ignoreAllSslError;
        public boolean isOpen;
        public Map<String, String> ourSdkUri;
        public boolean replaceAllHttpToHttps;
        public boolean replaceOurUrlHttpToHttps;
        List<String> replaceUrlHttpToHttps;
        List<String> replaceUrlHttpToHttpsFuzzy;
        public boolean replaceWebHttpToHttps;
        public Map<String, String> streamhostlist;
        public List<String> suffixList;

        public HagoLiteBackupHostConfigData() {
        }
    }

    @DontProguardClass
    public static class HostPair {
        public String newHost;
        public String oldHost;

        public HostPair() {
            this.oldHost = "";
            this.newHost = "";
        }

        public String toString() {
            return "HostPair{oldHost='" + this.oldHost + "', newHost='" + this.newHost + "'}";
        }
    }

    static {
        b = new HashMap();
        c = new HashMap();
        d = false;
        g = new HashMap();
        h = new HashMap();
        i = false;
        j = false;
        k = false;
        n = new HashMap(5);
        o = "{\"isOpen\":true,\"fuzzyData\":[{\"oldHost\":\".ihago.net\",\"newHost\":\".olaparty.com\"},{\"oldHost\":\".moschat.com\",\"newHost\":\".olaparty.com\"},{\"oldHost\":\"ihago.net\",\"newHost\":\"olaparty.com\"},{\"oldHost\":\"moschat.com\",\"newHost\":\"olaparty.com\"}],\"suffixList\":[\".ihago.net\",\".moschat.com\",\".kaixindou.net\",\".yy.com\"],\"streamhostlist\":{\"lpf-aliyun-sg-livepull.ihago.net\":\"lpf-aliyun-sg-livepull-a.olaparty.com\",\"lpf-aliyun-in-livepull.ihago.net\":\"lpf-aliyun-in-livepull-a.olaparty.com\",\"lpf-aliyun-id-livepull.ihago.net\":\"lpf-aliyun-id-livepull-a.olaparty.com\",\"lpf-aliyun-de-livepull.ihago.net\":\"lpf-aliyun-de-livepull-a.olaparty.com\",\"lpf-ws-br-livepull.ihago.net\":\"lpf-ws-br-livepull.olaparty.com\",\"lpf-ws-usa-livepull.ihago.net\":\"lpf-ws-us-livepull.olaparty.com\"}}";
        p = false;
        h.put("lpf-aliyun-sg-livepull.ihago.net", "lpf-aliyun-sg-livepull-a.olaparty.com");
        h.put("lpf-aliyun-in-livepull.ihago.net", "lpf-aliyun-in-livepull-a.olaparty.com");
        h.put("lpf-aliyun-id-livepull.ihago.net", "lpf-aliyun-id-livepull-a.olaparty.com");
        h.put("lpf-aliyun-de-livepull.ihago.net", "lpf-aliyun-de-livepull-a.olaparty.com");
        h.put("lpf-ws-br-livepull.ihago.net", "lpf-ws-br-livepull.olaparty.com");
        h.put("lpf-ws-usa-livepull.ihago.net", "lpf-ws-us-livepull.olaparty.com");
        if (p == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(o) == true) goto L9;
        com.yy.base.taskexecutor.u.q(new i0());
        return;
    }

    public BackupHostConfig() {
    }

    public static /* synthetic */ void a() {
        i();
    }

    public static /* synthetic */ void b(String r0) {
        j(r0);
    }

    public static String c(@NonNull String r2) {
        if (d == true) goto L6;
        m();
    L6:
        if (a == true) goto L8;
        return "";
    L8:
        if (com.yy.base.utils.p1.E(r2) == true) goto L24;
        Map<String, String> r0 = b;
        monitor-enter(r0);
        String r3 = b.get(r2);     // Catch: Throwable -> L17
        if (TextUtils.isEmpty(r3) == false) goto L15;
        r3 = "";
    L15:
        monitor-exit(r0);     // Catch: Throwable -> L17
        return r3;
    L17:
        th = move-exception;
        throw th;
    L24:
        return "";
    }

    public static String d(@NonNull String r5) {
        if (d == true) goto L6;
        m();
    L6:
        if (a == true) goto L8;
    L31:
        return r5;
    L8:
        if (com.yy.base.utils.p1.E(r5) == true) goto L31;
        Map<String, String> r0 = b;
        monitor-enter(r0);
        Set<String> r1 = c.keySet();     // Catch: Throwable -> L28
        String r2 = null;
        if (r1 != null) goto L15;
    L22:
        String r3 = null;
    L23:
        monitor-exit(r0);     // Catch: Throwable -> L28
        if (com.yy.base.utils.p1.G(r2) == true) goto L27;
        return r5;
    L27:
        return r5.replace(r3, r2);
    L15:
        if (r1.size() <= 0) goto L22;
        Iterator<String> r4 = r1.iterator();     // Catch: Throwable -> L28
    L18:
        if (r4.hasNext() == false) goto L22;
        r3 = r4.next();     // Catch: Throwable -> L28
        if (r5.endsWith(r3) == false) goto L18;
        r2 = c.get(r3);     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        throw th;
    }

    public static String e(@NonNull String r5) {
        if (d == true) goto L6;
        m();
    L6:
        if (a == true) goto L8;
        return "";
    L8:
        if (com.yy.base.utils.p1.E(r5) == true) goto L38;
        String r0 = null;
        Map<String, String> r1 = c;
        monitor-enter(r1);
        Set<String> r2 = c.keySet();     // Catch: Throwable -> L27
        if (r2 != null) goto L15;
    L22:
        monitor-exit(r1);     // Catch: Throwable -> L27
        if (TextUtils.isEmpty(r0) == false) goto L37;
        return "";
    L37:
        return r0;
    L15:
        if (r2.size() <= 0) goto L22;
        Iterator<String> r3 = r2.iterator();     // Catch: Throwable -> L27
    L18:
        if (r3.hasNext() == false) goto L22;
        String r4 = r3.next();     // Catch: Throwable -> L27
        if (r5.endsWith(r4) == false) goto L18;
        r0 = c.get(r4);     // Catch: Throwable -> L27
    L27:
        th = move-exception;
        throw th;
    L38:
        return "";
    }

    public static String f(String r5, @NonNull String r6) {
        if (d == true) goto L6;
        m();
    L6:
        if (a == true) goto L8;
    L33:
        return r5;
    L8:
        if (com.yy.base.utils.p1.E(r5) == true) goto L33;
        if (com.yy.base.utils.p1.E(r6) == true) goto L33;
        Map<String, String> r0 = c;
        monitor-enter(r0);
        Set<String> r1 = c.keySet();     // Catch: Throwable -> L30
        String r2 = null;
        if (r1 != null) goto L17;
    L24:
        String r3 = null;
    L25:
        monitor-exit(r0);     // Catch: Throwable -> L30
        if (com.yy.base.utils.p1.G(r2) == true) goto L29;
        return r5;
    L29:
        return r5.replace(r3, r2);
    L17:
        if (r1.size() <= 0) goto L24;
        Iterator<String> r4 = r1.iterator();     // Catch: Throwable -> L30
    L20:
        if (r4.hasNext() == false) goto L24;
        r3 = r4.next();     // Catch: Throwable -> L30
        if (r6.endsWith(r3) == false) goto L20;
        r2 = c.get(r3);     // Catch: Throwable -> L30
    L30:
        th = move-exception;
        throw th;
    }

    public static List<String> g() {
        if (d == true) goto L6;
        m();
    L6:
        return e;
    }

    public static String h(String r1) {
        if (d == true) goto L6;
        m();
    L6:
        return n.get(r1);
    }

    private static /* synthetic */ void i() {
        if (p == false) goto L5;
        return;
    L5:
        if (d == true) goto L9;
        o(o, true);
        return;
    }

    private static /* synthetic */ void j(String r2) {
        l(r2);
        com.yy.base.logger.m.l("BackupUrlConfig", "save!", new Object[0]);
    }

    public static String k(String r3, String r4) {
        if (com.yy.base.utils.p1.E(r3) == false) goto L5;
        return r3;
    L5:
        if (r3.startsWith("http://") == true) goto L8;
        return r3;
    L8:
        if (d == true) goto L10;
        m();
    L10:
        List<String> r0 = m;
        if (r0 != null) goto L13;
    L25:
        List<String> r5 = l;
        if (r5 != null) goto L28;
        return r3;
    L28:
        if (r5.size() <= 0) goto L52;
        Iterator<String> r6 = l.iterator();
    L31:
        if (r6.hasNext() == false) goto L54;
        String r1 = r6.next();
        if (r3.startsWith(r1) == false) goto L31;
        if (com.yy.base.utils.p1.G(r1) == false) goto L31;
        return com.yy.base.utils.t1.n(r3);
    L54:
        return r3;
    L52:
        return r3;
    L13:
        if (r0.size() <= 0) goto L25;
        if (com.yy.base.utils.p1.G(r4) == false) goto L25;
        Iterator<String> r2 = r0.iterator();
    L18:
        if (r2.hasNext() == false) goto L25;
        String r7 = r2.next();
        if (r4.endsWith(r7) == false) goto L18;
        if (com.yy.base.utils.p1.G(r7) == false) goto L18;
        return com.yy.base.utils.t1.n(r3);
    }

    private static synchronized void l(String r4) {
        monitor-enter(BackupHostConfig.class);
        com.yy.base.utils.filestorage.b.l().D(true, r4, "HagoLiteBackupHostConfig");     // Catch: Throwable -> L7
        monitor-exit(BackupHostConfig.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private static synchronized void m() {
        monitor-enter(BackupHostConfig.class);
        String r1 = com.yy.base.utils.filestorage.b.l().t(true, "HagoLiteBackupHostConfig");     // Catch: Throwable -> L10
        if (com.yy.base.utils.p1.G(r1) == false) goto L7;
        n((HagoLiteBackupHostConfigData) com.yy.base.utils.json.a.l(r1, HagoLiteBackupHostConfigData.class));     // Catch: Throwable -> L10
    L8:
        monitor-exit(BackupHostConfig.class);
        return;
    L7:
        d = true;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    private static void n(HagoLiteBackupHostConfigData r5) {
        d = true;
        if (r5 == null) goto L42;
        Map<String, String> r0 = b;
        monitor-enter(r0);
        a = r5.isOpen;     // Catch: Throwable -> L39
        b.clear();     // Catch: Throwable -> L39
        c.clear();     // Catch: Throwable -> L39
        e = null;     // Catch: Throwable -> L39
        List<String> r2 = r5.suffixList;     // Catch: Throwable -> L39
        if (r2 == null) goto L9;
        e = r2;     // Catch: Throwable -> L39
    L9:
        f = null;     // Catch: Throwable -> L39
        List<String> r1 = r5.cdnSuffixList;     // Catch: Throwable -> L39
        if (r1 == null) goto L13;
        f = r1;     // Catch: Throwable -> L39
    L13:
        if (com.yy.base.utils.r.f(r5.exactData) == true) goto L19;
        Iterator<HostPair> r3 = r5.exactData.iterator();     // Catch: Throwable -> L39
    L16:
        if (r3.hasNext() == false) goto L19;
        HostPair r4 = r3.next();     // Catch: Throwable -> L39
        b.put(r4.oldHost, r4.newHost);     // Catch: Throwable -> L39
    L19:
        if (com.yy.base.utils.r.f(r5.fuzzyData) == true) goto L25;
        Iterator<HostPair> r6 = r5.fuzzyData.iterator();     // Catch: Throwable -> L39
    L22:
        if (r6.hasNext() == false) goto L25;
        HostPair r7 = r6.next();     // Catch: Throwable -> L39
        c.put(r7.oldHost, r7.newHost);     // Catch: Throwable -> L39
    L25:
        if (r5.streamhostlist == null) goto L27;
        g = new HashMap(r5.streamhostlist);     // Catch: Throwable -> L39
    L27:
        j = r5.replaceAllHttpToHttps;     // Catch: Throwable -> L39
        i = r5.replaceOurUrlHttpToHttps;     // Catch: Throwable -> L39
        k = r5.replaceWebHttpToHttps;     // Catch: Throwable -> L39
        List<String> r8 = r5.replaceUrlHttpToHttps;     // Catch: Throwable -> L39
        if (r8 == null) goto L30;
        l = r8;     // Catch: Throwable -> L39
    L30:
        List<String> r9 = r5.replaceUrlHttpToHttpsFuzzy;     // Catch: Throwable -> L39
        if (r9 == null) goto L33;
        m = r9;     // Catch: Throwable -> L39
    L33:
        Map<String, String> r10 = r5.ourSdkUri;     // Catch: Throwable -> L39
        if (r10 == null) goto L36;
        n = r10;     // Catch: Throwable -> L39
    L36:
        com.yy.base.utils.d1.u("ignore_all_ssl_error", r5.ignoreAllSslError);     // Catch: Throwable -> L39
        monitor-exit(r0);     // Catch: Throwable -> L39
        return;
    L39:
        th = move-exception;
        throw th;
    }

    private static synchronized void o(final String r3, boolean r4) {
        monitor-enter(BackupHostConfig.class);
        p = true;     // Catch: Throwable -> L17
    L13:
        e = move-exception;
        com.yy.base.logger.m.e("BackupUrlConfig", e);     // Catch: Throwable -> L17
    L15:
        monitor-exit(BackupHostConfig.class);
        return;
    L7:
        if (com.yy.base.utils.p1.G(r3) == false) goto L9;
        com.yy.base.logger.m.l("BackupHostConfig config:", r3, new Object[0]);     // Catch: Exception -> L13 Throwable -> L17
    L9:
        n((HagoLiteBackupHostConfigData) com.yy.base.utils.json.a.l(r3, HagoLiteBackupHostConfigData.class));     // Catch: Exception -> L13 Throwable -> L17
        if (r4 == true) goto L15;
        com.yy.base.taskexecutor.u.A().execute(new j0(r3));     // Catch: Exception -> L13 Throwable -> L17
    L17:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        if (com.yy.base.env.a.c() == false) goto L7;
        return BssCode.HAGO_APP_BACKUP_HOST;
    L7:
        return BssCode.PARTY_APP_BACKUP_HOST;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r2) {
        o(r2, false);
    }
}
