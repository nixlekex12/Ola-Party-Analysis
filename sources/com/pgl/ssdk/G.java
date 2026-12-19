package com.pgl.ssdk;

import android.content.Context;
import com.huawei.hms.android.HwBuildEx;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public abstract class G {
    private String a;
    public String b;
    private int c;
    private int d;
    private byte[] e;
    private int f;
    private byte[] g;
    private int h;
    private int i;
    private int j;
    private boolean k;
    private HttpURLConnection l;
    private Runnable m;

    class a implements Runnable {
        final /* synthetic */ G a;

        a(G r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (G.a(this.a) == false) goto L5;
            return;
        L5:
            if (G.b(this.a) >= G.d(this.a)) goto L11;
            G.c(this.a);
            Q r0 = M.a().b();
            if (r0 == null) goto L12;
            r0.post(this);
            return;
        L12:
            return;
        }
    }

    public G(Context r3, String r4) {
        this.b = "";
        this.f = -1;
        this.g = null;
        this.h = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.i = 2;
        this.j = 0;
        this.k = false;
        this.l = null;
        this.m = new a(this);
        if (r4 != null) goto L5;
    L6:
        r4 = "";
    L7:
        this.a = r4;
        return;
    L5:
        if (r4.length() > 0) goto L7;
        goto L6
    }

    private void a(int r6) {
        if (r6 != 1) goto L5;
        String r7 = "application/json; charset=utf-8";
    L10:
        if (r7.length() <= 0) goto L12;
        this.l.addRequestProperty("Content-Type", r7);
    L12:
        this.l.addRequestProperty("Cookie", "sessionid=" + this.a);
        String r8 = Locale.getDefault().getLanguage();     // Catch: Throwable -> L20
        if (r8.equalsIgnoreCase("zh") == false) goto L18;
        this.l.addRequestProperty("Accept-Language", Locale.getDefault().toString() + "," + r8 + ";q=0.9");     // Catch: Throwable -> L20
        return;
    L18:
        this.l.addRequestProperty("Accept-Language", Locale.getDefault().toString() + "," + r8 + ";q=0.9,en-US;q=0.6,en;q=0.4");     // Catch: Throwable -> L20
        return;
    L22:
        return;
    L5:
        if (r6 == 2) goto L7;
        r7 = "";
        goto L10
    L7:
        r7 = "application/octet-stream";
        goto L10
    }

    private boolean a() {
        boolean r1 = true;
        URL r3 = new URL(this.b);     // Catch: Throwable -> L44
        if (this.k == false) goto L7;
        HttpsURLConnection.setDefaultSSLSocketFactory(SSLContext.getInstance("TLS").getSocketFactory());     // Catch: Throwable -> L44
        HttpURLConnection r4 = (HttpURLConnection) r3.openConnection(Proxy.NO_PROXY);     // Catch: Throwable -> L44
    L6:
        this.l = r4;     // Catch: Throwable -> L44
        this.l.setConnectTimeout(this.h);     // Catch: Throwable -> L44
        this.l.setReadTimeout(this.h);     // Catch: Throwable -> L44
        int r5 = this.c;     // Catch: Throwable -> L44
        if (r5 != 1) goto L11;
        String r6 = "POST";
    L24:
        this.l.setRequestMethod(r6);     // Catch: Throwable -> L44
        a(this.d);     // Catch: Throwable -> L44
        byte[] r7 = this.e;     // Catch: Throwable -> L44
        if (r7 != null) goto L27;
    L29:
        this.l.connect();     // Catch: Throwable -> L44
        this.f = this.l.getResponseCode();     // Catch: Throwable -> L38
        InputStream r8 = this.l.getInputStream();     // Catch: Throwable -> L38
        ByteArrayOutputStream r9 = new ByteArrayOutputStream();     // Catch: Throwable -> L52
        byte[] r10 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L52
    L32:
        int r11 = r8.read(r10, 0, Segment.SHARE_MINIMUM);     // Catch: Throwable -> L52
        if (r11 <= 0) goto L35;
        r9.write(r10, 0, r11);     // Catch: Throwable -> L52
        goto L32
    L35:
        this.g = r9.toByteArray();     // Catch: Throwable -> L52
    L36:
        r8.close();     // Catch: Throwable -> L44
    L41:
        HttpURLConnection r2 = this.l;
        if (r2 != null) goto L48;
    L49:
        if (r1 == false) goto L51;
        a(this.f, this.g);
    L51:
        return r1;
    L48:
        r2.disconnect();
        this.l = null;
    L39:
        if (r8 == null) goto L41;
    L38:
        r8 = null;
        goto L39
    L27:
        if (r7.length <= 0) goto L29;
        this.l.setDoOutput(true);     // Catch: Throwable -> L44
        OutputStream r12 = this.l.getOutputStream();     // Catch: Throwable -> L44
        r12.write(this.e);     // Catch: Throwable -> L44
        r12.flush();     // Catch: Throwable -> L44
        r12.close();     // Catch: Throwable -> L44
        goto L29
    L11:
        if (r5 != 3) goto L13;
        r6 = "PUT";
        goto L24
    L13:
        if (r5 != 4) goto L15;
        r6 = "DELETE";
        goto L24
    L15:
        if (r5 != 5) goto L17;
        r6 = "HEAD";
        goto L24
    L17:
        if (r5 == 6) goto L19;
        r6 = "GET";
        goto L24
    L19:
        r6 = "TRACE";
        goto L24
    L7:
        r4 = (HttpURLConnection) r3.openConnection();     // Catch: Throwable -> L44
    L44:
        HttpURLConnection r13 = this.l;
        if (r13 != null) goto L47;
        r1 = false;
        goto L49
    L47:
        r2 = r13;
        r1 = false;
        goto L48
    }

    static /* synthetic */ boolean a(G r0) {
        return r0.a();
    }

    static /* synthetic */ int b(G r0) {
        return r0.j;
    }

    static /* synthetic */ int c(G r2) {
        int r0 = r2.j;
        r2.j = r0 + 1;
        return r0;
    }

    static /* synthetic */ int d(G r0) {
        return r0.i;
    }

    public void a(int r1, int r2, byte[] r3) {
        this.c = r1;
        this.d = r2;
        this.e = r3;
        Runnable r4 = this.m;
        if (r4 == null) goto L8;
        Q r5 = M.a().b();
        if (r5 == null) goto L9;
        r5.post(r4);
        return;
    L9:
        return;
    }

    public abstract boolean a(int r1, byte[] r2);
}
