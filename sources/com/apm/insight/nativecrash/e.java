package com.apm.insight.nativecrash;

import com.apm.insight.l.k;
import com.apm.insight.l.o;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private static final Pattern i = null;
    private static final Pattern j = null;
    private static final Pattern k = null;
    private static final Pattern l = null;
    private static final Pattern m = null;
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private Map<String, String> h;

    static {
        i = Pattern.compile("^pid:\\s(.*),\\stid:\\s(.*),\\sname:\\s(.*)\\s+>>>\\s(.*)\\s<<<$");
        j = Pattern.compile("^signal\\s(.*),\\scode\\s(.*),\\sfault\\saddr\\s(.*)$");
        k = Pattern.compile("^Abort message: (.*)$");
        l = Pattern.compile("^Crash message: (.*)$");
        m = Pattern.compile("^    \\/(\\w*)\\/.*\\/(.*\\.so)\\s\\(BuildId: ([a-f0-9]*)\\)$");
    }

    public e(File r2) {
        this.h = new HashMap();
        c(o.b(r2));
    }

    private void c(File r12) {
        if (r12.exists() == true) goto L5;
        return;
    L5:
        if (r12.length() == 0) goto L129;
        BufferedReader r2 = null;
        BufferedReader r3 = new BufferedReader(new FileReader(r12));     // Catch: Throwable -> L86
        int r4 = 0;
    L94:
        String r5 = r3.readLine();     // Catch: Throwable -> L84
        if (r5 == null) goto L83;
        if (r4 >= 64) goto L83;
        if (this.a != null) goto L25;
        if (r5.startsWith("pid: ") == false) goto L25;
        Matcher r6 = i.matcher(r5);     // Catch: Throwable -> L84
        if (r6.find() == false) goto L82;
        if (r6.groupCount() != 4) goto L82;
        this.a = r6.group(1);     // Catch: Throwable -> L84
        this.b = r6.group(2);     // Catch: Throwable -> L84
        this.d = r6.group(3);     // Catch: Throwable -> L84
        this.c = r6.group(4);     // Catch: Throwable -> L84
    L82:
        r4 = r4 + 1;
    L25:
        if (this.e != null) goto L37;
        if (r5.startsWith("signal ") == false) goto L37;
        Matcher r7 = j.matcher(r5);     // Catch: Throwable -> L84
        if (r7.find() == false) goto L82;
        if (r7.groupCount() != 3) goto L82;
        String r8 = r7.group(1).replace(" ", "");     // Catch: Throwable -> L84
        String r9 = r7.group(2).replace(" ", "");     // Catch: Throwable -> L84
        int r10 = r9.indexOf("frompid");     // Catch: Throwable -> L84
        if (r10 <= 0) goto L35;
        r9 = r9.substring(0, r10) + ")";     // Catch: Throwable -> L84
    L35:
        this.e = "Signal " + r8 + ", Code " + r9 + "\n";     // Catch: Throwable -> L84
    L37:
        if (this.f != null) goto L47;
        if (r5.startsWith("Abort ") == false) goto L47;
        Matcher r11 = k.matcher(r5);     // Catch: Throwable -> L84
        if (r11.find() == false) goto L82;
        if (r11.groupCount() != 1) goto L82;
        String r13 = "abort message: " + r11.group(1) + "\n";     // Catch: Throwable -> L84
    L45:
        this.f = r13;     // Catch: Throwable -> L84
    L47:
        if (this.f != null) goto L56;
        if (r5.startsWith("Crash ") == false) goto L56;
        Matcher r14 = l.matcher(r5);     // Catch: Throwable -> L84
        if (r14.find() == false) goto L82;
        if (r14.groupCount() != 1) goto L82;
        r13 = "crash message: " + r14.group(1) + "\n";     // Catch: Throwable -> L84
    L56:
        if (this.g != null) goto L67;
        if (r5.startsWith("backtrace:") == false) goto L67;
        StringBuilder r15 = new StringBuilder();     // Catch: Throwable -> L84
    L60:
        String r16 = r3.readLine();     // Catch: Throwable -> L84
        if (r16 == null) goto L65;
        if (r16.startsWith("    #") == false) goto L65;
        r15.append(r16.substring(4));     // Catch: Throwable -> L84
        r15.append('\n');     // Catch: Throwable -> L84
    L65:
        r4 = r4 + 1;     // Catch: Throwable -> L84
        this.g = r15.toString();     // Catch: Throwable -> L84
    L67:
        if (this.h.isEmpty() == false) goto L82;
        if (r5.startsWith("build id:") == false) goto L82;
    L70:
        String r17 = r3.readLine();     // Catch: Throwable -> L84
        if (r17 == null) goto L83;
        if (r17.contains("BuildId:") == false) goto L83;
        Matcher r18 = m.matcher(r17);     // Catch: Throwable -> L84
        if (r18.find() == false) goto L70;
        String r0 = r18.group(1);     // Catch: Throwable -> L84
        String r1 = r18.group(2);     // Catch: Throwable -> L84
        String r19 = r18.group(3);     // Catch: Throwable -> L84
        if (r0.equals(RemoteMessageConst.DATA) == false) goto L70;
        this.h.put(r1, r19);     // Catch: Throwable -> L84
    L83:
        k.a(r3);
        return;
    L84:
        th = th;
        r2 = r3;
    L96:
        com.apm.insight.c.a().a("NPTH_CATCH", th);     // Catch: Throwable -> L90
        k.a(r2);
        return;
    L90:
        th = move-exception;
        k.a(r2);
        throw th;
    L86:
        th = th;
        goto L96
    }

    public String a() {
        return this.g;
    }

    public void a(File r5) {
        File r0 = o.b(r5);
        if (r0.exists() == false) goto L5;
        r0.renameTo(new File(r0.getAbsoluteFile() + ".old"));
    L5:
        NativeImpl.a(r5);
        c(o.b(r5));
    }

    public Map<String, String> b() {
        return this.h;
    }

    public void b(File r1) {
        c(o.b(r1));
    }

    public String c() {
        StringBuilder r0 = new StringBuilder();
        String r1 = this.e;
        if (r1 == null) goto L5;
        r0.append(r1);
    L5:
        String r2 = this.f;
        if (r2 == null) goto L8;
        r0.append(r2);
    L8:
        String r3 = this.g;
        if (r3 == null) goto L12;
        r0.append(r3);
    L12:
        return r0.toString();
    }
}
