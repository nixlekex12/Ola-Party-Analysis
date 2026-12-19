package okhttp3.internal.tls;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okio.Utf8;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class OkHostnameVerifier implements HostnameVerifier {

    @NotNull
    public static final OkHostnameVerifier INSTANCE = null;

    static {
        INSTANCE = new OkHostnameVerifier();
    }

    private OkHostnameVerifier() {
    }

    private final String asciiToLowercase(String r3) {
        if (isAscii(r3) == false) goto L6;
        Locale r0 = Locale.US;
        Intrinsics.checkNotNullExpressionValue(r0, "US");
        String r4 = r3.toLowerCase(r0);
        Intrinsics.checkNotNullExpressionValue(r4, "this as java.lang.String).toLowerCase(locale)");
        return r4;
    L6:
        return r3;
    }

    private final List<String> getSubjectAltNames(X509Certificate r5, int r6) {
        Collection<List<?>> r7 = r5.getSubjectAlternativeNames();     // Catch: CertificateParsingException -> L23
        if (r7 == null) goto L5;
        ArrayList r0 = new ArrayList();     // Catch: CertificateParsingException -> L23
        Iterator<List<?>> r8 = r7.iterator();     // Catch: CertificateParsingException -> L23
    L8:
        if (r8.hasNext() == false) goto L22;
        List<?> r1 = r8.next();     // Catch: CertificateParsingException -> L23
        if (r1 == null) goto L8;
        if (r1.size() < 2) goto L8;
        if (Intrinsics.c(r1.get(0), Integer.valueOf(r6)) == false) goto L8;
        Object r2 = r1.get(1);     // Catch: CertificateParsingException -> L23
        if (r2 == null) goto L8;
        r0.add((String) r2);     // Catch: CertificateParsingException -> L23
        goto L8
    L22:
        return r0;
    L5:
        return r.m();
    L24:
        return r.m();
    }

    private final boolean isAscii(String r5) {
        if (r5.length() != ((int) Utf8.size$default(r5, 0, 0, 3, null))) goto L6;
        return true;
    L6:
        return false;
    }

    private final boolean verifyHostname(String r13, String r14) {
        if (r13 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
    L57:
        return false;
    L11:
        if (h.P(r13, ".", false, 2, null) == true) goto L57;
        if (h.y(r13, "..", false, 2, null) == true) goto L57;
        if (r14 != null) goto L17;
    L20:
        boolean r6 = true;
    L21:
        if (r6 == true) goto L57;
        if (h.P(r14, ".", false, 2, null) == true) goto L57;
        if (h.y(r14, "..", false, 2, null) == true) goto L57;
        if (h.y(r13, ".", false, 2, null) == true) goto L30;
        r13 = Intrinsics.o(r13, ".");
    L30:
        String r5 = r13;
        if (h.y(r14, ".", false, 2, null) == true) goto L33;
        r14 = Intrinsics.o(r14, ".");
    L33:
        String r15 = asciiToLowercase(r14);
        if (h.U(r15, "*", false, 2, null) == true) goto L38;
        return Intrinsics.c(r5, r15);
    L38:
        if (h.P(r15, "*.", false, 2, null) == false) goto L57;
        if (h.g0(r15, '*', 1, false, 4, null) != (-1)) goto L57;
        if (r5.length() >= r15.length()) goto L46;
        return false;
    L46:
        if (Intrinsics.c("*.", r15) == false) goto L48;
        return false;
    L48:
        String r16 = r15.substring(1);
        Intrinsics.checkNotNullExpressionValue(r16, "this as java.lang.String).substring(startIndex)");
        if (h.y(r5, r16, false, 2, null) == true) goto L51;
        return false;
    L51:
        int r17 = r5.length() - r16.length();
        if (r17 > 0) goto L54;
    L56:
        return true;
    L54:
        if (h.m0(r5, '.', r17 - 1, false, 4, null) == (-1)) goto L56;
        return false;
    L17:
        if (r14.length() == 0) goto L20;
        r6 = false;
        goto L21
    L5:
        if (r13.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    private final boolean verifyHostname(String r4, X509Certificate r5) {
        String r6 = asciiToLowercase(r4);
        List<String> r7 = getSubjectAltNames(r5, 2);
        if ((r7 instanceof Collection) == true) goto L5;
    L7:
        Iterator<T> r8 = r7.iterator();
    L9:
        if (r8.hasNext() == false) goto L18;
        String r0 = (String) r8.next();
        if (INSTANCE.verifyHostname(r6, r0) == false) goto L9;
        return true;
    L18:
        return false;
    L5:
        if (r7.isEmpty() == false) goto L7;
        return false;
    }

    private final boolean verifyIpAddress(String r3, X509Certificate r4) {
        String r5 = HostnamesKt.toCanonicalHost(r3);
        List<String> r6 = getSubjectAltNames(r4, 7);
        if ((r6 instanceof Collection) == true) goto L5;
    L7:
        Iterator<T> r7 = r6.iterator();
    L9:
        if (r7.hasNext() == false) goto L18;
        if (Intrinsics.c(r5, HostnamesKt.toCanonicalHost((String) r7.next())) == false) goto L9;
        return true;
    L18:
        return false;
    L5:
        if (r6.isEmpty() == false) goto L7;
        return false;
    }

    @NotNull
    public final List<String> allSubjectAltNames(@NotNull X509Certificate r3) {
        Intrinsics.checkNotNullParameter(r3, "certificate");
        return r.A0(getSubjectAltNames(r3, 7), getSubjectAltNames(r3, 2));
    }

    public final boolean verify(@NotNull String r2, @NotNull X509Certificate r3) {
        Intrinsics.checkNotNullParameter(r2, "host");
        Intrinsics.checkNotNullParameter(r3, "certificate");
        if (Util.canParseAsIpAddress(r2) == false) goto L6;
        return verifyIpAddress(r2, r3);
    L6:
        return verifyHostname(r2, r3);
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(@NotNull String r3, @NotNull SSLSession r4) {
        Intrinsics.checkNotNullParameter(r3, "host");
        Intrinsics.checkNotNullParameter(r4, "session");
        if (isAscii(r3) == false) goto L13;
        Certificate r5 = r4.getPeerCertificates()[0];     // Catch: SSLException -> L11
        if (r5 == null) goto L9;
        return verify(r3, (X509Certificate) r5);
    L9:
        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");     // Catch: SSLException -> L11
    L14:
        return false;
    L13:
        return false;
    }
}
