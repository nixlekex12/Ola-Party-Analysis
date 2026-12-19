package okhttp3.internal.platform;

import android.os.Build;
import com.google.android.gms.ads.internal.util.c;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.vungle.ads.internal.network.h;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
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
import okhttp3.internal.platform.android.AndroidCertificateChainCleaner;
import okhttp3.internal.platform.android.AndroidSocketAdapter;
import okhttp3.internal.platform.android.BouncyCastleSocketAdapter;
import okhttp3.internal.platform.android.CloseGuard;
import okhttp3.internal.platform.android.ConscryptSocketAdapter;
import okhttp3.internal.platform.android.DeferredSocketAdapter;
import okhttp3.internal.platform.android.SocketAdapter;
import okhttp3.internal.platform.android.StandardAndroidSocketAdapter;
import okhttp3.internal.tls.CertificateChainCleaner;
import okhttp3.internal.tls.TrustRootIndex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SuppressSignatureCheck
@Metadata
public final class AndroidPlatform extends Platform {

    @NotNull
    public static final Companion Companion = null;
    private static final boolean isSupported = false;

    @NotNull
    private final CloseGuard closeGuard;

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
            return new AndroidPlatform();
        }

        public final boolean isSupported() {
            return AndroidPlatform.access$isSupported$cp();
        }
    }

    @Metadata
    public static final class CustomTrustRootIndex implements TrustRootIndex {

        @NotNull
        private final Method findByIssuerAndSignatureMethod;

        @NotNull
        private final X509TrustManager trustManager;

        public CustomTrustRootIndex(@NotNull X509TrustManager r2, @NotNull Method r3) {
            Intrinsics.checkNotNullParameter(r2, "trustManager");
            Intrinsics.checkNotNullParameter(r3, "findByIssuerAndSignatureMethod");
            this.trustManager = r2;
            this.findByIssuerAndSignatureMethod = r3;
        }

        private final X509TrustManager component1() {
            return this.trustManager;
        }

        private final Method component2() {
            return this.findByIssuerAndSignatureMethod;
        }

        public static /* synthetic */ CustomTrustRootIndex copy$default(CustomTrustRootIndex r0, X509TrustManager r1, Method r2, int r3, Object r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = r0.trustManager;
        L6:
            if ((r3 & 2) == 0) goto L9;
            r2 = r0.findByIssuerAndSignatureMethod;
        L9:
            return r0.copy(r1, r2);
        }

        @NotNull
        public final CustomTrustRootIndex copy(@NotNull X509TrustManager r2, @NotNull Method r3) {
            Intrinsics.checkNotNullParameter(r2, "trustManager");
            Intrinsics.checkNotNullParameter(r3, "findByIssuerAndSignatureMethod");
            return new CustomTrustRootIndex(r2, r3);
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof CustomTrustRootIndex) == true) goto L8;
            return false;
        L8:
            CustomTrustRootIndex r6 = (CustomTrustRootIndex) r5;
            if (Intrinsics.c(this.trustManager, r6.trustManager) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.findByIssuerAndSignatureMethod, r6.findByIssuerAndSignatureMethod) == true) goto L14;
            return false;
        L14:
            return true;
        }

        @Override // okhttp3.internal.tls.TrustRootIndex
        @Nullable
        public X509Certificate findByIssuerAndSignature(@NotNull X509Certificate r5) {
            Intrinsics.checkNotNullParameter(r5, "cert");
            Object r6 = this.findByIssuerAndSignatureMethod.invoke(this.trustManager, new Object[]{r5});     // Catch: InvocationTargetException -> L8 IllegalAccessException -> L10
            if (r6 == null) goto L7;
            return ((TrustAnchor) r6).getTrustedCert();
        L7:
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");     // Catch: InvocationTargetException -> L8 IllegalAccessException -> L10
        L10:
            e = move-exception;
            throw new AssertionError("unable to get issues and signature", e);
        L8:
            return null;
        }

        public int hashCode() {
            return (this.trustManager.hashCode() * 31) + this.findByIssuerAndSignatureMethod.hashCode();
        }

        @NotNull
        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.trustManager + ", findByIssuerAndSignatureMethod=" + this.findByIssuerAndSignatureMethod + ')';
        }
    }

    static {
        Companion = new Companion(null);
        boolean r1 = false;
        if (Platform.Companion.isAndroid() == true) goto L6;
    L9:
        isSupported = r1;
        return;
    L6:
        if (Build.VERSION.SDK_INT >= 30) goto L9;
        r1 = true;
        goto L9
    }

    public AndroidPlatform() {
        List r0 = r.q(new SocketAdapter[]{StandardAndroidSocketAdapter.Companion.buildIfSupported$default(StandardAndroidSocketAdapter.Companion, null, 1, null), new DeferredSocketAdapter(AndroidSocketAdapter.Companion.getPlayProviderFactory()), new DeferredSocketAdapter(ConscryptSocketAdapter.Companion.getFactory()), new DeferredSocketAdapter(BouncyCastleSocketAdapter.Companion.getFactory())});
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
        this.closeGuard = CloseGuard.Companion.get();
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
    @NotNull
    public TrustRootIndex buildTrustRootIndex(@NotNull X509TrustManager r7) {
        Intrinsics.checkNotNullParameter(r7, "trustManager");
        Method r0 = r7.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", new Class[]{X509Certificate.class});     // Catch: NoSuchMethodException -> L5
        r0.setAccessible(true);     // Catch: NoSuchMethodException -> L5
        Intrinsics.checkNotNullExpressionValue(r0, "method");     // Catch: NoSuchMethodException -> L5
        return new CustomTrustRootIndex(r7, r0);
    L6:
        return super.buildTrustRootIndex(r7);
    }

    @Override // okhttp3.internal.platform.Platform
    public void configureTlsExtensions(@NotNull SSLSocket r4, @Nullable String r5, @NotNull List<Protocol> r6) {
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
    public void connectSocket(@NotNull Socket r2, @NotNull InetSocketAddress r3, int r4) throws IOException {
        Intrinsics.checkNotNullParameter(r2, "socket");
        Intrinsics.checkNotNullParameter(r3, "address");
        r2.connect(r3, r4);     // Catch: ClassCastException -> L5
        return;
    L5:
        e = move-exception;
        if (Build.VERSION.SDK_INT == 26) goto L9;
        throw e;
    L9:
        throw new IOException("Exception in connect", e);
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
    @Nullable
    public Object getStackTraceForCloseable(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "closer");
        return this.closeGuard.createAndOpen(r2);
    }

    @Override // okhttp3.internal.platform.Platform
    public boolean isCleartextTrafficPermitted(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "hostname");
        int r0 = Build.VERSION.SDK_INT;
        if (r0 < 24) goto L6;
        return h.a(com.google.android.gms.ads.internal.util.b.a(), r3);
    L6:
        if (r0 >= 23) goto L11;
        return true;
    L11:
        return c.a(com.google.android.gms.ads.internal.util.b.a());
    }

    @Override // okhttp3.internal.platform.Platform
    public void logCloseableLeak(@NotNull String r7, @Nullable Object r8) {
        Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
        if (this.closeGuard.warnIfOpen(r8) == true) goto L6;
        Platform.log$default(this, r7, 5, null, 4, null);
        return;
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
