package okhttp3.internal;

import com.huawei.hms.push.constant.RemoteMessageConst;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cache;
import okhttp3.ConnectionSpec;
import okhttp3.Cookie;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
@JvmName
public final class Internal {
    @NotNull
    public static final Headers.Builder addHeaderLenient(@NotNull Headers.Builder r1, @NotNull String r2) {
        Intrinsics.checkNotNullParameter(r1, "builder");
        Intrinsics.checkNotNullParameter(r2, "line");
        return r1.addLenient$okhttp(r2);
    }

    @NotNull
    public static final Headers.Builder addHeaderLenient(@NotNull Headers.Builder r1, @NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r1, "builder");
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "value");
        return r1.addLenient$okhttp(r2, r3);
    }

    public static final void applyConnectionSpec(@NotNull ConnectionSpec r1, @NotNull SSLSocket r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r1, "connectionSpec");
        Intrinsics.checkNotNullParameter(r2, "sslSocket");
        r1.apply$okhttp(r2, r3);
    }

    @Nullable
    public static final Response cacheGet(@NotNull Cache r1, @NotNull Request r2) {
        Intrinsics.checkNotNullParameter(r1, "cache");
        Intrinsics.checkNotNullParameter(r2, "request");
        return r1.get$okhttp(r2);
    }

    @NotNull
    public static final String cookieToString(@NotNull Cookie r1, boolean r2) {
        Intrinsics.checkNotNullParameter(r1, "cookie");
        return r1.toString$okhttp(r2);
    }

    @Nullable
    public static final Cookie parseCookie(long r1, @NotNull HttpUrl r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r4, "setCookie");
        return Cookie.Companion.parse$okhttp(r1, r3, r4);
    }
}
