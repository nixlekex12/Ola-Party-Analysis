package com.bytedance.sdk.component.yiw.icD;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.bNS;
import com.bytedance.sdk.component.icD.pvs.mnm;
import com.bytedance.sdk.component.icD.pvs.qh;
import com.bytedance.sdk.component.icD.pvs.sUS;
import com.bytedance.sdk.component.icD.pvs.yiw;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class icD extends vG {
    public static final com.bytedance.sdk.component.icD.pvs.pvs icD = null;
    public static final com.bytedance.sdk.component.icD.pvs.pvs pvs = null;
    private com.bytedance.sdk.component.icD.pvs.pvs Wyp;
    private Map<String, String> kj;
    private boolean qh;

    static {
        pvs = new com.bytedance.sdk.component.icD.pvs.pvs.C0214pvs().pvs().icD();
        icD = new com.bytedance.sdk.component.icD.pvs.pvs.C0214pvs().icD();
    }

    public icD(qh r1) {
        super(r1);
        this.Wyp = pvs;
        this.kj = new HashMap();
    }

    public com.bytedance.sdk.component.yiw.icD pvs() {
        Ju.pvs r1 = new Ju.pvs();     // Catch: Throwable -> L47
        String r3 = "";
        if (this.qh == false) goto L7;
        r1.icD(this.so);     // Catch: Throwable -> L47
    L31:
        pvs(r1);     // Catch: Throwable -> L47
        r1.pvs(this.Wyp);     // Catch: Throwable -> L47
        r1.pvs(icD());     // Catch: Throwable -> L47
        Ju r0 = r1.pvs().icD();     // Catch: Throwable -> L47
        bNS r2 = this.vG.pvs(r0).pvs();     // Catch: Throwable -> L47
        if (r2 == null) goto L45;
        HashMap r8 = new HashMap();     // Catch: Throwable -> L47
        sUS r4 = r2.yiw();     // Catch: Throwable -> L47
        if (r4 == null) goto L39;
        int r5 = 0;
    L37:
        if (r5 >= r4.pvs()) goto L39;
        r8.put(r4.pvs(r5), r4.icD(r5));     // Catch: Throwable -> L47
        r5 = r5 + 1;     // Catch: Throwable -> L47
    L39:
        mnm r6 = r2.sUS();     // Catch: Throwable -> L47
        if (r6 == null) goto L43;
        r3 = r6.icD();     // Catch: Throwable -> L47
    L43:
        boolean r7 = r2.Jd();     // Catch: Throwable -> L47
        int r9 = r2.vG();     // Catch: Throwable -> L47
        String r10 = r2.NB();     // Catch: Throwable -> L47
        return new com.bytedance.sdk.component.yiw.icD(r7, r9, r10, r8, r3, r2.icD(), r2.pvs());
    L45:
        return null;
    L7:
        yiw.pvs r11 = new yiw.pvs();     // Catch: Throwable -> L47
        Uri r12 = Uri.parse(this.so);     // Catch: Throwable -> L47
        r11.pvs(r12.getScheme());     // Catch: Throwable -> L47
        r11.icD(r12.getHost());     // Catch: Throwable -> L47
        String r13 = r12.getEncodedPath();     // Catch: Throwable -> L47
        if (TextUtils.isEmpty(r13) == false) goto L10;
    L13:
        Set<String> r14 = r12.getQueryParameterNames();     // Catch: Throwable -> L47
        if (r14 != null) goto L16;
    L21:
        Iterator<Map.Entry<String, String>> r15 = this.kj.entrySet().iterator();     // Catch: Throwable -> L47
    L23:
        if (r15.hasNext() == false) goto L30;
        Map.Entry<String, String> r16 = r15.next();     // Catch: Throwable -> L47
        String r17 = r16.getKey();     // Catch: Throwable -> L47
        String r18 = r16.getValue();     // Catch: Throwable -> L47
        if (TextUtils.isEmpty(r17) == true) goto L23;
        String r19 = URLEncoder.encode(r17, "UTF-8");     // Catch: Throwable -> L47
        if (r18 != null) goto L29;
        r18 = "";
    L29:
        r11.pvs(r19, URLEncoder.encode(r18, "UTF-8"));     // Catch: Throwable -> L47
        goto L23
    L30:
        r1.pvs(r11.icD());     // Catch: Throwable -> L47
        goto L31
    L16:
        if (r14.size() <= 0) goto L21;
        Iterator<String> r20 = r14.iterator();     // Catch: Throwable -> L47
    L19:
        if (r20.hasNext() == false) goto L21;
        String r21 = r20.next();     // Catch: Throwable -> L47
        this.kj.put(r21, r12.getQueryParameter(r21));     // Catch: Throwable -> L47
        goto L19
    L10:
        if (r13.startsWith("/") == false) goto L12;
        r13 = r13.substring(1);     // Catch: Throwable -> L47
    L12:
        r11.vG(r13);     // Catch: Throwable -> L47
    L57:
        return null;
    }

    public void pvs(final com.bytedance.sdk.component.yiw.pvs.pvs r9) {
        Ju.pvs r1 = new Ju.pvs();     // Catch: Throwable -> L38
        if (this.qh == false) goto L6;
        r1.icD(this.so);     // Catch: Throwable -> L38
    L30:
        pvs(r1);     // Catch: Throwable -> L38
        r1.pvs(this.Wyp);     // Catch: Throwable -> L38
        r1.pvs(icD());     // Catch: Throwable -> L38
        if (TextUtils.isEmpty(this.NB) == true) goto L33;
        r1.pvs(this.NB);     // Catch: Throwable -> L38
    L33:
        int r0 = this.sUS;     // Catch: Throwable -> L38
        if (r0 <= 0) goto L36;
        r1.pvs(r0);     // Catch: Throwable -> L38
    L36:
        Ju r2 = r1.pvs().icD();     // Catch: Throwable -> L38
        this.vG.pvs(r2).pvs(new AnonymousClass1(this, r9));     // Catch: Throwable -> L38
        return;
    L6:
        yiw.pvs r3 = new yiw.pvs();     // Catch: Throwable -> L38
        Uri r4 = Uri.parse(this.so);     // Catch: Throwable -> L38
        r3.pvs(r4.getScheme());     // Catch: Throwable -> L38
        r3.icD(r4.getHost());     // Catch: Throwable -> L38
        String r5 = r4.getEncodedPath();     // Catch: Throwable -> L38
        if (TextUtils.isEmpty(r5) == false) goto L9;
    L12:
        Set<String> r6 = r4.getQueryParameterNames();     // Catch: Throwable -> L38
        if (r6 != null) goto L15;
    L20:
        Iterator<Map.Entry<String, String>> r7 = this.kj.entrySet().iterator();     // Catch: Throwable -> L38
    L22:
        if (r7.hasNext() == false) goto L29;
        Map.Entry<String, String> r8 = r7.next();     // Catch: Throwable -> L38
        String r10 = r8.getKey();     // Catch: Throwable -> L38
        String r11 = r8.getValue();     // Catch: Throwable -> L38
        if (TextUtils.isEmpty(r10) == true) goto L22;
        String r12 = URLEncoder.encode(r10, "UTF-8");     // Catch: Throwable -> L38
        if (r11 != null) goto L28;
        r11 = "";
    L28:
        r3.pvs(r12, URLEncoder.encode(r11, "UTF-8"));     // Catch: Throwable -> L38
        goto L22
    L29:
        r1.pvs(r3.icD());     // Catch: Throwable -> L38
        goto L30
    L15:
        if (r6.size() <= 0) goto L20;
        Iterator<String> r13 = r6.iterator();     // Catch: Throwable -> L38
    L18:
        if (r13.hasNext() == false) goto L20;
        String r14 = r13.next();     // Catch: Throwable -> L38
        this.kj.put(r14, r4.getQueryParameter(r14));     // Catch: Throwable -> L38
        goto L18
    L9:
        if (r5.startsWith("/") == false) goto L11;
        r5 = r5.substring(1);     // Catch: Throwable -> L38
    L11:
        r3.vG(r5);     // Catch: Throwable -> L38
    L38:
        th = move-exception;
        if (r9 == null) goto L50;
        r9.pvs(this, new IOException(th.getMessage()));
        return;
    }

    public void pvs(String r2, String r3) {
        if (r2 != null) goto L4;
        return;
    L4:
        this.kj.put(r2, r3);
    }

    public void pvs(boolean r1) {
        this.qh = r1;
    }
}
