package com.yy.mobile.http;

import com.yy.base.net.NetworkConnection;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes10.dex */
public class l extends BaseNetwork {
    protected String i;
    protected String j;

    public l(String r3) {
        if (n.e() == false) goto L5;
        n.a("Download file path " + r3, new Object[0]);
    L5:
        this.i = r3;
        this.j = q(r3);
    }

    protected static String q(String r1) {
        return r1.concat(".tmp");
    }

    @Override // com.yy.mobile.http.BaseNetwork
    public byte[] g(Request<?> r21, NetworkConnection.a r22, int r23) throws IOException, ServerError {
        int r1 = r22.getResponseCode();
        if (r1 < 200) goto L60;
        if (r1 > 299) goto L60;
        int r11 = 0;
        n.f("Download file tmp path " + this.j, new Object[0]);
        File r12 = new File(this.j);
        BufferedOutputStream r13 = new BufferedOutputStream(new FileOutputStream(r12));
        byte[] r14 = new byte[4096];
        InputStream r2 = null;
        InputStream r7 = r22.getInputStream();     // Catch: Throwable -> L50
        if (r7 == null) goto L47;
        long r4 = r22.getContentLength();     // Catch: Throwable -> L42
        n.f("Download content length %d", new Object[]{Long.valueOf(r4)});     // Catch: Throwable -> L42
        long r3 = 0;
    L11:
        int r5 = r7.read(r14);     // Catch: Throwable -> L42
        if (r5 == (-1)) goto L32;
        r13.write(r14, r11, r5);     // Catch: Throwable -> L42
        File r16 = r12;
        long r15 = r5;
        long r6 = r3 + r15;     // Catch: Throwable -> L42
        if (r21.isCanceled() == true) goto L63;
        long r17 = r4;
        InputStream r19 = r7;
        if (m(r15, r4, r21, r6) == false) goto L30;
        long r8 = r6;
        r21.M(new r(r8, r17));     // Catch: Throwable -> L48
    L31:
        r3 = r8;
        r4 = r17;
        r12 = r16;
        r7 = r19;
        r11 = 0;
        goto L11
    L30:
        r8 = r6;
        goto L31
    L63:
    L24:
        th = move-exception;
        Throwable r9 = th;
        r2 = r7;
    L61:
        r13.close();     // Catch: IOException -> L56
        if (r2 == null) goto L77;
        r2.close();     // Catch: IOException -> L56
        throw r9;
    L77:
        throw r9;
    L56:
        e = move-exception;
        n.b("entity to bytes consumingContent error", new Object[]{e});
        throw r9;
    L16:
        if (n.e() == false) goto L18;
        n.a("DownloadNetwork Download cancel. %s ", new Object[]{r21.getUrl()});     // Catch: Throwable -> L24
    L18:
        r22.cancel();     // Catch: Throwable -> L24
        r(r6);     // Catch: Throwable -> L24
        byte[] r10 = new byte[0];     // Catch: Throwable -> L24
        r13.close();     // Catch: IOException -> L21
        r7.close();     // Catch: IOException -> L21
    L23:
        return r10;
    L21:
        e = move-exception;
        n.b("entity to bytes consumingContent error", new Object[]{e});
        goto L23
    L32:
        InputStream r110 = r7;
        File r18 = r12;
        boolean r0 = r18.renameTo(new File(this.i));     // Catch: Throwable -> L48
        n.f("File file.length() %d", new Object[]{Long.valueOf(r18.length())});     // Catch: Throwable -> L48
        Object[] r20 = new Object[1];     // Catch: Throwable -> L48
        if (r0 == false) goto L35;
        int r24 = 1;
    L36:
        r20[0] = Integer.valueOf(r24);     // Catch: Throwable -> L48
        n.f("File rename completed, result %d", r20);     // Catch: Throwable -> L48
        byte[] r25 = this.i.getBytes();     // Catch: Throwable -> L48
        r13.close();     // Catch: IOException -> L39
        r110.close();     // Catch: IOException -> L39
    L41:
        return r25;
    L39:
        e = move-exception;
        n.b("entity to bytes consumingContent error", new Object[]{e});
        goto L41
    L35:
        r24 = 0;
    L42:
        th = th;
        InputStream r111 = r7;
    L44:
        r9 = th;
        r2 = r111;
        goto L61
    L47:
        throw new ServerError("input stream is null", 31, r1);     // Catch: Throwable -> L48
    L48:
        th = th;
    L50:
        th = move-exception;
        r9 = th;
    L60:
        return super.g(r21, r22, r1);
    }

    protected void r(long r1) throws IOException {
        if (n.e() == false) goto L5;
        n.a("OnCancel", new Object[0]);
    L5:
        cancel();
    }
}
