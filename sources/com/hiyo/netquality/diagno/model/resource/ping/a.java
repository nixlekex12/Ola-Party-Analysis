package com.hiyo.netquality.diagno.model.resource.ping;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.hiyo.netquality.diagno.tester.BaseTestResult;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes2.dex */
public class a implements com.hiyo.netquality.diagno.tester.a<PingBean> {
    private final int a;
    private final int b;
    private final PingBean c;

    public a() {
        this(20, 10);
    }

    public a(int r1, int r2) {
        this.a = r1;
        this.b = r2;
        this.c = new PingBean();
    }

    @SuppressLint({"DefaultLocale"})
    private String a(int r3, int r4, String r5) {
        return String.format("/system/bin/ping -c %d -w %d  %s", new Object[]{Integer.valueOf(r3), Integer.valueOf(r4), r5});
    }

    private PingBean c(String r3) {
        this.c.setDomain(r3);
        String r4 = h(a(this.b, this.a, r3));
        if (r4 == null) goto L8;
        this.c.setResult(true);     // Catch: Exception -> L6
        this.c.setIp(e(r4));     // Catch: Exception -> L6
        f(r4, this.c);     // Catch: Exception -> L6
        d(r4, this.c);     // Catch: Exception -> L6
        g(r4, this.c);     // Catch: Exception -> L6
    L6:
        this.c.setResult(false);
    L8:
        return this.c;
    }

    private void d(String r4, PingBean r5) {
    L7:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if (r4.contains("rtt") == false) goto L12;
        String r6 = r4.substring(r4.indexOf("rtt"));     // Catch: Exception -> L7
        String[] r7 = r6.substring(r6.indexOf(ContainerUtils.KEY_VALUE_DELIMITER) + 2).split("/");     // Catch: Exception -> L7
        r5.setRttMin(Float.parseFloat(r7[0]));     // Catch: Exception -> L7
        r5.setRttAvg(Float.parseFloat(r7[1]));     // Catch: Exception -> L7
        r5.setRttMax(Float.parseFloat(r7[2]));     // Catch: Exception -> L7
        String r8 = r7[3];     // Catch: Exception -> L7
        r5.setRttMDev(Float.parseFloat(r8.substring(0, r8.indexOf(" ms"))));     // Catch: Exception -> L7
        return;
    }

    private String e(String r4) {
    L7:
        e = move-exception;
        e.printStackTrace();
        return null;
    L4:
        if (r4.contains("ping") == false) goto L12;
        int r1 = r4.indexOf("(");     // Catch: Exception -> L7
        int r2 = r1 + 1;     // Catch: Exception -> L7
        return r4.substring(r2, r4.indexOf(")"));
    L12:
        return null;
    }

    private void f(String r9, PingBean r10) {
    L23:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if (r9.contains("statistics") == false) goto L31;
        String r11 = r9.substring(r9.indexOf("\n", r9.indexOf("statistics")) + 1);     // Catch: Exception -> L23
        String[] r12 = r11.substring(0, r11.indexOf("\n")).split(", ");     // Catch: Exception -> L23
        int r2 = r12.length;     // Catch: Exception -> L23
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L32;
        String r5 = r12[r4];     // Catch: Exception -> L23
        if (r5.contains(" packets transmitted") == false) goto L11;
        r10.setTransmitted(Integer.parseInt(r5.substring(0, r5.indexOf(" packets transmitted"))));     // Catch: Exception -> L23
    L11:
        if (r5.contains(" received") == false) goto L14;
        r10.setReceive(Integer.parseInt(r5.substring(0, r5.indexOf(" received"))));     // Catch: Exception -> L23
    L14:
        if (r5.contains(" errors") == false) goto L17;
        r10.setResult(false);     // Catch: Exception -> L23
    L17:
        if (r5.contains(" packet loss") == false) goto L20;
        r10.setLossRate(Float.parseFloat(r5.substring(0, r5.indexOf("%"))));     // Catch: Exception -> L23
    L20:
        if (r5.contains(CrashHianalyticsData.TIME) == false) goto L22;
        r10.setAllTime(Integer.parseInt(r5.substring(r5.lastIndexOf("e") + 2, r5.indexOf("ms"))));     // Catch: Exception -> L23
    L22:
        r4 = r4 + 1;
        goto L6
    L32:
        return;
    }

    private void g(String r4, PingBean r5) {
    L7:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        if (r4.contains(RemoteMessageConst.TTL) == false) goto L12;
        String r6 = r4.substring(r4.indexOf(RemoteMessageConst.TTL), r4.indexOf("\n", r4.indexOf(RemoteMessageConst.TTL)));     // Catch: Exception -> L7
        r5.setTtl(Integer.parseInt(r6.substring(4, r6.indexOf(" "))));     // Catch: Exception -> L7
        return;
    }

    private String h(String r7) {
        Process r8 = Runtime.getRuntime().exec(r7);     // Catch: Throwable -> L14 IOException -> L19
    L25:
        InputStream r1 = r8.getInputStream();     // Catch: Throwable -> L11 IOException -> L13
        BufferedReader r2 = new BufferedReader(new InputStreamReader(r1));     // Catch: Throwable -> L11 IOException -> L13
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L11 IOException -> L13
    L5:
        String r4 = r2.readLine();     // Catch: Throwable -> L11 IOException -> L13
        if (r4 == null) goto L8;
        r3.append(r4);     // Catch: Throwable -> L11 IOException -> L13
        r3.append("\n");     // Catch: Throwable -> L11 IOException -> L13
        goto L5
    L8:
        r2.close();     // Catch: Throwable -> L11 IOException -> L13
        r1.close();     // Catch: Throwable -> L11 IOException -> L13
        String r0 = r3.toString();     // Catch: Throwable -> L11 IOException -> L13
        r8.destroy();
        return r0;
    L11:
        Throwable th = th;
    L16:
        if (r8 == null) goto L18;
        r8.destroy();
    L18:
        throw th;
    L20:
        if (r8 == null) goto L22;
        r8.destroy();
    L22:
        return null;
    L19:
        r8 = null;
    L14:
        th = move-exception;
        th = th;
        r8 = null;
        goto L16
    }

    @NonNull
    public PingBean b(@NonNull String r1) {
        return c(r1);
    }

    @Override // com.hiyo.netquality.diagno.tester.a
    @NonNull
    public /* bridge */ /* synthetic */ BaseTestResult executeTest(@NonNull String r1) {
        return b(r1);
    }
}
