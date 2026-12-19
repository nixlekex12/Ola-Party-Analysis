package com.apm.insight.k;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class j {
    private final String a;
    private HttpURLConnection b;
    private String c;
    private boolean d;
    private f e;
    private m f;

    public j(String r4, String r5, boolean r6) {
        this.c = r5;
        this.d = r6;
        String r7 = "AAA" + System.currentTimeMillis() + "AAA";
        this.a = r7;
        HttpURLConnection r8 = (HttpURLConnection) new URL(r4).openConnection();
        this.b = r8;
        r8.setUseCaches(false);
        this.b.setDoOutput(true);
        this.b.setDoInput(true);
        this.b.setRequestMethod("POST");
        this.b.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + r7);
        if (r6 == false) goto L5;
        this.b.setRequestProperty("Content-Encoding", "gzip");
        this.f = new m(this.b.getOutputStream());
        return;
    L5:
        this.e = new f(this.b.getOutputStream());
    }

    public String a() {
        ArrayList r0 = new ArrayList();
        byte[] r1 = ("\r\n--" + this.a + "--\r\n").getBytes();
        if (this.d == false) goto L5;
        this.f.write(r1);
        this.f.b();
        this.f.a();
    L6:
        int r2 = this.b.getResponseCode();
        if (r2 != 200) goto L19;
        BufferedReader r3 = new BufferedReader(new InputStreamReader(this.b.getInputStream()));
    L9:
        String r4 = r3.readLine();
        if (r4 == null) goto L12;
        r0.add(r4);
        goto L9
    L12:
        r3.close();
        this.b.disconnect();
        StringBuilder r5 = new StringBuilder();
        Iterator r6 = r0.iterator();
    L14:
        if (r6.hasNext() == false) goto L17;
        r5.append((String) r6.next());
        goto L14
    L17:
        return r5.toString();
    L19:
        throw new IOException("Server returned non-OK status: " + r2);
    L5:
        this.e.write(r1);
        this.e.flush();
        this.e.a();
        goto L6
    }

    public void a(String r5, File r6, Map<String, String> r7) {
        String r0 = r6.getName();
        StringBuilder r1 = new StringBuilder();
        r1.append("--");
        r1.append(this.a);
        r1.append("\r\n");
        r1.append("Content-Disposition: form-data; name=\"");
        r1.append(r5);
        r1.append("\"; filename=\"");
        r1.append(r0);
        r1.append("\"");
        Iterator<Map.Entry<String, String>> r8 = r7.entrySet().iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        Map.Entry<String, String> r2 = r8.next();
        r1.append("; ");
        r1.append(r2.getKey());
        r1.append("=\"");
        r1.append(r2.getValue());
        r1.append("\"");
        goto L4
    L6:
        r1.append("\r\n");
        r1.append("Content-Transfer-Encoding: binary");
        r1.append("\r\n");
        r1.append("\r\n");
        if (this.d == false) goto L9;
        this.f.write(r1.toString().getBytes());
    L10:
        FileInputStream r9 = new FileInputStream(r6);
        byte[] r10 = new byte[Segment.SIZE];
    L11:
        int r11 = r9.read(r10);
        if (r11 == (-1)) goto L18;
        if (this.d == false) goto L16;
        OutputStream r3 = this.f;
    L17:
        r3.write(r10, 0, r11);
        goto L11
    L16:
        r3 = this.e;
        goto L17
    L18:
        r9.close();
        if (this.d == false) goto L21;
        this.f.write("\r\n".getBytes());
        return;
    L21:
        this.e.write("\r\n".getBytes());
        this.e.flush();
        return;
    L9:
        this.e.write(r1.toString().getBytes());
        goto L10
    }

    public void a(String r2, String r3) {
        a(r2, r3, false);
    }

    public void a(String r4, String r5, boolean r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("--");
        r0.append(this.a);
        r0.append("\r\n");
        r0.append("Content-Disposition: form-data; name=\"");
        r0.append(r4);
        r0.append("\"");
        r0.append("\r\n");
        r0.append("Content-Type: text/plain; charset=");
        r0.append(this.c);
        r0.append("\r\n");
        r0.append("\r\n");
        if (this.d == false) goto L6;
        this.f.write(r0.toString().getBytes());     // Catch: IOException -> L8
    L19:
        goto L9
    L6:
        this.e.write(r0.toString().getBytes());     // Catch: IOException -> L8
    L9:
        byte[] r7 = r5.getBytes();
        if (r6 == false) goto L18;
        r7 = com.apm.insight.i.i().getEncryptImpl().a(r7);
    L18:
        if (this.d == false) goto L15;
        this.f.write(r7);     // Catch: IOException -> L17
        this.f.write("\r\n".getBytes());     // Catch: IOException -> L17
        return;
    L15:
        this.e.write(r7);     // Catch: IOException -> L17
        this.e.write("\r\n".getBytes());     // Catch: IOException -> L17
        return;
    }

    public void a(String r4, File... r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("--");
        r0.append(this.a);
        r0.append("\r\n");
        r0.append("Content-Disposition: form-data; name=\"");
        r0.append(r4);
        r0.append("\"; filename=\"");
        r0.append(r4);
        r0.append("\"");
        r0.append("\r\n");
        r0.append("Content-Transfer-Encoding: binary");
        r0.append("\r\n");
        r0.append("\r\n");
        if (this.d == false) goto L5;
        this.f.write(r0.toString().getBytes());
    L7:
        if (this.d == false) goto L9;
        OutputStream r6 = this.f;
    L10:
        com.apm.insight.l.i.a(r6, r5);
        if (this.d == false) goto L13;
        this.f.write("\r\n".getBytes());
        return;
    L13:
        this.e.write("\r\n".getBytes());
        this.e.flush();
        return;
    L9:
        r6 = this.e;
        goto L10
    L5:
        this.e.write(r0.toString().getBytes());
        goto L7
    }
}
