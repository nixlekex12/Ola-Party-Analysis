package okhttp3.internal.platform.android;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import okhttp3.internal.platform.ConscryptPlatform;
import okhttp3.internal.platform.Platform;
import org.conscrypt.Conscrypt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class ConscryptSocketAdapter implements SocketAdapter {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final DeferredSocketAdapter.Factory factory = null;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final DeferredSocketAdapter.Factory getFactory() {
            return ConscryptSocketAdapter.access$getFactory$cp();
        }
    }

    static {
        Companion = new Companion(null);
        factory = new ConscryptSocketAdapter$Companion$factory$1();
    }

    public ConscryptSocketAdapter() {
    }

    public static final /* synthetic */ DeferredSocketAdapter.Factory access$getFactory$cp() {
        return factory;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public void configureTlsExtensions(@NotNull SSLSocket r1, @Nullable String r2, @NotNull List<? extends Protocol> r3) {
        Intrinsics.checkNotNullParameter(r1, "sslSocket");
        Intrinsics.checkNotNullParameter(r3, "protocols");
        if (matchesSocket(r1) == false) goto L9;
        Conscrypt.setUseSessionTickets(r1, true);
        Object[] r4 = Platform.Companion.alpnProtocolNames(r3).toArray(new String[0]);
        if (r4 == null) goto L8;
        Conscrypt.setApplicationProtocols(r1, (String[]) r4);
        return;
    L8:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    @Nullable
    public String getSelectedProtocol(@NotNull SSLSocket r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        if (matchesSocket(r2) == true) goto L7;
        return null;
    L7:
        return Conscrypt.getApplicationProtocol(r2);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public boolean isSupported() {
        return ConscryptPlatform.Companion.isSupported();
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public boolean matchesSocket(@NotNull SSLSocket r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        return Conscrypt.isConscrypt(r2);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public boolean matchesSocketFactory(@NotNull SSLSocketFactory r1) {
        return SocketAdapter.DefaultImpls.matchesSocketFactory(this, r1);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    @Nullable
    public X509TrustManager trustManager(@NotNull SSLSocketFactory r1) {
        return SocketAdapter.DefaultImpls.trustManager(this, r1);
    }
}
