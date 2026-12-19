package okhttp3.internal.connection;

import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Route;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class RouteSelector {

    @NotNull
    public static final Companion Companion = null;

    @NotNull
    private final Address address;

    @NotNull
    private final Call call;

    @NotNull
    private final EventListener eventListener;

    @NotNull
    private List<? extends InetSocketAddress> inetSocketAddresses;
    private int nextProxyIndex;

    @NotNull
    private final List<Route> postponedRoutes;

    @NotNull
    private List<? extends Proxy> proxies;

    @NotNull
    private final RouteDatabase routeDatabase;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String getSocketHost(@NotNull InetSocketAddress r2) {
            Intrinsics.checkNotNullParameter(r2, "<this>");
            InetAddress r0 = r2.getAddress();
            if (r0 != null) goto L7;
            String r3 = r2.getHostName();
            String r1 = "hostName";
        L5:
            Intrinsics.checkNotNullExpressionValue(r3, r1);
            return r3;
        L7:
            r3 = r0.getHostAddress();
            r1 = "address.hostAddress";
            goto L5
        }
    }

    @Metadata
    public static final class Selection {
        private int nextRouteIndex;

        @NotNull
        private final List<Route> routes;

        public Selection(@NotNull List<Route> r2) {
            Intrinsics.checkNotNullParameter(r2, "routes");
            this.routes = r2;
        }

        @NotNull
        public final List<Route> getRoutes() {
            return this.routes;
        }

        public final boolean hasNext() {
            if (this.nextRouteIndex >= this.routes.size()) goto L5;
            return true;
        L5:
            return false;
        }

        @NotNull
        public final Route next() {
            if (hasNext() == false) goto L7;
            List<Route> r0 = this.routes;
            int r1 = this.nextRouteIndex;
            this.nextRouteIndex = r1 + 1;
            return r0.get(r1);
        L7:
            throw new NoSuchElementException();
        }
    }

    static {
        Companion = new Companion(null);
    }

    public RouteSelector(@NotNull Address r2, @NotNull RouteDatabase r3, @NotNull Call r4, @NotNull EventListener r5) {
        Intrinsics.checkNotNullParameter(r2, "address");
        Intrinsics.checkNotNullParameter(r3, "routeDatabase");
        Intrinsics.checkNotNullParameter(r4, "call");
        Intrinsics.checkNotNullParameter(r5, "eventListener");
        this.address = r2;
        this.routeDatabase = r3;
        this.call = r4;
        this.eventListener = r5;
        this.proxies = r.m();
        this.inetSocketAddresses = r.m();
        this.postponedRoutes = new ArrayList();
        resetNextProxy(r2.url(), r2.proxy());
    }

    private final boolean hasNextProxy() {
        if (this.nextProxyIndex >= this.proxies.size()) goto L5;
        return true;
    L5:
        return false;
    }

    private final Proxy nextProxy() throws IOException {
        if (hasNextProxy() == false) goto L7;
        List<? extends Proxy> r0 = this.proxies;
        int r1 = this.nextProxyIndex;
        this.nextProxyIndex = r1 + 1;
        Proxy r2 = r0.get(r1);
        resetNextInetSocketAddress(r2);
        return r2;
    L7:
        throw new SocketException("No route to " + this.address.url().host() + "; exhausted proxy configurations: " + this.proxies);
    }

    private final void resetNextInetSocketAddress(Proxy r7) throws IOException {
        ArrayList r0 = new ArrayList();
        this.inetSocketAddresses = r0;
        if (r7.type() != Proxy.Type.DIRECT) goto L5;
    L12:
        String r2 = this.address.url().host();
        int r1 = this.address.url().port();
    L13:
        boolean r3 = false;
        if (1 <= r1) goto L16;
    L18:
        if (r3 == false) goto L36;
        if (r7.type() != Proxy.Type.SOCKS) goto L23;
        r0.add(InetSocketAddress.createUnresolved(r2, r1));
        return;
    L23:
        if (Util.canParseAsIpAddress(r2) == false) goto L25;
        List<InetAddress> r8 = r.e(InetAddress.getByName(r2));
    L28:
        Iterator<InetAddress> r9 = r8.iterator();
    L30:
        if (r9.hasNext() == false) goto L38;
        r0.add(new InetSocketAddress(r9.next(), r1));
        goto L30
    L38:
        return;
    L25:
        this.eventListener.dnsStart(this.call, r2);
        r8 = this.address.dns().lookup(r2);
        if (r8.isEmpty() == true) goto L34;
        this.eventListener.dnsEnd(this.call, r2, r8);
        goto L28
    L34:
        throw new UnknownHostException(this.address.dns() + " returned no addresses for " + r2);
    L36:
        throw new SocketException("No route to " + r2 + ':' + r1 + "; port is out of range");
    L16:
        if (r1 >= 65536) goto L18;
        r3 = true;
        goto L18
    L5:
        if (r7.type() == Proxy.Type.SOCKS) goto L12;
        SocketAddress r4 = r7.address();
        if ((r4 instanceof InetSocketAddress) == false) goto L11;
        Companion r5 = Companion;
        Intrinsics.checkNotNullExpressionValue(r4, "proxyAddress");
        InetSocketAddress r6 = (InetSocketAddress) r4;
        r2 = r5.getSocketHost(r6);
        r1 = r6.getPort();
        goto L13
    L11:
        throw new IllegalArgumentException(Intrinsics.o("Proxy.address() is not an InetSocketAddress: ", r4.getClass()).toString());
    }

    private final void resetNextProxy(HttpUrl r3, Proxy r4) {
        this.eventListener.proxySelectStart(this.call, r3);
        List<Proxy> r5 = resetNextProxy$selectProxies(r4, r3, this);
        this.proxies = r5;
        this.nextProxyIndex = 0;
        this.eventListener.proxySelectEnd(this.call, r3, r5);
    }

    private static final List<Proxy> resetNextProxy$selectProxies(Proxy r2, HttpUrl r3, RouteSelector r4) {
        if (r2 != null) goto L4;
        URI r5 = r3.uri();
        if (r5.getHost() == null) goto L8;
        List<Proxy> r6 = r4.address.proxySelector().select(r5);
        if (r6 != null) goto L12;
    L15:
        boolean r7 = true;
    L16:
        if (r7 == true) goto L18;
        Intrinsics.checkNotNullExpressionValue(r6, "proxiesOrNull");
        return Util.toImmutableList(r6);
    L18:
        return Util.immutableListOf(new Proxy[]{Proxy.NO_PROXY});
    L12:
        if (r6.isEmpty() == true) goto L15;
        r7 = false;
        goto L16
    L8:
        return Util.immutableListOf(new Proxy[]{Proxy.NO_PROXY});
    L4:
        return r.e(r2);
    }

    public final boolean hasNext() {
        if (hasNextProxy() == false) goto L5;
        return true;
    L5:
        if ((!this.postponedRoutes.isEmpty()) == true) goto L10;
        return false;
    L10:
        return true;
    }

    @NotNull
    public final Selection next() throws IOException {
        if (hasNext() == false) goto L22;
        ArrayList r0 = new ArrayList();
    L6:
        if (hasNextProxy() == false) goto L17;
        Proxy r1 = nextProxy();
        Iterator<? extends InetSocketAddress> r2 = this.inetSocketAddresses.iterator();
    L9:
        if (r2.hasNext() == false) goto L15;
        Route r4 = new Route(this.address, r1, r2.next());
        if (this.routeDatabase.shouldPostpone(r4) == true) goto L12;
        r0.add(r4);
        goto L9
    L12:
        this.postponedRoutes.add(r4);
        goto L9
    L15:
        if ((!r0.isEmpty()) == false) goto L6;
    L17:
        if (r0.isEmpty() == false) goto L20;
        r.A(r0, this.postponedRoutes);
        this.postponedRoutes.clear();
    L20:
        return new Selection(r0);
    L22:
        throw new NoSuchElementException();
    }
}
