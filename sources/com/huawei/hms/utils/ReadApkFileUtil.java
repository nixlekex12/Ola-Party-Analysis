package com.huawei.hms.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.huawei.hms.api.ConnectionResult;
import com.huawei.hms.support.log.HMSLog;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import java.util.zip.ZipFile;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes4.dex */
public class ReadApkFileUtil {
    public static final String EMUI10_PK = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEAx4nUogUyMCmzHhaEb420yvpw9zBs+ETzE9Qm77bGxl1Iml9JEkBkNTsUWOstLgUBajNhV+BAMVBHKMEdzoQbL5kIHkTgUVM65yewd+5+BhrcB9OQ3LHp+0BN6aLKZh71T4WvsvHFhfhQpShuGWkRkSaVGLFTHxX70kpWLzeZ3RtqiEUNIufPR2SFCH6EmecJ+HdkmBOh603IblCpGxwSWse0fDI98wZBEmV88RFaiYEgyiezLlWvXzqIj6I/xuyd5nGAegjH2y3cmoDE6CubecoB1jf4KdgACXgdiQ4Oc63MfLGTor3l6RCqeUk4APAMtyhK83jc72W1sdXMd/sj2wIDAQAB";
    public static final String EMUI11_PK = "MIIBojANBgkqhkiG9w0BAQEFAAOCAY8AMIIBigKCAYEAqq2eRTMYr2JHLtvuZzfgPrgU8oatD4Rar9fOD7E00es2VhtB3vTyaT2BvYPUPA/nbkHRPak3EZX77CfWj9tzLgSHJE8XLk9C+2ESkdrxCDA6z7I8X+cBDnA05OlCJeZFjnUbjYB8SP8M3BttdrvqtVPxTkEJhchC7UXnMLaJ3kQ3ZPjN7ubjYzO4rv7EtEpqr2bX+qjnSLIZZuUXraxqfdBuhGDIYq62dNsqiyrhX1mfvA3+43N4ZIs3BdfSYII8BNFmFxf+gyf1aoq386R2kAjHcrfOOhjAbZh+R1OAGLWPCqi3E9nB8EsZkeoTW/oIP6pJvgL3bnxq+1viT2dmZyipMgcx/3N6FJqkd67j/sPMtPlHJuq8/s0silzs13jAw1WBV6tWHFkLGpkWGs8jp50wQtndtY8cCPl2XPGmdPN72agH+zsHuKqr/HOB2TuzzaO8rKlGIDQlzZcCSHB28nnvOyBVN9xzLkbYiLnHfd6bTwzNPeqjWrTnPwKyH3BPAgMBAAE=";
    public static final String KEY_SIGNATURE = "Signature:";
    public static final String KEY_SIGNATURE2 = "Signature2:";
    public static final String KEY_SIGNATURE3 = "Signature3:";
    public static final String a = "ReadApkFileUtil";
    public static String b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;

    public ReadApkFileUtil() {
    }

    public static String a(BufferedReader r6) throws IOException {
        if (r6 != null) goto L5;
        return null;
    L5:
        int r1 = r6.read();
        if (r1 != (-1)) goto L8;
        return null;
    L8:
        StringBuilder r0 = new StringBuilder(10);
    L9:
        if (r1 == (-1)) goto L18;
        char r2 = (char) r1;
        if (r2 == '\n') goto L18;
        if (r0.length() >= 4096) goto L17;
        r0.append(r2);
        r1 = r6.read();
        goto L9
    L17:
        throw new IOException("cert line is too long!");
    L18:
        String r7 = r0.toString();
        if (r7.isEmpty() == false) goto L21;
        return r7;
    L21:
        if (r7.endsWith("\r") == true) goto L23;
        return r7;
    L23:
        return r7.substring(0, r7.length() - 1);
    }

    public static String a(String r2) {
        if (r2 != null) goto L5;
        return "";
    L5:
        return Pattern.compile("\\s*|\t|\r|\n").matcher(r2).replaceAll("");
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static ArrayList<String> a(byte[] r5) {
        if (r5 != null) goto L7;
        String r6 = a;
        String r1 = "manifest is null！";
    L5:
        HMSLog.e(r6, r1);
        return null;
    L7:
        ArrayList<String> r2 = new ArrayList();
        ByteArrayInputStream r3 = new ByteArrayInputStream(r5);     // Catch: IOException -> L34
        BufferedReader r7 = new BufferedReader(new InputStreamReader(r3, StandardCharsets.UTF_8));     // Catch: Throwable -> L26
        if (a(r7, r2) == true) goto L15;
        r7.close();     // Catch: Throwable -> L26
        r3.close();     // Catch: IOException -> L34
        return null;
    L15:
        r7.close();     // Catch: Throwable -> L26
        r3.close();     // Catch: IOException -> L34
        return r2;
    L18:
        th = move-exception;
        throw th;     // Catch: Throwable -> L20
    L20:
        th = move-exception;
        r7.close();     // Catch: Throwable -> L23
    L25:
        throw th;     // Catch: Throwable -> L26
    L23:
        th = move-exception;
        th.addSuppressed(th);     // Catch: Throwable -> L26
    L26:
        th = move-exception;
        throw th;     // Catch: Throwable -> L28
    L28:
        th = move-exception;
        r3.close();     // Catch: Throwable -> L31
    L33:
        throw th;     // Catch: IOException -> L34
    L31:
        th = move-exception;
        th.addSuppressed(th);     // Catch: IOException -> L34
    L34:
        r6 = a;
        r1 = "getManifestLinesArrary IOException!";
        goto L5
    }

    public static boolean a() {
    L8:
        e = move-exception;
        HMSLog.i(a, "verifyMDMSignatureV1 MDM verify Exception!:" + e.getMessage());
        return false;
    L3:
        if (a(b("30820122300d06092a864886f70d01010105000382010f003082010a0282010100a3d269348ac59923f65e8111c337605e29a1d1bc54fa96c1445050dd14d8d63b10f9f0230bb87ef348183660bedcabfdec045e235ed96935799fcdb4af5c97717ff3b0954eaf1b723225b3a00f81cbd67ce6dc5a4c07f7741ad3bf1913a480c6e267ab1740f409edd2dc33c8b718a8e30e56d9a93f321723c1d0c9ea62115f996812ceef186954595e39a19b74245542c407f7dddb1d12e6eedcfc0bd7cd945ef7255ad0fc9e796258e0fb5e52a23013d15033a32b4071b65f3f924ae5c5761e22327b4d2ae60f4158a5eb15565ba079de29b81540f5fbb3be101a95357f367fc661d797074ff3826950029c52223e4594673a24a334cae62d63b838ba3df9770203010001"), a(f, "SHA-256"), b(b), "SHA256withRSA") == false) goto L6;
        HMSLog.i(a, "verifyMDMSignatureV1 verify successful!");     // Catch: Exception -> L8
        return true;
    L6:
        HMSLog.i(a, "verifyMDMSignatureV1 verify failure!");     // Catch: Exception -> L8
        return false;
    }

    public static boolean a(BufferedReader r4, ArrayList<String> r5) throws IOException {
        String r0 = a(r4);
        boolean r1 = false;
    L3:
        if (r0 == null) goto L16;
        if (r0.equals("Name: META-INF/HUAWEI.CER") == false) goto L13;
        r1 = true;
    L7:
        String r2 = a(r4);
        if (r2 == null) goto L13;
        if (r2.startsWith("Name:") == false) goto L7;
        r0 = r2;
    L13:
        if (r0.length() == 0) goto L15;
        r5.add(r0);
    L15:
        r0 = a(r4);
        goto L3
    L16:
        return r1;
    }

    public static boolean a(byte[] r2, byte[] r3, byte[] r4, String r5) throws Exception {
        Signature r6 = Signature.getInstance(r5);
        r6.initVerify(KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(r2)));
        r6.update(r3);
        return r6.verify(r4);
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static byte[] a(String r1, String r2) throws Exception {
        MessageDigest r3 = MessageDigest.getInstance(r2);
        r3.update(r1.getBytes(StandardCharsets.UTF_8.name()));
        return r3.digest();
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static byte[] a(ArrayList<String> r7) {
        ByteArrayOutputStream r0 = new ByteArrayOutputStream();
        BufferedWriter r1 = new BufferedWriter(new OutputStreamWriter(r0, StandardCharsets.UTF_8));
        Collections.sort(r7);     // Catch: Throwable -> L10 Exception -> L12
        int r2 = r7.size();     // Catch: Throwable -> L10 Exception -> L12
        int r4 = 0;
    L4:
        if (r4 >= r2) goto L8;
        String r5 = r7.get(r4);     // Catch: Throwable -> L10 Exception -> L12
        r1.write(r5, 0, r5.length());     // Catch: Throwable -> L10 Exception -> L12
        r1.write("\r\n", 0, 2);     // Catch: Throwable -> L10 Exception -> L12
        r4 = r4 + 1;     // Catch: Throwable -> L10 Exception -> L12
        goto L4
    L8:
        r1.flush();     // Catch: Throwable -> L10 Exception -> L12
    L14:
        IOUtils.closeQuietly(r0);
        IOUtils.closeQuietly(r1);
        return r0.toByteArray();
    L10:
        th = move-exception;
        IOUtils.closeQuietly(r0);
        IOUtils.closeQuietly(r1);
        throw th;
    L12:
        e = move-exception;
        HMSLog.i(a, "getManifestBytesbySorted Exception!" + e.getMessage());     // Catch: Throwable -> L10
        goto L14
    }

    public static byte[] a(ZipFile r1) {
        return a(r1, "META-INF/MANIFEST.MF");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0099: MOVE (r0 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:45:0x0098 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.BufferedOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.zip.ZipEntry] */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.io.BufferedInputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.io.InputStream] */
    public static byte[] a(ZipFile r7, String r8) {
        ?? r9 = r7.getEntry(r8);
        OutputStream r0 = null;
        if (r9 != 0) goto L55;
        return null;
    L55:
        r7 = r7.getInputStream(r9);     // Catch: Throwable -> L34 Exception -> L37
        if (r7 != 0) goto L51;
        IOUtils.closeQuietly(r7);
        IOUtils.closeQuietly(null);
        IOUtils.closeQuietly(null);
        IOUtils.closeQuietly(null);
        return null;
    L51:
        r9 = new BufferedInputStream(r7);     // Catch: Throwable -> L30 Exception -> L32
    L57:
        byte[] r2 = new byte[4096];     // Catch: Throwable -> L26 Exception -> L28
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();     // Catch: Throwable -> L26 Exception -> L28
        ?? r4 = new BufferedOutputStream(r3);     // Catch: Throwable -> L22 Exception -> L24
    L49:
        int r6 = r9.read(r2, 0, 4096);     // Catch: Exception -> L20 Throwable -> L44
    L15:
        if (r6 <= 0) goto L17;
        r4.write(r2, 0, r6);     // Catch: Exception -> L20 Throwable -> L44
        r6 = r9.read(r2, 0, 4096);     // Catch: Exception -> L20 Throwable -> L44
        goto L15
    L17:
        r4.flush();     // Catch: Exception -> L20 Throwable -> L44
        byte[] r1 = r3.toByteArray();     // Catch: Exception -> L20 Throwable -> L44
        IOUtils.closeQuietly(r7);
        IOUtils.closeQuietly(r9);
        IOUtils.closeQuietly(r3);
        IOUtils.closeQuietly(r4);
        return r1;
    L20:
        Exception e2 = e;
    L41:
        HMSLog.i(a, "getManifestBytes Exception!" + e2.getMessage());     // Catch: Throwable -> L44
        IOUtils.closeQuietly(r7);
        IOUtils.closeQuietly(r9);
        IOUtils.closeQuietly(r3);
        IOUtils.closeQuietly(r4);
        return null;
    L24:
        e2 = e;
        r4 = 0;
    L22:
        Throwable th = th;
    L46:
        IOUtils.closeQuietly(r7);
        IOUtils.closeQuietly(r9);
        IOUtils.closeQuietly(r3);
        IOUtils.closeQuietly(r0);
        throw th;
    L28:
        e2 = e;
        r3 = null;
        r7 = r7;
        r9 = r9;
    L40:
        r4 = r3;
    L26:
        th = th;
        r3 = null;
    L32:
        e = move-exception;
        e2 = e;
        ?? r10 = r7;
    L39:
        r9 = 0;
        r3 = null;
        r7 = r10;
    L30:
        Throwable th2 = th;
    L36:
        th = th2;
        r9 = 0;
        r3 = null;
        goto L46
    L37:
        e = move-exception;
        e2 = e;
        r10 = 0;
    L34:
        th = move-exception;
        th2 = th;
        r7 = 0;
    L44:
        th = move-exception;
        th = th;
        r0 = r4;
        goto L46
    }

    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static void b(byte[] r5) {
        if (r5 != null) goto L5;
        HMSLog.e(a, "manifest is null！");
        return;
    L5:
        StringBuffer r0 = new StringBuffer();
        BufferedReader r1 = null;
        b = null;
        c = null;
        d = null;
        ByteArrayInputStream r2 = new ByteArrayInputStream(r5);     // Catch: Throwable -> L33 Exception -> L35
    L50:
        BufferedReader r6 = new BufferedReader(new InputStreamReader(r2, StandardCharsets.UTF_8));     // Catch: Throwable -> L31 Exception -> L43
    L48:
        String r3 = a(r6);     // Catch: Throwable -> L28 Exception -> L30
        if (r3 == null) goto L26;
        if (r3.length() == 0) goto L48;
        if (r3.startsWith("ApkHash:") == false) goto L17;
        e = a(r3.substring(r3.indexOf(":") + 1));     // Catch: Throwable -> L28 Exception -> L30
    L17:
        if (r3.startsWith(KEY_SIGNATURE) == true) goto L18;
        if (r3.startsWith(KEY_SIGNATURE2) == true) goto L21;
        if (r3.startsWith(KEY_SIGNATURE3) == true) goto L24;
        r0.append(r3);     // Catch: Throwable -> L28 Exception -> L30
        r0.append("\r\n");     // Catch: Throwable -> L28 Exception -> L30
        goto L48
    L24:
        d = a(r3.substring(r3.indexOf(":") + 1));     // Catch: Throwable -> L28 Exception -> L30
        goto L48
    L21:
        c = a(r3.substring(r3.indexOf(":") + 1));     // Catch: Throwable -> L28 Exception -> L30
        goto L48
    L18:
        b = a(r3.substring(r3.indexOf(":") + 1));     // Catch: Throwable -> L28 Exception -> L30
        goto L48
    L26:
        f = r0.toString();     // Catch: Throwable -> L28 Exception -> L30
    L38:
        IOUtils.closeQuietly(r2);
        IOUtils.closeQuietly(r6);
        return;
    L30:
        r1 = r6;
    L28:
        Throwable th = th;
        r1 = r6;
    L41:
        IOUtils.closeQuietly(r2);
        IOUtils.closeQuietly(r1);
        throw th;
    L31:
        th = move-exception;
        th = th;
    L44:
        HMSLog.e(a, "loadApkCert Exception!");     // Catch: Throwable -> L40
        r6 = r1;
    L40:
        th = th;
    L35:
        r2 = null;
    L33:
        th = move-exception;
        th = th;
        r2 = null;
        goto L41
    }

    public static boolean b() {
    L9:
        e = move-exception;
        HMSLog.i(a, "verifyMDMSignatureV2 MDM verify Exception!:" + e.getMessage());
    L11:
        return false;
    L4:
        if (a(Base64.decode(EMUI10_PK, 0), a(f, "SHA-256"), b(c), "SHA256withRSA") == false) goto L7;
        HMSLog.i(a, "verifyMDMSignatureV2 verify successful!");     // Catch: Exception -> L9
        return true;
    L7:
        HMSLog.i(a, "verifyMDMSignatureV2 verify failure!");     // Catch: Exception -> L9
        goto L11
    }

    public static byte[] b(String r7) {
        int r1 = 0;
        if (TextUtils.isEmpty(r7) == true) goto L5;
        int r0 = r7.length();
        if ((r0 % 2) != 0) goto L9;
        int r2 = r0 / 2;
    L10:
        byte[] r3 = new byte[r2];
    L11:
        if (r1 >= r0) goto L17;
        int r4 = r1 + 1;
        if (r4 >= r0) goto L15;
        r3[r1 / 2] = (byte) ((Character.digit(r7.charAt(r1), 16) << 4) + Character.digit(r7.charAt(r4), 16));
    L16:
        r1 = r1 + 2;
        goto L11
    L15:
        r3[r1 / 2] = (byte) (Character.digit(r7.charAt(r1), 16) << 4);
        goto L16
    L17:
        return r3;
    L9:
        r2 = (r0 / 2) + 1;
        goto L10
    L5:
        return new byte[0];
    }

    public static String bytesToString(byte[] r6) {
        if (r6 != null) goto L5;
        return null;
    L5:
        char[] r0 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        char[] r1 = new char[r6.length * 2];
        int r2 = 0;
    L7:
        if (r2 >= r6.length) goto L10;
        int r3 = r6[r2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r4 = r2 * 2;
        r1[r4] = r0[r3 >>> 4];
        r1[r4 + 1] = r0[r3 & 15];
        r2 = r2 + 1;
        goto L7
    L10:
        return String.valueOf(r1);
    }

    public static boolean c() {
    L9:
        e = move-exception;
        HMSLog.i(a, "verifyMDMSignatureV3 MDM verify Exception!:" + e.getMessage());
    L11:
        return false;
    L4:
        if (a(Base64.decode(EMUI11_PK, 0), a(f, "SHA-384"), b(d), "SHA384withRSA") == false) goto L7;
        HMSLog.i(a, "verifyMDMSignatureV3 verify successful!");     // Catch: Exception -> L9
        return true;
    L7:
        HMSLog.i(a, "verifyMDMSignatureV3 verify failure!");     // Catch: Exception -> L9
        goto L11
    }

    public static boolean checkSignature() {
        if (d == null) goto L7;
        return c();
    L7:
        if (c == null) goto L11;
        return b();
    L11:
        if (b != null) goto L13;
        return false;
    L13:
        return a();
    }

    public static String getHmsPath(Context r2) {
        return r2.getPackageManager().getApplicationInfo("com.huawei.hwid", TJ.FLAG_FORCESSE3).sourceDir;
    L4:
        HMSLog.e(a, "HMS is not found!");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    @TargetApi(ConnectionResult.SERVICE_MISSING_PERMISSION)
    public static boolean isCertFound(String r6) {
        boolean r2 = false;
        ?? r3 = 0;
        StringBuilder r4 = null;
        ZipFile r5 = null;
        ZipFile r7 = new ZipFile(r6);     // Catch: Throwable -> L19 Exception -> L21
    L17:
        e = e;
        r5 = r7;
    L22:
        HMSLog.e(a, "isCertFound Exception!" + e.getMessage());     // Catch: Throwable -> L19
        r3 = r5;
        if (r5 != null) goto L38;
    L35:
        return r2;
    L38:
        r5.close();     // Catch: IOException -> L26
        r3 = r5;
    L26:
        e = move-exception;
        String r0 = a;
        StringBuilder r8 = new StringBuilder();
        r8.append("zipFile.close Exception!");
        r8.append(e.getMessage());
        HMSLog.e(r0, r8.toString());
        r3 = r8;
    L15:
        th = th;
        r3 = r7;
    L29:
        if (r3 != 0) goto L40;
    L34:
        throw th;
    L40:
        r3.close();     // Catch: IOException -> L32
    L32:
        e = move-exception;
        HMSLog.e(a, "zipFile.close Exception!" + e.getMessage());
        goto L34
    L5:
        if (r7.getEntry("META-INF/HUAWEI.CER") == null) goto L7;
        boolean r9 = true;
    L8:
        if (r9 == false) goto L42;
        b(a(r7, "META-INF/HUAWEI.CER"));     // Catch: Throwable -> L15 Exception -> L17
    L42:
        r7.close();     // Catch: IOException -> L12
    L14:
        r2 = r9;
        r3 = r4;
    L12:
        e = move-exception;
        String r10 = a;
        StringBuilder r11 = new StringBuilder();
        r11.append("zipFile.close Exception!");
        r11.append(e.getMessage());
        HMSLog.e(r10, r11.toString());
        r4 = r11;
        goto L14
    L7:
        r9 = false;
    L19:
        th = th;
    L21:
        e = e;
        goto L22
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.zip.ZipFile] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static boolean verifyApkHash(String r5) {
        ?? r1 = 0;
        ZipFile r2 = null;
        ZipFile r3 = new ZipFile(r5);     // Catch: Throwable -> L25 Exception -> L27
        byte[] r6 = a(r3);     // Catch: Throwable -> L21 Exception -> L23
        ArrayList<String> r4 = a(r6);     // Catch: Throwable -> L21 Exception -> L23
        if (r4 == null) goto L7;
        r6 = a(r4);     // Catch: Throwable -> L21 Exception -> L23
    L7:
        MessageDigest r7 = MessageDigest.getInstance("SHA-256");     // Catch: Throwable -> L21 Exception -> L23
        r7.update(r6);     // Catch: Throwable -> L21 Exception -> L23
        String r8 = bytesToString(r7.digest());     // Catch: Throwable -> L21 Exception -> L23
        String r9 = e;     // Catch: Throwable -> L21 Exception -> L23
        if (r9 == null) goto L53;
        if (r9.equals(r8) == false) goto L53;
        r3.close();     // Catch: Exception -> L14
    L16:
        return true;
    L14:
        e = move-exception;
        HMSLog.i(a, "close stream Exception!" + e.getMessage());
        goto L16
    L53:
        r3.close();     // Catch: Exception -> L19
        r1 = r9;
    L43:
        return false;
    L19:
        e = e;
        String r10 = a;
        StringBuilder r11 = new StringBuilder();
    L34:
        r11.append("close stream Exception!");
        r11.append(e.getMessage());
        HMSLog.i(r10, r11.toString());
        return false;
    L23:
        e = e;
        r2 = r3;
    L28:
        HMSLog.i(a, "verifyApkHash Exception!" + e.getMessage());     // Catch: Throwable -> L25
        r1 = r2;
        if (r2 == null) goto L43;
        r2.close();     // Catch: Exception -> L32
        r1 = r2;
    L32:
        e = e;
        r10 = a;
        r11 = new StringBuilder();
    L21:
        th = th;
        r1 = r3;
    L37:
        if (r1 != 0) goto L46;
    L42:
        throw th;
    L46:
        r1.close();     // Catch: Exception -> L40
    L40:
        e = move-exception;
        HMSLog.i(a, "close stream Exception!" + e.getMessage());
    L25:
        th = th;
    L27:
        e = e;
        goto L28
    }
}
