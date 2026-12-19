package com.yy.hiyo.videodownload;

import com.hiyo.grace.RequestMethod;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.http.adapter.netfactory.DownloadNetworkFactory;
import com.yy.base.logger.m;
import com.yy.base.net.NetworkConnection;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.transvod.net.NetRequest;
import com.yy.transvod.net.NetRequestClient;
import com.yy.transvod.net.NetRequestHandler;
import java.io.InputStream;
import java.nio.ByteBuffer;
import okio.Segment;

/* JADX INFO: loaded from: classes9.dex */
public class f implements NetRequestClient {
    private DownloadNetworkFactory a;
    private NetworkConnection b;
    private NetworkConnection.a c;
    private NetRequest d;
    private long e;
    private long f;
    private long g;
    private long h;
    private boolean i;
    private long j;
    private com.yy.hiyo.videodownload.a k;
    private Runnable l;

    class a implements Runnable {
        final /* synthetic */ f a;

        a(f r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (f.b(this.a) == null) goto L6;
            f.c(this.a, true);
            f.b(this.a).cancel();
            return;
        }
    }

    public f(com.yy.hiyo.videodownload.a r5) {
        this.a = DownloadNetworkFactory.sDownloadNetworkFactory();
        this.d = null;
        this.e = 0;
        this.g = -1;
        this.h = 0;
        this.i = false;
        this.l = new a(this);
        this.k = r5;
    }

    public static /* synthetic */ void a(f r0) {
        r0.i();
    }

    static /* synthetic */ NetworkConnection b(f r0) {
        return r0.b;
    }

    static /* synthetic */ boolean c(f r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    private void d() {
        if (this.c != null) goto L42;
        g(31);
    L42:
        this.g = p1.Q(this.c.getResponseHeaderField("Content-Length"), -1);     // Catch: Exception -> L7
        String r0 = this.c.getResponseHeaderField("Content-Range");     // Catch: Exception -> L7
    L44:
        int r1 = this.c.getResponseCode();     // Catch: Throwable -> L25 Exception -> L27
        if (r1 >= 200) goto L15;
    L21:
        g(r1);     // Catch: Throwable -> L25 Exception -> L27
        NetworkConnection r2 = this.b;
        if (r2 == null) goto L37;
    L24:
        r2.release();
        return;
    L37:
        return;
    L15:
        if (r1 >= 299) goto L21;
        int r3 = (int) (System.currentTimeMillis() - this.f);     // Catch: Throwable -> L25 Exception -> L27
        NetRequestHandler.onNetStatIntValue(this.e, 15, r3);     // Catch: Throwable -> L25 Exception -> L27
        NetRequestHandler.onNetStatIntValue(this.e, 35, r3);     // Catch: Throwable -> L25 Exception -> L27
        InputStream r4 = this.c.getInputStream();     // Catch: Throwable -> L25 Exception -> L27
        h(r0);     // Catch: Throwable -> L25 Exception -> L27
        f(r4);     // Catch: Throwable -> L25 Exception -> L27
        NetworkConnection r5 = this.b;
        if (r5 == null) goto L45;
        r5.release();
        return;
    L45:
        return;
    L27:
        e = move-exception;
        if (com.yy.base.g.f == false) goto L31;
        e.printStackTrace();     // Catch: Throwable -> L25
    L31:
        m.d("videodownload", "e:" + e, new Object[0]);     // Catch: Throwable -> L25
        if (this.i == true) goto L34;
        g(31);     // Catch: Throwable -> L25
    L34:
        r2 = this.b;
        if (r2 != null) goto L24;
        return;
    L25:
        th = move-exception;
        NetworkConnection r6 = this.b;
        if (r6 == null) goto L41;
        r6.release();
    L41:
        throw th;
    L7:
        e = move-exception;
        if (com.yy.base.g.f == false) goto L11;
        e.printStackTrace();
    L11:
        r0 = "";
        goto L44
    }

    private void e() {
        NetworkConnection r0 = this.b;
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.d.bStreamMode == false) goto L9;
        r0.addHeader("Accept", "text/xml,application/xml,application/xhtml+xml,text/html;q=0.9,text/plain;q=0.8,video/x-mng,image/png,image/jpeg,image/gif;q=0.2,*/*;q=0.1");
        this.b.addHeader("Accept-Language", "en-us,en;q=0.5");
        this.b.addHeader("Accept-Charset", "ISO-8859-1,utf-8;q=0.7,*;q=0.7");
        return;
    }

    private void f(InputStream r8) throws Exception {
        byte[] r1 = new byte[Segment.SIZE];
        ByteBuffer r0 = ByteBuffer.allocateDirect(Segment.SIZE);
    L4:
        if (this.i == true) goto L12;
        int r2 = r8.read(r1);
        if (r2 == (-1)) goto L12;
        this.h += (long) r2;
        r0.put(r1, 0, r2);
        r0.flip();
        if (this.d.bStreamMode == false) goto L10;
        NetRequestHandler.onNetDataStream(this.e, this.j, r0);
    L11:
        r0.clear();
        goto L4
    L10:
        NetRequestHandler.onNetData(this.e, r0);
    L12:
        NetRequestHandler.onNetStatIntValue(this.e, 47, (int) (System.currentTimeMillis() - this.f));
        NetRequestHandler.onNetComplete(this.e, CrashConfig.DEFAULT_MAX_NO_OF_LINES);
    }

    private void g(int r5) {
        if (this.d.bStreamMode == false) goto L5;
        NetRequestHandler.onNetErrorStream(this.e, this.j, r5);
        return;
    L5:
        NetRequestHandler.onNetError(this.e, r5);
    }

    private void h(String r9) {
        if (this.d.rangeEnd > 0) goto L5;
    L10:
        long r0 = -1;
    L11:
        long r6 = this.d.rangeEnd;
        if (r6 <= 0) goto L16;
        if (r0 == (-1)) goto L16;
    L18:
        if (r0 != (-1)) goto L20;
        r0 = this.g;
    L20:
        NetRequestHandler.onNetFileLength(this.e, r0);
    L22:
        if (this.d.bStreamMode == false) goto L27;
        long r1 = i.a();
        this.j = r1;
        NetRequestHandler.onStreamCreate(this.e, r1);
        return;
    L27:
        return;
    L16:
        if (r6 >= 0) goto L22;
    L5:
        if (p1.G(r9) == false) goto L10;
        r0 = Long.parseLong(r9.split("/")[1]);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    private void i() {
        u.r(this.l, 15000);     // Catch: Exception -> L7
        this.f = System.currentTimeMillis();     // Catch: Exception -> L7
        NetworkConnection r0 = this.a.create(j(), 1);     // Catch: Exception -> L7
        this.b = r0;     // Catch: Exception -> L7
        r0.setRequestMethod(String.valueOf(RequestMethod.GET));     // Catch: Exception -> L7
        if (this.d.rangeEnd <= 0) goto L5;
        this.b.addHeader("Range", "bytes=" + this.d.rangeStart + "-" + this.d.rangeEnd);     // Catch: Exception -> L7
    L5:
        e();     // Catch: Exception -> L7
        this.c = this.b.execute();     // Catch: Exception -> L7
        u.Z(this.l);     // Catch: Exception -> L7
        d();     // Catch: Exception -> L7
    L14:
        u.Z(this.l);
        com.yy.hiyo.videodownload.a r1 = this.k;
        if (r1 == null) goto L20;
        r1.a(this.e);
        return;
    L20:
        return;
    L7:
        e = move-exception;
        if (this.i == true) goto L14;
        if (this.d.bStreamMode == false) goto L13;
        NetRequestHandler.onNetErrorStream(this.e, this.j, 1001);
        goto L14
    L13:
        NetRequestHandler.onNetError(this.e, com.yy.base.utils.network.g.s(e));
        goto L14
    }

    private String j() {
        if (this.d.url.contains("?d_") == false) goto L7;
        String r0 = this.d.url;
        return r0.substring(0, r0.indexOf("?"));
    L7:
        return this.d.url;
    }

    @Override // com.yy.transvod.net.NetRequestClient
    public void onSendRequest(long r1, NetRequest r3) {
        this.d = r3;
        this.e = r1;
        u.q(new e(this));
    }

    @Override // com.yy.transvod.net.NetRequestClient
    public void onStopRequest(long r4) {
        if (this.d.bStreamMode == true) goto L8;
        long r5 = this.h;
        if (r5 == 0) goto L8;
        if (r5 < this.g) goto L8;
        return;
    L8:
        NetworkConnection r6 = this.b;
        if (r6 == null) goto L13;
        this.i = true;
        r6.cancel();
        return;
    }
}
