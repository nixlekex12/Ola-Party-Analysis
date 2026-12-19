package com.xiaomi.push;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedReader;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public class y {
    public static final Pattern a = null;
    public static final Pattern b = null;
    public static final Pattern c = null;

    public static final class a extends FilterInputStream {
        private boolean a;

        public a(InputStream r1) {
            super(r1);
        }

        @Override // java.io.FilterInputStream, java.io.InputStream
        public int read(byte[] r3, int r4, int r5) {
            if (this.a == true) goto L7;
            int r6 = super.read(r3, r4, r5);
            if (r6 == (-1)) goto L7;
            return r6;
        L7:
            this.a = true;
            return -1;
        }
    }

    public static class b {
        public int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public Map<String, String> f792a;

        public String toString() {
            return String.format("resCode = %1$d, headers = %2$s", new Object[]{Integer.valueOf(this.a), this.f792a.toString()});
        }
    }

    static {
        a = Pattern.compile("([^\\s;]+)(.*)");
        b = Pattern.compile("(.*?charset\\s*=[^a-zA-Z0-9]*)([-a-zA-Z0-9]+)(.*)", 2);
        c = Pattern.compile("(\\<\\?xml\\s+.*?encoding\\s*=[^a-zA-Z0-9]*)([-a-zA-Z0-9]+)(.*)", 2);
    }

    public static int a(Context r2) {
        ConnectivityManager r3 = (ConnectivityManager) r2.getSystemService("connectivity");     // Catch: Exception -> L11
        if (r3 != null) goto L6;
        return -1;
    L6:
        NetworkInfo r4 = r3.getActiveNetworkInfo();     // Catch: Exception -> L11
        if (r4 != null) goto L10;
        return -1;
    L10:
        return r4.getType();
    L11:
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static w a(Context r6, String r7, String r8, Map<String, String> r9, String r10) {
        w r0 = new w();
        HttpURLConnection r11 = m702a(r6, m703a(r7));     // Catch: Throwable -> L44 IOException -> L48
        r11.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L44 IOException -> L48
        r11.setReadTimeout(15000);     // Catch: Throwable -> L44 IOException -> L48
        String r12 = r8;
        if (r8 != 0) goto L6;
        r12 = "GET";
    L6:
        r11.setRequestMethod(r12);     // Catch: Throwable -> L44 IOException -> L48
        int r13 = 0;
        if (r9 == null) goto L12;
        boolean r2 = "gzip".equalsIgnoreCase(r9.get("Content-Encoding"));     // Catch: Throwable -> L44 IOException -> L48
        Iterator<String> r3 = r9.keySet().iterator();     // Catch: Throwable -> L44 IOException -> L48
    L10:
        if (r3.hasNext() == false) goto L14;
        String r4 = r3.next();     // Catch: Throwable -> L44 IOException -> L48
        r11.setRequestProperty(r4, r9.get(r4));     // Catch: Throwable -> L44 IOException -> L48
    L14:
        if (TextUtils.isEmpty(r10) == true) goto L25;
        r11.setDoOutput(true);     // Catch: Throwable -> L44 IOException -> L48
        byte[] r14 = r10.getBytes();     // Catch: Throwable -> L44 IOException -> L48
        if (r2 == false) goto L18;
        OutputStream r15 = new GZIPOutputStream(r11.getOutputStream());     // Catch: Throwable -> L44 IOException -> L48
    L60:
        r15.write(r14, 0, r14.length);     // Catch: Throwable -> L21 IOException -> L23
        r15.flush();     // Catch: Throwable -> L21 IOException -> L23
        r15.close();     // Catch: Throwable -> L21 IOException -> L23
    L23:
        e = e;
    L51:
        throw new IOException("err while request " + r7 + ":" + e.getClass().getSimpleName());     // Catch: Throwable -> L52
    L21:
        th = th;
    L47:
        throw new IOException(th.getMessage());     // Catch: Throwable -> L52
    L18:
        r15 = r11.getOutputStream();     // Catch: Throwable -> L44 IOException -> L48
    L25:
        r0.a = r11.getResponseCode();     // Catch: Throwable -> L44 IOException -> L48
        com.xiaomi.channel.commonutils.logger.b.m189a("Http POST Response Code: " + r0.a);     // Catch: Throwable -> L44 IOException -> L48
    L26:
        String r16 = r11.getHeaderFieldKey(r13);     // Catch: Throwable -> L44 IOException -> L48
        String r17 = r11.getHeaderField(r13);     // Catch: Throwable -> L44 IOException -> L48
        if (r16 != null) goto L42;
        if (r17 != null) goto L42;
        BufferedReader r18 = new BufferedReader(new InputStreamReader(new a(r11.getInputStream())));     // Catch: IOException -> L31 Throwable -> L44
    L62:
        String r19 = r18.readLine();     // Catch: Throwable -> L38 IOException -> L40
        StringBuffer r20 = new StringBuffer();     // Catch: Throwable -> L38 IOException -> L40
        String r110 = System.getProperty("line.separator");     // Catch: Throwable -> L38 IOException -> L40
    L33:
        if (r19 == null) goto L35;
        r20.append(r19);     // Catch: Throwable -> L38 IOException -> L40
        r20.append(r110);     // Catch: Throwable -> L38 IOException -> L40
        r19 = r18.readLine();     // Catch: Throwable -> L38 IOException -> L40
        goto L33
    L35:
        r0.f790a = r20.toString();     // Catch: Throwable -> L38 IOException -> L40
        r18.close();     // Catch: Throwable -> L38 IOException -> L40
        h.a(null);
        h.a(null);
        return r0;
    L40:
        e = e;
    L38:
        th = th;
    L31:
        r18 = new BufferedReader(new InputStreamReader(new a(r11.getErrorStream())));     // Catch: Throwable -> L44 IOException -> L48
    L42:
        r0.f791a.put(r16, r17);     // Catch: Throwable -> L44 IOException -> L48
        r13 = (r13 + 1) + 1;
        goto L26
    L12:
        r2 = false;
    L48:
        e = e;
    L44:
        th = th;
    L52:
        th = move-exception;
        h.a(null);
        h.a(r8);
        throw th;
    }

    public static w a(Context r2, String r3, Map<String, String> r4) {
        return a(r2, r3, "POST", null, a(r4));
    }

    public static InputStream a(Context r7, URL r8, boolean r9, String r10, String r11) {
        return a(r7, r8, r9, r10, r11, null, null);
    }

    public static InputStream a(Context r1, URL r2, boolean r3, String r4, String r5, Map<String, String> r6, b r7) {
        if (r1 == null) goto L49;
        if (r2 == null) goto L47;
        if (r3 == true) goto L6;
        URL r8 = new URL(a(r2.toString()));
    L50:
        HttpURLConnection.setFollowRedirects(true);     // Catch: Throwable -> L40 IOException -> L43
        HttpURLConnection r9 = m702a(r1, r8);     // Catch: Throwable -> L40 IOException -> L43
        r9.setConnectTimeout(HwBuildEx.VersionCodes.CUR_DEVELOPMENT);     // Catch: Throwable -> L40 IOException -> L43
        r9.setReadTimeout(15000);     // Catch: Throwable -> L40 IOException -> L43
        if (TextUtils.isEmpty(r4) == true) goto L11;
        r9.setRequestProperty("User-Agent", r4);     // Catch: Throwable -> L40 IOException -> L43
    L11:
        if (r5 == null) goto L13;
        r9.setRequestProperty("Cookie", r5);     // Catch: Throwable -> L40 IOException -> L43
    L13:
        if (r6 == null) goto L18;
        Iterator<String> r10 = r6.keySet().iterator();     // Catch: Throwable -> L40 IOException -> L43
    L16:
        if (r10.hasNext() == false) goto L18;
        String r11 = r10.next();     // Catch: Throwable -> L40 IOException -> L43
        r9.setRequestProperty(r11, r6.get(r11));     // Catch: Throwable -> L40 IOException -> L43
    L18:
        if (r7 != null) goto L20;
    L38:
        return new a(r9.getInputStream());
    L20:
        if (r2.getProtocol().equals("http") == false) goto L22;
    L23:
        r7.a = r9.getResponseCode();     // Catch: Throwable -> L40 IOException -> L43
        if (r7.f792a != null) goto L26;
        r7.f792a = new HashMap();     // Catch: Throwable -> L40 IOException -> L43
    L26:
        int r12 = 0;
    L27:
        String r13 = r9.getHeaderFieldKey(r12);     // Catch: Throwable -> L40 IOException -> L43
        String r14 = r9.getHeaderField(r12);     // Catch: Throwable -> L40 IOException -> L43
        if (r13 != null) goto L32;
        if (r14 == null) goto L38;
    L32:
        if (TextUtils.isEmpty(r13) == true) goto L37;
        if (TextUtils.isEmpty(r14) == true) goto L37;
        r7.f792a.put(r13, r14);     // Catch: Throwable -> L40 IOException -> L43
    L37:
        r12 = r12 + 1;     // Catch: Throwable -> L40 IOException -> L43
        goto L27
    L22:
        if (r2.getProtocol().equals("https") == false) goto L38;
    L43:
        e = move-exception;
        throw new IOException("IOException:" + e.getClass().getSimpleName());
    L40:
        th = move-exception;
        throw new IOException(th.getMessage());
    L6:
        r8 = r2;
        goto L50
    L47:
        throw new IllegalArgumentException(RemoteMessageConst.Notification.URL);
    L49:
        throw new IllegalArgumentException("context");
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m701a(Context r3) {
        if (d(r3) == false) goto L15;
        return "wifi";
    L15:
        ConnectivityManager r4 = (ConnectivityManager) r3.getSystemService("connectivity");     // Catch: Exception -> L14
        if (r4 != null) goto L9;
        return "";
    L9:
        NetworkInfo r5 = r4.getActiveNetworkInfo();     // Catch: Exception -> L14
        if (r5 != null) goto L13;
        return "";
    L13:
        return (r5.getTypeName() + "-" + r5.getSubtypeName() + "-" + r5.getExtraInfo()).toLowerCase();
    L14:
        return "";
    }

    public static String a(Context r6, URL r7) {
        return a(r6, r7, false, null, "UTF-8", null);
    }

    public static String a(Context r0, URL r1, boolean r2, String r3, String r4, String r5) {
        InputStream r6 = a(r0, r1, r2, r3, r5);     // Catch: Throwable -> L12
        StringBuilder r7 = new StringBuilder(Segment.SHARE_MINIMUM);     // Catch: Throwable -> L10
        BufferedReader r8 = new BufferedReader(new InputStreamReader(r6, r4));     // Catch: Throwable -> L10
        char[] r9 = new char[4096];     // Catch: Throwable -> L10
    L4:
        int r10 = r8.read(r9);     // Catch: Throwable -> L10
        if ((-1) == r10) goto L8;
        r7.append(r9, 0, r10);     // Catch: Throwable -> L10
        goto L4
    L8:
        h.a(r6);
        return r7.toString();
    L10:
        th = th;
    L14:
        h.a(r6);
        throw th;
    L12:
        th = th;
        r6 = null;
        goto L14
    }

    public static String a(String r4) {
        if (TextUtils.isEmpty(r4) == true) goto L6;
        new String();
        return String.format("%s&key=%s", new Object[]{r4, ac.a(String.format("%sbe988a6134bc8254465424e5a70ef037", new Object[]{r4}))});
    L6:
        return null;
    }

    public static String a(Map<String, String> r6) {
        if (r6 != null) goto L5;
    L24:
        return null;
    L5:
        if (r6.size() <= 0) goto L24;
        StringBuffer r2 = new StringBuffer();
        Iterator<Map.Entry<String, String>> r3 = r6.entrySet().iterator();
    L8:
        if (r3.hasNext() == false) goto L20;
        Map.Entry<String, String> r4 = r3.next();
        if (r4.getKey() == null) goto L8;
        if (r4.getValue() == null) goto L8;
        r2.append(URLEncoder.encode(r4.getKey(), "UTF-8"));     // Catch: UnsupportedEncodingException -> L16
        r2.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: UnsupportedEncodingException -> L16
        r2.append(URLEncoder.encode(r4.getValue(), "UTF-8"));     // Catch: UnsupportedEncodingException -> L16
        r2.append(ContainerUtils.FIELD_DELIMITER);     // Catch: UnsupportedEncodingException -> L16
    L16:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.m189a("Failed to convert from params map to string: " + e);
        com.xiaomi.channel.commonutils.logger.b.m189a("map: " + r6.toString());
        return null;
    L20:
        if (r2.length() <= 0) goto L23;
        r2 = r2.deleteCharAt(r2.length() - 1);
    L23:
        return r2.toString();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static HttpURLConnection m702a(Context r1, URL r2) {
        "http".equals(r2.getProtocol());
        return (HttpURLConnection) r2.openConnection();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static URL m703a(String r1) {
        return new URL(r1);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m704a(Context r0) {
        if (a(r0) < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public static boolean b(Context r4) {
        ConnectivityManager r0 = (ConnectivityManager) r4.getSystemService("connectivity");
        if (r0 != null) goto L5;
    L12:
        boolean r1 = false;
    L13:
        if (r1 == true) goto L15;
        return false;
    L15:
        if (c(r4) == false) goto L21;
        return true;
    L21:
        return false;
    L5:
        if (Build.VERSION.SDK_INT >= 23) goto L18;
        r1 = m704a(r4);
        goto L13
    L18:
        NetworkCapabilities r2 = r0.getNetworkCapabilities(androidx.work.impl.constraints.trackers.e.a(r0));     // Catch: Exception -> L10
        if (r2 == null) goto L12;
        r1 = r2.hasCapability(16);     // Catch: Exception -> L10
        goto L13
    }

    public static boolean c(Context r1) {
        NetworkInfo r2 = ((ConnectivityManager) r1.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Exception -> L4
    L5:
        if (r2 != null) goto L7;
    L9:
        return false;
    L7:
        if (r2.isConnected() == false) goto L9;
        return true;
    L4:
        r2 = null;
        goto L5
    }

    public static boolean d(Context r2) {
        ConnectivityManager r3 = (ConnectivityManager) r2.getSystemService("connectivity");     // Catch: Exception -> L13
        if (r3 != null) goto L6;
        return false;
    L6:
        NetworkInfo r4 = r3.getActiveNetworkInfo();     // Catch: Exception -> L13
        if (r4 != null) goto L10;
        return false;
    L10:
        if (1 != r4.getType()) goto L16;
        return true;
    L16:
        return false;
    L17:
        return false;
    }
}
