package com.yy.hiidostatis.inner.util.http;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.ContainerUtils;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.hiidostatis.api.HiidoSDK;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.security.cert.X509Certificate;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.internal.platform.Platform;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public class e {
    private static final Pattern a = null;

    static class a implements HostnameVerifier {
        final /* synthetic */ String a;

        a(String r1) {
            this.a = r1;
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String r1, SSLSession r2) {
            if (e.g(this.a) == false) goto L5;
        L10:
            return true;
        L5:
            if (TextUtils.isEmpty(r1) == false) goto L7;
        L9:
            return false;
        L7:
            if (r1.equals(this.a) == false) goto L9;
            goto L9
        }
    }

    static class b implements X509TrustManager {
        b() {
        }

        @Override // javax.net.ssl.X509TrustManager
        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkClientTrusted(X509Certificate[] r1, String r2) {
        }

        @Override // javax.net.ssl.X509TrustManager
        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkServerTrusted(X509Certificate[] r1, String r2) {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public static class c {
        public boolean a;
        public int b;
        public String c;
        public String d;
        public String e;

        public c() {
            this.b = -1;
        }
    }

    static {
        a = Pattern.compile("\\d+\\.\\d+\\.\\d+\\.\\d+");
    }

    public e() {
    }

    public static /* synthetic */ boolean a(String r0, SSLSession r1) {
        return h(r0, r1);
    }

    public static /* synthetic */ boolean b(String r0, SSLSession r1) {
        return i(r0, r1);
    }

    public static String c(String r5, Map<String, String> r6) throws IOException {
        if (r6 != null) goto L4;
    L13:
        String r7 = null;
    L15:
        return e(r5, r7).d;
    L4:
        if (r6.size() <= 0) goto L13;
        StringBuffer r0 = new StringBuffer();
        Iterator<Map.Entry<String, String>> r8 = r6.entrySet().iterator();
        int r2 = 0;
    L7:
        if (r8.hasNext() == false) goto L12;
        Map.Entry<String, String> r3 = r8.next();
        int r4 = r2 + 1;
        if (r2 <= 0) goto L11;
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L11:
        r0.append(r3.getKey());
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r3.getValue());
        r2 = r4;
        goto L7
    L12:
        r7 = r0.toString();
        r0.setLength(0);
        goto L15
    }

    private static String d(HttpURLConnection r5) {
        if (Build.VERSION.SDK_INT <= 27) goto L8;
        return "";
    L8:
        Field r0 = r5.getClass().getDeclaredField("route");     // Catch: Throwable -> L7
        r0.setAccessible(true);     // Catch: Throwable -> L7
        Object r6 = r0.get(r5);     // Catch: Throwable -> L7
        Field r1 = r6.getClass().getDeclaredField("proxy");     // Catch: Throwable -> L7
        r1.setAccessible(true);     // Catch: Throwable -> L7
        Proxy r2 = (Proxy) r1.get(r6);     // Catch: Throwable -> L7
        Field r3 = r6.getClass().getDeclaredField("inetSocketAddress");     // Catch: Throwable -> L7
        r3.setAccessible(true);     // Catch: Throwable -> L7
        return ((InetSocketAddress) r3.get(r6)).toString() + ":" + r2.type();
    L7:
        return "";
    }

    public static c e(String r10, String r11) throws IOException {
        c r1 = new c();
        HttpURLConnection r3 = null;
        InputStream r4 = null;
        if (r11 != null) goto L56;
    L7:
        HttpURLConnection r12 = n(r10);     // Catch: Throwable -> L29
        r12.setConnectTimeout(30000);     // Catch: Throwable -> L27
        r12.setReadTimeout(60000);     // Catch: Throwable -> L27
        r12.setUseCaches(false);     // Catch: Throwable -> L27
        r12.setRequestMethod("GET");     // Catch: Throwable -> L27
        r12.setInstanceFollowRedirects(true);     // Catch: Throwable -> L27
        r12.setRequestProperty("User-Agent", "Hiido");     // Catch: Throwable -> L27
        r12.connect();     // Catch: Throwable -> L27
        if (r12.getResponseCode() != 200) goto L12;
        boolean r7 = true;
    L13:
        r1.a = r7;     // Catch: Throwable -> L27
        r1.b = r12.getResponseCode();     // Catch: Throwable -> L27
        r1.c = r12.getResponseMessage();     // Catch: Throwable -> L27
        if (r12.getResponseCode() != 200) goto L20;
        com.yy.hiidostatis.inner.util.log.c.x(e.class, "get url=[%s] is ok", new Object[]{r10});     // Catch: Throwable -> L27
        r4 = r12.getInputStream();     // Catch: Throwable -> L27
        ByteArrayOutputStream r13 = new ByteArrayOutputStream();     // Catch: Throwable -> L27
        byte[] r2 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L27
    L16:
        int r8 = r4.read(r2);     // Catch: Throwable -> L27
        if (r8 == (-1)) goto L19;
        r13.write(r2, 0, r8);     // Catch: Throwable -> L27
        goto L16
    L19:
        String r5 = new String(r13.toByteArray(), "UTF-8");     // Catch: Throwable -> L27
        r1.d = r5;     // Catch: Throwable -> L27
        com.yy.hiidostatis.inner.util.log.c.x(e.class, "the result is %s", new Object[]{r5});     // Catch: Throwable -> L27
        r13.close();     // Catch: Throwable -> L27
    L54:
        r12.disconnect();     // Catch: Throwable -> L25
        if (r4 == null) goto L40;
        r4.close();     // Catch: Throwable -> L25
    L40:
        return r1;
    L25:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("", th.getMessage(), new Object[0]);
        goto L40
    L20:
        com.yy.hiidostatis.inner.util.log.c.y(e.class, "http get [%s] error! status:%d", new Object[]{r10, Integer.valueOf(r12.getResponseCode())});     // Catch: Throwable -> L27
        goto L54
    L12:
        r7 = false;
    L27:
        th = th;
        r3 = r12;
        InputStream r14 = null;
    L60:
        com.yy.hiidostatis.inner.util.log.c.c("", th.getMessage(), new Object[0]);     // Catch: Throwable -> L41
        if (r3 != null) goto L58;
    L36:
        if (r14 == null) goto L40;
        r14.close();     // Catch: Throwable -> L34
    L34:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("", th.getMessage(), new Object[0]);
        goto L40
    L58:
        r3.disconnect();     // Catch: Throwable -> L34
    L41:
        th = move-exception;
        if (r3 != null) goto L51;
    L46:
        if (r14 == null) goto L50;
        r14.close();     // Catch: Throwable -> L44
    L44:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("", th.getMessage(), new Object[0]);
    L50:
        throw th;
    L51:
        r3.disconnect();     // Catch: Throwable -> L44
    L29:
        th = th;
        r14 = null;
        goto L60
    L56:
        if (r11.length() <= 0) goto L7;
        r10 = String.format("%s?%s", new Object[]{r10, r11});     // Catch: Throwable -> L29
        goto L7
    }

    private static String f(File r0) throws Exception {
        return "application/octet-stream";
    }

    public static boolean g(String r1) {
        return a.matcher(r1).matches();
    }

    private static /* synthetic */ boolean h(String r0, SSLSession r1) {
        return true;
    }

    private static /* synthetic */ boolean i(String r0, SSLSession r1) {
        return true;
    }

    @Nullable
    public static SSLSocketFactory j(X509TrustManager r2) {
        return Platform.get().newSslSocketFactory(r2);
    L4:
        com.yy.hiidostatis.inner.util.log.c.c(e.class, "No System TLS", new Object[0]);
        return null;
    }

    @SuppressLint({"CustomX509TrustManager"})
    public static X509TrustManager k() {
        return new b();
    }

    public static c l(String r11, String r12) throws IOException {
        c r3 = new c();
        HttpURLConnection r4 = null;
        InputStream r5 = null;
        HttpURLConnection r6 = n(r11);     // Catch: Throwable -> L34
        r6.setConnectTimeout(30000);     // Catch: Throwable -> L31
        r6.setReadTimeout(60000);     // Catch: Throwable -> L31
        r6.setDoOutput(true);     // Catch: Throwable -> L31
        r6.setUseCaches(false);     // Catch: Throwable -> L31
        r6.setRequestMethod("POST");     // Catch: Throwable -> L31
        r6.setInstanceFollowRedirects(true);     // Catch: Throwable -> L31
        r6.setRequestProperty("Accept-Charset", "text/html;charset=UTF-8");     // Catch: Throwable -> L31
        r6.setRequestProperty("User-Agent", "Hiido");     // Catch: Throwable -> L31
        r6.connect();     // Catch: Throwable -> L31
        DataOutputStream r8 = new DataOutputStream(r6.getOutputStream());     // Catch: Throwable -> L31
        r8.write(r12.getBytes("UTF-8"));     // Catch: Throwable -> L29
        r8.flush();     // Catch: Throwable -> L29
        r8.close();     // Catch: Throwable -> L29
        if (r6.getResponseCode() != 200) goto L10;
        boolean r13 = true;
    L11:
        r3.a = r13;     // Catch: Throwable -> L31
        r3.b = r6.getResponseCode();     // Catch: Throwable -> L31
        r3.c = r6.getResponseMessage();     // Catch: Throwable -> L31
        r3.e = d(r6);     // Catch: Throwable -> L31
        if (r6.getResponseCode() != 200) goto L22;
        com.yy.hiidostatis.inner.util.log.c.x(e.class, "post url=[%s] is ok", new Object[]{r11});     // Catch: Throwable -> L31
        InputStream r14 = r6.getInputStream();     // Catch: Throwable -> L31
        ByteArrayOutputStream r15 = new ByteArrayOutputStream();     // Catch: Throwable -> L20
        byte[] r9 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L20
    L15:
        int r10 = r14.read(r9);     // Catch: Throwable -> L20
        if (r10 == (-1)) goto L18;
        r15.write(r9, 0, r10);     // Catch: Throwable -> L20
        goto L15
    L18:
        String r16 = new String(r15.toByteArray(), "UTF-8");     // Catch: Throwable -> L20
        r3.d = r16;     // Catch: Throwable -> L20
        com.yy.hiidostatis.inner.util.log.c.x(e.class, "the result is %s", new Object[]{r16});     // Catch: Throwable -> L20
        r15.close();     // Catch: Throwable -> L20
        r5 = r14;
    L60:
        r6.disconnect();     // Catch: Throwable -> L27
        if (r5 == null) goto L47;
        r5.close();     // Catch: Throwable -> L27
    L47:
        return r3;
    L27:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("HttpUtil", th.getMessage(), new Object[0]);
    L20:
        th = th;
        r8 = null;
    L33:
        r4 = r6;
    L72:
        com.yy.hiidostatis.inner.util.log.c.c("HttpUtil", th.getMessage(), new Object[0]);     // Catch: Throwable -> L48
        if (r4 != null) goto L68;
    L41:
        if (r8 == null) goto L43;
        r8.close();     // Catch: Throwable -> L39
    L43:
        if (r14 == null) goto L47;
        r14.close();     // Catch: Throwable -> L39
    L39:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("HttpUtil", th.getMessage(), new Object[0]);
        goto L47
    L68:
        r4.disconnect();     // Catch: Throwable -> L39
    L48:
        th = move-exception;
        if (r4 != null) goto L64;
    L53:
        if (r8 == null) goto L55;
        r8.close();     // Catch: Throwable -> L51
    L55:
        if (r14 == null) goto L59;
        r14.close();     // Catch: Throwable -> L51
    L51:
        th = move-exception;
        com.yy.hiidostatis.inner.util.log.c.c("HttpUtil", th.getMessage(), new Object[0]);
    L59:
        throw th;
    L64:
        r4.disconnect();     // Catch: Throwable -> L51
        goto L53
    L22:
        com.yy.hiidostatis.inner.util.log.c.y(e.class, "http post [%s] error! status:%d", new Object[]{r11, Integer.valueOf(r6.getResponseCode())});     // Catch: Throwable -> L31
        goto L60
    L10:
        r13 = false;
    L29:
        th = th;
        r14 = null;
    L31:
        th = th;
        r14 = null;
        r8 = null;
    L34:
        th = th;
        r14 = null;
        r8 = null;
        goto L72
    }

    public static c m(String r16, Map<String, String> r17, Map<String, String> r18) throws Exception {
        c r0 = new c();
        boolean r1 = true;
        String r2 = String.format("---------%d---------", new Object[]{Long.valueOf(System.currentTimeMillis())});
        HttpURLConnection r3 = null;
        HttpURLConnection r5 = (HttpURLConnection) new URL(r16).openConnection();     // Catch: Throwable -> L55
    L52:
        th = th;
        DataOutputStream r6 = null;
    L54:
        r3 = r5;
    L57:
        if (r3 == null) goto L59;
        r3.disconnect();
    L59:
        if (r6 == null) goto L61;
        r6.close();
    L61:
        throw th;
    L5:
        if ((r5 instanceof HttpsURLConnection) == true) goto L7;
    L12:
        r5.setConnectTimeout(AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL);     // Catch: Throwable -> L52
        r5.setReadTimeout(30000);     // Catch: Throwable -> L52
        r5.setDoOutput(true);     // Catch: Throwable -> L52
        r5.setDoInput(true);     // Catch: Throwable -> L52
        r5.setUseCaches(false);     // Catch: Throwable -> L52
        r5.setRequestMethod("POST");     // Catch: Throwable -> L52
        r5.setRequestProperty("Content-Type", String.format("multipart/form-data; boundary=%s", new Object[]{r2}));     // Catch: Throwable -> L52
        r6 = new DataOutputStream(r5.getOutputStream());     // Catch: Throwable -> L52
        if (r17 != null) goto L66;
    L25:
        int r10 = Segment.SHARE_MINIMUM;
        if (r18 == null) goto L39;
        Iterator<Map.Entry<String, String>> r11 = r18.entrySet().iterator();     // Catch: Throwable -> L23
        StringBuffer r12 = new StringBuffer();     // Catch: Throwable -> L23
    L29:
        if (r11.hasNext() == false) goto L38;
        Map.Entry<String, String> r13 = r11.next();     // Catch: Throwable -> L23
        String r14 = r13.getKey();     // Catch: Throwable -> L23
        String r15 = r13.getValue();     // Catch: Throwable -> L23
        if (r15 == null) goto L29;
        File r19 = new File(r15);     // Catch: Throwable -> L23
        r12.setLength(0);     // Catch: Throwable -> L23
        r12.append("\r\n");     // Catch: Throwable -> L23
        r12.append("--");     // Catch: Throwable -> L23
        r12.append(r2);     // Catch: Throwable -> L23
        r12.append("\r\n");     // Catch: Throwable -> L23
        r12.append("Content-Disposition: form-data; name=\"");     // Catch: Throwable -> L23
        r12.append(r14);     // Catch: Throwable -> L23
        r12.append("\"; filename=\"");     // Catch: Throwable -> L23
        r12.append(r19.getName());     // Catch: Throwable -> L23
        r12.append("\"\r\n");     // Catch: Throwable -> L23
        r12.append("Content-Type:");     // Catch: Throwable -> L23
        r12.append(f(r19));     // Catch: Throwable -> L23
        r12.append("\r\n\r\n");     // Catch: Throwable -> L23
        r6.write(r12.toString().getBytes());     // Catch: Throwable -> L23
        FileInputStream r110 = new FileInputStream(r19);     // Catch: Throwable -> L23
        DataInputStream r111 = new DataInputStream(r110);     // Catch: Throwable -> L23
        byte[] r112 = new byte[r10];     // Catch: Throwable -> L23
    L34:
        int r113 = r111.read(r112);     // Catch: Throwable -> L23
        if (r113 == (-1)) goto L37;
        r6.write(r112, 0, r113);     // Catch: Throwable -> L23
        goto L34
    L37:
        r110.close();     // Catch: Throwable -> L23
        r111.close();     // Catch: Throwable -> L23
        r10 = Segment.SHARE_MINIMUM;
        goto L29
    L38:
        r12.setLength(0);     // Catch: Throwable -> L23
    L39:
        r6.write(String.format("\r\n--%s--\r\n", new Object[]{r2}).getBytes());     // Catch: Throwable -> L23
        r6.flush();     // Catch: Throwable -> L23
        if (r5.getResponseCode() == 200) goto L43;
        r1 = false;
    L43:
        r0.a = r1;     // Catch: Throwable -> L23
        r0.b = r5.getResponseCode();     // Catch: Throwable -> L23
        r0.c = r5.getResponseMessage();     // Catch: Throwable -> L23
        if (r5.getResponseCode() != 200) goto L50;
        InputStream r4 = r5.getInputStream();     // Catch: Throwable -> L23
        ByteArrayOutputStream r7 = new ByteArrayOutputStream();     // Catch: Throwable -> L23
        byte[] r8 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L23
    L46:
        int r9 = r4.read(r8);     // Catch: Throwable -> L23
        if (r9 == (-1)) goto L49;
        r7.write(r8, 0, r9);     // Catch: Throwable -> L23
        goto L46
    L49:
        r0.d = new String(r7.toByteArray(), "UTF-8");     // Catch: Throwable -> L23
        r7.close();     // Catch: Throwable -> L23
    L23:
        th = th;
    L50:
        r5.disconnect();
        r6.close();
        return r0;
    L66:
        StringBuffer r20 = new StringBuffer();     // Catch: Throwable -> L23
        Iterator<Map.Entry<String, String>> r114 = r17.entrySet().iterator();     // Catch: Throwable -> L23
    L17:
        if (r114.hasNext() == false) goto L22;
        Map.Entry<String, String> r115 = r114.next();     // Catch: Throwable -> L23
        String r116 = r115.getKey();     // Catch: Throwable -> L23
        String r117 = r115.getValue();     // Catch: Throwable -> L23
        if (r117 == null) goto L17;
        r20.append("\r\n");     // Catch: Throwable -> L23
        r20.append("--");     // Catch: Throwable -> L23
        r20.append(r2);     // Catch: Throwable -> L23
        r20.append("\r\n");     // Catch: Throwable -> L23
        r20.append("Content-Disposition: form-data; name=\"");     // Catch: Throwable -> L23
        r20.append(r116);     // Catch: Throwable -> L23
        r20.append("\"\r\n\r\n");     // Catch: Throwable -> L23
        r20.append(r117);     // Catch: Throwable -> L23
        goto L17
    L22:
        r6.write(r20.toString().getBytes());     // Catch: Throwable -> L23
        r20.setLength(0);     // Catch: Throwable -> L23
        goto L25
    L7:
        if (HiidoSDK.o().n().f() == false) goto L12;
        com.yy.hiidostatis.inner.util.log.c.m(e.class, "requestTrustAllCerts enable", new Object[0]);     // Catch: Throwable -> L52
        SSLSocketFactory r21 = j(k());     // Catch: Throwable -> L52
        if (r21 == null) goto L11;
        ((HttpsURLConnection) r5).setSSLSocketFactory(r21);     // Catch: Throwable -> L52
    L11:
        ((HttpsURLConnection) r5).setHostnameVerifier(new com.yy.hiidostatis.inner.util.http.c());     // Catch: Throwable -> L52
    L55:
        th = th;
        r6 = null;
        goto L57
    }

    public static HttpURLConnection n(String r3) throws IOException {
        URL r0 = new URL(r3);
        if (r0.getProtocol().equalsIgnoreCase("https") == true) goto L5;
        r0 = new URL("https" + r3.substring(r0.getProtocol().length()));
    L5:
        HttpsURLConnection r4 = (HttpsURLConnection) r0.openConnection();
        String r1 = r0.getHost();
        if (HiidoSDK.o().n().f() == false) goto L11;
        com.yy.hiidostatis.inner.util.log.c.m(e.class, "requestTrustAllCerts enable", new Object[0]);
        SSLSocketFactory r2 = j(k());
        if (r2 == null) goto L10;
        r4.setSSLSocketFactory(r2);
    L10:
        r4.setHostnameVerifier(new d());
    L12:
        return r4;
    L11:
        r4.setSSLSocketFactory(h.a());
        r4.setHostnameVerifier(new a(r1));
        goto L12
    }
}
