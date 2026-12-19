package com.bytedance.sdk.component.yiw.icD;

import android.text.TextUtils;
import com.bytedance.sdk.component.icD.pvs.IP;
import com.bytedance.sdk.component.icD.pvs.Mxy;
import com.bytedance.sdk.component.icD.pvs.bNS;
import com.bytedance.sdk.component.icD.pvs.mnm;
import com.bytedance.sdk.component.icD.pvs.qh;
import com.bytedance.sdk.component.icD.pvs.sUS;
import com.bytedance.sdk.component.utils.Ju;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Jd extends vG {
    IP pvs;

    public Jd(qh r1) {
        super(r1);
    }

    private byte[] NB(String r6) {
        GZIPOutputStream r1 = null;
        if (r6 != null) goto L5;
    L54:
        return null;
    L5:
        if (r6.length() == 0) goto L54;
        byte[] r2 = new byte[0];
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: Throwable -> L28 IOException -> L30
        GZIPOutputStream r4 = new GZIPOutputStream(r3);     // Catch: Throwable -> L24 IOException -> L26
        r4.write(r6.getBytes("utf-8"));     // Catch: Throwable -> L20 IOException -> L22
        r4.close();     // Catch: IOException -> L13
    L15:
        r2 = r3.toByteArray();
        r3.close();     // Catch: IOException -> L18
    L55:
    L41:
        return r2;
    L13:
        e = move-exception;
        Ju.pvs("PostExecutor", e.toString());
        goto L15
    L22:
        e = e;
        r1 = r4;
    L32:
        Ju.pvs("PostExecutor", e.toString());     // Catch: Throwable -> L24
        if (r1 != null) goto L67;
    L38:
        if (r3 == null) goto L41;
        r2 = r3.toByteArray();
        r3.close();     // Catch: IOException -> L18
        goto L55
    L67:
        r1.close();     // Catch: IOException -> L36
    L36:
        e = move-exception;
        Ju.pvs("PostExecutor", e.toString());
    L20:
        th = th;
        r1 = r4;
    L42:
        if (r1 != null) goto L65;
    L47:
        if (r3 == null) goto L72;
        r3.toByteArray();
        r3.close();     // Catch: IOException -> L51
        throw th;
    L51:
        e = move-exception;
        Ju.pvs("PostExecutor", e.toString());
        throw th;
    L72:
        throw th;
    L65:
        r1.close();     // Catch: IOException -> L45
    L45:
        e = move-exception;
        Ju.pvs("PostExecutor", e.toString());
    L26:
        e = e;
    L24:
        th = th;
        goto L42
    L18:
        e = move-exception;
        Ju.pvs("PostExecutor", e.toString());
    L30:
        e = e;
        r3 = null;
    L28:
        th = th;
        r3 = null;
        goto L42
    }

    private Mxy pvs(mnm r1) {
        return r1.NB();
    L4:
        return null;
    }

    static /* synthetic */ Mxy pvs(Jd r0, mnm r1) {
        return r0.pvs(r1);
    }

    private Charset pvs(Mxy r2) {
        if (r2 == null) goto L6;
        return r2.pvs(com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs);
    L6:
        return com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs;
    L8:
        return com.bytedance.sdk.component.icD.pvs.icD.Mxy.pvs;
    }

    static /* synthetic */ Charset pvs(Jd r0, Mxy r1) {
        return r0.pvs(r1);
    }

    static /* synthetic */ void pvs(Jd r0, com.bytedance.sdk.component.yiw.icD r1, bNS r2) {
        r0.pvs(r1, r2);
    }

    private void pvs(com.bytedance.sdk.component.yiw.icD r1, bNS r2) {
        if (r1 == null) goto L6;
        if (r2 == null) goto L7;
        r1.pvs(r2.Mxy());
        return;
    L7:
        return;
    }

    public void Jd(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L5;
        r2 = "{}";
    L5:
        this.pvs = IP.pvs(Mxy.pvs("application/json; charset=utf-8"), r2);
    }

    public com.bytedance.sdk.component.yiw.icD pvs() {
        com.bytedance.sdk.component.icD.pvs.Ju.pvs r1 = new com.bytedance.sdk.component.icD.pvs.Ju.pvs();     // Catch: Throwable -> L38
        if (TextUtils.isEmpty(this.so) == true) goto L6;
        r1.icD(this.so);     // Catch: Throwable -> L38
        if (this.pvs == null) goto L10;
        pvs(r1);     // Catch: Throwable -> L38
        r1.pvs(icD());     // Catch: Throwable -> L38
        com.bytedance.sdk.component.icD.pvs.Ju r2 = r1.pvs(this.pvs).icD();     // Catch: Throwable -> L38
        bNS r3 = this.vG.pvs(r2).pvs();     // Catch: Throwable -> L38
        if (r3 == null) goto L36;
        HashMap r6 = new HashMap();     // Catch: Throwable -> L38
        sUS r4 = r3.yiw();     // Catch: Throwable -> L38
        if (r4 == null) goto L28;
        int r5 = 0;
    L17:
        if (r5 >= r4.pvs()) goto L28;
        String r7 = r4.pvs(r5);     // Catch: Throwable -> L38
        String r8 = r4.icD(r5);     // Catch: Throwable -> L38
        r6.put(r7, r8);     // Catch: Throwable -> L38
        if (r7 == null) goto L26;
        if (r7.equalsIgnoreCase("content-type") == false) goto L26;
        if (r8 != null) goto L24;
        String r9 = "";
    L25:
        r6.put("content-type", r9);     // Catch: Throwable -> L38
        goto L26
    L24:
        r9 = r8.toLowerCase();     // Catch: Throwable -> L38
    L26:
        r5 = r5 + 1;     // Catch: Throwable -> L38
    L28:
        if (com.bytedance.sdk.component.yiw.Jd.pvs.pvs(r6) == false) goto L31;
        byte[] r0 = r3.sUS().Jd();     // Catch: Throwable -> L38
        com.bytedance.sdk.component.yiw.icD r12 = new com.bytedance.sdk.component.yiw.icD(r3.Jd(), r3.vG(), r3.NB(), r6, null, r3.icD(), r3.pvs());     // Catch: Throwable -> L38
        r12.pvs(r0);     // Catch: Throwable -> L38
    L34:
        pvs(r12, r3);     // Catch: Throwable -> L38
        return r12;
    L31:
        if (this.Mxy == false) goto L33;
        byte[] r10 = r3.sUS().Jd();     // Catch: Throwable -> L38
        String r11 = new String(r10, pvs(pvs(r3.sUS())));     // Catch: Throwable -> L38
        r12 = new com.bytedance.sdk.component.yiw.icD(r3.Jd(), r3.vG(), r3.NB(), r6, r11, r3.icD(), r3.pvs());     // Catch: Throwable -> L38
        r12.pvs(r10);     // Catch: Throwable -> L38
        goto L34
    L33:
        r12 = new com.bytedance.sdk.component.yiw.icD(r3.Jd(), r3.vG(), r3.NB(), r6, r3.sUS().icD(), r3.icD(), r3.pvs());     // Catch: Throwable -> L38
        goto L34
    L36:
        return null;
    L10:
        return new com.bytedance.sdk.component.yiw.icD(false, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1, 1);
    L6:
        return new com.bytedance.sdk.component.yiw.icD(false, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, "URL_NULL_MSG", null, "URL_NULL_BODY", 1, 1);
    L38:
        th = move-exception;
        return new com.bytedance.sdk.component.yiw.icD(false, 5001, th.getMessage(), null, "BODY_NULL_BODY", 1, 1);
    }

    public void pvs(final com.bytedance.sdk.component.yiw.pvs.pvs r3) {
        com.bytedance.sdk.component.icD.pvs.Ju.pvs r0 = new com.bytedance.sdk.component.icD.pvs.Ju.pvs();     // Catch: Throwable -> L19
        if (TextUtils.isEmpty(this.so) == false) goto L7;
        r3.pvs(this, new IOException("Url is Empty"));     // Catch: Throwable -> L19
        return;
    L7:
        if (TextUtils.isEmpty(this.NB) == true) goto L9;
        r0.pvs(this.NB);     // Catch: Throwable -> L19
    L9:
        int r1 = this.sUS;     // Catch: Throwable -> L19
        if (r1 <= 0) goto L12;
        r0.pvs(r1);     // Catch: Throwable -> L19
    L12:
        r0.icD(this.so);     // Catch: Throwable -> L19
        if (this.pvs != null) goto L17;
        if (r3 == null) goto L23;
        r3.pvs(this, new IOException("RequestBody is null, content type is not support!!"));     // Catch: Throwable -> L19
        return;
    L23:
        return;
    L17:
        pvs(r0);     // Catch: Throwable -> L19
        r0.pvs(icD());     // Catch: Throwable -> L19
        com.bytedance.sdk.component.icD.pvs.Ju r2 = r0.pvs(this.pvs).icD();     // Catch: Throwable -> L19
        this.vG.pvs(r2).pvs(new AnonymousClass1(this, r3));     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        r3.pvs(this, new IOException(th.getMessage()));
    }

    public void pvs(String r1, boolean r2) {
        if (r2 == false) goto L5;
        pvs("application/json; charset=utf-8", NB(r1));
        icD("Content-Encoding", "gzip");
        return;
    L5:
        Jd(r1);
    }

    public void pvs(String r1, byte[] r2) {
        this.pvs = IP.pvs(Mxy.pvs(r1), r2);
    }

    public void pvs(JSONObject r2) {
        if (r2 == null) goto L4;
        String r3 = r2.toString();
    L5:
        this.pvs = IP.pvs(Mxy.pvs("application/json; charset=utf-8"), r3);
        return;
    L4:
        r3 = "{}";
        goto L5
    }

    public IP vG() {
        return this.pvs;
    }
}
