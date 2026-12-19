package com.huawei.secure.android.common.ssl.hostname;

import com.huawei.secure.android.common.ssl.util.g;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes4.dex */
public class b {
    private static final Pattern a = null;
    private static final String[] b = null;

    static {
        a = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");
        String[] r0 = {"ac", "co", "com", "ed", "edu", "go", "gouv", "gov", "info", "lg", "ne", "net", "or", "org"};
        b = r0;
        Arrays.sort(r0);
    }

    public b() {
    }

    public static final void a(String r4, X509Certificate r5, boolean r6) throws SSLException {
        String[] r0 = a(r5);
        String[] r7 = b(r5);
        g.a("", "cn is : " + Arrays.toString(r0));
        g.a("", "san is : " + Arrays.toString(r7));
        a(r4, r0, r7, r6);
    }

    public static final void a(String r6, String[] r7, String[] r8, boolean r9) throws SSLException {
        LinkedList r0 = new LinkedList();
        if (r7 != null) goto L5;
    L9:
        if (r8 == null) goto L17;
        int r10 = r8.length;
        int r2 = 0;
    L11:
        if (r2 >= r10) goto L17;
        String r3 = r8[r2];
        if (r3 == null) goto L15;
        r0.add(r3);
    L15:
        r2 = r2 + 1;
    L17:
        if (r0.isEmpty() == true) goto L50;
        StringBuffer r11 = new StringBuffer();
        String r12 = r6.trim().toLowerCase(Locale.ENGLISH);
        Iterator r1 = r0.iterator();
        boolean r4 = false;
    L20:
        if (r1.hasNext() == false) goto L45;
        String r5 = ((String) r1.next()).toLowerCase(Locale.ENGLISH);
        r11.append(" <");
        r11.append(r5);
        r11.append('>');
        if (r1.hasNext() == false) goto L25;
        r11.append(" OR");
    L25:
        if (r5.startsWith("*.") == true) goto L27;
    L33:
        boolean r13 = false;
    L34:
        if (r13 == false) goto L43;
        boolean r14 = r12.endsWith(r5.substring(1));
        if (r14 == false) goto L42;
        if (r9 == false) goto L42;
        if (b(r12) != b(r5)) goto L41;
        r4 = true;
    L44:
        if (r4 == false) goto L20;
    L41:
        r4 = false;
    L42:
        r4 = r14;
        goto L44
    L43:
        r4 = r12.equals(r5);
        goto L44
    L27:
        if (r5.indexOf(46, 2) == (-1)) goto L33;
        if (a(r5) == false) goto L33;
        if (c(r6) == true) goto L33;
        r13 = true;
    L45:
        if (r4 == false) goto L48;
        return;
    L48:
        throw new SSLException("hostname in certificate didn't match: <" + r6 + "> !=" + r11);
    L50:
        throw new SSLException("Certificate for <" + r6 + "> doesn't contain CN or DNS subjectAlt");
    L5:
        if (r7.length <= 0) goto L9;
        String r15 = r7[0];
        if (r15 == null) goto L9;
        r0.add(r15);
        goto L9
    }

    public static boolean a(String r4) {
        int r0 = r4.length();
        if (r0 >= 7) goto L5;
        return true;
    L5:
        if (r0 > 9) goto L14;
        int r1 = r0 - 3;
        if (r4.charAt(r1) == '.') goto L9;
        return true;
    L9:
        if (Arrays.binarySearch(b, r4.substring(2, r1)) < 0) goto L16;
        return false;
    L16:
        return true;
    L14:
        return true;
    }

    public static String[] a(X509Certificate r1) {
        List<String> r2 = new a(r1.getSubjectX500Principal()).b("cn");
        if (r2.isEmpty() == true) goto L6;
        String[] r0 = new String[r2.size()];
        r2.toArray(r0);
        return r0;
    L6:
        return null;
    }

    public static int b(String r4) {
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= r4.length()) goto L9;
        if (r4.charAt(r0) != '.') goto L8;
        r1 = r1 + 1;
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        return r1;
    }

    public static String[] b(X509Certificate r5) {
        LinkedList r0 = new LinkedList();
        Collection<List<?>> r6 = r5.getSubjectAlternativeNames();     // Catch: CertificateParsingException -> L5
    L7:
        if (r6 == null) goto L15;
        Iterator<List<?>> r7 = r6.iterator();
    L10:
        if (r7.hasNext() == false) goto L15;
        List<?> r2 = r7.next();
        if (((Integer) r2.get(0)).intValue() != 2) goto L10;
        r0.add((String) r2.get(1));
    L15:
        if (r0.isEmpty() == true) goto L18;
        String[] r8 = new String[r0.size()];
        r0.toArray(r8);
        return r8;
    L18:
        return null;
    L5:
        e = move-exception;
        g.a("", "Error parsing certificate.", e);
        r6 = null;
        goto L7
    }

    private static boolean c(String r1) {
        return a.matcher(r1).matches();
    }
}
