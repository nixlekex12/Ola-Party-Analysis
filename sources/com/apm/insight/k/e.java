package com.apm.insight.k;

import android.text.TextUtils;
import com.apm.insight.Npth;
import com.apm.insight.l.q;
import com.applovin.mediation.MaxErrorCodes;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.appbase.kvo.UserInfoKS;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.Deflater;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import okio.Segment;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {
    public static boolean a;
    private static h b;

    public static final enum a extends Enum<a> {
        public static final a a = null;
        public static final a b = null;
        public static final a c = null;
        private static final /* synthetic */ a[] e = null;
        final int d;

        static {
            a r0 = new a("NONE", 0, 0);
            a = r0;
            a r1 = new a("GZIP", 1, 1);
            b = r1;
            a r3 = new a("DEFLATER", 2, 2);
            c = r3;
            e = new a[]{r0, r1, r3};
        }

        private a(String r1, int r2, int r3) {
            super(r1, r2);
            this.d = r3;
        }

        public static a valueOf(String r1) {
            return (a) Enum.valueOf(a.class, r1);
        }

        public static a[] values() {
            return (a[]) e.clone();
        }
    }

    public static final enum b extends Enum<b> {
        public static final b a = null;
        public static final b b = null;
        public static final b c = null;
        public static final b d = null;
        public static final b e = null;
        public static final b f = null;
        public static final b g = null;
        public static final b h = null;
        public static final b i = null;
        public static final b j = null;
        public static final b k = null;
        private static final /* synthetic */ b[] m = null;
        final int l;

        static {
            b r0 = new b("NONE", 0, 0);
            a = r0;
            b r1 = new b("MOBILE", 1, 1);
            b = r1;
            b r3 = new b("MOBILE_2G", 2, 2);
            c = r3;
            b r5 = new b("MOBILE_3G", 3, 3);
            d = r5;
            b r7 = new b("WIFI", 4, 4);
            e = r7;
            b r9 = new b("MOBILE_4G", 5, 5);
            f = r9;
            b r11 = new b("MOBILE_5G", 6, 6);
            g = r11;
            b r13 = new b("WIFI_24GHZ", 7, 7);
            h = r13;
            b r15 = new b("WIFI_5GHZ", 8, 8);
            i = r15;
            b r14 = new b("MOBILE_3G_H", 9, 9);
            j = r14;
            b r12 = new b("MOBILE_3G_HP", 10, 10);
            k = r12;
            m = new b[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12};
        }

        private b(String r1, int r2, int r3) {
            super(r1, r2);
            this.l = r3;
        }

        public static b valueOf(String r1) {
            return (b) Enum.valueOf(b.class, r1);
        }

        public static b[] values() {
            return (b[]) m.clone();
        }
    }

    static {
    }

    public static l a(long r7, String r9, byte[] r10, a r11, String r12, boolean r13) {
        if (Npth.isStopUpload() == true) goto L5;
        if (r9 == null) goto L8;
        if (r10 != null) goto L11;
        r10 = new byte[0];
    L11:
        int r8 = r10.length;
        String r14 = null;
        if (a.b != r11) goto L16;
        if (r8 <= 128) goto L16;
        r10 = b(r10);
        r14 = "gzip";
    L19:
        String r3 = r14;
        byte[] r1 = r10;
        if (r1 == null) goto L22;
        if (r13 == false) goto L39;
        byte[] r15 = com.apm.insight.i.i().getEncryptImpl().a(r1);
        if (r15 == null) goto L37;
        if (TextUtils.isEmpty(new URL(r9).getQuery()) == false) goto L31;
        String r16 = "?";
        if (r9.endsWith("?") == true) goto L35;
        StringBuilder r17 = new StringBuilder();
    L34:
        r17.append(r9);
        r17.append(r16);
        r9 = r17.toString();
    L35:
        r9 = r9 + "tt_data=a";
        r12 = "application/octet-stream;tt-data=a";
        r1 = r15;
        goto L37
    L31:
        r16 = ContainerUtils.FIELD_DELIMITER;
        if (r9.endsWith(ContainerUtils.FIELD_DELIMITER) == true) goto L35;
        r17 = new StringBuilder();
    L37:
        return a(r9, r1, r12, r3, "POST", true, true);
    L39:
        return a(r9, r1, r12, r3, "POST", true, false);
    L22:
        return new l(202);
    L16:
        if (a.c != r11) goto L19;
        if (r8 <= 128) goto L19;
        r10 = a(r10);
        r14 = "deflate";
        goto L19
    L8:
        return new l(201);
    L5:
        return new l(201);
    }

    public static l a(String r1, String r2) {
        return a(r1, r2, b());
    }

    public static l a(String r8, String r9, boolean r10) {
    L11:
        th = move-exception;
        q.b(th);
        return new l(207, th);
    L3:
        if (TextUtils.isEmpty(r9) == true) goto L10;
        if (TextUtils.isEmpty(r8) == true) goto L10;
        return a(2097152, r8, r9.getBytes(), a.b, "application/json; charset=utf-8", r10);
    L10:
        return new l(201);
    }

    public static l a(String r0, String r1, File... r2) {
        return b(r0, r1, r2);
    }

    private static l a(String r0, byte[] r1, String r2, String r3, String r4, boolean r5, boolean r6) {
        return b(r0, r1, r2, r3, r4, r5, r6);
    }

    private static String a(String r5, Map r6) {
        if (TextUtils.isDigitsOnly(r5) == true) goto L31;
        if (r6 != null) goto L6;
        return r5;
    L6:
        if (r6.isEmpty() == true) goto L33;
        StringBuilder r1 = new StringBuilder(r5);
        if (r5.contains("?") == true) goto L24;
        r1.append("?");
    L24:
        Iterator r7 = r6.entrySet().iterator();     // Catch: Exception -> L23
    L12:
        if (r7.hasNext() == false) goto L22;
        Map.Entry r3 = (Map.Entry) r7.next();     // Catch: Exception -> L23
        if (r3.getValue() == null) goto L12;
        if (r1.toString().endsWith("?") == true) goto L19;
        r1.append(ContainerUtils.FIELD_DELIMITER);     // Catch: Exception -> L23
    L19:
        r1.append(d(r3.getKey().toString(), "UTF-8"));     // Catch: Exception -> L23
        r1.append(ContainerUtils.KEY_VALUE_DELIMITER);     // Catch: Exception -> L23
        r1.append(d(r3.getValue().toString(), "UTF-8"));     // Catch: Exception -> L23
        goto L12
    L22:
        return r1.toString();
    L34:
        return r5;
    L33:
        return r5;
    L31:
        return r5;
    }

    public static void a(h r0) {
        b = r0;
    }

    public static boolean a() {
        return true;
    }

    public static boolean a(String r3, String r4, String r5, String r6, List<String> r7) {
        if (Npth.isStopUpload() == false) goto L24;
        return false;
    L24:
        j r0 = new j(r3, "UTF-8", false);     // Catch: IOException -> L18
        r0.a("aid", r4);     // Catch: IOException -> L18
        r0.a("device_id", r5);     // Catch: IOException -> L18
        r0.a("os", "Android");     // Catch: IOException -> L18
        r0.a("process_name", r6);     // Catch: IOException -> L18
        Iterator<String> r8 = r7.iterator();     // Catch: IOException -> L18
    L7:
        if (r8.hasNext() == false) goto L22;
        File r9 = new File(r8.next());     // Catch: IOException -> L18
        if (r9.exists() == false) goto L7;
        HashMap r10 = new HashMap();     // Catch: IOException -> L18
        r10.put("logtype", "alog");     // Catch: IOException -> L18
        r10.put(UserInfoKS.kvo_scene, "Crash");     // Catch: IOException -> L18
        r0.a(r9.getName(), r9, r10);     // Catch: IOException -> L18
        goto L7
    L22:
        goto L17
    L14:
        if (new JSONObject(r0.a()).optInt("errno", -1) != 200) goto L17;
        return true;
    L17:
        return false;
    L18:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    private static byte[] a(InputStream r4) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        byte[] r1 = new byte[Segment.SIZE];
    L3:
        int r3 = r4.read(r1);
        if ((-1) == r3) goto L6;
        r0.write(r1, 0, r3);
        goto L3
    L6:
        r4.close();
        byte[] r5 = r0.toByteArray();     // Catch: Throwable -> L10
        com.apm.insight.l.k.a(r0);
        return r5;
    L10:
        th = move-exception;
        com.apm.insight.l.k.a(r0);
        throw th;
    }

    public static byte[] a(String r7, Map<String, String> r8, byte[] r9) {
        return a(2097152, a(r7, r8), r9, a.b, "application/json; charset=utf-8", false).b();
    L5:
        e = move-exception;
        e.printStackTrace();
        return null;
    }

    private static byte[] a(byte[] r4) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream(Segment.SIZE);
        Deflater r2 = new Deflater();
        r2.setInput(r4);
        r2.finish();
        byte[] r5 = new byte[Segment.SIZE];
    L4:
        if (r2.finished() == true) goto L6;
        r0.write(r5, 0, r2.deflate(r5));
        goto L4
    L6:
        r2.end();
        return r0.toByteArray();
    }

    public static l b(String r1, String r2) {
        return a(r1, r2, a());
    }

    public static l b(String r3, String r4, File... r5) {
        if (Npth.isStopUpload() == true) goto L5;
        j r0 = new j(c(r3, "have_dump=true&encrypt=true"), "UTF-8", true);     // Catch: IOException -> L13
        r0.a("json", r4, true);     // Catch: IOException -> L13
        r0.a("file", r5);     // Catch: IOException -> L13
        return new l(0, new JSONObject(r0.a()));
    L10:
        e = move-exception;
        return new l(0, e);
    L13:
        e = move-exception;
        e.printStackTrace();
        return new l(207);
    L5:
        return new l(201);
    }

    private static l b(String r3, byte[] r4, String r5, String r6, String r7, boolean r8, boolean r9) {
        HttpURLConnection r0 = null;
        GZIPInputStream r1 = null;
        h r2 = b;     // Catch: Throwable -> L58
        if (r2 != null) goto L81;
    L6:
        HttpURLConnection r10 = (HttpURLConnection) new URL(r3).openConnection();     // Catch: Throwable -> L58
        if (r8 == true) goto L9;
        r10.setDoOutput(false);     // Catch: Throwable -> L56
    L11:
        if (r5 == null) goto L13;
        r10.setRequestProperty("Content-Type", r5);     // Catch: Throwable -> L56
    L13:
        if (r6 == null) goto L15;
        r10.setRequestProperty("Content-Encoding", r6);     // Catch: Throwable -> L56
    L15:
        r10.setRequestProperty("Accept-Encoding", "gzip");     // Catch: Throwable -> L56
        if (r7 == null) goto L55;
        r10.setRequestMethod(r7);     // Catch: Throwable -> L56
        if (r4 != null) goto L20;
    L30:
        int r11 = r10.getResponseCode();     // Catch: Throwable -> L56
        if (r11 != 200) goto L50;
        InputStream r12 = r10.getInputStream();     // Catch: Throwable -> L56
    L48:
        th = move-exception;
        r0 = r10;
        InputStream r13 = r12;
        th = th;
    L92:
        q.a(th);     // Catch: Throwable -> L65
        l r14 = new l(207, th);     // Catch: Throwable -> L65
        if (r0 != null) goto L79;
    L63:
        com.apm.insight.l.k.a(r13);
        return r14;
    L79:
        r0.disconnect();     // Catch: Exception -> L72
    L65:
        th = move-exception;
        if (r0 != null) goto L85;
    L68:
        com.apm.insight.l.k.a(r13);
        throw th;
    L85:
        r0.disconnect();     // Catch: Exception -> L73
        goto L68
    L34:
        if ("gzip".equalsIgnoreCase(r10.getContentEncoding()) == true) goto L96;
        byte[] r15 = a(r12);     // Catch: Throwable -> L48
    L44:
        l r16 = c(r15);     // Catch: Throwable -> L48
        r10.disconnect();     // Catch: Exception -> L71
    L46:
        com.apm.insight.l.k.a(r12);
        return r16;
    L96:
        GZIPInputStream r17 = new GZIPInputStream(r12);     // Catch: Throwable -> L40
        r15 = a(r17);     // Catch: Throwable -> L38
        com.apm.insight.l.k.a(r17);     // Catch: Throwable -> L48
    L38:
        th = th;
        r1 = r17;
    L41:
        com.apm.insight.l.k.a(r1);     // Catch: Throwable -> L48
        throw th;     // Catch: Throwable -> L48
    L40:
        th = th;
        goto L41
    L50:
        l r18 = new l(206, "http response code " + r11);     // Catch: Throwable -> L56
        r10.disconnect();     // Catch: Exception -> L74
    L52:
        com.apm.insight.l.k.a(null);
        return r18;
    L20:
        if (r4.length <= 0) goto L30;
        DataOutputStream r19 = new DataOutputStream(r10.getOutputStream());     // Catch: Throwable -> L26
        r19.write(r4);     // Catch: Throwable -> L24
        r19.flush();     // Catch: Throwable -> L24
        com.apm.insight.l.k.a(r19);     // Catch: Throwable -> L56
    L24:
        th = th;
    L28:
        com.apm.insight.l.k.a(r19);     // Catch: Throwable -> L56
        throw th;     // Catch: Throwable -> L56
    L26:
        th = th;
        r19 = null;
        goto L28
    L55:
        throw new IllegalArgumentException("request method is not null");     // Catch: Throwable -> L56
    L9:
        r10.setDoOutput(true);     // Catch: Throwable -> L56
    L56:
        th = th;
        r0 = r10;
        r13 = null;
        goto L92
    L81:
        r3 = r2.a(r3, r4);     // Catch: Throwable -> L70
    L58:
        th = th;
        r13 = null;
        goto L92
    }

    public static boolean b() {
        return true;
    }

    private static byte[] b(byte[] r2) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream(Segment.SIZE);
        GZIPOutputStream r1 = new GZIPOutputStream(r0);
        r1.write(r2);     // Catch: Throwable -> L6
        r1.close();
        return r0.toByteArray();
    L6:
        th = move-exception;
        q.b(th);     // Catch: Throwable -> L10
        r1.close();
        return null;
    L10:
        th = move-exception;
        r1.close();
        throw th;
    }

    private static l c(byte[] r2) {
        return new l(MaxErrorCodes.NO_FILL, r2);
    }

    public static String c() {
        return com.apm.insight.i.i().getJavaCrashUploadUrl();
    }

    private static String c(String r3, String r4) {
        if (TextUtils.isEmpty(new URL(r3).getQuery()) == false) goto L9;
        if (r3.endsWith("?") == true) goto L11;
        r3 = r3 + "?";     // Catch: Throwable -> L13
    L11:
        return r3 + r4;
    L9:
        if (r3.endsWith(ContainerUtils.FIELD_DELIMITER) == true) goto L11;
        r3 = r3 + ContainerUtils.FIELD_DELIMITER;     // Catch: Throwable -> L13
    L16:
        return r3;
    }

    public static String d() {
        return com.apm.insight.i.i().getAlogUploadUrl();
    }

    private static String d(String r0, String r1) {
        if (r1 != null) goto L10;
        r1 = "UTF-8";
    L10:
        return URLEncoder.encode(r0, r1);
    L7:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public static String e() {
        return com.apm.insight.i.i().getLaunchCrashUploadUrl();
    }

    public static String f() {
        return com.apm.insight.i.i().getExceptionUploadUrl();
    }

    public static String g() {
        return com.apm.insight.i.i().getNativeCrashUploadUrl();
    }
}
