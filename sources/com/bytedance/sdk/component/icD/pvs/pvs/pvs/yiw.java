package com.bytedance.sdk.component.icD.pvs.pvs.pvs;

import android.text.TextUtils;
import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.Wyp;
import com.bytedance.sdk.component.icD.pvs.bNS;
import com.bytedance.sdk.component.icD.pvs.kj;
import com.bytedance.sdk.component.icD.pvs.mnm;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class yiw extends bNS {
    public static int pvs = -1;
    int Jd;
    String NB;
    HttpURLConnection icD;
    Ju vG;

    static {
    }

    public yiw(int r1, String r2, Ju r3) {
        this.NB = r2;
        this.vG = r3;
        this.Jd = r1;
    }

    public yiw(HttpURLConnection r2, Ju r3) {
        this.Jd = pvs;
        this.icD = r2;
        this.vG = r3;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.bNS
    public boolean Jd() {
        if (vG() >= 200) goto L5;
        return false;
    L5:
        if (vG() >= 300) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.bNS
    public Wyp Mxy() {
        if (Wyp() != null) goto L5;
        return null;
    L5:
        if (Wyp().icD != null) goto L8;
        return null;
    L8:
        return new Wyp(Wyp().icD);
    }

    @Override // com.bytedance.sdk.component.icD.pvs.bNS
    public String NB() throws IOException {
        if (TextUtils.isEmpty(this.NB) == true) goto L7;
        return this.NB;
    L7:
        return this.icD.getResponseMessage();
    }

    public Ju Wyp() {
        return this.vG;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.bNS, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        sUS().close();     // Catch: Exception -> L4
        return;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.bNS
    public long icD() {
        return 0;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.bNS
    public long pvs() {
        return 0;
    }

    public String pvs(String r2) {
        HttpURLConnection r0 = this.icD;
        if (r0 != null) goto L7;
        return "";
    L7:
        return r0.getHeaderField(r2);
    }

    @Override // com.bytedance.sdk.component.icD.pvs.bNS
    public String pvs(String r2, String r3) {
        if (TextUtils.isEmpty(pvs(r2)) == false) goto L5;
        return r3;
    L5:
        return pvs(r2);
    }

    @Override // com.bytedance.sdk.component.icD.pvs.bNS
    public mnm sUS() {
        Ju r0 = this.vG;
        if (r0 == null) goto L7;
        com.bytedance.sdk.component.vG.pvs.pvs r1 = r0.icD;
        if (r1 == null) goto L7;
        r1.qh();
    L7:
        so r2 = null;
        so r3 = new so(this.icD);     // Catch: Exception -> L10
    L9:
        r2 = r3;
    L14:
        Ju r4 = this.vG;
        if (r4 == null) goto L19;
        com.bytedance.sdk.component.vG.pvs.pvs r5 = r4.icD;
        if (r5 == null) goto L19;
        r5.Ju();
    L19:
        return r2;
    L10:
        HttpURLConnection r6 = this.icD;     // Catch: Throwable -> L12
        r3 = new so(r6, r6.getErrorStream());     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        com.bytedance.sdk.component.utils.Ju.icD(th.getMessage());
        goto L14
    }

    @Override // com.bytedance.sdk.component.icD.pvs.bNS
    public kj so() {
        return kj.icD;
    }

    public String toString() {
        return "";
    }

    @Override // com.bytedance.sdk.component.icD.pvs.bNS
    public int vG() {
        return this.icD.getResponseCode();
    L5:
        return this.Jd;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.bNS
    public com.bytedance.sdk.component.icD.pvs.sUS yiw() {
        if (this.icD == null) goto L5;
        ArrayList r0 = new ArrayList();
        Iterator<Map.Entry<String, List<String>>> r1 = this.icD.getHeaderFields().entrySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L18;
        Map.Entry<String, List<String>> r2 = r1.next();
        Iterator<String> r3 = r2.getValue().iterator();
    L11:
        if (r3.hasNext() == false) goto L8;
        String r4 = r3.next();
        if ("Content-Range".equalsIgnoreCase(r2.getKey()) == false) goto L16;
        if (vG() == 206) goto L11;
    L16:
        r0.add(r2.getKey());
        r0.add(r4);
        goto L11
    L18:
        return new com.bytedance.sdk.component.icD.pvs.sUS((String[]) r0.toArray(new String[r0.size()]));
    L5:
        return new com.bytedance.sdk.component.icD.pvs.sUS(new String[0]);
    }
}
