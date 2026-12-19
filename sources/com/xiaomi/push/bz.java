package com.xiaomi.push;

import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.push.service.XMPushService;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public abstract class bz extends bt {
    protected Exception a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected Socket f243a;
    protected XMPushService b;
    private int c;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    String f244c;
    private String d;
    protected volatile long e;
    protected volatile long f;
    protected volatile long g;
    private long h;

    public bz(XMPushService r1, bu r2) {
        super(r1, r2);
        this.b = r1;
    }

    private void a(bu r2) {
        a(r2.c(), r2.m397a());
    }

    private void a(String r29, int r30) {
        this.a = null;
        ArrayList<String> r9 = new ArrayList();
        int r10 = com.xiaomi.channel.commonutils.logger.b.a("get bucket for host : " + r29).intValue();
        ag r15 = a(r29);
        com.xiaomi.channel.commonutils.logger.b.a(Integer.valueOf(r10));
        if (r15 == null) goto L5;
        r9 = r15.a(true);
    L5:
        ag r11 = ak.a().d(r29);
        if (r11 == null) goto L14;
        Iterator<String> r12 = r11.a(true).iterator();
    L9:
        if (r12.hasNext() == false) goto L14;
        String r13 = r12.next();
        if (r9.indexOf(r13) != (-1)) goto L9;
        r9.add(r13);
    L14:
        if (r9.isEmpty() == false) goto L16;
        r9.add(r29);
    L16:
        long r14 = 0;
        this.g = 0;
        SystemClock.elapsedRealtime();
        String r16 = y.m701a(this.b);
        StringBuilder r17 = new StringBuilder();
        Iterator<String> r18 = r9.iterator();
        String r210 = "";
    L18:
        if (r18.hasNext() == false) goto L75;
        String r19 = r18.next();
        long r110 = System.currentTimeMillis();
        this.f224a++;
        StringBuilder r0 = new StringBuilder();     // Catch: Throwable -> L36 Exception -> L51
    L95:
        r0.append("begin to connect to ");     // Catch: Throwable -> L32 Exception -> L34
        r0.append(r19);     // Catch: Throwable -> L32 Exception -> L34
        com.xiaomi.channel.commonutils.logger.b.m189a(r0.toString());     // Catch: Throwable -> L32 Exception -> L34
        this.f243a = a();     // Catch: Throwable -> L32 Exception -> L34
        this.f243a.connect(ai.m258a(r19, r30), JosStatusCodes.RTN_CODE_COMMON_ERROR);     // Catch: Throwable -> L32 Exception -> L34
        com.xiaomi.channel.commonutils.logger.b.m189a("tcp connected");     // Catch: Throwable -> L32 Exception -> L34
        this.f243a.setTcpNoDelay(true);     // Catch: Throwable -> L32 Exception -> L34
        this.d = r19;     // Catch: Throwable -> L32 Exception -> L34
        mo402a();     // Catch: Throwable -> L32 Exception -> L34
        long r111 = System.currentTimeMillis() - r110;     // Catch: Throwable -> L32 Exception -> L34
        this.f225a = r111;     // Catch: Throwable -> L32 Exception -> L34
        this.f234b = r16;     // Catch: Throwable -> L32 Exception -> L34
        if (r15 == null) goto L25;
        r18 = r18;
        r17 = r17;
        String r24 = r16;
        long r25 = 0;
        r15 = r15;
        r15.b(r19, r111, 0);     // Catch: Throwable -> L28 Exception -> L30
    L26:
        this.g = SystemClock.elapsedRealtime();     // Catch: Throwable -> L28 Exception -> L30
        com.xiaomi.channel.commonutils.logger.b.m189a("connected to " + r19 + " in " + this.f225a);     // Catch: Throwable -> L28 Exception -> L30
    L27:
        boolean r112 = true;
    L77:
        ak.a().m270d();
        SystemClock.elapsedRealtime();
        if (r112 == false) goto L80;
        return;
    L80:
        if (this.h != r25) goto L82;
    L83:
        this.h = SystemClock.elapsedRealtime();
        y.b(this.b.getApplicationContext());
    L85:
        throw new cd(r17.toString());
    L82:
        if ((SystemClock.elapsedRealtime() - this.h) <= 480000) goto L85;
    L30:
        e = e;
        String r113 = r24;
    L89:
        this.a = e;     // Catch: Throwable -> L66
        com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + r19);
        r17.append("SMACK: Could not connect to ");
        r17.append(r19);
        r17.append(" port:");
        r17.append(r30);
        r17.append(" err:");
        r17.append(this.a.getClass().getSimpleName());
        r17.append("\n");
        if (TextUtils.isEmpty(r210) == false) goto L58;
        String r1 = r19;
    L59:
        if (r15 == null) goto L63;
        r15.b(r19, System.currentTimeMillis() - r110, 0, this.a);
    L63:
        if (TextUtils.equals(r113, y.m701a(this.b)) == true) goto L65;
    L76:
        r112 = false;
    L65:
        r210 = r1;
        r17 = r17;
        r16 = r113;
        r18 = r18;
        r14 = r25;
        r15 = r15;
        goto L18
    L58:
        r1 = r210 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + r19;
    L66:
        th = th;
    L67:
        com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + r19);
        r17.append("SMACK: Could not connect to ");
        r17.append(r19);
        r17.append(" port:");
        r17.append(r30);
        r17.append(" err:");
        r17.append(this.a.getClass().getSimpleName());
        r17.append("\n");
        TextUtils.isEmpty(r210);
        if (r15 == null) goto L72;
        r15.b(r19, System.currentTimeMillis() - r110, 0, this.a);
    L72:
        if (TextUtils.equals(r113, y.m701a(this.b)) == false) goto L76;
        throw th;
    L28:
        th = th;
    L87:
        this.a = new Exception("abnormal exception", th);     // Catch: Throwable -> L49
        com.xiaomi.channel.commonutils.logger.b.a(th);     // Catch: Throwable -> L49
        com.xiaomi.channel.commonutils.logger.b.d("SMACK: Could not connect to:" + r19);
        r17.append("SMACK: Could not connect to ");
        r17.append(r19);
        r17.append(" port:");
        r17.append(r30);
        r17.append(" err:");
        r17.append(this.a.getClass().getSimpleName());
        r17.append("\n");
        if (TextUtils.isEmpty(r210) == false) goto L42;
        r1 = r19;
    L43:
        if (r15 == null) goto L45;
        r15.b(r19, System.currentTimeMillis() - r110, 0, this.a);
    L45:
        String r114 = r24;
        if (TextUtils.equals(r114, y.m701a(this.b)) == false) goto L76;
        r113 = r114;
        goto L65
    L42:
        r1 = r210 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + r19;
    L49:
        th = th;
        r210 = r210;
        r113 = r24;
        goto L67
    L25:
        r18 = r18;
        r17 = r17;
        r24 = r16;
        r15 = r15;
        r25 = 0;
        goto L26
    L34:
        e = e;
        r25 = 0;
    L53:
        r113 = r16;
    L32:
        th = th;
        r18 = r18;
        r17 = r17;
        r24 = r16;
        r15 = r15;
        r25 = 0;
    L51:
        e = e;
        r25 = r14;
    L36:
        th = th;
        r18 = r18;
        r17 = r17;
        r24 = r16;
        r25 = r14;
        r15 = r15;
        goto L87
    L75:
        r17 = r17;
        r25 = r14;
        goto L76
    }

    ag a(String r3) {
        ag r0 = ak.a().a(r3, false);
        if (r0.b() == true) goto L5;
        cv.a(new cc(this, r3));
    L5:
        return r0;
    }

    @Override // com.xiaomi.push.bt
    /* JADX INFO: renamed from: a */
    public String mo392a() {
        return this.d;
    }

    public Socket a() {
        return new Socket();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected synchronized void mo402a() {
        monitor-enter(this);
        monitor-exit(this);
    }

    protected synchronized void a(int r3, Exception r4) {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L5:
        if (a() != 2) goto L8;
        monitor-exit(this);
        return;
    L8:
        a(2, r3, r4);     // Catch: Throwable -> L14
        this.f229a = "";     // Catch: Throwable -> L14
        this.f243a.close();     // Catch: Throwable -> L17
    L11:
        this.e = 0;     // Catch: Throwable -> L14
        this.f = 0;     // Catch: Throwable -> L14
        monitor-exit(this);
    }

    protected void a(Exception r7) {
        if ((SystemClock.elapsedRealtime() - this.g) < 300000) goto L5;
    L9:
        this.c = 0;
        return;
    L5:
        if (y.m704a(this.b) == false) goto L11;
        int r0 = this.c + 1;
        this.c = r0;
        if (r0 < 2) goto L12;
        String r1 = mo392a();
        com.xiaomi.channel.commonutils.logger.b.m189a("max short conn time reached, sink down current host:" + r1);
        a(r1, 0, r7);
        goto L9
    L12:
        return;
    }

    protected void a(String r11, long r12, Exception r14) {
        String r0 = bu.a();
        ag r3 = ak.a().a(r0, false);
        if (r3 == null) goto L6;
        r3.b(r11, r12, 0, r14);
        ak.a().m270d();
        return;
    }

    /* JADX INFO: renamed from: a */
    protected abstract void mo384a(boolean r1);

    @Override // com.xiaomi.push.bt
    public void a(bi[] r2) {
        throw new cd("Don't support send Blob");
    }

    @Override // com.xiaomi.push.bt
    public void b(int r5, Exception r6) {
        a(r5, r6);
        if (r6 != null) goto L7;
        if (r5 == 18) goto L7;
        return;
    L7:
        if (this.g == 0) goto L11;
        a(r6);
        return;
    }

    @Override // com.xiaomi.push.bt
    public void b(boolean r9) {
        long r3 = SystemClock.elapsedRealtime();
        long r5 = System.currentTimeMillis();
        mo384a(r9);
        com.xiaomi.push.service.n.a(this.b).m682c();
        if (r9 == true) goto L6;
        this.b.a(new ca(this, 13, r3, r5), 10000);
        return;
    }

    public String c() {
        return this.f229a;
    }

    public void c(int r4, Exception r5) {
        this.b.a(new cb(this, 2, r4, r5));
    }

    public synchronized void e() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L16:
        e = move-exception;
        throw new cd(e);     // Catch: Throwable -> L14
    L4:
        if (m396c() == false) goto L6;
    L11:
        com.xiaomi.channel.commonutils.logger.b.m189a("WARNING: current xmpp has connected");     // Catch: Throwable -> L14 IOException -> L16
        monitor-exit(this);
        return;
    L6:
        if (m395b() == true) goto L11;
        a(0, 0, null);     // Catch: Throwable -> L14 IOException -> L16
        a(this.f226a);     // Catch: Throwable -> L14 IOException -> L16
        monitor-exit(this);
    }

    public void f() {
        this.e = SystemClock.elapsedRealtime();
    }

    public void g() {
        this.f = SystemClock.elapsedRealtime();
    }
}
