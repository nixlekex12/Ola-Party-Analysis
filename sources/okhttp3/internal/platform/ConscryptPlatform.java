package okhttp3.internal.platform;

import java.security.Provider;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import org.conscrypt.Conscrypt;
import org.conscrypt.ConscryptHostnameVerifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class ConscryptPlatform extends Platform {

    @NotNull
    public static final Companion Companion = null;
    private static final boolean isSupported = false;

    @NotNull
    private final Provider provider;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ boolean atLeastVersion$default(Companion r1, int r2, int r3, int r4, int r5, Object r6) {
            if ((r5 & 2) == 0) goto L6;
            r3 = 0;
        L6:
            if ((r5 & 4) == 0) goto L9;
            r4 = 0;
        L9:
            return r1.atLeastVersion(r2, r3, r4);
        }

        public final boolean atLeastVersion(int r5, int r6, int r7) {
            Conscrypt.Version r0 = Conscrypt.version();
            if (r0.major() == r5) goto L10;
            if (r0.major() > r5) goto L21;
            return false;
        L21:
            return true;
        L10:
            if (r0.minor() == r6) goto L17;
            if (r0.minor() > r6) goto L22;
            return false;
        L22:
            return true;
        L17:
            if (r0.patch() >= r7) goto L23;
            return false;
        L23:
            return true;
        }

        @Nullable
        public final ConscryptPlatform buildIfSupported() {
            DefaultConstructorMarker r1 = null;
            if (isSupported() == true) goto L5;
            return null;
        L5:
            return new ConscryptPlatform(r1);
        }

        public final boolean isSupported() {
            return ConscryptPlatform.access$isSupported$cp();
        }
    }

    @Metadata
    public static final class DisabledHostnameVerifier implements ConscryptHostnameVerifier {

        @NotNull
        public static final DisabledHostnameVerifier INSTANCE = null;

        static {
            INSTANCE = new DisabledHostnameVerifier();
        }

        private DisabledHostnameVerifier() {
        }

        public final boolean verify(@Nullable String r1, @Nullable SSLSession r2) {
            return true;
        }

        @Override // org.conscrypt.ConscryptHostnameVerifier
        public boolean verify(@Nullable X509Certificate[] r1, @Nullable String r2, @Nullable SSLSession r3) {
            return true;
        }
    }

    static {
        Companion r0 = new Companion(null);
        Companion = r0;
        boolean r1 = false;
        Class.forName("org.conscrypt.Conscrypt$Version", false, r0.getClass().getClassLoader());     // Catch: Throwable -> L10
        if (Conscrypt.isAvailable() == false) goto L8;
        if (r0.atLeastVersion(2, 1, 0) == false) goto L8;
        r1 = true;
    L8:
        isSupported = r1;
    }

    private ConscryptPlatform() {
        Provider r0 = Conscrypt.newProvider();
        Intrinsics.checkNotNullExpressionValue(r0, "newProvider()");
        this.provider = r0;
    }

    public /* synthetic */ ConscryptPlatform(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ boolean access$isSupported$cp() {
        return isSupported;
    }

    @Override // okhttp3.internal.platform.Platform
    public void configureTlsExtensions(@NotNull SSLSocket r2, @Nullable String r3, @NotNull List<Protocol> r4) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        Intrinsics.checkNotNullParameter(r4, "protocols");
        if (Conscrypt.isConscrypt(r2) == false) goto L9;
        Conscrypt.setUseSessionTickets(r2, true);
        Object[] r5 = Platform.Companion.alpnProtocolNames(r4).toArray(new String[0]);
        if (r5 == null) goto L8;
        Conscrypt.setApplicationProtocols(r2, (String[]) r5);
        return;
    L8:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    L9:
        super.configureTlsExtensions(r2, r3, r4);
    }

    @Override // okhttp3.internal.platform.Platform
    @Nullable
    public String getSelectedProtocol(@NotNull SSLSocket r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        if (Conscrypt.isConscrypt(r2) == false) goto L6;
        return Conscrypt.getApplicationProtocol(r2);
    L6:
        return super.getSelectedProtocol(r2);
    }

    @Override // okhttp3.internal.platform.Platform
    @NotNull
    public SSLContext newSSLContext() {
        SSLContext r0 = SSLContext.getInstance("TLS", this.provider);
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance(\"TLS\", provider)");
        return r0;
    }

    @Override // okhttp3.internal.platform.Platform
    @NotNull
    public SSLSocketFactory newSslSocketFactory(@NotNull X509TrustManager r4) {
        Intrinsics.checkNotNullParameter(r4, "trustManager");
        SSLContext r0 = newSSLContext();
        r0.init(null, new TrustManager[]{r4}, null);
        SSLSocketFactory r5 = r0.getSocketFactory();
        Intrinsics.checkNotNullExpressionValue(r5, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return r5;
    }

    @Override // okhttp3.internal.platform.Platform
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
        X509TrustManager r4 = (X509TrustManager) r3;
        Conscrypt.setHostnameVerifier(r4, DisabledHostnameVerifier.INSTANCE);
        return r4;
    L14:
        throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
    L15:
        String r5 = Arrays.toString(r1);
        Intrinsics.checkNotNullExpressionValue(r5, "toString(this)");
        throw new IllegalStateException(Intrinsics.o("Unexpected default trust managers: ", r5).toString());
    L5:
        if ((r1[0] instanceof X509TrustManager) == false) goto L7;
        goto L7
    }

    @Override // okhttp3.internal.platform.Platform
    @Nullable
    public X509TrustManager trustManager(@NotNull SSLSocketFactory r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocketFactory");
        return null;
    }
}
