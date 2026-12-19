package com.yy.gslbsdk.control;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.yy.gslbsdk.cache.DataCacheMgr;
import com.yy.gslbsdk.cache.DataV6CacheMgr;
import com.yy.gslbsdk.cache.e;
import com.yy.gslbsdk.db.ResultTB;
import com.yy.gslbsdk.protocol.g;
import com.yy.gslbsdk.protocol.h;
import com.yy.gslbsdk.protocol.i;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    private final com.yy.gslbsdk.cache.d a;
    private final e b;
    private final AtomicInteger c;

    /* JADX INFO: renamed from: com.yy.gslbsdk.control.a$a, reason: collision with other inner class name */
    class C0994a implements com.yy.gslbsdk.thread.a.b {
        final /* synthetic */ com.yy.gslbsdk.device.b a;
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ Context d;
        final /* synthetic */ long e;
        final /* synthetic */ a f;

        C0994a(a r1, com.yy.gslbsdk.device.b r2, String r3, int r4, Context r5, long r6) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        @Override // com.yy.gslbsdk.thread.a.b
        public void a(String r14) {
            com.yy.gslbsdk.statistic.c r0 = new com.yy.gslbsdk.statistic.c();
            r0.g(this.a.a());
            r0.d(this.b);
            r0.k(TextUtils.equals(this.b, com.yy.gslbsdk.util.c.D) ? 1 : 0);
            r0.h(this.a);
            long r1 = SystemClock.uptimeMillis();
            String r3 = this.b;
            if (com.yy.gslbsdk.util.c.N == 0) goto L5;
            boolean r4 = true;
        L6:
            String[] r5 = i.a(r3, r4);
            r0.l((int) (SystemClock.uptimeMillis() - r1));
            Locale r7 = Locale.US;
            if (r5 == null) goto L9;
            String r15 = String.format(r7, "handle thread[%s] server = %s, ts = %d, res: %s-%s", new Object[]{r14, this.b, Integer.valueOf(r0.a()), r5[0], r5[1]});
        L10:
            com.yy.gslbsdk.util.e.d("IpVersionController", r15);
            int r16 = -999;
            if (r5 != null) goto L88;
            r0.e(-999);     // Catch: Throwable -> L29
            r0.f("result is null");     // Catch: Throwable -> L29
            com.yy.gslbsdk.util.e.b("IpVersionController", "update server ip request error");     // Catch: Throwable -> L29
            r0.o((int) (SystemClock.uptimeMillis() - this.e));
            com.yy.gslbsdk.control.b r17 = this.a.d();
            if (r17.a() == false) goto L21;
            if (r0.b() != null) goto L18;
        L19:
            r0.e(2);
            r0.f("response srv ip is empty");
            goto L21
        L18:
            if (r0.b().isEmpty() == true) goto L19;
        L21:
            if (r17.b() == true) goto L23;
        L27:
            com.yy.gslbsdk.statistic.d.b().f("gslb_protocol", r0.p());
            return;
        L23:
            if (r0.c() != null) goto L25;
        L26:
            r0.e(2);
            r0.f("response srv ip is empty");
            goto L27
        L25:
            if (r0.c().isEmpty() == false) goto L27;
        L88:
            r16 = Integer.parseInt(r5[0]);     // Catch: Throwable -> L29 Exception -> L33
        L35:
            r0.e(r16);     // Catch: Throwable -> L29
            r0.f(r5[1]);     // Catch: Throwable -> L29
            if (r16 != 200) goto L56;
            r0.e(0);     // Catch: Throwable -> L29
            r0.f("success");     // Catch: Throwable -> L29
            LinkedHashMap r18 = new LinkedHashMap();     // Catch: Throwable -> L29
            int r8 = i.c(r5[1], r18);     // Catch: Throwable -> L29
            if (r8 != 0) goto L46;
            Iterator r9 = r18.values().iterator();     // Catch: Throwable -> L29
            if (r9.hasNext() == false) goto L47;
            h r10 = (h) r9.next();     // Catch: Throwable -> L29
            r0.i(String.valueOf(r10.c()));     // Catch: Throwable -> L29
            r0.j(String.valueOf(this.c));     // Catch: Throwable -> L29
            if (r10.c() == this.c) goto L45;
            a.a(this.f).C(this.d, r18, r0);     // Catch: Throwable -> L29
            goto L47
        L45:
            com.yy.gslbsdk.util.e.d("IpVersionController", String.format(Locale.US, "updateServerIP version is same. ver: %d", new Object[]{Integer.valueOf(r10.c())}));     // Catch: Throwable -> L29
        L47:
            r18.clear();     // Catch: Throwable -> L29
            int r6 = i.d(r5[1], r18);     // Catch: Throwable -> L29
            if (r6 != 0) goto L55;
            Iterator r11 = r18.values().iterator();     // Catch: Throwable -> L29
            if (r11.hasNext() == false) goto L56;
            h r12 = (h) r11.next();     // Catch: Throwable -> L29
            r0.i(String.valueOf(r12.c()));     // Catch: Throwable -> L29
            r0.j(String.valueOf(this.c));     // Catch: Throwable -> L29
            if (r12.c() == this.c) goto L54;
            a.b(this.f).C(this.d, r18, r0);     // Catch: Throwable -> L29
            goto L56
        L54:
            com.yy.gslbsdk.util.e.d("IpVersionController", String.format(Locale.US, "updateServerIP version is same. ver: %d", new Object[]{Integer.valueOf(r12.c())}));     // Catch: Throwable -> L29
            goto L56
        L55:
            com.yy.gslbsdk.util.e.f("IpVersionController", String.format(Locale.US, "updateServerIP fail, code: %d", new Object[]{Integer.valueOf(r6)}));     // Catch: Throwable -> L29
            goto L56
        L46:
            com.yy.gslbsdk.util.e.f("IpVersionController", String.format(Locale.US, "updateServerIP fail, code: %d", new Object[]{Integer.valueOf(r8)}));     // Catch: Throwable -> L29
        L56:
            r0.o((int) (SystemClock.uptimeMillis() - this.e));
            com.yy.gslbsdk.control.b r19 = this.a.d();
            if (r19.a() == false) goto L64;
            if (r0.b() != null) goto L61;
        L62:
            r0.e(2);
            r0.f("response srv ip is empty");
            goto L64
        L61:
            if (r0.b().isEmpty() == true) goto L62;
        L64:
            if (r19.b() == true) goto L66;
        L70:
            com.yy.gslbsdk.statistic.d.b().f("gslb_protocol", r0.p());
            return;
        L66:
            if (r0.c() != null) goto L68;
        L69:
            r0.e(2);
            r0.f("response srv ip is empty");
            goto L70
        L68:
            if (r0.c().isEmpty() == false) goto L70;
        L33:
            e = move-exception;
            com.yy.gslbsdk.util.e.g("IpVersionController", e);     // Catch: Throwable -> L29
        L29:
            th = move-exception;
            r0.o((int) (SystemClock.uptimeMillis() - this.e));
            com.yy.gslbsdk.control.b r13 = this.a.d();
            if (r13.a() == false) goto L80;
            if (r0.b() != null) goto L77;
        L78:
            r0.e(2);
            r0.f("response srv ip is empty");
            goto L80
        L77:
            if (r0.b().isEmpty() == true) goto L78;
        L80:
            if (r13.b() == true) goto L82;
        L86:
            com.yy.gslbsdk.statistic.d.b().f("gslb_protocol", r0.p());
            throw th;
        L82:
            if (r0.c() != null) goto L84;
        L85:
            r0.e(2);
            r0.f("response srv ip is empty");
            goto L86
        L84:
            if (r0.c().isEmpty() == false) goto L86;
        L9:
            r15 = String.format(r7, "handle thread[%s] server = %s, ts = %d, res: null", new Object[]{r14, this.b, Integer.valueOf(r0.a())});
            goto L10
        L5:
            r4 = false;
            goto L6
        }
    }

    private static final class b {
        private static final a a = null;

        static {
            a = new a(null);
        }

        static /* synthetic */ a a() {
            return a;
        }
    }

    private a() {
        this.c = new AtomicInteger(0);
        this.a = new com.yy.gslbsdk.cache.d();
        this.b = new e();
    }

    /* synthetic */ a(C0994a r1) {
        this();
    }

    static /* synthetic */ com.yy.gslbsdk.cache.d a(a r0) {
        return r0.a;
    }

    static /* synthetic */ e b(a r0) {
        return r0.b;
    }

    public static Map<Integer, List<String>> f(List<String> r8) {
        LinkedList r0 = new LinkedList();
        LinkedList r1 = new LinkedList();
        if (r8.isEmpty() == true) goto L14;
        int r2 = 0;
    L6:
        if (r2 >= r8.size()) goto L14;
        String r6 = r8.get(r2);
        int r7 = v(r6);
        if (r7 != 6) goto L10;
        LinkedList r9 = r1;
    L13:
        r9.add(r6);
        r2 = r2 + 1;
        goto L6
    L10:
        if (r7 != 4) goto L12;
        r9 = r0;
        goto L13
    L12:
        r9 = new LinkedList();
    L14:
        HashMap r3 = new HashMap();
        r3.put(4, r0);
        r3.put(6, r1);
        com.yy.gslbsdk.util.e.a("IpVersionController", String.format(Locale.US, "filterIpVer listV4 : %s, listV6 : %s, all: %s", new Object[]{r0.toString(), r1.toString(), r8.toString()}));
        return r3;
    }

    private static List<String> j() {
        ArrayList r0 = new ArrayList();
        Enumeration<NetworkInterface> r1 = NetworkInterface.getNetworkInterfaces();     // Catch: Exception -> L30
    L4:
        if (r1.hasMoreElements() == false) goto L32;
        NetworkInterface r2 = r1.nextElement();     // Catch: Exception -> L30
        String r3 = r2.getName();     // Catch: Exception -> L30
        if (r3.contains("usb") == true) goto L4;
        Enumeration<InetAddress> r4 = r2.getInetAddresses();     // Catch: Exception -> L30
    L11:
        if (r4.hasMoreElements() == false) goto L4;
        InetAddress r5 = r4.nextElement();     // Catch: Exception -> L30
        if (r5.isLoopbackAddress() == true) goto L11;
        if (r5.isLinkLocalAddress() == true) goto L11;
        boolean r6 = false;
        if (r0.size() >= 1) goto L21;
        r0.add(r3);     // Catch: Exception -> L30
    L20:
        r6 = true;
    L26:
        String r7 = r5.getHostAddress();     // Catch: Exception -> L30
        if (r6 == false) goto L11;
        r0.add(r7);     // Catch: Exception -> L30
        goto L11
    L21:
        String r8 = (String) r0.get(0);     // Catch: Exception -> L30
        if (r8 == null) goto L26;
        if (r8.equals(r3) == false) goto L26;
    L32:
        return r0;
    L30:
        e = move-exception;
        com.yy.gslbsdk.util.e.g("IpVersionController", e);
        goto L32
    }

    public static a l() {
        return b.a();
    }

    private void u(Context r11, com.yy.gslbsdk.device.b r12, String r13, int r14) {
        long r6 = SystemClock.uptimeMillis();
        com.yy.gslbsdk.thread.a r8 = new com.yy.gslbsdk.thread.a("RequestServerIP");
        r8.c(new C0994a(this, r12, r13, r14, r11, r6));
        com.yy.gslbsdk.thread.b.f().b(r8);
    }

    public static int v(String r4) {
        if (r4.contains(":") == false) goto L7;
        return 6;
    L7:
        if (7 <= r4.length()) goto L9;
    L24:
        return 0;
    L9:
        if (r4.length() > 15) goto L24;
        int r0 = 0;
    L12:
        if (r0 >= r4.length()) goto L20;
        if (r4.charAt(r0) == '.') goto L19;
        if (Character.isDigit(r4.charAt(r0)) == true) goto L19;
        boolean r5 = false;
    L21:
        if (r5 == false) goto L24;
        return 4;
    L19:
        r0 = r0 + 1;
        goto L12
    L20:
        r5 = true;
        goto L21
    }

    public void c(Context r6, com.yy.gslbsdk.device.b r7, String r8, int r9) {
        int r0 = this.a.B(r6, r7.a());
        com.yy.gslbsdk.util.e.a("IpVersionController", String.format(Locale.US, "check request update server, cur: %d, new: %d", new Object[]{Integer.valueOf(r0), Integer.valueOf(r9)}));
        if (r9 <= r0) goto L6;
        u(r6, r7, r8, r0);
        return;
    }

    public void d() {
        this.a.f();
        this.b.f();
    }

    public int e(String r3) {
        return (com.yy.gslbsdk.db.a.u(com.yy.gslbsdk.util.c.a).o(r3) + 0) + com.yy.gslbsdk.db.a.u(com.yy.gslbsdk.util.c.a).n(r3);
    }

    public ConcurrentHashMap<String, com.yy.gslbsdk.protocol.b> g() {
        if (com.yy.gslbsdk.control.b.c().b() == false) goto L5;
        ConcurrentHashMap<String, com.yy.gslbsdk.protocol.b> r0 = DataV6CacheMgr.INSTANCE.getAllLocalDNSFromCache();
    L6:
        if (r0 == null) goto L10;
        if (r0.isEmpty() == true) goto L10;
        return r0;
    L10:
        return DataCacheMgr.INSTANCE.getAllLocalDNSFromCache();
    L5:
        r0 = null;
        goto L6
    }

    public int h() {
        if (this.c.intValue() != 0) goto L6;
        r();
    L6:
        return this.c.intValue();
    }

    public String i() {
        int r0 = h();
        if (r0 != 1) goto L5;
        return "ipv4-only";
    L5:
        if (r0 != 2) goto L7;
        return "ipv6-only";
    L7:
        if (r0 == 3) goto L9;
        return "unknown";
    L9:
        return "ipv4+v6";
    }

    public int k(Context r8, com.yy.gslbsdk.device.b r9, String r10, com.yy.gslbsdk.protocol.b r11) {
        com.yy.gslbsdk.control.b r0 = r9.d();
        com.yy.gslbsdk.util.e.d("IpVersionController", String.format(Locale.US, "getHttpDNSFromCache getCurrIpVerStr: %s, netId: %s, NetworkStatus,isIpv6Enable: %s", new Object[]{i(), r9.b(), Boolean.valueOf(r0.d())}));
        com.yy.gslbsdk.protocol.b r1 = new com.yy.gslbsdk.protocol.b();
        int r2 = DataCacheMgr.INSTANCE.getHttpDNSFromCache(r8, r9.b(), r10, r1);
        com.yy.gslbsdk.protocol.b r3 = new com.yy.gslbsdk.protocol.b();
        int r12 = DataV6CacheMgr.INSTANCE.getHttpDNSFromCache(r8, r9.b(), r10, r3);
        long r13 = Math.max(r1.d(), r3.d());
        if (r12 != 0) goto L6;
        r11.a(r3);
        List<String> r14 = r11.g();
        List<String> r4 = r1.g();
    L5:
        r14.addAll(r4);
        r11.t(r13);
        return 0;
    L6:
        if (r2 != 0) goto L9;
        r11.a(r1);
        r14 = r11.g();
        r4 = r3.g();
        goto L5
    L9:
        return 2;
    }

    public int m(String r3, com.yy.gslbsdk.protocol.b r4) {
        com.yy.gslbsdk.control.b r0 = com.yy.gslbsdk.control.b.c();
        if (r0.b() == false) goto L5;
        int r1 = DataV6CacheMgr.INSTANCE.getLocalDNSFromCache(r3, r4);
    L6:
        if (r1 != 0) goto L8;
        return r1;
    L8:
        if (r0.a() == true) goto L10;
        return r1;
    L10:
        return DataCacheMgr.INSTANCE.getLocalDNSFromCache(r3, r4);
    L5:
        r1 = 2;
        goto L6
    }

    public List<ResultTB> n(String r2, String r3, int r4) {
        if (1 != r4) goto L7;
        return com.yy.gslbsdk.db.a.u(com.yy.gslbsdk.util.c.a).v(r2, r3);
    L7:
        if (2 == r4) goto L9;
        return null;
    L9:
        return com.yy.gslbsdk.db.a.u(com.yy.gslbsdk.util.c.a).w(r2, r3);
    }

    public List<String> o(Context r2) {
        return p(r2, DataCacheMgr.INSTANCE.getCachedNetStatusInfo());
    }

    public List<String> p(Context r10, com.yy.gslbsdk.device.b r11) {
        com.yy.gslbsdk.control.b r0 = r11.d();
        if (r0.b() == true) goto L5;
    L7:
        int r1 = 3;
    L8:
        ArrayList r3 = new ArrayList();
        if (r0.b() == false) goto L18;
        List<String> r4 = this.b.j();
        com.yy.gslbsdk.util.e.a("IpVersionController", "get best server v6: " + r4);
        if (r4.isEmpty() == true) goto L18;
        int r7 = 0;
    L14:
        if (r7 >= r4.size()) goto L18;
        if (r7 >= 3) goto L18;
        r3.add(r4.get(r7));
        r7 = r7 + 1;
    L18:
        if (r0.a() == false) goto L26;
        List<String> r5 = this.a.j();
        com.yy.gslbsdk.util.e.a("IpVersionController", "get best server v4: " + r5);
        if (r5.isEmpty() == true) goto L26;
        int r8 = 0;
    L23:
        if (r8 >= r5.size()) goto L26;
        if (r8 >= 3) goto L26;
        r3.add(r5.get(r8));
        r8 = r8 + 1;
    L26:
        int r2 = r11.a();
        if (r3.size() >= r1) goto L35;
        r3.clear();
        com.yy.gslbsdk.util.e.a("IpVersionController", String.format(Locale.US, "best server num is not match %d, choose suitable server for isp: %d", new Object[]{Integer.valueOf(r1), Integer.valueOf(r2)}));
        if (r0.b() == false) goto L32;
        r3.addAll(this.b.e(r10, r2));
    L32:
        if (r0.a() == false) goto L35;
        r3.addAll(this.a.e(r10, r2));
    L35:
        if (r3.isEmpty() == false) goto L37;
        this.a.g();
        this.b.g();
        u(r10, r11, com.yy.gslbsdk.util.c.D, this.a.B(r10, r11.a()));
        r3.add(com.yy.gslbsdk.util.c.D);
    L37:
        return r3;
    L5:
        if (r0.a() == false) goto L7;
        r1 = 4;
        goto L8
    }

    public void q(Context r2, String r3) {
        r();
        this.a.r(r2, r3);
        this.b.r(r2, r3);
    }

    public void r() {
        List<String> r0 = j();
        com.yy.gslbsdk.util.e.d("IpVersionController", String.format(Locale.US, "judgeIpVersion listIp: %s", new Object[]{r0.toString()}));
        int r1 = 0;
        int r4 = 0;
    L4:
        if (r1 >= r0.size()) goto L13;
        int r6 = v(r0.get(r1));
        if (r6 != 4) goto L8;
        r4 = r4 | 1;
    L12:
        r1 = r1 + 1;
        goto L4
    L8:
        if (r6 != 6) goto L12;
        r4 = r4 | 2;
        goto L12
    L13:
        this.c.set(r4);
        if (r0.size() <= 0) goto L22;
        if (r4 == 0) goto L23;
        com.yy.gslbsdk.util.e.d("IpVersionController", String.format(Locale.US, "judgeIpVersion ip version: %s", new Object[]{i()}));
        return;
    L23:
        return;
    }

    public int s(Context r13, g r14) {
        if (r14 != null) goto L5;
        com.yy.gslbsdk.util.e.b("IpVersionController", "putHttpDnsIntoCache fail, res info is null");
        return 2;
    L5:
        LinkedHashMap<String, com.yy.gslbsdk.protocol.b> r0 = new LinkedHashMap();
        LinkedHashMap<String, com.yy.gslbsdk.protocol.b> r1 = new LinkedHashMap();
        Iterator<com.yy.gslbsdk.protocol.b> r2 = r14.b().values().iterator();
    L6:
        boolean r4 = false;
        if (r2.hasNext() == false) goto L41;
        com.yy.gslbsdk.protocol.b r3 = r2.next();
        List<String> r5 = r3.g();
        if (r5 == null) goto L39;
        if (r5.isEmpty() == true) goto L39;
        ArrayList r7 = new ArrayList();
        ArrayList r8 = new ArrayList();
        Iterator<String> r6 = r5.iterator();
    L14:
        if (r6.hasNext() == false) goto L24;
        String r9 = r6.next();
        if (TextUtils.isEmpty(r9) == true) goto L14;
        int r10 = v(r9);
        if (r10 == 4) goto L20;
        if (r10 != 6) goto L14;
        r8.add(r9);
        goto L14
    L20:
        r7.add(r9);
        goto L14
    L24:
        if (r7.isEmpty() == false) goto L26;
    L28:
        boolean r11 = false;
    L30:
        if (r7.isEmpty() == true) goto L32;
    L34:
        if (r4 == true) goto L36;
        com.yy.gslbsdk.protocol.b r12 = new com.yy.gslbsdk.protocol.b();
        r12.a(r3);
        r12.w(r7);
        r0.put(r3.e(), r12);
    L36:
        if (r11 == true) goto L6;
        com.yy.gslbsdk.protocol.b r15 = new com.yy.gslbsdk.protocol.b();
        r15.a(r3);
        r15.w(r8);
        r1.put(r3.e(), r15);
        goto L6
    L32:
        if (r8.isEmpty() == true) goto L34;
        r4 = true;
        goto L34
    L26:
        if (r8.isEmpty() == false) goto L28;
        r11 = true;
    L39:
        if (r3.n() != 6) goto L6;
        r0.put(r3.e(), r3);
        r1.put(r3.e(), r3);
        goto L6
    L41:
        g r16 = new g();
        r16.t(r14);
        r16.k(r0);
        DataCacheMgr.INSTANCE.putHttpDNSIntoCache(r13, r16);
        g r17 = new g();
        r17.t(r14);
        r17.k(r1);
        DataV6CacheMgr.INSTANCE.putHttpDNSIntoCache(r13, r17);
        return 0;
    }

    public void t(com.yy.gslbsdk.protocol.b r5) {
        String r0 = r5.g().get(0);
        int r2 = v(r0);
        if (r2 != 6) goto L6;
        DataV6CacheMgr.INSTANCE.putLocalDNSIntoCache(r5);
        return;
    L6:
        if (r2 != 4) goto L8;
        DataCacheMgr.INSTANCE.putLocalDNSIntoCache(r5);
        return;
    L8:
        com.yy.gslbsdk.util.e.f("IpVersionController", String.format(Locale.US, "tell ip version failed! %s", new Object[]{r0}));
    }

    public void w(Context r2, String r3, long r4) {
        if (com.yy.gslbsdk.device.a.d(r2) != 0) goto L6;
        return;
    L6:
        if (v(r3) != 4) goto L8;
        com.yy.gslbsdk.cache.a r5 = this.a;
    L9:
        r5.w(r3, r4);
        return;
    L8:
        r5 = this.b;
        goto L9
    }
}
