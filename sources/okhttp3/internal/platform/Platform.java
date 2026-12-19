package okhttp3.internal.platform;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.internal.Util;
import okhttp3.internal.platform.android.AndroidLog;
import okhttp3.internal.tls.BasicCertificateChainCleaner;
import okhttp3.internal.tls.BasicTrustRootIndex;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import okio.Buffer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class Platform {

    @NotNull
    public static final Companion Companion = null;
    private static final Logger logger = null;

    @NotNull
    private static volatile Platform platform;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ Platform access$findPlatform(Companion r0) {
            return r0.findPlatform();
        }

        private final Platform findAndroidPlatform() {
            AndroidLog.INSTANCE.enable();
            Platform r0 = Android10Platform.Companion.buildIfSupported();
            if (r0 != null) goto L6;
            Platform r1 = AndroidPlatform.Companion.buildIfSupported();
            Intrinsics.e(r1);
            return r1;
        L6:
            return r0;
        }

        private final Platform findJvmPlatform() {
            if (isConscryptPreferred() == false) goto L8;
            ConscryptPlatform r0 = ConscryptPlatform.Companion.buildIfSupported();
            if (r0 == null) goto L8;
            return r0;
        L8:
            if (isBouncyCastlePreferred() == false) goto L13;
            BouncyCastlePlatform r1 = BouncyCastlePlatform.Companion.buildIfSupported();
            if (r1 == null) goto L13;
            return r1;
        L13:
            if (isOpenJSSEPreferred() == false) goto L17;
            OpenJSSEPlatform r2 = OpenJSSEPlatform.Companion.buildIfSupported();
            if (r2 == null) goto L17;
            return r2;
        L17:
            Jdk9Platform r3 = Jdk9Platform.Companion.buildIfSupported();
            if (r3 == null) goto L20;
            return r3;
        L20:
            Platform r4 = Jdk8WithJettyBootPlatform.Companion.buildIfSupported();
            if (r4 == null) goto L24;
            return r4;
        L24:
            return new Platform();
        }

        private final Platform findPlatform() {
            if (isAndroid() == false) goto L6;
            return findAndroidPlatform();
        L6:
            return findJvmPlatform();
        }

        private final boolean isBouncyCastlePreferred() {
            return Intrinsics.c("BC", Security.getProviders()[0].getName());
        }

        private final boolean isConscryptPreferred() {
            return Intrinsics.c("Conscrypt", Security.getProviders()[0].getName());
        }

        private final boolean isOpenJSSEPreferred() {
            return Intrinsics.c("OpenJSSE", Security.getProviders()[0].getName());
        }

        public static /* synthetic */ void resetForTests$default(Companion r0, Platform r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = r0.findPlatform();
        L5:
            r0.resetForTests(r1);
        }

        @NotNull
        public final List<String> alpnProtocolNames(@NotNull List<? extends Protocol> r5) {
            Intrinsics.checkNotNullParameter(r5, "protocols");
            ArrayList r0 = new ArrayList();
            Iterator<T> r6 = r5.iterator();
        L4:
            if (r6.hasNext() == false) goto L11;
            Object r1 = r6.next();
            if (((Protocol) r1) == Protocol.HTTP_1_0) goto L8;
            boolean r2 = true;
        L9:
            if (r2 == false) goto L4;
            r0.add(r1);
            goto L4
        L8:
            r2 = false;
            goto L9
        L11:
            ArrayList r7 = new ArrayList(r.w(r0, 10));
            Iterator r3 = r0.iterator();
        L13:
            if (r3.hasNext() == false) goto L15;
            r7.add(((Protocol) r3.next()).toString());
            goto L13
        L15:
            return r7;
        }

        @NotNull
        public final byte[] concatLengthPrefixed(@NotNull List<? extends Protocol> r4) {
            Intrinsics.checkNotNullParameter(r4, "protocols");
            Buffer r0 = new Buffer();
            Iterator<String> r5 = alpnProtocolNames(r4).iterator();
        L4:
            if (r5.hasNext() == false) goto L7;
            String r1 = r5.next();
            r0.writeByte(r1.length());
            r0.writeUtf8(r1);
            goto L4
        L7:
            return r0.readByteArray();
        }

        @JvmStatic
        @NotNull
        public final Platform get() {
            return Platform.access$getPlatform$cp();
        }

        public final boolean isAndroid() {
            return Intrinsics.c("Dalvik", System.getProperty("java.vm.name"));
        }

        public final void resetForTests(@NotNull Platform r2) {
            Intrinsics.checkNotNullParameter(r2, "platform");
            Platform.access$setPlatform$cp(r2);
        }
    }

    static {
        Companion r0 = new Companion(null);
        Companion = r0;
        platform = Companion.access$findPlatform(r0);
        logger = Logger.getLogger(OkHttpClient.class.getName());
    }

    public Platform() {
    }

    public static final /* synthetic */ Platform access$getPlatform$cp() {
        return platform;
    }

    public static final /* synthetic */ void access$setPlatform$cp(Platform r0) {
        platform = r0;
    }

    @JvmStatic
    @NotNull
    public static final Platform get() {
        return Companion.get();
    }

    public static /* synthetic */ void log$default(Platform r1, String r2, int r3, Throwable r4, int r5, Object r6) {
        if (r6 != null) goto L12;
        if ((r5 & 2) == 0) goto L7;
        r3 = 4;
    L7:
        if ((r5 & 4) == 0) goto L9;
        r4 = null;
    L9:
        r1.log(r2, r3, r4);
        return;
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
    }

    public void afterHandshake(@NotNull SSLSocket r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
    }

    @NotNull
    public CertificateChainCleaner buildCertificateChainCleaner(@NotNull X509TrustManager r2) {
        Intrinsics.checkNotNullParameter(r2, "trustManager");
        return new BasicCertificateChainCleaner(buildTrustRootIndex(r2));
    }

    @NotNull
    public TrustRootIndex buildTrustRootIndex(@NotNull X509TrustManager r3) {
        Intrinsics.checkNotNullParameter(r3, "trustManager");
        X509Certificate[] r4 = r3.getAcceptedIssuers();
        Intrinsics.checkNotNullExpressionValue(r4, "trustManager.acceptedIssuers");
        return new BasicTrustRootIndex((X509Certificate[]) Arrays.copyOf(r4, r4.length));
    }

    public void configureTlsExtensions(@NotNull SSLSocket r1, @Nullable String r2, @NotNull List<Protocol> r3) {
        Intrinsics.checkNotNullParameter(r1, "sslSocket");
        Intrinsics.checkNotNullParameter(r3, "protocols");
    }

    public void connectSocket(@NotNull Socket r2, @NotNull InetSocketAddress r3, int r4) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "socket");
        Intrinsics.checkNotNullParameter(r3, "address");
        r2.connect(r3, r4);
    }

    @NotNull
    public final String getPrefix() {
        return "OkHttp";
    }

    @Nullable
    public String getSelectedProtocol(@NotNull SSLSocket r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        return null;
    }

    @Nullable
    public Object getStackTraceForCloseable(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "closer");
        if (logger.isLoggable(Level.FINE) == true) goto L7;
        return null;
    L7:
        return new Throwable(r3);
    }

    public boolean isCleartextTrafficPermitted(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "hostname");
        return true;
    }

    public void log(@NotNull String r2, int r3, @Nullable Throwable r4) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        if (r3 != 5) goto L5;
        Level r5 = Level.WARNING;
    L6:
        logger.log(r5, r2, r4);
        return;
    L5:
        r5 = Level.INFO;
        goto L6
    }

    public void logCloseableLeak(@NotNull String r2, @Nullable Object r3) {
        Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
        if (r3 != null) goto L5;
        r2 = Intrinsics.o(r2, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
    L5:
        log(r2, 5, (Throwable) r3);
    }

    @NotNull
    public SSLContext newSSLContext() {
        SSLContext r0 = SSLContext.getInstance("TLS");
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance(\"TLS\")");
        return r0;
    }

    @NotNull
    public SSLSocketFactory newSslSocketFactory(@NotNull X509TrustManager r4) {
        Intrinsics.checkNotNullParameter(r4, "trustManager");
        SSLContext r0 = newSSLContext();     // Catch: GeneralSecurityException -> L5
        r0.init(null, new TrustManager[]{r4}, null);     // Catch: GeneralSecurityException -> L5
        SSLSocketFactory r5 = r0.getSocketFactory();     // Catch: GeneralSecurityException -> L5
        Intrinsics.checkNotNullExpressionValue(r5, "newSSLContext().apply {\n…ll)\n      }.socketFactory");     // Catch: GeneralSecurityException -> L5
        return r5;
    L5:
        e = move-exception;
        throw new AssertionError(Intrinsics.o("No System TLS: ", e), e);
    }

    @NotNull
    public X509TrustManager platformTrustManager() {
        TrustManagerFactory r0 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        r0.init(null);
        TrustManager[] r1 = r0.getTrustManagers();
        Intrinsics.e(r1);
        boolean r2 = true;
        if (r1.length == 1) goto L5;
    L7:
        r2 = false;
    L8:
        if (r2 == false) goto L15;
        TrustManager r3 = r1[0];
        if (r3 == null) goto L14;
        return (X509TrustManager) r3;
    L14:
        throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
    L15:
        String r4 = Arrays.toString(r1);
        Intrinsics.checkNotNullExpressionValue(r4, "toString(this)");
        throw new IllegalStateException(Intrinsics.o("Unexpected default trust managers: ", r4).toString());
    L5:
        if ((r1[0] instanceof X509TrustManager) == false) goto L7;
        goto L7
    }

    @NotNull
    public String toString() {
        String r0 = getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(r0, "javaClass.simpleName");
        return r0;
    }

    @Nullable
    public X509TrustManager trustManager(@NotNull SSLSocketFactory r4) {
        Intrinsics.checkNotNullParameter(r4, "sslSocketFactory");
        Class<?> r1 = Class.forName("sun.security.ssl.SSLContextImpl");     // Catch: RuntimeException -> L8 ClassNotFoundException -> L14
        Intrinsics.checkNotNullExpressionValue(r1, "sslContextClass");     // Catch: RuntimeException -> L8 ClassNotFoundException -> L14
        Object r5 = Util.readFieldOrNull(r4, r1, "context");     // Catch: RuntimeException -> L8 ClassNotFoundException -> L14
        if (r5 != null) goto L6;
        return null;
    L6:
        goto L18
    L13:
        return (X509TrustManager) Util.readFieldOrNull(r5, X509TrustManager.class, "trustManager");
    L8:
        e = move-exception;
        if (Intrinsics.c(e.getClass().getName(), "java.lang.reflect.InaccessibleObjectException") == true) goto L17;
        throw e;
    L17:
        return null;
    L18:
        return null;
    }
}
