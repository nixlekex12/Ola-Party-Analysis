package okhttp3.internal.platform;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Protocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Jdk8WithJettyBootPlatform extends Platform {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final Class<?> clientProviderClass;

    @NotNull
    private final Method getMethod;

    @NotNull
    private final Method putMethod;

    @NotNull
    private final Method removeMethod;

    @NotNull
    private final Class<?> serverProviderClass;

    @Metadata
    private static final class AlpnProvider implements InvocationHandler {

        @NotNull
        private final List<String> protocols;

        @Nullable
        private String selected;
        private boolean unsupported;

        public AlpnProvider(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "protocols");
            this.protocols = r2;
        }

        @Nullable
        public final String getSelected() {
            return this.selected;
        }

        public final boolean getUnsupported() {
            return this.unsupported;
        }

        @Override // java.lang.reflect.InvocationHandler
        @Nullable
        public Object invoke(@NotNull Object r7, @NotNull Method r8, @Nullable Object[] r9) throws Throwable {
            Intrinsics.checkNotNullParameter(r7, "proxy");
            Intrinsics.checkNotNullParameter(r8, "method");
            if (r9 != null) goto L5;
            r9 = new Object[0];
        L5:
            String r0 = r8.getName();
            Class<?> r1 = r8.getReturnType();
            if (Intrinsics.c(r0, "supports") == false) goto L12;
            if (Intrinsics.c(Boolean.TYPE, r1) == false) goto L12;
            return Boolean.TRUE;
        L12:
            if (Intrinsics.c(r0, "unsupported") == false) goto L18;
            if (Intrinsics.c(Void.TYPE, r1) == false) goto L18;
            this.unsupported = true;
            return null;
        L18:
            if (Intrinsics.c(r0, "protocols") == false) goto L27;
            if (r9.length != 0) goto L22;
            boolean r2 = true;
        L23:
            if (r2 == false) goto L27;
            return this.protocols;
        L22:
            r2 = false;
        L27:
            if (Intrinsics.c(r0, "selectProtocol") == true) goto L31;
            if (Intrinsics.c(r0, "select") == true) goto L31;
        L56:
            if (Intrinsics.c(r0, "protocolSelected") == true) goto L60;
            if (Intrinsics.c(r0, "selected") == true) goto L60;
        L68:
            return r8.invoke(this, Arrays.copyOf(r9, r9.length));
        L60:
            if (r9.length != 1) goto L68;
            Object r10 = r9[0];
            if (r10 == null) goto L66;
            this.selected = (String) r10;
            return null;
        L66:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        L31:
            if (Intrinsics.c(String.class, r1) == false) goto L56;
            if (r9.length != 1) goto L56;
            Object r3 = r9[0];
            if ((r3 instanceof List) == false) goto L56;
            if (r3 == null) goto L54;
            List r4 = (List) r3;
            int r11 = r4.size();
            if (r11 < 0) goto L51;
            int r12 = 0;
        L40:
            int r5 = r12 + 1;
            Object r6 = r4.get(r12);
            if (r6 == null) goto L50;
            String r13 = (String) r6;
            if (this.protocols.contains(r13) == true) goto L44;
            if (r12 == r11) goto L51;
            r12 = r5;
            goto L40
        L44:
            this.selected = r13;
            return r13;
        L50:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        L51:
            String r14 = this.protocols.get(0);
            this.selected = r14;
            return r14;
        L54:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<*>");
        }

        public final void setSelected(@Nullable String r1) {
            this.selected = r1;
        }

        public final void setUnsupported(boolean r1) {
            this.unsupported = r1;
        }
    }

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final Platform buildIfSupported() {
            String r0 = System.getProperty("java.specification.version", "unknown");
            Intrinsics.checkNotNullExpressionValue(r0, "jvmVersion");     // Catch: NumberFormatException -> L12
            if (Integer.parseInt(r0) < 9) goto L15;
            return null;
        L15:
            Class<?> r2 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);     // Catch: Throwable -> L11 Throwable -> L11
            Class<?> r4 = Class.forName(Intrinsics.o("org.eclipse.jetty.alpn.ALPN", "$Provider"), true, null);     // Catch: Throwable -> L11 Throwable -> L11
            Class<?> r10 = Class.forName(Intrinsics.o("org.eclipse.jetty.alpn.ALPN", "$ClientProvider"), true, null);     // Catch: Throwable -> L11 Throwable -> L11
            Class<?> r11 = Class.forName(Intrinsics.o("org.eclipse.jetty.alpn.ALPN", "$ServerProvider"), true, null);     // Catch: Throwable -> L11 Throwable -> L11
            Method r1 = r2.getMethod("put", new Class[]{SSLSocket.class, r4});     // Catch: Throwable -> L11 Throwable -> L11
            Method r8 = r2.getMethod("get", new Class[]{SSLSocket.class});     // Catch: Throwable -> L11 Throwable -> L11
            Method r9 = r2.getMethod("remove", new Class[]{SSLSocket.class});     // Catch: Throwable -> L11 Throwable -> L11
            Intrinsics.checkNotNullExpressionValue(r1, "putMethod");     // Catch: Throwable -> L11 Throwable -> L11
            Intrinsics.checkNotNullExpressionValue(r8, "getMethod");     // Catch: Throwable -> L11 Throwable -> L11
            Intrinsics.checkNotNullExpressionValue(r9, "removeMethod");     // Catch: Throwable -> L11 Throwable -> L11
            Intrinsics.checkNotNullExpressionValue(r10, "clientProviderClass");     // Catch: Throwable -> L11 Throwable -> L11
            Intrinsics.checkNotNullExpressionValue(r11, "serverProviderClass");     // Catch: Throwable -> L11 Throwable -> L11
            return new Jdk8WithJettyBootPlatform(r1, r8, r9, r10, r11);
        L11:
            return null;
        }
    }

    static {
        Companion = new Companion(null);
    }

    public Jdk8WithJettyBootPlatform(@NotNull Method r2, @NotNull Method r3, @NotNull Method r4, @NotNull Class<?> r5, @NotNull Class<?> r6) {
        Intrinsics.checkNotNullParameter(r2, "putMethod");
        Intrinsics.checkNotNullParameter(r3, "getMethod");
        Intrinsics.checkNotNullParameter(r4, "removeMethod");
        Intrinsics.checkNotNullParameter(r5, "clientProviderClass");
        Intrinsics.checkNotNullParameter(r6, "serverProviderClass");
        this.putMethod = r2;
        this.getMethod = r3;
        this.removeMethod = r4;
        this.clientProviderClass = r5;
        this.serverProviderClass = r6;
    }

    @Override // okhttp3.internal.platform.Platform
    public void afterHandshake(@NotNull SSLSocket r6) {
        Intrinsics.checkNotNullParameter(r6, "sslSocket");
        this.removeMethod.invoke(null, new Object[]{r6});     // Catch: InvocationTargetException -> L5 IllegalAccessException -> L8
        return;
    L8:
        e = move-exception;
        throw new AssertionError("failed to remove ALPN", e);
    L5:
        e = move-exception;
        throw new AssertionError("failed to remove ALPN", e);
    }

    @Override // okhttp3.internal.platform.Platform
    public void configureTlsExtensions(@NotNull SSLSocket r7, @Nullable String r8, @NotNull List<? extends Protocol> r9) {
        Intrinsics.checkNotNullParameter(r7, "sslSocket");
        Intrinsics.checkNotNullParameter(r9, "protocols");
        List<String> r10 = Platform.Companion.alpnProtocolNames(r9);
        Object r11 = Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.clientProviderClass, this.serverProviderClass}, new AlpnProvider(r10));     // Catch: IllegalAccessException -> L5 InvocationTargetException -> L8
        this.putMethod.invoke(null, new Object[]{r7, r11});     // Catch: IllegalAccessException -> L5 InvocationTargetException -> L8
        return;
    L5:
        e = move-exception;
        throw new AssertionError("failed to set ALPN", e);
    L8:
        e = move-exception;
        throw new AssertionError("failed to set ALPN", e);
    }

    @Override // okhttp3.internal.platform.Platform
    @Nullable
    public String getSelectedProtocol(@NotNull SSLSocket r10) {
        Intrinsics.checkNotNullParameter(r10, "sslSocket");
        InvocationHandler r1 = Proxy.getInvocationHandler(this.getMethod.invoke(null, new Object[]{r10}));     // Catch: IllegalAccessException -> L18 InvocationTargetException -> L21
        if (r1 == null) goto L17;
        AlpnProvider r2 = (AlpnProvider) r1;     // Catch: IllegalAccessException -> L18 InvocationTargetException -> L21
        if (r2.getUnsupported() == true) goto L12;
        if (r2.getSelected() != null) goto L12;
        Platform.log$default(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);     // Catch: IllegalAccessException -> L18 InvocationTargetException -> L21
        return null;
    L12:
        if (r2.getUnsupported() == false) goto L15;
        return null;
    L15:
        return r2.getSelected();
    L17:
        throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");     // Catch: IllegalAccessException -> L18 InvocationTargetException -> L21
    L18:
        e = move-exception;
        throw new AssertionError("failed to get ALPN selected protocol", e);
    L21:
        e = move-exception;
        throw new AssertionError("failed to get ALPN selected protocol", e);
    }
}
