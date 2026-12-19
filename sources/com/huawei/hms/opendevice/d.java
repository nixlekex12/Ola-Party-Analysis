package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.secure.android.common.ssl.SecureSSLSocketFactory;
import com.huawei.secure.android.common.util.IOUtil;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    private static final enum a extends Enum<a> {
        public static final a a = null;
        public static final a b = null;
        public static final /* synthetic */ a[] c = null;
        public String d;

        static {
            a r0 = new a("GET", 0, "GET");
            a = r0;
            a r1 = new a("POST", 1, "POST");
            b = r1;
            c = new a[]{r0, r1};
        }

        public a(String r1, int r2, String r3) {
            super(r1, r2);
            this.d = r3;
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) c.clone();
        }

        public String a() {
            return this.d;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v22, types: [java.io.BufferedOutputStream, java.io.FilterOutputStream] */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v34 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v8, types: [java.io.InputStream] */
    public static String a(Context r7, String r8, String r9, Map<String, String> r10) {
        ?? r2 = 0;
        String r3 = null;
        r3 = null;
        if (r9 != null) goto L5;
    L67:
        return null;
    L5:
        if (TextUtils.isEmpty(r8) == true) goto L67;
        if (TextUtils.isEmpty(r9) == true) goto L67;
        int r4 = -1;
        HttpURLConnection r11 = a(r7, r8, r10, a.b.a());     // Catch: Throwable -> L41 Exception -> L43 RuntimeException -> L50 IOException -> L56
        if (r11 != null) goto L78;
        IOUtil.closeSecure(null);
        IOUtil.closeSecure(null);
        IOUtil.closeSecure(null);
    L13:
        s.a(r11);
        HMSLog.i("PushHttpClient", "close connection");
        return r3;
    L78:
        ?? r12 = new BufferedOutputStream(r11.getOutputStream());     // Catch: Throwable -> L36 Exception -> L38 RuntimeException -> L39 IOException -> L40
    L74:
        r12.write(r9.getBytes("UTF-8"));     // Catch: Throwable -> L31 Exception -> L33 RuntimeException -> L34 IOException -> L35
        r12.flush();     // Catch: Throwable -> L31 Exception -> L33 RuntimeException -> L34 IOException -> L35
        r4 = r11.getResponseCode();     // Catch: Throwable -> L31 Exception -> L33 RuntimeException -> L34 IOException -> L35
        StringBuilder r13 = new StringBuilder();     // Catch: Throwable -> L31 Exception -> L33 RuntimeException -> L34 IOException -> L35
        r13.append("http post response code: ");     // Catch: Throwable -> L31 Exception -> L33 RuntimeException -> L34 IOException -> L35
        r13.append(r4);     // Catch: Throwable -> L31 Exception -> L33 RuntimeException -> L34 IOException -> L35
        HMSLog.d("PushHttpClient", r13.toString());     // Catch: Throwable -> L31 Exception -> L33 RuntimeException -> L34 IOException -> L35
        if (r4 < 400) goto L22;
        InputStream r14 = r11.getErrorStream();     // Catch: Throwable -> L31 Exception -> L33 RuntimeException -> L34 IOException -> L35
    L76:
        InputStream r15 = new BufferedInputStream(r14);     // Catch: Throwable -> L26 Exception -> L28 RuntimeException -> L29 IOException -> L30
        r3 = s.a(r15);     // Catch: Exception -> L68 RuntimeException -> L69 IOException -> L70 Throwable -> L63
        ?? r16 = r12;
        InputStream r17 = r14;
        InputStream r18 = r15;
    L25:
        IOUtil.closeSecure(r16);
        IOUtil.closeSecure(r17);
        IOUtil.closeSecure(r18);
        goto L13
    L59:
        StringBuilder r5 = new StringBuilder();     // Catch: Throwable -> L63
        r5.append("http execute encounter IOException - http code:");     // Catch: Throwable -> L63
        r5.append(r4);     // Catch: Throwable -> L63
        String r6 = r5.toString();     // Catch: Throwable -> L63
        ?? r19 = r12;
        InputStream r20 = r14;
        InputStream r110 = r15;
    L49:
        HMSLog.w("PushHttpClient", r6);     // Catch: Throwable -> L63
        r16 = r19;
        r17 = r20;
        r18 = r110;
    L53:
        StringBuilder r21 = new StringBuilder();     // Catch: Throwable -> L63
        r21.append("http execute encounter RuntimeException - http code:");     // Catch: Throwable -> L63
        r21.append(r4);     // Catch: Throwable -> L63
        r6 = r21.toString();     // Catch: Throwable -> L63
        r19 = r12;
        r20 = r14;
        r110 = r15;
    L46:
        StringBuilder r22 = new StringBuilder();     // Catch: Throwable -> L63
        r22.append("http execute encounter unknown exception - http code:");     // Catch: Throwable -> L63
        r22.append(r4);     // Catch: Throwable -> L63
        r6 = r22.toString();     // Catch: Throwable -> L63
        r19 = r12;
        r20 = r14;
        r110 = r15;
        goto L49
    L30:
        r15 = null;
    L29:
        r15 = null;
    L28:
        r15 = null;
    L26:
        th = move-exception;
        r2 = r11;
        th = th;
        ?? r111 = 0;
        ?? r23 = r12;
        ?? r24 = r14;
    L65:
        IOUtil.closeSecure(r23);
        IOUtil.closeSecure(r24);
        IOUtil.closeSecure(r111);
        s.a(r2);
        HMSLog.i("PushHttpClient", "close connection");
        throw th;
    L22:
        r14 = r11.getInputStream();     // Catch: Throwable -> L31 Exception -> L33 RuntimeException -> L34 IOException -> L35
    L35:
        r14 = null;
        r12 = r12;
    L58:
        r15 = r14;
    L34:
        r14 = null;
        r12 = r12;
    L52:
        r15 = r14;
    L33:
        r14 = null;
        r12 = r12;
    L45:
        r15 = r14;
    L31:
        th = move-exception;
        r111 = 0;
        r2 = r11;
        th = th;
        r24 = 0;
        r23 = r12;
    L40:
        InputStream r25 = null;
    L57:
        r14 = r25;
        r12 = r25;
    L39:
        InputStream r26 = null;
    L51:
        r14 = r26;
        r12 = r26;
    L38:
        InputStream r27 = null;
    L44:
        r14 = r27;
        r12 = r27;
    L36:
        th = move-exception;
        r24 = 0;
        r111 = 0;
        r2 = r11;
        th = th;
        r23 = 0;
        goto L65
    L63:
        th = move-exception;
        r2 = r7;
        th = th;
        r23 = r8;
        r24 = r9;
        r111 = r10;
    L56:
        r11 = null;
        r25 = null;
    L50:
        r11 = null;
        r26 = null;
    L43:
        r11 = null;
        r27 = null;
    L41:
        th = th;
        r23 = 0;
        r24 = 0;
        r111 = 0;
        goto L65
    }

    public static HttpURLConnection a(Context r1, String r2, Map<String, String> r3, String r4) throws Exception {
        HttpURLConnection r5 = (HttpURLConnection) new URL(r2).openConnection();
        a(r1, r5);
        r5.setRequestMethod(r4);
        r5.setConnectTimeout(15000);
        r5.setReadTimeout(15000);
        r5.setDoOutput(true);
        r5.setDoInput(true);
        r5.setRequestProperty("Content-type", "application/json; charset=UTF-8");
        r5.setRequestProperty("Connection", "close");
        if (r3 != null) goto L5;
    L20:
        return r5;
    L5:
        if (r3.size() < 1) goto L20;
        Iterator<Map.Entry<String, String>> r6 = r3.entrySet().iterator();
    L9:
        if (r6.hasNext() == false) goto L20;
        Map.Entry<String, String> r7 = r6.next();
        String r8 = r7.getKey();
        if (r8 == null) goto L9;
        if (TextUtils.isEmpty(r8) == true) goto L9;
        if (r7.getValue() != null) goto L18;
        String r9 = "";
    L19:
        r5.setRequestProperty(r8, URLEncoder.encode(r9, "UTF-8"));
        goto L9
    L18:
        r9 = r7.getValue();
        goto L19
    }

    public static void a(Context r2, HttpURLConnection r3) throws Exception {
        if ((r3 instanceof HttpsURLConnection) == false) goto L18;
        HttpsURLConnection r4 = (HttpsURLConnection) r3;
        SecureSSLSocketFactory r1 = null;
        r1 = SecureSSLSocketFactory.getInstance(r2);     // Catch: IllegalArgumentException -> L7 IllegalAccessException -> L8 IOException -> L9 GeneralSecurityException -> L10 KeyStoreException -> L11 NoSuchAlgorithmException -> L12
    L14:
        if (r1 == null) goto L17;
        r4.setSSLSocketFactory(r1);
        r4.setHostnameVerifier(SecureSSLSocketFactory.STRICT_HOSTNAME_VERIFIER);
        return;
    L17:
        throw new Exception("No ssl socket factory set.");
    L9:
        String r5 = "Get SocketFactory IO Exception.";
    L13:
        HMSLog.w("PushHttpClient", r5);
    L8:
        r5 = "Get SocketFactory Illegal Access Exception.";
    L7:
        r5 = "Get SocketFactory Illegal Argument Exception.";
    L11:
        r5 = "Get SocketFactory Key Store exception.";
    L12:
        r5 = "Get SocketFactory Algorithm Exception.";
    L10:
        r5 = "Get SocketFactory General Security Exception.";
        goto L13
    }
}
