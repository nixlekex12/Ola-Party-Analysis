package okhttp3;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public abstract class EventListener {

    @NotNull
    public static final Companion Companion = null;

    @JvmField
    @NotNull
    public static final EventListener NONE = null;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public interface Factory {
        @NotNull
        EventListener create(@NotNull Call r1);
    }

    static {
        Companion = new Companion(null);
        NONE = new EventListener$Companion$NONE$1();
    }

    public EventListener() {
    }

    public void cacheConditionalHit(@NotNull Call r2, @NotNull Response r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "cachedResponse");
    }

    public void cacheHit(@NotNull Call r2, @NotNull Response r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "response");
    }

    public void cacheMiss(@NotNull Call r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
    }

    public void callEnd(@NotNull Call r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
    }

    public void callFailed(@NotNull Call r2, @NotNull IOException r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "ioe");
    }

    public void callStart(@NotNull Call r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
    }

    public void canceled(@NotNull Call r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
    }

    public void connectEnd(@NotNull Call r1, @NotNull InetSocketAddress r2, @NotNull Proxy r3, @Nullable Protocol r4) {
        Intrinsics.checkNotNullParameter(r1, "call");
        Intrinsics.checkNotNullParameter(r2, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(r3, "proxy");
    }

    public void connectFailed(@NotNull Call r1, @NotNull InetSocketAddress r2, @NotNull Proxy r3, @Nullable Protocol r4, @NotNull IOException r5) {
        Intrinsics.checkNotNullParameter(r1, "call");
        Intrinsics.checkNotNullParameter(r2, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(r3, "proxy");
        Intrinsics.checkNotNullParameter(r5, "ioe");
    }

    public void connectStart(@NotNull Call r2, @NotNull InetSocketAddress r3, @NotNull Proxy r4) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "inetSocketAddress");
        Intrinsics.checkNotNullParameter(r4, "proxy");
    }

    public void connectionAcquired(@NotNull Call r2, @NotNull Connection r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "connection");
    }

    public void connectionReleased(@NotNull Call r2, @NotNull Connection r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "connection");
    }

    public void dnsEnd(@NotNull Call r2, @NotNull String r3, @NotNull List<InetAddress> r4) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "domainName");
        Intrinsics.checkNotNullParameter(r4, "inetAddressList");
    }

    public void dnsStart(@NotNull Call r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "domainName");
    }

    public void proxySelectEnd(@NotNull Call r2, @NotNull HttpUrl r3, @NotNull List<Proxy> r4) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "proxies");
    }

    public void proxySelectStart(@NotNull Call r2, @NotNull HttpUrl r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
    }

    public void requestBodyEnd(@NotNull Call r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "call");
    }

    public void requestBodyStart(@NotNull Call r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
    }

    public void requestFailed(@NotNull Call r2, @NotNull IOException r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "ioe");
    }

    public void requestHeadersEnd(@NotNull Call r2, @NotNull Request r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "request");
    }

    public void requestHeadersStart(@NotNull Call r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
    }

    public void responseBodyEnd(@NotNull Call r1, long r2) {
        Intrinsics.checkNotNullParameter(r1, "call");
    }

    public void responseBodyStart(@NotNull Call r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
    }

    public void responseFailed(@NotNull Call r2, @NotNull IOException r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "ioe");
    }

    public void responseHeadersEnd(@NotNull Call r2, @NotNull Response r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "response");
    }

    public void responseHeadersStart(@NotNull Call r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
    }

    public void satisfactionFailure(@NotNull Call r2, @NotNull Response r3) {
        Intrinsics.checkNotNullParameter(r2, "call");
        Intrinsics.checkNotNullParameter(r3, "response");
    }

    public void secureConnectEnd(@NotNull Call r1, @Nullable Handshake r2) {
        Intrinsics.checkNotNullParameter(r1, "call");
    }

    public void secureConnectStart(@NotNull Call r2) {
        Intrinsics.checkNotNullParameter(r2, "call");
    }
}
