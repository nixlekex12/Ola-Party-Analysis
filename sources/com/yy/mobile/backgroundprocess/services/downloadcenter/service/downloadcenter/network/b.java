package com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.network;

import com.yy.base.net.NetworkConnection;
import com.yy.mobile.http.Request;
import com.yy.mobile.http.RequestError;
import com.yy.mobile.http.ServerError;
import com.yy.mobile.http.l;
import com.yy.mobile.http.n;
import com.yy.mobile.http.r;
import com.yy.mobile.http.x;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes10.dex */
public class b extends l {
    private com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a k;

    public b(String r1, com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2) {
        super(r1);
        this.k = r2;
    }

    @Override // com.yy.mobile.http.BaseNetwork, com.yy.mobile.http.o
    public x a(Request<?> r4) throws RequestError {
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r0 = this.k;
        if (r0 == null) goto L20;
        r0.x();
    L20:
        x r1 = super.a(r4);     // Catch: RequestError -> L12
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2 = this.k;     // Catch: RequestError -> L12
        if (r2 == null) goto L9;
        r2.y(null);     // Catch: RequestError -> L12
    L9:
        if (r4.isCanceled() == false) goto L11;
        s();     // Catch: RequestError -> L12
    L11:
        return r1;
    L12:
        e = move-exception;
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r3 = this.k;
        if (r3 == null) goto L17;
        r3.y(e);
    L17:
        if (r4.isCanceled() == false) goto L19;
        s();
    L19:
        throw e;
    }

    @Override // com.yy.mobile.http.l, com.yy.mobile.http.BaseNetwork
    public byte[] g(Request<?> r23, NetworkConnection.a r24, int r25) throws IOException, ServerError {
        int r1 = r24.getResponseCode();
        if (r23 == null) goto L7;
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r2 = this.k;
        if (r2 == null) goto L7;
        r2.v(r1, r23, r24);
    L7:
        int r11 = 1;
        int r12 = 0;
        if (r1 < 200) goto L117;
        if (r1 > 299) goto L117;
        if (r23 == null) goto L115;
        if (r23.L() == null) goto L115;
        File r13 = new File(this.j);
        BufferedOutputStream r14 = new BufferedOutputStream(new FileOutputStream(r13));
        byte[] r15 = new byte[4096];
        InputStream r3 = null;
        if (this.c == false) goto L18;
        ByteArrayOutputStream r7 = new ByteArrayOutputStream(Segment.SIZE);
    L122:
        InputStream r8 = r24.getInputStream();     // Catch: Throwable -> L106
        if (r8 == null) goto L103;
        long r4 = r24.getContentLength();     // Catch: Throwable -> L98
        if (n.e() == true) goto L124;
    L27:
        long r5 = 0;
    L28:
        int r6 = r8.read(r15);     // Catch: Throwable -> L98
        if (r6 == (-1)) goto L59;
        if (r23.isCanceled() == true) goto L33;
        r14.write(r15, r12, r6);     // Catch: Throwable -> L98
        if (r7 == null) goto L43;
        r7.write(r15, r12, r6);     // Catch: Throwable -> L25
    L43:
        long r16 = r6;
        long r9 = r5 + r16;
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r10 = this.k;     // Catch: Throwable -> L98
        if (r10 == null) goto L48;
        r10.A(r9);     // Catch: Throwable -> L25
    L48:
        if (r4 == (-1)) goto L51;
        long r18 = r9;
        boolean r17 = m(r16, r4, r23, r18);     // Catch: Throwable -> L104
    L52:
        if (r17 == false) goto L57;
        long r19 = r18;
        r r20 = new r(r19, r4);     // Catch: Throwable -> L104
        if (r7 == 0) goto L56;
        r20.d(r7.toByteArray());     // Catch: Throwable -> L104
        r7.reset();     // Catch: Throwable -> L104
    L56:
        r23.M(r20);     // Catch: Throwable -> L104
    L58:
        r5 = r19;
        r4 = r4;
        r8 = r8;
        r7 = r7;
        r11 = 1;
        r12 = 0;
        goto L28
    L57:
        r19 = r18;
        goto L58
    L51:
        r18 = r9;
        r17 = true;
        goto L52
    L33:
        if (n.e() == false) goto L35;
        Object[] r21 = new Object[r11];     // Catch: Throwable -> L25
        r21[r12] = r23.getUrl();     // Catch: Throwable -> L25
        n.a("MyDownloadNetwork Download cancel. %s ", r21);     // Catch: Throwable -> L25
    L35:
        r24.cancel();     // Catch: Throwable -> L25
        r(r5);     // Catch: Throwable -> L25
        byte[] r0 = new byte[r12];     // Catch: Throwable -> L25
        r8.close();
        r14.close();
        if (r7 == null) goto L39;
        r7.close();
    L39:
        return r0;
    L25:
        th = th;
        ByteArrayOutputStream r22 = r7;
        r3 = r8;
    L108:
        if (r3 == null) goto L110;
        r3.close();
    L110:
        r14.close();
        if (r22 == null) goto L113;
        r22.close();
    L113:
        throw th;
    L59:
        long r110 = r4;
        ByteArrayOutputStream r26 = r7;
        InputStream r27 = r8;
        if (r23.K() == null) goto L66;
        r r28 = new r(r5, r110);     // Catch: Throwable -> L104
        if (r26 == null) goto L64;
        r28.d(r26.toByteArray());     // Catch: Throwable -> L104
        r26.reset();     // Catch: Throwable -> L104
    L64:
        r23.M(r28);     // Catch: Throwable -> L104
    L66:
        if (r110 == (-1)) goto L73;
        if (r5 == r110) goto L70;
    L71:
        n.b("Download file tmp path " + this.j, new Object[0]);     // Catch: Throwable -> L104
        n.b("contentLength %d, downloaded size %d", new Object[]{Long.valueOf(r110), Long.valueOf(r5)});     // Catch: Throwable -> L104
    L76:
        if (n.e() == false) goto L79;
        n.a("File download completed", new Object[0]);     // Catch: Throwable -> L104
    L79:
        if (r13.exists() == true) goto L81;
    L83:
        boolean r111 = false;
    L84:
        long r29 = r13.length();     // Catch: Throwable -> L104
        if (r13.renameTo(new File(this.i)) == true) goto L91;
        com.yy.mobile.backgroundprocess.services.downloadcenter.service.downloadcenter.request.a r30 = this.k;     // Catch: Throwable -> L104
        if (r30 == null) goto L89;
        r30.B(r111, r29);     // Catch: Throwable -> L104
    L89:
        n.b("Download file tmp path " + this.j, new Object[0]);     // Catch: Throwable -> L104
        n.b("File rename failed", new Object[0]);     // Catch: Throwable -> L104
    L93:
        byte[] r31 = this.i.getBytes();     // Catch: Throwable -> L104
        r27.close();
        r14.close();
        if (r26 == null) goto L97;
        r26.close();
    L97:
        return r31;
    L91:
        if (n.e() == false) goto L93;
        n.a("File rename completed", new Object[0]);     // Catch: Throwable -> L104
        goto L93
    L81:
        if (r13.isFile() == false) goto L83;
        r111 = true;
        goto L84
    L70:
        if (r110 == 0) goto L71;
    L73:
        if (n.e() == false) goto L76;
        n.a("Downloaded size:" + String.valueOf(r5), new Object[0]);     // Catch: Throwable -> L104
        goto L76
    L124:
        n.a("Download content length %d", new Object[]{Long.valueOf(r4)});     // Catch: Throwable -> L25
    L98:
        th = th;
        r22 = r7;
        InputStream r210 = r8;
    L100:
        r3 = r210;
        goto L108
    L103:
        throw new ServerError("input stream is null", 31, r1);     // Catch: Throwable -> L104
    L104:
        th = th;
    L106:
        th = th;
        r22 = r7;
        goto L108
    L18:
        r7 = null;
    L115:
        throw new IOException("request params error httpcode = " + r1);
    L117:
        if (n.e() == false) goto L120;
        n.a("Download error: %d", new Object[]{Integer.valueOf(r1)});
    L120:
        return super.g(r23, r24, r1);
    }

    public void s() {
        File r0 = new File(this.j);
        if (r0.exists() == true) goto L5;
        return;
    L5:
        if (r0.isFile() == false) goto L9;
        r0.delete();
        return;
    }
}
