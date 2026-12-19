package com.facebook.ads.redexgen.X;

import android.os.Build;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Set;
import javax.net.ssl.HttpsURLConnection;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Rb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3590Rb {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 1);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A00 = new byte[]{4, 30, 0, 30, 3, 60, 39, 46, 66, 94, 11, 48, Utf8.REPLACEMENT_BYTE, 60, 50, 59, 126, 42, 49, 126, 56, 55, 48, 58, 126, 40, Utf8.REPLACEMENT_BYTE, 50, 55, 58, 126, 61, 59, 44, 42, 55, 56, 55, 61, Utf8.REPLACEMENT_BYTE, 42, 59, 126, 49, 44, 126, 46, 43, 60, 50, 55, 61, 126, 53, 59, 39, 112};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A03(HttpsURLConnection r6, Set<String> r7, Set<String> r8) throws Exception {
        String r5 = A00(5, 5, 110);
        if (Build.VERSION.SDK_INT != 15) goto L26;
        String r3 = Build.VERSION.RELEASE;
        if (A00(0, 5, 49).equals(r3) == false) goto L26;
        return;
    L26:
        Certificate[] r4 = r6.getServerCertificates();     // Catch: Exception -> L24
        int r9 = r4.length;     // Catch: Exception -> L24
        int r2 = 0;
    L8:
        if (r2 >= r9) goto L23;
        X509Certificate r1 = (X509Certificate) r4[r2];     // Catch: Exception -> L24
        String r0 = A01(r1.getEncoded(), r5);     // Catch: Exception -> L24
        if (r7 != null) goto L12;
    L14:
        String r10 = A01(r1.getPublicKey().getEncoded(), r5);     // Catch: Exception -> L24
        if (r8 == null) goto L19;
        if (r8.contains(r10) == false) goto L19;
        return;
    L19:
        r2 = r2 + 1;     // Catch: Exception -> L24
        goto L8
    L12:
        if (r7.contains(r0) == false) goto L14;
        return;
    L23:
        throw new CertificateException(A00(10, 47, 95));     // Catch: Exception -> L24
    L24:
        e = move-exception;
        throw e;
    }

    public static String A01(byte[] r1, String r2) throws NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance(r2);
        digest.reset();
        return Base64.encodeToString(digest.digest(r1), 0);
    }
}
