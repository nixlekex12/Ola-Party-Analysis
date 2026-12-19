package org.conscrypt;

import java.security.AlgorithmConstraints;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.UnrecoverableKeyException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import javax.crypto.SecretKey;
import javax.net.ssl.KeyManager;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SNIMatcher;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509KeyManager;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes12.dex */
final class SSLParametersImpl implements Cloneable {
    private static final String[] EMPTY_STRING_ARRAY = null;
    private static volatile SSLParametersImpl defaultParameters;
    private static volatile X509KeyManager defaultX509KeyManager;
    private static volatile X509TrustManager defaultX509TrustManager;
    private AlgorithmConstraints algorithmConstraints;
    ApplicationProtocolSelectorAdapter applicationProtocolSelector;
    byte[] applicationProtocols;
    boolean channelIdEnabled;
    private final ClientSessionContext clientSessionContext;
    private boolean client_mode;
    private boolean ctVerificationEnabled;
    private boolean enable_session_creation;
    String[] enabledCipherSuites;
    String[] enabledProtocols;
    private String endpointIdentificationAlgorithm;
    boolean isEnabledProtocolsFiltered;
    private boolean need_client_auth;
    byte[] ocspResponse;
    private final PSKKeyManager pskKeyManager;
    byte[] sctExtension;
    private final ServerSessionContext serverSessionContext;
    private Collection<SNIMatcher> sniMatchers;
    private boolean useCipherSuitesOrder;
    boolean useSessionTickets;
    private Boolean useSni;
    private boolean want_client_auth;
    private final X509KeyManager x509KeyManager;
    private final X509TrustManager x509TrustManager;

    interface AliasChooser {
        String chooseClientAlias(X509KeyManager r1, X500Principal[] r2, String[] r3);

        String chooseServerAlias(X509KeyManager r1, String r2);
    }

    interface PSKCallbacks {
        String chooseClientPSKIdentity(PSKKeyManager r1, String r2);

        String chooseServerPSKIdentityHint(PSKKeyManager r1);

        SecretKey getPSKKey(PSKKeyManager r1, String r2, String r3);
    }

    static {
        EMPTY_STRING_ARRAY = new String[0];
    }

    private SSLParametersImpl(ClientSessionContext r2, ServerSessionContext r3, X509KeyManager r4, PSKKeyManager r5, X509TrustManager r6, SSLParametersImpl r7) {
        this.client_mode = true;
        this.enable_session_creation = true;
        this.applicationProtocols = EmptyArray.BYTE;
        this.clientSessionContext = r2;
        this.serverSessionContext = r3;
        this.x509KeyManager = r4;
        this.pskKeyManager = r5;
        this.x509TrustManager = r6;
        String[] r8 = r7.enabledProtocols;
        byte[] r9 = null;
        if (r8 != null) goto L5;
        String[] r10 = null;
    L6:
        this.enabledProtocols = r10;
        this.isEnabledProtocolsFiltered = r7.isEnabledProtocolsFiltered;
        String[] r11 = r7.enabledCipherSuites;
        if (r11 != null) goto L9;
        String[] r12 = null;
    L10:
        this.enabledCipherSuites = r12;
        this.client_mode = r7.client_mode;
        this.need_client_auth = r7.need_client_auth;
        this.want_client_auth = r7.want_client_auth;
        this.enable_session_creation = r7.enable_session_creation;
        this.endpointIdentificationAlgorithm = r7.endpointIdentificationAlgorithm;
        this.useCipherSuitesOrder = r7.useCipherSuitesOrder;
        this.ctVerificationEnabled = r7.ctVerificationEnabled;
        byte[] r13 = r7.sctExtension;
        if (r13 != null) goto L13;
        byte[] r14 = null;
    L14:
        this.sctExtension = r14;
        byte[] r15 = r7.ocspResponse;
        if (r15 != null) goto L17;
        byte[] r16 = null;
    L18:
        this.ocspResponse = r16;
        byte[] r17 = r7.applicationProtocols;
        if (r17 == null) goto L22;
        r9 = (byte[]) r17.clone();
    L22:
        this.applicationProtocols = r9;
        this.applicationProtocolSelector = r7.applicationProtocolSelector;
        this.useSessionTickets = r7.useSessionTickets;
        this.useSni = r7.useSni;
        this.channelIdEnabled = r7.channelIdEnabled;
        return;
    L17:
        r16 = (byte[]) r15.clone();
        goto L18
    L13:
        r14 = (byte[]) r13.clone();
        goto L14
    L9:
        r12 = (String[]) r11.clone();
        goto L10
    L5:
        r10 = (String[]) r8.clone();
        goto L6
    }

    SSLParametersImpl(KeyManager[] r2, TrustManager[] r3, SecureRandom r4, ClientSessionContext r5, ServerSessionContext r6, String[] r7) throws KeyManagementException {
        boolean r8 = true;
        this.client_mode = true;
        this.enable_session_creation = true;
        this.applicationProtocols = EmptyArray.BYTE;
        this.serverSessionContext = r6;
        this.clientSessionContext = r5;
        if (r2 != null) goto L5;
        this.x509KeyManager = getDefaultX509KeyManager();
        PSKKeyManager r9 = null;
    L6:
        this.pskKeyManager = r9;
        if (r3 != null) goto L9;
        X509TrustManager r10 = getDefaultX509TrustManager();
    L10:
        this.x509TrustManager = r10;
        if (r7 != null) goto L13;
        r7 = NativeCrypto.DEFAULT_PROTOCOLS;
    L13:
        this.enabledProtocols = (String[]) NativeCrypto.checkEnabledProtocols(r7).clone();
        if (this.x509KeyManager == null) goto L16;
    L19:
        boolean r11 = true;
    L21:
        if (this.pskKeyManager != null) goto L24;
        r8 = false;
    L24:
        this.enabledCipherSuites = getDefaultCipherSuites(r11, r8);
        return;
    L16:
        if (this.x509TrustManager != null) goto L19;
        r11 = false;
        goto L21
    L9:
        r10 = findFirstX509TrustManager(r3);
        goto L10
    L5:
        this.x509KeyManager = findFirstX509KeyManager(r2);
        r9 = findFirstPSKKeyManager(r2);
        goto L6
    }

    private static X509KeyManager createDefaultX509KeyManager() throws KeyManagementException {
        KeyManagerFactory r0 = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());     // Catch: UnrecoverableKeyException -> L7 KeyStoreException -> L10 NoSuchAlgorithmException -> L13
        r0.init(null, null);     // Catch: UnrecoverableKeyException -> L7 KeyStoreException -> L10 NoSuchAlgorithmException -> L13
        KeyManager[] r1 = r0.getKeyManagers();     // Catch: UnrecoverableKeyException -> L7 KeyStoreException -> L10 NoSuchAlgorithmException -> L13
        X509KeyManager r2 = findFirstX509KeyManager(r1);     // Catch: UnrecoverableKeyException -> L7 KeyStoreException -> L10 NoSuchAlgorithmException -> L13
        if (r2 == null) goto L6;
        return r2;
    L6:
        throw new KeyManagementException("No X509KeyManager among default KeyManagers: " + Arrays.toString(r1));     // Catch: UnrecoverableKeyException -> L7 KeyStoreException -> L10 NoSuchAlgorithmException -> L13
    L10:
        e = move-exception;
        throw new KeyManagementException(e);
    L13:
        e = move-exception;
        throw new KeyManagementException(e);
    L7:
        e = move-exception;
        throw new KeyManagementException(e);
    }

    private static X509TrustManager createDefaultX509TrustManager() throws KeyManagementException {
        TrustManagerFactory r0 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());     // Catch: KeyStoreException -> L7 NoSuchAlgorithmException -> L10
        r0.init(null);     // Catch: KeyStoreException -> L7 NoSuchAlgorithmException -> L10
        TrustManager[] r1 = r0.getTrustManagers();     // Catch: KeyStoreException -> L7 NoSuchAlgorithmException -> L10
        X509TrustManager r2 = findFirstX509TrustManager(r1);     // Catch: KeyStoreException -> L7 NoSuchAlgorithmException -> L10
        if (r2 == null) goto L6;
        return r2;
    L6:
        throw new KeyManagementException("No X509TrustManager in among default TrustManagers: " + Arrays.toString(r1));     // Catch: KeyStoreException -> L7 NoSuchAlgorithmException -> L10
    L7:
        e = move-exception;
        throw new KeyManagementException(e);
    L10:
        e = move-exception;
        throw new KeyManagementException(e);
    }

    private static String[] filterFromCipherSuites(String[] r5, Set<String> r6) {
        if (r5 != null) goto L4;
        return r5;
    L4:
        if (r5.length == 0) goto L18;
        ArrayList r0 = new ArrayList(r5.length);
        int r1 = r5.length;
        int r2 = 0;
    L7:
        if (r2 >= r1) goto L13;
        String r3 = r5[r2];
        if (r6.contains(r3) == true) goto L11;
        r0.add(r3);
    L11:
        r2 = r2 + 1;
        goto L7
    L13:
        return (String[]) r0.toArray(EMPTY_STRING_ARRAY);
    L18:
        return r5;
    }

    private static String[] filterFromProtocols(String[] r5, String r6) {
        int r1 = 0;
        if (r5.length == 1) goto L5;
    L8:
        ArrayList r0 = new ArrayList();
        int r2 = r5.length;
    L9:
        if (r1 >= r2) goto L15;
        String r3 = r5[r1];
        if (r6.equals(r3) == true) goto L13;
        r0.add(r3);
    L13:
        r1 = r1 + 1;
        goto L9
    L15:
        return (String[]) r0.toArray(EMPTY_STRING_ARRAY);
    L5:
        if (r6.equals(r5[0]) == false) goto L8;
        return EMPTY_STRING_ARRAY;
    }

    private static PSKKeyManager findFirstPSKKeyManager(KeyManager[] r4) {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L12;
        KeyManager r2 = r4[r1];
        if ((r2 instanceof PSKKeyManager) == true) goto L7;
        if (r2 == null) goto L11;
        return DuckTypedPSKKeyManager.getInstance(r2);
    L11:
        r1 = r1 + 1;
        goto L3
    L7:
        return (PSKKeyManager) r2;
    L12:
        return null;
    }

    private static X509KeyManager findFirstX509KeyManager(KeyManager[] r4) {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        KeyManager r2 = r4[r1];
        if ((r2 instanceof X509KeyManager) == true) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return (X509KeyManager) r2;
    L9:
        return null;
    }

    private static X509TrustManager findFirstX509TrustManager(TrustManager[] r4) {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L9;
        TrustManager r2 = r4[r1];
        if ((r2 instanceof X509TrustManager) == true) goto L7;
        r1 = r1 + 1;
        goto L3
    L7:
        return (X509TrustManager) r2;
    L9:
        return null;
    }

    static SSLParametersImpl getDefault() throws KeyManagementException {
        SSLParametersImpl r0 = defaultParameters;
        if (r0 != null) goto L6;
        r0 = new SSLParametersImpl(null, null, null, new ClientSessionContext(), new ServerSessionContext(), null);
        defaultParameters = r0;
    L6:
        return (SSLParametersImpl) r0.clone();
    }

    private static String[] getDefaultCipherSuites(boolean r4, boolean r5) {
        if (r4 == false) goto L9;
        if (r5 == false) goto L8;
        return SSLUtils.concat(new String[][]{NativeCrypto.DEFAULT_PSK_CIPHER_SUITES, NativeCrypto.DEFAULT_X509_CIPHER_SUITES, new String[]{"TLS_EMPTY_RENEGOTIATION_INFO_SCSV"}});
    L8:
        return SSLUtils.concat(new String[][]{NativeCrypto.DEFAULT_X509_CIPHER_SUITES, new String[]{"TLS_EMPTY_RENEGOTIATION_INFO_SCSV"}});
    L9:
        if (r5 == false) goto L13;
        return SSLUtils.concat(new String[][]{NativeCrypto.DEFAULT_PSK_CIPHER_SUITES, new String[]{"TLS_EMPTY_RENEGOTIATION_INFO_SCSV"}});
    L13:
        return new String[]{"TLS_EMPTY_RENEGOTIATION_INFO_SCSV"};
    }

    private static X509KeyManager getDefaultX509KeyManager() throws KeyManagementException {
        X509KeyManager r0 = defaultX509KeyManager;
        if (r0 != null) goto L6;
        X509KeyManager r1 = createDefaultX509KeyManager();
        defaultX509KeyManager = r1;
        return r1;
    L6:
        return r0;
    }

    static X509TrustManager getDefaultX509TrustManager() throws KeyManagementException {
        X509TrustManager r0 = defaultX509TrustManager;
        if (r0 != null) goto L6;
        X509TrustManager r1 = createDefaultX509TrustManager();
        defaultX509TrustManager = r1;
        return r1;
    L6:
        return r0;
    }

    private boolean isSniEnabledByDefault() {
        String r2 = System.getProperty("jsse.enableSNIExtension", "true");     // Catch: SecurityException -> L12
        if ("true".equalsIgnoreCase(r2) == false) goto L7;
        return true;
    L7:
        if ("false".equalsIgnoreCase(r2) == false) goto L11;
        return false;
    L11:
        throw new RuntimeException("Can only set \"jsse.enableSNIExtension\" to \"true\" or \"false\"");     // Catch: SecurityException -> L12
    L12:
        return true;
    }

    protected Object clone() {
        return super.clone();
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    SSLParametersImpl cloneWithTrustManager(X509TrustManager r9) {
        return new SSLParametersImpl(this.clientSessionContext, this.serverSessionContext, this.x509KeyManager, this.pskKeyManager, r9, this);
    }

    AlgorithmConstraints getAlgorithmConstraints() {
        return this.algorithmConstraints;
    }

    ApplicationProtocolSelectorAdapter getApplicationProtocolSelector() {
        return this.applicationProtocolSelector;
    }

    String[] getApplicationProtocols() {
        return SSLUtils.decodeProtocols(this.applicationProtocols);
    }

    ClientSessionContext getClientSessionContext() {
        return this.clientSessionContext;
    }

    boolean getEnableSessionCreation() {
        return this.enable_session_creation;
    }

    String[] getEnabledCipherSuites() {
        if (Arrays.asList(this.enabledProtocols).contains("TLSv1.3") == false) goto L7;
        return SSLUtils.concat(new String[][]{NativeCrypto.SUPPORTED_TLS_1_3_CIPHER_SUITES, this.enabledCipherSuites});
    L7:
        return (String[]) this.enabledCipherSuites.clone();
    }

    String[] getEnabledProtocols() {
        return (String[]) this.enabledProtocols.clone();
    }

    String getEndpointIdentificationAlgorithm() {
        return this.endpointIdentificationAlgorithm;
    }

    boolean getNeedClientAuth() {
        return this.need_client_auth;
    }

    byte[] getOCSPResponse() {
        return this.ocspResponse;
    }

    PSKKeyManager getPSKKeyManager() {
        return this.pskKeyManager;
    }

    Collection<SNIMatcher> getSNIMatchers() {
        if (this.sniMatchers != null) goto L7;
        return null;
    L7:
        return new ArrayList(this.sniMatchers);
    }

    AbstractSessionContext getSessionContext() {
        if (this.client_mode == false) goto L6;
        return this.clientSessionContext;
    L6:
        return this.serverSessionContext;
    }

    boolean getUseCipherSuitesOrder() {
        return this.useCipherSuitesOrder;
    }

    boolean getUseClientMode() {
        return this.client_mode;
    }

    boolean getUseSni() {
        Boolean r0 = this.useSni;
        if (r0 == null) goto L6;
        return r0.booleanValue();
    L6:
        return isSniEnabledByDefault();
    }

    boolean getWantClientAuth() {
        return this.want_client_auth;
    }

    X509KeyManager getX509KeyManager() {
        return this.x509KeyManager;
    }

    X509TrustManager getX509TrustManager() {
        return this.x509TrustManager;
    }

    boolean isCTVerificationEnabled(String r2) {
        if (r2 != null) goto L6;
        return false;
    L6:
        if (this.ctVerificationEnabled == false) goto L10;
        return true;
    L10:
        return Platform.isCTVerificationRequired(r2);
    }

    void setAlgorithmConstraints(AlgorithmConstraints r1) {
        this.algorithmConstraints = r1;
    }

    void setApplicationProtocolSelector(ApplicationProtocolSelectorAdapter r1) {
        this.applicationProtocolSelector = r1;
    }

    void setApplicationProtocols(String[] r1) {
        this.applicationProtocols = SSLUtils.encodeProtocols(r1);
    }

    void setCTVerificationEnabled(boolean r1) {
        this.ctVerificationEnabled = r1;
    }

    void setEnableSessionCreation(boolean r1) {
        this.enable_session_creation = r1;
    }

    void setEnabledCipherSuites(String[] r2) {
        this.enabledCipherSuites = NativeCrypto.checkEnabledCipherSuites(filterFromCipherSuites(r2, NativeCrypto.SUPPORTED_TLS_1_3_CIPHER_SUITES_SET));
    }

    void setEnabledProtocols(String[] r3) {
        if (r3 == null) goto L10;
        String[] r0 = filterFromProtocols(r3, "SSLv3");
        if (r3.length == r0.length) goto L6;
        boolean r4 = true;
    L7:
        this.isEnabledProtocolsFiltered = r4;
        this.enabledProtocols = (String[]) NativeCrypto.checkEnabledProtocols(r0).clone();
        return;
    L6:
        r4 = false;
        goto L7
    L10:
        throw new IllegalArgumentException("protocols == null");
    }

    void setEndpointIdentificationAlgorithm(String r1) {
        this.endpointIdentificationAlgorithm = r1;
    }

    void setNeedClientAuth(boolean r1) {
        this.need_client_auth = r1;
        this.want_client_auth = false;
    }

    void setOCSPResponse(byte[] r1) {
        this.ocspResponse = r1;
    }

    void setSCTExtension(byte[] r1) {
        this.sctExtension = r1;
    }

    void setSNIMatchers(Collection<SNIMatcher> r2) {
        if (r2 == null) goto L4;
        ArrayList r0 = new ArrayList(r2);
    L5:
        this.sniMatchers = r0;
        return;
    L4:
        r0 = null;
        goto L5
    }

    void setUseCipherSuitesOrder(boolean r1) {
        this.useCipherSuitesOrder = r1;
    }

    void setUseClientMode(boolean r1) {
        this.client_mode = r1;
    }

    void setUseSessionTickets(boolean r1) {
        this.useSessionTickets = r1;
    }

    void setUseSni(boolean r1) {
        this.useSni = Boolean.valueOf(r1);
    }

    void setWantClientAuth(boolean r1) {
        this.want_client_auth = r1;
        this.need_client_auth = false;
    }
}
