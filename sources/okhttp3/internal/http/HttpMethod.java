package okhttp3.internal.http;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
@Metadata
public final class HttpMethod {

    @NotNull
    public static final HttpMethod INSTANCE = null;

    static {
        INSTANCE = new HttpMethod();
    }

    private HttpMethod() {
    }

    @JvmStatic
    public static final boolean permitsRequestBody(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "method");
        if (Intrinsics.c(r1, "GET") == false) goto L5;
    L7:
        return false;
    L5:
        if (Intrinsics.c(r1, "HEAD") == true) goto L7;
        return true;
    }

    @JvmStatic
    public static final boolean requiresRequestBody(@NotNull String r1) {
        Intrinsics.checkNotNullParameter(r1, "method");
        if (Intrinsics.c(r1, "POST") == false) goto L5;
    L14:
        return true;
    L5:
        if (Intrinsics.c(r1, "PUT") == true) goto L14;
        if (Intrinsics.c(r1, "PATCH") == true) goto L14;
        if (Intrinsics.c(r1, "PROPPATCH") == true) goto L14;
        if (Intrinsics.c(r1, "REPORT") == true) goto L14;
        return false;
    }

    public final boolean invalidatesCache(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "method");
        if (Intrinsics.c(r2, "POST") == false) goto L5;
    L14:
        return true;
    L5:
        if (Intrinsics.c(r2, "PATCH") == true) goto L14;
        if (Intrinsics.c(r2, "PUT") == true) goto L14;
        if (Intrinsics.c(r2, "DELETE") == true) goto L14;
        if (Intrinsics.c(r2, "MOVE") == true) goto L14;
        return false;
    }

    public final boolean redirectsToGet(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "method");
        return !Intrinsics.c(r2, "PROPFIND");
    }

    public final boolean redirectsWithBody(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "method");
        return Intrinsics.c(r2, "PROPFIND");
    }
}
