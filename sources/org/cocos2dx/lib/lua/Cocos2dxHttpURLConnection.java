package org.cocos2dx.lib.lua;

import com.huawei.hms.framework.common.ContainerUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManagerFactory;
import okio.Segment;
import org.cocos2dx.lib.Log;

/* JADX INFO: loaded from: classes12.dex */
public class Cocos2dxHttpURLConnection {
    private static String TAG = "Cocos2dxHttpURLConnection";

    static {
    }

    public Cocos2dxHttpURLConnection() {
    }

    private static void addRequestHeader(HttpURLConnection r0, String r1, String r2) {
        r0.setRequestProperty(r1, r2);
    }

    private static String combinCookies(List<String> r17, String r18) {
        StringBuilder r0 = new StringBuilder();
        Iterator<String> r1 = r17.iterator();
        String r8 = "FALSE";
        String r5 = null;
        String r6 = null;
        String r7 = "/";
        String r4 = null;
        String r3 = r18;
    L4:
        if (r1.hasNext() == false) goto L34;
        String[] r9 = r1.next().split(";");
        int r10 = r9.length;
        int r11 = 0;
        int r12 = 0;
    L6:
        if (r12 >= r10) goto L30;
        String r13 = r9[r12];
        int r14 = r13.indexOf(ContainerUtils.KEY_VALUE_DELIMITER);
        if ((-1) == r14) goto L29;
        String[] r15 = new String[2];
        r15[r11] = r13.substring(r11, r14);
        r15[1] = r13.substring(r14 + 1);
        if ("expires".equalsIgnoreCase(r15[r11].trim()) == false) goto L15;
        r6 = str2Seconds(r15[1].trim());
    L13:
        r11 = 0;
        goto L29
    L15:
        if ("path".equalsIgnoreCase(r15[0].trim()) == false) goto L18;
        r7 = r15[1];
        goto L13
    L18:
        if ("secure".equalsIgnoreCase(r15[0].trim()) == false) goto L21;
        r8 = r15[1];
        goto L13
    L21:
        if ("domain".equalsIgnoreCase(r15[0].trim()) == false) goto L23;
        r3 = r15[1];
        goto L13
    L23:
        r11 = 0;
        if ("version".equalsIgnoreCase(r15[0].trim()) == true) goto L29;
        if ("max-age".equalsIgnoreCase(r15[0].trim()) == true) goto L29;
        r4 = r15[0];
        r5 = r15[1];
    L29:
        r12 = r12 + 1;
        goto L6
    L30:
        if (r3 != null) goto L32;
        r3 = "none";
    L32:
        r0.append(r3);
        r0.append('\t');
        r0.append("FALSE");
        r0.append('\t');
        r0.append(r7);
        r0.append('\t');
        r0.append(r8);
        r0.append('\t');
        r0.append(r6);
        r0.append("\t");
        r0.append(r4);
        r0.append("\t");
        r0.append(r5);
        r0.append('\n');
        goto L4
    L34:
        return r0.toString();
    }

    private static int connect(HttpURLConnection r3) {
        r3.connect();     // Catch: Exception -> L4
        return 0;
    L4:
        e = move-exception;
        e.printStackTrace();
        Log.e(TAG, "connectJNI" + e.toString());
        return 1;
    }

    private static HttpURLConnection createHttpURLConnection(String r3) {
        HttpURLConnection r4 = (HttpURLConnection) new URL(r3).openConnection();     // Catch: Exception -> L4
        r4.setRequestProperty("Accept-Encoding", "identity");     // Catch: Exception -> L4
        r4.setDoInput(true);     // Catch: Exception -> L4
        return r4;
    L4:
        e = move-exception;
        e.printStackTrace();
        Log.e(TAG, "createHttpURLConnection:" + e.toString());
        return null;
    }

    private static void disconnect(HttpURLConnection r0) {
        r0.disconnect();
    }

    private static int getResponseCode(HttpURLConnection r3) {
        return r3.getResponseCode();
    L4:
        e = move-exception;
        e.printStackTrace();
        Log.e(TAG, "getResponseCode:" + e.toString());
        return 0;
    }

    private static byte[] getResponseContent(HttpURLConnection r10) {
        InputStream r1 = r10.getInputStream();     // Catch: Exception -> L17 IOException -> L21
    L50:
        String r2 = r10.getContentEncoding();     // Catch: Exception -> L15 IOException -> L44
        if (r2 != null) goto L7;
    L14:
        InputStream r11 = null;
        InputStream r3 = null;
    L45:
        byte[] r4 = new byte[Segment.SHARE_MINIMUM];     // Catch: Throwable -> L36 Exception -> L38
        ByteArrayOutputStream r5 = new ByteArrayOutputStream();     // Catch: Throwable -> L36 Exception -> L38
        if (r3 == null) goto L27;
        InputStream r6 = r3;
    L28:
        if (r11 == null) goto L30;
        r6 = r11;
    L30:
        int r8 = r6.read(r4, 0, Segment.SHARE_MINIMUM);     // Catch: Throwable -> L36 Exception -> L38
        if (r8 == (-1)) goto L33;
        r5.write(r4, 0, r8);     // Catch: Throwable -> L36 Exception -> L38
        goto L30
    L33:
        byte[] r7 = r5.toByteArray();     // Catch: Throwable -> L36 Exception -> L38
        r5.close();     // Catch: Throwable -> L36 Exception -> L38
        safeCloseInputStream(r3);
        safeCloseInputStream(r1);
        safeCloseInputStream(r11);
        return r7;
    L27:
        r6 = r1;
    L38:
        e = move-exception;
        e.printStackTrace();     // Catch: Throwable -> L36
        Log.e(TAG, "2 getResponseContent:" + e.toString());     // Catch: Throwable -> L36
        safeCloseInputStream(r3);
        safeCloseInputStream(r1);
        safeCloseInputStream(r11);
        return null;
    L36:
        th = move-exception;
        safeCloseInputStream(r3);
        safeCloseInputStream(r1);
        safeCloseInputStream(r11);
        throw th;
    L7:
        if (r2.equalsIgnoreCase("gzip") == false) goto L11;
        r3 = new GZIPInputStream(r1);     // Catch: Exception -> L15 IOException -> L44
    L9:
        r11 = null;
        goto L45
    L11:
        if (r2.equalsIgnoreCase("deflate") == false) goto L14;
        r3 = new InflaterInputStream(r1);     // Catch: Exception -> L15 IOException -> L44
    L15:
        e = e;
    L19:
        e.printStackTrace();
        Log.e(TAG, "1 getResponseContent: " + e.toString());
        safeCloseInputStream(null);
        safeCloseInputStream(r1);
        return null;
    L22:
        r11 = r10.getErrorStream();
        r3 = null;
    L21:
        r1 = null;
    L17:
        e = e;
        r1 = null;
        goto L19
    }

    private static String getResponseHeaderByIdx(HttpURLConnection r3, int r4) {
        Map<String, List<String>> r5 = r3.getHeaderFields();
        if (r5 != null) goto L5;
        return null;
    L5:
        int r1 = 0;
        Iterator<Map.Entry<String, List<String>>> r6 = r5.entrySet().iterator();
    L7:
        if (r6.hasNext() == false) goto L19;
        Map.Entry<String, List<String>> r2 = r6.next();
        if (r1 == r4) goto L10;
        r1 = r1 + 1;
        goto L7
    L10:
        String r7 = r2.getKey();
        if (r7 != null) goto L18;
        return listToString(r2.getValue(), ",") + "\n";
    L18:
        return r7 + ":" + listToString(r2.getValue(), ",") + "\n";
    L19:
        return null;
    }

    private static String getResponseHeaderByKey(HttpURLConnection r4, String r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        Map<String, List<String>> r1 = r4.getHeaderFields();
        if (r1 != null) goto L8;
        return null;
    L8:
        Iterator<Map.Entry<String, List<String>>> r2 = r1.entrySet().iterator();
    L10:
        if (r2.hasNext() == false) goto L22;
        Map.Entry<String, List<String>> r3 = r2.next();
        if (r5.equalsIgnoreCase(r3.getKey()) == false) goto L10;
        if ("set-cookie".equalsIgnoreCase(r5) == false) goto L17;
        return combinCookies(r3.getValue(), r4.getURL().getHost());
    L17:
        return listToString(r3.getValue(), ",");
    L22:
        return null;
    }

    private static int getResponseHeaderByKeyInt(HttpURLConnection r0, String r1) {
        String r2 = r0.getHeaderField(r1);
        if (r2 != null) goto L7;
        return 0;
    L7:
        return Integer.parseInt(r2);
    }

    private static String getResponseHeaders(HttpURLConnection r6) {
        Map<String, List<String>> r7 = r6.getHeaderFields();
        if (r7 != null) goto L6;
        return null;
    L6:
        Iterator<Map.Entry<String, List<String>>> r8 = r7.entrySet().iterator();
        String r0 = "";
    L8:
        if (r8.hasNext() == false) goto L13;
        Map.Entry<String, List<String>> r1 = r8.next();
        String r2 = r1.getKey();
        if (r2 == null) goto L11;
        r0 = r0 + r2 + ":" + listToString(r1.getValue(), ",") + "\n";
        goto L8
    L11:
        r0 = r0 + listToString(r1.getValue(), ",") + "\n";
        goto L8
    L13:
        return r0;
    }

    private static String getResponseMessageJNI(HttpURLConnection r3) {
        return r3.getResponseMessage();
    L4:
        e = move-exception;
        e.printStackTrace();
        String r4 = e.toString();
        Log.e(TAG, "getResponseMessage: " + r4);
        return r4;
    }

    private static String listToString(List<String> r3, String r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        StringBuilder r0 = new StringBuilder();
        boolean r1 = false;
        Iterator<String> r5 = r3.iterator();
    L7:
        if (r5.hasNext() == false) goto L15;
        String r2 = r5.next();
        if (r1 == false) goto L11;
        r0.append(r4);
    L11:
        if (r2 != null) goto L13;
        r2 = "";
    L13:
        r0.append(r2);
        r1 = true;
        goto L7
    L15:
        return r0.toString();
    }

    private static void safeCloseInputStream(InputStream r2) {
        if (r2 == null) goto L10;
        r2.close();     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        Log.e(TAG, "safeCloseInputStream", e);
        return;
    }

    private static void sendRequest(HttpURLConnection r2, byte[] r3) {
        OutputStream r4 = r2.getOutputStream();     // Catch: Exception -> L7
        if (r3 == null) goto L5;
        r4.write(r3);     // Catch: Exception -> L7
        r4.flush();     // Catch: Exception -> L7
    L5:
        r4.close();     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        e.printStackTrace();
        Log.e(TAG, "sendRequest:" + e.toString());
    }

    private static void setReadAndConnectTimeout(HttpURLConnection r0, int r1, int r2) {
        r0.setReadTimeout(r1);
        r0.setConnectTimeout(r2);
    }

    private static void setRequestMethod(HttpURLConnection r2, String r3) {
        r2.setRequestMethod(r3);     // Catch: ProtocolException -> L8
        if (r3.equalsIgnoreCase("POST") == false) goto L5;
    L6:
        r2.setDoOutput(true);     // Catch: ProtocolException -> L8
        return;
    L5:
        if (r3.equalsIgnoreCase("PUT") == true) goto L6;
        return;
    L8:
        e = move-exception;
        Log.e(TAG, "setRequestMethod:" + e.toString());
    }

    private static void setVerifySSL(HttpURLConnection r4, String r5) {
        if ((r4 instanceof HttpsURLConnection) == true) goto L5;
        return;
    L5:
        HttpsURLConnection r6 = (HttpsURLConnection) r4;
    L12:
        e = move-exception;
        e.printStackTrace();
        Log.e(TAG, "setVerifySSL:" + e.toString());
        return;
    L7:
        if (r5.startsWith("/") == false) goto L9;
        BufferedInputStream r0 = new BufferedInputStream(new FileInputStream(r5));     // Catch: Exception -> L12
    L10:
        Certificate r7 = CertificateFactory.getInstance("X.509").generateCertificate(r0);     // Catch: Exception -> L12
        System.out.println("ca=" + ((X509Certificate) r7).getSubjectDN());     // Catch: Exception -> L12
        r0.close();     // Catch: Exception -> L12
        KeyStore r1 = KeyStore.getInstance(KeyStore.getDefaultType());     // Catch: Exception -> L12
        r1.load(null, null);     // Catch: Exception -> L12
        r1.setCertificateEntry("ca", r7);     // Catch: Exception -> L12
        TrustManagerFactory r8 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());     // Catch: Exception -> L12
        r8.init(r1);     // Catch: Exception -> L12
        SSLContext r2 = SSLContext.getInstance("TLS");     // Catch: Exception -> L12
        r2.init(null, r8.getTrustManagers(), null);     // Catch: Exception -> L12
        r6.setSSLSocketFactory(r2.getSocketFactory());     // Catch: Exception -> L12
        return;
    L9:
        r0 = new BufferedInputStream(Cocos2dxHelper.getActivity().getAssets().open(r5.substring(7)));     // Catch: Exception -> L12
        goto L10
    }

    private static String str2Seconds(String r4) {
        Calendar r0 = Calendar.getInstance();
    L7:
        e = move-exception;
        Log.e(TAG, "str2Seconds: " + e.toString());
        long r1 = 0;
    L10:
        return Long.toString(r1);
    L5:
        r0.setTime(new SimpleDateFormat("EEE, dd-MMM-yy hh:mm:ss zzz", Locale.US).parse(r4));     // Catch: ParseException -> L7
        r1 = r0.getTimeInMillis() / 1000;     // Catch: ParseException -> L7
        goto L10
    }
}
