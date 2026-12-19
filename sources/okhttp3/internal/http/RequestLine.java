package okhttp3.internal.http;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.net.Proxy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class RequestLine {

    @NotNull
    public static final RequestLine INSTANCE = null;

    static {
        INSTANCE = new RequestLine();
    }

    private RequestLine() {
    }

    private final boolean includeAuthorityInRequestLine(Request r1, Proxy.Type r2) {
        if (r1.isHttps() == false) goto L5;
    L7:
        return false;
    L5:
        if (r2 != Proxy.Type.HTTP) goto L7;
        return true;
    }

    @NotNull
    public final String get(@NotNull Request r3, @NotNull Proxy.Type r4) {
        Intrinsics.checkNotNullParameter(r3, "request");
        Intrinsics.checkNotNullParameter(r4, "proxyType");
        StringBuilder r0 = new StringBuilder();
        r0.append(r3.method());
        r0.append(' ');
        RequestLine r1 = INSTANCE;
        boolean r5 = r1.includeAuthorityInRequestLine(r3, r4);
        HttpUrl r6 = r3.url();
        if (r5 == false) goto L5;
        r0.append(r6);
    L6:
        r0.append(" HTTP/1.1");
        String r7 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r7, "StringBuilder().apply(builderAction).toString()");
        return r7;
    L5:
        r0.append(r1.requestPath(r6));
        goto L6
    }

    @NotNull
    public final String requestPath(@NotNull HttpUrl r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        String r0 = r3.encodedPath();
        String r4 = r3.encodedQuery();
        if (r4 != null) goto L5;
        return r0;
    L5:
        return r0 + '?' + r4;
    }
}
