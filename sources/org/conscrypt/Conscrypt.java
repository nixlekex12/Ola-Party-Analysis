package org.conscrypt;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.security.KeyManagementException;
import java.security.PrivateKey;
import java.security.Provider;
import java.util.Properties;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLContextSpi;
import javax.net.ssl.SSLEngine;
import javax.net.ssl.SSLEngineResult;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLServerSocketFactory;
import javax.net.ssl.SSLSessionContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.conscrypt.io.IoUtils;

/* JADX INFO: loaded from: classes12.dex */
public final class Conscrypt {
    private static final Version VERSION = null;
    public static final /* synthetic */ int a = 0;

    public static class ProviderBuilder {
        private String defaultTlsProtocol;
        private String name;
        private boolean provideTrustManager;

        private ProviderBuilder() {
            this.name = Platform.getDefaultProviderName();
            this.provideTrustManager = Platform.provideTrustManagerByDefault();
            this.defaultTlsProtocol = "TLSv1.3";
        }

        /* synthetic */ ProviderBuilder(AnonymousClass1 r1) {
            this();
        }

        public Provider build() {
            return new OpenSSLProvider(this.name, this.provideTrustManager, this.defaultTlsProtocol);
        }

        public ProviderBuilder defaultTlsProtocol(String r1) {
            this.defaultTlsProtocol = r1;
            return this;
        }

        @Deprecated
        public ProviderBuilder provideTrustManager() {
            return provideTrustManager(true);
        }

        public ProviderBuilder provideTrustManager(boolean r1) {
            this.provideTrustManager = r1;
            return this;
        }

        public ProviderBuilder setName(String r1) {
            this.name = r1;
            return this;
        }
    }

    public static class Version {
        private final int major;
        private final int minor;
        private final int patch;

        private Version(int r1, int r2, int r3) {
            this.major = r1;
            this.minor = r2;
            this.patch = r3;
        }

        /* synthetic */ Version(int r1, int r2, int r3, AnonymousClass1 r4) {
            this(r1, r2, r3);
        }

        public int major() {
            return this.major;
        }

        public int minor() {
            return this.minor;
        }

        public int patch() {
            return this.patch;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        InputStream r1 = null;
        Object[] r2 = 0;
        int r3 = -1;
        InputStream r4 = Conscrypt.class.getResourceAsStream("conscrypt.properties");     // Catch: Throwable -> L13 IOException -> L16
        if (r4 != null) goto L31;
        int r0 = -1;
        int r6 = -1;
    L12:
        IoUtils.closeQuietly(r4);
    L20:
        if (r3 < 0) goto L24;
        if (r6 < 0) goto L24;
        if (r0 < 0) goto L24;
        VERSION = new Version(r3, r6, r0, r2 == true ? 1 : 0);
        return;
    L24:
        VERSION = null;
        return;
    L31:
        Properties r5 = new Properties();     // Catch: Throwable -> L9 IOException -> L28
        r5.load(r4);     // Catch: Throwable -> L9 IOException -> L28
        int r7 = Integer.parseInt(r5.getProperty("org.conscrypt.version.major", "-1"));     // Catch: Throwable -> L9 IOException -> L28
        r6 = Integer.parseInt(r5.getProperty("org.conscrypt.version.minor", "-1"));     // Catch: Throwable -> L9 IOException -> L27
        r0 = Integer.parseInt(r5.getProperty("org.conscrypt.version.patch", "-1"));     // Catch: Throwable -> L9 IOException -> L26
        r3 = r7;
        goto L12
    L19:
        IoUtils.closeQuietly(r4);
        r3 = r7;
        r0 = -1;
    L18:
        r6 = -1;
    L9:
        th = th;
        r1 = r4;
    L14:
        IoUtils.closeQuietly(r1);
        throw th;
    L17:
        r7 = -1;
        goto L18
    L16:
        r4 = null;
    L13:
        th = th;
        goto L14
    }

    private Conscrypt() {
    }

    public static void checkAvailability() {
        NativeCrypto.checkAvailability();
    }

    public static byte[] exportKeyingMaterial(SSLEngine r0, String r1, byte[] r2, int r3) throws SSLException {
        return toConscrypt(r0).exportKeyingMaterial(r1, r2, r3);
    }

    public static byte[] exportKeyingMaterial(SSLSocket r0, String r1, byte[] r2, int r3) throws SSLException {
        return toConscrypt(r0).exportKeyingMaterial(r1, r2, r3);
    }

    public static String getApplicationProtocol(SSLEngine r0) {
        return toConscrypt(r0).getApplicationProtocol();
    }

    public static String getApplicationProtocol(SSLSocket r0) {
        return toConscrypt(r0).getApplicationProtocol();
    }

    public static String[] getApplicationProtocols(SSLEngine r0) {
        return toConscrypt(r0).getApplicationProtocols();
    }

    public static String[] getApplicationProtocols(SSLSocket r0) {
        return toConscrypt(r0).getApplicationProtocols();
    }

    public static byte[] getChannelId(SSLEngine r0) throws SSLException {
        return toConscrypt(r0).getChannelId();
    }

    public static byte[] getChannelId(SSLSocket r0) throws SSLException {
        return toConscrypt(r0).getChannelId();
    }

    public static synchronized ConscryptHostnameVerifier getDefaultHostnameVerifier(TrustManager r1) {
        monitor-enter(Conscrypt.class);
        ConscryptHostnameVerifier r0 = TrustManagerImpl.getDefaultHostnameVerifier();     // Catch: Throwable -> L7
        monitor-exit(Conscrypt.class);
        return r0;
    L7:
        th = move-exception;
        throw th;
    }

    public static X509TrustManager getDefaultX509TrustManager() throws KeyManagementException {
        checkAvailability();
        return SSLParametersImpl.getDefaultX509TrustManager();
    }

    public static String getHostname(SSLEngine r0) {
        return toConscrypt(r0).getHostname();
    }

    public static String getHostname(SSLSocket r0) {
        return toConscrypt(r0).getHostname();
    }

    public static String getHostnameOrIP(SSLSocket r0) {
        return toConscrypt(r0).getHostnameOrIP();
    }

    public static ConscryptHostnameVerifier getHostnameVerifier(TrustManager r0) {
        return toConscrypt(r0).getHostnameVerifier();
    }

    public static byte[] getTlsUnique(SSLEngine r0) {
        return toConscrypt(r0).getTlsUnique();
    }

    public static byte[] getTlsUnique(SSLSocket r0) {
        return toConscrypt(r0).getTlsUnique();
    }

    public static boolean isAvailable() {
        checkAvailability();     // Catch: Throwable -> L5
        return true;
    L5:
        return false;
    }

    public static boolean isConscrypt(Provider r0) {
        return r0 instanceof OpenSSLProvider;
    }

    public static boolean isConscrypt(SSLContext r0) {
        return r0.getProvider() instanceof OpenSSLProvider;
    }

    public static boolean isConscrypt(SSLEngine r0) {
        return r0 instanceof AbstractConscryptEngine;
    }

    public static boolean isConscrypt(SSLServerSocketFactory r0) {
        return r0 instanceof OpenSSLServerSocketFactoryImpl;
    }

    public static boolean isConscrypt(SSLSocket r0) {
        return r0 instanceof AbstractConscryptSocket;
    }

    public static boolean isConscrypt(SSLSocketFactory r0) {
        return r0 instanceof OpenSSLSocketFactoryImpl;
    }

    public static boolean isConscrypt(TrustManager r0) {
        return r0 instanceof TrustManagerImpl;
    }

    public static int maxEncryptedPacketLength() {
        return 16709;
    }

    public static int maxSealOverhead(SSLEngine r0) {
        return toConscrypt(r0).maxSealOverhead();
    }

    public static SSLContextSpi newPreferredSSLContextSpi() {
        checkAvailability();
        return OpenSSLContextImpl.getPreferred();
    }

    public static Provider newProvider() {
        checkAvailability();
        return new OpenSSLProvider();
    }

    @Deprecated
    public static Provider newProvider(String r1) {
        checkAvailability();
        return newProviderBuilder().setName(r1).build();
    }

    public static ProviderBuilder newProviderBuilder() {
        return new ProviderBuilder(null);
    }

    public static void setApplicationProtocolSelector(SSLEngine r0, ApplicationProtocolSelector r1) {
        toConscrypt(r0).setApplicationProtocolSelector(r1);
    }

    public static void setApplicationProtocolSelector(SSLSocket r0, ApplicationProtocolSelector r1) {
        toConscrypt(r0).setApplicationProtocolSelector(r1);
    }

    public static void setApplicationProtocols(SSLEngine r0, String[] r1) {
        toConscrypt(r0).setApplicationProtocols(r1);
    }

    public static void setApplicationProtocols(SSLSocket r0, String[] r1) {
        toConscrypt(r0).setApplicationProtocols(r1);
    }

    public static void setBufferAllocator(SSLEngine r0, BufferAllocator r1) {
        toConscrypt(r0).setBufferAllocator(r1);
    }

    public static void setBufferAllocator(SSLSocket r1, BufferAllocator r2) {
        AbstractConscryptSocket r3 = toConscrypt(r1);
        if ((r3 instanceof ConscryptEngineSocket) == false) goto L6;
        ((ConscryptEngineSocket) r3).setBufferAllocator(r2);
        return;
    }

    public static void setChannelIdEnabled(SSLEngine r0, boolean r1) {
        toConscrypt(r0).setChannelIdEnabled(r1);
    }

    public static void setChannelIdEnabled(SSLSocket r0, boolean r1) {
        toConscrypt(r0).setChannelIdEnabled(r1);
    }

    public static void setChannelIdPrivateKey(SSLEngine r0, PrivateKey r1) {
        toConscrypt(r0).setChannelIdPrivateKey(r1);
    }

    public static void setChannelIdPrivateKey(SSLSocket r0, PrivateKey r1) {
        toConscrypt(r0).setChannelIdPrivateKey(r1);
    }

    public static void setClientSessionCache(SSLContext r2, SSLClientSessionCache r3) {
        SSLSessionContext r4 = r2.getClientSessionContext();
        if ((r4 instanceof ClientSessionContext) == false) goto L7;
        ((ClientSessionContext) r4).setPersistentCache(r3);
        return;
    L7:
        throw new IllegalArgumentException("Not a conscrypt client context: " + r4.getClass().getName());
    }

    public static void setDefaultBufferAllocator(BufferAllocator r0) {
        ConscryptEngine.setDefaultBufferAllocator(r0);
    }

    public static synchronized void setDefaultHostnameVerifier(ConscryptHostnameVerifier r1) {
        monitor-enter(Conscrypt.class);
        TrustManagerImpl.setDefaultHostnameVerifier(r1);     // Catch: Throwable -> L7
        monitor-exit(Conscrypt.class);
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void setHandshakeListener(SSLEngine r0, HandshakeListener r1) {
        toConscrypt(r0).setHandshakeListener(r1);
    }

    public static void setHostname(SSLEngine r0, String r1) {
        toConscrypt(r0).setHostname(r1);
    }

    public static void setHostname(SSLSocket r0, String r1) {
        toConscrypt(r0).setHostname(r1);
    }

    public static void setHostnameVerifier(TrustManager r0, ConscryptHostnameVerifier r1) {
        toConscrypt(r0).setHostnameVerifier(r1);
    }

    public static void setServerSessionCache(SSLContext r2, SSLServerSessionCache r3) {
        SSLSessionContext r4 = r2.getServerSessionContext();
        if ((r4 instanceof ServerSessionContext) == false) goto L7;
        ((ServerSessionContext) r4).setPersistentCache(r3);
        return;
    L7:
        throw new IllegalArgumentException("Not a conscrypt client context: " + r4.getClass().getName());
    }

    public static void setUseEngineSocket(SSLServerSocketFactory r0, boolean r1) {
        toConscrypt(r0).setUseEngineSocket(r1);
    }

    public static void setUseEngineSocket(SSLSocketFactory r0, boolean r1) {
        toConscrypt(r0).setUseEngineSocket(r1);
    }

    public static void setUseEngineSocketByDefault(boolean r0) {
        OpenSSLSocketFactoryImpl.setUseEngineSocketByDefault(r0);
        OpenSSLServerSocketFactoryImpl.setUseEngineSocketByDefault(r0);
    }

    public static void setUseSessionTickets(SSLEngine r0, boolean r1) {
        toConscrypt(r0).setUseSessionTickets(r1);
    }

    public static void setUseSessionTickets(SSLSocket r0, boolean r1) {
        toConscrypt(r0).setUseSessionTickets(r1);
    }

    private static AbstractConscryptEngine toConscrypt(SSLEngine r3) {
        if (isConscrypt(r3) == false) goto L7;
        return (AbstractConscryptEngine) r3;
    L7:
        throw new IllegalArgumentException("Not a conscrypt engine: " + r3.getClass().getName());
    }

    private static AbstractConscryptSocket toConscrypt(SSLSocket r3) {
        if (isConscrypt(r3) == false) goto L7;
        return (AbstractConscryptSocket) r3;
    L7:
        throw new IllegalArgumentException("Not a conscrypt socket: " + r3.getClass().getName());
    }

    private static OpenSSLServerSocketFactoryImpl toConscrypt(SSLServerSocketFactory r3) {
        if (isConscrypt(r3) == false) goto L7;
        return (OpenSSLServerSocketFactoryImpl) r3;
    L7:
        throw new IllegalArgumentException("Not a conscrypt server socket factory: " + r3.getClass().getName());
    }

    private static OpenSSLSocketFactoryImpl toConscrypt(SSLSocketFactory r3) {
        if (isConscrypt(r3) == false) goto L7;
        return (OpenSSLSocketFactoryImpl) r3;
    L7:
        throw new IllegalArgumentException("Not a conscrypt socket factory: " + r3.getClass().getName());
    }

    private static TrustManagerImpl toConscrypt(TrustManager r3) {
        if (isConscrypt(r3) == false) goto L7;
        return (TrustManagerImpl) r3;
    L7:
        throw new IllegalArgumentException("Not a Conscrypt trust manager: " + r3.getClass().getName());
    }

    public static SSLEngineResult unwrap(SSLEngine r7, ByteBuffer[] r8, int r9, int r10, ByteBuffer[] r11, int r12, int r13) throws SSLException {
        return toConscrypt(r7).unwrap(r8, r9, r10, r11, r12, r13);
    }

    public static SSLEngineResult unwrap(SSLEngine r0, ByteBuffer[] r1, ByteBuffer[] r2) throws SSLException {
        return toConscrypt(r0).unwrap(r1, r2);
    }

    public static Version version() {
        return VERSION;
    }

    public static ConscryptHostnameVerifier wrapHostnameVerifier(final HostnameVerifier r1) {
        return new AnonymousClass1(r1);
    }
}
