package com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request;

import android.os.SystemClock;
import android.util.SparseArray;
import com.huawei.hms.android.HwBuildEx;
import com.yy.base.logger.m;
import com.yy.base.net.NetworkConnection;
import com.yy.base.utils.p1;
import com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.error.EtagError;
import com.yy.mobile.http.BaseNetwork;
import com.yy.mobile.http.Request;
import com.yy.mobile.http.RequestError;
import com.yy.mobile.http.ServerError;
import com.yy.mobile.http.c0;
import com.yy.mobile.http.k;
import com.yy.mobile.http.n;
import com.yy.mobile.http.o;
import com.yy.mobile.http.p;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class a extends c0 {
    private final SparseArray<Object> A;
    private int B;
    private int C;
    private String D;
    private String E;
    private int F;
    private long G;
    private long H;
    private String I;
    private d z;

    /* JADX INFO: renamed from: com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a$a, reason: collision with other inner class name */
    public static class C2655a {
        private static int a = 0;
        public static final int b = 1;
        public static final int c = 0;
        public static final int d = 0;
        public static final int e = 0;
        public static final int f = 0;
        public static final int g = 0;
        public static final int h = 0;
        public static final int i = 0;
        public static final int j = 0;
        public static final int k = 0;
        public static final int l = 0;
        public static final int m = 0;
        public static final int n = 0;
        public static final int o = 0;
        public static final int p = 0;
        public static final int q = 0;
        public static final int r = 0;
        public static final int s = 0;
        public static final int t = 0;
        public static final int u = 0;

        static {
            int r0 = 1 + 1;
            int r1 = r0 + 1;
            c = r0;
            int r2 = r1 + 1;
            d = r1;
            int r3 = r2 + 1;
            e = r2;
            int r4 = r3 + 1;
            f = r3;
            int r5 = r4 + 1;
            g = r4;
            int r6 = r5 + 1;
            h = r5;
            int r7 = r6 + 1;
            i = r6;
            int r8 = r7 + 1;
            j = r7;
            int r9 = r8 + 1;
            k = r8;
            int r10 = r9 + 1;
            l = r9;
            int r11 = r10 + 1;
            m = r10;
            int r12 = r11 + 1;
            n = r11;
            int r13 = r12 + 1;
            o = r12;
            int r14 = r13 + 1;
            p = r13;
            int r15 = r14 + 1;
            q = r14;
            int r16 = r15 + 1;
            r = r15;
            int r17 = r16 + 1;
            s = r16;
            int r18 = r17 + 1;
            t = r17;
            a = r18 + 1;
            u = r18;
        }
    }

    a(String r7, String r8, boolean r9) {
        this(r7, r8, r9, 15000, HwBuildEx.VersionCodes.CUR_DEVELOPMENT);
    }

    a(String r4, String r5, boolean r6, int r7, int r8) {
        super(new p(), r4, null, null);
        this.A = new SparseArray();
        this.B = 15000;
        this.C = 1;
        this.D = "";
        this.E = "DownloadCenter";
        this.F = 1;
        this.G = -1;
        this.H = -1;
        this.I = "";
        if (r5 != null) goto L5;
    L19:
        n.b("DownloadFilePath is empty.", new Object[0]);
        return;
    L5:
        if (r5.length() == 0) goto L19;
        if (r6 == false) goto L9;
        o r9 = new com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network.a(r5, this);
    L10:
        this.a = r9;
        if (r7 <= 0) goto L13;
        this.B = r7;
    L13:
        h(false);
        if (r8 > 0) goto L17;
        r8 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
    L17:
        g(new k(r8, 2, 1.0f));
        return;
    L9:
        r9 = new com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network.b(r5, this);
        goto L10
    }

    private void F(int r2, Object r3) {
        this.A.put(r2, r3);
    }

    private void p(int r2, String r3) {
        if (p1.E(r3) == false) goto L5;
        return;
    L5:
        F(r2, r3);
    }

    public void A(long r2) {
        p(C2655a.l, String.valueOf(r2));
    }

    public void B(boolean r3, long r4) {
        F(C2655a.m, 1);
        if (r3 == true) goto L5;
        F(C2655a.o, 1);
        return;
    L5:
        F(C2655a.n, Long.valueOf(r4));
    }

    public void C(String r2, int r3) {
        if (p1.G(r2) == false) goto L5;
        this.E = r2;
    L5:
        this.F = r3;
    }

    public void D(String r1) {
        this.I = r1;
    }

    public void E(int r1) {
        this.C = r1;
    }

    public void G(String r1) {
        this.D = r1;
    }

    public void H(long r3) {
        o r0 = this.a;
        if ((r0 instanceof com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network.a) == false) goto L6;
        ((com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network.a) r0).w(r3);
        this.H = r3;
        return;
    }

    public void W(boolean r3) {
        o r0 = this.a;
        if ((r0 instanceof BaseNetwork) == false) goto L6;
        ((BaseNetwork) r0).p(r3);
        return;
    }

    public void X(long r3) {
        o r0 = this.a;
        if ((r0 instanceof com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network.a) == false) goto L6;
        ((com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network.a) r0).x(r3);
        return;
    }

    public void Y(d r1) {
        this.z = r1;
    }

    public void Z(long r3) {
        o r0 = this.a;
        if ((r0 instanceof com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network.a) == false) goto L6;
        ((com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network.a) r0).y(r3);
        this.G = r3;
        return;
    }

    @Override // com.yy.mobile.http.d0
    public int a() {
        int r0 = this.F;
        if (r0 > 0) goto L7;
        return 1;
    L7:
        return r0;
    }

    @Override // com.yy.mobile.http.d0
    public String b() {
        return this.E;
    }

    public void q() {
        o r0 = this.a;
        if ((r0 instanceof com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network.a) == false) goto L6;
        ((com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network.a) r0).r();
    L8:
        m.l("DownloadRequest", "deleteTempFile()", new Object[0]);
        return;
    L6:
        if ((r0 instanceof com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network.b) == false) goto L8;
        ((com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network.b) r0).s();
        goto L8
    }

    public String r(int r2) {
        if ((this.A.get(r2) instanceof String) == true) goto L5;
        return "";
    L5:
        return (String) this.A.get(r2);
    }

    public int s(int r2) {
        if ((this.A.get(r2) instanceof Integer) == true) goto L5;
        return -1;
    L5:
        return ((Integer) this.A.get(r2)).intValue();
    }

    public long t(int r3) {
        if ((this.A.get(r3) instanceof Long) == true) goto L5;
        return -1;
    L5:
        return ((Long) this.A.get(r3)).longValue();
    }

    public long u() {
        return this.G;
    }

    public void v(int r5, Request<?> r6, NetworkConnection.a r7) throws ServerError {
        F(C2655a.f, Integer.valueOf(r5));
        Map<String, List<String>> r8 = r7.getResponseHeaderFields();
        HashMap r9 = new HashMap();
        Iterator<String> r0 = r8.keySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L7;
        String r1 = r0.next();
        r9.put(r1, r8.get(r1).get(0));
        goto L4
    L7:
        if (r9.size() > 0) goto L9;
    L13:
        int r10 = this.C;
        if (r10 == 2) goto L17;
        if (r10 == 3) goto L17;
        return;
    L17:
        if (p1.E(this.D) == true) goto L19;
        return;
    L19:
        if (r5 >= 200) goto L21;
        return;
    L21:
        if (r5 > 299) goto L44;
        int r11 = C2655a.g;
        if (p1.E(r(r11)) == true) goto L39;
        if (this.C != 2) goto L32;
        if (r(r11).length() == 40) goto L32;
        throw new EtagError("response etag is not sha1 key :" + r(r11), 500, r5);
    L32:
        if (this.C == 3) goto L34;
        return;
    L34:
        if (r(r11).length() != 32) goto L37;
        return;
    L37:
        throw new EtagError("response etag is not Md5 key :" + r(r11), 500, r5);
    L39:
        throw new EtagError("response etag empty", 500, r5);
    L44:
        return;
    L9:
        if (p1.E(this.D) == true) goto L11;
        int r12 = C2655a.g;
        String r2 = this.D;
    L12:
        p(r12, r2);
        p(C2655a.j, (String) r9.get("Content-Type"));
        p(C2655a.i, (String) r9.get("Content-Length"));
        p(C2655a.k, (String) r9.get("Content-Location"));
        p(C2655a.h, (String) r9.get("Location"));
        goto L13
    L11:
        r12 = C2655a.g;
        r2 = com.yy.mobile.http.m.a(r9);
        goto L12
    }

    public void w(String r2) {
        if (r2 == null) goto L5;
        F(C2655a.s, r2);
        return;
    }

    public void x() {
        d r0 = this.z;
        if (r0 == null) goto L5;
        r0.a(this);
    L5:
        this.A.clear();
        if (p1.E(getUrl()) == false) goto L8;
    L12:
        F(C2655a.l, String.valueOf(-1));
        F(C2655a.p, Long.valueOf(SystemClock.elapsedRealtime()));
        F(C2655a.q, Long.valueOf(SystemClock.currentThreadTimeMillis()));
        F(C2655a.u, this.I);
        return;
    L8:
        if (getHeaders().containsKey("Host") == false) goto L10;
        int r1 = C2655a.r;
        String r2 = getUrl() + " host: " + getHeaders().get("Host");
    L11:
        F(r1, r2);
        goto L12
    L10:
        r1 = C2655a.r;
        r2 = getUrl();
        goto L11
    }

    public void y(RequestError r7) {
        long r0 = SystemClock.elapsedRealtime() - t(C2655a.p);
        if (r0 > 0) goto L5;
    L7:
        long r1 = SystemClock.currentThreadTimeMillis() - t(C2655a.q);
        if (r1 <= 0) goto L10;
        F(C2655a.c, Long.valueOf(r1));
    L10:
        F(C2655a.u, this.I);
        return;
    L5:
        if (this.G > 0) goto L7;
        F(C2655a.b, Long.valueOf(r0));
        goto L7
    }

    public void z(long r2) {
        F(C2655a.t, Long.valueOf(r2));
    }
}
