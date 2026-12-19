package com.huawei.secure.android.common.ssl;

import android.os.Build;
import com.huawei.secure.android.common.ssl.util.g;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes4.dex */
public abstract class SSLUtil {
    private static final String[] f = null;
    private static final String[] g = null;
    private static final String[] h = null;

    static {
        f = new String[]{"TLS_DHE_DSS_WITH_AES_128_CBC_SHA", "TLS_DHE_RSA_WITH_AES_128_CBC_SHA", "TLS_DHE_DSS_WITH_AES_256_CBC_SHA", "TLS_DHE_RSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", "TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA"};
        g = new String[]{"TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", "TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", "TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", "TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", "TLS_DHE_DSS_WITH_AES_256_GCM_SHA384"};
        h = new String[]{"TLS_RSA", "CBC", "TEA", "SHA0", "MD2", "MD4", "RIPEMD", "NULL", "RC4", "DES", "DESX", "DES40", "RC2", "MD5", "ANON", "TLS_EMPTY_RENEGOTIATION_INFO_SCSV"};
    }

    public SSLUtil() {
    }

    public static String[] getEnabledCipherSuites(SSLSocket r0) {
        return r0.getEnabledCipherSuites();
    }

    public static String[] getEnabledProtocols(SSLSocket r0) {
        return r0.getEnabledProtocols();
    }

    public static void printTLSAndCipher(SSLSocket r8) {
        String[] r0 = r8.getEnabledProtocols();
        int r1 = r0.length;
        int r2 = 0;
        int r3 = 0;
    L4:
        if (r3 >= r1) goto L6;
        g.c("SSLUtil", "new enable protocols is : " + r0[r3]);
        r3 = r3 + 1;
        goto L4
    L6:
        String[] r9 = r8.getEnabledCipherSuites();
        int r4 = r9.length;
    L7:
        if (r2 >= r4) goto L9;
        g.c("SSLUtil", "new cipher suites is : " + r9[r2]);
        r2 = r2 + 1;
        goto L7
    }

    public static boolean setBlackListCipherSuites(SSLSocket r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return setBlackListCipherSuites(r1, h);
    }

    public static boolean setBlackListCipherSuites(SSLSocket r12, String[] r13) {
        if (r12 != null) goto L5;
        return false;
    L5:
        String[] r1 = r12.getEnabledCipherSuites();
        ArrayList r2 = new ArrayList();
        int r3 = r1.length;
        int r4 = 0;
    L6:
        boolean r5 = true;
        if (r4 >= r3) goto L19;
        String r6 = r1[r4];
        String r7 = r6.toUpperCase(Locale.ENGLISH);
        int r8 = r13.length;
        int r9 = 0;
    L9:
        if (r9 >= r8) goto L14;
        if (r7.contains(r13[r9].toUpperCase(Locale.ENGLISH)) == true) goto L15;
        r9 = r9 + 1;
    L15:
        if (r5 == true) goto L17;
        r2.add(r6);
    L17:
        r4 = r4 + 1;
        goto L6
    L14:
        r5 = false;
        goto L15
    L19:
        if (r2.isEmpty() == true) goto L22;
        r12.setEnabledCipherSuites((String[]) r2.toArray(new String[r2.size()]));
        return true;
    L22:
        return false;
    }

    public static void setEnableSafeCipherSuites(SSLSocket r1) {
        if (r1 != null) goto L5;
        return;
    L5:
        if (setWhiteListCipherSuites(r1) == true) goto L8;
        setBlackListCipherSuites(r1);
        return;
    }

    public static void setEnabledProtocols(SSLSocket r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 29) goto L7;
        r4.setEnabledProtocols(new String[]{"TLSv1.3", "TLSv1.2"});
    L7:
        if (r0 >= 29) goto L10;
        r4.setEnabledProtocols(new String[]{"TLSv1.2"});
        return;
    }

    public static boolean setEnabledProtocols(SSLSocket r2, String[] r3) {
        if (r2 == null) goto L11;
        if (r3 == null) goto L11;
        r2.setEnabledProtocols(r3);     // Catch: Exception -> L9
        return true;
    L9:
        e = move-exception;
        g.b("SSLUtil", "setEnabledProtocols: exception : " + e.getMessage());
    L11:
        return false;
    }

    public static SSLContext setSSLContext() throws NoSuchAlgorithmException {
        if (Build.VERSION.SDK_INT < 29) goto L6;
        String r0 = "TLSv1.3";
    L7:
        return SSLContext.getInstance(r0);
    L6:
        r0 = "TLSv1.2";
        goto L7
    }

    public static void setSSLSocketOptions(SSLSocket r0) {
        if (r0 != null) goto L4;
        return;
    L4:
        setEnabledProtocols(r0);
        setEnableSafeCipherSuites(r0);
    }

    public static boolean setWhiteListCipherSuites(SSLSocket r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return setWhiteListCipherSuites(r1, g);
    }

    public static boolean setWhiteListCipherSuites(SSLSocket r7, String[] r8) {
        if (r7 != null) goto L5;
        return false;
    L5:
        String[] r1 = r7.getEnabledCipherSuites();
        ArrayList r2 = new ArrayList();
        List r9 = Arrays.asList(r8);
        int r3 = r1.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L12;
        String r5 = r1[r4];
        if (r9.contains(r5.toUpperCase(Locale.ENGLISH)) == false) goto L10;
        r2.add(r5);
    L10:
        r4 = r4 + 1;
        goto L6
    L12:
        if (r2.isEmpty() == true) goto L15;
        r7.setEnabledCipherSuites((String[]) r2.toArray(new String[r2.size()]));
        return true;
    L15:
        return false;
    }
}
