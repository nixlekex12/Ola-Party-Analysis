package com.pgl.ssdk;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.inmobi.commons.core.configs.AdConfig;
import com.pgl.ssdk.ces.out.DungeonFlag;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipException;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.pgl.ssdk.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public class C3988q {
    private static volatile String a = null;
    private static String b = null;
    private static String c = null;
    private static String d = null;
    private static int e = -1;
    private static long f = 0;
    private static long g = 0;
    private static volatile long h = -1;

    public static String a(RandomAccessFile r4) {
        MessageDigest r0 = MessageDigest.getInstance("MD5");     // Catch: Throwable -> L12
        byte[] r1 = new byte[1048576];     // Catch: Throwable -> L12
    L3:
        int r2 = r4.read(r1);     // Catch: Throwable -> L12
        if (r2 == (-1)) goto L6;
        r0.update(r1, 0, r2);     // Catch: Throwable -> L12
        goto L3
    L6:
        String r5 = new BigInteger(1, r0.digest()).toString(16);     // Catch: Throwable -> L12
    L7:
        if (r5.length() >= 32) goto L11;
        r5 = "0".concat(r5);     // Catch: Throwable -> L12
        goto L7
    L11:
        return r5;
    L12:
        return "";
    }

    @DungeonFlag
    private static Certificate a(File r10) {
        ZipInputStream r0 = null;
        RandomAccessFile r1 = new RandomAccessFile(r10, "r");     // Catch: Throwable -> L12 C3976e -> L15
        long r7 = r1.length();     // Catch: Throwable -> L10 C3976e -> L11
        FileChannel r4 = r1.getChannel();     // Catch: Throwable -> L10 C3976e -> L11
        r4.getClass();
        C3981j r2 = new C3981j(r4, 0, r7);     // Catch: Throwable -> L10 C3976e -> L11
        List<Certificate> r3 = C3980i.a(r2, AbstractC3974c.a(r2));     // Catch: Throwable -> L10 C3976e -> L11
        r1.close();     // Catch: IOException -> L9
    L21:
        if (r3 != null) goto L23;
    L91:
        CertificateFactory r5 = CertificateFactory.getInstance("X.509");     // Catch: CertificateException -> L27
    L28:
        if (r5 != null) goto L113;
        r3 = null;
    L76:
        if (r3 != null) goto L78;
    L81:
        return null;
    L78:
        if (r3.isEmpty() == true) goto L81;
        return r3.get(0);
    L113:
        FileInputStream r6 = new FileInputStream(r10);     // Catch: Throwable -> L57 IOException -> L66
        ZipInputStream r11 = new ZipInputStream(r6);     // Catch: Throwable -> L54 IOException -> L56
        ArrayList r8 = new ArrayList();     // Catch: Throwable -> L51 IOException -> L53
    L104:
        ZipEntry r9 = r11.getNextEntry();     // Catch: IOException -> L50 Throwable -> L51
        if (r9 == null) goto L47;
        String r12 = r9.getName();     // Catch: IOException -> L50 Throwable -> L51
        if (r12.startsWith("META-INF/") == false) goto L104;
        if (r12.endsWith(".RSA") == false) goto L40;
    L95:
        r8.addAll(r5.generateCertificates(r11));     // Catch: CertificateException -> L82 IOException -> L50 Throwable -> L51
        goto L104
    L40:
        if (r12.endsWith(".DSA") == true) goto L95;
        if (r12.endsWith(".EC") == true) goto L95;
        r11.closeEntry();     // Catch: IOException -> L50 Throwable -> L51
        goto L104
    L47:
        r11.close();     // Catch: IOException -> L50 Throwable -> L51
        goto L67
    L97:
        r11.close();     // Catch: IOException -> L83
    L93:
        r6.close();     // Catch: IOException -> L74
    L75:
        r3 = r8;
    L67:
        if (r11 != null) goto L99;
    L71:
        if (r6 == null) goto L75;
    L99:
        r11.close();     // Catch: IOException -> L70
    L51:
        th = move-exception;
        r0 = r11;
        th = th;
    L59:
        if (r0 != null) goto L89;
    L63:
        if (r6 == null) goto L122;
        r6.close();     // Catch: IOException -> L84
        throw th;
    L123:
        throw th;
    L122:
        throw th;
    L89:
        r0.close();     // Catch: IOException -> L62
    L53:
        r8 = null;
        goto L67
    L56:
        r11 = null;
        r8 = null;
    L54:
        th = th;
        goto L59
    L66:
        r11 = null;
        r6 = null;
        r8 = null;
    L57:
        th = th;
        r6 = null;
    L27:
        r5 = null;
        goto L28
    L23:
        if (r3.isEmpty() == true) goto L91;
    L16:
        if (r1 != null) goto L85;
    L20:
        r3 = null;
    L85:
        r1.close();     // Catch: IOException -> L19
    L13:
        if (r1 == null) goto L20;
    L15:
        r1 = null;
    L12:
        r1 = null;
        goto L13
    }

    public static void a() {
        SharedPreferences r0 = L.a(C3992v.b());
        if (r0 != null) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(a) == true) goto L8;
        r0.edit().putString("sa", a).apply();
    L8:
        if (TextUtils.isEmpty(c) == true) goto L11;
        r0.edit().putString("md5", c).apply();
    L11:
        if (TextUtils.isEmpty(b) == true) goto L14;
        r0.edit().putString("sj", b).apply();
    L14:
        if (f == 0) goto L17;
        r0.edit().putLong("as", f).apply();
    L17:
        if (g == 0) goto L20;
        r0.edit().putLong("ds", g).apply();
    L20:
        if (h == (-1)) goto L23;
        r0.edit().putLong("mt", h).apply();
    L23:
        if (e == (-1)) goto L26;
        r0.edit().putInt("cpc", e).apply();
    L26:
        if (TextUtils.isEmpty(d) == true) goto L30;
        r0.edit().putString("ap", d).apply();
        return;
    }

    public static void a(File r8, boolean r9) {
        RandomAccessFile r0 = null;
        RandomAccessFile r1 = new RandomAccessFile(r8, "r");     // Catch: Throwable -> L25 IOException -> L29 FileNotFoundException -> L32
    L24:
        r0 = r1;
    L23:
        r0 = r1;
    L21:
        th = th;
        r0 = r1;
    L26:
        if (r0 != null) goto L44;
    L28:
        throw th;
    L44:
        r0.close();     // Catch: IOException -> L39
        goto L28
    L5:
        if (TextUtils.isEmpty(a) == false) goto L12;
        a(a(r8));     // Catch: Throwable -> L21 IOException -> L23 FileNotFoundException -> L24
        if (r9 == false) goto L12;
        a();     // Catch: Throwable -> L21 IOException -> L23 FileNotFoundException -> L24
        r1.close();     // Catch: IOException -> L37
        return;
    L49:
        return;
    L12:
        if (TextUtils.isEmpty(c) == false) goto L15;
        c = a(r1);     // Catch: Throwable -> L21 IOException -> L23 FileNotFoundException -> L24
    L15:
        if (f != 0) goto L18;
        f = r1.length() / 1024;     // Catch: Throwable -> L21 IOException -> L23 FileNotFoundException -> L24
    L18:
        if (g != 0) goto L40;
        g = b(r8);     // Catch: Throwable -> L21 IOException -> L23 FileNotFoundException -> L24
    L40:
        r1.close();     // Catch: IOException -> L38
        return;
    L52:
        return;
    L25:
        th = th;
    L33:
        if (r0 == null) goto L51;
    L31:
        r1 = r0;
        goto L40
    L51:
        return;
    L30:
        if (r0 != null) goto L31;
    }

    @DungeonFlag
    private static void a(Certificate r8) {
        if (r8 == null) goto L17;
        byte[] r0 = r8.getEncoded();     // Catch: Throwable -> L9
        byte[] r1 = MessageDigest.getInstance("SHA1").digest(r0);     // Catch: Throwable -> L9
        StringBuilder r2 = new StringBuilder();     // Catch: Throwable -> L9
        int r3 = r1.length;     // Catch: Throwable -> L9
        int r4 = 0;
    L5:
        if (r4 >= r3) goto L7;
        r2.append(Integer.toHexString((r1[r4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | 256).substring(1, 3).toUpperCase());     // Catch: Throwable -> L9
        r2.append(":");     // Catch: Throwable -> L9
        r4 = r4 + 1;     // Catch: Throwable -> L9
        goto L5
    L7:
        a = r2.substring(0, r2.length() - 1);     // Catch: Throwable -> L9
    L11:
        if ((r8 instanceof X509Certificate) == false) goto L18;
        b = String.valueOf(((X509Certificate) r8).getSubjectDN());
        return;
    L18:
        return;
    }

    public static long b(File r7) {
        ZipFile r0 = null;
        ZipFile r1 = new ZipFile(r7);     // Catch: Throwable -> L21 IOException -> L25 ZipException -> L29
        int r2 = 0;
        int r3 = 0;
    L5:
        if (r2 != 0) goto L9;
        String r4 = "classes.dex";
    L45:
        ZipEntry r5 = r1.getEntry(r4);     // Catch: Throwable -> L17 IOException -> L19 ZipException -> L20
        if (r5 == null) goto L13;
        r3 = (int) (((long) r3) + r5.getSize());     // Catch: Throwable -> L17 IOException -> L19 ZipException -> L20
        r2 = r2 + 1;     // Catch: Throwable -> L17 IOException -> L19 ZipException -> L20
        goto L5
    L13:
        long r6 = r3 / 1000;     // Catch: Throwable -> L17 IOException -> L19 ZipException -> L20
        r1.close();     // Catch: IOException -> L34
    L16:
        return r6;
    L20:
        r0 = r1;
    L19:
        r0 = r1;
    L17:
        th = th;
        r0 = r1;
    L22:
        if (r0 != null) goto L37;
    L24:
        throw th;
    L37:
        r0.close();     // Catch: IOException -> L35
        goto L24
    L9:
        r4 = String.format(Locale.getDefault(), "classes%d.dex", new Object[]{Integer.valueOf(r2)});     // Catch: Throwable -> L17 IOException -> L19 ZipException -> L20
        goto L45
    L21:
        th = th;
    L30:
        if (r0 == null) goto L48;
    L41:
        r0.close();     // Catch: IOException -> L36
        return 0;
    L50:
        return 0;
    L48:
        return 0;
    L26:
        if (r0 != null) goto L41;
        return 0;
    }

    public static String b() {
        if (TextUtils.isEmpty(a) == false) goto L5;
    L8:
        SharedPreferences r0 = L.a(C3992v.b());
        long r6 = -1;
        if (r0 == null) goto L11;
        r6 = r0.getLong("mt", -1);
        String r9 = r0.getString("sa", null);
        String r10 = r0.getString("sj", null);
        String r11 = r0.getString("md5", null);
        long r12 = r0.getLong("as", 0);
        long r14 = r0.getLong("ds", 0);
        int r3 = r0.getInt("cpc", -1);
        String r1 = r0.getString("ap", null);
    L12:
        String r4 = c();
        if (r4 != null) goto L15;
        return null;
    L15:
        File r5 = new File(r4);
        Object[] r2 = (Object[]) com.pgl.ssdk.ces.a.meta(158, C3992v.b(), r4);
        Integer r8 = (Integer) r2[0];
        String r7 = (String) r2[1];
        long r16 = r5.lastModified();
        if (r16 != r6) goto L21;
        if (r9 == null) goto L21;
        if (r3 == (-1)) goto L21;
        a = r9;
        b = r10;
        f = r12;
        g = r14;
        c = r11;
        e = r3;
        d = r1;
    L27:
        JSONObject r13 = new JSONObject();
    L60:
        return null;
    L29:
        if (TextUtils.isEmpty(a) == true) goto L33;
        r13.put("sign", a);     // Catch: JSONException -> L60
    L33:
        if (TextUtils.isEmpty(b) == true) goto L37;
        r13.put("subject", b);     // Catch: JSONException -> L60
    L37:
        if (TextUtils.isEmpty(c) == true) goto L40;
        r13.put("md5", c);     // Catch: JSONException -> L60
    L40:
        if (TextUtils.isEmpty(d) == false) goto L42;
    L43:
        long r15 = f;     // Catch: JSONException -> L60
        if (r15 != 0) goto L47;
    L48:
        long r17 = g;     // Catch: JSONException -> L60
        if (r17 != 0) goto L52;
    L53:
        int r18 = e;     // Catch: JSONException -> L60
        if (r18 != (-1)) goto L57;
    L58:
        return r13.toString();
    L57:
        r13.put("code", r18);     // Catch: JSONException -> L60
        goto L58
    L52:
        r13.put("dexSize", r17);     // Catch: JSONException -> L60
        goto L53
    L47:
        r13.put("apkSize", r15);     // Catch: JSONException -> L60
        goto L48
    L42:
        r13.put("path", d);     // Catch: JSONException -> L60
    L21:
        h = r16;
        if (r7 == null) goto L24;
        d = r7;
    L24:
        if (r8 == null) goto L26;
        e = r8.intValue();
    L26:
        a(r5, false);
        a();
        goto L27
    L11:
        r1 = null;
        r9 = null;
        r10 = null;
        r11 = null;
        r3 = 0;
        r12 = 0;
        r14 = 0;
        goto L12
    L5:
        if (TextUtils.isEmpty(c) == true) goto L8;
        if (e != (-1)) goto L27;
        goto L8
    }

    public static String c() {
        if (C3992v.b() != null) goto L5;
        return null;
    L5:
        String r0 = C3992v.b().getPackageCodePath();
        if (TextUtils.isEmpty(r0) == false) goto L8;
        return null;
    L8:
        File r2 = new File(r0);
        if (r2.exists() == true) goto L11;
    L13:
        return null;
    L11:
        if (r2.canRead() == false) goto L13;
        return r0;
    }

    public static String d() {
        if (TextUtils.isEmpty(a) == false) goto L5;
        SharedPreferences r0 = L.a(C3992v.b());
        long r1 = -1;
        if (r0 == null) goto L9;
        r1 = r0.getLong("mt", -1);
        String r2 = r0.getString("sa", null);
    L10:
        String r4 = c();
        if (TextUtils.isEmpty(r4) == false) goto L13;
        return null;
    L13:
        File r3 = new File(r4);
        long r5 = r3.lastModified();
        if (r5 != r1) goto L18;
        if (r2 == null) goto L18;
        a = r2;
        return r2;
    L18:
        h = r5;
        a(r3, true);
        a();
        return a;
    L9:
        r2 = null;
        goto L10
    L5:
        return a;
    }
}
