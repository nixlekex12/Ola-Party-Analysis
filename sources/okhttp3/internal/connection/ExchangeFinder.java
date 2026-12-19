package okhttp3.internal.connection;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;
import java.net.Socket;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Address;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.http.ExchangeCodec;
import okhttp3.internal.http.RealInterceptorChain;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class ExchangeFinder {

    @NotNull
    private final Address address;

    @NotNull
    private final RealCall call;

    @NotNull
    private final RealConnectionPool connectionPool;
    private int connectionShutdownCount;

    @NotNull
    private final EventListener eventListener;

    @Nullable
    private Route nextRouteToTry;
    private int otherFailureCount;
    private int refusedStreamCount;

    @Nullable
    private RouteSelector.Selection routeSelection;

    @Nullable
    private RouteSelector routeSelector;

    public ExchangeFinder(@NotNull RealConnectionPool r2, @NotNull Address r3, @NotNull RealCall r4, @NotNull EventListener r5) {
        Intrinsics.checkNotNullParameter(r2, "connectionPool");
        Intrinsics.checkNotNullParameter(r3, "address");
        Intrinsics.checkNotNullParameter(r4, "call");
        Intrinsics.checkNotNullParameter(r5, "eventListener");
        this.connectionPool = r2;
        this.address = r3;
        this.call = r4;
        this.eventListener = r5;
    }

    private final RealConnection findConnection(int r15, int r16, int r17, int r18, boolean r19) throws IOException {
        if (this.call.isCanceled() == true) goto L74;
        RealConnection r2 = this.call.getConnection();
        boolean r0 = true;
        if (r2 == null) goto L32;
        monitor-enter(r2);
    L29:
        th = move-exception;
        throw th;
    L8:
        if (r2.getNoNewExchanges() == false) goto L10;
    L13:
        Socket r5 = this.call.releaseConnectionNoEvents$okhttp();     // Catch: Throwable -> L29
    L14:
        Unit r6 = Unit.a;     // Catch: Throwable -> L29
        monitor-exit(r2);
        if (this.call.getConnection() == null) goto L25;
        if (r5 == null) goto L21;
        r0 = false;
    L21:
        if (r0 == false) goto L24;
        return r2;
    L24:
        throw new IllegalStateException("Check failed.".toString());
    L25:
        if (r5 == null) goto L28;
        Util.closeQuietly(r5);
    L28:
        this.eventListener.connectionReleased(this.call, r2);
        goto L32
    L10:
        if (sameHostAndPort(r2.route().address().url()) == false) goto L13;
        r5 = null;
    L32:
        this.refusedStreamCount = 0;
        this.connectionShutdownCount = 0;
        this.otherFailureCount = 0;
        if (this.connectionPool.callAcquirePooledConnection(this.address, this.call, null, false) == false) goto L37;
    L34:
        RealConnection r1 = this.call.getConnection();
        Intrinsics.e(r1);
    L35:
        this.eventListener.connectionAcquired(this.call, r1);
        return r1;
    L37:
        Route r3 = this.nextRouteToTry;
        if (r3 == null) goto L41;
        Intrinsics.e(r3);
        this.nextRouteToTry = null;
    L40:
        List<Route> r7 = null;
    L55:
        RealConnection r4 = new RealConnection(this.connectionPool, r3);
        this.call.setConnectionToCancel(r4);
        r4.connect(r15, r16, r17, r18, r19, this.call, this.eventListener);     // Catch: Throwable -> L68
        this.call.setConnectionToCancel(null);
        this.call.getClient().getRouteDatabase().connected(r4.route());
        if (this.connectionPool.callAcquirePooledConnection(this.address, this.call, r7, true) == false) goto L60;
        r1 = this.call.getConnection();
        Intrinsics.e(r1);
        this.nextRouteToTry = r3;
        Util.closeQuietly(r4.socket());
        goto L35
    L60:
        monitor-enter(r4);
        this.connectionPool.put(r4);     // Catch: Throwable -> L65
        this.call.acquireConnectionNoEvents(r4);     // Catch: Throwable -> L65
        Unit r8 = Unit.a;     // Catch: Throwable -> L65
        monitor-exit(r4);
        this.eventListener.connectionAcquired(this.call, r4);
        return r4;
    L65:
        th = move-exception;
        throw th;
    L68:
        th = move-exception;
        this.call.setConnectionToCancel(null);
        throw th;
    L41:
        RouteSelector.Selection r9 = this.routeSelection;
        if (r9 == null) goto L46;
        Intrinsics.e(r9);
        if (r9.hasNext() == false) goto L46;
        RouteSelector.Selection r10 = this.routeSelection;
        Intrinsics.e(r10);
        r3 = r10.next();
    L46:
        RouteSelector r11 = this.routeSelector;
        if (r11 != null) goto L49;
        r11 = new RouteSelector(this.address, this.call.getClient().getRouteDatabase(), this.call, this.eventListener);
        this.routeSelector = r11;
    L49:
        RouteSelector.Selection r12 = r11.next();
        this.routeSelection = r12;
        r7 = r12.getRoutes();
        if (this.call.isCanceled() == true) goto L72;
        if (this.connectionPool.callAcquirePooledConnection(this.address, this.call, r7, false) == true) goto L34;
        r3 = r12.next();
        goto L55
    L72:
        throw new IOException("Canceled");
    L74:
        throw new IOException("Canceled");
    }

    private final RealConnection findHealthyConnection(int r3, int r4, int r5, int r6, boolean r7, boolean r8) throws IOException {
    L2:
        RealConnection r0 = findConnection(r3, r4, r5, r6, r7);
        if (r0.isHealthy(r8) == true) goto L4;
        r0.noNewExchanges$okhttp();
        if (this.nextRouteToTry != null) goto L2;
        RouteSelector.Selection r1 = this.routeSelection;
        boolean r2 = true;
        if (r1 != null) goto L11;
        boolean r9 = true;
    L12:
        if (r9 == true) goto L2;
        RouteSelector r10 = this.routeSelector;
        if (r10 == null) goto L18;
        r2 = r10.hasNext();
    L18:
        if (r2 == true) goto L2;
        throw new IOException("exhausted all routes");
    L11:
        r9 = r1.hasNext();
        goto L12
    L4:
        return r0;
    }

    private final Route retryRoute() {
        if (this.refusedStreamCount <= 1) goto L5;
    L27:
        return null;
    L5:
        if (this.connectionShutdownCount > 1) goto L27;
        if (this.otherFailureCount > 0) goto L27;
        RealConnection r0 = this.call.getConnection();
        if (r0 != null) goto L12;
        return null;
    L12:
        monitor-enter(r0);
    L24:
        th = move-exception;
        throw th;
    L14:
        if (r0.getRouteFailureCount$okhttp() == 0) goto L18;
        monitor-exit(r0);
        return null;
    L18:
        if (Util.canReuseConnectionFor(r0.route().address().url(), getAddress$okhttp().url()) == true) goto L21;
        monitor-exit(r0);
        return null;
    L21:
        Route r1 = r0.route();     // Catch: Throwable -> L24
        monitor-exit(r0);
        return r1;
    }

    @NotNull
    public final ExchangeCodec find(@NotNull OkHttpClient r9, @NotNull RealInterceptorChain r10) {
        Intrinsics.checkNotNullParameter(r9, "client");
        Intrinsics.checkNotNullParameter(r10, "chain");
        int r2 = r10.getConnectTimeoutMillis$okhttp();     // Catch: IOException -> L9 RouteException -> L12
        int r3 = r10.getReadTimeoutMillis$okhttp();     // Catch: IOException -> L9 RouteException -> L12
        int r4 = r10.getWriteTimeoutMillis$okhttp();     // Catch: IOException -> L9 RouteException -> L12
        int r5 = r9.pingIntervalMillis();     // Catch: IOException -> L9 RouteException -> L12
        boolean r6 = r9.retryOnConnectionFailure();     // Catch: IOException -> L9 RouteException -> L12
        if (Intrinsics.c(r10.getRequest$okhttp().method(), "GET") == true) goto L6;
        boolean r7 = true;
    L7:
        return findHealthyConnection(r2, r3, r4, r5, r6, r7).newCodec$okhttp(r9, r10);
    L6:
        r7 = false;
    L9:
        e = move-exception;
        trackFailure(e);
        throw new RouteException(e);
    L12:
        e = move-exception;
        trackFailure(e.getLastConnectException());
        throw e;
    }

    @NotNull
    public final Address getAddress$okhttp() {
        return this.address;
    }

    public final boolean retryAfterFailure() {
        boolean r1 = false;
        if (this.refusedStreamCount != 0) goto L10;
        if (this.connectionShutdownCount != 0) goto L10;
        if (this.otherFailureCount != 0) goto L10;
        return false;
    L10:
        if (this.nextRouteToTry == null) goto L12;
        return true;
    L12:
        Route r0 = retryRoute();
        if (r0 == null) goto L16;
        this.nextRouteToTry = r0;
        return true;
    L16:
        RouteSelector.Selection r2 = this.routeSelection;
        if (r2 != null) goto L20;
    L22:
        if (r1 == false) goto L24;
        return true;
    L24:
        RouteSelector r3 = this.routeSelector;
        if (r3 != null) goto L28;
        return true;
    L28:
        return r3.hasNext();
    L20:
        if (r2.hasNext() != true) goto L22;
        r1 = true;
        goto L22
    }

    public final boolean sameHostAndPort(@NotNull HttpUrl r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        HttpUrl r0 = this.address.url();
        if (r4.port() == r0.port()) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(r4.host(), r0.host()) == false) goto L7;
        return true;
    }

    public final void trackFailure(@NotNull IOException r3) {
        Intrinsics.checkNotNullParameter(r3, "e");
        this.nextRouteToTry = null;
        if ((r3 instanceof StreamResetException) == false) goto L8;
        if (((StreamResetException) r3).errorCode != ErrorCode.REFUSED_STREAM) goto L8;
        this.refusedStreamCount++;
        return;
    L8:
        if ((r3 instanceof ConnectionShutdownException) == false) goto L10;
        this.connectionShutdownCount++;
        return;
    L10:
        this.otherFailureCount++;
    }
}
