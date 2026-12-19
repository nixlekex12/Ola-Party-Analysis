package okhttp3.internal.platform;

import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.Protocol;
import okhttp3.internal.SuppressSignatureCheck;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class Jdk9Platform extends Platform {

    @NotNull
    public static final Companion Companion = null;
    private static final boolean isAvailable = false;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final Jdk9Platform buildIfSupported() {
            if (isAvailable() == true) goto L7;
            return null;
        L7:
            return new Jdk9Platform();
        }

        public final boolean isAvailable() {
            return Jdk9Platform.access$isAvailable$cp();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Integer r1 = null;
        Companion = new Companion(0 == true ? 1 : 0);
        String r0 = System.getProperty("java.specification.version");
        if (r0 == null) goto L6;
        r1 = h.n(r0);
    L6:
        boolean r2 = true;
        if (r1 != null) goto L9;
        SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]);     // Catch: NoSuchMethodException -> L15
    L13:
        isAvailable = r2;
        return;
    L11:
        r2 = false;
        goto L13
    L9:
        if (r1.intValue() < 9) goto L11;
        goto L11
    }

    public Jdk9Platform() {
    }

    public static final /* synthetic */ boolean access$isAvailable$cp() {
        return isAvailable;
    }

    @Override // okhttp3.internal.platform.Platform
    @SuppressSignatureCheck
    public void configureTlsExtensions(@NotNull SSLSocket r2, @Nullable String r3, @NotNull List<Protocol> r4) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        Intrinsics.checkNotNullParameter(r4, "protocols");
        SSLParameters r5 = r2.getSSLParameters();
        Object[] r6 = Platform.Companion.alpnProtocolNames(r4).toArray(new String[0]);
        if (r6 == null) goto L7;
        a.a(r5, (String[]) r6);
        r2.setSSLParameters(r5);
        return;
    L7:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @Override // okhttp3.internal.platform.Platform
    @SuppressSignatureCheck
    @Nullable
    public String getSelectedProtocol(@NotNull SSLSocket r3) {
        Intrinsics.checkNotNullParameter(r3, "sslSocket");
        String r4 = b.a(r3);     // Catch: UnsupportedOperationException -> L11
        if (r4 != null) goto L6;
        boolean r1 = true;
    L7:
        if (r1 == false) goto L10;
        return null;
    L10:
        return r4;
    L6:
        r1 = Intrinsics.c(r4, "");     // Catch: UnsupportedOperationException -> L11
    L15:
        return null;
    }

    @Override // okhttp3.internal.platform.Platform
    @Nullable
    public X509TrustManager trustManager(@NotNull SSLSocketFactory r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocketFactory");
        throw new UnsupportedOperationException("clientBuilder.sslSocketFactory(SSLSocketFactory) not supported on JDK 9+");
    }
}
