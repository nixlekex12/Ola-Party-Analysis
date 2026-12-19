package org.conscrypt;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes12.dex */
public final class OkHostnameVerifier implements ConscryptHostnameVerifier {
    public static final OkHostnameVerifier INSTANCE = null;
    private static final Pattern VERIFY_AS_IP_ADDRESS = null;
    private final boolean strictWildcardMode;

    static {
        INSTANCE = new OkHostnameVerifier(false);
        VERIFY_AS_IP_ADDRESS = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
    }

    private OkHostnameVerifier(boolean r1) {
        this.strictWildcardMode = r1;
    }

    public static List<String> allSubjectAltNames(X509Certificate r4) {
        List<String> r0 = getSubjectAltNames(r4, 7);
        List<String> r5 = getSubjectAltNames(r4, 2);
        ArrayList r1 = new ArrayList(r0.size() + r5.size());
        r1.addAll(r0);
        r1.addAll(r5);
        return r1;
    }

    private static List<String> getSubjectAltNames(X509Certificate r4, int r5) {
        ArrayList r0 = new ArrayList();
        Collection<List<?>> r6 = r4.getSubjectAlternativeNames();     // Catch: CertificateParsingException -> L25
        if (r6 == null) goto L6;
        Iterator<List<?>> r7 = r6.iterator();     // Catch: CertificateParsingException -> L25
    L9:
        if (r7.hasNext() == false) goto L24;
        List<?> r1 = r7.next();     // Catch: CertificateParsingException -> L25
        if (r1 == null) goto L9;
        if (r1.size() < 2) goto L9;
        Integer r2 = (Integer) r1.get(0);     // Catch: CertificateParsingException -> L25
        if (r2 == null) goto L9;
        if (r2.intValue() != r5) goto L9;
        String r3 = (String) r1.get(1);     // Catch: CertificateParsingException -> L25
        if (r3 == null) goto L9;
        r0.add(r3);     // Catch: CertificateParsingException -> L25
        goto L9
    L24:
        return r0;
    L6:
        return Collections.emptyList();
    L26:
        return Collections.emptyList();
    }

    public static OkHostnameVerifier strictInstance() {
        return new OkHostnameVerifier(true);
    }

    static boolean verifyAsIpAddress(String r1) {
        return VERIFY_AS_IP_ADDRESS.matcher(r1).matches();
    }

    private boolean verifyHostName(String r8, String r9) {
        if (r8 != null) goto L5;
    L54:
        return false;
    L5:
        if (r8.length() == 0) goto L54;
        if (r8.startsWith(".") == true) goto L54;
        if (r8.endsWith("..") == true) goto L54;
        if (r9 == null) goto L54;
        if (r9.length() == 0) goto L54;
        if (r9.startsWith(".") == true) goto L54;
        if (r9.endsWith("..") == true) goto L54;
        if (r8.endsWith(".") == true) goto L23;
        r8 = r8 + '.';
    L23:
        if (r9.endsWith(".") == true) goto L25;
        r9 = r9 + '.';
    L25:
        String r10 = r9.toLowerCase(Locale.US);
        if (r10.contains("*") == true) goto L30;
        return r8.equals(r10);
    L30:
        if (r10.startsWith("*.") == false) goto L54;
        if (r10.indexOf(42, 1) != (-1)) goto L54;
        if (r8.length() >= r10.length()) goto L38;
        return false;
    L38:
        if ("*.".equals(r10) == false) goto L41;
        return false;
    L41:
        if (this.strictWildcardMode == true) goto L43;
    L45:
        String r11 = r10.substring(1);
        if (r8.endsWith(r11) == true) goto L48;
        return false;
    L48:
        int r1 = r8.length() - r11.length();
        if (r1 > 0) goto L51;
    L53:
        return true;
    L51:
        if (r8.lastIndexOf(46, r1 - 1) == (-1)) goto L53;
        return false;
    L43:
        if (r10.substring(2, r10.length() - 1).indexOf(46) >= 0) goto L45;
        return false;
    }

    private boolean verifyHostName(String r5, X509Certificate r6) {
        String r7 = r5.toLowerCase(Locale.US);
        List<String> r8 = getSubjectAltNames(r6, 2);
        int r0 = r8.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (verifyHostName(r7, r8.get(r2)) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    private boolean verifyIpAddress(String r5, X509Certificate r6) {
        List<String> r7 = getSubjectAltNames(r6, 7);
        int r0 = r7.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (r5.equalsIgnoreCase(r7.get(r2)) == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public boolean verify(String r2, X509Certificate r3) {
        if (verifyAsIpAddress(r2) == false) goto L6;
        return verifyIpAddress(r2, r3);
    L6:
        return verifyHostName(r2, r3);
    }

    @Override // org.conscrypt.ConscryptHostnameVerifier
    public boolean verify(X509Certificate[] r3, String r4, SSLSession r5) {
        if (r3.length > 0) goto L5;
        return verify(r4, (X509Certificate) r5.getPeerCertificates()[0]);
    L8:
        return false;
    L5:
        return verify(r4, r3[0]);
    }
}
