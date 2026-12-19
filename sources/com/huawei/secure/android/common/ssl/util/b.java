package com.huawei.secure.android.common.ssl.util;

import android.net.http.SslCertificate;
import java.io.ByteArrayInputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    static {
    }

    public b() {
    }

    public static X509Certificate a(SslCertificate r2) {
        byte[] r3 = SslCertificate.saveState(r2).getByteArray("x509-certificate");
        if (r3 != null) goto L10;
    L8:
        return null;
    L10:
        return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(r3));
    L6:
        e = move-exception;
        g.a("b", "exception", e);
        goto L8
    }

    public static X509Certificate a(String r2) {
        return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(r2.getBytes()));
    L4:
        e = move-exception;
        g.b("b", "generateX509FromStr: CertificateException" + e.getMessage());
        return null;
    }

    public static boolean a(X509Certificate r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.getBasicConstraints() != (-1)) goto L9;
        return false;
    L9:
        return r3.getKeyUsage()[5];
    }

    public static boolean a(X509Certificate r0, String r1) {
        if (r1.equals(r0.getSubjectDN().getName()) == true) goto L6;
        g.b("b", "verify: subject name is error");
        return false;
    L6:
        return true;
    }

    public static boolean a(X509Certificate r3, X509Certificate r4) {
        r4.verify(r3.getPublicKey());     // Catch: Exception -> L10 SignatureException -> L13 NoSuchProviderException -> L15 NoSuchAlgorithmException -> L17 InvalidKeyException -> L19 CertificateException -> L21
    L5:
        if (b(new X509Certificate[]{r3, r4}) == true) goto L9;
        String r5 = "verify: date not right";
    L7:
        g.b("b", r5);
        return false;
    L9:
        return true;
    L19:
        e = e;
        StringBuilder r6 = new StringBuilder();
        String r1 = "verify: publickey InvalidKeyException ";
    L12:
        r6.append(r1);
        r6.append(e.getMessage());
        r5 = r6.toString();
    L17:
        e = e;
        r6 = new StringBuilder();
        r1 = "verify: publickey NoSuchAlgorithmException ";
    L15:
        e = e;
        r6 = new StringBuilder();
        r1 = "verify: publickey NoSuchProviderException ";
    L13:
        e = e;
        r6 = new StringBuilder();
        r1 = "verify: publickey SignatureException ";
    L21:
        e = e;
        r6 = new StringBuilder();
        r1 = "verify: publickey CertificateException ";
    L10:
        e = e;
        r6 = new StringBuilder();
        r1 = "verify: Exception ";
        goto L12
    }

    public static boolean a(X509Certificate r5, X509Certificate[] r6) throws NoSuchProviderException, CertificateException, NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        Principal r1 = null;
        int r2 = 0;
    L4:
        if (r2 >= r6.length) goto L14;
        X509Certificate r3 = r6[r2];
        Principal r4 = r3.getIssuerDN();
        Principal r7 = r3.getSubjectDN();
        if (r1 == null) goto L12;
        if (r4.equals(r1) == false) goto L10;
        r6[r2].verify(r6[r2 - 1].getPublicKey());
        goto L12
    L10:
        g.b("b", "verify: principalIssuer not match");
        return false;
    L12:
        r2 = r2 + 1;
        r1 = r7;
        goto L4
    L14:
        if (a(r5, r6[0]) == true) goto L17;
        return false;
    L17:
        if (b(r6) == true) goto L20;
        return false;
    L20:
        if (a(r5) == true) goto L23;
        return false;
    L23:
        if (a(r6) == true) goto L25;
        return false;
    L25:
        return true;
    }

    public static boolean a(X509Certificate r1, X509Certificate[] r2, X509CRL r3, String r4) throws NoSuchAlgorithmException, CertificateException, NoSuchProviderException, InvalidKeyException, SignatureException {
        if (a(r1, r2) == false) goto L6;
        return false;
    L6:
        if (a(r2, r3) == false) goto L9;
        return false;
    L9:
        if (a(r2[r2.length - 1], r4) == true) goto L12;
        return false;
    L12:
        if (b(r2) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public static boolean a(X509Certificate[] r4) {
        int r1 = 0;
    L4:
        if (r1 >= (r4.length - 1)) goto L9;
        if (a(r4[r1]) == false) goto L7;
        r1 = r1 + 1;
        goto L4
    L7:
        return false;
    L9:
        return true;
    }

    public static boolean a(X509Certificate[] r6, X509CRL r7) {
        ArrayList r1 = new ArrayList();
        int r2 = r6.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L5;
        r1.add(r6[r4].getSerialNumber());
        r4 = r4 + 1;
        goto L3
    L5:
        if (r7 != null) goto L22;
        return true;
    L22:
        Set<? extends X509CRLEntry> r8 = r7.getRevokedCertificates();     // Catch: Exception -> L17
        if (r8 != null) goto L9;
        return true;
    L9:
        if (r8.isEmpty() == true) goto L29;
        Iterator<? extends X509CRLEntry> r9 = r8.iterator();     // Catch: Exception -> L17
    L12:
        if (r9.hasNext() == false) goto L30;
        if (r1.contains(r9.next().getSerialNumber()) == false) goto L12;
        g.b("b", "verify: certificate revoked");     // Catch: Exception -> L17
        return false;
    L30:
        return true;
    L29:
        return true;
    L17:
        e = move-exception;
        g.b("b", "verify: revoked verify exception : " + e.getMessage());
        return false;
    }

    public static boolean b(X509Certificate[] r6) {
        Date r1 = new Date();
        int r2 = r6.length;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L15;
        r6[r4].checkValidity(r1);     // Catch: Exception -> L7 CertificateNotYetValidException -> L11 CertificateExpiredException -> L13
        r4 = r4 + 1;
        goto L3
    L13:
        e = e;
    L14:
        StringBuilder r3 = new StringBuilder();
        String r5 = "verifyCertificateDate: exception : ";
    L9:
        r3.append(r5);
        r3.append(e.getMessage());
        g.b("b", r3.toString());
        return false;
    L11:
        e = e;
    L7:
        e = e;
        r3 = new StringBuilder();
        r5 = "verifyCertificateDate : exception : ";
        goto L9
    L15:
        return true;
    }
}
