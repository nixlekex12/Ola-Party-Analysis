package com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent;

import android.os.SystemClock;
import com.hiyo.grace.v1;
import com.yy.appbase.http.BaseResponseBean;
import com.yy.appbase.http.IHttpRequestSender;
import com.yy.appbase.http.INetCustomRespCallback;
import com.yy.appbase.http.INetOriginRespByteArrayHeaderCallback;
import com.yy.appbase.http.INetRespCallback;
import com.yy.base.env.l;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class b {
    private String a;
    private c b;
    private e c;
    private String d;
    private long e;
    private f f;
    private int g;
    private long h;
    private boolean i;
    private Runnable j;

    class a implements Runnable {
        final /* synthetic */ INetRespCallback a;
        final /* synthetic */ e b;
        final /* synthetic */ b c;

        a(b r1, INetRespCallback r2, e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            INetRespCallback r0 = this.a;
            if (r0 == null) goto L6;
            e r1 = this.b;
            r0.onResponse(r1.c, r1.b, r1.d);
            return;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.network.prevent.b$b, reason: collision with other inner class name */
    class RunnableC2142b implements Runnable {
        final /* synthetic */ e a;
        final /* synthetic */ b b;

        RunnableC2142b(b r1, e r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            b r0 = this.b;
            monitor-enter(r0);
        L12:
            th = move-exception;
            throw th;
        L5:
            if (b.a(this.b) != this.a) goto L7;
            b.b(this.b, null);     // Catch: Throwable -> L12
        L7:
            monitor-exit(r0);     // Catch: Throwable -> L12
            b.c(this.b, null);
            if (com.yy.base.utils.g.e() == false) goto L17;
            m.l(b.d(this.b), "recycleResponse!", new Object[0]);
            return;
        }
    }

    static class c {
        public d a;
        public final ArrayList<INetRespCallback> b;

        c() {
            this.b = new ArrayList(3);
        }
    }

    public static class d {
        public String a;
        public byte[] b;
        public Map<String, String> c;
        public int d;
        public Map<String, String> e;
        public long f;

        public d() {
        }
    }

    static class e {
        public d a;
        public BaseResponseBean b;
        public String c;
        public int d;

        e() {
        }
    }

    interface f {
        long a(String r1, Map<String, String> r2, int r3, INetRespCallback r4, Map<String, String> r5);

        void b(boolean r1, d r2, int r3, int r4, int r5);

        void c(b r1, d r2, String r3, byte[] r4, Map<String, String> r5, int r6, Map<String, String> r7);
    }

    public class g<Data> implements INetCustomRespCallback {
        private INetRespCallback<Data> a;
        private c b;
        final /* synthetic */ b c;

        public g(b r1, INetRespCallback<Data> r2, c r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ long getCacheEffectiveTime() {
            return com.yy.appbase.http.f.a(this);
        }

        @Override // com.yy.appbase.http.INetCustomRespCallback
        public INetRespCallback<Data> getOriginCallback() {
            return this.a;
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ v1 getRetryStrategy() {
            return com.yy.appbase.http.f.b(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public /* synthetic */ boolean needToken() {
            return com.yy.appbase.http.f.c(this);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onError(com.hiyo.grace.g r3, Exception r4, int r5) {
            b.e(this.c, this.b, r3, r4, r5);
        }

        @Override // com.yy.appbase.http.INetRespCallback
        public void onResponse(String r3, BaseResponseBean<byte[]> r4, int r5) {
            b.f(this.c, this.b, r3, r4, r5);
        }

        @Override // com.yy.appbase.http.INetOriginRespByteArrayHeaderCallback
        public void onResponse(String r7, BaseResponseBean<byte[]> r8, int r9, Map<String, List<String>> r10) {
            b.g(this.c, this.b, r7, r8, r9, r10);
        }
    }

    public b(String r1, f r2) {
        this.d = r1;
        this.a = "RequestPreventer_Http";
        this.f = r2;
    }

    static /* synthetic */ e a(b r0) {
        return r0.c;
    }

    static /* synthetic */ e b(b r0, e r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ Runnable c(b r0, Runnable r1) {
        r0.j = r1;
        return r1;
    }

    static /* synthetic */ String d(b r0) {
        return r0.a;
    }

    static /* synthetic */ void e(b r0, c r1, com.hiyo.grace.g r2, Exception r3, int r4) {
        r0.p(r1, r2, r3, r4);
    }

    static /* synthetic */ void f(b r0, c r1, String r2, BaseResponseBean r3, int r4) {
        r0.t(r1, r2, r3, r4);
    }

    static /* synthetic */ void g(b r0, c r1, String r2, BaseResponseBean r3, int r4, Map r5) {
        r0.u(r1, r2, r3, r4, r5);
    }

    private e h(String r17, byte[] r18, Map<String, String> r19, int r20, Map<String, String> r21, long r22, long r24) {
        monitor-enter(this);
        boolean r8 = true;
        if (this.c != null) goto L7;
    L32:
        d r3 = null;
        r8 = false;
    L33:
        monitor-exit(this);     // Catch: Throwable -> L38
        if (r8 == false) goto L37;
        if (r3 == null) goto L37;
        this.f.c(this, r3, r17, r18, r19, r20, r21);
    L37:
        return null;
    L7:
        if (r24 > 0) goto L9;
        long r12 = SystemClock.uptimeMillis();     // Catch: Throwable -> L38
    L11:
        if (r12 <= 0) goto L28;
        d r2 = this.c.a;     // Catch: Throwable -> L38
        if ((r12 - r2.f) >= r22) goto L28;
        if (l(r2, r17, r18, r19, r20, r21) == false) goto L26;
        if (this.g != 0) goto L20;
        this.h = r12;     // Catch: Throwable -> L38
    L22:
        int r0 = com.yy.hiyo.proto.callback.c.d + 1;     // Catch: Throwable -> L38
        com.yy.hiyo.proto.callback.c.d = r0;     // Catch: Throwable -> L38
        this.g++;     // Catch: Throwable -> L38
        m.l(this.a, "url:%s, hit cache:1, happen prevent duplicate num:%d, allRequestNum:%d!", new Object[]{this.d, Integer.valueOf(r0), Integer.valueOf(com.yy.hiyo.proto.callback.c.c)});     // Catch: Throwable -> L38
        e r1 = this.c;     // Catch: Throwable -> L38
        monitor-exit(this);     // Catch: Throwable -> L38
        return r1;
    L20:
        if ((r12 - this.h) <= 60000) goto L22;
        this.h = r12;     // Catch: Throwable -> L38
        this.g = 0;     // Catch: Throwable -> L38
        goto L22
    L26:
        if (com.yy.base.utils.g.e() == false) goto L32;
        m.l(this.a, "url:%s, hit cache:0, by request params not equal!", new Object[]{this.d});     // Catch: Throwable -> L38
    L28:
        this.g = 0;     // Catch: Throwable -> L38
        d r4 = this.c.a;     // Catch: Throwable -> L38
        if (com.yy.base.utils.g.e() == false) goto L31;
        m.l(this.a, "url:%s, hit cache:0, by cache失效，curtime:%s, cacheTime:%s, cacheEffectiveTime:%s!", new Object[]{this.d, String.valueOf(r12), String.valueOf(this.c.a.f), String.valueOf(r22)});     // Catch: Throwable -> L38
    L31:
        r3 = r4;
        goto L33
    L9:
        r12 = r24;
    L38:
        th = move-exception;
        throw th;
    }

    private static boolean k(Map<String, String> r5, Map<String, String> r6) {
        if (r5 != null) goto L7;
        if (r6 != null) goto L7;
        return true;
    L7:
        if (r5 == null) goto L9;
        if (r6 != null) goto L9;
    L13:
        return false;
    L9:
        if (r5 != null) goto L12;
        if (r6 != null) goto L13;
    L12:
        if (r5.size() != r6.size()) goto L13;
        Iterator<String> r2 = r5.keySet().iterator();
    L16:
        if (r2.hasNext() == false) goto L20;
        String r3 = r2.next();
        if (p1.k(r5.get(r3), r6.get(r3)) == true) goto L16;
        return false;
    L20:
        return true;
    }

    private int m(String r1, byte[] r2, Map<String, String> r3, int r4, Map<String, String> r5, long r6, long r8) {
        monitor-enter(this);
    L21:
        th = move-exception;
        throw th;
    L4:
        if (n(r1, r2, r3, r4, r5) == false) goto L19;
        if (r8 > 0) goto L9;
        r8 = SystemClock.uptimeMillis();     // Catch: Throwable -> L21
    L9:
        if (r8 <= 0) goto L16;
        if ((r8 - this.b.a.f) <= r6) goto L16;
        monitor-exit(this);     // Catch: Throwable -> L21
        return 2;
    L16:
        monitor-exit(this);     // Catch: Throwable -> L21
        return 1;
    L19:
        monitor-exit(this);     // Catch: Throwable -> L21
        return 3;
    }

    public static c o(String r4, byte[] r5, Map<String, String> r6, int r7, INetRespCallback r8, Map<String, String> r9) {
        c r0 = new c();
        d r1 = new d();
        r0.a = r1;
        r1.f = SystemClock.uptimeMillis();
        d r2 = r0.a;
        r2.b = r5;
        r2.a = r4;
        if (r6 == null) goto L5;
        r2.c = new HashMap(r6);
    L5:
        if (r9 == null) goto L7;
        d r10 = r0.a;
        r10.e = new HashMap(r9);
    L7:
        r0.a.d = r7;
        if (r8 == null) goto L10;
        r0.b.add(r8);
    L10:
        return r0;
    }

    private void p(c r2, com.hiyo.grace.g r3, Exception r4, int r5) {
        monitor-enter(this);
        List<INetRespCallback> r0 = i(r2);     // Catch: Throwable -> L15
        q(r2);     // Catch: Throwable -> L15
        monitor-exit(this);     // Catch: Throwable -> L15
        if (r0 != null) goto L7;
        return;
    L7:
        if (r0.size() <= 0) goto L25;
        Iterator<INetRespCallback> r6 = r0.iterator();
    L10:
        if (r6.hasNext() == false) goto L26;
        INetRespCallback r1 = r6.next();
        if (r1 == null) goto L10;
        r1.onError(r3, r4, r5);
        goto L10
    L26:
        return;
    L25:
        return;
    L15:
        th = move-exception;
        throw th;
    }

    private <Data> void t(c r8, String r9, BaseResponseBean<Data> r10, int r11) {
        monitor-enter(this);
        List<INetRespCallback> r0 = i(r8);     // Catch: Throwable -> L24
        e r1 = this.c;     // Catch: Throwable -> L24
        if (r1 == null) goto L8;
        if (r1 != null) goto L7;
    L11:
        q(r8);     // Catch: Throwable -> L24
        monitor-exit(this);     // Catch: Throwable -> L24
        w();
        if (r0 != null) goto L16;
        return;
    L16:
        if (r0.size() <= 0) goto L34;
        Iterator<INetRespCallback> r12 = r0.iterator();
    L19:
        if (r12.hasNext() == false) goto L35;
        INetRespCallback r2 = r12.next();
        if (r2 == null) goto L19;
        r2.onResponse(r9, r10, r11);
        goto L19
    L35:
        return;
    L34:
        return;
    L7:
        if (r8.a.f <= r1.a.f) goto L11;
    L8:
        e r3 = new e();     // Catch: Throwable -> L24
        this.c = r3;     // Catch: Throwable -> L24
        r3.a = r8.a;     // Catch: Throwable -> L24
        r3.b = r10;     // Catch: Throwable -> L24
        r3.c = r9;     // Catch: Throwable -> L24
        r3.d = r11;     // Catch: Throwable -> L24
        if (com.yy.base.utils.g.e() == false) goto L11;
        m.l(this.a, "url:%s, RequestResponseEx update:%s!", new Object[]{this.d, String.valueOf(r8.a.f)});     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    }

    private void u(c r8, String r9, BaseResponseBean<byte[]> r10, int r11, Map<String, List<String>> r12) {
        monitor-enter(this);
        List<INetRespCallback> r0 = i(r8);     // Catch: Throwable -> L32
        e r1 = this.c;     // Catch: Throwable -> L32
        if (r1 == null) goto L8;
        if (r1 != null) goto L7;
    L11:
        q(r8);     // Catch: Throwable -> L32
        monitor-exit(this);     // Catch: Throwable -> L32
        w();
        if (r0 != null) goto L16;
        return;
    L16:
        if (r0.size() <= 0) goto L47;
        Iterator<INetRespCallback> r13 = r0.iterator();
    L19:
        if (r13.hasNext() == false) goto L48;
        INetRespCallback r2 = r13.next();
        if (r2 == null) goto L25;
        if ((r2 instanceof INetOriginRespByteArrayHeaderCallback) == false) goto L25;
        ((INetOriginRespByteArrayHeaderCallback) r2).onResponse(r9, r10, r11, r12);
    L25:
        if (r2 == null) goto L19;
        if (com.yy.base.utils.g.e() == false) goto L19;
        throw new RuntimeException("callback is invalide:" + r2);
    L48:
        return;
    L47:
        return;
    L7:
        if (r8.a.f <= r1.a.f) goto L11;
    L8:
        e r3 = new e();     // Catch: Throwable -> L32
        this.c = r3;     // Catch: Throwable -> L32
        r3.a = r8.a;     // Catch: Throwable -> L32
        r3.b = r10;     // Catch: Throwable -> L32
        r3.c = r9;     // Catch: Throwable -> L32
        r3.d = r11;     // Catch: Throwable -> L32
        if (com.yy.base.utils.g.e() == false) goto L11;
        m.l(this.a, "url:%s, RequestResponseEx update:%s!", new Object[]{this.d, String.valueOf(r8.a.f)});     // Catch: Throwable -> L32
    L32:
        th = move-exception;
        throw th;
    }

    private static <Data> void x(String r7, byte[] r8, Map<String, String> r9, int r10, INetRespCallback<Data> r11, Map<String, String> r12, IHttpRequestSender r13) {
        r13.httpReq(r7, r8, r9, r10, r11, r12);
    }

    public List<INetRespCallback> i(c r2) {
        return new ArrayList(r2.b);
    }

    public <Data> void j(String r19, byte[] r20, Map<String, String> r21, int r22, INetRespCallback<Data> r23, Map<String, String> r24, IHttpRequestSender r25) {
        long r12 = this.f.a(r19, r21, r22, r23, r24);
        if (r12 > 0) goto L6;
        x(r19, r20, r21, r22, r23, r24, r25);
        m.l(this.a, "not use PreventDuplicater:%s!", new Object[]{r19});
        return;
    L6:
        com.yy.hiyo.proto.callback.c.c++;
        this.e = r12;
        long r1 = -1;
        if (this.c == null) goto L9;
        r1 = SystemClock.uptimeMillis();
    L9:
        long r7 = r1;
        e r2 = h(r19, r20, r21, r22, r24, r12, r7);
        if (r2 == null) goto L13;
        this.f.b(false, r2.a, com.yy.hiyo.proto.callback.c.d, com.yy.hiyo.proto.callback.c.c, this.g);
        u.W(new a(this, r23, r2));
        return;
    L13:
        monitor-enter(this);
        int r3 = m(r19, r20, r21, r22, r24, r12, r7);     // Catch: Throwable -> L47
        d r4 = null;
        if (r3 != 1) goto L19;
        if (r23 == null) goto L21;
        this.b.b.add(r23);     // Catch: Throwable -> L47
    L21:
        c r5 = null;
    L22:
        monitor-exit(this);     // Catch: Throwable -> L47
        if (r3 == 1) goto L26;
        if (r3 == 2) goto L37;
        if (r3 == 3) goto L37;
        return;
    L37:
        if (r5 != null) goto L39;
        r5 = o(r19, r20, r21, r22, r23, r24);
    L39:
        x(r19, r20, r21, r22, new g(this, r23, r5), r24, r25);
        boolean r0 = l.E();
        if (r3 != 2) goto L44;
        if (r0 == false) goto L43;
        m.l(this.a, "url:%s, hit cache:0, has a equal request sending, but time exceed!", new Object[]{this.d});
    L43:
        this.g = 0;
        return;
    L44:
        if (r0 == false) goto L55;
        m.l(this.a, "url:%s, hit cache:0, has no valid cache and no equal request is sending!", new Object[]{this.d});
        return;
    L55:
        return;
    L26:
        if (this.g != 0) goto L29;
        this.h = r7;
    L31:
        int r6 = com.yy.hiyo.proto.callback.c.d + 1;
        com.yy.hiyo.proto.callback.c.d = r6;
        this.g++;
        m.l(this.a, "url:%s, hit cache:1, has a equal request is sending happen prevent duplicate num:%d, allRequestNum:%d!", new Object[]{this.d, Integer.valueOf(r6), Integer.valueOf(com.yy.hiyo.proto.callback.c.c)});
        f r8 = this.f;
        c r9 = this.b;
        if (r9 == null) goto L34;
        r4 = r9.a;
    L34:
        r8.b(false, r4, com.yy.hiyo.proto.callback.c.d, com.yy.hiyo.proto.callback.c.c, this.g);
        return;
    L29:
        if ((r7 - this.h) <= 60000) goto L31;
        this.h = r7;
        this.g = 0;
        goto L31
    L19:
        if (r3 != 3) goto L21;
        r5 = o(r19, r20, r21, r22, r23, r24);     // Catch: Throwable -> L47
        this.b = r5;     // Catch: Throwable -> L47
    L47:
        th = move-exception;
        throw th;
    }

    public boolean l(d r8, String r9, byte[] r10, Map<String, String> r11, int r12, Map<String, String> r13) {
        if (r8 != null) goto L6;
        return false;
    L6:
        if (p1.k(r8.a, r9) == false) goto L8;
        int r1 = r8.d;
        if (r1 != r12) goto L14;
        byte[] r14 = r8.b;
        if (r14 == null) goto L20;
        if (r10 != null) goto L20;
    L26:
        if (this.i == false) goto L28;
        m.l(this.a, "request equal:0, by postContent size not equal!", new Object[0]);
    L28:
        return false;
    L20:
        if (r14 != null) goto L22;
        if (r10 != null) goto L26;
    L22:
        if (r10 != null) goto L24;
    L29:
        if (r10 == null) goto L46;
        if (r10.length <= 0) goto L46;
        int r2 = 0;
    L34:
        if (r2 >= r10.length) goto L39;
        if (r10[r2] != r14[r2]) goto L37;
        r2 = r2 + 1;
        goto L34
    L37:
        boolean r15 = false;
    L40:
        if (r15 == true) goto L46;
        if (this.i == false) goto L44;
        m.l(this.a, "request equal:0, by postContent not equal!", new Object[0]);
    L44:
        return false;
    L39:
        r15 = true;
    L46:
        if (k(r8.e, r13) == true) goto L52;
        if (this.i == false) goto L50;
        m.l(this.a, "request equal:0, by postContent not equal:%s, compare:%s!", new Object[]{r8.e, r13});
    L50:
        return false;
    L52:
        if (k(r8.c, r11) == true) goto L58;
        if (this.i == false) goto L56;
        m.l(this.a, "request equal:0, by param not equal:%s, compare:%s!", new Object[]{r8.c, r11});
    L56:
        return false;
    L58:
        if (this.i == false) goto L60;
        m.l(this.a, "request started find:%s, param:%s,head:%s!", new Object[]{r9, r11, r13});
    L60:
        return true;
    L24:
        if (r14.length == r10.length) goto L29;
    L14:
        if (this.i == false) goto L16;
        m.l(this.a, "request equal:0, by type not equal:%s,%d,%d", new Object[]{r9, Integer.valueOf(r1), Integer.valueOf(r12)});
    L16:
        return false;
    L8:
        if (this.i == false) goto L10;
        m.l(this.a, "request equal:0, by url not equal:%s,%s", new Object[]{r9, r8.a});
    L10:
        return false;
    }

    public boolean n(String r8, byte[] r9, Map<String, String> r10, int r11, Map<String, String> r12) {
        c r0 = this.b;
        if (r0 != null) goto L7;
        return false;
    L7:
        return l(r0.a, r8, r9, r10, r11, r12);
    }

    public void q(c r2) {
        if (r2 != this.b) goto L6;
        this.b = null;
        return;
    }

    void r() {
        monitor-enter(this);
        c r0 = this.b;     // Catch: Throwable -> L11
        if (r0 == null) goto L7;
        r0.a.f = 0;     // Catch: Throwable -> L11
    L7:
        if (this.c == null) goto L9;
        this.c = null;     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;
    }

    void s() {
        monitor-enter(this);
        c r0 = this.b;     // Catch: Throwable -> L8
        if (r0 == null) goto L6;
        r0.a.f = 0;     // Catch: Throwable -> L8
    L6:
        monitor-exit(this);     // Catch: Throwable -> L8
        return;
    L8:
        th = move-exception;
        throw th;
    }

    void v(long r4) {
        monitor-enter(this);
        e r0 = this.c;     // Catch: Throwable -> L10
        if (r0 != null) goto L6;
    L8:
        monitor-exit(this);     // Catch: Throwable -> L10
        return;
    L6:
        if ((r4 - r0.a.f) <= this.e) goto L8;
        this.c = null;     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    void w() {
        long r0 = this.e;
        if (r0 > 0) goto L5;
        return;
    L5:
        if (this.c == null) goto L12;
        Runnable r2 = this.j;
        if (r2 == null) goto L9;
        u.Y(r2);
    L9:
        RunnableC2142b r3 = new RunnableC2142b(this, this.c);
        this.j = r3;
        u.X(r3, r0 + 2000);
        return;
    }
}
