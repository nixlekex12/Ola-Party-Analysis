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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.openjsse.javax.net.ssl.SSLParameters;
import org.openjsse.net.ssl.OpenJSSE;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class OpenJSSEPlatform extends Platform {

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
        public final OpenJSSEPlatform buildIfSupported() {
            DefaultConstructorMarker r1 = null;
            if (isSupported() == true) goto L5;
            return null;
        L5:
            return new OpenJSSEPlatform(r1);
        }

        public final boolean isSupported() {
            return OpenJSSEPlatform.access$isSupported$cp();
        }
    }

    static {
        Companion r0 = new Companion(null);
        Companion = r0;
        boolean r1 = false;
        Class.forName("org.openjsse.net.ssl.OpenJSSE", false, r0.getClass().getClassLoader());     // Catch: ClassNotFoundException -> L7
        r1 = true;
    L5:
        isSupported = r1;
    }

    private OpenJSSEPlatform() {
        this.provider = new OpenJSSE();
    }

    public /* synthetic */ OpenJSSEPlatform(DefaultConstructorMarker r1) {
        this();
    }

    public static final /* synthetic */ boolean access$isSupported$cp() {
        return isSupported;
    }

    @Override // okhttp3.internal.platform.Platform
    public void configureTlsExtensions(@NotNull SSLSocket r3, @Nullable String r4, @NotNull List<Protocol> r5) {
        Intrinsics.checkNotNullParameter(r3, "sslSocket");
        Intrinsics.checkNotNullParameter(r5, "protocols");
        if ((r3 instanceof org.openjsse.javax.net.ssl.SSLSocket) == false) goto L11;
        org.openjsse.javax.net.ssl.SSLSocket r6 = (org.openjsse.javax.net.ssl.SSLSocket) r3;
        SSLParameters r7 = r6.getSSLParameters();
        if ((r7 instanceof SSLParameters) == false) goto L13;
        List<String> r8 = Platform.Companion.alpnProtocolNames(r5);
        SSLParameters r0 = r7;
        Object[] r9 = r8.toArray(new String[0]);
        if (r9 == null) goto L10;
        r0.setApplicationProtocols((String[]) r9);
        r6.setSSLParameters(r7);
        return;
    L10:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    L13:
        return;
    L11:
        super.configureTlsExtensions(r3, r4, r5);
    }

    @Override // okhttp3.internal.platform.Platform
    @Nullable
    public String getSelectedProtocol(@NotNull SSLSocket r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        if ((r2 instanceof org.openjsse.javax.net.ssl.SSLSocket) == false) goto L11;
        String r3 = ((org.openjsse.javax.net.ssl.SSLSocket) r2).getApplicationProtocol();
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
        SSLContext r0 = SSLContext.getInstance("TLSv1.3", this.provider);
        Intrinsics.checkNotNullExpressionValue(r0, "getInstance(\"TLSv1.3\", provider)");
        return r0;
    }

    @Override // okhttp3.internal.platform.Platform
    @NotNull
    public X509TrustManager platformTrustManager() {
        TrustManagerFactory r0 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm(), this.provider);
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
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported with OpenJSSE");
    }
}
