package okhttp3;

import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class Route {

    @NotNull
    private final Address address;

    @NotNull
    private final Proxy proxy;

    @NotNull
    private final InetSocketAddress socketAddress;

    public Route(@NotNull Address r2, @NotNull Proxy r3, @NotNull InetSocketAddress r4) {
        Intrinsics.checkNotNullParameter(r2, "address");
        Intrinsics.checkNotNullParameter(r3, "proxy");
        Intrinsics.checkNotNullParameter(r4, "socketAddress");
        this.address = r2;
        this.proxy = r3;
        this.socketAddress = r4;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_address, reason: not valid java name */
    public final Address m971deprecated_address() {
        return this.address;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_proxy, reason: not valid java name */
    public final Proxy m972deprecated_proxy() {
        return this.proxy;
    }

    @Deprecated
    @JvmName
    @NotNull
    /* JADX INFO: renamed from: -deprecated_socketAddress, reason: not valid java name */
    public final InetSocketAddress m973deprecated_socketAddress() {
        return this.socketAddress;
    }

    @JvmName
    @NotNull
    public final Address address() {
        return this.address;
    }

    public boolean equals(@Nullable Object r3) {
        if ((r3 instanceof Route) == false) goto L11;
        Route r4 = (Route) r3;
        if (Intrinsics.c(r4.address, this.address) == false) goto L11;
        if (Intrinsics.c(r4.proxy, this.proxy) == false) goto L11;
        if (Intrinsics.c(r4.socketAddress, this.socketAddress) == false) goto L11;
        return true;
    L11:
        return false;
    }

    public int hashCode() {
        return ((((527 + this.address.hashCode()) * 31) + this.proxy.hashCode()) * 31) + this.socketAddress.hashCode();
    }

    @JvmName
    @NotNull
    public final Proxy proxy() {
        return this.proxy;
    }

    public final boolean requiresTunnel() {
        if (this.address.sslSocketFactory() != null) goto L5;
    L7:
        return false;
    L5:
        if (this.proxy.type() != Proxy.Type.HTTP) goto L7;
        return true;
    }

    @JvmName
    @NotNull
    public final InetSocketAddress socketAddress() {
        return this.socketAddress;
    }

    @NotNull
    public String toString() {
        return "Route{" + this.socketAddress + '}';
    }
}
