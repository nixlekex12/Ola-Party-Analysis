package okhttp3.internal.platform.android;

import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class DeferredSocketAdapter implements SocketAdapter {

    @Nullable
    private SocketAdapter delegate;

    @NotNull
    private final Factory socketAdapterFactory;

    @Metadata
    public interface Factory {
        @NotNull
        SocketAdapter create(@NotNull SSLSocket r1);

        boolean matchesSocket(@NotNull SSLSocket r1);
    }

    public DeferredSocketAdapter(@NotNull Factory r2) {
        Intrinsics.checkNotNullParameter(r2, "socketAdapterFactory");
        this.socketAdapterFactory = r2;
    }

    private final synchronized SocketAdapter getDelegate(SSLSocket r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.delegate == null) goto L6;
    L8:
        SocketAdapter r3 = this.delegate;     // Catch: Throwable -> L11
        monitor-exit(this);
        return r3;
    L6:
        if (this.socketAdapterFactory.matchesSocket(r2) == false) goto L8;
        this.delegate = this.socketAdapterFactory.create(r2);     // Catch: Throwable -> L11
        goto L8
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public void configureTlsExtensions(@NotNull SSLSocket r2, @Nullable String r3, @NotNull List<? extends Protocol> r4) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        Intrinsics.checkNotNullParameter(r4, "protocols");
        SocketAdapter r0 = getDelegate(r2);
        if (r0 == null) goto L7;
        r0.configureTlsExtensions(r2, r3, r4);
        return;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    @Nullable
    public String getSelectedProtocol(@NotNull SSLSocket r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        SocketAdapter r0 = getDelegate(r2);
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getSelectedProtocol(r2);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public boolean isSupported() {
        return true;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public boolean matchesSocket(@NotNull SSLSocket r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        return this.socketAdapterFactory.matchesSocket(r2);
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
