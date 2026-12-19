package okhttp3.internal.platform.android;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import okhttp3.internal.platform.AndroidPlatform;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public class AndroidSocketAdapter implements SocketAdapter {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private static final DeferredSocketAdapter.Factory playProviderFactory = null;
    private final Method getAlpnSelectedProtocol;
    private final Method setAlpnProtocols;
    private final Method setHostname;

    @NotNull
    private final Method setUseSessionTickets;

    @NotNull
    private final Class<? super SSLSocket> sslSocketClass;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        public static final /* synthetic */ AndroidSocketAdapter access$build(Companion r0, Class r1) {
            return r0.build(r1);
        }

        private final AndroidSocketAdapter build(Class<? super SSLSocket> r4) {
            Class<? super SSLSocket> r0 = r4;
        L3:
            if (r0 == null) goto L11;
            if (Intrinsics.c(r0.getSimpleName(), "OpenSSLSocketImpl") == true) goto L11;
            r0 = r0.getSuperclass();
            if (r0 != null) goto L3;
            throw new AssertionError(Intrinsics.o("No OpenSSLSocketImpl superclass of socket of type ", r4));
        L11:
            Intrinsics.e(r0);
            return new AndroidSocketAdapter(r0);
        }

        @NotNull
        public final DeferredSocketAdapter.Factory factory(@NotNull final String r2) {
            Intrinsics.checkNotNullParameter(r2, "packageName");
            return new AndroidSocketAdapter$Companion$factory$1(r2);
        }

        @NotNull
        public final DeferredSocketAdapter.Factory getPlayProviderFactory() {
            return AndroidSocketAdapter.access$getPlayProviderFactory$cp();
        }
    }

    static {
        Companion r0 = new Companion(null);
        Companion = r0;
        playProviderFactory = r0.factory("com.google.android.gms.org.conscrypt");
    }

    public AndroidSocketAdapter(@NotNull Class<? super SSLSocket> r5) {
        Intrinsics.checkNotNullParameter(r5, "sslSocketClass");
        this.sslSocketClass = r5;
        Method r1 = r5.getDeclaredMethod("setUseSessionTickets", new Class[]{Boolean.TYPE});
        Intrinsics.checkNotNullExpressionValue(r1, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.setUseSessionTickets = r1;
        this.setHostname = r5.getMethod("setHostname", new Class[]{String.class});
        this.getAlpnSelectedProtocol = r5.getMethod("getAlpnSelectedProtocol", new Class[0]);
        this.setAlpnProtocols = r5.getMethod("setAlpnProtocols", new Class[]{byte[].class});
    }

    public static final /* synthetic */ DeferredSocketAdapter.Factory access$getPlayProviderFactory$cp() {
        return playProviderFactory;
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public void configureTlsExtensions(@NotNull SSLSocket r6, @Nullable String r7, @NotNull List<? extends Protocol> r8) {
        Intrinsics.checkNotNullParameter(r6, "sslSocket");
        Intrinsics.checkNotNullParameter(r8, "protocols");
        if (matchesSocket(r6) == true) goto L16;
        return;
    L16:
        this.setUseSessionTickets.invoke(r6, new Object[]{Boolean.TRUE});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L12
        if (r7 == null) goto L7;
        this.setHostname.invoke(r6, new Object[]{r7});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L12
    L7:
        this.setAlpnProtocols.invoke(r6, new Object[]{Platform.Companion.concatLengthPrefixed(r8)});     // Catch: InvocationTargetException -> L9 IllegalAccessException -> L12
    L18:
        return;
    L12:
        e = move-exception;
        throw new AssertionError(e);
    L9:
        e = move-exception;
        throw new AssertionError(e);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    @Nullable
    public String getSelectedProtocol(@NotNull SSLSocket r4) {
        Intrinsics.checkNotNullParameter(r4, "sslSocket");
        if (matchesSocket(r4) == true) goto L21;
        return null;
    L21:
        byte[] r5 = (byte[]) this.getAlpnSelectedProtocol.invoke(r4, new Object[0]);     // Catch: InvocationTargetException -> L10 IllegalAccessException -> L18
        if (r5 == null) goto L15;
    L23:
        return new String(r5, kotlin.text.b.b);
    L15:
        return null;
    L18:
        e = move-exception;
        throw new AssertionError(e);
    L10:
        e = move-exception;
        Throwable r0 = e.getCause();
        if ((r0 instanceof NullPointerException) == false) goto L17;
        if (Intrinsics.c(((NullPointerException) r0).getMessage(), "ssl == null") == false) goto L17;
        return null;
    L17:
        throw new AssertionError(e);
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public boolean isSupported() {
        return AndroidPlatform.Companion.isSupported();
    }

    @Override // okhttp3.internal.platform.android.SocketAdapter
    public boolean matchesSocket(@NotNull SSLSocket r2) {
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        return this.sslSocketClass.isInstance(r2);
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
