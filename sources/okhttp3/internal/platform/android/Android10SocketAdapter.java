package okhttp3.internal.platform.android;

import android.annotation.SuppressLint;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import okhttp3.internal.SuppressSignatureCheck;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SuppressSignatureCheck
@Metadata
@SuppressLint({"NewApi"})
public final class Android10SocketAdapter implements SocketAdapter {

    @NotNull
    public static final Companion Companion = null;

    @SuppressSignatureCheck
    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final SocketAdapter buildIfSupported() {
            if (isSupported() == true) goto L7;
            return null;
        L7:
            return new Android10SocketAdapter();
        }

        public final boolean isSupported() {
            if (Platform.Companion.isAndroid() == true) goto L5;
        L7:
            return false;
        L5:
            if (Build.VERSION.SDK_INT < 29) goto L7;
            return true;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public Android10SocketAdapter() {
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    @SuppressLint({"NewApi"})
    public void configureTlsExtensions(@NotNull SSLSocket r2, @Nullable String r3, @NotNull List<? extends Protocol> r4) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        Intrinsics.checkNotNullParameter(r4, "protocols");
        a.a(r2, true);     // Catch: IllegalArgumentException -> L9
        SSLParameters r5 = r2.getSSLParameters();     // Catch: IllegalArgumentException -> L9
        Object[] r6 = Platform.Companion.alpnProtocolNames(r4).toArray(new String[0]);     // Catch: IllegalArgumentException -> L9
        if (r6 == null) goto L8;
        okhttp3.internal.platform.a.a(r5, (String[]) r6);     // Catch: IllegalArgumentException -> L9
        r2.setSSLParameters(r5);     // Catch: IllegalArgumentException -> L9
        return;
    L8:
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");     // Catch: IllegalArgumentException -> L9
    L9:
        e = move-exception;
        throw new IOException("Android internal error", e);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    @SuppressLint({"NewApi"})
    @Nullable
    public String getSelectedProtocol(@NotNull SSLSocket r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        String r3 = okhttp3.internal.platform.b.a(r2);
        if (r3 != null) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        return null;
    L9:
        return r3;
    L5:
        r0 = Intrinsics.c(r3, "");
        goto L6
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public boolean isSupported() {
        return Companion.isSupported();
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public boolean matchesSocket(@NotNull SSLSocket r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        return b.a(r2);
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
