package okhttp3.internal.platform.android;

import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class StandardAndroidSocketAdapter extends AndroidSocketAdapter {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final Class<?> paramClass;

    @NotNull
    private final Class<? super SSLSocketFactory> sslSocketFactoryClass;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static /* synthetic */ SocketAdapter buildIfSupported$default(Companion r0, String r1, int r2, Object r3) {
            if ((r2 & 1) == 0) goto L6;
            r1 = "com.android.org.conscrypt";
        L6:
            return r0.buildIfSupported(r1);
        }

        @Nullable
        public final SocketAdapter buildIfSupported(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "packageName");
            Class<?> r0 = Class.forName(Intrinsics.o(r5, ".OpenSSLSocketImpl"));     // Catch: Exception -> L5
            Class<?> r1 = Class.forName(Intrinsics.o(r5, ".OpenSSLSocketFactoryImpl"));     // Catch: Exception -> L5
            Class<?> r6 = Class.forName(Intrinsics.o(r5, ".SSLParametersImpl"));     // Catch: Exception -> L5
            Intrinsics.checkNotNullExpressionValue(r6, "paramsClass");     // Catch: Exception -> L5
            return new StandardAndroidSocketAdapter(r0, r1, r6);
        L5:
            e = move-exception;
            Platform.Companion.get().log("unable to load android socket classes", 5, e);
            return null;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public StandardAndroidSocketAdapter(@NotNull Class<? super SSLSocket> r2, @NotNull Class<? super SSLSocketFactory> r3, @NotNull Class<?> r4) {
        Intrinsics.checkNotNullParameter(r2, "sslSocketClass");
        Intrinsics.checkNotNullParameter(r3, "sslSocketFactoryClass");
        Intrinsics.checkNotNullParameter(r4, "paramClass");
        super(r2);
        this.sslSocketFactoryClass = r3;
        this.paramClass = r4;
    }

    @Override // okhttp3.internal.platform.android.AndroidSocketAdapter, okhttp3.internal.platform.android.SocketAdapter
    public boolean matchesSocketFactory(@NotNull SSLSocketFactory r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocketFactory");
        return this.sslSocketFactoryClass.isInstance(r2);
    }

    @Override // okhttp3.internal.platform.android.AndroidSocketAdapter, okhttp3.internal.platform.android.SocketAdapter
    @Nullable
    public X509TrustManager trustManager(@NotNull SSLSocketFactory r3) {
        Intrinsics.checkNotNullParameter(r3, "sslSocketFactory");
        Object r4 = Util.readFieldOrNull(r3, this.paramClass, "sslParameters");
        Intrinsics.e(r4);
        X509TrustManager r0 = (X509TrustManager) Util.readFieldOrNull(r4, X509TrustManager.class, "x509TrustManager");
        if (r0 == null) goto L5;
        return r0;
    L5:
        return (X509TrustManager) Util.readFieldOrNull(r4, X509TrustManager.class, "trustManager");
    }
}
