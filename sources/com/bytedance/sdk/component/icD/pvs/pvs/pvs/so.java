package com.bytedance.sdk.component.icD.pvs.pvs.pvs;

import com.bytedance.sdk.component.icD.pvs.mnm;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class so extends mnm {
    InputStream icD;
    HttpURLConnection pvs;

    so(HttpURLConnection r3) throws IOException {
        this.pvs = r3;
        this.icD = new sUS(r3.getInputStream(), r3);
    }

    so(HttpURLConnection r2, InputStream r3) {
        this.pvs = r2;
        this.icD = new sUS(r3, r2);
    }

    @Override // com.bytedance.sdk.component.icD.pvs.mnm
    public byte[] Jd() {
        byte[] r0 = new byte[Segment.SHARE_MINIMUM];     // Catch: Exception -> L9
        ByteArrayOutputStream r2 = new ByteArrayOutputStream();     // Catch: Exception -> L9
    L4:
        int r3 = this.icD.read(r0);     // Catch: Exception -> L9
        if (r3 == (-1)) goto L7;
        r2.write(r0, 0, r3);     // Catch: Exception -> L9
        goto L4
    L7:
        return r2.toByteArray();
    L10:
        return new byte[0];
    }

    @Override // com.bytedance.sdk.component.icD.pvs.mnm
    public com.bytedance.sdk.component.icD.pvs.Mxy NB() {
        if (this.pvs.getContentType() != null) goto L5;
        return null;
    L5:
        return com.bytedance.sdk.component.icD.pvs.Mxy.pvs(this.pvs.getContentType());
    }

    @Override // com.bytedance.sdk.component.icD.pvs.mnm, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.icD.close();     // Catch: Exception -> L4
        this.pvs.disconnect();     // Catch: Exception -> L4
        return;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.mnm
    public String icD() {
        BufferedReader r0 = new BufferedReader(new InputStreamReader(this.icD));     // Catch: Exception -> L8
        StringBuffer r1 = new StringBuffer();     // Catch: Exception -> L8
    L3:
        String r2 = r0.readLine();     // Catch: Exception -> L8
        if (r2 == null) goto L6;
        r1.append(r2 + "\n");     // Catch: Exception -> L8
        goto L3
    L6:
        String r3 = r1.toString();     // Catch: Exception -> L8
        close();     // Catch: Exception -> L8
        return r3;
    L8:
        return "";
    }

    @Override // com.bytedance.sdk.component.icD.pvs.mnm
    public long pvs() {
        return this.pvs.getContentLength();
    L5:
        return 0;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.mnm
    public InputStream vG() {
        return this.icD;
    }
}
