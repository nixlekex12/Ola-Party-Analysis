package com.yy.gslbsdk.network;

import android.text.TextUtils;
import com.yy.gslbsdk.util.e;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.gslbsdk.network.a$a, reason: collision with other inner class name */
    static class C0999a extends b {
        C0999a(HttpsURLConnection r1) {
            super(r1);
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String r1, SSLSession r2) {
            String r3 = this.a.getRequestProperty("Host");
            if (r3 != null) goto L6;
            r3 = this.a.getURL().getHost();
        L6:
            if (TextUtils.isEmpty(r3) == false) goto L8;
        L10:
            return false;
        L8:
            if (r3.equals(com.yy.gslbsdk.util.c.D) == false) goto L10;
            return true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v9 */
    private static String[] a(String r16, String r17, HashMap<String, String> r18, String r19) {
        HttpURLConnection r1 = r17;
        e.f("HTTPMgr", String.format("===== doHttpURLConnection strUrl: %s", new Object[]{r16}));
        String[] r9 = new String[2];
        r1 = null;
        HttpURLConnection r11 = (HttpURLConnection) new URL(r16).openConnection();     // Catch: Throwable -> L43 Exception -> L45 SocketTimeoutException -> L55
        if (r11 != null) goto L8;
        if (r11 == null) goto L7;
        r11.disconnect();
    L7:
        return null;
    L8:
        if (r18 != null) goto L83;
    L13:
        r11.setRequestMethod(r19);     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r11.setConnectTimeout(com.yy.gslbsdk.util.c.H);     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r11.setReadTimeout(com.yy.gslbsdk.util.c.H);     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r11.setRequestProperty("Connection", "Close");     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r11.setDoInput(true);     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        if (r1 != 0) goto L17;
    L19:
        r11.setDoOutput(false);     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        ?? r2 = "null";
    L20:
        int r12 = r11.getResponseCode();     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        if (r12 != 200) goto L35;
        StringBuffer r13 = new StringBuffer();     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        InputStream r10 = r11.getInputStream();     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        BufferedReader r15 = new BufferedReader(new InputStreamReader(r10, "UTF-8"));     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
    L23:
        String r3 = r15.readLine();     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        if (r3 == null) goto L26;
        r13.append(r3);     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r13.append("\n");     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        goto L23
    L26:
        r15.close();     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r9[0] = String.valueOf(r12);     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r9[1] = r13.toString();     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        e.a("HTTPMgr", String.format(Locale.US, "http %s url: %s, content: %s, code: %d, json: %s", new Object[]{r19, r16, r2, Integer.valueOf(r12), r9[1]}));     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r11.disconnect();
        if (r10 != null) goto L81;
    L33:
        return r9;
    L81:
        r10.close();     // Catch: IOException -> L31
    L31:
        e = move-exception;
        e.printStackTrace();
        goto L33
    L35:
        r9[0] = String.valueOf(4);     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r9[1] = String.format("http code is %d", new Object[]{Integer.valueOf(r12)});     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        e.d("HTTPMgr", String.format(Locale.US, "http %s data failed, code = %d", new Object[]{r19, Integer.valueOf(r12)}));     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r11.disconnect();
    L62:
        return r9;
    L17:
        if (r17.length() <= 0) goto L19;
        r11.setDoOutput(true);     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        OutputStream r14 = r11.getOutputStream();     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r14.write(r1.getBytes("UTF-8"));     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r14.flush();     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r14.close();     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r2 = r1;
        goto L20
    L83:
        Iterator<String> r110 = r18.keySet().iterator();     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
    L11:
        if (r110.hasNext() == false) goto L13;
        String r111 = r110.next();     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
        r11.addRequestProperty(r111, r18.get(r111));     // Catch: Throwable -> L37 Exception -> L39 SocketTimeoutException -> L41
    L41:
        e = e;
        r1 = r11;
    L57:
        e.f("HTTPMgr", "doHttpURLConnection: " + e);     // Catch: Throwable -> L63
        r9[0] = String.valueOf(1);     // Catch: Throwable -> L63
        r9[1] = e.getMessage();     // Catch: Throwable -> L63
        if (r1 == null) goto L76;
        r1.disconnect();
        if (r1 == 0) goto L76;
        r1.close();     // Catch: IOException -> L53
    L73:
    L76:
    L39:
        e = e;
        r1 = r11;
    L47:
        e.f("HTTPMgr", "doHttpURLConnection: " + e);     // Catch: Throwable -> L63
        r9[0] = String.valueOf(9);     // Catch: Throwable -> L63
        r9[1] = e.getMessage();     // Catch: Throwable -> L63
        if (r1 == null) goto L76;
        r1.disconnect();
        if (r1 == 0) goto L76;
        r1.close();     // Catch: IOException -> L53
    L37:
        th = move-exception;
        Throwable r4 = th;
        ?? r5 = 0;
        r1 = r11;
    L65:
        if (r1 == null) goto L87;
        r1.disconnect();
        if (r5 == 0) goto L88;
        r5.close();     // Catch: IOException -> L70
        throw r4;
    L70:
        e = move-exception;
        e.printStackTrace();
        throw r4;
    L88:
        throw r4;
    L87:
        throw r4;
    L53:
        e = move-exception;
        r1 = e;
        r1.printStackTrace();
    L55:
        e = e;
    L45:
        e = e;
    L43:
        th = move-exception;
        r4 = th;
        r5 = 0;
    L63:
        th = move-exception;
        r4 = th;
        r5 = r1;
        goto L65
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    private static String[] b(String r11, HttpsURLConnection r12, String r13, HashMap<String, String> r14, String r15) {
        e.f("HTTPMgr", String.format("===== doHttpURLConnection strUrl: %s", new Object[]{r11}));
        String[] r5 = new String[2];
        r12 = null;
        HttpsURLConnection r7 = (HttpsURLConnection) new URL(r11).openConnection();     // Catch: Throwable -> L52 Exception -> L54 SocketTimeoutException -> L62
        if (r7 != null) goto L93;
        if (r7 == null) goto L7;
        r7.disconnect();
    L7:
        return null;
    L93:
        r7.setSSLSocketFactory(new c(r7));     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        if (r14 == null) goto L14;
        Iterator<String> r8 = r14.keySet().iterator();     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
    L12:
        if (r8.hasNext() == false) goto L14;
        String r9 = r8.next();     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r7.addRequestProperty(r9, r14.get(r9));     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
    L14:
        r7.setRequestMethod(r15);     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r7.setConnectTimeout(com.yy.gslbsdk.util.c.H);     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r7.setReadTimeout(com.yy.gslbsdk.util.c.H);     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r7.setRequestProperty("Connection", "Close");     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r7.setRequestProperty("Host", r12);     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r7.setHostnameVerifier(new C0999a(r7));     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r7.setDoInput(true);     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        if (r13 != null) goto L18;
    L20:
        r7.setDoOutput(false);     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
    L21:
        int r16 = r7.getResponseCode();     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        if (r16 != 200) goto L44;
        StringBuilder r17 = new StringBuilder();     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        InputStream r6 = r7.getInputStream();     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        BufferedReader r10 = new BufferedReader(new InputStreamReader(r6, "UTF-8"));     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
    L24:
        String r18 = r10.readLine();     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        if (r18 == null) goto L27;
        r17.append(r18);     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r17.append("\n");     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        goto L24
    L27:
        r10.close();     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r5[0] = String.valueOf(r16);     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r5[1] = r17.toString();     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        Locale r19 = Locale.US;     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        Object[] r110 = new Object[3];     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r110[0] = r11;     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        String r111 = "";
        if (r13 != null) goto L31;
        r13 = "";
    L31:
        r110[1] = r13;     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        String r112 = r5[1];     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        if (r112 == null) goto L35;
        r111 = r112;
    L35:
        r110[2] = r111;     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        e.a("HTTPMgr", String.format(r19, "doHttpsURLConnection url: %s, content: %s,result[1] = %s", r110));     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r7.disconnect();
        if (r6 != null) goto L82;
    L42:
        return r5;
    L82:
        r6.close();     // Catch: IOException -> L40
    L40:
        e = move-exception;
        e.printStackTrace();
        goto L42
    L44:
        r5[0] = String.valueOf(4);     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r5[1] = String.format("http code is %d", new Object[]{Integer.valueOf(r16)});     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        e.d("HTTPMgr", String.format(Locale.US, "doHttpsURLConnection data failed, code = %d", new Object[]{Integer.valueOf(r16)}));     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r7.disconnect();
    L72:
        return r5;
    L18:
        if (r13.length() <= 0) goto L20;
        r7.setDoOutput(true);     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        OutputStream r113 = r7.getOutputStream();     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r113.write(r13.getBytes("UTF-8"));     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r113.flush();     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
        r113.close();     // Catch: Throwable -> L46 Exception -> L48 SocketTimeoutException -> L50
    L50:
        e = e;
        r12 = r7;
    L64:
        e.f("HTTPMgr", "doHttpsURLConnection：" + e);     // Catch: Throwable -> L73
        r5[0] = String.valueOf(1);     // Catch: Throwable -> L73
        r5[1] = e.getMessage();     // Catch: Throwable -> L73
        if (r12 == null) goto L89;
        r12.disconnect();
        if (r12 == 0) goto L89;
        r12.close();     // Catch: IOException -> L70
    L84:
    L89:
    L48:
        e = e;
        r12 = r7;
    L56:
        e.f("HTTPMgr", "doHttpsURLConnection：" + e);     // Catch: Throwable -> L73
        r5[0] = String.valueOf(9);     // Catch: Throwable -> L73
        r5[1] = e.getMessage();     // Catch: Throwable -> L73
        if (r12 == null) goto L89;
        r12.disconnect();
        if (r12 == 0) goto L89;
        r12.close();     // Catch: IOException -> L70
    L46:
        th = th;
        r12 = 0;
        r12 = r7;
    L74:
        if (r12 == null) goto L81;
        r12.disconnect();
        if (r12 == 0) goto L81;
        r12.close();     // Catch: IOException -> L79
    L79:
        e = move-exception;
        e.printStackTrace();
    L81:
        throw th;
    L70:
        e = move-exception;
        e.printStackTrace();
    L62:
        e = e;
    L54:
        e = e;
    L52:
        th = th;
        r12 = 0;
    L73:
        th = th;
        goto L74
    }

    public static String[] c(String r2, HashMap<String, String> r3) {
        return a(r2, null, r3, "GET");
    }

    public static String[] d(String r2, String r3, HashMap<String, String> r4) {
        return b(r2, r3, null, r4, "GET");
    }

    public static String[] e(String r2, HashMap<String, String> r3) {
        return a(r2, null, r3, "HEAD");
    }

    public static String[] f(String r1, String r2, HashMap<String, String> r3) {
        return a(r1, r2, r3, "POST");
    }

    public static String[] g(String r1, String r2, String r3, HashMap<String, String> r4) {
        return b(r1, r2, r3, r4, "POST");
    }
}
