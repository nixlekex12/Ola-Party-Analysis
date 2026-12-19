package tv.athena.util.encode;

import android.text.TextUtils;
import com.inmobi.commons.core.configs.AdConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes12.dex */
public class b {
    private static String a(byte[] r2) {
        if (r2 != null) goto L6;
        return null;
    L6:
        return b(r2, 0, r2.length);
    }

    private static String b(byte[] r4, int r5, int r6) {
        if (r4 == null) goto L14;
        if (r5 < 0) goto L19;
        if (r6 < 0) goto L20;
        StringBuilder r0 = new StringBuilder(r6 * 2);
        int r7 = r6 + r5;
    L7:
        if (r5 >= r7) goto L13;
        String r1 = Integer.toHexString(r4[r5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        if (r1.length() != 1) goto L11;
        r1 = "0" + r1;
    L11:
        r0.append(r1);
        r5 = r5 + 1;
        goto L7
    L13:
        return r0.toString();
    L20:
        return null;
    L19:
        return null;
    L14:
        return null;
    }

    public static String c(String r2) {
        if (TextUtils.isEmpty(r2) == false) goto L10;
        return "";
    L10:
        return e(r2);
    L7:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.io.InputStream, java.security.DigestInputStream] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v9 */
    public static String d(File r5) throws IOException {
        String r0 = null;
        if (r5 != 0) goto L40;
    L39:
        return null;
    L40:
        if (r5.exists() == false) goto L39;
        MessageDigest r1 = MessageDigest.getInstance("MD5");     // Catch: Throwable -> L23 NoSuchAlgorithmException -> L25
        FileInputStream r2 = new FileInputStream(r5);     // Catch: Throwable -> L23 NoSuchAlgorithmException -> L25
        r5 = new DigestInputStream(r2, r1);     // Catch: Throwable -> L19 NoSuchAlgorithmException -> L21
    L42:
    L17:
        e = e;
    L27:
        e.printStackTrace();     // Catch: Throwable -> L33
        if (r2 == null) goto L30;
        r2.close();
    L30:
        if (r5 != 0) goto L16;
    L32:
        return r0;
    L16:
        r5.close();
    L12:
        if (r5.read(new byte[4096]) > 0) goto L12;
        r0 = a(r5.getMessageDigest().digest());     // Catch: NoSuchAlgorithmException -> L17 Throwable -> L33
        r2.close();
    L21:
        e = e;
        r5 = 0;
    L19:
        th = move-exception;
        th = th;
        r5 = 0;
    L34:
        if (r2 == null) goto L36;
        r2.close();
    L36:
        if (r5 == 0) goto L38;
        r5.close();
    L38:
        throw th;
    L25:
        e = e;
        r5 = 0;
        r2 = null;
    L23:
        th = move-exception;
        r2 = null;
        th = th;
        r5 = 0;
    L33:
        th = th;
        goto L34
    }

    public static String e(String r1) throws IOException {
        if (r1 != null) goto L4;
        return null;
    L4:
        if (r1.length() != 0) goto L7;
        return null;
    L7:
        return d(new File(r1));
    }

    public static String f(String r0) {
        if (r0 != null) goto L6;
        return null;
    L6:
        return g(r0.getBytes());
    }

    public static String g(byte[] r2) {
        if (r2 != null) goto L8;
        return null;
    L8:
        MessageDigest r1 = MessageDigest.getInstance("MD5");     // Catch: Throwable -> L7
        r1.update(r2);     // Catch: Throwable -> L7
        return a(r1.digest());
    L10:
        return null;
    }
}
