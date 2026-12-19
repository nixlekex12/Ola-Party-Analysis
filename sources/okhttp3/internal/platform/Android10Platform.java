package okhttp3.internal.platform;

import android.annotation.SuppressLint;
import android.os.Build;
import com.vungle.ads.internal.network.h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import okhttp3.internal.SuppressSignatureCheck;
import okhttp3.internal.platform.android.Android10SocketAdapter;
import okhttp3.internal.platform.android.AndroidCertificateChainCleaner;
import okhttp3.internal.platform.android.AndroidSocketAdapter;
import okhttp3.internal.platform.android.BouncyCastleSocketAdapter;
import okhttp3.internal.platform.android.ConscryptSocketAdapter;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import okhttp3.internal.platform.android.SocketAdapter;
import okhttp3.internal.tls.CertificateChainCleaner;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SuppressSignatureCheck
@Metadata
public final class Android10Platform extends Platform {

    @NotNull
    public static final Companion Companion = null;
    private static final boolean isSupported = false;

    @NotNull
    private final List<SocketAdapter> socketAdapters;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final Platform buildIfSupported() {
            if (isSupported() == true) goto L7;
            return null;
        L7:
            return new Android10Platform();
        }

        public final boolean isSupported() {
            return Android10Platform.access$isSupported$cp();
        }
    }

    static {
        Companion = new Companion(null);
        if (Platform.Companion.isAndroid() == true) goto L5;
    L7:
        boolean r0 = false;
    L8:
        isSupported = r0;
        return;
    L5:
        if (Build.VERSION.SDK_INT < 29) goto L7;
        r0 = true;
        goto L8
    }

    public Android10Platform() {
        List r0 = r.q(new SocketAdapter[]{Android10SocketAdapter.Companion.buildIfSupported(), new DeferredSocketAdapter(AndroidSocketAdapter.Companion.getPlayProviderFactory()), new DeferredSocketAdapter(ConscryptSocketAdapter.Companion.getFactory()), new DeferredSocketAdapter(BouncyCastleSocketAdapter.Companion.getFactory())});
        ArrayList r1 = new ArrayList();
        Iterator r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L8;
        Object r3 = r2.next();
        if (((SocketAdapter) r3).isSupported() == false) goto L4;
        r1.add(r3);
        goto L4
    L8:
        this.socketAdapters = r1;
    }

    public static final /* synthetic */ boolean access$isSupported$cp() {
        return isSupported;
    }

    @Override // okhttp3.internal.platform.Platform
    @NotNull
    public CertificateChainCleaner buildCertificateChainCleaner(@NotNull X509TrustManager r2) {
        Intrinsics.checkNotNullParameter(r2, "trustManager");
        AndroidCertificateChainCleaner r0 = AndroidCertificateChainCleaner.Companion.buildIfSupported(r2);
        if (r0 == null) goto L5;
        return r0;
    L5:
        return super.buildCertificateChainCleaner(r2);
    }

    @Override // okhttp3.internal.platform.Platform
    public void configureTlsExtensions(@NotNull SSLSocket r4, @Nullable String r5, @NotNull List<? extends Protocol> r6) {
        Intrinsics.checkNotNullParameter(r4, "sslSocket");
        Intrinsics.checkNotNullParameter(r6, "protocols");
        Iterator<T> r0 = this.socketAdapters.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((SocketAdapter) r1).matchesSocket(r4) == false) goto L4;
    L9:
        SocketAdapter r2 = (SocketAdapter) r1;
        if (r2 == null) goto L17;
        r2.configureTlsExtensions(r4, r5, r6);
        return;
    L17:
        return;
    L8:
        r1 = null;
        goto L9
    }

    @Override // okhttp3.internal.platform.Platform
    @Nullable
    public String getSelectedProtocol(@NotNull SSLSocket r5) {
        Intrinsics.checkNotNullParameter(r5, "sslSocket");
        Iterator<T> r0 = this.socketAdapters.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((SocketAdapter) r1).matchesSocket(r5) == false) goto L4;
    L9:
        SocketAdapter r2 = (SocketAdapter) r1;
        if (r2 != null) goto L13;
        return null;
    L13:
        return r2.getSelectedProtocol(r5);
    L8:
        r1 = null;
        goto L9
    }

    @Override // okhttp3.internal.platform.Platform
    @SuppressLint({"NewApi"})
    public boolean isCleartextTrafficPermitted(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "hostname");
        return h.a(com.google.android.gms.ads.internal.util.b.a(), r2);
    }

    @Override // okhttp3.internal.platform.Platform
    @Nullable
    public X509TrustManager trustManager(@NotNull SSLSocketFactory r5) {
        Intrinsics.checkNotNullParameter(r5, "sslSocketFactory");
        Iterator<T> r0 = this.socketAdapters.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Object r1 = r0.next();
        if (((SocketAdapter) r1).matchesSocketFactory(r5) == false) goto L4;
    L9:
        SocketAdapter r2 = (SocketAdapter) r1;
        if (r2 != null) goto L13;
        return null;
    L13:
        return r2.trustManager(r5);
    L8:
        r1 = null;
        goto L9
    }
}
