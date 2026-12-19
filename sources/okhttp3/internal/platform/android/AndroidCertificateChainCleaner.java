package okhttp3.internal.platform.android;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.SuppressSignatureCheck;
import okhttp3.internal.tls.CertificateChainCleaner;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class AndroidCertificateChainCleaner extends CertificateChainCleaner {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final X509TrustManager trustManager;

    @NotNull
    private final X509TrustManagerExtensions x509TrustManagerExtensions;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @SuppressSignatureCheck
        @Nullable
        public final AndroidCertificateChainCleaner buildIfSupported(@NotNull X509TrustManager r3) {
            Intrinsics.checkNotNullParameter(r3, "trustManager");
            X509TrustManagerExtensions r1 = new X509TrustManagerExtensions(r3);     // Catch: IllegalArgumentException -> L5
        L6:
            if (r1 != null) goto L8;
            return null;
        L8:
            return new AndroidCertificateChainCleaner(r3, r1);
        L5:
            r1 = null;
            goto L6
        }
    }

    static {
        Companion = new Companion(null);
    }

    public AndroidCertificateChainCleaner(@NotNull X509TrustManager r2, @NotNull X509TrustManagerExtensions r3) {
        Intrinsics.checkNotNullParameter(r2, "trustManager");
        Intrinsics.checkNotNullParameter(r3, "x509TrustManagerExtensions");
        this.trustManager = r2;
        this.x509TrustManagerExtensions = r3;
    }

    @Override // okhttp3.internal.tls.CertificateChainCleaner
    @SuppressSignatureCheck
    @NotNull
    public List<Certificate> clean(@NotNull List<? extends Certificate> r3, @NotNull String r4) throws SSLPeerUnverifiedException {
        Intrinsics.checkNotNullParameter(r3, "chain");
        Intrinsics.checkNotNullParameter(r4, "hostname");
        Object[] r5 = r3.toArray(new X509Certificate[0]);
        if (r5 == null) goto L11;
        X509Certificate[] r6 = (X509Certificate[]) r5;
        List<X509Certificate> r7 = this.x509TrustManagerExtensions.checkServerTrusted(r6, "RSA", r4);     // Catch: CertificateException -> L7
        Intrinsics.checkNotNullExpressionValue(r7, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");     // Catch: CertificateException -> L7
        return r7;
    L7:
        e = move-exception;
        SSLPeerUnverifiedException r8 = new SSLPeerUnverifiedException(e.getMessage());
        r8.initCause(e);
        throw r8;
    L11:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public boolean equals(@Nullable Object r2) {
        if ((r2 instanceof AndroidCertificateChainCleaner) == true) goto L5;
    L7:
        return false;
    L5:
        if (((AndroidCertificateChainCleaner) r2).trustManager != this.trustManager) goto L7;
        return true;
    }

    public int hashCode() {
        return System.identityHashCode(this.trustManager);
    }
}
