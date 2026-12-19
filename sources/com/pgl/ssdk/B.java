package com.pgl.ssdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.RouteInfo;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.nio.charset.Charset;
import java.util.Iterator;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class B {
    public static synchronized String a(Context r11) {
        monitor-enter(B.class);
        String r1 = r11.getFilesDir().getAbsolutePath() + "/dic";     // Catch: Throwable -> L28
        if (new File(r1).exists() == false) goto L12;
        a("chmod 777 ".concat(String.valueOf(r1)));     // Catch: Throwable -> L28
        String r2 = a(r1);     // Catch: Throwable -> L28
        a("chmod 600 ".concat(String.valueOf(r1)));     // Catch: Throwable -> L28
        if (r2 == null) goto L12;
        if (r2.length() <= 0) goto L12;
        monitor-exit(B.class);
        return r2;
    L12:
        InputStream r12 = r11.getResources().getAssets().open("dic");     // Catch: Throwable -> L28
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: Throwable -> L28
        byte[] r4 = new byte[4096];     // Catch: Throwable -> L28
    L13:
        int r6 = r12.read(r4, 0, 4096);     // Catch: Throwable -> L28
        if (r6 == (-1)) goto L21;
        byte[] r7 = "dic".getBytes(Charset.forName("UTF-8"));     // Catch: Throwable -> L28
        int r8 = 0;
    L18:
        if (r8 >= r6) goto L20;
        r4[r8] = (byte) (r4[r8] ^ r7[r8 % r7.length]);     // Catch: Throwable -> L28
        r8 = r8 + 1;     // Catch: Throwable -> L28
        goto L18
    L20:
        r3.write(r4, 0, r6);     // Catch: Throwable -> L28
        goto L13
    L21:
        FileOutputStream r13 = new FileOutputStream(r1);     // Catch: Throwable -> L28
        r13.write(r3.toByteArray());     // Catch: Throwable -> L28
        r13.close();     // Catch: Throwable -> L28
        a("chmod 777 ".concat(String.valueOf(r1)));     // Catch: Throwable -> L28
        String r14 = a(r1);     // Catch: Throwable -> L28
        if (r14 != null) goto L24;
    L25:
        RandomAccessFile r15 = new RandomAccessFile(r1, "rw");     // Catch: Throwable -> L28
        r15.seek(16);     // Catch: Throwable -> L28
        r15.write(new byte[]{2});     // Catch: Throwable -> L28
        r15.close();     // Catch: Throwable -> L28
        r14 = a(r1);     // Catch: Throwable -> L28
    L26:
        a("chmod 600 ".concat(String.valueOf(r1)));     // Catch: Throwable -> L28
    L29:
        if (r14 != null) goto L40;
    L32:
        r14 = "0[<!>]ERROR[<!>]";
    L33:
        monitor-exit(B.class);
        return r14;
    L40:
        if (r14.length() != 0) goto L33;
    L35:
        th = move-exception;
        throw th;
    L24:
        if (r14.length() != 0) goto L26;
    L28:
        r14 = "0[<!>]EXCEPTION[<!>]";
        goto L29
    }

    private static String a(BufferedInputStream r6) {
        byte[] r1 = new byte[4096];
        StringBuilder r2 = new StringBuilder();
    L10:
        int r3 = r6.read(r1);     // Catch: Exception -> L9
        if (r3 <= 0) goto L6;
        r2.append(new String(r1, 0, r3));     // Catch: Exception -> L9
    L6:
        if (r3 >= 4096) goto L10;
    L8:
        return r2.toString();
    }

    private static String a(String r5) {
        BufferedOutputStream r0 = null;
        String r1 = null;
        r1 = null;
        Process r2 = Runtime.getRuntime().exec("sh");     // Catch: Throwable -> L20 Exception -> L34
        BufferedOutputStream r3 = new BufferedOutputStream(r2.getOutputStream());     // Catch: Throwable -> L17 Exception -> L19
        BufferedInputStream r4 = new BufferedInputStream(r2.getInputStream());     // Catch: Throwable -> L13 Exception -> L16
    L68:
        r3.write(r5.getBytes());     // Catch: Throwable -> L10 Exception -> L12
        r3.write(10);     // Catch: Throwable -> L10 Exception -> L12
        r3.flush();     // Catch: Throwable -> L10 Exception -> L12
        r3.close();     // Catch: Throwable -> L10 Exception -> L12
        r2.waitFor();     // Catch: Throwable -> L10 Exception -> L12
        String r6 = a(r4);     // Catch: Throwable -> L10 Exception -> L12
        r3.close();     // Catch: IOException -> L48
    L60:
        r4.close();     // Catch: IOException -> L49
    L9:
        r1 = r6;
    L46:
        r2.destroy();
    L47:
        return r1;
    L10:
        th = th;
    L15:
        r0 = r3;
    L23:
        if (r0 != null) goto L54;
    L27:
        if (r4 != null) goto L58;
    L31:
        if (r2 == null) goto L70;
        r2.destroy();
        throw th;
    L70:
        throw th;
    L58:
        r4.close();     // Catch: IOException -> L30
        goto L31
    L54:
        r0.close();     // Catch: IOException -> L26
    L36:
        if (r3 != null) goto L56;
    L40:
        if (r4 != null) goto L52;
    L44:
        if (r2 != null) goto L46;
    L52:
        r4.close();     // Catch: IOException -> L43
        goto L44
    L56:
        r3.close();     // Catch: IOException -> L39
    L16:
        r4 = null;
    L13:
        th = th;
        r4 = null;
        goto L15
    L17:
        th = th;
    L22:
        r4 = null;
    L35:
        r3 = null;
        r4 = null;
        goto L36
    L34:
        r2 = null;
    L20:
        th = th;
        r2 = null;
        goto L22
    }

    private static void a(LinkProperties r3, JSONArray r4) {
        Iterator<RouteInfo> r5 = r3.getRoutes().iterator();
    L4:
        if (r5.hasNext() == false) goto L16;
        RouteInfo r0 = r5.next();
        if (r0 == null) goto L4;
        if (r0.isDefaultRoute() == false) goto L4;
        InetAddress r1 = r0.getGateway();
        if (r1 == null) goto L4;
        if ((r1 instanceof Inet6Address) == false) goto L15;
        if ("::".equals(r1.getHostAddress()) == true) goto L4;
    L15:
        r4.put(r1.getHostAddress());
        goto L4
    }

    private static void b(LinkProperties r2, JSONArray r3) {
        Iterator<LinkAddress> r4 = r2.getLinkAddresses().iterator();
    L4:
        if (r4.hasNext() == false) goto L12;
        LinkAddress r0 = r4.next();
        if (r0 == null) goto L4;
        if (r0.getAddress() == null) goto L4;
        if (r0.getAddress().isLoopbackAddress() == true) goto L4;
        r3.put(r0.getAddress().getHostAddress());
        goto L4
    }

    public static String[] b(Context r15) {
        String[] r0 = new String[5];
        ConnectivityManager r16 = (ConnectivityManager) r15.getSystemService("connectivity");
        if (r16 == null) goto L31;
        Network[] r1 = r16.getAllNetworks();
        if (r1 == null) goto L31;
        JSONArray r2 = new JSONArray();
        JSONArray r3 = new JSONArray();
        JSONArray r4 = new JSONArray();
        JSONArray r5 = new JSONArray();
        JSONArray r6 = new JSONArray();
        int r7 = r1.length;
        int r9 = 0;
    L8:
        if (r9 >= r7) goto L30;
        Network r11 = r1[r9];
        if (r11 == null) goto L29;
        NetworkInfo r12 = r16.getNetworkInfo(r11);
        if (r12 == null) goto L29;
        if (r12.getState() != NetworkInfo.State.CONNECTED) goto L29;
        LinkProperties r13 = r16.getLinkProperties(r11);
        if (r13 == null) goto L29;
        int r14 = r12.getType();
        if (r14 == 0) goto L20;
        if (r14 != 1) goto L29;
    L20:
        Iterator<InetAddress> r10 = r13.getDnsServers().iterator();
    L22:
        if (r10.hasNext() == false) goto L26;
        InetAddress r17 = r10.next();
        if (r17 == null) goto L22;
        r6.put(r17.getHostAddress());
        goto L22
    L26:
        if (r14 != 0) goto L28;
        b(r13, r2);
        a(r13, r3);
        goto L29
    L28:
        b(r13, r4);
        a(r13, r5);
    L29:
        r9 = r9 + 1;
        goto L8
    L30:
        r0[0] = r4.toString();
        r0[1] = r5.toString();
        r0[2] = r2.toString();
        r0[3] = r3.toString();
        r0[4] = r6.toString();
    L31:
        return r0;
    }
}
