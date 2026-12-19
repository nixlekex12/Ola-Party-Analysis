package com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network;

import com.yy.base.logger.m;
import com.yy.base.net.NetworkConnection;
import com.yy.mobile.http.BaseNetwork;
import com.yy.mobile.http.Request;
import com.yy.mobile.http.RequestError;
import com.yy.mobile.http.ServerError;
import com.yy.mobile.http.n;
import com.yy.mobile.http.r;
import com.yy.mobile.http.x;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
public class a extends BaseNetwork {
    protected RandomAccessFile i;
    private com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a j;
    protected String k;
    protected String l;
    private long m;
    private long n;
    private long o;
    private Thread p;

    public a(String r3, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r4) {
        this.n = -1;
        this.o = 1000;
        this.j = r4;
        this.k = r3;
        this.l = q(r3);
    }

    protected static String q(String r1) {
        return r1.concat(".tmp");
    }

    @Override // com.yy.mobile.http.BaseNetwork, com.yy.mobile.http.o
    public x a(Request<?> r3) throws RequestError {
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r0 = this.j;
        if (r0 == null) goto L14;
        r0.x();
    L14:
        x r4 = u(r3);     // Catch: RequestError -> L9
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r1 = this.j;     // Catch: RequestError -> L9
        if (r1 == null) goto L8;
        r1.y(null);     // Catch: RequestError -> L9
    L8:
        return r4;
    L9:
        e = move-exception;
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2 = this.j;
        if (r2 == null) goto L13;
        r2.y(e);
    L13:
        throw e;
    }

    @Override // com.yy.mobile.http.BaseNetwork
    public byte[] g(Request<?> r2, NetworkConnection.a r3, int r4) throws IOException, ServerError {
        if (r3 == null) goto L9;
        int r5 = r3.getResponseCode();
        if (r2 == null) goto L9;
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r0 = this.j;
        if (r0 == null) goto L9;
        r0.v(r5, r2, r3);
    L9:
        return s(r2, r3);
    }

    public void r() {
        File r0 = new File(this.l);
        if (r0.exists() == true) goto L5;
        return;
    L5:
        if (r0.isFile() == false) goto L9;
        r0.delete();
        return;
    }

    public byte[] s(Request<?> r40, NetworkConnection.a r41) throws IOException, ServerError {
        boolean r0 = this.c;
        int r12 = r41.getResponseCode();
        if (r40 == null) goto L6;
        m.l("MyDownloadContinueNetwork", "entityToBytesInner %d %s", new Object[]{Integer.valueOf(r12), r40.getUrl()});
    L6:
        if (r12 >= 200) goto L8;
        NetworkConnection.a r1 = r41;
    L185:
        return super.g(r40, r1, r12);
    L8:
        if (r12 <= 299) goto L10;
        r1 = r41;
        goto L185
    L10:
        if (r40 == null) goto L182;
        if (r40.L() == null) goto L182;
        if (n.e() == false) goto L17;
        n.a("Start continue download url=" + r40.getUrl(), new Object[0]);
    L17:
        if (n.e() == false) goto L19;
        n.a("Download file tmp path " + this.l, new Object[0]);
    L19:
        byte[] r7 = new byte[4096];
        if (r0 == false) goto L22;
        ByteArrayOutputStream r6 = new ByteArrayOutputStream(Segment.SIZE);
    L23:
        long r16 = 0;
        InputStream r4 = r41.getInputStream();     // Catch: Throwable -> L158 IOException -> L160
        if (r4 == null) goto L203;
        t();     // Catch: Throwable -> L158 IOException -> L160
        long r2 = v(r41);     // Catch: Throwable -> L158 IOException -> L160
        long r18 = r41.getContentLength();     // Catch: IOException -> L151 Throwable -> L158
        long r13 = r18 + r2;
    L149:
        e = e;
    L163:
        n.b("Download file: " + e.toString(), new Object[0]);     // Catch: Throwable -> L174
        File r3 = new File(this.k).getParentFile();     // Catch: Throwable -> L174
        long r5 = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.f();     // Catch: Throwable -> L174
        long r8 = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.c();     // Catch: Throwable -> L174
        if (r3 == null) goto L166;
        r16 = com.yy.mobile.backgroundprocess.services.downloadcenter.base.b.g(r3);     // Catch: Throwable -> L174
    L166:
        long r10 = r16;
        String r9 = "iTSpace:" + r5 + " iASpace:" + r8 + " dUSpace:" + r10;     // Catch: Throwable -> L174
        n.b("Download IOError: " + r9, new Object[0]);     // Catch: Throwable -> L174
        if (r10 >= 5120) goto L169;
    L170:
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r11 = this.j;     // Catch: Throwable -> L174
        if (r11 == null) goto L173;
        r11.w(r9);     // Catch: Throwable -> L174
    L173:
        throw e;     // Catch: Throwable -> L174
    L169:
        if ((r10 * 1024) >= (r13 - r2)) goto L173;
    L31:
        if (n.e() == false) goto L33;
        n.a("Download content length %d", new Object[]{Long.valueOf(r13)});     // Catch: IOException -> L149 Throwable -> L158
    L33:
        long r21 = System.currentTimeMillis();     // Catch: IOException -> L149 Throwable -> L158
        Thread r14 = Thread.currentThread();     // Catch: IOException -> L149 Throwable -> L158
        long r25 = 0;
        long r27 = r21;
        long r29 = -1;
        long r31 = -1;
    L34:
        int r15 = r4.read(r7);     // Catch: IOException -> L149 Throwable -> L158
        if (r15 == (-1)) goto L109;
        int r33 = r12;
        long r17 = this.n;     // Catch: IOException -> L149 Throwable -> L158
        if (r40.isCanceled() == true) goto L39;
        this.i.write(r7, 0, r15);     // Catch: IOException -> L149 Throwable -> L158
        if (r6 == null) goto L51;
        r6.write(r7, 0, r15);     // Catch: IOException -> L149 Throwable -> L158
    L51:
        InputStream r19 = r4;
        long r20 = r15;
        long r22 = r2 + r20;
        r25 = r25 + r20;
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r23 = this.j;     // Catch: IOException -> L106 Throwable -> L158
        if (r23 == null) goto L55;
        r23.A(r22);     // Catch: IOException -> L149 Throwable -> L158
    L55:
        r31 = System.currentTimeMillis();     // Catch: IOException -> L106 Throwable -> L158
        if (r13 == (-1)) goto L62;
        long r35 = r22;
        Thread r110 = r14;
        boolean r24 = m(r20, r13, r40, r35);     // Catch: IOException -> L60 Throwable -> L174
    L63:
        if (r24 == true) goto L66;
    L68:
        boolean r26 = false;
    L69:
        if (r26 == true) goto L192;
        long r28 = r35;
    L82:
        if (r110 == null) goto L105;
        if (r17 <= 0) goto L105;
        if ((r31 - r29) <= 1000) goto L105;
        long r30 = r31 - r21;
        long r32 = r25 - (r30 * r17);
        if (r32 <= 0) goto L105;
        m.l("lllllllllllllll", "sleep:%d hasReadCount :%d timeGap:%d", new Object[]{Long.valueOf(r32 / r17), Long.valueOf(r25), Long.valueOf(r30)});     // Catch: Throwable -> L94 InterruptedException -> L96
        this.p = r110;     // Catch: Throwable -> L94 InterruptedException -> L96
        Thread.sleep(r32 / r17);     // Catch: Throwable -> L94 InterruptedException -> L96
        Thread r34 = null;
    L92:
        this.p = r34;     // Catch: IOException -> L77 Throwable -> L174
        r29 = r31;
        goto L105
    L96:
        e = move-exception;
        r34 = null;
        e.printStackTrace();     // Catch: Throwable -> L101
    L101:
        th = th;
    L102:
        this.p = r34;     // Catch: IOException -> L77 Throwable -> L174
        throw th;     // Catch: IOException -> L77 Throwable -> L174
    L77:
        e = e;
    L108:
        r2 = r28;
    L94:
        th = th;
        r34 = null;
    L105:
        r2 = r28;
        r14 = r110;
        r12 = r33;
        r7 = r7;
        r4 = r19;
        r6 = r6;
        goto L34
    L192:
        r28 = r35;
        r r36 = new r(r28, r13);     // Catch: IOException -> L77 Throwable -> L174
        if (r6 == 0) goto L75;
        r36.d(r6.toByteArray());     // Catch: IOException -> L77 Throwable -> L174
        r6.reset();     // Catch: IOException -> L77 Throwable -> L174
    L75:
        r40.M(r36);     // Catch: IOException -> L77 Throwable -> L174
        r27 = r31;
    L79:
        e = e;
        r28 = r35;
        goto L108
    L66:
        if ((r31 - r27) < this.o) goto L68;
        r26 = true;
    L60:
        e = e;
        r2 = r35;
        goto L163
    L62:
        r35 = r22;
        r110 = r14;
        r24 = true;
    L106:
        e = e;
        r28 = r22;
        goto L108
    L39:
        if (n.e() == false) goto L41;
        n.a("MyDownloadContinueNetwork Download cancel. %s ", new Object[]{r40.getUrl()});     // Catch: IOException -> L149 Throwable -> L158
    L41:
        r41.cancel();     // Catch: IOException -> L149 Throwable -> L158
        byte[] r37 = new byte[0];     // Catch: IOException -> L149 Throwable -> L158
        RandomAccessFile r38 = this.i;
        if (r38 == null) goto L45;
        r38.close();
    L45:
        if (r6 == null) goto L47;
        r6.close();
    L47:
        return r37;
    L109:
        InputStream r39 = r4;
        ByteArrayOutputStream r310 = r6;
        int r311 = r12;
    L147:
        e = e;
        goto L163
    L111:
        if (r40.K() == null) goto L116;
        r r42 = new r(r2, r13);     // Catch: IOException -> L147 Throwable -> L174
        if (r310 == null) goto L115;
        r42.d(r310.toByteArray());     // Catch: IOException -> L147 Throwable -> L174
        r310.reset();     // Catch: IOException -> L147 Throwable -> L174
    L115:
        r40.M(r42);     // Catch: IOException -> L147 Throwable -> L174
    L116:
        r39.close();     // Catch: IOException -> L147 Throwable -> L174
        if (r18 > 0) goto L119;
    L123:
        File r43 = new File(this.l);     // Catch: IOException -> L147 Throwable -> L174
        if (r43.exists() == true) goto L126;
    L128:
        boolean r44 = false;
    L129:
        long r45 = r43.length();     // Catch: IOException -> L147 Throwable -> L174
        if (r43.renameTo(new File(this.k)) == true) goto L135;
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r46 = this.j;     // Catch: IOException -> L147 Throwable -> L174
        if (r46 == null) goto L135;
        r46.B(r44, r45);     // Catch: IOException -> L147 Throwable -> L174
    L135:
        if (n.e() == false) goto L138;
        n.a("File rename completed ", new Object[0]);     // Catch: IOException -> L147 Throwable -> L174
    L138:
        if (n.e() == false) goto L140;
        n.a("File download completed url:%s, total size:%d, consume time:%d", new Object[]{r40.getUrl(), Long.valueOf(r25), Long.valueOf(r31 - r21)});     // Catch: IOException -> L147 Throwable -> L174
    L140:
        byte[] r47 = this.k.getBytes();     // Catch: IOException -> L147 Throwable -> L174
        RandomAccessFile r48 = this.i;
        if (r48 == null) goto L144;
        r48.close();
    L144:
        if (r310 == null) goto L146;
        r310.close();
    L146:
        return r47;
    L126:
        if (r43.isFile() == false) goto L128;
        r44 = true;
        goto L129
    L119:
        if (r2 >= r13) goto L123;
        throw new ServerError("Download progress less than contentLength " + r2 + "/" + r13, 500, r311);     // Catch: IOException -> L147 Throwable -> L174
    L151:
        e = e;
        r13 = 0;
        goto L163
    L203:
    L156:
        e = e;
    L162:
        r2 = 0;
        r13 = 0;
        goto L163
    L155:
        throw new ServerError("input stream is null", 31, r12);     // Catch: IOException -> L156 Throwable -> L174
    L174:
        th = th;
    L175:
        RandomAccessFile r49 = this.i;
        if (r49 == null) goto L178;
        r49.close();
    L178:
        if (r38 == null) goto L180;
        r38.close();
    L180:
        throw th;
    L160:
        e = e;
    L158:
        th = th;
        ByteArrayOutputStream r312 = r6;
        goto L175
    L22:
        r6 = null;
    L182:
        throw new IOException("request params error");
    }

    public void t() throws IOException {
        File r0 = new File(this.l);
        if (r0.exists() == false) goto L7;
        if (r0.isFile() == false) goto L7;
    L9:
        this.i = new RandomAccessFile(r0, "rw");
        return;
    L7:
        if (r0.createNewFile() == true) goto L9;
        m.d("MyDownloadContinueNetwo", "tempFile.createNewFile() error", new Object[0]);
        goto L9
    }

    public x u(Request<?> r8) throws RequestError {
        m.l("MyDownloadContinueNetwork", "performTheRequest %s", new Object[]{r8.getUrl()});     // Catch: Exception -> L17
        File r1 = new File(this.l);     // Catch: Exception -> L17
        if (r1.exists() == true) goto L7;
    L15:
        this.j.z(-1);     // Catch: Exception -> L17
        r1.createNewFile();     // Catch: Exception -> L17
        r8.getHeaders().remove("Range");     // Catch: Exception -> L17
    L20:
        return super.a(r8);
    L7:
        if (r1.isFile() == false) goto L15;
        long r2 = r1.length();     // Catch: Exception -> L17
        this.m = r2;     // Catch: Exception -> L17
        if (r2 > 0) goto L11;
    L14:
        this.j.z(this.m);     // Catch: Exception -> L17
        goto L20
    L11:
        if (n.e() == false) goto L13;
        n.a("Last progress = " + this.m, new Object[0]);     // Catch: Exception -> L17
    L13:
        r8.getHeaders().put("Range", "bytes=" + this.m + "-");     // Catch: Exception -> L17
    L17:
        e = move-exception;
        n.c(e, "Load config file error", new Object[0]);
        goto L20
    }

    public int v(NetworkConnection.a r5) throws IOException {
        int r2 = 0;
        if (r5.getResponseHeaderField("Content-Range") == null) goto L18;
        String r6 = r5.getResponseHeaderField("Content-Range");
        n.f("seekLocationAndReturn rangeValue = " + r6, new Object[0]);
        String[] r7 = r6.split(" ");
        if (r7.length <= 1) goto L18;
        if (r7[1].contains("-") == false) goto L18;
        int r8 = Integer.parseInt(r7[1].split("-")[0]);     // Catch: NumberFormatException -> L11
    L13:
        n.f("SeekLocation = " + r8, new Object[0]);
        if (r8 < 0) goto L17;
        r2 = r8;
    L17:
        this.i.seek(r2);
    L11:
        e = move-exception;
        n.c(e, "Range number parse error", new Object[0]);
        r8 = 0;
    L18:
        return r2;
    }

    public void w(long r4) {
        if (r4 <= 0) goto L6;
        this.o = r4;
        return;
    }

    public void x(long r1) {
        this.m = r1;
    }

    public void y(long r4) {
        long r0 = this.n;
        this.n = r4;
        if (r0 != r4) goto L5;
        return;
    L5:
        if (this.p != null) goto L17;
        return;
    L17:
        m.l("lllllllllllllll", "mCurSleepThread.interrupt", new Object[0]);     // Catch: Throwable -> L9 Exception -> L11
        this.p.interrupt();     // Catch: Throwable -> L9 Exception -> L11
    L13:
        this.p = null;
        return;
    L11:
        e = move-exception;
        m.e("MyDownloadContinueNetwo", e);     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        this.p = null;
        throw th;
    }
}
