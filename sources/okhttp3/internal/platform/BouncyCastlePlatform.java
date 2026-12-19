package okhttp3.internal.platform;

import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class BouncyCastlePlatform extends Platform {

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

        @Nullable
        public final BouncyCastlePlatform buildIfSupported() {
            DefaultConstructorMarker r1 = null;
            if (isSupported() == true) goto L5;
            return null;
        L5:
            return new BouncyCastlePlatform(r1);
        }

        public final boolean isSupported() {
            return BouncyCastlePlatform.access$isSupported$cp();
        }
    }

    static {
        Companion r0 = new Companion(null);
        Companion = r0;
        boolean r1 = false;
        Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, r0.getClass().getClassLoader());     // Catch: ClassNotFoundException -> L7
        r1 = true;
    L5:
        isSupported = r1;
    }

    private BouncyCastlePlatform() {
        this.provider = new BouncyCastleJsseProvider();
    }

    public /* synthetic */ BouncyCastlePlatform(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ boolean access$isSupported$cp() {
        return isSupported;
    }

    @Override // okhttp3.internal.platform.Platform
    public void configureTlsExtensions(@NotNull SSLSocket r2, @Nullable String r3, @NotNull List<Protocol> r4) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        Intrinsics.checkNotNullParameter(r4, "protocols");
        if ((r2 instanceof BCSSLSocket) == false) goto L9;
        BCSSLSocket r5 = (BCSSLSocket) r2;
        BCSSLParameters r6 = r5.getParameters();
        Object[] r7 = Platform.Companion.alpnProtocolNames(r4).toArray(new String[0]);
        if (r7 == null) goto L8;
        r6.setApplicationProtocols((String[]) r7);
        r5.setParameters(r6);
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
        if ((r2 instanceof BCSSLSocket) == false) goto L11;
        String r3 = ((BCSSLSocket) r2).getApplicationProtocol();
        if (r3 != null) goto L7;
        boolean r0 = true;
    L8:
        if (r0 == false) goto L12;
        return null;
    L12:
        return r3;
    L7:
        r0 = Intrinsics.c(r3, "");
        goto L8
    L11:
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
    public X509TrustManager platformTrustManager() {
        TrustManagerFactory r0 = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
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

    @Override // okhttp3.internal.platform.Platform
    @Nullable
    public X509TrustManager trustManager(@NotNull SSLSocketFactory r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocketFactory");
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported with BouncyCastle");
    }
}
