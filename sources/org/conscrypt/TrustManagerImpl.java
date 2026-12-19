package org.conscrypt;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.Socket;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.cert.CertPath;
import java.security.cert.CertPathValidator;
import java.security.cert.CertPathValidatorException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateParsingException;
import java.security.cert.PKIXCertPathChecker;
import java.security.cert.PKIXParameters;
import java.security.cert.PKIXRevocationChecker;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.logging.Logger;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509ExtendedTrustManager;
import org.conscrypt.ct.CTLogStore;
import org.conscrypt.ct.CTPolicy;
import org.conscrypt.ct.CTVerificationResult;
import org.conscrypt.ct.CTVerifier;

/* JADX INFO: loaded from: classes12.dex */
public final class TrustManagerImpl extends X509ExtendedTrustManager {
    private static final TrustAnchorComparator TRUST_ANCHOR_COMPARATOR = null;
    private static ConscryptHostnameVerifier defaultHostnameVerifier;
    private static final Logger logger = null;
    private final X509Certificate[] acceptedIssuers;
    private final CertBlocklist blocklist;
    private boolean ctEnabledOverride;
    private CTPolicy ctPolicy;
    private CTVerifier ctVerifier;
    private final Exception err;
    private final CertificateFactory factory;
    private ConscryptHostnameVerifier hostnameVerifier;
    private final TrustedCertificateIndex intermediateIndex;
    private CertPinManager pinManager;
    private final KeyStore rootKeyStore;
    private final TrustedCertificateIndex trustedCertificateIndex;
    private final ConscryptCertStore trustedCertificateStore;
    private final CertPathValidator validator;

    /* JADX INFO: renamed from: org.conscrypt.TrustManagerImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class ExtendedKeyUsagePKIXCertPathChecker extends PKIXCertPathChecker {
        private static final Set<String> SUPPORTED_EXTENSIONS = null;
        private final boolean clientAuth;
        private final X509Certificate leaf;

        static {
            SUPPORTED_EXTENSIONS = Collections.unmodifiableSet(new HashSet(Arrays.asList(new String[]{"2.5.29.37"})));
        }

        private ExtendedKeyUsagePKIXCertPathChecker(boolean r1, X509Certificate r2) {
            this.clientAuth = r1;
            this.leaf = r2;
        }

        /* synthetic */ ExtendedKeyUsagePKIXCertPathChecker(boolean r1, X509Certificate r2, AnonymousClass1 r3) {
            this(r1, r2);
        }

        @Override // java.security.cert.PKIXCertPathChecker
        public void check(Certificate r5, Collection<String> r6) throws CertPathValidatorException {
            X509Certificate r0 = this.leaf;
            if (r5 == r0) goto L36;
            return;
        L36:
            List<String> r7 = r0.getExtendedKeyUsage();     // Catch: CertificateParsingException -> L33
            if (r7 != null) goto L8;
            return;
        L8:
            boolean r1 = false;
            Iterator<String> r8 = r7.iterator();
        L10:
            if (r8.hasNext() == false) goto L28;
            String r2 = r8.next();
            if (r2.equals("2.5.29.37.0") == true) goto L13;
            if (this.clientAuth == true) goto L17;
            if (r2.equals("1.3.6.1.5.5.7.3.1") == true) goto L13;
            if (r2.equals("2.16.840.1.113730.4.1") == true) goto L13;
            if (r2.equals("1.3.6.1.4.1.311.10.3.3") == false) goto L10;
        L17:
            if (r2.equals("1.3.6.1.5.5.7.3.2") == false) goto L10;
        L13:
            r1 = true;
        L28:
            if (r1 == false) goto L32;
            r6.remove("2.5.29.37");
            return;
        L32:
            throw new CertPathValidatorException("End-entity certificate does not have a valid extendedKeyUsage.");
        L33:
            e = move-exception;
            throw new CertPathValidatorException(e);
        }

        @Override // java.security.cert.PKIXCertPathChecker
        public Set<String> getSupportedExtensions() {
            return SUPPORTED_EXTENSIONS;
        }

        @Override // java.security.cert.PKIXCertPathChecker, java.security.cert.CertPathChecker
        public void init(boolean r1) throws CertPathValidatorException {
        }

        @Override // java.security.cert.PKIXCertPathChecker, java.security.cert.CertPathChecker
        public boolean isForwardCheckingSupported() {
            return true;
        }
    }

    private static class TrustAnchorComparator implements Comparator<TrustAnchor> {
        private static final CertificatePriorityComparator CERT_COMPARATOR = null;

        static {
            CERT_COMPARATOR = new CertificatePriorityComparator();
        }

        private TrustAnchorComparator() {
        }

        /* synthetic */ TrustAnchorComparator(AnonymousClass1 r1) {
            this();
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(TrustAnchor r1, TrustAnchor r2) {
            return compare2(r1, r2);
        }

        /* JADX INFO: renamed from: compare, reason: avoid collision after fix types in other method */
        public int compare2(TrustAnchor r2, TrustAnchor r3) {
            X509Certificate r4 = r2.getTrustedCert();
            X509Certificate r5 = r3.getTrustedCert();
            return CERT_COMPARATOR.compare2(r4, r5);
        }
    }

    static {
        logger = Logger.getLogger(TrustManagerImpl.class.getName());
        TRUST_ANCHOR_COMPARATOR = new TrustAnchorComparator(null);
    }

    public TrustManagerImpl(KeyStore r2) {
        this(r2, null);
    }

    public TrustManagerImpl(KeyStore r2, CertPinManager r3) {
        this(r2, r3, null);
    }

    public TrustManagerImpl(KeyStore r2, CertPinManager r3, ConscryptCertStore r4) {
        this(r2, r3, r4, null);
    }

    public TrustManagerImpl(KeyStore r9, CertPinManager r10, ConscryptCertStore r11, CertBlocklist r12) {
        this(r9, r10, r11, r12, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TrustManagerImpl(KeyStore r6, CertPinManager r7, ConscryptCertStore r8, CertBlocklist r9, CTLogStore r10, CTVerifier r11, CTPolicy r12) {
        TrustedCertificateIndex r13 = null;
        CertPathValidator r0 = CertPathValidator.getInstance("PKIX");     // Catch: Exception -> L31
        CertificateFactory r1 = CertificateFactory.getInstance("X509");     // Catch: Exception -> L29
    L26:
        e = e;
        r6 = null;
        X509Certificate[] r14 = null;
    L28:
        Exception r3 = e;
        CertificateFactory r2 = r1;
        CertPathValidator r4 = r0;
        Object r5 = r14;
    L33:
        CertificateFactory r15 = r2;
        ConscryptCertStore r16 = r5;
        r0 = r4;
        r1 = r15;
    L34:
        if (r9 != null) goto L36;
        r9 = Platform.newDefaultBlocklist();
    L36:
        if (r10 != null) goto L38;
        r10 = Platform.newDefaultLogStore();
    L38:
        if (r12 != null) goto L40;
        r12 = Platform.newDefaultPolicy(r10);
    L40:
        this.pinManager = r7;
        this.rootKeyStore = r6;
        this.trustedCertificateStore = r16;
        this.validator = r0;
        this.factory = r1;
        this.trustedCertificateIndex = r13;
        this.intermediateIndex = new TrustedCertificateIndex();
        this.acceptedIssuers = r14;
        this.err = r3;
        this.blocklist = r9;
        this.ctVerifier = new CTVerifier(r10);
        this.ctPolicy = r12;
        return;
    L6:
        if ("AndroidCAStore".equals(r6.getType()) == false) goto L42;
        if (Platform.supportsConscryptCertStore() == false) goto L42;
        if (r8 != null) goto L50;
        r8 = Platform.newDefaultCertStore();     // Catch: Exception -> L16
    L16:
        e = e;
        r14 = null;
    L50:
        TrustedCertificateIndex r17 = new TrustedCertificateIndex();     // Catch: Exception -> L14
        ConscryptCertStore r18 = r8;
        r14 = null;
    L21:
        TrustedCertificateIndex r19 = r17;
        r3 = null;
        r13 = r19;
        r16 = r18;
    L14:
        e = move-exception;
        r3 = e;
        r2 = r1;
        r4 = r0;
        r5 = r8;
        r14 = null;
    L42:
        X509Certificate[] r20 = acceptedIssuers(r6);     // Catch: Exception -> L24
        r17 = new TrustedCertificateIndex(trustAnchors(r20));     // Catch: Exception -> L22
        r18 = r8;
        r14 = r20;
        r6 = null;
    L22:
        e = move-exception;
        r3 = e;
        r2 = r1;
        r4 = r0;
        r5 = r8;
        r14 = r20;
        r6 = null;
    L24:
        e = move-exception;
        r6 = null;
        r3 = e;
        r2 = r1;
        r4 = r0;
        r5 = r8;
        r14 = null;
    L29:
        e = move-exception;
        r6 = null;
        r14 = null;
        r4 = r0;
        r3 = e;
        r5 = null;
        r2 = null;
    L31:
        e = move-exception;
        r6 = null;
        r14 = null;
        r5 = null;
        r4 = null;
        r3 = e;
        r2 = null;
        goto L33
    }

    private static X509Certificate[] acceptedIssuers(KeyStore r3) {
        ArrayList r0 = new ArrayList();     // Catch: KeyStoreException -> L10
        Enumeration<String> r1 = r3.aliases();     // Catch: KeyStoreException -> L10
    L4:
        if (r1.hasMoreElements() == false) goto L8;
        X509Certificate r2 = (X509Certificate) r3.getCertificate(r1.nextElement());     // Catch: KeyStoreException -> L10
        if (r2 == null) goto L4;
        r0.add(r2);     // Catch: KeyStoreException -> L10
        goto L4
    L8:
        return (X509Certificate[]) r0.toArray(new X509Certificate[r0.size()]);
    L11:
        return new X509Certificate[0];
    }

    private void checkBlocklist(X509Certificate r4) throws CertificateException {
        CertBlocklist r0 = this.blocklist;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isPublicKeyBlockListed(r4.getPublicKey()) == true) goto L8;
        return;
    L8:
        throw new CertificateException("Certificate blocklisted by public key: " + r4);
    }

    private void checkCT(String r2, List<X509Certificate> r3, byte[] r4, byte[] r5) throws CertificateException {
        CTVerificationResult r6 = this.ctVerifier.verifySignedCertificateTimestamps(r3, r5, r4);
        if (this.ctPolicy.doesResultConformToPolicy(r6, r2, (X509Certificate[]) r3.toArray(new X509Certificate[r3.size()])) == false) goto L6;
        return;
    L6:
        throw new CertificateException("Certificate chain does not conform to required transparency policy.");
    }

    private List<X509Certificate> checkTrusted(X509Certificate[] r11, String r12, SSLSession r13, SSLParameters r14, boolean r15) throws CertificateException {
        if (r13 == null) goto L5;
        String r0 = r13.getPeerHost();
        String r8 = r0;
        byte[] r5 = getOcspDataFromSession(r13);
        byte[] r6 = getTlsSctDataFromSession(r13);
    L6:
        if (r13 == null) goto L16;
        if (r14 == null) goto L16;
        if ("HTTPS".equalsIgnoreCase(h.a(r14)) == false) goto L16;
        if (getHttpsVerifier().verify(r11, r8, r13) == true) goto L16;
        throw new CertificateException("No subjectAltNames on the certificate match");
    L16:
        return checkTrusted(r11, r5, r6, r12, r8, r15);
    L5:
        r5 = null;
        r6 = null;
        r8 = null;
        goto L6
    }

    private List<X509Certificate> checkTrusted(X509Certificate[] r10, byte[] r11, byte[] r12, String r13, String r14, boolean r15) throws CertificateException {
        if (r10 == null) goto L19;
        if (r10.length == 0) goto L19;
        if (r13 == null) goto L19;
        if (r13.length() == 0) goto L19;
        if (this.err != null) goto L17;
        HashSet r8 = new HashSet();
        ArrayList<X509Certificate> r6 = new ArrayList();
        ArrayList<TrustAnchor> r7 = new ArrayList();
        X509Certificate r16 = r10[0];
        TrustAnchor r0 = findTrustAnchorBySubjectAndPublicKey(r16);
        if (r0 == null) goto L13;
        r7.add(r0);
        r8.add(r0.getTrustedCert());
    L14:
        r8.add(r16);
        return checkTrustedRecursive(r10, r11, r12, r14, r15, r6, r7, r8);
    L13:
        r6.add(r16);
        goto L14
    L17:
        throw new CertificateException(this.err);
    L19:
        throw new IllegalArgumentException("null or zero-length parameter");
    }

    private List<X509Certificate> checkTrustedRecursive(X509Certificate[] r15, byte[] r16, byte[] r17, String r18, boolean r19, ArrayList<X509Certificate> r20, ArrayList<TrustAnchor> r21, Set<X509Certificate> r22) throws CertificateException {
        if (r21.isEmpty() == false) goto L5;
        X509Certificate r0 = r20.get(r20.size() - 1);
    L6:
        X509Certificate r6 = r0;
        checkBlocklist(r6);
        if (r6.getIssuerDN().equals(r6.getSubjectDN()) == true) goto L9;
        boolean r7 = false;
        Iterator<TrustAnchor> r9 = sortPotentialAnchors(findAllTrustAnchorsByIssuerAndSignature(r6)).iterator();
        CertificateException e = null;
    L12:
        if (r9.hasNext() == false) goto L22;
        TrustAnchor r11 = r9.next();
        X509Certificate r12 = r11.getTrustedCert();
        if (r22.contains(r12) == true) goto L12;
        r22.add(r12);
        r21.add(r11);
        return checkTrustedRecursive(r15, r16, r17, r18, r19, r20, r21, r22);
    L19:
        e = e;
        r21.remove(r21.size() - 1);
        r22.remove(r12);
        r7 = true;
        goto L12
    L22:
        if (r21.isEmpty() == true) goto L27;
        if (r7 == false) goto L25;
        throw e;
    L25:
        return verifyChain(r20, r21, r18, r19, r16, r17);
    L27:
        int r8 = 1;
    L29:
        if (r8 >= r15.length) goto L44;
        X509Certificate r10 = r15[r8];
        if (r22.contains(r10) == true) goto L43;
        if (r6.getIssuerDN().equals(r10.getSubjectDN()) == false) goto L43;
        r10.checkValidity();     // Catch: CertificateException -> L41
        ChainStrengthAnalyzer.checkCert(r10);     // Catch: CertificateException -> L41
        r22.add(r10);
        r20.add(r10);
        return checkTrustedRecursive(r15, r16, r17, r18, r19, r20, r21, r22);
    L39:
        e = e;
        r22.remove(r10);
        r20.remove(r20.size() - 1);
    L41:
        e = move-exception;
        e = new CertificateException("Unacceptable certificate: " + r10.getSubjectX500Principal(), e);
    L43:
        r8 = r8 + 1;
        goto L29
    L44:
        Iterator<TrustAnchor> r13 = sortPotentialAnchors(this.intermediateIndex.findAllByIssuerAndSignature(r6)).iterator();
    L46:
        if (r13.hasNext() == false) goto L55;
        X509Certificate r14 = r13.next().getTrustedCert();
        if (r22.contains(r14) == true) goto L46;
        r22.add(r14);
        r20.add(r14);
        return checkTrustedRecursive(r15, r16, r17, r18, r19, r20, r21, r22);
    L53:
        e = e;
        r20.remove(r20.size() - 1);
        r22.remove(r14);
        goto L46
    L55:
        if (e == null) goto L58;
        throw e;
    L58:
        throw new CertificateException(new CertPathValidatorException("Trust anchor for certification path not found.", null, this.factory.generateCertPath(r20), -1));
    L9:
        return verifyChain(r20, r21, r18, r19, r16, r17);
    L5:
        r0 = r21.get(r21.size() - 1).getTrustedCert();
        goto L6
    }

    private Set<TrustAnchor> findAllTrustAnchorsByIssuerAndSignature(X509Certificate r4) {
        Set<TrustAnchor> r0 = this.trustedCertificateIndex.findAllByIssuerAndSignature(r4);
        if (r0.isEmpty() == false) goto L14;
        ConscryptCertStore r1 = this.trustedCertificateStore;
        if (r1 == null) goto L14;
        Set<X509Certificate> r5 = r1.findAllIssuers(r4);
        if (r5.isEmpty() == false) goto L10;
        return r0;
    L10:
        r0 = new HashSet(r5.size());
        Iterator<X509Certificate> r6 = r5.iterator();
    L12:
        if (r6.hasNext() == false) goto L14;
        X509Certificate r2 = r6.next();
        r0.add(this.trustedCertificateIndex.index(r2));
    L14:
        return r0;
    }

    private TrustAnchor findTrustAnchorBySubjectAndPublicKey(X509Certificate r3) {
        TrustAnchor r0 = this.trustedCertificateIndex.findBySubjectAndPublicKey(r3);
        if (r0 == null) goto L5;
        return r0;
    L5:
        ConscryptCertStore r1 = this.trustedCertificateStore;
        if (r1 != null) goto L8;
        return null;
    L8:
        X509Certificate r4 = r1.getTrustAnchor(r3);
        if (r4 != null) goto L11;
        return null;
    L11:
        return new TrustAnchor(r4, null);
    }

    static synchronized ConscryptHostnameVerifier getDefaultHostnameVerifier() {
        monitor-enter(TrustManagerImpl.class);
        ConscryptHostnameVerifier r1 = defaultHostnameVerifier;     // Catch: Throwable -> L7
        monitor-exit(TrustManagerImpl.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    private static SSLSession getHandshakeSessionOrThrow(SSLSocket r1) throws CertificateException {
        SSLSession r2 = l.a(r1);
        if (r2 == null) goto L6;
        return r2;
    L6:
        throw new CertificateException("Not in handshake; no session available");
    }

    private ConscryptHostnameVerifier getHttpsVerifier() {
        ConscryptHostnameVerifier r0 = this.hostnameVerifier;
        if (r0 == null) goto L6;
        return r0;
    L6:
        return Platform.getDefaultHostnameVerifier();
    }

    private static byte[] getOcspDataFromSession(SSLSession r5) {
        if ((r5 instanceof ConscryptSession) == false) goto L21;
        List<byte[]> r6 = ((ConscryptSession) r5).getStatusResponses();
    L14:
        if (r6 != null) goto L16;
    L20:
        return null;
    L16:
        if (r6.isEmpty() == true) goto L20;
        return r6.get(0);
    L21:
        Method r0 = r5.getClass().getDeclaredMethod("getStatusResponses", new Class[0]);     // Catch: InvocationTargetException -> L9 Throwable -> L12
        r0.setAccessible(true);     // Catch: InvocationTargetException -> L9 Throwable -> L12
        Object r7 = r0.invoke(r5, new Object[0]);     // Catch: InvocationTargetException -> L9 Throwable -> L12
        if ((r7 instanceof List) == false) goto L13;
        r6 = (List) r7;     // Catch: InvocationTargetException -> L9 Throwable -> L12
    L9:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    L13:
        r6 = null;
        goto L14
    }

    private byte[] getTlsSctDataFromSession(SSLSession r6) {
        if ((r6 instanceof ConscryptSession) == false) goto L16;
        return ((ConscryptSession) r6).getPeerSignedCertificateTimestamp();
    L16:
        Method r1 = r6.getClass().getDeclaredMethod("getPeerSignedCertificateTimestamp", new Class[0]);     // Catch: InvocationTargetException -> L11 Throwable -> L15
        r1.setAccessible(true);     // Catch: InvocationTargetException -> L11 Throwable -> L15
        Object r7 = r1.invoke(r6, new Object[0]);     // Catch: InvocationTargetException -> L11 Throwable -> L15
        if ((r7 instanceof byte[]) == false) goto L14;
        goto L19
    L18:
        return (byte[]) r7;
    L14:
        return null;
    L11:
        e = move-exception;
        throw new RuntimeException(e.getCause());
    L19:
        return null;
    }

    static synchronized void setDefaultHostnameVerifier(ConscryptHostnameVerifier r1) {
        monitor-enter(TrustManagerImpl.class);
        defaultHostnameVerifier = r1;     // Catch: Throwable -> L7
        monitor-exit(TrustManagerImpl.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void setOcspResponses(PKIXParameters r6, X509Certificate r7, byte[] r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        PKIXRevocationChecker r0 = null;
        List<PKIXCertPathChecker> r1 = new ArrayList(r6.getCertPathCheckers());
        Iterator<PKIXCertPathChecker> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        PKIXCertPathChecker r3 = r2.next();
        if ((r3 instanceof PKIXRevocationChecker) == false) goto L6;
        r0 = (PKIXRevocationChecker) r3;
    L10:
        if (r0 == null) goto L16;
    L14:
        k.a(r0, Collections.singletonMap(r7, r8));
        r6.setCertPathCheckers(r1);
        return;
    L16:
        r0 = (PKIXRevocationChecker) i.a(this.validator);     // Catch: UnsupportedOperationException -> L13
        r1.add(r0);
        j.a(r0, Collections.singleton(PKIXRevocationChecker.Option.ONLY_END_ENTITY));
    }

    private static Collection<TrustAnchor> sortPotentialAnchors(Set<TrustAnchor> r2) {
        if (r2.size() > 1) goto L5;
        return r2;
    L5:
        ArrayList r0 = new ArrayList(r2);
        Collections.sort(r0, TRUST_ANCHOR_COMPARATOR);
        return r0;
    }

    private static Set<TrustAnchor> trustAnchors(X509Certificate[] r6) {
        HashSet r0 = new HashSet(r6.length);
        int r1 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L5;
        r0.add(new TrustAnchor(r6[r2], null));
        r2 = r2 + 1;
        goto L3
    L5:
        return r0;
    }

    private List<X509Certificate> verifyChain(List<X509Certificate> r7, List<TrustAnchor> r8, String r9, boolean r10, byte[] r11, byte[] r12) throws CertificateException {
        CertPath r1 = this.factory.generateCertPath(r7);     // Catch: CertificateException -> L41
        AnonymousClass1 r3 = null;
        if (r8.isEmpty() == true) goto L40;
        ArrayList r2 = new ArrayList();     // Catch: CertificateException -> L41
        r2.addAll(r7);     // Catch: CertificateException -> L41
        Iterator<TrustAnchor> r4 = r8.iterator();     // Catch: CertificateException -> L41
    L7:
        if (r4.hasNext() == false) goto L9;
        r2.add(r4.next().getTrustedCert());     // Catch: CertificateException -> L41
        goto L7
    L9:
        CertPinManager r5 = this.pinManager;     // Catch: CertificateException -> L41
        if (r5 == null) goto L12;
        r5.checkChainPinning(r9, r2);     // Catch: CertificateException -> L41
    L12:
        Iterator<X509Certificate> r6 = r2.iterator();     // Catch: CertificateException -> L41
    L14:
        if (r6.hasNext() == false) goto L16;
        checkBlocklist(r6.next());     // Catch: CertificateException -> L41
        goto L14
    L16:
        if (r10 == true) goto L24;
        if (this.ctEnabledOverride == true) goto L22;
        if (r9 == null) goto L24;
        if (Platform.isCTVerificationRequired(r9) == false) goto L24;
    L22:
        checkCT(r9, r2, r11, r12);     // Catch: CertificateException -> L41
    L24:
        if (r7.isEmpty() == false) goto L26;
        return r2;
    L26:
        ChainStrengthAnalyzer.check(r7);     // Catch: CertificateException -> L41
        HashSet r13 = new HashSet();     // Catch: CertPathValidatorException -> L33 InvalidAlgorithmParameterException -> L36 CertificateException -> L41
        r13.add(r8.get(0));     // Catch: CertPathValidatorException -> L33 InvalidAlgorithmParameterException -> L36 CertificateException -> L41
        PKIXParameters r14 = new PKIXParameters(r13);     // Catch: CertPathValidatorException -> L33 InvalidAlgorithmParameterException -> L36 CertificateException -> L41
        r14.setRevocationEnabled(false);     // Catch: CertPathValidatorException -> L33 InvalidAlgorithmParameterException -> L36 CertificateException -> L41
        X509Certificate r15 = r7.get(0);     // Catch: CertPathValidatorException -> L33 InvalidAlgorithmParameterException -> L36 CertificateException -> L41
        setOcspResponses(r14, r15, r11);     // Catch: CertPathValidatorException -> L33 InvalidAlgorithmParameterException -> L36 CertificateException -> L41
        r14.addCertPathChecker(new ExtendedKeyUsagePKIXCertPathChecker(r10, r15, r3));     // Catch: CertPathValidatorException -> L33 InvalidAlgorithmParameterException -> L36 CertificateException -> L41
        this.validator.validate(r1, r14);     // Catch: CertPathValidatorException -> L33 InvalidAlgorithmParameterException -> L36 CertificateException -> L41
        int r16 = 1;
    L30:
        if (r16 >= r7.size()) goto L32;
        this.intermediateIndex.index(r7.get(r16));     // Catch: CertificateException -> L41
        r16 = r16 + 1;     // Catch: CertificateException -> L41
        goto L30
    L32:
        return r2;
    L36:
        e = move-exception;
        throw new CertificateException("Chain validation failed", e);     // Catch: CertificateException -> L41
    L33:
        e = move-exception;
        throw new CertificateException("Chain validation failed", e);     // Catch: CertificateException -> L41
    L40:
        throw new CertificateException(new CertPathValidatorException("Trust anchor for certification path not found.", null, r1, -1));     // Catch: CertificateException -> L41
    L41:
        e = move-exception;
        logger.fine("Rejected candidate cert chain due to error: " + e.getMessage());
        throw e;
    }

    public List<X509Certificate> checkClientTrusted(X509Certificate[] r8, String r9, String r10) throws CertificateException {
        return checkTrusted(r8, null, null, r9, r10, true);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] r7, String r8) throws CertificateException {
        checkTrusted(r7, r8, null, null, true);
    }

    public void checkClientTrusted(X509Certificate[] r9, String r10, Socket r11) throws CertificateException {
        if ((r11 instanceof SSLSocket) == false) goto L5;
        SSLSocket r12 = (SSLSocket) r11;
        SSLSession r1 = getHandshakeSessionOrThrow(r12);
        SSLParameters r6 = r12.getSSLParameters();
        SSLSession r5 = r1;
    L6:
        checkTrusted(r9, r10, r5, r6, true);
        return;
    L5:
        r5 = null;
        r6 = null;
        goto L6
    }

    public void checkClientTrusted(X509Certificate[] r7, String r8, SSLEngine r9) throws CertificateException {
        SSLSession r3 = g.a(r9);
        if (r3 == null) goto L7;
        checkTrusted(r7, r8, r3, r9.getSSLParameters(), true);
        return;
    L7:
        throw new CertificateException("Not in handshake; no session available");
    }

    public List<X509Certificate> checkServerTrusted(X509Certificate[] r8, String r9, String r10) throws CertificateException {
        return checkTrusted(r8, null, null, r9, r10, false);
    }

    public List<X509Certificate> checkServerTrusted(X509Certificate[] r7, String r8, SSLSession r9) throws CertificateException {
        return checkTrusted(r7, r8, r9, null, false);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] r7, String r8) throws CertificateException {
        checkTrusted(r7, r8, null, null, false);
    }

    public void checkServerTrusted(X509Certificate[] r1, String r2, Socket r3) throws CertificateException {
        getTrustedChainForServer(r1, r2, r3);
    }

    public void checkServerTrusted(X509Certificate[] r1, String r2, SSLEngine r3) throws CertificateException {
        getTrustedChainForServer(r1, r2, r3);
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        X509Certificate[] r0 = this.acceptedIssuers;
        if (r0 == null) goto L6;
        return (X509Certificate[]) r0.clone();
    L6:
        return acceptedIssuers(this.rootKeyStore);
    }

    ConscryptHostnameVerifier getHostnameVerifier() {
        return this.hostnameVerifier;
    }

    public List<X509Certificate> getTrustedChainForServer(X509Certificate[] r9, String r10, Socket r11) throws CertificateException {
        if ((r11 instanceof SSLSocket) == false) goto L5;
        SSLSocket r12 = (SSLSocket) r11;
        SSLSession r1 = getHandshakeSessionOrThrow(r12);
        SSLParameters r6 = r12.getSSLParameters();
        SSLSession r5 = r1;
    L7:
        return checkTrusted(r9, r10, r5, r6, false);
    L5:
        r5 = null;
        r6 = null;
        goto L7
    }

    public List<X509Certificate> getTrustedChainForServer(X509Certificate[] r7, String r8, SSLEngine r9) throws CertificateException {
        SSLSession r3 = g.a(r9);
        if (r3 == null) goto L7;
        return checkTrusted(r7, r8, r3, r9.getSSLParameters(), false);
    L7:
        throw new CertificateException("Not in handshake; no session available");
    }

    public void handleTrustStorageUpdate() {
        X509Certificate[] r0 = this.acceptedIssuers;
        if (r0 != null) goto L5;
        this.trustedCertificateIndex.reset();
        return;
    L5:
        this.trustedCertificateIndex.reset(trustAnchors(r0));
    }

    public void setCTEnabledOverride(boolean r1) {
        this.ctEnabledOverride = r1;
    }

    public void setCTPolicy(CTPolicy r1) {
        this.ctPolicy = r1;
    }

    public void setCTVerifier(CTVerifier r1) {
        this.ctVerifier = r1;
    }

    void setHostnameVerifier(ConscryptHostnameVerifier r1) {
        this.hostnameVerifier = r1;
    }
}
