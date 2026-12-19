package com.hiyo.netquality.diagno.model.resource.traceroute;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: com.hiyo.netquality.diagno.model.resource.traceroute.a$a, reason: collision with other inner class name */
    private static class C0510a {
        private String a;

        public C0510a(String r2) {
            this.a = r2;
            Matcher r3 = Pattern.compile("(?<=\\().*?(?=\\))").matcher(r2);
            if (r3.find() == false) goto L6;
            this.a = r3.group();
            return;
        }

        public String a() {
            return this.a;
        }
    }

    public interface b {
        void a(boolean r1);

        void b(TraceRouteBean.a r1);
    }

    private static class c {
        private final String a;
        private int b;

        public c(String r1, int r2) {
            this.a = r1;
            this.b = r2;
        }

        public int a() {
            return this.b;
        }

        public String b() {
            return this.a;
        }

        public void c(int r1) {
            this.b = r1;
        }
    }

    private static String a(C0510a r5) {
        String r0 = "";
        BufferedReader r1 = null;
        Process r6 = Runtime.getRuntime().exec("/system/bin/ping -c 1 -w 1 " + r5.a());     // Catch: Throwable -> L18 InterruptedException -> L25 IOException -> L30
        BufferedReader r2 = new BufferedReader(new InputStreamReader(r6.getInputStream()));     // Catch: Throwable -> L16 InterruptedException -> L38 IOException -> L39
    L44:
        String r3 = r2.readLine();     // Catch: Throwable -> L12 InterruptedException -> L14 IOException -> L15
        if (r3 == null) goto L8;
        r0 = r0 + r3;     // Catch: Throwable -> L12 InterruptedException -> L14 IOException -> L15
        goto L44
    L8:
        r2.close();     // Catch: Throwable -> L12 InterruptedException -> L14 IOException -> L15
        r6.waitFor();     // Catch: Throwable -> L12 InterruptedException -> L14 IOException -> L15
        r2.close();     // Catch: Exception -> L36
    L10:
        r6.destroy();     // Catch: Exception -> L36
        goto L35
    L15:
        r1 = r2;
    L14:
        r1 = r2;
    L12:
        th = th;
        r1 = r2;
    L20:
        if (r1 != null) goto L42;
    L22:
        if (r6 == null) goto L24;
        r6.destroy();     // Catch: Exception -> L37
    L24:
        throw th;
    L42:
        r1.close();     // Catch: Exception -> L37
        goto L22
    L16:
        th = th;
    L31:
        if (r1 == null) goto L33;
        r1.close();     // Catch: Exception -> L36
    L33:
        if (r6 == null) goto L35;
    L26:
        if (r1 == null) goto L28;
        r1.close();     // Catch: Exception -> L36
    L28:
        if (r6 == null) goto L35;
    L30:
        r6 = null;
    L25:
        r6 = null;
    L18:
        th = th;
        r6 = null;
    L35:
        return r0;
    }

    private static void b(c r17, b r18) {
        Pattern r6 = Pattern.compile("(?<=from ).*(?=: icmp_seq=1 ttl=)");
        Pattern r7 = Pattern.compile("(?<=time=).*?ms");
        Process r8 = null;
        BufferedReader r10 = null;
        boolean r11 = false;
        boolean r12 = false;
    L71:
        if (r11 == true) goto L58;
    L48:
        th = th;
    L49:
        if (r10 != null) goto L73;
    L51:
        if (r8 == null) goto L53;
        r8.destroy();     // Catch: Exception -> L64
    L53:
        throw th;
    L73:
        r10.close();     // Catch: Exception -> L64
        goto L51
    L5:
        if (r17.a() >= 30) goto L58;
        StringBuilder r14 = new StringBuilder();     // Catch: Throwable -> L48 Exception -> L66
        r8 = Runtime.getRuntime().exec("/system/bin/ping -c 1 -w 1 -t " + r17.a() + " " + r17.b());     // Catch: Throwable -> L48 Exception -> L66
        BufferedReader r13 = new BufferedReader(new InputStreamReader(r8.getInputStream()));     // Catch: Throwable -> L48 Exception -> L66
    L69:
        String r9 = r13.readLine();     // Catch: Throwable -> L45 Exception -> L47
        if (r9 == null) goto L10;
        r14.append(r9);     // Catch: Throwable -> L45 Exception -> L47
        goto L69
    L10:
        r13.close();     // Catch: Throwable -> L45 Exception -> L47
        r8.waitFor();     // Catch: Throwable -> L45 Exception -> L47
        TraceRouteBean.a r15 = new TraceRouteBean.a();     // Catch: Throwable -> L45 Exception -> L47
        if (r14.toString().contains("From") == true) goto L13;
    L30:
        Matcher r16 = r6.matcher(r14.toString());     // Catch: Throwable -> L45 Exception -> L47
        if (r16.find() == false) goto L40;
        String r19 = r16.group();     // Catch: Throwable -> L45 Exception -> L47
        Matcher r110 = r7.matcher(r14.toString());     // Catch: Throwable -> L45 Exception -> L47
        if (r110.find() == false) goto L38;
        String r111 = r110.group();     // Catch: Throwable -> L45 Exception -> L47
        r15.a(r17.a());     // Catch: Throwable -> L45 Exception -> L47
        r15.b(r19);     // Catch: Throwable -> L45 Exception -> L47
        r15.c(r111);     // Catch: Throwable -> L45 Exception -> L47
        r18.b(r15);     // Catch: Exception -> L37 Throwable -> L45
        r12 = true;
    L38:
        r11 = true;
    L44:
        r10 = r13;
        goto L71
    L40:
        if (r14.length() != 0) goto L42;
        r11 = true;
    L43:
        r18.b(r15);     // Catch: Throwable -> L45 Exception -> L47
        goto L44
    L42:
        r15.a(r17.a());     // Catch: Throwable -> L45 Exception -> L47
        r17.c(r17.a() + 1);     // Catch: Throwable -> L45 Exception -> L47
        r12 = true;
        goto L43
    L13:
        if (r14.toString().contains("icmp_seq=1") == false) goto L30;
        String r112 = r14.substring(r14.indexOf("From"));     // Catch: Throwable -> L45 Exception -> L47
        String r113 = r112.substring(0, r112.indexOf("icmp_seq=1"));     // Catch: Throwable -> L45 Exception -> L47
        if (r113.contains("(") == true) goto L17;
    L20:
        int r114 = r113.indexOf("From") + 5;     // Catch: Throwable -> L45 Exception -> L47
        int r115 = r113.indexOf(":");     // Catch: Throwable -> L45 Exception -> L47
    L19:
        String r116 = r113.substring(r114, r115);     // Catch: Throwable -> L45 Exception -> L47
        String r117 = a(new C0510a(r116));     // Catch: Throwable -> L45 Exception -> L47
        if (r117.length() == 0) goto L38;
        Matcher r118 = r7.matcher(r117);     // Catch: Throwable -> L45 Exception -> L47
        if (r118.find() == false) goto L27;
        String r119 = r118.group();     // Catch: Throwable -> L45 Exception -> L47
        r15.a(r17.a());     // Catch: Throwable -> L45 Exception -> L47
        r15.b(r116);     // Catch: Throwable -> L45 Exception -> L47
        r15.c(r119);     // Catch: Throwable -> L45 Exception -> L47
    L67:
        r18.b(r15);     // Catch: Exception -> L37 Throwable -> L45
        r17.c(r17.a() + 1);     // Catch: Exception -> L37 Throwable -> L45
        r12 = true;
    L37:
        r10 = r13;
        r12 = true;
        goto L54
    L27:
        r15.a(r17.a());     // Catch: Throwable -> L45 Exception -> L47
        r15.b(r116);     // Catch: Throwable -> L45 Exception -> L47
        goto L67
    L17:
        if (r113.contains(")") == false) goto L20;
        r114 = r113.indexOf("(") + 1;     // Catch: Throwable -> L45 Exception -> L47
        r115 = r113.indexOf(")");     // Catch: Throwable -> L45 Exception -> L47
        goto L19
    L45:
        th = th;
        r10 = r13;
    L47:
        r10 = r13;
        goto L54
    L54:
        if (r10 == null) goto L56;
        r10.close();     // Catch: Exception -> L65
    L56:
        if (r8 == null) goto L62;
    L57:
        r8.destroy();     // Catch: Exception -> L65
    L58:
        if (r10 == null) goto L60;
        r10.close();     // Catch: Exception -> L65
    L60:
        if (r8 != null) goto L57;
    L62:
        r18.a(r12);
    }

    public static void c(String r2, b r3) {
        b(new c(r2, 1), r3);
    }
}
