package com.bytedance.sdk.component.icD.pvs.pvs.pvs;

import android.text.TextUtils;
import com.bytedance.sdk.component.icD.pvs.IP;
import com.bytedance.sdk.component.icD.pvs.Ju;
import com.bytedance.sdk.component.icD.pvs.bNS;
import com.bytedance.sdk.component.icD.pvs.qh;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class icD implements com.bytedance.sdk.component.icD.pvs.icD {
    com.bytedance.sdk.component.icD.pvs.Jd icD;
    Ju pvs;
    private AtomicBoolean vG;

    icD(Ju r3, com.bytedance.sdk.component.icD.pvs.Jd r4) {
        this.vG = new AtomicBoolean(false);
        this.pvs = r3;
        this.icD = r4;
    }

    private boolean icD(IP r4) {
        if (r4 == null) goto L18;
        Ju r1 = this.pvs;
        if (r1 == null) goto L18;
        if ("POST".equalsIgnoreCase(r1.vG()) == true) goto L11;
        return false;
    L11:
        if (r4.sUS == IP.pvs.pvs) goto L14;
        return false;
    L14:
        if (TextUtils.isEmpty(r4.Jd) == false) goto L16;
        return false;
    L16:
        return true;
    L18:
        return false;
    }

    private static void pvs(HttpURLConnection r6) {
        Field r0 = r6.getClass().getDeclaredField("delegate");     // Catch: Exception -> L4
        r0.setAccessible(true);     // Catch: Exception -> L4
        Object r7 = r0.get(r6);     // Catch: Exception -> L4
        Field r1 = r7.getClass().getDeclaredField("client");     // Catch: Exception -> L4
        r1.setAccessible(true);     // Catch: Exception -> L4
        Object r8 = r1.get(r7);     // Catch: Exception -> L4
        r8.getClass().getDeclaredMethod("setRetryOnConnectionFailure", new Class[]{Boolean.TYPE}).invoke(r8, new Object[]{Boolean.FALSE});     // Catch: Exception -> L4
        return;
    }

    private boolean pvs(IP r4) {
        if (r4 == null) goto L20;
        Ju r1 = this.pvs;
        if (r1 == null) goto L20;
        if ("POST".equalsIgnoreCase(r1.vG()) == true) goto L11;
        return false;
    L11:
        if (r4.sUS == IP.pvs.icD) goto L13;
        return false;
    L13:
        byte[] r5 = r4.NB;
        if (r5 == null) goto L20;
        if (r5.length <= 0) goto L20;
        return true;
    L20:
        return false;
    }

    private boolean vG() {
        if (this.pvs.Jd() != null) goto L7;
        return false;
    L7:
        return this.pvs.Jd().containsKey("Content-Type");
    }

    public /* synthetic */ Object clone() throws CloneNotSupportedException {
        return icD();
    }

    public com.bytedance.sdk.component.icD.pvs.icD icD() {
        return new icD(this.pvs, this.icD);
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD
    public bNS pvs() throws IOException {
        Ju r0 = this.pvs;
        if (r0 == null) goto L10;
        com.bytedance.sdk.component.vG.pvs.pvs r1 = r0.icD;
        if (r1 == null) goto L10;
        if (r1.IP() != 0) goto L9;
        this.pvs.icD.bNS();
    L9:
        this.pvs.icD.pvs();
    L10:
        this.icD.vG().remove(this);
        this.icD.Jd().add(this);
        com.bytedance.sdk.component.icD.pvs.Jd r2 = this.icD;
        if ((r2 instanceof NB) == true) goto L13;
    L31:
        qh r3 = this.pvs.pvs;     // Catch: Throwable -> L28
        if (r3 == null) goto L27;
        List<com.bytedance.sdk.component.icD.pvs.so> r4 = r3.pvs;     // Catch: Throwable -> L28
        if (r4 == null) goto L27;
        if (r4.size() <= 0) goto L27;
        ArrayList r5 = new ArrayList(this.pvs.pvs.pvs);     // Catch: Throwable -> L28
        r5.add(new AnonymousClass1(this));     // Catch: Throwable -> L28
        return ((com.bytedance.sdk.component.icD.pvs.so) r5.get(0)).pvs(new vG(r5, this.pvs));
    L27:
        return pvs(this.pvs);
    L28:
        th = move-exception;
        throw new IOException(th.getMessage());
    L13:
        if ((r2.vG().size() + this.icD.Jd().size()) <= this.icD.pvs()) goto L15;
    L16:
        this.icD.Jd().remove(this);
        return new yiw(yiw.pvs, "Maximum number of requests exceeded", this.pvs);
    L15:
        if (this.vG.get() == false) goto L31;
        goto L16
    }

    public bNS pvs(Ju r9) throws IOException {
        int r0 = yiw.pvs;
        HttpURLConnection r2 = (HttpURLConnection) new URL(r9.icD().pvs().toString()).openConnection();     // Catch: Throwable -> L63 Exception -> L65
    L61:
        Exception e = e;
    L76:
        String r1 = r2.getErrorStream().toString();     // Catch: Throwable -> L69
    L70:
        this.icD.Jd().remove(this);
    L72:
        return new yiw(r0, r1, r9);
    L69:
        r1 = e.getMessage();     // Catch: Throwable -> L63
        goto L70
    L5:
        if (r9.Jd() != null) goto L7;
    L20:
        qh r3 = r9.pvs;     // Catch: Exception -> L61 Throwable -> L63
        if (r3 == null) goto L29;
        TimeUnit r4 = r3.vG;     // Catch: Exception -> L61 Throwable -> L63
        if (r4 == null) goto L25;
        r2.setConnectTimeout((int) r4.toMillis(r3.icD));     // Catch: Exception -> L61 Throwable -> L63
    L25:
        qh r5 = r9.pvs;     // Catch: Exception -> L61 Throwable -> L63
        if (r5.vG == null) goto L29;
        r2.setReadTimeout((int) r5.NB.toMillis(r5.Jd));     // Catch: Exception -> L61 Throwable -> L63
    L29:
        if (r9.so() != null) goto L32;
        r2.setRequestMethod("GET");     // Catch: Exception -> L61 Throwable -> L63
    L45:
        com.bytedance.sdk.component.vG.pvs.pvs r6 = r9.icD;     // Catch: Exception -> L61 Throwable -> L63
        if (r6 == null) goto L48;
        r6.icD();     // Catch: Exception -> L61 Throwable -> L63
    L48:
        r2.connect();     // Catch: Exception -> L61 Throwable -> L63
        com.bytedance.sdk.component.vG.pvs.pvs r7 = r9.icD;     // Catch: Exception -> L61 Throwable -> L63
        if (r7 == null) goto L51;
        r7.vG();     // Catch: Exception -> L61 Throwable -> L63
    L51:
        r0 = r2.getResponseCode();     // Catch: Exception -> L61 Throwable -> L63
        com.bytedance.sdk.component.vG.pvs.pvs r8 = r9.icD;     // Catch: Exception -> L61 Throwable -> L63
        if (r8 == null) goto L55;
        r8.NB();     // Catch: Exception -> L61 Throwable -> L63
    L55:
        if (this.vG.get() == false) goto L58;
        r2.disconnect();     // Catch: Exception -> L61 Throwable -> L63
        this.icD.Jd().remove(this);
        r1 = "internal error";
        goto L72
    L58:
        yiw r10 = new yiw(r2, r9);     // Catch: Exception -> L61 Throwable -> L63
        this.icD.Jd().remove(this);
        return r10;
    L32:
        if (vG() == false) goto L34;
    L36:
        r2.setRequestMethod(r9.vG());     // Catch: Exception -> L61 Throwable -> L63
        if ("POST".equalsIgnoreCase(r9.vG()) == false) goto L45;
        OutputStream r11 = r2.getOutputStream();     // Catch: Exception -> L61 Throwable -> L63
        if (pvs(r9.so()) == false) goto L42;
        r11.write(r9.so().NB);     // Catch: Exception -> L61 Throwable -> L63
    L44:
        r11.flush();     // Catch: Exception -> L61 Throwable -> L63
        r11.close();     // Catch: Exception -> L61 Throwable -> L63
        goto L45
    L42:
        if (icD(r9.so()) == false) goto L44;
        r11.write(r9.so().Jd.getBytes());     // Catch: Exception -> L61 Throwable -> L63
        goto L44
    L34:
        if (r9.so().vG == null) goto L36;
        r2.addRequestProperty("Content-Type", r9.so().vG.pvs());     // Catch: Exception -> L61 Throwable -> L63
        goto L36
    L7:
        if (r9.Jd().size() <= 0) goto L20;
        Iterator<Map.Entry<String, List<String>>> r12 = r9.Jd().entrySet().iterator();     // Catch: Exception -> L61 Throwable -> L63
    L10:
        if (r12.hasNext() == false) goto L20;
        Map.Entry<String, List<String>> r13 = r12.next();     // Catch: Exception -> L61 Throwable -> L63
        String r14 = r13.getKey();     // Catch: Exception -> L61 Throwable -> L63
        Iterator<String> r15 = r13.getValue().iterator();     // Catch: Exception -> L61 Throwable -> L63
    L13:
        if (r15.hasNext() == false) goto L10;
        String r16 = r15.next();     // Catch: Exception -> L61 Throwable -> L63
        if ("_disable_retry".equals(r14) == false) goto L19;
        if ("1".equals(r16) == false) goto L19;
        pvs(r2);     // Catch: Exception -> L61 Throwable -> L63
    L19:
        r2.addRequestProperty(r14, r16);     // Catch: Exception -> L61 Throwable -> L63
    L65:
        e = move-exception;
        r2 = null;
        e = e;
    L63:
        th = move-exception;
        this.icD.Jd().remove(this);
        throw th;
    }

    @Override // com.bytedance.sdk.component.icD.pvs.icD
    public void pvs(final com.bytedance.sdk.component.icD.pvs.vG r5) {
        Ju r0 = this.pvs;
        if (r0 == null) goto L7;
        com.bytedance.sdk.component.vG.pvs.pvs r1 = r0.icD;
        if (r1 == null) goto L7;
        r1.bNS();
    L7:
        ExecutorService r2 = this.icD.icD();
        final int r3 = this.pvs.yiw();
        final String r4 = this.pvs.sUS();
        r2.submit(new AnonymousClass2(this, r3, r4, r5));
    }
}
